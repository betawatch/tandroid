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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class lw7 {
    public static final HashMap a = new HashMap();
    public static final int[] b = {3000, 3000, 4000, 5000, 10000, 15000, 30000, 60000};
    public static final int[] c = {5000, 10000, 15000, 30000, 60000, 120000, 180000, 300000};

    public static void a(pv7 pv7Var, String str, TL_stars.StarGiftAttribute starGiftAttribute) {
        if (starGiftAttribute == null) {
            return;
        }
        Integer[] numArr = new Integer[1];
        String A1 = sya.A1(starGiftAttribute.rarity, numArr);
        fnb fnbVar = pv7Var.Y1;
        String str2 = starGiftAttribute.name;
        if (TextUtils.isEmpty(A1)) {
            A1 = null;
        }
        fnbVar.f(str, str2, A1, null, numArr[0]);
    }

    public static void b(pv7 pv7Var, TL_stars.StarGift starGift) {
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) e1b.i(starGift.attributes, TL_stars.starGiftAttributeModel.class);
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) e1b.i(starGift.attributes, TL_stars.starGiftAttributePattern.class);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) e1b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        a(pv7Var, xd6.M0(2131750340, null), stargiftattributemodel);
        a(pv7Var, xd6.M0(2131750333, null), stargiftattributepattern);
        a(pv7Var, xd6.M0(2131750341, null), stargiftattributebackdrop);
    }

    public static void c(pv7 pv7Var, long j, int i, trb trbVar) {
        fnb fnbVar = pv7Var.Y1;
        if (i < 0) {
            return;
        }
        if (i > 0) {
            fnbVar.g(xd6.M0(2131749528, null), TextUtils.concat(j(p(i, j)), " ", a51.b(h(i), null, trbVar, null)), null, null);
        }
        fnbVar.g(xd6.M0(2131749485, null), j(j - p(i, j)), null, null);
    }

    public static void d(final Context context, final int i, final TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, final TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, final trb trbVar, pva pvaVar, e31 e31Var, final qva qvaVar, final rva rvaVar) {
        if (TextUtils.isEmpty(tL_starGiftUnique.slug)) {
            return;
        }
        final long e = wec.h(i).e();
        final long j2 = (j == 0 || j == e) ? 0L : j;
        TLRPC.InputPeer j1 = j2 != 0 ? ef7.s1(i).j1(j2) : null;
        if (j2 == 0 || j1 != null) {
            final long j3 = tL_starGiftUnique.getResellAmount(pj.b).b;
            long A = c.D(i).A();
            if (A < j3 && r35.c(i)) {
                pvaVar.a(Boolean.TRUE);
                jw7 jw7Var = new jw7(pvaVar, A, j3, context, i, trbVar, tL_starGiftUnique, j, tL_textWithEntities, z, e31Var, qvaVar, rvaVar);
                boolean z2 = g11.a;
                iv4 iv4Var = new iv4((Object) jw7Var, (byte) 4);
                TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
                tL_payments_getStarsRevenueStats.ton = true;
                tL_payments_getStarsRevenueStats.peer = new TLRPC.TL_inputPeerSelf();
                ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsRevenueStats, new ye(iv4Var, (byte) 29));
                return;
            }
            if (pv7.Z0(context, i, trbVar, j3, 2131749567)) {
                TL_stars.buyStarGiftOnchain buystargiftonchain = new TL_stars.buyStarGiftOnchain();
                buystargiftonchain.slug = tL_starGiftUnique.slug;
                buystargiftonchain.expected_amount = j3;
                buystargiftonchain.peer = j1;
                buystargiftonchain.message = tL_textWithEntities;
                buystargiftonchain.show_name = z;
                final String i2 = i(tL_starGiftUnique);
                q(context, i, buystargiftonchain, Boolean.valueOf(tL_starGiftUnique.fixed_sale), trbVar, pvaVar, e31Var, new ggc() { // from class: kw7
                    @Override // ggc
                    public final void a(Object obj, Object obj2) {
                        String str;
                        s45 s45Var = (s45) obj;
                        Boolean bool = (Boolean) obj2;
                        boolean booleanValue = bool.booleanValue();
                        long j4 = j3;
                        Context context2 = context;
                        trb trbVar2 = trbVar;
                        if (!booleanValue && s45Var.b != j4) {
                            lw7.s(context2, trbVar2, xd6.M0(lw7.f(bool, 2131749594, 2131749593, 2131749593), null), bool);
                            return;
                        }
                        s45Var.h = new TL_wallet.walletOnchainGiftActionBuy();
                        long j5 = s45Var.b;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                        s45Var.i = tL_starGiftUnique2;
                        int i3 = i;
                        pv7 pv7Var = new pv7(context2, i3, tL_starGiftUnique2, trbVar2);
                        String M0 = xd6.M0(2131749612, null);
                        int i4 = bool.booleanValue() ? 2131749613 : 2131749614;
                        String a0 = xd6.a0(null, null, 2131749572, oj.j(j4, pj.b).d());
                        String str2 = i2;
                        pv7Var.h1(hl.T2(xd6.a0(null, null, i4, str2, a0)), M0);
                        String M02 = xd6.M0(2131749488, null);
                        SpannableStringBuilder m = lw7.m(j4);
                        fnb fnbVar = pv7Var.Y1;
                        fnbVar.g(M02, m, null, null);
                        if (j5 > j4) {
                            fnbVar.g(xd6.M0(2131749493, null), lw7.j(j5 - j4), null, null);
                        }
                        long j6 = j2;
                        if (j6 != 0) {
                            fnbVar.g(xd6.M0(2131742663, null), ig3.k(i3, j6), null, null);
                            TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                            if (tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                str = null;
                            } else {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
                                a77.b(spannableStringBuilder, tL_textWithEntities2.entities, false, false, false, false, 0);
                                str = null;
                                fnbVar.g(xd6.M0(2131748349, null), bw3.m(spannableStringBuilder, null, false, null, 0), null, null);
                            }
                        } else {
                            str = null;
                            fnbVar.g(xd6.M0(2131749485, null), str2, null, null);
                        }
                        lw7.b(pv7Var, tL_starGiftUnique2);
                        pv7Var.e1(xd6.M0(2131749615, str));
                        pv7Var.p2 = 2131749567;
                        pv7Var.f1(s45Var);
                        pv7Var.d1(new vy(qvaVar, tL_starGiftUnique2, j6, str2, i3), new qc2(tL_starGiftUnique2, str2, rvaVar, i3, j6, e), new aw7(context2, i3, trbVar2, pv7Var, bool, (byte) 0));
                        pv7Var.show();
                    }
                });
            }
        }
    }

    public static void e(final Context context, final int i, final TL_stars.TL_starGiftUnique tL_starGiftUnique, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final trb trbVar, final pva pvaVar, final e31 e31Var, final qva qvaVar, final rva rvaVar) {
        if (TextUtils.isEmpty(tL_starGiftUnique.slug) || j < 0) {
            return;
        }
        final long e = wec.h(i).e();
        final long j2 = (j == 0 || j == e) ? 0L : j;
        final TLRPC.InputPeer j1 = j2 != 0 ? ef7.s1(i).j1(j2) : null;
        if (j2 == 0 || j1 != null) {
            String str = tL_starGiftUnique.slug;
            HashMap hashMap = a;
            Long l = (Long) hashMap.get(i + "_" + str);
            if (l != null) {
                if (SystemClock.elapsedRealtime() - l.longValue() <= 600000) {
                    s(context, trbVar, xd6.M0(2131749381, null), null);
                    return;
                }
                hashMap.remove(i + "_" + str);
            }
            final long a2 = tL_starGiftUnique.getResellAmount(pj.a).a();
            final String i2 = i(tL_starGiftUnique);
            r(i, tL_starGiftUnique, j1, tL_textWithEntities, z, 0L, pvaVar, new ggc() { // from class: cw7
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r10v15 */
                /* JADX WARN: Type inference failed for: r10v4 */
                /* JADX WARN: Type inference failed for: r10v5, types: [enb[], gn2[], java.lang.String, z41[]] */
                /* JADX WARN: Type inference failed for: r12v2, types: [enb[], java.lang.String, z41[]] */
                @Override // ggc
                public final void a(Object obj, Object obj2) {
                    String str2;
                    String str3;
                    ?? r10;
                    String a0;
                    char c2;
                    String str4;
                    s45 s45Var = (s45) obj;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                    final Context context2 = context;
                    final int i3 = i;
                    final trb trbVar2 = trbVar;
                    e31 e31Var2 = e31Var;
                    final long j3 = j2;
                    if (s45Var == null) {
                        lw7.w(context2, i3, trbVar2, e31Var2, tL_error, j3);
                        return;
                    }
                    if (pv7.Z0(context2, i3, trbVar2, s45Var.b, 2131749567)) {
                        long j4 = s45Var.b;
                        final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                        final pv7 pv7Var = new pv7(context2, i3, tL_starGiftUnique2, trbVar2);
                        long j5 = a2;
                        String H = xd6.H(',', "Stars", (int) j5);
                        String a02 = xd6.a0(null, null, 2131749572, oj.j(j4, pj.b).d());
                        String M0 = xd6.M0(2131749385, null);
                        String str5 = i2;
                        if (j3 != 0) {
                            Object[] objArr = {str5, H, a02, ig3.r(i3, j3)};
                            str2 = a02;
                            str3 = H;
                            r10 = 0;
                            a0 = xd6.a0(null, null, 2131749386, objArr);
                        } else {
                            str2 = a02;
                            str3 = H;
                            r10 = 0;
                            a0 = xd6.a0(null, null, 2131749387, str5, str3, str2);
                        }
                        pv7Var.h1(hl.T2(a0), M0);
                        String M02 = xd6.M0(2131749488, r10);
                        SpannableStringBuilder a1 = h3b.a1(false, "⭐️ ".concat(xd6.E(j5, ',')), 0.8f, r10);
                        fnb fnbVar = pv7Var.Y1;
                        fnbVar.g(M02, a1, r10, r10);
                        fnbVar.g(xd6.M0(2131749374, r10), lw7.m(j4), r10, r10);
                        TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                        if (j3 != 0) {
                            fnbVar.g(xd6.M0(2131742663, r10), ig3.k(i3, j3), r10, r10);
                            if (tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                str4 = null;
                                c2 = 0;
                            } else {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
                                a77.b(spannableStringBuilder, tL_textWithEntities2.entities, false, false, false, false, 0);
                                str4 = null;
                                c2 = 0;
                                fnbVar.g(xd6.M0(2131748349, null), bw3.m(spannableStringBuilder, null, false, null, 0), null, null);
                            }
                        } else {
                            ?? r12 = r10;
                            c2 = 0;
                            fnbVar.g(xd6.M0(2131749485, r12), str5, r12, r12);
                            str4 = r12;
                        }
                        lw7.b(pv7Var, tL_starGiftUnique2);
                        Object[] objArr2 = new Object[1];
                        objArr2[c2] = str3;
                        pv7Var.g1(xd6.a0(str4, str4, 2131749377, objArr2));
                        Object[] objArr3 = new Object[1];
                        objArr3[c2] = str2;
                        pv7Var.e1(xd6.a0(str4, str4, 2131749375, objArr3));
                        pv7Var.p2 = 2131749567;
                        pv7Var.f1(s45Var);
                        TLRPC.InputPeer inputPeer = j1;
                        boolean z2 = z;
                        long j6 = j;
                        pva pvaVar2 = pvaVar;
                        qva qvaVar2 = qvaVar;
                        rva rvaVar2 = rvaVar;
                        pv7Var.w2 = new fw7(i3, tL_starGiftUnique2, inputPeer, tL_textWithEntities2, z2, j4, pv7Var, context2, j6, trbVar2, pvaVar2, e31Var2, qvaVar2, rvaVar2, j3);
                        final long j7 = e;
                        pv7Var.d1(new rc2(i3, tL_starGiftUnique2, j3, j7, qvaVar2, str5, (byte) 6), new jp2(i3, tL_starGiftUnique2, str5, rvaVar2), new ngc() { // from class: gw7
                            @Override // ngc
                            public final void a(Object obj3) {
                                String str6 = (String) obj3;
                                boolean equals = "WALLET_SEND_UNCERTAIN".equals(str6);
                                int i4 = i3;
                                long j8 = j3;
                                if (equals) {
                                    TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                    lw7.o(i4, tL_starGiftUnique3.slug, true);
                                    String str7 = tL_starGiftUnique3.slug;
                                    long j9 = j8 != 0 ? j8 : j7;
                                    lq7 f = lq7.f(i4);
                                    dw7 dw7Var = new dw7(new hq7[]{r5}, f);
                                    hw7 hw7Var = new hw7(str7, i4, j9, dw7Var);
                                    f.a(hw7Var, 1);
                                    hl.e3(dw7Var, 600000L);
                                }
                                lw7.w(context2, i4, trbVar2, pv7Var.j(), str6, j8);
                            }
                        });
                        pv7Var.show();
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
        return uv6.m(starGift.num, ',', sb);
    }

    public static SpannableStringBuilder j(long j) {
        return h3b.a1(true, "⭐️ ".concat(oj.j(j, pj.b).d()), 0.8f, null);
    }

    public static SpannableStringBuilder k(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(j(j));
        spannableStringBuilder.setSpan(new StrikethroughSpan(), TextUtils.indexOf((CharSequence) spannableStringBuilder, ' ') + 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static String l(long j) {
        return xd6.a0(null, null, 2131749572, c.s(j, false));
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

    public static void q(Context context, int i, TLMethod tLMethod, Boolean bool, trb trbVar, ngc ngcVar, e31 e31Var, ggc ggcVar) {
        ngcVar.a(Boolean.TRUE);
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new ic((byte) 0), new ek4(ngcVar, context, i, trbVar, e31Var, bool, ggcVar));
    }

    public static void r(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.InputPeer inputPeer, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, long j, pva pvaVar, ggc ggcVar) {
        TL_stars.buyStarGiftOnchain buystargiftonchain = new TL_stars.buyStarGiftOnchain();
        buystargiftonchain.slug = tL_starGiftUnique.slug;
        buystargiftonchain.expected_amount = j;
        buystargiftonchain.peer = inputPeer;
        buystargiftonchain.message = tL_textWithEntities;
        buystargiftonchain.show_name = z;
        if (pvaVar != null) {
            pvaVar.a(Boolean.TRUE);
        }
        ConnectionsManager.getInstance(i).sendRequestTyped(buystargiftonchain, new ic((byte) 0), new p((Object) pvaVar, (Object) ggcVar, (Object) tL_starGiftUnique, (byte) 24), 2);
    }

    public static void s(Context context, trb trbVar, String str, Boolean bool) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar, context);
        String M0 = xd6.M0(bool == null ? R.string.AppName : bool.booleanValue() ? 2131749579 : 2131749580, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        idVar.U = str;
        b00.u(null, 2131747550, alertDialog$Builder, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x0296 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void t(Context context, int i, trb trbVar, e31 e31Var, String str, Boolean bool) {
        byte b2;
        boolean z;
        String M0;
        str.getClass();
        b2 = 3;
        z = true;
        switch (str) {
            case "STARGIFT_ONCHAIN_OFFER_INTENT_CONFLICT":
                M0 = xd6.M0(2131749551, null);
                if (!z && e31Var != null) {
                    e31Var.t(M0, trbVar).j();
                    break;
                } else {
                    s(context, trbVar, M0, bool);
                    break;
                }
            case "STARGIFT_ONCHAIN_OFFER_ALREADY_ACTIVE":
                M0 = xd6.M0(2131749553, null);
                if (!z) {
                }
                s(context, trbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_ITEM_NOT_FOUND":
            case "STARGIFT_ONCHAIN_NOT_FOR_SALE":
                M0 = xd6.M0(f(bool, 2131749601, 2131749600, 2131749600), null);
                if (!z) {
                }
                s(context, trbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SALE_ACTIVE":
                M0 = xd6.M0(f(bool, 2131749590, 2131749589, 2131749589), null);
                if (!z) {
                }
                s(context, trbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_PRICE_INVALID":
                gr grVar = ef7.s1(i).l4;
                long f = grVar.q.f();
                long f2 = grVar.r.f();
                M0 = (f <= 0 || f2 <= f) ? xd6.M0(2131749592, null) : xd6.a0(null, null, 2131749591, l(f), l(f2));
                z = false;
                if (!z) {
                }
                s(context, trbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SALE_INACTIVE":
                M0 = xd6.M0(f(bool, 2131749586, 2131749585, 2131749585), null);
                if (!z) {
                }
                s(context, trbVar, M0, bool);
                break;
            case "WALLET_UNLOCK_FAILED":
            case "LOCAL_STORAGE_ERROR":
                M0 = xd6.M0(2131742766, null);
                if (!z) {
                }
                s(context, trbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SALE_DISABLED":
                M0 = xd6.M0(f(bool, 2131749588, 2131749587, 2131749587), null);
                z = false;
                if (!z) {
                }
                s(context, trbVar, M0, bool);
                break;
            case "WALLET_SEND_UNCERTAIN":
                M0 = xd6.M0(2131749581, null);
                z = false;
                if (!z) {
                }
                s(context, trbVar, M0, bool);
                break;
            case "WALLET_CREATING":
                M0 = xd6.M0(2131749576, null);
                if (!z) {
                }
                s(context, trbVar, M0, bool);
                break;
            case "WALLET_SEND_FAILED":
            case "WALLET_TRANSFER_SEND_FAILED":
                M0 = xd6.M0(2131749582, null);
                z = false;
                if (!z) {
                }
                s(context, trbVar, M0, bool);
                break;
            case "TRANSACTION_CREATION_FAILED":
                M0 = xd6.M0(2131749578, null);
                if (!z) {
                }
                s(context, trbVar, M0, bool);
                break;
            case "PEER_INVALID":
                M0 = xd6.M0(f(bool, 2131749603, 2131749602, 2131749602), null);
                z = false;
                if (!z) {
                }
                s(context, trbVar, M0, bool);
                break;
            case "WALLET_UNSUPPORTED_SEND_MODE":
                M0 = xd6.M0(2131749577, null);
                z = false;
                if (!z) {
                }
                s(context, trbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_NOT_OWNER":
                M0 = xd6.M0(f(bool, 2131749597, 2131749596, 2131749597), null);
                z = false;
                if (!z) {
                }
                s(context, trbVar, M0, bool);
                break;
            case "PASSCODE_FAILED":
            case "WALLET_SEND_CANCELLED":
                break;
            case "STARGIFT_ONCHAIN_NOT_MINTED":
                M0 = xd6.M0(f(bool, 2131749599, 2131749598, 2131749598), null);
                z = false;
                if (!z) {
                }
                s(context, trbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_OFFER_NOT_ACTIVE":
                M0 = xd6.M0(2131749595, null);
                if (!z) {
                }
                s(context, trbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SELF_PURCHASE":
                M0 = xd6.M0(f(bool, 2131749584, 2131749583, 2131749583), null);
                z = false;
                if (!z) {
                }
                s(context, trbVar, M0, bool);
                break;
            case "WALLET_UNAVAILABLE":
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar, context);
                String M02 = xd6.M0(2131749462, null);
                id idVar = alertDialog$Builder.a;
                idVar.S = M02;
                idVar.U = xd6.M0(f(bool, 2131749575, 2131749574, 2131749574), null);
                alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                alertDialog$Builder.j(xd6.M0(2131749497, null), new xr7(b2));
                alertDialog$Builder.o();
                break;
            case "STARGIFT_ONCHAIN_PRICE_CHANGED":
                M0 = xd6.M0(f(bool, 2131749594, 2131749593, 2131749593), null);
                z = false;
                if (!z) {
                }
                s(context, trbVar, M0, bool);
                break;
            default:
                if (e31Var == null) {
                    e31.c0(str);
                    break;
                } else {
                    e31Var.f0(str, false);
                    break;
                }
        }
    }

    public static void u(Context context, int i, trb trbVar, e31 e31Var, TLRPC.TL_error tL_error, Boolean bool) {
        String str;
        if (tL_error == null || (str = tL_error.text) == null) {
            str = "NULL_ERROR";
        }
        t(context, i, trbVar, e31Var, str, bool);
    }

    public static void v(TL_stars.StarGift starGift, String str) {
        hl.d3(new co7(starGift, str, (byte) 16));
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void w(Context context, int i, trb trbVar, e31 e31Var, Object obj, long j) {
        String str;
        String str2;
        if (obj instanceof TLRPC.TL_error) {
            str2 = ((TLRPC.TL_error) obj).text;
        } else {
            if (!(obj instanceof String)) {
                str = null;
                if (str != null) {
                    t(context, i, trbVar, e31Var, "NULL_ERROR", null);
                    return;
                }
                switch (str) {
                    case "USER_DISALLOWED_STARGIFTS":
                        s(context, trbVar, xd6.a0(null, null, 2131749383, j != 0 ? ig3.r(i, j) : ""), null);
                        break;
                    case "STARGIFT_NOT_FOUND":
                    case "STARGIFT_RESELL_NOT_ALLOWED":
                        if (e31Var == null) {
                            s(context, trbVar, xd6.M0(2131749382, null), null);
                            break;
                        } else {
                            irb.y(null, 2131749382, e31Var, trbVar);
                            break;
                        }
                    case "STARGIFT_ONCHAIN_SALE_DISABLED":
                        s(context, trbVar, xd6.M0(2131749384, null), null);
                        break;
                    case "PEER_INVALID":
                        s(context, trbVar, xd6.M0(2131749378, null), null);
                        break;
                    case "STARGIFT_ONCHAIN_PRICE_CHANGED":
                        s(context, trbVar, xd6.M0(2131749379, null), null);
                        break;
                    case "STARGIFT_MESSAGE_INVALID":
                        s(context, trbVar, xd6.M0(2131749380, null), null);
                        break;
                    default:
                        t(context, i, trbVar, e31Var, str, null);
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
        double f = oj.j(j, pj.b).f();
        if (f <= 0.0d) {
            return null;
        }
        di0.h();
        return di0.f("USD", 2, (long) (f * 100.0d), false);
    }

    public static boolean y(TL_stars.StarGift starGift) {
        if (!(starGift instanceof TL_stars.TL_starGiftUnique)) {
            return false;
        }
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
        return tL_starGiftUnique.onchain_sale || tL_starGiftUnique.fixed_sale;
    }
}
