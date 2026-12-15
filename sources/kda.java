// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kda implements jmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vda b;

    public /* synthetic */ kda(vda vdaVar, byte b) {
        this.a = b;
        this.b = vdaVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01ee  */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v6 */
    @Override // jmc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        boolean z;
        int i;
        String a0;
        int i2;
        int i3;
        String a02;
        CharSequence G2;
        byte b = this.a;
        vda vdaVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                f25 f25Var = vdaVar.V1;
                FrameLayout frameLayout = vdaVar.g2;
                boolean z2 = vdaVar.R1;
                boolean z3 = vdaVar.S1;
                TL_stars.StarGift starGift = vdaVar.T1;
                String str = vdaVar.W1;
                boolean z4 = vdaVar.O1;
                int i4 = vdaVar.P1;
                ij7 s1 = ij7.s1(i4);
                long j = vdaVar.Q1;
                long M1 = s1.M1(j);
                arrayList.add(zhc.j(-1, vdaVar.Y1));
                if (M1 <= 0) {
                    z = 0;
                    arrayList.add(zhc.j(-2, vdaVar.k2));
                    arrayList.add(zhc.F(bm.M(12.0f)));
                } else {
                    z = 0;
                }
                if (starGift != null) {
                    if (!starGift.can_upgrade || z4) {
                        arrayList.add(zhc.D(-5, null));
                    } else {
                        arrayList.add(zhc.D(-3, null));
                        int i5 = z4 ? 2131749791 : 2131749815;
                        Object[] objArr = new Object[1];
                        objArr[z] = Integer.valueOf((int) starGift.upgrade_stars);
                        zhc i6 = zhc.i(2, g9b.c1(z, fi6.a0(null, null, i5, objArr), 0.78f, null));
                        i6.N(vdaVar.i2);
                        arrayList.add(i6);
                        if (z3) {
                            G2 = fi6.a0(null, null, j < 0 ? 2131750042 : 2131750041, str);
                        } else if (z2) {
                            G2 = fi6.a0(null, null, j < 0 ? 2131749810 : 2131749794, str);
                        } else {
                            if (z4) {
                                a02 = fi6.M0(2131749790, null);
                                i3 = 0;
                            } else {
                                i3 = 0;
                                a02 = fi6.a0(null, null, j >= 0 ? 2131749793 : 2131749809, str);
                            }
                            G2 = bm.G2(bm.Q2(a02, -1, i3, new mda(vdaVar, (byte) 2), null), true);
                        }
                        zhc D = zhc.D(-5, G2);
                        D.g = (z2 || z3) ? false : true;
                        arrayList.add(D);
                    }
                    zhc i7 = zhc.i(1, fi6.M0(z4 ? 2131750134 : 2131750139, null));
                    i7.N(vdaVar.h2);
                    arrayList.add(i7);
                    if (z4) {
                        i2 = 2131750133;
                    } else if (j < 0) {
                        i2 = 2131750138;
                    } else {
                        i = 0;
                        a0 = fi6.a0(null, null, 2131750135, str);
                        arrayList.add(zhc.D(-6, a0));
                        if (frameLayout != null) {
                            int i8 = starGift.gifts_per_round;
                            Object[] objArr2 = new Object[1];
                            objArr2[i] = Integer.valueOf(i8);
                            SpannableStringBuilder G22 = bm.G2(bm.Q2(fi6.G(i8, "Gift2AuctionInfoLearnMore2", objArr2), -1, i, new mda(vdaVar, (byte) 3), null), true);
                            arrayList.add(zhc.j(-43, frameLayout));
                            arrayList.add(zhc.D(-44, G22));
                        }
                    }
                    a0 = fi6.M0(i2, null);
                    i = 0;
                    arrayList.add(zhc.D(-6, a0));
                    if (frameLayout != null) {
                    }
                } else {
                    if (M1 <= 0) {
                        arrayList.add(zhc.D(-3, fi6.a0(null, null, 2131750067, str)));
                    }
                    if (f25Var != null && (f25Var.c != null || f25Var.d != null)) {
                        zhc i9 = zhc.i(3, g9b.c1(false, fi6.a0(null, null, 2131750066, Integer.valueOf((int) f25Var.g())), 0.78f, null));
                        i9.N(vdaVar.j2);
                        arrayList.add(i9);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fi6.E(a7b.v(i4, false).m().amount, ','));
                        spannableStringBuilder.setSpan(new whc(bm.o()), 0, spannableStringBuilder.length(), 33);
                        arrayList.add(zhc.D(-7, TextUtils.concat(g9b.c1(false, fi6.V(null, null, 2131750065, spannableStringBuilder), 0.66f, null), " ", bm.H2(bm.Q2(fi6.M0(2131750064, null), -1, 0, new mda(vdaVar, (byte) 4), null), true, bm.M(2.6666667f), bm.M(1.0f)))));
                    }
                }
                if (vdaVar.F1) {
                    Collections.reverse(arrayList);
                    break;
                }
                break;
            default:
                String str2 = (String) obj2;
                TL_stars.StarGift starGift2 = vdaVar.T1;
                qda qdaVar = vdaVar.k2;
                if (!((Boolean) obj).booleanValue()) {
                    if (!"STARGIFT_USAGE_LIMITED".equalsIgnoreCase(str2)) {
                        if ("STARGIFT_USER_USAGE_LIMITED".equalsIgnoreCase(str2)) {
                            bm.w1(qdaVar);
                            vdaVar.dismiss();
                            m41 U0 = vdaVar.U0();
                            if (U0 != null && starGift2 != null && starGift2.limited_per_user) {
                                U0.R(starGift2.getDocument(), bm.V2(fi6.H(',', "Gift2PerUserLimit", starGift2.per_user_total))).j();
                                break;
                            }
                        }
                    } else {
                        bm.w1(qdaVar);
                        vdaVar.dismiss();
                        a7b v = a7b.v(vdaVar.P1, false);
                        int i10 = v.a;
                        if (starGift2 != null && v.D) {
                            starGift2.availability_remains = 0;
                            ArrayList arrayList2 = v.H;
                            int i11 = v.F;
                            long j2 = v.G;
                            wl7 a03 = wl7.a0(i10);
                            a03.a.b(new ik7(a03, arrayList2, i11, j2));
                            ov7.f(i10).k(ov7.L3, starGift2);
                            break;
                        }
                    }
                } else {
                    Runnable runnable = vdaVar.X1;
                    if (runnable != null) {
                        runnable.run();
                    }
                    bm.w1(qdaVar);
                    vdaVar.dismiss();
                }
                vdaVar.f2.setLoading(false);
                break;
        }
    }
}
