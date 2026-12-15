// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qda implements vmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bea b;

    public /* synthetic */ qda(bea beaVar, byte b) {
        this.a = b;
        this.b = beaVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01ee  */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v6 */
    @Override // vmc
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
        bea beaVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                k25 k25Var = beaVar.V1;
                FrameLayout frameLayout = beaVar.g2;
                boolean z2 = beaVar.R1;
                boolean z3 = beaVar.S1;
                TL_stars.StarGift starGift = beaVar.T1;
                String str = beaVar.W1;
                boolean z4 = beaVar.O1;
                int i4 = beaVar.P1;
                oj7 s1 = oj7.s1(i4);
                long j = beaVar.Q1;
                long M1 = s1.M1(j);
                arrayList.add(kic.j(-1, beaVar.Y1));
                if (M1 <= 0) {
                    z = 0;
                    arrayList.add(kic.j(-2, beaVar.k2));
                    arrayList.add(kic.F(bm.M(12.0f)));
                } else {
                    z = 0;
                }
                if (starGift != null) {
                    if (!starGift.can_upgrade || z4) {
                        arrayList.add(kic.D(-5, null));
                    } else {
                        arrayList.add(kic.D(-3, null));
                        int i5 = z4 ? 2131749791 : 2131749815;
                        Object[] objArr = new Object[1];
                        objArr[z] = Integer.valueOf((int) starGift.upgrade_stars);
                        kic i6 = kic.i(2, m9b.c1(z, ki6.a0(null, null, i5, objArr), 0.78f, null));
                        i6.N(beaVar.i2);
                        arrayList.add(i6);
                        if (z3) {
                            G2 = ki6.a0(null, null, j < 0 ? 2131750042 : 2131750041, str);
                        } else if (z2) {
                            G2 = ki6.a0(null, null, j < 0 ? 2131749810 : 2131749794, str);
                        } else {
                            if (z4) {
                                a02 = ki6.M0(2131749790, null);
                                i3 = 0;
                            } else {
                                i3 = 0;
                                a02 = ki6.a0(null, null, j >= 0 ? 2131749793 : 2131749809, str);
                            }
                            G2 = bm.G2(bm.Q2(a02, -1, i3, new sda(beaVar, (byte) 2), null), true);
                        }
                        kic D = kic.D(-5, G2);
                        D.g = (z2 || z3) ? false : true;
                        arrayList.add(D);
                    }
                    kic i7 = kic.i(1, ki6.M0(z4 ? 2131750134 : 2131750139, null));
                    i7.N(beaVar.h2);
                    arrayList.add(i7);
                    if (z4) {
                        i2 = 2131750133;
                    } else if (j < 0) {
                        i2 = 2131750138;
                    } else {
                        i = 0;
                        a0 = ki6.a0(null, null, 2131750135, str);
                        arrayList.add(kic.D(-6, a0));
                        if (frameLayout != null) {
                            int i8 = starGift.gifts_per_round;
                            Object[] objArr2 = new Object[1];
                            objArr2[i] = Integer.valueOf(i8);
                            SpannableStringBuilder G22 = bm.G2(bm.Q2(ki6.G(i8, "Gift2AuctionInfoLearnMore2", objArr2), -1, i, new sda(beaVar, (byte) 3), null), true);
                            arrayList.add(kic.j(-43, frameLayout));
                            arrayList.add(kic.D(-44, G22));
                        }
                    }
                    a0 = ki6.M0(i2, null);
                    i = 0;
                    arrayList.add(kic.D(-6, a0));
                    if (frameLayout != null) {
                    }
                } else {
                    if (M1 <= 0) {
                        arrayList.add(kic.D(-3, ki6.a0(null, null, 2131750067, str)));
                    }
                    if (k25Var != null && (k25Var.c != null || k25Var.d != null)) {
                        kic i9 = kic.i(3, m9b.c1(false, ki6.a0(null, null, 2131750066, Integer.valueOf((int) k25Var.g())), 0.78f, null));
                        i9.N(beaVar.j2);
                        arrayList.add(i9);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ki6.E(g7b.v(i4, false).m().amount, ','));
                        spannableStringBuilder.setSpan(new hic(bm.o()), 0, spannableStringBuilder.length(), 33);
                        arrayList.add(kic.D(-7, TextUtils.concat(m9b.c1(false, ki6.V(null, null, 2131750065, spannableStringBuilder), 0.66f, null), " ", bm.H2(bm.Q2(ki6.M0(2131750064, null), -1, 0, new sda(beaVar, (byte) 4), null), true, bm.M(2.6666667f), bm.M(1.0f)))));
                    }
                }
                if (beaVar.F1) {
                    Collections.reverse(arrayList);
                    break;
                }
                break;
            default:
                String str2 = (String) obj2;
                TL_stars.StarGift starGift2 = beaVar.T1;
                wda wdaVar = beaVar.k2;
                if (!((Boolean) obj).booleanValue()) {
                    if (!"STARGIFT_USAGE_LIMITED".equalsIgnoreCase(str2)) {
                        if ("STARGIFT_USER_USAGE_LIMITED".equalsIgnoreCase(str2)) {
                            bm.w1(wdaVar);
                            beaVar.dismiss();
                            m41 U0 = beaVar.U0();
                            if (U0 != null && starGift2 != null && starGift2.limited_per_user) {
                                U0.R(starGift2.getDocument(), bm.V2(ki6.H(',', "Gift2PerUserLimit", starGift2.per_user_total))).j();
                                break;
                            }
                        }
                    } else {
                        bm.w1(wdaVar);
                        beaVar.dismiss();
                        g7b v = g7b.v(beaVar.P1, false);
                        int i10 = v.a;
                        if (starGift2 != null && v.D) {
                            starGift2.availability_remains = 0;
                            ArrayList arrayList2 = v.H;
                            int i11 = v.F;
                            long j2 = v.G;
                            cm7 a03 = cm7.a0(i10);
                            a03.a.b(new tk7(a03, arrayList2, i11, j2));
                            uv7.f(i10).k(uv7.L3, starGift2);
                            break;
                        }
                    }
                } else {
                    Runnable runnable = beaVar.X1;
                    if (runnable != null) {
                        runnable.run();
                    }
                    bm.w1(wdaVar);
                    beaVar.dismiss();
                }
                beaVar.f2.setLoading(false);
                break;
        }
    }
}
