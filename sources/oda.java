// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oda implements smc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zda b;

    public /* synthetic */ oda(zda zdaVar, byte b) {
        this.a = b;
        this.b = zdaVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01ee  */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v6 */
    @Override // smc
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
        zda zdaVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                i25 i25Var = zdaVar.V1;
                FrameLayout frameLayout = zdaVar.g2;
                boolean z2 = zdaVar.R1;
                boolean z3 = zdaVar.S1;
                TL_stars.StarGift starGift = zdaVar.T1;
                String str = zdaVar.W1;
                boolean z4 = zdaVar.O1;
                int i4 = zdaVar.P1;
                mj7 s1 = mj7.s1(i4);
                long j = zdaVar.Q1;
                long M1 = s1.M1(j);
                arrayList.add(iic.j(-1, zdaVar.Y1));
                if (M1 <= 0) {
                    z = 0;
                    arrayList.add(iic.j(-2, zdaVar.k2));
                    arrayList.add(iic.F(bm.M(12.0f)));
                } else {
                    z = 0;
                }
                if (starGift != null) {
                    if (!starGift.can_upgrade || z4) {
                        arrayList.add(iic.D(-5, null));
                    } else {
                        arrayList.add(iic.D(-3, null));
                        int i5 = z4 ? 2131749791 : 2131749815;
                        Object[] objArr = new Object[1];
                        objArr[z] = Integer.valueOf((int) starGift.upgrade_stars);
                        iic i6 = iic.i(2, k9b.c1(z, ii6.a0(null, null, i5, objArr), 0.78f, null));
                        i6.N(zdaVar.i2);
                        arrayList.add(i6);
                        if (z3) {
                            G2 = ii6.a0(null, null, j < 0 ? 2131750042 : 2131750041, str);
                        } else if (z2) {
                            G2 = ii6.a0(null, null, j < 0 ? 2131749810 : 2131749794, str);
                        } else {
                            if (z4) {
                                a02 = ii6.M0(2131749790, null);
                                i3 = 0;
                            } else {
                                i3 = 0;
                                a02 = ii6.a0(null, null, j >= 0 ? 2131749793 : 2131749809, str);
                            }
                            G2 = bm.G2(bm.Q2(a02, -1, i3, new qda(zdaVar, (byte) 2), null), true);
                        }
                        iic D = iic.D(-5, G2);
                        D.g = (z2 || z3) ? false : true;
                        arrayList.add(D);
                    }
                    iic i7 = iic.i(1, ii6.M0(z4 ? 2131750134 : 2131750139, null));
                    i7.N(zdaVar.h2);
                    arrayList.add(i7);
                    if (z4) {
                        i2 = 2131750133;
                    } else if (j < 0) {
                        i2 = 2131750138;
                    } else {
                        i = 0;
                        a0 = ii6.a0(null, null, 2131750135, str);
                        arrayList.add(iic.D(-6, a0));
                        if (frameLayout != null) {
                            int i8 = starGift.gifts_per_round;
                            Object[] objArr2 = new Object[1];
                            objArr2[i] = Integer.valueOf(i8);
                            SpannableStringBuilder G22 = bm.G2(bm.Q2(ii6.G(i8, "Gift2AuctionInfoLearnMore2", objArr2), -1, i, new qda(zdaVar, (byte) 3), null), true);
                            arrayList.add(iic.j(-43, frameLayout));
                            arrayList.add(iic.D(-44, G22));
                        }
                    }
                    a0 = ii6.M0(i2, null);
                    i = 0;
                    arrayList.add(iic.D(-6, a0));
                    if (frameLayout != null) {
                    }
                } else {
                    if (M1 <= 0) {
                        arrayList.add(iic.D(-3, ii6.a0(null, null, 2131750067, str)));
                    }
                    if (i25Var != null && (i25Var.c != null || i25Var.d != null)) {
                        iic i9 = iic.i(3, k9b.c1(false, ii6.a0(null, null, 2131750066, Integer.valueOf((int) i25Var.g())), 0.78f, null));
                        i9.N(zdaVar.j2);
                        arrayList.add(i9);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ii6.E(e7b.v(i4, false).m().amount, ','));
                        spannableStringBuilder.setSpan(new fic(bm.o()), 0, spannableStringBuilder.length(), 33);
                        arrayList.add(iic.D(-7, TextUtils.concat(k9b.c1(false, ii6.V(null, null, 2131750065, spannableStringBuilder), 0.66f, null), " ", bm.H2(bm.Q2(ii6.M0(2131750064, null), -1, 0, new qda(zdaVar, (byte) 4), null), true, bm.M(2.6666667f), bm.M(1.0f)))));
                    }
                }
                if (zdaVar.F1) {
                    Collections.reverse(arrayList);
                    break;
                }
                break;
            default:
                String str2 = (String) obj2;
                TL_stars.StarGift starGift2 = zdaVar.T1;
                uda udaVar = zdaVar.k2;
                if (!((Boolean) obj).booleanValue()) {
                    if (!"STARGIFT_USAGE_LIMITED".equalsIgnoreCase(str2)) {
                        if ("STARGIFT_USER_USAGE_LIMITED".equalsIgnoreCase(str2)) {
                            bm.w1(udaVar);
                            zdaVar.dismiss();
                            m41 U0 = zdaVar.U0();
                            if (U0 != null && starGift2 != null && starGift2.limited_per_user) {
                                U0.R(starGift2.getDocument(), bm.V2(ii6.H(',', "Gift2PerUserLimit", starGift2.per_user_total))).j();
                                break;
                            }
                        }
                    } else {
                        bm.w1(udaVar);
                        zdaVar.dismiss();
                        e7b v = e7b.v(zdaVar.P1, false);
                        int i10 = v.a;
                        if (starGift2 != null && v.D) {
                            starGift2.availability_remains = 0;
                            ArrayList arrayList2 = v.H;
                            int i11 = v.F;
                            long j2 = v.G;
                            am7 a03 = am7.a0(i10);
                            a03.a.b(new rk7(a03, arrayList2, i11, j2));
                            sv7.f(i10).k(sv7.L3, starGift2);
                            break;
                        }
                    }
                } else {
                    Runnable runnable = zdaVar.X1;
                    if (runnable != null) {
                        runnable.run();
                    }
                    bm.w1(udaVar);
                    zdaVar.dismiss();
                }
                zdaVar.f2.setLoading(false);
                break;
        }
    }
}
