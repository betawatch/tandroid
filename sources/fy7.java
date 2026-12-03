// default package

import android.content.Context;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.StrikethroughSpan;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class fy7 {
    public static final HashMap a = new HashMap();
    public static final int[] b = {3000, 3000, 4000, 5000, 10000, 15000, 30000, 60000};
    public static final int[] c = {5000, 10000, 15000, 30000, 60000, 120000, 180000, 300000};

    public static void a(jx7 jx7Var, String str, TL_stars.StarGiftAttribute starGiftAttribute) {
        if (starGiftAttribute == null) {
            return;
        }
        Integer[] numArr = new Integer[1];
        String u1 = p0b.u1(starGiftAttribute.rarity, numArr);
        dpb dpbVar = jx7Var.U1;
        String str2 = starGiftAttribute.name;
        if (TextUtils.isEmpty(u1)) {
            u1 = null;
        }
        dpbVar.f(str, str2, u1, null, numArr[0]);
    }

    public static void b(jx7 jx7Var, TL_stars.StarGift starGift) {
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) b3b.i(starGift.attributes, TL_stars.starGiftAttributeModel.class);
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) b3b.i(starGift.attributes, TL_stars.starGiftAttributePattern.class);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) b3b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        a(jx7Var, of6.M0(2131750340, null), stargiftattributemodel);
        a(jx7Var, of6.M0(2131750333, null), stargiftattributepattern);
        a(jx7Var, of6.M0(2131750341, null), stargiftattributebackdrop);
    }

    public static void c(jx7 jx7Var, long j, int i, rtb rtbVar) {
        dpb dpbVar = jx7Var.U1;
        if (i < 0) {
            return;
        }
        if (i > 0) {
            dpbVar.g(of6.M0(2131749528, null), TextUtils.concat(j(p(i, j)), " ", x51.b(h(i), null, rtbVar, null)), null, null);
        }
        dpbVar.g(of6.M0(2131749485, null), j(j - p(i, j)), null, null);
    }

    public static void d(final Context context, final int i, final TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, final TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, final rtb rtbVar, mxa mxaVar, b41 b41Var, final nxa nxaVar, final oxa oxaVar) {
        if (TextUtils.isEmpty(tL_starGiftUnique.slug)) {
            return;
        }
        final long e = xgc.h(i).e();
        final long j2 = (j == 0 || j == e) ? 0L : j;
        TLRPC.InputPeer j1 = j2 != 0 ? yg7.s1(i).j1(j2) : null;
        if (j2 == 0 || j1 != null) {
            final long j3 = tL_starGiftUnique.getResellAmount(wj.b).b;
            long A = c.D(i).A();
            if (A < j3 && i55.c(i)) {
                mxaVar.a(Boolean.TRUE);
                dy7 dy7Var = new dy7(mxaVar, A, j3, context, i, rtbVar, tL_starGiftUnique, j, tL_textWithEntities, z, b41Var, nxaVar, oxaVar);
                boolean z2 = d21.a;
                yw4 yw4Var = new yw4((Object) dy7Var, (byte) 4);
                TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
                tL_payments_getStarsRevenueStats.ton = true;
                tL_payments_getStarsRevenueStats.peer = new TLRPC.TL_inputPeerSelf();
                ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsRevenueStats, new ff(yw4Var, (byte) 29));
                return;
            }
            if (jx7.T0(context, i, rtbVar, j3, 2131749567)) {
                TL_stars.buyStarGiftOnchain buystargiftonchain = new TL_stars.buyStarGiftOnchain();
                buystargiftonchain.slug = tL_starGiftUnique.slug;
                buystargiftonchain.expected_amount = j3;
                buystargiftonchain.peer = j1;
                buystargiftonchain.message = tL_textWithEntities;
                buystargiftonchain.show_name = z;
                final String i2 = i(tL_starGiftUnique);
                q(context, i, buystargiftonchain, Boolean.valueOf(tL_starGiftUnique.fixed_sale), rtbVar, mxaVar, b41Var, new iic() { // from class: ey7
                    @Override // iic
                    public final void a(Object obj, Object obj2) {
                        String str;
                        j65 j65Var = (j65) obj;
                        Boolean bool = (Boolean) obj2;
                        boolean booleanValue = bool.booleanValue();
                        long j4 = j3;
                        Context context2 = context;
                        rtb rtbVar2 = rtbVar;
                        if (!booleanValue && j65Var.b != j4) {
                            fy7.s(context2, rtbVar2, of6.M0(fy7.f(bool, 2131749594, 2131749593, 2131749593), null), bool);
                            return;
                        }
                        j65Var.h = new TL_wallet.walletOnchainGiftActionBuy();
                        long j5 = j65Var.b;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                        j65Var.i = tL_starGiftUnique2;
                        int i3 = i;
                        jx7 jx7Var = new jx7(context2, i3, tL_starGiftUnique2, rtbVar2);
                        String M0 = of6.M0(2131749612, null);
                        int i4 = bool.booleanValue() ? 2131749613 : 2131749614;
                        String a0 = of6.a0(null, null, 2131749572, vj.j(j4, wj.b).d());
                        String str2 = i2;
                        jx7Var.b1(ol.T2(of6.a0(null, null, i4, str2, a0)), M0);
                        String M02 = of6.M0(2131749488, null);
                        SpannableStringBuilder m = fy7.m(j4);
                        dpb dpbVar = jx7Var.U1;
                        dpbVar.g(M02, m, null, null);
                        if (j5 > j4) {
                            dpbVar.g(of6.M0(2131749493, null), fy7.j(j5 - j4), null, null);
                        }
                        long j6 = j2;
                        if (j6 != 0) {
                            dpbVar.g(of6.M0(2131742657, null), uh3.k(i3, j6), null, null);
                            TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                            if (tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                str = null;
                            } else {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
                                s87.b(spannableStringBuilder, tL_textWithEntities2.entities, false, false, false, false, 0);
                                str = null;
                                dpbVar.g(of6.M0(2131748346, null), sx3.m(spannableStringBuilder, null, false, null, 0), null, null);
                            }
                        } else {
                            str = null;
                            dpbVar.g(of6.M0(2131749485, null), str2, null, null);
                        }
                        fy7.b(jx7Var, tL_starGiftUnique2);
                        jx7Var.Y0(of6.M0(2131749615, str));
                        jx7Var.l2 = 2131749567;
                        jx7Var.Z0(j65Var);
                        jx7Var.X0(new uz(nxaVar, tL_starGiftUnique2, j6, str2, i3), new wd2(tL_starGiftUnique2, str2, oxaVar, i3, j6, e), new ux7(context2, i3, rtbVar2, jx7Var, bool, (byte) 0));
                        jx7Var.show();
                    }
                });
            }
        }
    }

    public static void e(final Context context, final int i, final TL_stars.TL_starGiftUnique tL_starGiftUnique, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final rtb rtbVar, final mxa mxaVar, final b41 b41Var, final nxa nxaVar, final oxa oxaVar) {
        if (TextUtils.isEmpty(tL_starGiftUnique.slug) || j < 0) {
            return;
        }
        final long e = xgc.h(i).e();
        final long j2 = (j == 0 || j == e) ? 0L : j;
        final TLRPC.InputPeer j1 = j2 != 0 ? yg7.s1(i).j1(j2) : null;
        if (j2 == 0 || j1 != null) {
            String str = tL_starGiftUnique.slug;
            HashMap hashMap = a;
            Long l = (Long) hashMap.get(i + "_" + str);
            if (l != null) {
                if (SystemClock.elapsedRealtime() - l.longValue() <= 600000) {
                    s(context, rtbVar, of6.M0(2131749381, null), null);
                    return;
                }
                hashMap.remove(i + "_" + str);
            }
            final long a2 = tL_starGiftUnique.getResellAmount(wj.a).a();
            final String i2 = i(tL_starGiftUnique);
            r(i, tL_starGiftUnique, j1, tL_textWithEntities, z, 0L, mxaVar, new iic() { // from class: wx7
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r10v15 */
                /* JADX WARN: Type inference failed for: r10v4 */
                /* JADX WARN: Type inference failed for: r10v5, types: [cpb[], java.lang.String, mo2[], w51[]] */
                /* JADX WARN: Type inference failed for: r12v2, types: [cpb[], java.lang.String, w51[]] */
                @Override // iic
                public final void a(Object obj, Object obj2) {
                    String str2;
                    String str3;
                    ?? r10;
                    String a0;
                    char c2;
                    String str4;
                    j65 j65Var = (j65) obj;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                    final Context context2 = context;
                    final int i3 = i;
                    final rtb rtbVar2 = rtbVar;
                    b41 b41Var2 = b41Var;
                    final long j3 = j2;
                    if (j65Var == null) {
                        fy7.w(context2, i3, rtbVar2, b41Var2, tL_error, j3);
                        return;
                    }
                    if (jx7.T0(context2, i3, rtbVar2, j65Var.b, 2131749567)) {
                        long j4 = j65Var.b;
                        final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                        final jx7 jx7Var = new jx7(context2, i3, tL_starGiftUnique2, rtbVar2);
                        long j5 = a2;
                        String H = of6.H(',', "Stars", (int) j5);
                        String a02 = of6.a0(null, null, 2131749572, vj.j(j4, wj.b).d());
                        String M0 = of6.M0(2131749385, null);
                        String str5 = i2;
                        if (j3 != 0) {
                            Object[] objArr = {str5, H, a02, uh3.r(i3, j3)};
                            str2 = a02;
                            str3 = H;
                            r10 = 0;
                            a0 = of6.a0(null, null, 2131749386, objArr);
                        } else {
                            str2 = a02;
                            str3 = H;
                            r10 = 0;
                            a0 = of6.a0(null, null, 2131749387, str5, str3, str2);
                        }
                        jx7Var.b1(ol.T2(a0), M0);
                        String M02 = of6.M0(2131749488, r10);
                        SpannableStringBuilder b1 = e5b.b1(false, "⭐️ ".concat(of6.E(j5, ',')), 0.8f, r10);
                        dpb dpbVar = jx7Var.U1;
                        dpbVar.g(M02, b1, r10, r10);
                        dpbVar.g(of6.M0(2131749374, r10), fy7.m(j4), r10, r10);
                        TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                        if (j3 != 0) {
                            dpbVar.g(of6.M0(2131742657, r10), uh3.k(i3, j3), r10, r10);
                            if (tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                str4 = null;
                                c2 = 0;
                            } else {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
                                s87.b(spannableStringBuilder, tL_textWithEntities2.entities, false, false, false, false, 0);
                                str4 = null;
                                c2 = 0;
                                dpbVar.g(of6.M0(2131748346, null), sx3.m(spannableStringBuilder, null, false, null, 0), null, null);
                            }
                        } else {
                            ?? r12 = r10;
                            c2 = 0;
                            dpbVar.g(of6.M0(2131749485, r12), str5, r12, r12);
                            str4 = r12;
                        }
                        fy7.b(jx7Var, tL_starGiftUnique2);
                        Object[] objArr2 = new Object[1];
                        objArr2[c2] = str3;
                        jx7Var.a1(of6.a0(str4, str4, 2131749377, objArr2));
                        Object[] objArr3 = new Object[1];
                        objArr3[c2] = str2;
                        jx7Var.Y0(of6.a0(str4, str4, 2131749375, objArr3));
                        jx7Var.l2 = 2131749567;
                        jx7Var.Z0(j65Var);
                        TLRPC.InputPeer inputPeer = j1;
                        boolean z2 = z;
                        long j6 = j;
                        mxa mxaVar2 = mxaVar;
                        nxa nxaVar2 = nxaVar;
                        oxa oxaVar2 = oxaVar;
                        jx7Var.s2 = new zx7(i3, tL_starGiftUnique2, inputPeer, tL_textWithEntities2, z2, j4, jx7Var, context2, j6, rtbVar2, mxaVar2, b41Var2, nxaVar2, oxaVar2, j3);
                        final long j7 = e;
                        jx7Var.X0(new xd2(i3, tL_starGiftUnique2, j3, j7, nxaVar2, str5, (byte) 6), new pq2(i3, tL_starGiftUnique2, str5, oxaVar2), new pic() { // from class: ay7
                            @Override // pic
                            public final void a(Object obj3) {
                                String str6 = (String) obj3;
                                boolean equals = "WALLET_SEND_UNCERTAIN".equals(str6);
                                int i4 = i3;
                                long j8 = j3;
                                if (equals) {
                                    TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                    fy7.o(i4, tL_starGiftUnique3.slug, true);
                                    String str7 = tL_starGiftUnique3.slug;
                                    long j9 = j8 != 0 ? j8 : j7;
                                    ds7 f = ds7.f(i4);
                                    xx7 xx7Var = new xx7(new zr7[]{r5}, f);
                                    by7 by7Var = new by7(str7, i4, j9, xx7Var);
                                    f.a(by7Var, 1);
                                    ol.e3(xx7Var, 600000L);
                                }
                                fy7.w(context2, i4, rtbVar2, jx7Var.j(), str6, j8);
                            }
                        });
                        jx7Var.show();
                    }
                }
            });
        }
    }

    public static int f(Boolean bool, int i, int i2, int i3) {
        return bool == null ? i3 : bool.booleanValue() ? i2 : i;
    }

    public static int g(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique == null || (tL_starGiftUnique.flags & TLObject.FLAG_20) == 0 || (i = tL_starGiftUnique.fee_bps) < 0) {
            return -1;
        }
        return i;
    }

    public static String h(int i) {
        StringBuilder sb = new StringBuilder();
        BigDecimal movePointLeft = new BigDecimal(i).movePointLeft(2);
        sb.append((movePointLeft.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : movePointLeft.stripTrailingZeros()).toPlainString());
        sb.append("%");
        return sb.toString();
    }

    public static String i(TL_stars.StarGift starGift) {
        StringBuilder sb = new StringBuilder();
        sb.append(starGift.title);
        sb.append(" #");
        return my6.m(starGift.num, ',', sb);
    }

    public static SpannableStringBuilder j(long j) {
        return e5b.b1(true, "⭐️ ".concat(vj.j(j, wj.b).d()), 0.8f, null);
    }

    public static SpannableStringBuilder k(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(j(j));
        spannableStringBuilder.setSpan(new StrikethroughSpan(), TextUtils.indexOf((CharSequence) spannableStringBuilder, ' ') + 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static String l(long j) {
        return of6.a0(null, null, 2131749572, c.s(j, false));
    }

    public static SpannableStringBuilder m(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(j(j));
        String x = x(j);
        if (x != null) {
            spannableStringBuilder.append((CharSequence) " (~").append((CharSequence) x).append((CharSequence) ")");
        }
        return spannableStringBuilder;
    }

    public static boolean n(TL_stars.StarGift starGift) {
        ArrayList<TL_stars.StarsAmount> arrayList;
        return (!y(starGift) || (arrayList = starGift.resell_amount) == null || arrayList.isEmpty()) ? false : true;
    }

    public static void o(int i, String str, boolean z) {
        HashMap hashMap = a;
        if (z) {
            hashMap.put(i + "_" + str, Long.valueOf(SystemClock.elapsedRealtime()));
            return;
        }
        hashMap.remove(i + "_" + str);
    }

    public static long p(int i, long j) {
        if (j <= 0 || i <= 0) {
            return 0L;
        }
        long j2 = i;
        return (((j % 10000) * j2) / 10000) + ((j / 10000) * j2);
    }

    public static void q(Context context, int i, TLMethod tLMethod, Boolean bool, rtb rtbVar, pic picVar, b41 b41Var, iic iicVar) {
        picVar.a(Boolean.TRUE);
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new pc((byte) 0), new tl4(picVar, context, i, rtbVar, b41Var, bool, iicVar));
    }

    public static void r(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.InputPeer inputPeer, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, long j, mxa mxaVar, iic iicVar) {
        TL_stars.buyStarGiftOnchain buystargiftonchain = new TL_stars.buyStarGiftOnchain();
        buystargiftonchain.slug = tL_starGiftUnique.slug;
        buystargiftonchain.expected_amount = j;
        buystargiftonchain.peer = inputPeer;
        buystargiftonchain.message = tL_textWithEntities;
        buystargiftonchain.show_name = z;
        if (mxaVar != null) {
            mxaVar.a(Boolean.TRUE);
        }
        ConnectionsManager.getInstance(i).sendRequestTyped(buystargiftonchain, new pc((byte) 0), new p((Object) mxaVar, (Object) iicVar, (Object) tL_starGiftUnique, (byte) 24), 2);
    }

    public static void s(Context context, rtb rtbVar, String str, Boolean bool) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, context);
        String M0 = of6.M0(bool == null ? R.string.AppName : bool.booleanValue() ? 2131749579 : 2131749580, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = str;
        z00.u(null, 2131747545, alertDialog$Builder, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x028b A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void t(Context context, int i, rtb rtbVar, b41 b41Var, String str, Boolean bool) {
        byte b2;
        boolean z;
        String M0;
        str.getClass();
        b2 = 2;
        z = true;
        switch (str) {
            case "STARGIFT_ONCHAIN_OFFER_INTENT_CONFLICT":
                M0 = of6.M0(2131749551, null);
                if (!z && b41Var != null) {
                    b41Var.t(M0, rtbVar).j();
                    break;
                } else {
                    s(context, rtbVar, M0, bool);
                    break;
                }
            case "STARGIFT_ONCHAIN_OFFER_ALREADY_ACTIVE":
                M0 = of6.M0(2131749553, null);
                if (!z) {
                }
                s(context, rtbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_ITEM_NOT_FOUND":
            case "STARGIFT_ONCHAIN_NOT_FOR_SALE":
                M0 = of6.M0(f(bool, 2131749601, 2131749600, 2131749600), null);
                if (!z) {
                }
                s(context, rtbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SALE_ACTIVE":
                M0 = of6.M0(f(bool, 2131749590, 2131749589, 2131749589), null);
                if (!z) {
                }
                s(context, rtbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_PRICE_INVALID":
                sr srVar = yg7.s1(i).l4;
                long f = srVar.q.f();
                long f2 = srVar.r.f();
                M0 = (f <= 0 || f2 <= f) ? of6.M0(2131749592, null) : of6.a0(null, null, 2131749591, l(f), l(f2));
                z = false;
                if (!z) {
                }
                s(context, rtbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SALE_INACTIVE":
                M0 = of6.M0(f(bool, 2131749586, 2131749585, 2131749585), null);
                if (!z) {
                }
                s(context, rtbVar, M0, bool);
                break;
            case "WALLET_UNLOCK_FAILED":
            case "LOCAL_STORAGE_ERROR":
                M0 = of6.M0(2131742760, null);
                if (!z) {
                }
                s(context, rtbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SALE_DISABLED":
                M0 = of6.M0(f(bool, 2131749588, 2131749587, 2131749587), null);
                z = false;
                if (!z) {
                }
                s(context, rtbVar, M0, bool);
                break;
            case "WALLET_SEND_UNCERTAIN":
                M0 = of6.M0(2131749581, null);
                z = false;
                if (!z) {
                }
                s(context, rtbVar, M0, bool);
                break;
            case "WALLET_CREATING":
                M0 = of6.M0(2131749576, null);
                if (!z) {
                }
                s(context, rtbVar, M0, bool);
                break;
            case "WALLET_SEND_FAILED":
            case "WALLET_TRANSFER_SEND_FAILED":
                M0 = of6.M0(2131749582, null);
                z = false;
                if (!z) {
                }
                s(context, rtbVar, M0, bool);
                break;
            case "TRANSACTION_CREATION_FAILED":
                M0 = of6.M0(2131749578, null);
                if (!z) {
                }
                s(context, rtbVar, M0, bool);
                break;
            case "PEER_INVALID":
                M0 = of6.M0(f(bool, 2131749603, 2131749602, 2131749602), null);
                z = false;
                if (!z) {
                }
                s(context, rtbVar, M0, bool);
                break;
            case "WALLET_UNSUPPORTED_SEND_MODE":
                M0 = of6.M0(2131749577, null);
                z = false;
                if (!z) {
                }
                s(context, rtbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_NOT_OWNER":
                M0 = of6.M0(f(bool, 2131749597, 2131749596, 2131749597), null);
                z = false;
                if (!z) {
                }
                s(context, rtbVar, M0, bool);
                break;
            case "PASSCODE_FAILED":
            case "WALLET_SEND_CANCELLED":
                break;
            case "STARGIFT_ONCHAIN_NOT_MINTED":
                M0 = of6.M0(f(bool, 2131749599, 2131749598, 2131749598), null);
                z = false;
                if (!z) {
                }
                s(context, rtbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_OFFER_NOT_ACTIVE":
                M0 = of6.M0(2131749595, null);
                if (!z) {
                }
                s(context, rtbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SELF_PURCHASE":
                M0 = of6.M0(f(bool, 2131749584, 2131749583, 2131749583), null);
                z = false;
                if (!z) {
                }
                s(context, rtbVar, M0, bool);
                break;
            case "WALLET_UNAVAILABLE":
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, context);
                String M02 = of6.M0(2131749462, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = M02;
                pdVar.U = of6.M0(f(bool, 2131749575, 2131749574, 2131749574), null);
                alertDialog$Builder.g(of6.M0(2131752562, null), null);
                alertDialog$Builder.j(of6.M0(2131749497, null), new qt7(b2));
                alertDialog$Builder.o();
                break;
            case "STARGIFT_ONCHAIN_PRICE_CHANGED":
                M0 = of6.M0(f(bool, 2131749594, 2131749593, 2131749593), null);
                z = false;
                if (!z) {
                }
                s(context, rtbVar, M0, bool);
                break;
            default:
                if (b41Var == null) {
                    b41.c0(str);
                    break;
                } else {
                    b41Var.f0(str, false);
                    break;
                }
        }
    }

    public static void u(Context context, int i, rtb rtbVar, b41 b41Var, TLRPC.TL_error tL_error, Boolean bool) {
        String str;
        if (tL_error == null || (str = tL_error.text) == null) {
            str = "NULL_ERROR";
        }
        t(context, i, rtbVar, b41Var, str, bool);
    }

    public static void v(TL_stars.StarGift starGift, String str) {
        ol.d3(new rp7(starGift, str, (byte) 16));
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void w(Context context, int i, rtb rtbVar, b41 b41Var, Object obj, long j) {
        String str;
        String str2;
        if (obj instanceof TLRPC.TL_error) {
            str2 = ((TLRPC.TL_error) obj).text;
        } else {
            if (!(obj instanceof String)) {
                str = null;
                if (str != null) {
                    t(context, i, rtbVar, b41Var, "NULL_ERROR", null);
                    return;
                }
                switch (str) {
                    case "USER_DISALLOWED_STARGIFTS":
                        s(context, rtbVar, of6.a0(null, null, 2131749383, j != 0 ? uh3.r(i, j) : ""), null);
                        break;
                    case "STARGIFT_NOT_FOUND":
                    case "STARGIFT_RESELL_NOT_ALLOWED":
                        if (b41Var == null) {
                            s(context, rtbVar, of6.M0(2131749382, null), null);
                            break;
                        } else {
                            ttb.x(null, 2131749382, b41Var, rtbVar);
                            break;
                        }
                    case "STARGIFT_ONCHAIN_SALE_DISABLED":
                        s(context, rtbVar, of6.M0(2131749384, null), null);
                        break;
                    case "PEER_INVALID":
                        s(context, rtbVar, of6.M0(2131749378, null), null);
                        break;
                    case "STARGIFT_ONCHAIN_PRICE_CHANGED":
                        s(context, rtbVar, of6.M0(2131749379, null), null);
                        break;
                    case "STARGIFT_MESSAGE_INVALID":
                        s(context, rtbVar, of6.M0(2131749380, null), null);
                        break;
                    default:
                        t(context, i, rtbVar, b41Var, str, null);
                        break;
                }
                return;
            }
            str2 = (String) obj;
        }
        str = str2;
        if (str != null) {
        }
    }

    public static String x(long j) {
        double f = vj.j(j, wj.b).f();
        if (f <= 0.0d) {
            return null;
        }
        aj0.h();
        return aj0.f("USD", 2, (long) (f * 100.0d), false);
    }

    public static boolean y(TL_stars.StarGift starGift) {
        if (!(starGift instanceof TL_stars.TL_starGiftUnique)) {
            return false;
        }
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
        return tL_starGiftUnique.onchain_sale || tL_starGiftUnique.fixed_sale;
    }
}
