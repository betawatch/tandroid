// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h7a implements kfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s7a b;

    public /* synthetic */ h7a(s7a s7aVar, byte b) {
        this.a = b;
        this.b = s7aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01ee  */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v6 */
    @Override // kfc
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
        CharSequence D2;
        byte b = this.a;
        s7a s7aVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                iy4 iy4Var = s7aVar.Z1;
                FrameLayout frameLayout = s7aVar.k2;
                boolean z2 = s7aVar.V1;
                boolean z3 = s7aVar.W1;
                TL_stars.StarGift starGift = s7aVar.X1;
                String str = s7aVar.a2;
                boolean z4 = s7aVar.S1;
                int i4 = s7aVar.T1;
                ye7 t1 = ye7.t1(i4);
                long j = s7aVar.U1;
                long N1 = t1.N1(j);
                arrayList.add(ebc.j(-1, s7aVar.c2));
                if (N1 <= 0) {
                    z = 0;
                    arrayList.add(ebc.j(-2, s7aVar.o2));
                    arrayList.add(ebc.D(hm.L(12.0f)));
                } else {
                    z = 0;
                }
                if (starGift != null) {
                    if (!starGift.can_upgrade || z4) {
                        arrayList.add(ebc.B(-5, null));
                    } else {
                        arrayList.add(ebc.B(-3, null));
                        int i5 = z4 ? 2131749768 : 2131749792;
                        Object[] objArr = new Object[1];
                        objArr[z] = Integer.valueOf((int) starGift.upgrade_stars);
                        ebc i6 = ebc.i(2, h2b.b1(z, nd6.a0(null, null, i5, objArr), 0.78f, null));
                        i6.L(s7aVar.m2);
                        arrayList.add(i6);
                        if (z3) {
                            D2 = nd6.a0(null, null, j < 0 ? 2131750020 : 2131750019, str);
                        } else if (z2) {
                            D2 = nd6.a0(null, null, j < 0 ? 2131749787 : 2131749771, str);
                        } else {
                            if (z4) {
                                a02 = nd6.M0(2131749767, null);
                                i3 = 0;
                            } else {
                                i3 = 0;
                                a02 = nd6.a0(null, null, j >= 0 ? 2131749770 : 2131749786, str);
                            }
                            D2 = hm.D2(hm.N2(a02, -1, i3, new j7a(s7aVar, (byte) 2), null), true);
                        }
                        ebc B = ebc.B(-5, D2);
                        B.g = (z2 || z3) ? false : true;
                        arrayList.add(B);
                    }
                    ebc i7 = ebc.i(1, nd6.M0(z4 ? 2131750112 : 2131750117, null));
                    i7.L(s7aVar.l2);
                    arrayList.add(i7);
                    if (z4) {
                        i2 = 2131750111;
                    } else if (j < 0) {
                        i2 = 2131750116;
                    } else {
                        i = 0;
                        a0 = nd6.a0(null, null, 2131750113, str);
                        arrayList.add(ebc.B(-6, a0));
                        if (frameLayout != null) {
                            int i8 = starGift.gifts_per_round;
                            Object[] objArr2 = new Object[1];
                            objArr2[i] = Integer.valueOf(i8);
                            SpannableStringBuilder D22 = hm.D2(hm.N2(nd6.G(i8, "Gift2AuctionInfoLearnMore2", objArr2), -1, i, new j7a(s7aVar, (byte) 3), null), true);
                            arrayList.add(ebc.j(-43, frameLayout));
                            arrayList.add(ebc.B(-44, D22));
                        }
                    }
                    a0 = nd6.M0(i2, null);
                    i = 0;
                    arrayList.add(ebc.B(-6, a0));
                    if (frameLayout != null) {
                    }
                } else {
                    if (N1 <= 0) {
                        arrayList.add(ebc.B(-3, nd6.a0(null, null, 2131750045, str)));
                    }
                    if (iy4Var != null && (iy4Var.c != null || iy4Var.d != null)) {
                        ebc i9 = ebc.i(3, h2b.b1(false, nd6.a0(null, null, 2131750044, Integer.valueOf((int) iy4Var.g())), 0.78f, null));
                        i9.L(s7aVar.n2);
                        arrayList.add(i9);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nd6.E(e0b.v(i4, false).m().amount, ','));
                        spannableStringBuilder.setSpan(new bbc(hm.o()), 0, spannableStringBuilder.length(), 33);
                        arrayList.add(ebc.B(-7, TextUtils.concat(h2b.b1(false, nd6.V(null, null, 2131750043, spannableStringBuilder), 0.66f, null), " ", hm.E2(hm.N2(nd6.M0(2131750042, null), -1, 0, new j7a(s7aVar, (byte) 4), null), true, hm.L(2.6666667f), hm.L(1.0f)))));
                    }
                }
                if (s7aVar.J1) {
                    Collections.reverse(arrayList);
                    break;
                }
                break;
            default:
                String str2 = (String) obj2;
                TL_stars.StarGift starGift2 = s7aVar.X1;
                n7a n7aVar = s7aVar.o2;
                if (!((Boolean) obj).booleanValue()) {
                    if (!"STARGIFT_USAGE_LIMITED".equalsIgnoreCase(str2)) {
                        if ("STARGIFT_USER_USAGE_LIMITED".equalsIgnoreCase(str2)) {
                            hm.t1(n7aVar);
                            s7aVar.dismiss();
                            d41 a1 = s7aVar.a1();
                            if (a1 != null && starGift2 != null && starGift2.limited_per_user) {
                                a1.R(starGift2.getDocument(), hm.S2(nd6.H(',', "Gift2PerUserLimit", starGift2.per_user_total))).j();
                                break;
                            }
                        }
                    } else {
                        hm.t1(n7aVar);
                        s7aVar.dismiss();
                        e0b v = e0b.v(s7aVar.T1, false);
                        int i10 = v.a;
                        if (starGift2 != null && v.D) {
                            starGift2.availability_remains = 0;
                            ArrayList arrayList2 = v.H;
                            int i11 = v.F;
                            long j2 = v.G;
                            nh7 a03 = nh7.a0(i10);
                            a03.a.c(new xf7(a03, arrayList2, i11, j2));
                            op7.f(i10).k(op7.J3, starGift2);
                            break;
                        }
                    }
                } else {
                    Runnable runnable = s7aVar.b2;
                    if (runnable != null) {
                        runnable.run();
                    }
                    hm.t1(n7aVar);
                    s7aVar.dismiss();
                }
                s7aVar.j2.setLoading(false);
                break;
        }
    }
}
