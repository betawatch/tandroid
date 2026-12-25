// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class cma implements vwc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nma b;

    public /* synthetic */ cma(nma nmaVar, byte b) {
        this.a = b;
        this.b = nmaVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01ee  */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v6 */
    @Override // vwc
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
        CharSequence H2;
        byte b = this.a;
        nma nmaVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                s75 s75Var = nmaVar.Y1;
                FrameLayout frameLayout = nmaVar.j2;
                boolean z2 = nmaVar.U1;
                boolean z3 = nmaVar.V1;
                TL_stars.StarGift starGift = nmaVar.W1;
                String str = nmaVar.Z1;
                boolean z4 = nmaVar.R1;
                int i4 = nmaVar.S1;
                cq7 w1 = cq7.w1(i4);
                long j = nmaVar.T1;
                long Q1 = w1.Q1(j);
                arrayList.add(yrc.j(-1, nmaVar.b2));
                if (Q1 <= 0) {
                    z = 0;
                    arrayList.add(yrc.j(-2, nmaVar.n2));
                    arrayList.add(yrc.F(cn.M(12.0f)));
                } else {
                    z = 0;
                }
                if (starGift != null) {
                    if (!starGift.can_upgrade || z4) {
                        arrayList.add(yrc.D(-5, null));
                    } else {
                        arrayList.add(yrc.D(-3, null));
                        int i5 = z4 ? 2131749720 : 2131749744;
                        Object[] objArr = new Object[1];
                        objArr[z] = Integer.valueOf((int) starGift.upgrade_stars);
                        yrc i6 = yrc.i(2, eib.j1(z, uo6.a0(null, null, i5, objArr), 0.78f, null));
                        i6.N(nmaVar.l2);
                        arrayList.add(i6);
                        if (z3) {
                            H2 = uo6.a0(null, null, j < 0 ? 2131749971 : 2131749970, str);
                        } else if (z2) {
                            H2 = uo6.a0(null, null, j < 0 ? 2131749739 : 2131749723, str);
                        } else {
                            if (z4) {
                                a02 = uo6.M0(2131749719, null);
                                i3 = 0;
                            } else {
                                i3 = 0;
                                a02 = uo6.a0(null, null, j >= 0 ? 2131749722 : 2131749738, str);
                            }
                            H2 = cn.H2(cn.R2(a02, -1, i3, new ema(nmaVar, (byte) 2), null), true);
                        }
                        yrc D = yrc.D(-5, H2);
                        D.g = (z2 || z3) ? false : true;
                        arrayList.add(D);
                    }
                    yrc i7 = yrc.i(1, uo6.M0(z4 ? 2131750063 : 2131750068, null));
                    i7.N(nmaVar.k2);
                    arrayList.add(i7);
                    if (z4) {
                        i2 = 2131750062;
                    } else if (j < 0) {
                        i2 = 2131750067;
                    } else {
                        i = 0;
                        a0 = uo6.a0(null, null, 2131750064, str);
                        arrayList.add(yrc.D(-6, a0));
                        if (frameLayout != null) {
                            int i8 = starGift.gifts_per_round;
                            Object[] objArr2 = new Object[1];
                            objArr2[i] = Integer.valueOf(i8);
                            SpannableStringBuilder H22 = cn.H2(cn.R2(uo6.G(i8, "Gift2AuctionInfoLearnMore2", objArr2), -1, i, new ema(nmaVar, (byte) 3), null), true);
                            arrayList.add(yrc.j(-43, frameLayout));
                            arrayList.add(yrc.D(-44, H22));
                        }
                    }
                    a0 = uo6.M0(i2, null);
                    i = 0;
                    arrayList.add(yrc.D(-6, a0));
                    if (frameLayout != null) {
                    }
                } else {
                    if (Q1 <= 0) {
                        arrayList.add(yrc.D(-3, uo6.a0(null, null, 2131749996, str)));
                    }
                    if (s75Var != null && (s75Var.c != null || s75Var.d != null)) {
                        yrc i9 = yrc.i(3, eib.j1(false, uo6.a0(null, null, 2131749995, Integer.valueOf((int) s75Var.g())), 0.78f, null));
                        i9.N(nmaVar.m2);
                        arrayList.add(i9);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(uo6.E(zfb.v(i4, false).m().amount, ','));
                        spannableStringBuilder.setSpan(new vrc(cn.o()), 0, spannableStringBuilder.length(), 33);
                        arrayList.add(yrc.D(-7, TextUtils.concat(eib.j1(false, uo6.V(null, null, 2131749994, spannableStringBuilder), 0.66f, null), " ", cn.I2(cn.R2(uo6.M0(2131749993, null), -1, 0, new ema(nmaVar, (byte) 4), null), true, cn.M(2.6666667f), cn.M(1.0f)))));
                    }
                }
                if (nmaVar.I1) {
                    Collections.reverse(arrayList);
                    break;
                }
                break;
            default:
                String str2 = (String) obj2;
                TL_stars.StarGift starGift2 = nmaVar.W1;
                ima imaVar = nmaVar.n2;
                if (!((Boolean) obj).booleanValue()) {
                    if (!"STARGIFT_USAGE_LIMITED".equalsIgnoreCase(str2)) {
                        if ("STARGIFT_USER_USAGE_LIMITED".equalsIgnoreCase(str2)) {
                            cn.x1(imaVar);
                            nmaVar.dismiss();
                            b61 V0 = nmaVar.V0();
                            if (V0 != null && starGift2 != null && starGift2.limited_per_user) {
                                V0.R(starGift2.getDocument(), cn.W2(uo6.H(',', "Gift2PerUserLimit", starGift2.per_user_total))).j();
                                break;
                            }
                        }
                    } else {
                        cn.x1(imaVar);
                        nmaVar.dismiss();
                        zfb v = zfb.v(nmaVar.S1, false);
                        int i10 = v.a;
                        if (starGift2 != null && v.D) {
                            starGift2.availability_remains = 0;
                            ArrayList arrayList2 = v.H;
                            int i11 = v.F;
                            long j2 = v.G;
                            qs7 a03 = qs7.a0(i10);
                            a03.a.b(new hr7(a03, arrayList2, i11, j2));
                            v28.f(i10).k(239, starGift2);
                            break;
                        }
                    }
                } else {
                    Runnable runnable = nmaVar.a2;
                    if (runnable != null) {
                        runnable.run();
                    }
                    cn.x1(imaVar);
                    nmaVar.dismiss();
                }
                nmaVar.i2.setLoading(false);
                break;
        }
    }
}
