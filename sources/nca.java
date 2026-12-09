// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nca implements zkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yca b;

    public /* synthetic */ nca(yca ycaVar, byte b) {
        this.a = b;
        this.b = ycaVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01ee  */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v6 */
    @Override // zkc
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
        yca ycaVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                r15 r15Var = ycaVar.V1;
                FrameLayout frameLayout = ycaVar.g2;
                boolean z2 = ycaVar.R1;
                boolean z3 = ycaVar.S1;
                TL_stars.StarGift starGift = ycaVar.T1;
                String str = ycaVar.W1;
                boolean z4 = ycaVar.O1;
                int i4 = ycaVar.P1;
                xi7 s1 = xi7.s1(i4);
                long j = ycaVar.Q1;
                long M1 = s1.M1(j);
                arrayList.add(sgc.j(-1, ycaVar.Y1));
                if (M1 <= 0) {
                    z = 0;
                    arrayList.add(sgc.j(-2, ycaVar.k2));
                    arrayList.add(sgc.E(bm.M(12.0f)));
                } else {
                    z = 0;
                }
                if (starGift != null) {
                    if (!starGift.can_upgrade || z4) {
                        arrayList.add(sgc.C(-5, null));
                    } else {
                        arrayList.add(sgc.C(-3, null));
                        int i5 = z4 ? 2131749794 : 2131749818;
                        Object[] objArr = new Object[1];
                        objArr[z] = Integer.valueOf((int) starGift.upgrade_stars);
                        sgc i6 = sgc.i(2, y7b.b1(z, kh6.a0(null, null, i5, objArr), 0.78f, null));
                        i6.M(ycaVar.i2);
                        arrayList.add(i6);
                        if (z3) {
                            G2 = kh6.a0(null, null, j < 0 ? 2131750045 : 2131750044, str);
                        } else if (z2) {
                            G2 = kh6.a0(null, null, j < 0 ? 2131749813 : 2131749797, str);
                        } else {
                            if (z4) {
                                a02 = kh6.M0(2131749793, null);
                                i3 = 0;
                            } else {
                                i3 = 0;
                                a02 = kh6.a0(null, null, j >= 0 ? 2131749796 : 2131749812, str);
                            }
                            G2 = bm.G2(bm.Q2(a02, -1, i3, new pca(ycaVar, (byte) 2), null), true);
                        }
                        sgc C = sgc.C(-5, G2);
                        C.g = (z2 || z3) ? false : true;
                        arrayList.add(C);
                    }
                    sgc i7 = sgc.i(1, kh6.M0(z4 ? 2131750137 : 2131750142, null));
                    i7.M(ycaVar.h2);
                    arrayList.add(i7);
                    if (z4) {
                        i2 = 2131750136;
                    } else if (j < 0) {
                        i2 = 2131750141;
                    } else {
                        i = 0;
                        a0 = kh6.a0(null, null, 2131750138, str);
                        arrayList.add(sgc.C(-6, a0));
                        if (frameLayout != null) {
                            int i8 = starGift.gifts_per_round;
                            Object[] objArr2 = new Object[1];
                            objArr2[i] = Integer.valueOf(i8);
                            SpannableStringBuilder G22 = bm.G2(bm.Q2(kh6.G(i8, "Gift2AuctionInfoLearnMore2", objArr2), -1, i, new pca(ycaVar, (byte) 3), null), true);
                            arrayList.add(sgc.j(-43, frameLayout));
                            arrayList.add(sgc.C(-44, G22));
                        }
                    }
                    a0 = kh6.M0(i2, null);
                    i = 0;
                    arrayList.add(sgc.C(-6, a0));
                    if (frameLayout != null) {
                    }
                } else {
                    if (M1 <= 0) {
                        arrayList.add(sgc.C(-3, kh6.a0(null, null, 2131750070, str)));
                    }
                    if (r15Var != null && (r15Var.c != null || r15Var.d != null)) {
                        sgc i9 = sgc.i(3, y7b.b1(false, kh6.a0(null, null, 2131750069, Integer.valueOf((int) r15Var.g())), 0.78f, null));
                        i9.M(ycaVar.j2);
                        arrayList.add(i9);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(kh6.E(s5b.v(i4, false).m().amount, ','));
                        spannableStringBuilder.setSpan(new pgc(bm.o()), 0, spannableStringBuilder.length(), 33);
                        arrayList.add(sgc.C(-7, TextUtils.concat(y7b.b1(false, kh6.V(null, null, 2131750068, spannableStringBuilder), 0.66f, null), " ", bm.H2(bm.Q2(kh6.M0(2131750067, null), -1, 0, new pca(ycaVar, (byte) 4), null), true, bm.M(2.6666667f), bm.M(1.0f)))));
                    }
                }
                if (ycaVar.F1) {
                    Collections.reverse(arrayList);
                    break;
                }
                break;
            default:
                String str2 = (String) obj2;
                TL_stars.StarGift starGift2 = ycaVar.T1;
                tca tcaVar = ycaVar.k2;
                if (!((Boolean) obj).booleanValue()) {
                    if (!"STARGIFT_USAGE_LIMITED".equalsIgnoreCase(str2)) {
                        if ("STARGIFT_USER_USAGE_LIMITED".equalsIgnoreCase(str2)) {
                            bm.w1(tcaVar);
                            ycaVar.dismiss();
                            m41 U0 = ycaVar.U0();
                            if (U0 != null && starGift2 != null && starGift2.limited_per_user) {
                                U0.R(starGift2.getDocument(), bm.V2(kh6.H(',', "Gift2PerUserLimit", starGift2.per_user_total))).j();
                                break;
                            }
                        }
                    } else {
                        bm.w1(tcaVar);
                        ycaVar.dismiss();
                        s5b v = s5b.v(ycaVar.P1, false);
                        int i10 = v.a;
                        if (starGift2 != null && v.D) {
                            starGift2.availability_remains = 0;
                            ArrayList arrayList2 = v.H;
                            int i11 = v.F;
                            long j2 = v.G;
                            ml7 a03 = ml7.a0(i10);
                            a03.a.b(new zj7(a03, arrayList2, i11, j2));
                            dv7.f(i10).k(dv7.L3, starGift2);
                            break;
                        }
                    }
                } else {
                    Runnable runnable = ycaVar.X1;
                    if (runnable != null) {
                        runnable.run();
                    }
                    bm.w1(tcaVar);
                    ycaVar.dismiss();
                }
                ycaVar.f2.setLoading(false);
                break;
        }
    }
}
