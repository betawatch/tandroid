// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aaa implements jic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ laa b;

    public /* synthetic */ aaa(laa laaVar, byte b) {
        this.a = b;
        this.b = laaVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01ee  */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v6 */
    @Override // jic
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
        laa laaVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                zz4 zz4Var = laaVar.V1;
                FrameLayout frameLayout = laaVar.g2;
                boolean z2 = laaVar.R1;
                boolean z3 = laaVar.S1;
                TL_stars.StarGift starGift = laaVar.T1;
                String str = laaVar.W1;
                boolean z4 = laaVar.O1;
                int i4 = laaVar.P1;
                ah7 s1 = ah7.s1(i4);
                long j = laaVar.Q1;
                long M1 = s1.M1(j);
                arrayList.add(cec.j(-1, laaVar.Y1));
                if (M1 <= 0) {
                    z = 0;
                    arrayList.add(cec.j(-2, laaVar.k2));
                    arrayList.add(cec.E(pl.M(12.0f)));
                } else {
                    z = 0;
                }
                if (starGift != null) {
                    if (!starGift.can_upgrade || z4) {
                        arrayList.add(cec.C(-5, null));
                    } else {
                        arrayList.add(cec.C(-3, null));
                        int i5 = z4 ? 2131749792 : 2131749816;
                        Object[] objArr = new Object[1];
                        objArr[z] = Integer.valueOf((int) starGift.upgrade_stars);
                        cec i6 = cec.i(2, f5b.b1(z, qf6.a0(null, null, i5, objArr), 0.78f, null));
                        i6.M(laaVar.i2);
                        arrayList.add(i6);
                        if (z3) {
                            F2 = qf6.a0(null, null, j < 0 ? 2131750044 : 2131750043, str);
                        } else if (z2) {
                            F2 = qf6.a0(null, null, j < 0 ? 2131749811 : 2131749795, str);
                        } else {
                            if (z4) {
                                a02 = qf6.M0(2131749791, null);
                                i3 = 0;
                            } else {
                                i3 = 0;
                                a02 = qf6.a0(null, null, j >= 0 ? 2131749794 : 2131749810, str);
                            }
                            F2 = pl.F2(pl.P2(a02, -1, i3, new caa(laaVar, (byte) 2), null), true);
                        }
                        cec C = cec.C(-5, F2);
                        C.g = (z2 || z3) ? false : true;
                        arrayList.add(C);
                    }
                    cec i7 = cec.i(1, qf6.M0(z4 ? 2131750136 : 2131750141, null));
                    i7.M(laaVar.h2);
                    arrayList.add(i7);
                    if (z4) {
                        i2 = 2131750135;
                    } else if (j < 0) {
                        i2 = 2131750140;
                    } else {
                        i = 0;
                        a0 = qf6.a0(null, null, 2131750137, str);
                        arrayList.add(cec.C(-6, a0));
                        if (frameLayout != null) {
                            int i8 = starGift.gifts_per_round;
                            Object[] objArr2 = new Object[1];
                            objArr2[i] = Integer.valueOf(i8);
                            SpannableStringBuilder F22 = pl.F2(pl.P2(qf6.G(i8, "Gift2AuctionInfoLearnMore2", objArr2), -1, i, new caa(laaVar, (byte) 3), null), true);
                            arrayList.add(cec.j(-43, frameLayout));
                            arrayList.add(cec.C(-44, F22));
                        }
                    }
                    a0 = qf6.M0(i2, null);
                    i = 0;
                    arrayList.add(cec.C(-6, a0));
                    if (frameLayout != null) {
                    }
                } else {
                    if (M1 <= 0) {
                        arrayList.add(cec.C(-3, qf6.a0(null, null, 2131750069, str)));
                    }
                    if (zz4Var != null && (zz4Var.c != null || zz4Var.d != null)) {
                        cec i9 = cec.i(3, f5b.b1(false, qf6.a0(null, null, 2131750068, Integer.valueOf((int) zz4Var.g())), 0.78f, null));
                        i9.M(laaVar.j2);
                        arrayList.add(i9);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qf6.E(c3b.v(i4, false).m().amount, ','));
                        spannableStringBuilder.setSpan(new zdc(pl.o()), 0, spannableStringBuilder.length(), 33);
                        arrayList.add(cec.C(-7, TextUtils.concat(f5b.b1(false, qf6.V(null, null, 2131750067, spannableStringBuilder), 0.66f, null), " ", pl.G2(pl.P2(qf6.M0(2131750066, null), -1, 0, new caa(laaVar, (byte) 4), null), true, pl.M(2.6666667f), pl.M(1.0f)))));
                    }
                }
                if (laaVar.F1) {
                    Collections.reverse(arrayList);
                    break;
                }
                break;
            default:
                String str2 = (String) obj2;
                TL_stars.StarGift starGift2 = laaVar.T1;
                gaa gaaVar = laaVar.k2;
                if (!((Boolean) obj).booleanValue()) {
                    if (!"STARGIFT_USAGE_LIMITED".equalsIgnoreCase(str2)) {
                        if ("STARGIFT_USER_USAGE_LIMITED".equalsIgnoreCase(str2)) {
                            pl.v1(gaaVar);
                            laaVar.dismiss();
                            c41 U0 = laaVar.U0();
                            if (U0 != null && starGift2 != null && starGift2.limited_per_user) {
                                U0.R(starGift2.getDocument(), pl.U2(qf6.H(',', "Gift2PerUserLimit", starGift2.per_user_total))).j();
                                break;
                            }
                        }
                    } else {
                        pl.v1(gaaVar);
                        laaVar.dismiss();
                        c3b v = c3b.v(laaVar.P1, false);
                        int i10 = v.a;
                        if (starGift2 != null && v.D) {
                            starGift2.availability_remains = 0;
                            ArrayList arrayList2 = v.H;
                            int i11 = v.F;
                            long j2 = v.G;
                            pj7 a03 = pj7.a0(i10);
                            a03.a.b(new ci7(a03, arrayList2, i11, j2));
                            es7.f(i10).k(es7.J3, starGift2);
                            break;
                        }
                    }
                } else {
                    Runnable runnable = laaVar.X1;
                    if (runnable != null) {
                        runnable.run();
                    }
                    pl.v1(gaaVar);
                    laaVar.dismiss();
                }
                laaVar.f2.setLoading(false);
                break;
        }
    }
}
