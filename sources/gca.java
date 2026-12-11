// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gca implements qkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rca b;

    public /* synthetic */ gca(rca rcaVar, byte b) {
        this.a = b;
        this.b = rcaVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01ee  */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v6 */
    @Override // qkc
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
        rca rcaVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                r15 r15Var = rcaVar.V1;
                FrameLayout frameLayout = rcaVar.g2;
                boolean z2 = rcaVar.R1;
                boolean z3 = rcaVar.S1;
                TL_stars.StarGift starGift = rcaVar.T1;
                String str = rcaVar.W1;
                boolean z4 = rcaVar.O1;
                int i4 = rcaVar.P1;
                li7 s1 = li7.s1(i4);
                long j = rcaVar.Q1;
                long M1 = s1.M1(j);
                arrayList.add(ggc.j(-1, rcaVar.Y1));
                if (M1 <= 0) {
                    z = 0;
                    arrayList.add(ggc.j(-2, rcaVar.k2));
                    arrayList.add(ggc.E(am.M(12.0f)));
                } else {
                    z = 0;
                }
                if (starGift != null) {
                    if (!starGift.can_upgrade || z4) {
                        arrayList.add(ggc.C(-5, null));
                    } else {
                        arrayList.add(ggc.C(-3, null));
                        int i5 = z4 ? 2131749795 : 2131749819;
                        Object[] objArr = new Object[1];
                        objArr[z] = Integer.valueOf((int) starGift.upgrade_stars);
                        ggc i6 = ggc.i(2, t7b.c1(z, jh6.a0(null, null, i5, objArr), 0.78f, null));
                        i6.M(rcaVar.i2);
                        arrayList.add(i6);
                        if (z3) {
                            G2 = jh6.a0(null, null, j < 0 ? 2131750046 : 2131750045, str);
                        } else if (z2) {
                            G2 = jh6.a0(null, null, j < 0 ? 2131749814 : 2131749798, str);
                        } else {
                            if (z4) {
                                a02 = jh6.M0(2131749794, null);
                                i3 = 0;
                            } else {
                                i3 = 0;
                                a02 = jh6.a0(null, null, j >= 0 ? 2131749797 : 2131749813, str);
                            }
                            G2 = am.G2(am.Q2(a02, -1, i3, new ica(rcaVar, (byte) 2), null), true);
                        }
                        ggc C = ggc.C(-5, G2);
                        C.g = (z2 || z3) ? false : true;
                        arrayList.add(C);
                    }
                    ggc i7 = ggc.i(1, jh6.M0(z4 ? 2131750138 : 2131750143, null));
                    i7.M(rcaVar.h2);
                    arrayList.add(i7);
                    if (z4) {
                        i2 = 2131750137;
                    } else if (j < 0) {
                        i2 = 2131750142;
                    } else {
                        i = 0;
                        a0 = jh6.a0(null, null, 2131750139, str);
                        arrayList.add(ggc.C(-6, a0));
                        if (frameLayout != null) {
                            int i8 = starGift.gifts_per_round;
                            Object[] objArr2 = new Object[1];
                            objArr2[i] = Integer.valueOf(i8);
                            SpannableStringBuilder G22 = am.G2(am.Q2(jh6.G(i8, "Gift2AuctionInfoLearnMore2", objArr2), -1, i, new ica(rcaVar, (byte) 3), null), true);
                            arrayList.add(ggc.j(-43, frameLayout));
                            arrayList.add(ggc.C(-44, G22));
                        }
                    }
                    a0 = jh6.M0(i2, null);
                    i = 0;
                    arrayList.add(ggc.C(-6, a0));
                    if (frameLayout != null) {
                    }
                } else {
                    if (M1 <= 0) {
                        arrayList.add(ggc.C(-3, jh6.a0(null, null, 2131750071, str)));
                    }
                    if (r15Var != null && (r15Var.c != null || r15Var.d != null)) {
                        ggc i9 = ggc.i(3, t7b.c1(false, jh6.a0(null, null, 2131750070, Integer.valueOf((int) r15Var.g())), 0.78f, null));
                        i9.M(rcaVar.j2);
                        arrayList.add(i9);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(jh6.E(o5b.v(i4, false).m().amount, ','));
                        spannableStringBuilder.setSpan(new dgc(am.o()), 0, spannableStringBuilder.length(), 33);
                        arrayList.add(ggc.C(-7, TextUtils.concat(t7b.c1(false, jh6.V(null, null, 2131750069, spannableStringBuilder), 0.66f, null), " ", am.H2(am.Q2(jh6.M0(2131750068, null), -1, 0, new ica(rcaVar, (byte) 4), null), true, am.M(2.6666667f), am.M(1.0f)))));
                    }
                }
                if (rcaVar.F1) {
                    Collections.reverse(arrayList);
                    break;
                }
                break;
            default:
                String str2 = (String) obj2;
                TL_stars.StarGift starGift2 = rcaVar.T1;
                mca mcaVar = rcaVar.k2;
                if (!((Boolean) obj).booleanValue()) {
                    if (!"STARGIFT_USAGE_LIMITED".equalsIgnoreCase(str2)) {
                        if ("STARGIFT_USER_USAGE_LIMITED".equalsIgnoreCase(str2)) {
                            am.w1(mcaVar);
                            rcaVar.dismiss();
                            m41 U0 = rcaVar.U0();
                            if (U0 != null && starGift2 != null && starGift2.limited_per_user) {
                                U0.R(starGift2.getDocument(), am.V2(jh6.H(',', "Gift2PerUserLimit", starGift2.per_user_total))).j();
                                break;
                            }
                        }
                    } else {
                        am.w1(mcaVar);
                        rcaVar.dismiss();
                        o5b v = o5b.v(rcaVar.P1, false);
                        int i10 = v.a;
                        if (starGift2 != null && v.D) {
                            starGift2.availability_remains = 0;
                            ArrayList arrayList2 = v.H;
                            int i11 = v.F;
                            long j2 = v.G;
                            zk7 a03 = zk7.a0(i10);
                            a03.a.b(new mj7(a03, arrayList2, i11, j2));
                            ru7.f(i10).k(ru7.L3, starGift2);
                            break;
                        }
                    }
                } else {
                    Runnable runnable = rcaVar.X1;
                    if (runnable != null) {
                        runnable.run();
                    }
                    am.w1(mcaVar);
                    rcaVar.dismiss();
                }
                rcaVar.f2.setLoading(false);
                break;
        }
    }
}
