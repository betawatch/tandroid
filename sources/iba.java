// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iba implements yjc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tba b;

    public /* synthetic */ iba(tba tbaVar, byte b) {
        this.a = b;
        this.b = tbaVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01ee  */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v6 */
    @Override // yjc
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
        CharSequence F2;
        byte b = this.a;
        tba tbaVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                h05 h05Var = tbaVar.V1;
                FrameLayout frameLayout = tbaVar.g2;
                boolean z2 = tbaVar.R1;
                boolean z3 = tbaVar.S1;
                TL_stars.StarGift starGift = tbaVar.T1;
                String str = tbaVar.W1;
                boolean z4 = tbaVar.O1;
                int i4 = tbaVar.P1;
                kh7 s1 = kh7.s1(i4);
                long j = tbaVar.Q1;
                long M1 = s1.M1(j);
                arrayList.add(rfc.j(-1, tbaVar.Y1));
                if (M1 <= 0) {
                    z = 0;
                    arrayList.add(rfc.j(-2, tbaVar.k2));
                    arrayList.add(rfc.E(pl.M(12.0f)));
                } else {
                    z = 0;
                }
                if (starGift != null) {
                    if (!starGift.can_upgrade || z4) {
                        arrayList.add(rfc.C(-5, null));
                    } else {
                        arrayList.add(rfc.C(-3, null));
                        int i5 = z4 ? 2131749792 : 2131749816;
                        Object[] objArr = new Object[1];
                        objArr[z] = Integer.valueOf((int) starGift.upgrade_stars);
                        rfc i6 = rfc.i(2, t6b.b1(z, ag6.a0(null, null, i5, objArr), 0.78f, null));
                        i6.M(tbaVar.i2);
                        arrayList.add(i6);
                        if (z3) {
                            F2 = ag6.a0(null, null, j < 0 ? 2131750044 : 2131750043, str);
                        } else if (z2) {
                            F2 = ag6.a0(null, null, j < 0 ? 2131749811 : 2131749795, str);
                        } else {
                            if (z4) {
                                a02 = ag6.M0(2131749791, null);
                                i3 = 0;
                            } else {
                                i3 = 0;
                                a02 = ag6.a0(null, null, j >= 0 ? 2131749794 : 2131749810, str);
                            }
                            F2 = pl.F2(pl.P2(a02, -1, i3, new kba(tbaVar, (byte) 2), null), true);
                        }
                        rfc C = rfc.C(-5, F2);
                        C.g = (z2 || z3) ? false : true;
                        arrayList.add(C);
                    }
                    rfc i7 = rfc.i(1, ag6.M0(z4 ? 2131750136 : 2131750141, null));
                    i7.M(tbaVar.h2);
                    arrayList.add(i7);
                    if (z4) {
                        i2 = 2131750135;
                    } else if (j < 0) {
                        i2 = 2131750140;
                    } else {
                        i = 0;
                        a0 = ag6.a0(null, null, 2131750137, str);
                        arrayList.add(rfc.C(-6, a0));
                        if (frameLayout != null) {
                            int i8 = starGift.gifts_per_round;
                            Object[] objArr2 = new Object[1];
                            objArr2[i] = Integer.valueOf(i8);
                            SpannableStringBuilder F22 = pl.F2(pl.P2(ag6.G(i8, "Gift2AuctionInfoLearnMore2", objArr2), -1, i, new kba(tbaVar, (byte) 3), null), true);
                            arrayList.add(rfc.j(-43, frameLayout));
                            arrayList.add(rfc.C(-44, F22));
                        }
                    }
                    a0 = ag6.M0(i2, null);
                    i = 0;
                    arrayList.add(rfc.C(-6, a0));
                    if (frameLayout != null) {
                    }
                } else {
                    if (M1 <= 0) {
                        arrayList.add(rfc.C(-3, ag6.a0(null, null, 2131750069, str)));
                    }
                    if (h05Var != null && (h05Var.c != null || h05Var.d != null)) {
                        rfc i9 = rfc.i(3, t6b.b1(false, ag6.a0(null, null, 2131750068, Integer.valueOf((int) h05Var.g())), 0.78f, null));
                        i9.M(tbaVar.j2);
                        arrayList.add(i9);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ag6.E(o4b.v(i4, false).m().amount, ','));
                        spannableStringBuilder.setSpan(new ofc(pl.o()), 0, spannableStringBuilder.length(), 33);
                        arrayList.add(rfc.C(-7, TextUtils.concat(t6b.b1(false, ag6.V(null, null, 2131750067, spannableStringBuilder), 0.66f, null), " ", pl.G2(pl.P2(ag6.M0(2131750066, null), -1, 0, new kba(tbaVar, (byte) 4), null), true, pl.M(2.6666667f), pl.M(1.0f)))));
                    }
                }
                if (tbaVar.F1) {
                    Collections.reverse(arrayList);
                    break;
                }
                break;
            default:
                String str2 = (String) obj2;
                TL_stars.StarGift starGift2 = tbaVar.T1;
                oba obaVar = tbaVar.k2;
                if (!((Boolean) obj).booleanValue()) {
                    if (!"STARGIFT_USAGE_LIMITED".equalsIgnoreCase(str2)) {
                        if ("STARGIFT_USER_USAGE_LIMITED".equalsIgnoreCase(str2)) {
                            pl.v1(obaVar);
                            tbaVar.dismiss();
                            c41 U0 = tbaVar.U0();
                            if (U0 != null && starGift2 != null && starGift2.limited_per_user) {
                                U0.R(starGift2.getDocument(), pl.U2(ag6.H(',', "Gift2PerUserLimit", starGift2.per_user_total))).j();
                                break;
                            }
                        }
                    } else {
                        pl.v1(obaVar);
                        tbaVar.dismiss();
                        o4b v = o4b.v(tbaVar.P1, false);
                        int i10 = v.a;
                        if (starGift2 != null && v.D) {
                            starGift2.availability_remains = 0;
                            ArrayList arrayList2 = v.H;
                            int i11 = v.F;
                            long j2 = v.G;
                            ak7 a03 = ak7.a0(i10);
                            a03.a.b(new mi7(a03, arrayList2, i11, j2));
                            rt7.f(i10).k(rt7.L3, starGift2);
                            break;
                        }
                    }
                } else {
                    Runnable runnable = tbaVar.X1;
                    if (runnable != null) {
                        runnable.run();
                    }
                    pl.v1(obaVar);
                    tbaVar.dismiss();
                }
                tbaVar.f2.setLoading(false);
                break;
        }
    }
}
