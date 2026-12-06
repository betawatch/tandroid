// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class tba implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eca b;

    public /* synthetic */ tba(eca ecaVar, byte b) {
        this.a = b;
        this.b = ecaVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01ee  */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v6 */
    @Override // fkc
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
        eca ecaVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                n05 n05Var = ecaVar.V1;
                FrameLayout frameLayout = ecaVar.g2;
                boolean z2 = ecaVar.R1;
                boolean z3 = ecaVar.S1;
                TL_stars.StarGift starGift = ecaVar.T1;
                String str = ecaVar.W1;
                boolean z4 = ecaVar.O1;
                int i4 = ecaVar.P1;
                qh7 s1 = qh7.s1(i4);
                long j = ecaVar.Q1;
                long M1 = s1.M1(j);
                arrayList.add(yfc.j(-1, ecaVar.Y1));
                if (M1 <= 0) {
                    z = 0;
                    arrayList.add(yfc.j(-2, ecaVar.k2));
                    arrayList.add(yfc.E(ul.M(12.0f)));
                } else {
                    z = 0;
                }
                if (starGift != null) {
                    if (!starGift.can_upgrade || z4) {
                        arrayList.add(yfc.C(-5, null));
                    } else {
                        arrayList.add(yfc.C(-3, null));
                        int i5 = z4 ? 2131749793 : 2131749817;
                        Object[] objArr = new Object[1];
                        objArr[z] = Integer.valueOf((int) starGift.upgrade_stars);
                        yfc i6 = yfc.i(2, c7b.b1(z, fg6.a0(null, null, i5, objArr), 0.78f, null));
                        i6.M(ecaVar.i2);
                        arrayList.add(i6);
                        if (z3) {
                            F2 = fg6.a0(null, null, j < 0 ? 2131750045 : 2131750044, str);
                        } else if (z2) {
                            F2 = fg6.a0(null, null, j < 0 ? 2131749812 : 2131749796, str);
                        } else {
                            if (z4) {
                                a02 = fg6.M0(2131749792, null);
                                i3 = 0;
                            } else {
                                i3 = 0;
                                a02 = fg6.a0(null, null, j >= 0 ? 2131749795 : 2131749811, str);
                            }
                            F2 = ul.F2(ul.P2(a02, -1, i3, new vba(ecaVar, (byte) 2), null), true);
                        }
                        yfc C = yfc.C(-5, F2);
                        C.g = (z2 || z3) ? false : true;
                        arrayList.add(C);
                    }
                    yfc i7 = yfc.i(1, fg6.M0(z4 ? 2131750137 : 2131750142, null));
                    i7.M(ecaVar.h2);
                    arrayList.add(i7);
                    if (z4) {
                        i2 = 2131750136;
                    } else if (j < 0) {
                        i2 = 2131750141;
                    } else {
                        i = 0;
                        a0 = fg6.a0(null, null, 2131750138, str);
                        arrayList.add(yfc.C(-6, a0));
                        if (frameLayout != null) {
                            int i8 = starGift.gifts_per_round;
                            Object[] objArr2 = new Object[1];
                            objArr2[i] = Integer.valueOf(i8);
                            SpannableStringBuilder F22 = ul.F2(ul.P2(fg6.G(i8, "Gift2AuctionInfoLearnMore2", objArr2), -1, i, new vba(ecaVar, (byte) 3), null), true);
                            arrayList.add(yfc.j(-43, frameLayout));
                            arrayList.add(yfc.C(-44, F22));
                        }
                    }
                    a0 = fg6.M0(i2, null);
                    i = 0;
                    arrayList.add(yfc.C(-6, a0));
                    if (frameLayout != null) {
                    }
                } else {
                    if (M1 <= 0) {
                        arrayList.add(yfc.C(-3, fg6.a0(null, null, 2131750070, str)));
                    }
                    if (n05Var != null && (n05Var.c != null || n05Var.d != null)) {
                        yfc i9 = yfc.i(3, c7b.b1(false, fg6.a0(null, null, 2131750069, Integer.valueOf((int) n05Var.g())), 0.78f, null));
                        i9.M(ecaVar.j2);
                        arrayList.add(i9);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fg6.E(x4b.v(i4, false).m().amount, ','));
                        spannableStringBuilder.setSpan(new vfc(ul.o()), 0, spannableStringBuilder.length(), 33);
                        arrayList.add(yfc.C(-7, TextUtils.concat(c7b.b1(false, fg6.V(null, null, 2131750068, spannableStringBuilder), 0.66f, null), " ", ul.G2(ul.P2(fg6.M0(2131750067, null), -1, 0, new vba(ecaVar, (byte) 4), null), true, ul.M(2.6666667f), ul.M(1.0f)))));
                    }
                }
                if (ecaVar.F1) {
                    Collections.reverse(arrayList);
                    break;
                }
                break;
            default:
                String str2 = (String) obj2;
                TL_stars.StarGift starGift2 = ecaVar.T1;
                zba zbaVar = ecaVar.k2;
                if (!((Boolean) obj).booleanValue()) {
                    if (!"STARGIFT_USAGE_LIMITED".equalsIgnoreCase(str2)) {
                        if ("STARGIFT_USER_USAGE_LIMITED".equalsIgnoreCase(str2)) {
                            ul.v1(zbaVar);
                            ecaVar.dismiss();
                            h41 U0 = ecaVar.U0();
                            if (U0 != null && starGift2 != null && starGift2.limited_per_user) {
                                U0.R(starGift2.getDocument(), ul.U2(fg6.H(',', "Gift2PerUserLimit", starGift2.per_user_total))).j();
                                break;
                            }
                        }
                    } else {
                        ul.v1(zbaVar);
                        ecaVar.dismiss();
                        x4b v = x4b.v(ecaVar.P1, false);
                        int i10 = v.a;
                        if (starGift2 != null && v.D) {
                            starGift2.availability_remains = 0;
                            ArrayList arrayList2 = v.H;
                            int i11 = v.F;
                            long j2 = v.G;
                            gk7 a03 = gk7.a0(i10);
                            a03.a.b(new si7(a03, arrayList2, i11, j2));
                            yt7.f(i10).k(yt7.L3, starGift2);
                            break;
                        }
                    }
                } else {
                    Runnable runnable = ecaVar.X1;
                    if (runnable != null) {
                        runnable.run();
                    }
                    ul.v1(zbaVar);
                    ecaVar.dismiss();
                }
                ecaVar.f2.setLoading(false);
                break;
        }
    }
}
