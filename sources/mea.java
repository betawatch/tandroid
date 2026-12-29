// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class mea implements nbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xea b;

    public /* synthetic */ mea(xea xeaVar, byte b) {
        this.a = b;
        this.b = xeaVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01ee  */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v6 */
    @Override // nbf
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
        CharSequence I2;
        byte b = this.a;
        xea xeaVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                p35 p35Var = xeaVar.Y1;
                FrameLayout frameLayout = xeaVar.j2;
                boolean z2 = xeaVar.U1;
                boolean z3 = xeaVar.V1;
                TL_stars.StarGift starGift = xeaVar.W1;
                String str = xeaVar.Z1;
                boolean z4 = xeaVar.R1;
                int i4 = xeaVar.S1;
                mk7 w1 = mk7.w1(i4);
                long j = xeaVar.T1;
                long Q1 = w1.Q1(j);
                arrayList.add(v6f.j(-1, xeaVar.b2));
                if (Q1 <= 0) {
                    z = 0;
                    arrayList.add(v6f.j(-2, xeaVar.n2));
                    arrayList.add(v6f.F(nm.M(12.0f)));
                } else {
                    z = 0;
                }
                if (starGift != null) {
                    if (!starGift.can_upgrade || z4) {
                        arrayList.add(v6f.D(-5, null));
                    } else {
                        arrayList.add(v6f.D(-3, null));
                        int i5 = z4 ? 2131749720 : 2131749744;
                        Object[] objArr = new Object[1];
                        objArr[z] = Integer.valueOf((int) starGift.upgrade_stars);
                        v6f i6 = v6f.i(2, l9b.j1(z, fj6.a0(null, null, i5, objArr), 0.78f, null));
                        i6.N(xeaVar.l2);
                        arrayList.add(i6);
                        if (z3) {
                            I2 = fj6.a0(null, null, j < 0 ? 2131749971 : 2131749970, str);
                        } else if (z2) {
                            I2 = fj6.a0(null, null, j < 0 ? 2131749739 : 2131749723, str);
                        } else {
                            if (z4) {
                                a02 = fj6.M0(2131749719, null);
                                i3 = 0;
                            } else {
                                i3 = 0;
                                a02 = fj6.a0(null, null, j >= 0 ? 2131749722 : 2131749738, str);
                            }
                            I2 = nm.I2(nm.S2(a02, -1, i3, new oea(xeaVar, (byte) 2), null), true);
                        }
                        v6f D = v6f.D(-5, I2);
                        D.g = (z2 || z3) ? false : true;
                        arrayList.add(D);
                    }
                    v6f i7 = v6f.i(1, fj6.M0(z4 ? 2131750063 : 2131750068, null));
                    i7.N(xeaVar.k2);
                    arrayList.add(i7);
                    if (z4) {
                        i2 = 2131750062;
                    } else if (j < 0) {
                        i2 = 2131750067;
                    } else {
                        i = 0;
                        a0 = fj6.a0(null, null, 2131750064, str);
                        arrayList.add(v6f.D(-6, a0));
                        if (frameLayout != null) {
                            int i8 = starGift.gifts_per_round;
                            Object[] objArr2 = new Object[1];
                            objArr2[i] = Integer.valueOf(i8);
                            SpannableStringBuilder I22 = nm.I2(nm.S2(fj6.G(i8, "Gift2AuctionInfoLearnMore2", objArr2), -1, i, new oea(xeaVar, (byte) 3), null), true);
                            arrayList.add(v6f.j(-43, frameLayout));
                            arrayList.add(v6f.D(-44, I22));
                        }
                    }
                    a0 = fj6.M0(i2, null);
                    i = 0;
                    arrayList.add(v6f.D(-6, a0));
                    if (frameLayout != null) {
                    }
                } else {
                    if (Q1 <= 0) {
                        arrayList.add(v6f.D(-3, fj6.a0(null, null, 2131749996, str)));
                    }
                    if (p35Var != null && p35Var.c != null) {
                        v6f i9 = v6f.i(3, l9b.j1(false, fj6.a0(null, null, 2131749995, Integer.valueOf((int) p35Var.g())), 0.78f, null));
                        i9.N(xeaVar.m2);
                        arrayList.add(i9);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fj6.E(h7b.v(i4, false).m().amount, ','));
                        spannableStringBuilder.setSpan(new s6f(nm.o()), 0, spannableStringBuilder.length(), 33);
                        arrayList.add(v6f.D(-7, TextUtils.concat(l9b.j1(false, fj6.V(null, null, 2131749994, spannableStringBuilder), 0.66f, null), " ", nm.J2(nm.S2(fj6.M0(2131749993, null), -1, 0, new oea(xeaVar, (byte) 4), null), true, nm.M(2.6666667f), nm.M(1.0f)))));
                    }
                }
                if (xeaVar.I1) {
                    Collections.reverse(arrayList);
                    break;
                }
                break;
            default:
                String str2 = (String) obj2;
                TL_stars.StarGift starGift2 = xeaVar.W1;
                sea seaVar = xeaVar.n2;
                if (!((Boolean) obj).booleanValue()) {
                    if (!"STARGIFT_USAGE_LIMITED".equalsIgnoreCase(str2)) {
                        if ("STARGIFT_USER_USAGE_LIMITED".equalsIgnoreCase(str2)) {
                            nm.x1(seaVar);
                            xeaVar.dismiss();
                            v41 V0 = xeaVar.V0();
                            if (V0 != null && starGift2 != null && starGift2.limited_per_user) {
                                V0.R(starGift2.getDocument(), nm.X2(fj6.H(',', "Gift2PerUserLimit", starGift2.per_user_total))).j();
                                break;
                            }
                        }
                    } else {
                        nm.x1(seaVar);
                        xeaVar.dismiss();
                        h7b v = h7b.v(xeaVar.S1, false);
                        int i10 = v.a;
                        if (starGift2 != null && v.D) {
                            starGift2.availability_remains = 0;
                            ArrayList arrayList2 = v.H;
                            int i11 = v.F;
                            long j2 = v.G;
                            cn7 c0 = cn7.c0(i10);
                            c0.a.b(new rl7(c0, arrayList2, i11, j2));
                            ex7.f(i10).k(ex7.O3, starGift2);
                            break;
                        }
                    }
                } else {
                    Runnable runnable = xeaVar.a2;
                    if (runnable != null) {
                        runnable.run();
                    }
                    nm.x1(seaVar);
                    xeaVar.dismiss();
                }
                xeaVar.i2.setLoading(false);
                break;
        }
    }
}
