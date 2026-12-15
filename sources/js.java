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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class js extends jg9 {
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
        za7 za7Var;
        if (yd2Var != null) {
            fe2 fe2Var = yd2Var.Ab;
            bb7 messageObject = yd2Var.getMessageObject();
            if (messageObject != null) {
                if (messageObject.y2 != null) {
                    yd2Var.W2(true);
                    du9 du9Var = messageObject.y2;
                    ArrayList arrayList2 = du9Var.n;
                    int size = arrayList2.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        int intValue = ((Integer) du9Var.o.get(size)).intValue();
                        if (i < intValue) {
                            size--;
                        } else {
                            Layout a = ((rwb) arrayList2.get(size)).a();
                            if (a != null) {
                                int lineForOffset = a.getLineForOffset(Math.min(i - intValue, a.getText().length()));
                                return ((rwb) arrayList2.get(size)).getY() + yd2Var.u0 + (z ? a.getLineBottom(lineForOffset) : a.getLineTop(lineForOffset));
                            }
                        }
                    }
                } else if (messageObject.d1() == 0) {
                    if (TextUtils.isEmpty(messageObject.z) || (za7Var = yd2Var.p3) == null) {
                        yd2Var.W2(true);
                        int i2 = yd2Var.u0;
                        CharSequence charSequence2 = messageObject.v;
                        ArrayList arrayList3 = messageObject.B2;
                        v = yd2Var.v1 ? qs9.v(10.0f, yd2Var.W1, i2) : i2;
                        arrayList = arrayList3;
                        charSequence = charSequence2;
                    } else {
                        v = (int) yd2Var.w3;
                        charSequence = messageObject.z;
                        arrayList = za7Var.f;
                    }
                    if (arrayList != null && charSequence != null) {
                        for (int i3 = 0; i3 < arrayList.size(); i3++) {
                            ya7 ya7Var = (ya7) arrayList.get(i3);
                            StaticLayout staticLayout = ya7Var.e;
                            String charSequence3 = staticLayout.getText().toString();
                            int i4 = ya7Var.n;
                            if (i > i4) {
                                if (i - i4 > charSequence3.length() - 1) {
                                    lineBottom = v + ((int) (ya7Var.r(arrayList, fe2Var) + ya7Var.f + ya7Var.w));
                                } else {
                                    int lineForOffset2 = staticLayout.getLineForOffset(i - ya7Var.n);
                                    lineBottom = (z ? staticLayout.getLineBottom(lineForOffset2) : staticLayout.getLineTop(lineForOffset2)) + ya7Var.r(arrayList, fe2Var) + v + ya7Var.f;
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

    @Override // jg9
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
                db7 db7Var = ((xb7) obj).r;
                if (db7Var == null) {
                    return 0;
                }
                return db7Var.f.size();
            default:
                return ((xc8) obj).f.size();
        }
    }

    @Override // jg9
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

    @Override // jg9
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
    /* JADX WARN: Type inference failed for: r12v1, types: [ayb, boolean[], czb] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v12, types: [android.view.View, java.lang.Object, org.telegram.tgnet.TLRPC$PhotoSize] */
    /* JADX WARN: Type inference failed for: r4v13 */
    @Override // jg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(fh9 fh9Var, int i) {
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
                ns nsVar = (ns) fh9Var.a;
                w86 w86Var = (w86) ((os) obj).g3.get(i);
                int i5 = ns.h;
                ms msVar = nsVar.c;
                int i6 = w86Var.b;
                int i7 = w86Var.d;
                msVar.setImageResource(i6);
                TextView textView = nsVar.d;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                if (!w86Var.e || glc.n()) {
                    marginLayoutParams.rightMargin = 0;
                    r12 = 0;
                    textView.setText(ii6.M0(i7, null));
                } else {
                    SpannableString spannableString = new SpannableString("d ".concat(ii6.M0(i7, null)));
                    ip2 ip2Var = new ip2(R.drawable.msg_mini_premiumlock, 0);
                    ip2Var.n = 1;
                    ip2Var.c(bm.M(13.0f));
                    spannableString.setSpan(ip2Var, 0, 1, 33);
                    marginLayoutParams.rightMargin = bm.M(4.0f);
                    textView.setText(spannableString);
                    r12 = 0;
                }
                nsVar.b(g3f.a(w86Var), false);
                int M = bm.M(18.0f);
                int i8 = eyb.c6;
                gzb.R(msVar, eyb.g0(M, M, M, M, 0, eyb.v0(r12, i8, false), -16777216), r12, gzb.M(i8), r12);
                msVar.setForeground(w86Var.c);
                break;
            case 1:
                tc0 tc0Var = (tc0) obj;
                xc0 xc0Var = tc0Var.l3;
                ArrayList arrayList = tc0Var.g3;
                uc0 uc0Var = (uc0) fh9Var.a;
                if (fh9Var.f != 0) {
                    uc0Var.d = true;
                    i2 = ((e) xc0Var).currentAccount;
                    boolean z3 = !glc.h(i2).p();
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
                        if (!glc.h(i3).p()) {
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
                v91 v91Var = (v91) fh9Var.a;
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
                            bb7 bb7Var = ((w91) sparseArray2.get(keyAt)).a;
                            if (bb7Var != null) {
                                boolean u2 = bb7Var.u2();
                                if (bb7.N4(bb7Var.k)) {
                                    TLRPC.Document F0 = bb7Var.F0();
                                    TLRPC.PhotoSize x = xf4.x(F0.thumbs, 50, false, r4, false);
                                    sparseArray = sparseArray2;
                                    TLRPC.PhotoSize x2 = xf4.x(F0.thumbs, sv7.q5, false, r4, false);
                                    if (x == x2) {
                                        x2 = r4;
                                    }
                                    if (x != null) {
                                        if (bb7Var.I1 != null) {
                                            imageReceiver.d0(tt5.c(x2, F0), u2 ? "5_5_b" : "44_44", bb7Var.I1, null, bb7Var, 0);
                                        } else {
                                            imageReceiver.b0(tt5.c(x2, F0), u2 ? "5_5_b" : "44_44", tt5.c(x, F0), "b", null, bb7Var, 0);
                                        }
                                    }
                                } else {
                                    sparseArray = sparseArray2;
                                    TLRPC.MessageMedia messageMedia = bb7Var.k.media;
                                    if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && messageMedia.photo != null && !bb7Var.p0.isEmpty()) {
                                        TLRPC.PhotoSize x3 = xf4.x(bb7Var.p0, 50, false, r4, false);
                                        TLRPC.PhotoSize x4 = xf4.x(bb7Var.p0, sv7.q5, false, x3, false);
                                        if (!bb7Var.z0) {
                                            i4 = ((e) y91Var2).currentAccount;
                                            if (!lt3.q(i4).d(bb7Var)) {
                                                BitmapDrawable bitmapDrawable2 = bb7Var.I1;
                                                if (bitmapDrawable2 != null) {
                                                    imageReceiver.d0(null, null, bitmapDrawable2, null, bb7Var, 0);
                                                } else {
                                                    imageReceiver.b0(null, null, tt5.f(x3, bb7Var.n0), "b", null, bb7Var, 0);
                                                }
                                            }
                                        }
                                        if (x4 == x3) {
                                            x3 = r4;
                                        }
                                        BitmapDrawable bitmapDrawable3 = bb7Var.I1;
                                        TLObject tLObject = bb7Var.n0;
                                        if (bitmapDrawable3 != null) {
                                            tt5 f = tt5.f(x4, tLObject);
                                            String str = u2 ? "5_5_b" : "44_44";
                                            BitmapDrawable bitmapDrawable4 = bb7Var.I1;
                                            if (x4 != null) {
                                                bitmapDrawable = bitmapDrawable4;
                                                r19 = x4.size;
                                            } else {
                                                bitmapDrawable = bitmapDrawable4;
                                            }
                                            imageReceiver.Z(f, str, null, null, bitmapDrawable, r19, null, bb7Var, bb7.V5(bb7Var.k) ? 2 : 1);
                                        } else {
                                            imageReceiver.Z(tt5.f(x4, tLObject), u2 ? "5_5_b" : "44_44", tt5.f(x3, bb7Var.n0), "b", null, x4 != null ? x4.size : 0L, null, bb7Var, bb7.V5(bb7Var.k) ? 2 : 1);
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
                v91Var.a.l(ii6.e0(calendar.getTimeInMillis() / 1000, true), false);
                y91Var2.C0(v91Var, false);
                v91Var.c(y91Var.Q, y91Var.R);
                v91Var.b(1.0f);
                y91Var.C0(v91Var, false);
                break;
            case 3:
            case 4:
                break;
            case 5:
                xb7 xb7Var = (xb7) obj;
                cv cvVar = xb7Var.f;
                int i16 = xb7Var.a;
                db7 db7Var = xb7Var.r;
                if (db7Var != null && fh9Var.f == 0) {
                    yd2 yd2Var = (yd2) fh9Var.a;
                    yd2Var.setInvalidateSpoilersParent(db7Var.i);
                    yd2Var.D3(cvVar.getMeasuredWidth(), cvVar.getMeasuredHeight());
                    int f1 = yd2Var.getMessageObject() != null ? yd2Var.getMessageObject().f1() : 0;
                    if (i16 == 2) {
                        xb7Var.d0.d.b((bb7) xb7Var.r.f.get(i));
                    }
                    bb7 bb7Var2 = (bb7) xb7Var.r.f.get(i);
                    db7 db7Var2 = xb7Var.r;
                    yd2Var.B3(bb7Var2, (wa7) db7Var2.d.get(((bb7) db7Var2.f.get(i)).d1()), true, true, false, false);
                    if (i16 == 1) {
                        yd2Var.setDelegate(new bm2((byte) 22));
                    }
                    if (xb7Var.r.f.size() > 1) {
                        yd2Var.o3(i16 == 1, false);
                        boolean z5 = f1 == ((bb7) xb7Var.r.f.get(i)).f1();
                        db7 db7Var3 = xb7Var.r;
                        boolean z6 = db7Var3.g.get(((bb7) db7Var3.f.get(i)).f1(), false);
                        yd2Var.q3(z6, z6, z5);
                        break;
                    }
                }
                break;
            default:
                TextView textView2 = (TextView) fh9Var.a;
                xc8 xc8Var = (xc8) obj;
                textView2.setText((CharSequence) xc8Var.f.get(i));
                textView2.setTextColor(i == xc8Var.d ? xc8Var.F : xc8Var.E);
                break;
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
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
                nsVar.addView(msVar, j3f.r(58, 58, 1));
                TextView textView = new TextView(context);
                nsVar.d = textView;
                textView.setSingleLine();
                textView.setTextSize(1, 13.0f);
                textView.setTextColor(eyb.v0(null, eyb.A6, false));
                nsVar.addView(textView, j3f.t(-2, -2, 1, 0, 4, 0, 0));
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(Math.max(2, bm.M(0.5f)));
                paint2.setColor(-1);
                return new of9(nsVar);
            case 1:
                tc0 tc0Var = (tc0) obj;
                return new of9(new uc0(tc0Var.l3, tc0Var.getContext()));
            case 2:
                return new of9(new v91((y91) obj, viewGroup.getContext()));
            case 3:
                return new of9(((v72) obj).M);
            case 4:
                return new of9(new wb((byte) 7, ((r92) obj).getContext(), this));
            case 5:
                Context context2 = viewGroup.getContext();
                xb7 xb7Var = (xb7) obj;
                dc7 dc7Var = xb7Var.d0;
                vb7 vb7Var = new vb7(this, context2, dc7Var.x, xb7Var.K, dc7Var.G);
                vb7Var.setClipChildren(false);
                vb7Var.setClipToPadding(false);
                vb7Var.setDelegate(new wb7(this));
                return new of9(vb7Var);
            default:
                gd6 gd6Var = new gd6(viewGroup.getContext(), null);
                gd6Var.setGravity(17);
                gd6Var.setTypeface(bm.o());
                gd6Var.setTextSize(1, 14.0f);
                gd6Var.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
                gd6Var.setEllipsize(TextUtils.TruncateAt.END);
                gd6Var.setSingleLine();
                gd6Var.setMaxLines(1);
                gd6Var.setLayoutParams(new rg9(-2, bm.M(28.0f)));
                t9f.b(gd6Var, 0.075f, 1.4f);
                return new of9(gd6Var);
        }
    }

    @Override // jg9
    public final void y(fh9 fh9Var) {
        int i;
        int i2;
        switch (this.c) {
            case 5:
                xb7 xb7Var = (xb7) this.d;
                rb7 rb7Var = xb7Var.e;
                dc7 dc7Var = xb7Var.d0;
                if (xb7Var.r != null && (i = xb7Var.a) != 1) {
                    View view = fh9Var.a;
                    if (view instanceof yd2) {
                        yd2 yd2Var = (yd2) view;
                        if (i != 0) {
                            yd2Var.setDrawSelectionBackground(false);
                            break;
                        } else {
                            wa7 c = xb7Var.c(yd2Var.getMessageObject());
                            yd2Var.setDrawSelectionBackground(c == null);
                            yd2Var.q3(true, c == null, false);
                            fb7 fb7Var = dc7Var.d;
                            if (!fb7Var.i && fb7Var.d != null && xb7Var.d(yd2Var)) {
                                bb7 messageObject = yd2Var.getMessageObject();
                                fb7 fb7Var2 = dc7Var.d;
                                vv1 vv1Var = fb7Var2.d;
                                if (vv1Var.m && messageObject != null && messageObject.y2 != null && ((i2 = fb7Var2.e) < 0 || fb7Var2.f <= i2)) {
                                    String str = vv1Var.i;
                                    int[] f = str == null ? null : hu9.f(messageObject, str, vv1Var.o);
                                    fb7 fb7Var3 = dc7Var.d;
                                    if (f != null) {
                                        fb7Var3.e = f[0];
                                        fb7Var3.f = f[1];
                                    } else {
                                        fb7Var3.e = 0;
                                        fb7Var3.f = Math.min(mj7.s1(dc7Var.x).n4.W1.f(), vv1.d(messageObject));
                                    }
                                }
                            }
                            fb7 fb7Var4 = dc7Var.d;
                            if (!fb7Var4.i && fb7Var4.d != null && fb7Var4.e >= 0 && xb7Var.d(yd2Var) && !rb7Var.w()) {
                                fb7 fb7Var5 = dc7Var.d;
                                rb7Var.Z(yd2Var, fb7Var5.e, fb7Var5.f);
                                if (xb7Var.c0) {
                                    xb7Var.M = D(yd2Var, dc7Var.d.e, false);
                                    xb7Var.N = D(yd2Var, dc7Var.d.f, true);
                                    xb7Var.O = true;
                                    xb7Var.c0 = false;
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
        }
    }

    private final void E(fh9 fh9Var, int i) {
    }

    private final void F(fh9 fh9Var, int i) {
    }
}
