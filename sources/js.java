// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import j$.time.YearMonth;
import java.util.ArrayList;
import java.util.Calendar;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class js extends lg9 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    public /* synthetic */ js(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    public static int D(yd2 yd2Var, int i, boolean z) {
        int v;
        ArrayList arrayList;
        CharSequence charSequence;
        float lineBottom;
        bb7 bb7Var;
        if (yd2Var != null) {
            fe2 fe2Var = yd2Var.Ab;
            db7 messageObject = yd2Var.getMessageObject();
            if (messageObject != null) {
                if (messageObject.y2 != null) {
                    yd2Var.W2(true);
                    gu9 gu9Var = messageObject.y2;
                    ArrayList arrayList2 = gu9Var.n;
                    int size = arrayList2.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        int intValue = ((Integer) gu9Var.o.get(size)).intValue();
                        if (i < intValue) {
                            size--;
                        } else {
                            Layout a = ((twb) arrayList2.get(size)).a();
                            if (a != null) {
                                int lineForOffset = a.getLineForOffset(Math.min(i - intValue, a.getText().length()));
                                return ((twb) arrayList2.get(size)).getY() + yd2Var.u0 + (z ? a.getLineBottom(lineForOffset) : a.getLineTop(lineForOffset));
                            }
                        }
                    }
                } else if (messageObject.d1() == 0) {
                    if (TextUtils.isEmpty(messageObject.z) || (bb7Var = yd2Var.p3) == null) {
                        yd2Var.W2(true);
                        int i2 = yd2Var.u0;
                        CharSequence charSequence2 = messageObject.v;
                        ArrayList arrayList3 = messageObject.B2;
                        v = yd2Var.v1 ? ss9.v(10.0f, yd2Var.W1, i2) : i2;
                        arrayList = arrayList3;
                        charSequence = charSequence2;
                    } else {
                        v = (int) yd2Var.w3;
                        charSequence = messageObject.z;
                        arrayList = bb7Var.f;
                    }
                    if (arrayList != null && charSequence != null) {
                        for (int i3 = 0; i3 < arrayList.size(); i3++) {
                            ab7 ab7Var = (ab7) arrayList.get(i3);
                            StaticLayout staticLayout = ab7Var.e;
                            String charSequence3 = staticLayout.getText().toString();
                            int i4 = ab7Var.n;
                            if (i > i4) {
                                if (i - i4 > charSequence3.length() - 1) {
                                    lineBottom = v + ((int) (ab7Var.r(arrayList, fe2Var) + ab7Var.f + ab7Var.w));
                                } else {
                                    int lineForOffset2 = staticLayout.getLineForOffset(i - ab7Var.n);
                                    lineBottom = (z ? staticLayout.getLineBottom(lineForOffset2) : staticLayout.getLineTop(lineForOffset2)) + ab7Var.r(arrayList, fe2Var) + v + ab7Var.f;
                                }
                                return (int) lineBottom;
                            }
                        }
                    }
                }
            }
        }
        return 0;
    }

    @Override // lg9
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((os) obj).g3.size();
            case 1:
                return ((tc0) obj).g3.size() + 1;
            case 2:
                return ((y91) obj).L;
            case 3:
            case 4:
                return 1;
            case 5:
                fb7 fb7Var = ((zb7) obj).r;
                if (fb7Var == null) {
                    return 0;
                }
                return fb7Var.f.size();
            default:
                return ((zc8) obj).f.size();
        }
    }

    @Override // lg9
    public final long c(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 1:
                if (i >= ((tc0) obj).g3.size()) {
                    return 1L;
                }
                return ((sc0) r3.get(i)).a;
            case 2:
                y91 y91Var = (y91) obj;
                return ((y91Var.J - (i / 12)) * 100) + (y91Var.K - (i % 12));
            default:
                return super.c(i);
        }
    }

    @Override // lg9
    public final int d(int i) {
        switch (this.c) {
            case 1:
                return i >= ((tc0) this.d).g3.size() ? 1 : 0;
            case 5:
                return 0;
            default:
                return super.d(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:149:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0377  */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean[], cyb, ezb] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v12, types: [android.view.View, java.lang.Object, org.telegram.tgnet.TLRPC$PhotoSize] */
    /* JADX WARN: Type inference failed for: r4v13 */
    @Override // lg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(hh9 hh9Var, int i) {
        ?? r12;
        int i2;
        boolean z;
        boolean z2;
        int i3;
        SparseArray sparseArray;
        BitmapDrawable bitmapDrawable;
        int i4;
        byte b = this.c;
        ?? r4 = 0;
        Object obj = this.d;
        switch (b) {
            case 0:
                ns nsVar = (ns) hh9Var.a;
                y86 y86Var = (y86) ((os) obj).g3.get(i);
                int i5 = ns.h;
                ms msVar = nsVar.c;
                int i6 = y86Var.b;
                int i7 = y86Var.d;
                msVar.setImageResource(i6);
                TextView textView = nsVar.d;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                if (!y86Var.e || ilc.n()) {
                    marginLayoutParams.rightMargin = 0;
                    r12 = 0;
                    textView.setText(ki6.M0(i7, null));
                } else {
                    SpannableString spannableString = new SpannableString("d ".concat(ki6.M0(i7, null)));
                    ip2 ip2Var = new ip2(R.drawable.msg_mini_premiumlock, 0);
                    ip2Var.n = 1;
                    ip2Var.c(bm.M(13.0f));
                    spannableString.setSpan(ip2Var, 0, 1, 33);
                    marginLayoutParams.rightMargin = bm.M(4.0f);
                    textView.setText(spannableString);
                    r12 = 0;
                }
                nsVar.b(i3f.a(y86Var), false);
                int M = bm.M(18.0f);
                int i8 = gyb.c6;
                izb.R(msVar, gyb.g0(M, M, M, M, 0, gyb.v0(r12, i8, false), -16777216), r12, izb.M(i8), r12);
                msVar.setForeground(y86Var.c);
                break;
            case 1:
                tc0 tc0Var = (tc0) obj;
                xc0 xc0Var = tc0Var.l3;
                ArrayList arrayList = tc0Var.g3;
                uc0 uc0Var = (uc0) hh9Var.a;
                if (hh9Var.f != 0) {
                    uc0Var.d = true;
                    i2 = ((e) xc0Var).currentAccount;
                    boolean z3 = !ilc.h(i2).p();
                    if (uc0Var.w != z3) {
                        uc0Var.w = z3;
                        uc0Var.invalidate();
                    }
                    uc0Var.a = tc0Var.k3;
                    z = tc0Var.i3 == 1;
                    if (uc0Var.c != z) {
                        uc0Var.c = z;
                        uc0Var.invalidate();
                        break;
                    }
                } else {
                    uc0Var.d = false;
                    sc0 sc0Var = (sc0) arrayList.get(i);
                    if (sc0Var.b) {
                        i3 = ((e) xc0Var).currentAccount;
                        if (!ilc.h(i3).p()) {
                            z2 = true;
                            if (uc0Var.w != z2) {
                                uc0Var.w = z2;
                                uc0Var.invalidate();
                            }
                            uc0Var.a = sc0Var;
                            z = tc0Var.i3 == ((sc0) arrayList.get(i)).a;
                            if (uc0Var.c == z) {
                                uc0Var.c = z;
                                uc0Var.invalidate();
                                break;
                            }
                        }
                    }
                    z2 = false;
                    if (uc0Var.w != z2) {
                    }
                    uc0Var.a = sc0Var;
                    if (tc0Var.i3 == ((sc0) arrayList.get(i)).a) {
                    }
                    if (uc0Var.c == z) {
                    }
                }
                break;
            case 2:
                v91 v91Var = (v91) hh9Var.a;
                y91 y91Var = (y91) obj;
                int i9 = y91Var.J - (i / 12);
                int i10 = y91Var.K - (i % 12);
                if (i10 < 0) {
                    i10 += 12;
                    i9--;
                }
                int i11 = v91Var.b;
                SparseArray sparseArray2 = (SparseArray) y91Var.T.get((i9 * 100) + i10);
                y91 y91Var2 = v91Var.y;
                boolean z4 = (i9 == v91Var.b && i10 == v91Var.c) ? false : true;
                v91Var.b = i9;
                v91Var.c = i10;
                v91Var.n = sparseArray2;
                if (z4 && v91Var.r != null) {
                    for (int i12 = 0; i12 < v91Var.r.size(); i12++) {
                        ((ImageReceiver) v91Var.r.valueAt(i12)).K();
                        ((ImageReceiver) v91Var.r.valueAt(i12)).p0(null);
                    }
                    v91Var.r = null;
                }
                if (sparseArray2 != null) {
                    if (v91Var.r == null) {
                        v91Var.r = new SparseArray();
                    }
                    int i13 = 0;
                    while (i13 < sparseArray2.size()) {
                        int keyAt = sparseArray2.keyAt(i13);
                        if (v91Var.r.get(keyAt, r4) == null && ((w91) sparseArray2.get(keyAt)).g) {
                            ImageReceiver imageReceiver = new ImageReceiver(r4);
                            imageReceiver.p0(v91Var);
                            db7 db7Var = ((w91) sparseArray2.get(keyAt)).a;
                            if (db7Var != null) {
                                boolean u2 = db7Var.u2();
                                if (db7.N4(db7Var.k)) {
                                    TLRPC.Document F0 = db7Var.F0();
                                    TLRPC.PhotoSize x = xf4.x(F0.thumbs, 50, false, r4, false);
                                    sparseArray = sparseArray2;
                                    TLRPC.PhotoSize x2 = xf4.x(F0.thumbs, uv7.q5, false, r4, false);
                                    if (x == x2) {
                                        x2 = r4;
                                    }
                                    if (x != null) {
                                        if (db7Var.I1 != null) {
                                            imageReceiver.d0(vt5.c(x2, F0), u2 ? "5_5_b" : "44_44", db7Var.I1, null, db7Var, 0);
                                        } else {
                                            imageReceiver.b0(vt5.c(x2, F0), u2 ? "5_5_b" : "44_44", vt5.c(x, F0), "b", null, db7Var, 0);
                                        }
                                    }
                                } else {
                                    sparseArray = sparseArray2;
                                    TLRPC.MessageMedia messageMedia = db7Var.k.media;
                                    if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && messageMedia.photo != null && !db7Var.p0.isEmpty()) {
                                        TLRPC.PhotoSize x3 = xf4.x(db7Var.p0, 50, false, r4, false);
                                        TLRPC.PhotoSize x4 = xf4.x(db7Var.p0, uv7.q5, false, x3, false);
                                        if (!db7Var.z0) {
                                            i4 = ((e) y91Var2).currentAccount;
                                            if (!lt3.q(i4).d(db7Var)) {
                                                BitmapDrawable bitmapDrawable2 = db7Var.I1;
                                                if (bitmapDrawable2 != null) {
                                                    imageReceiver.d0(null, null, bitmapDrawable2, null, db7Var, 0);
                                                } else {
                                                    imageReceiver.b0(null, null, vt5.f(x3, db7Var.n0), "b", null, db7Var, 0);
                                                }
                                            }
                                        }
                                        if (x4 == x3) {
                                            x3 = r4;
                                        }
                                        BitmapDrawable bitmapDrawable3 = db7Var.I1;
                                        TLObject tLObject = db7Var.n0;
                                        if (bitmapDrawable3 != null) {
                                            vt5 f = vt5.f(x4, tLObject);
                                            String str = u2 ? "5_5_b" : "44_44";
                                            BitmapDrawable bitmapDrawable4 = db7Var.I1;
                                            if (x4 != null) {
                                                bitmapDrawable = bitmapDrawable4;
                                                r19 = x4.size;
                                            } else {
                                                bitmapDrawable = bitmapDrawable4;
                                            }
                                            imageReceiver.Z(f, str, null, null, bitmapDrawable, r19, null, db7Var, db7.V5(db7Var.k) ? 2 : 1);
                                        } else {
                                            imageReceiver.Z(vt5.f(x4, tLObject), u2 ? "5_5_b" : "44_44", vt5.f(x3, db7Var.n0), "b", null, x4 != null ? x4.size : 0L, null, db7Var, db7.V5(db7Var.k) ? 2 : 1);
                                        }
                                    }
                                }
                                imageReceiver.q0(bm.M(22.0f));
                                v91Var.r.put(keyAt, imageReceiver);
                                i13++;
                                sparseArray2 = sparseArray;
                                r4 = 0;
                            }
                        }
                        sparseArray = sparseArray2;
                        i13++;
                        sparseArray2 = sparseArray;
                        r4 = 0;
                    }
                }
                int i14 = i10 + 1;
                v91Var.d = YearMonth.of(i9, i14).lengthOfMonth();
                Calendar calendar = Calendar.getInstance();
                calendar.set(i9, i10, 0);
                v91Var.e = (calendar.get(7) + 6) % 7;
                v91Var.h = (int) (calendar.getTimeInMillis() / 1000);
                int i15 = v91Var.d + v91Var.e;
                v91Var.f = ((int) (i15 / 7.0f)) + (i15 % 7 == 0 ? 0 : 1);
                calendar.set(i9, i14, 0);
                v91Var.a.l(ki6.e0(calendar.getTimeInMillis() / 1000, true), false);
                y91Var2.C0(v91Var, false);
                v91Var.c(y91Var.Q, y91Var.R);
                v91Var.b(1.0f);
                y91Var.C0(v91Var, false);
                break;
            case 3:
            case 4:
                break;
            case 5:
                zb7 zb7Var = (zb7) obj;
                cv cvVar = zb7Var.f;
                int i16 = zb7Var.a;
                fb7 fb7Var = zb7Var.r;
                if (fb7Var != null && hh9Var.f == 0) {
                    yd2 yd2Var = (yd2) hh9Var.a;
                    yd2Var.setInvalidateSpoilersParent(fb7Var.i);
                    yd2Var.D3(cvVar.getMeasuredWidth(), cvVar.getMeasuredHeight());
                    int f1 = yd2Var.getMessageObject() != null ? yd2Var.getMessageObject().f1() : 0;
                    if (i16 == 2) {
                        zb7Var.d0.d.b((db7) zb7Var.r.f.get(i));
                    }
                    db7 db7Var2 = (db7) zb7Var.r.f.get(i);
                    fb7 fb7Var2 = zb7Var.r;
                    yd2Var.B3(db7Var2, (ya7) fb7Var2.d.get(((db7) fb7Var2.f.get(i)).d1()), true, true, false, false);
                    if (i16 == 1) {
                        yd2Var.setDelegate(new bm2((byte) 22));
                    }
                    if (zb7Var.r.f.size() > 1) {
                        yd2Var.o3(i16 == 1, false);
                        boolean z5 = f1 == ((db7) zb7Var.r.f.get(i)).f1();
                        fb7 fb7Var3 = zb7Var.r;
                        boolean z6 = fb7Var3.g.get(((db7) fb7Var3.f.get(i)).f1(), false);
                        yd2Var.q3(z6, z6, z5);
                        break;
                    }
                }
                break;
            default:
                TextView textView2 = (TextView) hh9Var.a;
                zc8 zc8Var = (zc8) obj;
                textView2.setText((CharSequence) zc8Var.f.get(i));
                textView2.setTextColor(i == zc8Var.d ? zc8Var.F : zc8Var.E);
                break;
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                Context context = viewGroup.getContext();
                ns nsVar = new ns(context);
                Paint paint = new Paint(1);
                nsVar.a = paint;
                Paint paint2 = new Paint(1);
                nsVar.b = paint2;
                nsVar.setOrientation(1);
                nsVar.setWillNotDraw(false);
                ms msVar = new ms(context);
                nsVar.c = msVar;
                msVar.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
                nsVar.addView(msVar, l3f.r(58, 58, 1));
                TextView textView = new TextView(context);
                nsVar.d = textView;
                textView.setSingleLine();
                textView.setTextSize(1, 13.0f);
                textView.setTextColor(gyb.v0(null, gyb.A6, false));
                nsVar.addView(textView, l3f.t(-2, -2, 1, 0, 4, 0, 0));
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(Math.max(2, bm.M(0.5f)));
                paint2.setColor(-1);
                return new qf9(nsVar);
            case 1:
                tc0 tc0Var = (tc0) obj;
                return new qf9(new uc0(tc0Var.l3, tc0Var.getContext()));
            case 2:
                return new qf9(new v91((y91) obj, viewGroup.getContext()));
            case 3:
                return new qf9(((v72) obj).M);
            case 4:
                return new qf9(new wb((byte) 7, ((r92) obj).getContext(), this));
            case 5:
                Context context2 = viewGroup.getContext();
                zb7 zb7Var = (zb7) obj;
                fc7 fc7Var = zb7Var.d0;
                xb7 xb7Var = new xb7(this, context2, fc7Var.x, zb7Var.K, fc7Var.G);
                xb7Var.setClipChildren(false);
                xb7Var.setClipToPadding(false);
                xb7Var.setDelegate(new yb7(this));
                return new qf9(xb7Var);
            default:
                id6 id6Var = new id6(viewGroup.getContext(), null);
                id6Var.setGravity(17);
                id6Var.setTypeface(bm.o());
                id6Var.setTextSize(1, 14.0f);
                id6Var.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
                id6Var.setEllipsize(TextUtils.TruncateAt.END);
                id6Var.setSingleLine();
                id6Var.setMaxLines(1);
                id6Var.setLayoutParams(new tg9(-2, bm.M(28.0f)));
                v9f.b(id6Var, 0.075f, 1.4f);
                return new qf9(id6Var);
        }
    }

    @Override // lg9
    public final void y(hh9 hh9Var) {
        int i;
        int i2;
        switch (this.c) {
            case 5:
                zb7 zb7Var = (zb7) this.d;
                tb7 tb7Var = zb7Var.e;
                fc7 fc7Var = zb7Var.d0;
                if (zb7Var.r != null && (i = zb7Var.a) != 1) {
                    View view = hh9Var.a;
                    if (view instanceof yd2) {
                        yd2 yd2Var = (yd2) view;
                        if (i != 0) {
                            yd2Var.setDrawSelectionBackground(false);
                            break;
                        } else {
                            ya7 c = zb7Var.c(yd2Var.getMessageObject());
                            yd2Var.setDrawSelectionBackground(c == null);
                            yd2Var.q3(true, c == null, false);
                            hb7 hb7Var = fc7Var.d;
                            if (!hb7Var.i && hb7Var.d != null && zb7Var.d(yd2Var)) {
                                db7 messageObject = yd2Var.getMessageObject();
                                hb7 hb7Var2 = fc7Var.d;
                                vv1 vv1Var = hb7Var2.d;
                                if (vv1Var.m && messageObject != null && messageObject.y2 != null && ((i2 = hb7Var2.e) < 0 || hb7Var2.f <= i2)) {
                                    String str = vv1Var.i;
                                    int[] f = str == null ? null : ku9.f(messageObject, str, vv1Var.o);
                                    hb7 hb7Var3 = fc7Var.d;
                                    if (f != null) {
                                        hb7Var3.e = f[0];
                                        hb7Var3.f = f[1];
                                    } else {
                                        hb7Var3.e = 0;
                                        hb7Var3.f = Math.min(oj7.s1(fc7Var.x).n4.W1.f(), vv1.d(messageObject));
                                    }
                                }
                            }
                            hb7 hb7Var4 = fc7Var.d;
                            if (!hb7Var4.i && hb7Var4.d != null && hb7Var4.e >= 0 && zb7Var.d(yd2Var) && !tb7Var.w()) {
                                hb7 hb7Var5 = fc7Var.d;
                                tb7Var.Z(yd2Var, hb7Var5.e, hb7Var5.f);
                                if (zb7Var.c0) {
                                    zb7Var.M = D(yd2Var, fc7Var.d.e, false);
                                    zb7Var.N = D(yd2Var, fc7Var.d.f, true);
                                    zb7Var.O = true;
                                    zb7Var.c0 = false;
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
        }
    }

    private final void E(hh9 hh9Var, int i) {
    }

    private final void F(hh9 hh9Var, int i) {
    }
}
