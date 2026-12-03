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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public abstract class gy7 {
    public static final HashMap a = new HashMap();
    public static final int[] b = {3000, 3000, 4000, 5000, 10000, 15000, 30000, 60000};
    public static final int[] c = {5000, 10000, 15000, 30000, 60000, 120000, 180000, 300000};

    public static void a(kx7 kx7Var, String str, TL_stars.StarGiftAttribute starGiftAttribute) {
        if (starGiftAttribute == null) {
            return;
        }
        Integer[] numArr = new Integer[1];
        String u1 = q0b.u1(starGiftAttribute.rarity, numArr);
        epb epbVar = kx7Var.U1;
        String str2 = starGiftAttribute.name;
        if (TextUtils.isEmpty(u1)) {
            u1 = null;
        }
        epbVar.f(str, str2, u1, null, numArr[0]);
    }

    public static void b(kx7 kx7Var, TL_stars.StarGift starGift) {
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) c3b.i(starGift.attributes, TL_stars.starGiftAttributeModel.class);
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) c3b.i(starGift.attributes, TL_stars.starGiftAttributePattern.class);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) c3b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        a(kx7Var, qf6.M0(2131750340, null), stargiftattributemodel);
        a(kx7Var, qf6.M0(2131750333, null), stargiftattributepattern);
        a(kx7Var, qf6.M0(2131750341, null), stargiftattributebackdrop);
    }

    public static void c(kx7 kx7Var, long j, int i, stb stbVar) {
        epb epbVar = kx7Var.U1;
        if (i < 0) {
            return;
        }
        if (i > 0) {
            epbVar.g(qf6.M0(2131749528, null), TextUtils.concat(k(q(i, j)), " ", y51.b(i(i), null, stbVar, null)), null, null);
        }
        epbVar.g(qf6.M0(2131749485, null), k(j - q(i, j)), null, null);
    }

    public static void d(final Context context, final int i, final TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, final TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, final stb stbVar, nxa nxaVar, c41 c41Var, final oxa oxaVar, final pxa pxaVar) {
        if (TextUtils.isEmpty(tL_starGiftUnique.slug)) {
            return;
        }
        final long e = ygc.h(i).e();
        final long j2 = (j == 0 || j == e) ? 0L : j;
        TLRPC.InputPeer j1 = j2 != 0 ? ah7.s1(i).j1(j2) : null;
        if (j2 == 0 || j1 != null) {
            final long j3 = tL_starGiftUnique.getResellAmount(xj.b).b;
            long A = c.D(i).A();
            if (A < j3 && k55.c(i)) {
                nxaVar.a(Boolean.TRUE);
                ey7 ey7Var = new ey7(nxaVar, A, j3, context, i, stbVar, tL_starGiftUnique, j, tL_textWithEntities, z, c41Var, oxaVar, pxaVar);
                boolean z2 = e21.a;
                ax4 ax4Var = new ax4((Object) ey7Var, (byte) 4);
                TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
                tL_payments_getStarsRevenueStats.ton = true;
                tL_payments_getStarsRevenueStats.peer = new TLRPC.TL_inputPeerSelf();
                ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsRevenueStats, new gf(ax4Var, (byte) 29));
                return;
            }
            if (kx7.T0(context, i, stbVar, j3, 2131749567)) {
                TL_stars.buyStarGiftOnchain buystargiftonchain = new TL_stars.buyStarGiftOnchain();
                buystargiftonchain.slug = tL_starGiftUnique.slug;
                buystargiftonchain.expected_amount = j3;
                buystargiftonchain.peer = j1;
                buystargiftonchain.message = tL_textWithEntities;
                buystargiftonchain.show_name = z;
                final String j4 = j(tL_starGiftUnique);
                r(context, i, buystargiftonchain, Boolean.valueOf(tL_starGiftUnique.fixed_sale), stbVar, nxaVar, c41Var, new jic() { // from class: fy7
                    @Override // jic
                    public final void a(Object obj, Object obj2) {
                        String str;
                        l65 l65Var = (l65) obj;
                        Boolean bool = (Boolean) obj2;
                        boolean booleanValue = bool.booleanValue();
                        long j5 = j3;
                        Context context2 = context;
                        stb stbVar2 = stbVar;
                        if (!booleanValue && l65Var.b != j5) {
                            gy7.t(context2, stbVar2, qf6.M0(gy7.f(bool, 2131749594, 2131749593, 2131749593), null), bool);
                            return;
                        }
                        l65Var.h = new TL_wallet.walletOnchainGiftActionBuy();
                        long j6 = l65Var.b;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                        l65Var.i = tL_starGiftUnique2;
                        int i2 = i;
                        kx7 kx7Var = new kx7(context2, i2, tL_starGiftUnique2, stbVar2);
                        String M0 = qf6.M0(2131749612, null);
                        int i3 = bool.booleanValue() ? 2131749613 : 2131749614;
                        String a0 = qf6.a0(null, null, 2131749572, wj.j(j5, xj.b).d());
                        String str2 = j4;
                        kx7Var.b1(pl.U2(qf6.a0(null, null, i3, str2, a0)), M0);
                        String M02 = qf6.M0(2131749488, null);
                        SpannableStringBuilder n = gy7.n(j5);
                        epb epbVar = kx7Var.U1;
                        epbVar.g(M02, n, null, null);
                        if (j6 > j5) {
                            epbVar.g(qf6.M0(2131749493, null), gy7.k(j6 - j5), null, null);
                        }
                        long j7 = j2;
                        if (j7 != 0) {
                            epbVar.g(qf6.M0(2131742654, null), vh3.k(i2, j7), null, null);
                            TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                            if (tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                str = null;
                            } else {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
                                u87.b(spannableStringBuilder, tL_textWithEntities2.entities, false, false, false, false, 0);
                                str = null;
                                epbVar.g(qf6.M0(2131748346, null), tx3.m(spannableStringBuilder, null, false, null, 0), null, null);
                            }
                        } else {
                            str = null;
                            epbVar.g(qf6.M0(2131749485, null), str2, null, null);
                        }
                        gy7.b(kx7Var, tL_starGiftUnique2);
                        kx7Var.Y0(qf6.M0(2131749615, str));
                        kx7Var.l2 = 2131749567;
                        kx7Var.Z0(l65Var);
                        kx7Var.X0(new vz(oxaVar, tL_starGiftUnique2, j7, str2, i2), new xd2(tL_starGiftUnique2, str2, pxaVar, i2, j7, e), new vx7(context2, i2, stbVar2, kx7Var, bool, (byte) 0));
                        kx7Var.show();
                    }
                });
            }
        }
    }

    public static void e(final Context context, final int i, final TL_stars.TL_starGiftUnique tL_starGiftUnique, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final stb stbVar, final nxa nxaVar, final c41 c41Var, final oxa oxaVar, final pxa pxaVar) {
        if (TextUtils.isEmpty(tL_starGiftUnique.slug) || j < 0) {
            return;
        }
        final long e = ygc.h(i).e();
        final long j2 = (j == 0 || j == e) ? 0L : j;
        final TLRPC.InputPeer j1 = j2 != 0 ? ah7.s1(i).j1(j2) : null;
        if (j2 == 0 || j1 != null) {
            String str = tL_starGiftUnique.slug;
            HashMap hashMap = a;
            Long l = (Long) hashMap.get(i + "_" + str);
            if (l != null) {
                if (SystemClock.elapsedRealtime() - l.longValue() <= 600000) {
                    t(context, stbVar, qf6.M0(2131749381, null), null);
                    return;
                }
                hashMap.remove(i + "_" + str);
            }
            final long a2 = tL_starGiftUnique.getResellAmount(xj.a).a();
            final String j3 = j(tL_starGiftUnique);
            s(i, tL_starGiftUnique, j1, tL_textWithEntities, z, 0L, nxaVar, new jic() { // from class: xx7
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r10v15 */
                /* JADX WARN: Type inference failed for: r10v4 */
                /* JADX WARN: Type inference failed for: r10v5, types: [dpb[], java.lang.String, no2[], x51[]] */
                /* JADX WARN: Type inference failed for: r12v2, types: [dpb[], java.lang.String, x51[]] */
                @Override // jic
                public final void a(Object obj, Object obj2) {
                    String str2;
                    String str3;
                    ?? r10;
                    String a0;
                    char c2;
                    String str4;
                    l65 l65Var = (l65) obj;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                    final Context context2 = context;
                    final int i2 = i;
                    final stb stbVar2 = stbVar;
                    c41 c41Var2 = c41Var;
                    final long j4 = j2;
                    if (l65Var == null) {
                        gy7.x(context2, i2, stbVar2, c41Var2, tL_error, j4);
                        return;
                    }
                    if (kx7.T0(context2, i2, stbVar2, l65Var.b, 2131749567)) {
                        long j5 = l65Var.b;
                        final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                        final kx7 kx7Var = new kx7(context2, i2, tL_starGiftUnique2, stbVar2);
                        long j6 = a2;
                        String H = qf6.H(',', "Stars", (int) j6);
                        String a02 = qf6.a0(null, null, 2131749572, wj.j(j5, xj.b).d());
                        String M0 = qf6.M0(2131749385, null);
                        String str5 = j3;
                        if (j4 != 0) {
                            Object[] objArr = {str5, H, a02, vh3.r(i2, j4)};
                            str2 = a02;
                            str3 = H;
                            r10 = 0;
                            a0 = qf6.a0(null, null, 2131749386, objArr);
                        } else {
                            str2 = a02;
                            str3 = H;
                            r10 = 0;
                            a0 = qf6.a0(null, null, 2131749387, str5, str3, str2);
                        }
                        kx7Var.b1(pl.U2(a0), M0);
                        String M02 = qf6.M0(2131749488, r10);
                        SpannableStringBuilder b1 = f5b.b1(false, "⭐️ ".concat(qf6.E(j6, ',')), 0.8f, r10);
                        epb epbVar = kx7Var.U1;
                        epbVar.g(M02, b1, r10, r10);
                        epbVar.g(qf6.M0(2131749374, r10), gy7.n(j5), r10, r10);
                        TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                        if (j4 != 0) {
                            epbVar.g(qf6.M0(2131742654, r10), vh3.k(i2, j4), r10, r10);
                            if (tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                str4 = null;
                                c2 = 0;
                            } else {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
                                u87.b(spannableStringBuilder, tL_textWithEntities2.entities, false, false, false, false, 0);
                                str4 = null;
                                c2 = 0;
                                epbVar.g(qf6.M0(2131748346, null), tx3.m(spannableStringBuilder, null, false, null, 0), null, null);
                            }
                        } else {
                            ?? r12 = r10;
                            c2 = 0;
                            epbVar.g(qf6.M0(2131749485, r12), str5, r12, r12);
                            str4 = r12;
                        }
                        gy7.b(kx7Var, tL_starGiftUnique2);
                        Object[] objArr2 = new Object[1];
                        objArr2[c2] = str3;
                        kx7Var.a1(qf6.a0(str4, str4, 2131749377, objArr2));
                        Object[] objArr3 = new Object[1];
                        objArr3[c2] = str2;
                        kx7Var.Y0(qf6.a0(str4, str4, 2131749375, objArr3));
                        kx7Var.l2 = 2131749567;
                        kx7Var.Z0(l65Var);
                        TLRPC.InputPeer inputPeer = j1;
                        boolean z2 = z;
                        long j7 = j;
                        nxa nxaVar2 = nxaVar;
                        oxa oxaVar2 = oxaVar;
                        pxa pxaVar2 = pxaVar;
                        kx7Var.s2 = new ay7(i2, tL_starGiftUnique2, inputPeer, tL_textWithEntities2, z2, j5, kx7Var, context2, j7, stbVar2, nxaVar2, c41Var2, oxaVar2, pxaVar2, j4);
                        final long j8 = e;
                        kx7Var.X0(new yd2(i2, tL_starGiftUnique2, j4, j8, oxaVar2, str5, (byte) 6), new qq2(i2, tL_starGiftUnique2, str5, pxaVar2), new qic() { // from class: by7
                            @Override // qic
                            public final void a(Object obj3) {
                                String str6 = (String) obj3;
                                boolean equals = "WALLET_SEND_UNCERTAIN".equals(str6);
                                int i3 = i2;
                                long j9 = j4;
                                if (equals) {
                                    TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                    gy7.p(i3, tL_starGiftUnique3.slug, true);
                                    String str7 = tL_starGiftUnique3.slug;
                                    long j10 = j9 != 0 ? j9 : j8;
                                    es7 f = es7.f(i3);
                                    yx7 yx7Var = new yx7(new as7[]{r5}, f);
                                    cy7 cy7Var = new cy7(str7, i3, j10, yx7Var);
                                    f.a(cy7Var, 1);
                                    pl.f3(yx7Var, 600000L);
                                }
                                gy7.x(context2, i3, stbVar2, kx7Var.j(), str6, j9);
                            }
                        });
                        kx7Var.show();
                    }
                }
            });
        }
    }

    public static int f(Boolean bool, int i, int i2, int i3) {
        return bool == null ? i3 : bool.booleanValue() ? i2 : i;
    }

    public static boolean g(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        if (TextUtils.isEmpty(tL_starGiftUnique.slug) || tL_starGiftUnique.resale_ton_only || o(tL_starGiftUnique) || tL_starGiftUnique.onchain_sale || tL_starGiftUnique.fixed_sale || j < 0) {
            return false;
        }
        tr trVar = ah7.s1(i).n4;
        return trVar.x.f && trVar.w0.f && tL_starGiftUnique.getResellAmount(xj.a).a() > 0;
    }

    public static int h(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique == null || (tL_starGiftUnique.flags & TLObject.FLAG_20) == 0 || (i = tL_starGiftUnique.fee_bps) < 0) {
            return -1;
        }
        return i;
    }

    public static String i(int i) {
        StringBuilder sb = new StringBuilder();
        BigDecimal movePointLeft = new BigDecimal(i).movePointLeft(2);
        sb.append((movePointLeft.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : movePointLeft.stripTrailingZeros()).toPlainString());
        sb.append("%");
        return sb.toString();
    }

    public static String j(TL_stars.StarGift starGift) {
        StringBuilder sb = new StringBuilder();
        sb.append(starGift.title);
        sb.append(" #");
        return x07.m(starGift.num, ',', sb);
    }

    public static SpannableStringBuilder k(long j) {
        return f5b.b1(true, "⭐️ ".concat(wj.j(j, xj.b).d()), 0.8f, null);
    }

    public static SpannableStringBuilder l(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(k(j));
        spannableStringBuilder.setSpan(new StrikethroughSpan(), TextUtils.indexOf((CharSequence) spannableStringBuilder, ' ') + 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static String m(long j) {
        return qf6.a0(null, null, 2131749572, c.s(j, false));
    }

    public static SpannableStringBuilder n(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(k(j));
        String y = y(j);
        if (y != null) {
            spannableStringBuilder.append((CharSequence) " (~").append((CharSequence) y).append((CharSequence) ")");
        }
        return spannableStringBuilder;
    }

    public static boolean o(TL_stars.StarGift starGift) {
        ArrayList<TL_stars.StarsAmount> arrayList;
        return (!z(starGift) || (arrayList = starGift.resell_amount) == null || arrayList.isEmpty()) ? false : true;
    }

    public static void p(int i, String str, boolean z) {
        HashMap hashMap = a;
        if (z) {
            hashMap.put(i + "_" + str, Long.valueOf(SystemClock.elapsedRealtime()));
            return;
        }
        hashMap.remove(i + "_" + str);
    }

    public static long q(int i, long j) {
        if (j <= 0 || i <= 0) {
            return 0L;
        }
        long j2 = i;
        return (((j % 10000) * j2) / 10000) + ((j / 10000) * j2);
    }

    public static void r(Context context, int i, TLMethod tLMethod, Boolean bool, stb stbVar, qic qicVar, c41 c41Var, jic jicVar) {
        qicVar.a(Boolean.TRUE);
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new qc((byte) 0), new ul4(qicVar, context, i, stbVar, c41Var, bool, jicVar));
    }

    public static void s(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.InputPeer inputPeer, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, long j, nxa nxaVar, jic jicVar) {
        TL_stars.buyStarGiftOnchain buystargiftonchain = new TL_stars.buyStarGiftOnchain();
        buystargiftonchain.slug = tL_starGiftUnique.slug;
        buystargiftonchain.expected_amount = j;
        buystargiftonchain.peer = inputPeer;
        buystargiftonchain.message = tL_textWithEntities;
        buystargiftonchain.show_name = z;
        if (nxaVar != null) {
            nxaVar.a(Boolean.TRUE);
        }
        ConnectionsManager.getInstance(i).sendRequestTyped(buystargiftonchain, new qc((byte) 0), new p((Object) nxaVar, (Object) jicVar, (Object) tL_starGiftUnique, (byte) 24), 2);
    }

    public static void t(Context context, stb stbVar, String str, Boolean bool) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
        String M0 = qf6.M0(bool == null ? R.string.AppName : bool.booleanValue() ? 2131749579 : 2131749580, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = str;
        a10.u(null, 2131747545, alertDialog$Builder, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x028b A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void u(Context context, int i, stb stbVar, c41 c41Var, String str, Boolean bool) {
        byte b2;
        boolean z;
        String M0;
        str.getClass();
        b2 = 2;
        z = true;
        switch (str) {
            case "STARGIFT_ONCHAIN_OFFER_INTENT_CONFLICT":
                M0 = qf6.M0(2131749551, null);
                if (!z && c41Var != null) {
                    c41Var.t(M0, stbVar).j();
                    break;
                } else {
                    t(context, stbVar, M0, bool);
                    break;
                }
            case "STARGIFT_ONCHAIN_OFFER_ALREADY_ACTIVE":
                M0 = qf6.M0(2131749553, null);
                if (!z) {
                }
                t(context, stbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_ITEM_NOT_FOUND":
            case "STARGIFT_ONCHAIN_NOT_FOR_SALE":
                M0 = qf6.M0(f(bool, 2131749601, 2131749600, 2131749600), null);
                if (!z) {
                }
                t(context, stbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SALE_ACTIVE":
                M0 = qf6.M0(f(bool, 2131749590, 2131749589, 2131749589), null);
                if (!z) {
                }
                t(context, stbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_PRICE_INVALID":
                tr trVar = ah7.s1(i).n4;
                long f = trVar.q.f();
                long f2 = trVar.r.f();
                M0 = (f <= 0 || f2 <= f) ? qf6.M0(2131749592, null) : qf6.a0(null, null, 2131749591, m(f), m(f2));
                z = false;
                if (!z) {
                }
                t(context, stbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SALE_INACTIVE":
                M0 = qf6.M0(f(bool, 2131749586, 2131749585, 2131749585), null);
                if (!z) {
                }
                t(context, stbVar, M0, bool);
                break;
            case "WALLET_UNLOCK_FAILED":
            case "LOCAL_STORAGE_ERROR":
                M0 = qf6.M0(2131742757, null);
                if (!z) {
                }
                t(context, stbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SALE_DISABLED":
                M0 = qf6.M0(f(bool, 2131749588, 2131749587, 2131749587), null);
                z = false;
                if (!z) {
                }
                t(context, stbVar, M0, bool);
                break;
            case "WALLET_SEND_UNCERTAIN":
                M0 = qf6.M0(2131749581, null);
                z = false;
                if (!z) {
                }
                t(context, stbVar, M0, bool);
                break;
            case "WALLET_CREATING":
                M0 = qf6.M0(2131749576, null);
                if (!z) {
                }
                t(context, stbVar, M0, bool);
                break;
            case "WALLET_SEND_FAILED":
            case "WALLET_TRANSFER_SEND_FAILED":
                M0 = qf6.M0(2131749582, null);
                z = false;
                if (!z) {
                }
                t(context, stbVar, M0, bool);
                break;
            case "TRANSACTION_CREATION_FAILED":
                M0 = qf6.M0(2131749578, null);
                if (!z) {
                }
                t(context, stbVar, M0, bool);
                break;
            case "PEER_INVALID":
                M0 = qf6.M0(f(bool, 2131749603, 2131749602, 2131749602), null);
                z = false;
                if (!z) {
                }
                t(context, stbVar, M0, bool);
                break;
            case "WALLET_UNSUPPORTED_SEND_MODE":
                M0 = qf6.M0(2131749577, null);
                z = false;
                if (!z) {
                }
                t(context, stbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_NOT_OWNER":
                M0 = qf6.M0(f(bool, 2131749597, 2131749596, 2131749597), null);
                z = false;
                if (!z) {
                }
                t(context, stbVar, M0, bool);
                break;
            case "PASSCODE_FAILED":
            case "WALLET_SEND_CANCELLED":
                break;
            case "STARGIFT_ONCHAIN_NOT_MINTED":
                M0 = qf6.M0(f(bool, 2131749599, 2131749598, 2131749598), null);
                z = false;
                if (!z) {
                }
                t(context, stbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_OFFER_NOT_ACTIVE":
                M0 = qf6.M0(2131749595, null);
                if (!z) {
                }
                t(context, stbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SELF_PURCHASE":
                M0 = qf6.M0(f(bool, 2131749584, 2131749583, 2131749583), null);
                z = false;
                if (!z) {
                }
                t(context, stbVar, M0, bool);
                break;
            case "WALLET_UNAVAILABLE":
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
                String M02 = qf6.M0(2131749462, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M02;
                qdVar.U = qf6.M0(f(bool, 2131749575, 2131749574, 2131749574), null);
                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                alertDialog$Builder.j(qf6.M0(2131749497, null), new rt7(b2));
                alertDialog$Builder.o();
                break;
            case "STARGIFT_ONCHAIN_PRICE_CHANGED":
                M0 = qf6.M0(f(bool, 2131749594, 2131749593, 2131749593), null);
                z = false;
                if (!z) {
                }
                t(context, stbVar, M0, bool);
                break;
            default:
                if (c41Var == null) {
                    c41.c0(str);
                    break;
                } else {
                    c41Var.f0(str, false);
                    break;
                }
        }
    }

    public static void v(Context context, int i, stb stbVar, c41 c41Var, TLRPC.TL_error tL_error, Boolean bool) {
        String str;
        if (tL_error == null || (str = tL_error.text) == null) {
            str = "NULL_ERROR";
        }
        u(context, i, stbVar, c41Var, str, bool);
    }

    public static void w(TL_stars.StarGift starGift, String str) {
        pl.e3(new sp7(starGift, str, (byte) 16));
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void x(Context context, int i, stb stbVar, c41 c41Var, Object obj, long j) {
        String str;
        String str2;
        if (obj instanceof TLRPC.TL_error) {
            str2 = ((TLRPC.TL_error) obj).text;
        } else {
            if (!(obj instanceof String)) {
                str = null;
                if (str != null) {
                    u(context, i, stbVar, c41Var, "NULL_ERROR", null);
                    return;
                }
                switch (str) {
                    case "USER_DISALLOWED_STARGIFTS":
                        t(context, stbVar, qf6.a0(null, null, 2131749383, j != 0 ? vh3.r(i, j) : ""), null);
                        break;
                    case "STARGIFT_NOT_FOUND":
                    case "STARGIFT_RESELL_NOT_ALLOWED":
                        if (c41Var == null) {
                            t(context, stbVar, qf6.M0(2131749382, null), null);
                            break;
                        } else {
                            zzb.x(null, 2131749382, c41Var, stbVar);
                            break;
                        }
                    case "STARGIFT_ONCHAIN_SALE_DISABLED":
                        t(context, stbVar, qf6.M0(2131749384, null), null);
                        break;
                    case "PEER_INVALID":
                        t(context, stbVar, qf6.M0(2131749378, null), null);
                        break;
                    case "STARGIFT_ONCHAIN_PRICE_CHANGED":
                        t(context, stbVar, qf6.M0(2131749379, null), null);
                        break;
                    case "STARGIFT_MESSAGE_INVALID":
                        t(context, stbVar, qf6.M0(2131749380, null), null);
                        break;
                    default:
                        u(context, i, stbVar, c41Var, str, null);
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

    public static String y(long j) {
        double f = wj.j(j, xj.b).f();
        if (f <= 0.0d) {
            return null;
        }
        bj0.h();
        return bj0.f("USD", 2, (long) (f * 100.0d), false);
    }

    public static boolean z(TL_stars.StarGift starGift) {
        if (!(starGift instanceof TL_stars.TL_starGiftUnique)) {
            return false;
        }
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
        return tL_starGiftUnique.onchain_sale || tL_starGiftUnique.fixed_sale;
    }
}
