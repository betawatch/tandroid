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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class js extends fg9 {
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
        va7 va7Var;
        if (yd2Var != null) {
            fe2 fe2Var = yd2Var.Ab;
            xa7 messageObject = yd2Var.getMessageObject();
            if (messageObject != null) {
                if (messageObject.y2 != null) {
                    yd2Var.V2(true);
                    zt9 zt9Var = messageObject.y2;
                    ArrayList arrayList2 = zt9Var.n;
                    int size = arrayList2.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        int intValue = ((Integer) zt9Var.o.get(size)).intValue();
                        if (i < intValue) {
                            size--;
                        } else {
                            Layout a = ((iwb) arrayList2.get(size)).a();
                            if (a != null) {
                                int lineForOffset = a.getLineForOffset(Math.min(i - intValue, a.getText().length()));
                                return ((iwb) arrayList2.get(size)).getY() + yd2Var.u0 + (z ? a.getLineBottom(lineForOffset) : a.getLineTop(lineForOffset));
                            }
                        }
                    }
                } else if (messageObject.d1() == 0) {
                    if (TextUtils.isEmpty(messageObject.z) || (va7Var = yd2Var.p3) == null) {
                        yd2Var.V2(true);
                        int i2 = yd2Var.u0;
                        CharSequence charSequence2 = messageObject.v;
                        ArrayList arrayList3 = messageObject.B2;
                        v = yd2Var.v1 ? ms9.v(10.0f, yd2Var.W1, i2) : i2;
                        arrayList = arrayList3;
                        charSequence = charSequence2;
                    } else {
                        v = (int) yd2Var.w3;
                        charSequence = messageObject.z;
                        arrayList = va7Var.f;
                    }
                    if (arrayList != null && charSequence != null) {
                        for (int i3 = 0; i3 < arrayList.size(); i3++) {
                            ua7 ua7Var = (ua7) arrayList.get(i3);
                            StaticLayout staticLayout = ua7Var.e;
                            String charSequence3 = staticLayout.getText().toString();
                            int i4 = ua7Var.n;
                            if (i > i4) {
                                if (i - i4 > charSequence3.length() - 1) {
                                    lineBottom = v + ((int) (ua7Var.r(arrayList, fe2Var) + ua7Var.f + ua7Var.w));
                                } else {
                                    int lineForOffset2 = staticLayout.getLineForOffset(i - ua7Var.n);
                                    lineBottom = (z ? staticLayout.getLineBottom(lineForOffset2) : staticLayout.getLineTop(lineForOffset2)) + ua7Var.r(arrayList, fe2Var) + v + ua7Var.f;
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

    @Override // fg9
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
                za7 za7Var = ((sb7) obj).r;
                if (za7Var == null) {
                    return 0;
                }
                return za7Var.f.size();
            default:
                return ((tc8) obj).f.size();
        }
    }

    @Override // fg9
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

    @Override // fg9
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
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean[], rxb, tyb] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v12, types: [android.view.View, java.lang.Object, org.telegram.tgnet.TLRPC$PhotoSize] */
    /* JADX WARN: Type inference failed for: r4v13 */
    @Override // fg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(bh9 bh9Var, int i) {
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
                ns nsVar = (ns) bh9Var.a;
                t86 t86Var = (t86) ((os) obj).g3.get(i);
                int i5 = ns.h;
                ms msVar = nsVar.c;
                int i6 = t86Var.b;
                int i7 = t86Var.d;
                msVar.setImageResource(i6);
                TextView textView = nsVar.d;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                if (!t86Var.e || wkc.n()) {
                    marginLayoutParams.rightMargin = 0;
                    r12 = 0;
                    textView.setText(fi6.M0(i7, null));
                } else {
                    SpannableString spannableString = new SpannableString("d ".concat(fi6.M0(i7, null)));
                    ip2 ip2Var = new ip2(R.drawable.msg_mini_premiumlock, 0);
                    ip2Var.n = 1;
                    ip2Var.c(bm.M(13.0f));
                    spannableString.setSpan(ip2Var, 0, 1, 33);
                    marginLayoutParams.rightMargin = bm.M(4.0f);
                    textView.setText(spannableString);
                    r12 = 0;
                }
                nsVar.b(u2f.a(t86Var), false);
                int M = bm.M(18.0f);
                int i8 = vxb.c6;
                xyb.R(msVar, vxb.g0(M, M, M, M, 0, vxb.v0(r12, i8, false), -16777216), r12, xyb.M(i8), r12);
                msVar.setForeground(t86Var.c);
                break;
            case 1:
                tc0 tc0Var = (tc0) obj;
                xc0 xc0Var = tc0Var.l3;
                ArrayList arrayList = tc0Var.g3;
                uc0 uc0Var = (uc0) bh9Var.a;
                if (bh9Var.f != 0) {
                    uc0Var.d = true;
                    i2 = ((e) xc0Var).currentAccount;
                    boolean z3 = !wkc.h(i2).p();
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
                        if (!wkc.h(i3).p()) {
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
                v91 v91Var = (v91) bh9Var.a;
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
                            xa7 xa7Var = ((w91) sparseArray2.get(keyAt)).a;
                            if (xa7Var != null) {
                                boolean u2 = xa7Var.u2();
                                if (xa7.N4(xa7Var.k)) {
                                    TLRPC.Document F0 = xa7Var.F0();
                                    TLRPC.PhotoSize x = uf4.x(F0.thumbs, 50, false, r4, false);
                                    sparseArray = sparseArray2;
                                    TLRPC.PhotoSize x2 = uf4.x(F0.thumbs, ov7.q5, false, r4, false);
                                    if (x == x2) {
                                        x2 = r4;
                                    }
                                    if (x != null) {
                                        if (xa7Var.I1 != null) {
                                            imageReceiver.d0(qt5.c(x2, F0), u2 ? "5_5_b" : "44_44", xa7Var.I1, null, xa7Var, 0);
                                        } else {
                                            imageReceiver.b0(qt5.c(x2, F0), u2 ? "5_5_b" : "44_44", qt5.c(x, F0), "b", null, xa7Var, 0);
                                        }
                                    }
                                } else {
                                    sparseArray = sparseArray2;
                                    TLRPC.MessageMedia messageMedia = xa7Var.k.media;
                                    if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && messageMedia.photo != null && !xa7Var.p0.isEmpty()) {
                                        TLRPC.PhotoSize x3 = uf4.x(xa7Var.p0, 50, false, r4, false);
                                        TLRPC.PhotoSize x4 = uf4.x(xa7Var.p0, ov7.q5, false, x3, false);
                                        if (!xa7Var.z0) {
                                            i4 = ((e) y91Var2).currentAccount;
                                            if (!it3.q(i4).d(xa7Var)) {
                                                BitmapDrawable bitmapDrawable2 = xa7Var.I1;
                                                if (bitmapDrawable2 != null) {
                                                    imageReceiver.d0(null, null, bitmapDrawable2, null, xa7Var, 0);
                                                } else {
                                                    imageReceiver.b0(null, null, qt5.f(x3, xa7Var.n0), "b", null, xa7Var, 0);
                                                }
                                            }
                                        }
                                        if (x4 == x3) {
                                            x3 = r4;
                                        }
                                        BitmapDrawable bitmapDrawable3 = xa7Var.I1;
                                        TLObject tLObject = xa7Var.n0;
                                        if (bitmapDrawable3 != null) {
                                            qt5 f = qt5.f(x4, tLObject);
                                            String str = u2 ? "5_5_b" : "44_44";
                                            BitmapDrawable bitmapDrawable4 = xa7Var.I1;
                                            if (x4 != null) {
                                                bitmapDrawable = bitmapDrawable4;
                                                r19 = x4.size;
                                            } else {
                                                bitmapDrawable = bitmapDrawable4;
                                            }
                                            imageReceiver.Z(f, str, null, null, bitmapDrawable, r19, null, xa7Var, xa7.V5(xa7Var.k) ? 2 : 1);
                                        } else {
                                            imageReceiver.Z(qt5.f(x4, tLObject), u2 ? "5_5_b" : "44_44", qt5.f(x3, xa7Var.n0), "b", null, x4 != null ? x4.size : 0L, null, xa7Var, xa7.V5(xa7Var.k) ? 2 : 1);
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
                v91Var.a.l(fi6.e0(calendar.getTimeInMillis() / 1000, true), false);
                y91Var2.C0(v91Var, false);
                v91Var.c(y91Var.Q, y91Var.R);
                v91Var.b(1.0f);
                y91Var.C0(v91Var, false);
                break;
            case 3:
            case 4:
                break;
            case 5:
                sb7 sb7Var = (sb7) obj;
                cv cvVar = sb7Var.f;
                int i16 = sb7Var.a;
                za7 za7Var = sb7Var.r;
                if (za7Var != null && bh9Var.f == 0) {
                    yd2 yd2Var = (yd2) bh9Var.a;
                    yd2Var.setInvalidateSpoilersParent(za7Var.i);
                    yd2Var.C3(cvVar.getMeasuredWidth(), cvVar.getMeasuredHeight());
                    int f1 = yd2Var.getMessageObject() != null ? yd2Var.getMessageObject().f1() : 0;
                    if (i16 == 2) {
                        sb7Var.d0.d.b((xa7) sb7Var.r.f.get(i));
                    }
                    xa7 xa7Var2 = (xa7) sb7Var.r.f.get(i);
                    za7 za7Var2 = sb7Var.r;
                    yd2Var.A3(xa7Var2, (sa7) za7Var2.d.get(((xa7) za7Var2.f.get(i)).d1()), true, true, false, false);
                    if (i16 == 1) {
                        yd2Var.setDelegate(new bm2((byte) 22));
                    }
                    if (sb7Var.r.f.size() > 1) {
                        yd2Var.n3(i16 == 1, false);
                        boolean z5 = f1 == ((xa7) sb7Var.r.f.get(i)).f1();
                        za7 za7Var3 = sb7Var.r;
                        boolean z6 = za7Var3.g.get(((xa7) za7Var3.f.get(i)).f1(), false);
                        yd2Var.p3(z6, z6, z5);
                        break;
                    }
                }
                break;
            default:
                TextView textView2 = (TextView) bh9Var.a;
                tc8 tc8Var = (tc8) obj;
                textView2.setText((CharSequence) tc8Var.f.get(i));
                textView2.setTextColor(i == tc8Var.d ? tc8Var.F : tc8Var.E);
                break;
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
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
                nsVar.addView(msVar, x2f.r(58, 58, 1));
                TextView textView = new TextView(context);
                nsVar.d = textView;
                textView.setSingleLine();
                textView.setTextSize(1, 13.0f);
                textView.setTextColor(vxb.v0(null, vxb.A6, false));
                nsVar.addView(textView, x2f.t(-2, -2, 1, 0, 4, 0, 0));
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(Math.max(2, bm.M(0.5f)));
                paint2.setColor(-1);
                return new kf9(nsVar);
            case 1:
                tc0 tc0Var = (tc0) obj;
                return new kf9(new uc0(tc0Var.l3, tc0Var.getContext()));
            case 2:
                return new kf9(new v91((y91) obj, viewGroup.getContext()));
            case 3:
                return new kf9(((v72) obj).M);
            case 4:
                return new kf9(new wb((byte) 7, ((r92) obj).getContext(), this));
            case 5:
                Context context2 = viewGroup.getContext();
                sb7 sb7Var = (sb7) obj;
                yb7 yb7Var = sb7Var.d0;
                qb7 qb7Var = new qb7(this, context2, yb7Var.x, sb7Var.K, yb7Var.G);
                qb7Var.setClipChildren(false);
                qb7Var.setClipToPadding(false);
                qb7Var.setDelegate(new rb7(this));
                return new kf9(qb7Var);
            default:
                dd6 dd6Var = new dd6(viewGroup.getContext(), null);
                dd6Var.setGravity(17);
                dd6Var.setTypeface(bm.o());
                dd6Var.setTextSize(1, 14.0f);
                dd6Var.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
                dd6Var.setEllipsize(TextUtils.TruncateAt.END);
                dd6Var.setSingleLine();
                dd6Var.setMaxLines(1);
                dd6Var.setLayoutParams(new ng9(-2, bm.M(28.0f)));
                h9f.b(dd6Var, 0.075f, 1.4f);
                return new kf9(dd6Var);
        }
    }

    @Override // fg9
    public final void y(bh9 bh9Var) {
        int i;
        int i2;
        switch (this.c) {
            case 5:
                sb7 sb7Var = (sb7) this.d;
                mb7 mb7Var = sb7Var.e;
                yb7 yb7Var = sb7Var.d0;
                if (sb7Var.r != null && (i = sb7Var.a) != 1) {
                    View view = bh9Var.a;
                    if (view instanceof yd2) {
                        yd2 yd2Var = (yd2) view;
                        if (i != 0) {
                            yd2Var.setDrawSelectionBackground(false);
                            break;
                        } else {
                            sa7 c = sb7Var.c(yd2Var.getMessageObject());
                            yd2Var.setDrawSelectionBackground(c == null);
                            yd2Var.p3(true, c == null, false);
                            bb7 bb7Var = yb7Var.d;
                            if (!bb7Var.i && bb7Var.d != null && sb7Var.d(yd2Var)) {
                                xa7 messageObject = yd2Var.getMessageObject();
                                bb7 bb7Var2 = yb7Var.d;
                                vv1 vv1Var = bb7Var2.d;
                                if (vv1Var.m && messageObject != null && messageObject.y2 != null && ((i2 = bb7Var2.e) < 0 || bb7Var2.f <= i2)) {
                                    String str = vv1Var.i;
                                    int[] f = str == null ? null : du9.f(messageObject, str, vv1Var.o);
                                    bb7 bb7Var3 = yb7Var.d;
                                    if (f != null) {
                                        bb7Var3.e = f[0];
                                        bb7Var3.f = f[1];
                                    } else {
                                        bb7Var3.e = 0;
                                        bb7Var3.f = Math.min(ij7.s1(yb7Var.x).n4.W1.f(), vv1.d(messageObject));
                                    }
                                }
                            }
                            bb7 bb7Var4 = yb7Var.d;
                            if (!bb7Var4.i && bb7Var4.d != null && bb7Var4.e >= 0 && sb7Var.d(yd2Var) && !mb7Var.w()) {
                                bb7 bb7Var5 = yb7Var.d;
                                mb7Var.Z(yd2Var, bb7Var5.e, bb7Var5.f);
                                if (sb7Var.c0) {
                                    sb7Var.M = D(yd2Var, yb7Var.d.e, false);
                                    sb7Var.N = D(yd2Var, yb7Var.d.f, true);
                                    sb7Var.O = true;
                                    sb7Var.c0 = false;
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
        }
    }

    private final void E(bh9 bh9Var, int i) {
    }

    private final void F(bh9 bh9Var, int i) {
    }
}
