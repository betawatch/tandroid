// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mfa implements vpc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xfa b;

    public /* synthetic */ mfa(xfa xfaVar, byte b) {
        this.a = b;
        this.b = xfaVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01ee  */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v6 */
    @Override // vpc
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
        xfa xfaVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                t25 t25Var = xfaVar.V1;
                FrameLayout frameLayout = xfaVar.g2;
                boolean z2 = xfaVar.R1;
                boolean z3 = xfaVar.S1;
                TL_stars.StarGift starGift = xfaVar.T1;
                String str = xfaVar.W1;
                boolean z4 = xfaVar.O1;
                int i4 = xfaVar.P1;
                pk7 u1 = pk7.u1(i4);
                long j = xfaVar.Q1;
                long O1 = u1.O1(j);
                arrayList.add(ykc.j(-1, xfaVar.Y1));
                if (O1 <= 0) {
                    z = 0;
                    arrayList.add(ykc.j(-2, xfaVar.k2));
                    arrayList.add(ykc.F(bm.M(12.0f)));
                } else {
                    z = 0;
                }
                if (starGift != null) {
                    if (!starGift.can_upgrade || z4) {
                        arrayList.add(ykc.D(-5, null));
                    } else {
                        arrayList.add(ykc.D(-3, null));
                        int i5 = z4 ? 2131749754 : 2131749778;
                        Object[] objArr = new Object[1];
                        objArr[z] = Integer.valueOf((int) starGift.upgrade_stars);
                        ykc i6 = ykc.i(2, fbb.c1(z, wi6.a0(null, null, i5, objArr), 0.78f, null));
                        i6.N(xfaVar.i2);
                        arrayList.add(i6);
                        if (z3) {
                            H2 = wi6.a0(null, null, j < 0 ? 2131750005 : 2131750004, str);
                        } else if (z2) {
                            H2 = wi6.a0(null, null, j < 0 ? 2131749773 : 2131749757, str);
                        } else {
                            if (z4) {
                                a02 = wi6.M0(2131749753, null);
                                i3 = 0;
                            } else {
                                i3 = 0;
                                a02 = wi6.a0(null, null, j >= 0 ? 2131749756 : 2131749772, str);
                            }
                            H2 = bm.H2(bm.R2(a02, -1, i3, new ofa(xfaVar, (byte) 2), null), true);
                        }
                        ykc D = ykc.D(-5, H2);
                        D.g = (z2 || z3) ? false : true;
                        arrayList.add(D);
                    }
                    ykc i7 = ykc.i(1, wi6.M0(z4 ? 2131750097 : 2131750102, null));
                    i7.N(xfaVar.h2);
                    arrayList.add(i7);
                    if (z4) {
                        i2 = 2131750096;
                    } else if (j < 0) {
                        i2 = 2131750101;
                    } else {
                        i = 0;
                        a0 = wi6.a0(null, null, 2131750098, str);
                        arrayList.add(ykc.D(-6, a0));
                        if (frameLayout != null) {
                            int i8 = starGift.gifts_per_round;
                            Object[] objArr2 = new Object[1];
                            objArr2[i] = Integer.valueOf(i8);
                            SpannableStringBuilder H22 = bm.H2(bm.R2(wi6.G(i8, "Gift2AuctionInfoLearnMore2", objArr2), -1, i, new ofa(xfaVar, (byte) 3), null), true);
                            arrayList.add(ykc.j(-43, frameLayout));
                            arrayList.add(ykc.D(-44, H22));
                        }
                    }
                    a0 = wi6.M0(i2, null);
                    i = 0;
                    arrayList.add(ykc.D(-6, a0));
                    if (frameLayout != null) {
                    }
                } else {
                    if (O1 <= 0) {
                        arrayList.add(ykc.D(-3, wi6.a0(null, null, 2131750030, str)));
                    }
                    if (t25Var != null && (t25Var.c != null || t25Var.d != null)) {
                        ykc i9 = ykc.i(3, fbb.c1(false, wi6.a0(null, null, 2131750029, Integer.valueOf((int) t25Var.g())), 0.78f, null));
                        i9.N(xfaVar.j2);
                        arrayList.add(i9);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(wi6.E(a9b.v(i4, false).m().amount, ','));
                        spannableStringBuilder.setSpan(new vkc(bm.o()), 0, spannableStringBuilder.length(), 33);
                        arrayList.add(ykc.D(-7, TextUtils.concat(fbb.c1(false, wi6.V(null, null, 2131750028, spannableStringBuilder), 0.66f, null), " ", bm.I2(bm.R2(wi6.M0(2131750027, null), -1, 0, new ofa(xfaVar, (byte) 4), null), true, bm.M(2.6666667f), bm.M(1.0f)))));
                    }
                }
                if (xfaVar.F1) {
                    Collections.reverse(arrayList);
                    break;
                }
                break;
            default:
                String str2 = (String) obj2;
                TL_stars.StarGift starGift2 = xfaVar.T1;
                sfa sfaVar = xfaVar.k2;
                if (!((Boolean) obj).booleanValue()) {
                    if (!"STARGIFT_USAGE_LIMITED".equalsIgnoreCase(str2)) {
                        if ("STARGIFT_USER_USAGE_LIMITED".equalsIgnoreCase(str2)) {
                            bm.x1(sfaVar);
                            xfaVar.dismiss();
                            j41 V0 = xfaVar.V0();
                            if (V0 != null && starGift2 != null && starGift2.limited_per_user) {
                                V0.R(starGift2.getDocument(), bm.W2(wi6.H(',', "Gift2PerUserLimit", starGift2.per_user_total))).j();
                                break;
                            }
                        }
                    } else {
                        bm.x1(sfaVar);
                        xfaVar.dismiss();
                        a9b v = a9b.v(xfaVar.P1, false);
                        int i10 = v.a;
                        if (starGift2 != null && v.D) {
                            starGift2.availability_remains = 0;
                            ArrayList arrayList2 = v.H;
                            int i11 = v.F;
                            long j2 = v.G;
                            en7 a03 = en7.a0(i10);
                            a03.a.b(new ul7(a03, arrayList2, i11, j2));
                            xw7.f(i10).k(239, starGift2);
                            break;
                        }
                    }
                } else {
                    Runnable runnable = xfaVar.X1;
                    if (runnable != null) {
                        runnable.run();
                    }
                    bm.x1(sfaVar);
                    xfaVar.dismiss();
                }
                xfaVar.f2.setLoading(false);
                break;
        }
    }
}
