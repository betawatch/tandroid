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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public abstract class px7 {
    public static final HashMap a = new HashMap();
    public static final int[] b = {3000, 3000, 4000, 5000, 10000, 15000, 30000, 60000};
    public static final int[] c = {5000, 10000, 15000, 30000, 60000, 120000, 180000, 300000};

    public static void a(tw7 tw7Var, String str, TL_stars.StarGiftAttribute starGiftAttribute) {
        if (starGiftAttribute == null) {
            return;
        }
        Integer[] numArr = new Integer[1];
        String u1 = wza.u1(starGiftAttribute.rarity, numArr);
        kob kobVar = tw7Var.U1;
        String str2 = starGiftAttribute.name;
        if (TextUtils.isEmpty(u1)) {
            u1 = null;
        }
        kobVar.f(str, str2, u1, null, numArr[0]);
    }

    public static void b(tw7 tw7Var, TL_stars.StarGift starGift) {
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) i2b.i(starGift.attributes, TL_stars.starGiftAttributeModel.class);
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) i2b.i(starGift.attributes, TL_stars.starGiftAttributePattern.class);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) i2b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        a(tw7Var, ve6.M0(2131750340, null), stargiftattributemodel);
        a(tw7Var, ve6.M0(2131750333, null), stargiftattributepattern);
        a(tw7Var, ve6.M0(2131750341, null), stargiftattributebackdrop);
    }

    public static void c(tw7 tw7Var, long j, int i, ysb ysbVar) {
        kob kobVar = tw7Var.U1;
        if (i < 0) {
            return;
        }
        if (i > 0) {
            kobVar.g(ve6.M0(2131749528, null), TextUtils.concat(j(p(i, j)), " ", l51.b(h(i), null, ysbVar, null)), null, null);
        }
        kobVar.g(ve6.M0(2131749485, null), j(j - p(i, j)), null, null);
    }

    public static void d(final Context context, final int i, final TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, final TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, final ysb ysbVar, twa twaVar, p31 p31Var, final uwa uwaVar, final vwa vwaVar) {
        if (TextUtils.isEmpty(tL_starGiftUnique.slug)) {
            return;
        }
        final long e = bgc.h(i).e();
        final long j2 = (j == 0 || j == e) ? 0L : j;
        TLRPC.InputPeer j1 = j2 != 0 ? fg7.s1(i).j1(j2) : null;
        if (j2 == 0 || j1 != null) {
            final long j3 = tL_starGiftUnique.getResellAmount(oj.b).b;
            long A = c.D(i).A();
            if (A < j3 && p45.c(i)) {
                twaVar.a(Boolean.TRUE);
                nx7 nx7Var = new nx7(twaVar, A, j3, context, i, ysbVar, tL_starGiftUnique, j, tL_textWithEntities, z, p31Var, uwaVar, vwaVar);
                boolean z2 = r11.a;
                fw4 fw4Var = new fw4((Object) nx7Var, (byte) 4);
                TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
                tL_payments_getStarsRevenueStats.ton = true;
                tL_payments_getStarsRevenueStats.peer = new TLRPC.TL_inputPeerSelf();
                ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsRevenueStats, new xe(fw4Var, (byte) 29));
                return;
            }
            if (tw7.T0(context, i, ysbVar, j3, 2131749567)) {
                TL_stars.buyStarGiftOnchain buystargiftonchain = new TL_stars.buyStarGiftOnchain();
                buystargiftonchain.slug = tL_starGiftUnique.slug;
                buystargiftonchain.expected_amount = j3;
                buystargiftonchain.peer = j1;
                buystargiftonchain.message = tL_textWithEntities;
                buystargiftonchain.show_name = z;
                final String i2 = i(tL_starGiftUnique);
                q(context, i, buystargiftonchain, Boolean.valueOf(tL_starGiftUnique.fixed_sale), ysbVar, twaVar, p31Var, new lhc() { // from class: ox7
                    @Override // lhc
                    public final void a(Object obj, Object obj2) {
                        String str;
                        q55 q55Var = (q55) obj;
                        Boolean bool = (Boolean) obj2;
                        boolean booleanValue = bool.booleanValue();
                        long j4 = j3;
                        Context context2 = context;
                        ysb ysbVar2 = ysbVar;
                        if (!booleanValue && q55Var.b != j4) {
                            px7.s(context2, ysbVar2, ve6.M0(px7.f(bool, 2131749594, 2131749593, 2131749593), null), bool);
                            return;
                        }
                        q55Var.h = new TL_wallet.walletOnchainGiftActionBuy();
                        long j5 = q55Var.b;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                        q55Var.i = tL_starGiftUnique2;
                        int i3 = i;
                        tw7 tw7Var = new tw7(context2, i3, tL_starGiftUnique2, ysbVar2);
                        String M0 = ve6.M0(2131749612, null);
                        int i4 = bool.booleanValue() ? 2131749613 : 2131749614;
                        String a0 = ve6.a0(null, null, 2131749572, nj.j(j4, oj.b).d());
                        String str2 = i2;
                        tw7Var.b1(gl.T2(ve6.a0(null, null, i4, str2, a0)), M0);
                        String M02 = ve6.M0(2131749488, null);
                        SpannableStringBuilder m = px7.m(j4);
                        kob kobVar = tw7Var.U1;
                        kobVar.g(M02, m, null, null);
                        if (j5 > j4) {
                            kobVar.g(ve6.M0(2131749493, null), px7.j(j5 - j4), null, null);
                        }
                        long j6 = j2;
                        if (j6 != 0) {
                            kobVar.g(ve6.M0(2131742663, null), bh3.k(i3, j6), null, null);
                            TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                            if (tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                str = null;
                            } else {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
                                a87.b(spannableStringBuilder, tL_textWithEntities2.entities, false, false, false, false, 0);
                                str = null;
                                kobVar.g(ve6.M0(2131748349, null), zw3.m(spannableStringBuilder, null, false, null, 0), null, null);
                            }
                        } else {
                            str = null;
                            kobVar.g(ve6.M0(2131749485, null), str2, null, null);
                        }
                        px7.b(tw7Var, tL_starGiftUnique2);
                        tw7Var.Y0(ve6.M0(2131749615, str));
                        tw7Var.l2 = 2131749567;
                        tw7Var.Z0(q55Var);
                        tw7Var.X0(new hz(uwaVar, tL_starGiftUnique2, j6, str2, i3), new jd2(tL_starGiftUnique2, str2, vwaVar, i3, j6, e), new ex7(context2, i3, ysbVar2, tw7Var, bool, (byte) 0));
                        tw7Var.show();
                    }
                });
            }
        }
    }

    public static void e(final Context context, final int i, final TL_stars.TL_starGiftUnique tL_starGiftUnique, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final ysb ysbVar, final twa twaVar, final p31 p31Var, final uwa uwaVar, final vwa vwaVar) {
        if (TextUtils.isEmpty(tL_starGiftUnique.slug) || j < 0) {
            return;
        }
        final long e = bgc.h(i).e();
        final long j2 = (j == 0 || j == e) ? 0L : j;
        final TLRPC.InputPeer j1 = j2 != 0 ? fg7.s1(i).j1(j2) : null;
        if (j2 == 0 || j1 != null) {
            String str = tL_starGiftUnique.slug;
            HashMap hashMap = a;
            Long l = (Long) hashMap.get(i + "_" + str);
            if (l != null) {
                if (SystemClock.elapsedRealtime() - l.longValue() <= 600000) {
                    s(context, ysbVar, ve6.M0(2131749381, null), null);
                    return;
                }
                hashMap.remove(i + "_" + str);
            }
            final long a2 = tL_starGiftUnique.getResellAmount(oj.a).a();
            final String i2 = i(tL_starGiftUnique);
            r(i, tL_starGiftUnique, j1, tL_textWithEntities, z, 0L, twaVar, new lhc() { // from class: gx7
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r10v15 */
                /* JADX WARN: Type inference failed for: r10v4 */
                /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.String, job[], k51[], zn2[]] */
                /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.String, job[], k51[]] */
                @Override // lhc
                public final void a(Object obj, Object obj2) {
                    String str2;
                    String str3;
                    ?? r10;
                    String a0;
                    char c2;
                    String str4;
                    q55 q55Var = (q55) obj;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                    final Context context2 = context;
                    final int i3 = i;
                    final ysb ysbVar2 = ysbVar;
                    p31 p31Var2 = p31Var;
                    final long j3 = j2;
                    if (q55Var == null) {
                        px7.w(context2, i3, ysbVar2, p31Var2, tL_error, j3);
                        return;
                    }
                    if (tw7.T0(context2, i3, ysbVar2, q55Var.b, 2131749567)) {
                        long j4 = q55Var.b;
                        final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                        final tw7 tw7Var = new tw7(context2, i3, tL_starGiftUnique2, ysbVar2);
                        long j5 = a2;
                        String H = ve6.H(',', "Stars", (int) j5);
                        String a02 = ve6.a0(null, null, 2131749572, nj.j(j4, oj.b).d());
                        String M0 = ve6.M0(2131749385, null);
                        String str5 = i2;
                        if (j3 != 0) {
                            Object[] objArr = {str5, H, a02, bh3.r(i3, j3)};
                            str2 = a02;
                            str3 = H;
                            r10 = 0;
                            a0 = ve6.a0(null, null, 2131749386, objArr);
                        } else {
                            str2 = a02;
                            str3 = H;
                            r10 = 0;
                            a0 = ve6.a0(null, null, 2131749387, str5, str3, str2);
                        }
                        tw7Var.b1(gl.T2(a0), M0);
                        String M02 = ve6.M0(2131749488, r10);
                        SpannableStringBuilder a1 = l4b.a1(false, "⭐️ ".concat(ve6.E(j5, ',')), 0.8f, r10);
                        kob kobVar = tw7Var.U1;
                        kobVar.g(M02, a1, r10, r10);
                        kobVar.g(ve6.M0(2131749374, r10), px7.m(j4), r10, r10);
                        TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                        if (j3 != 0) {
                            kobVar.g(ve6.M0(2131742663, r10), bh3.k(i3, j3), r10, r10);
                            if (tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                str4 = null;
                                c2 = 0;
                            } else {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
                                a87.b(spannableStringBuilder, tL_textWithEntities2.entities, false, false, false, false, 0);
                                str4 = null;
                                c2 = 0;
                                kobVar.g(ve6.M0(2131748349, null), zw3.m(spannableStringBuilder, null, false, null, 0), null, null);
                            }
                        } else {
                            ?? r12 = r10;
                            c2 = 0;
                            kobVar.g(ve6.M0(2131749485, r12), str5, r12, r12);
                            str4 = r12;
                        }
                        px7.b(tw7Var, tL_starGiftUnique2);
                        Object[] objArr2 = new Object[1];
                        objArr2[c2] = str3;
                        tw7Var.a1(ve6.a0(str4, str4, 2131749377, objArr2));
                        Object[] objArr3 = new Object[1];
                        objArr3[c2] = str2;
                        tw7Var.Y0(ve6.a0(str4, str4, 2131749375, objArr3));
                        tw7Var.l2 = 2131749567;
                        tw7Var.Z0(q55Var);
                        TLRPC.InputPeer inputPeer = j1;
                        boolean z2 = z;
                        long j6 = j;
                        twa twaVar2 = twaVar;
                        uwa uwaVar2 = uwaVar;
                        vwa vwaVar2 = vwaVar;
                        tw7Var.s2 = new jx7(i3, tL_starGiftUnique2, inputPeer, tL_textWithEntities2, z2, j4, tw7Var, context2, j6, ysbVar2, twaVar2, p31Var2, uwaVar2, vwaVar2, j3);
                        final long j7 = e;
                        tw7Var.X0(new kd2(i3, tL_starGiftUnique2, j3, j7, uwaVar2, str5, (byte) 6), new cq2(i3, tL_starGiftUnique2, str5, vwaVar2), new shc() { // from class: kx7
                            @Override // shc
                            public final void a(Object obj3) {
                                String str6 = (String) obj3;
                                boolean equals = "WALLET_SEND_UNCERTAIN".equals(str6);
                                int i4 = i3;
                                long j8 = j3;
                                if (equals) {
                                    TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                    px7.o(i4, tL_starGiftUnique3.slug, true);
                                    String str7 = tL_starGiftUnique3.slug;
                                    long j9 = j8 != 0 ? j8 : j7;
                                    nr7 f = nr7.f(i4);
                                    hx7 hx7Var = new hx7(new jr7[]{r5}, f);
                                    lx7 lx7Var = new lx7(str7, i4, j9, hx7Var);
                                    f.a(lx7Var, 1);
                                    gl.e3(hx7Var, 600000L);
                                }
                                px7.w(context2, i4, ysbVar2, tw7Var.j(), str6, j8);
                            }
                        });
                        tw7Var.show();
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
        return sw6.m(starGift.num, ',', sb);
    }

    public static SpannableStringBuilder j(long j) {
        return l4b.a1(true, "⭐️ ".concat(nj.j(j, oj.b).d()), 0.8f, null);
    }

    public static SpannableStringBuilder k(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(j(j));
        spannableStringBuilder.setSpan(new StrikethroughSpan(), TextUtils.indexOf((CharSequence) spannableStringBuilder, ' ') + 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static String l(long j) {
        return ve6.a0(null, null, 2131749572, c.s(j, false));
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

    public static void q(Context context, int i, TLMethod tLMethod, Boolean bool, ysb ysbVar, shc shcVar, p31 p31Var, lhc lhcVar) {
        shcVar.a(Boolean.TRUE);
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new hc((byte) 0), new al4(shcVar, context, i, ysbVar, p31Var, bool, lhcVar));
    }

    public static void r(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.InputPeer inputPeer, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, long j, twa twaVar, lhc lhcVar) {
        TL_stars.buyStarGiftOnchain buystargiftonchain = new TL_stars.buyStarGiftOnchain();
        buystargiftonchain.slug = tL_starGiftUnique.slug;
        buystargiftonchain.expected_amount = j;
        buystargiftonchain.peer = inputPeer;
        buystargiftonchain.message = tL_textWithEntities;
        buystargiftonchain.show_name = z;
        if (twaVar != null) {
            twaVar.a(Boolean.TRUE);
        }
        ConnectionsManager.getInstance(i).sendRequestTyped(buystargiftonchain, new hc((byte) 0), new p((Object) twaVar, (Object) lhcVar, (Object) tL_starGiftUnique, (byte) 24), 2);
    }

    public static void s(Context context, ysb ysbVar, String str, Boolean bool) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ysbVar, context);
        String M0 = ve6.M0(bool == null ? R.string.AppName : bool.booleanValue() ? 2131749579 : 2131749580, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = str;
        m00.u(null, 2131747550, alertDialog$Builder, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x0296 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void t(Context context, int i, ysb ysbVar, p31 p31Var, String str, Boolean bool) {
        byte b2;
        boolean z;
        String M0;
        str.getClass();
        b2 = 3;
        z = true;
        switch (str) {
            case "STARGIFT_ONCHAIN_OFFER_INTENT_CONFLICT":
                M0 = ve6.M0(2131749551, null);
                if (!z && p31Var != null) {
                    p31Var.t(M0, ysbVar).j();
                    break;
                } else {
                    s(context, ysbVar, M0, bool);
                    break;
                }
            case "STARGIFT_ONCHAIN_OFFER_ALREADY_ACTIVE":
                M0 = ve6.M0(2131749553, null);
                if (!z) {
                }
                s(context, ysbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_ITEM_NOT_FOUND":
            case "STARGIFT_ONCHAIN_NOT_FOR_SALE":
                M0 = ve6.M0(f(bool, 2131749601, 2131749600, 2131749600), null);
                if (!z) {
                }
                s(context, ysbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SALE_ACTIVE":
                M0 = ve6.M0(f(bool, 2131749590, 2131749589, 2131749589), null);
                if (!z) {
                }
                s(context, ysbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_PRICE_INVALID":
                fr frVar = fg7.s1(i).l4;
                long f = frVar.q.f();
                long f2 = frVar.r.f();
                M0 = (f <= 0 || f2 <= f) ? ve6.M0(2131749592, null) : ve6.a0(null, null, 2131749591, l(f), l(f2));
                z = false;
                if (!z) {
                }
                s(context, ysbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SALE_INACTIVE":
                M0 = ve6.M0(f(bool, 2131749586, 2131749585, 2131749585), null);
                if (!z) {
                }
                s(context, ysbVar, M0, bool);
                break;
            case "WALLET_UNLOCK_FAILED":
            case "LOCAL_STORAGE_ERROR":
                M0 = ve6.M0(2131742766, null);
                if (!z) {
                }
                s(context, ysbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SALE_DISABLED":
                M0 = ve6.M0(f(bool, 2131749588, 2131749587, 2131749587), null);
                z = false;
                if (!z) {
                }
                s(context, ysbVar, M0, bool);
                break;
            case "WALLET_SEND_UNCERTAIN":
                M0 = ve6.M0(2131749581, null);
                z = false;
                if (!z) {
                }
                s(context, ysbVar, M0, bool);
                break;
            case "WALLET_CREATING":
                M0 = ve6.M0(2131749576, null);
                if (!z) {
                }
                s(context, ysbVar, M0, bool);
                break;
            case "WALLET_SEND_FAILED":
            case "WALLET_TRANSFER_SEND_FAILED":
                M0 = ve6.M0(2131749582, null);
                z = false;
                if (!z) {
                }
                s(context, ysbVar, M0, bool);
                break;
            case "TRANSACTION_CREATION_FAILED":
                M0 = ve6.M0(2131749578, null);
                if (!z) {
                }
                s(context, ysbVar, M0, bool);
                break;
            case "PEER_INVALID":
                M0 = ve6.M0(f(bool, 2131749603, 2131749602, 2131749602), null);
                z = false;
                if (!z) {
                }
                s(context, ysbVar, M0, bool);
                break;
            case "WALLET_UNSUPPORTED_SEND_MODE":
                M0 = ve6.M0(2131749577, null);
                z = false;
                if (!z) {
                }
                s(context, ysbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_NOT_OWNER":
                M0 = ve6.M0(f(bool, 2131749597, 2131749596, 2131749597), null);
                z = false;
                if (!z) {
                }
                s(context, ysbVar, M0, bool);
                break;
            case "PASSCODE_FAILED":
            case "WALLET_SEND_CANCELLED":
                break;
            case "STARGIFT_ONCHAIN_NOT_MINTED":
                M0 = ve6.M0(f(bool, 2131749599, 2131749598, 2131749598), null);
                z = false;
                if (!z) {
                }
                s(context, ysbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_OFFER_NOT_ACTIVE":
                M0 = ve6.M0(2131749595, null);
                if (!z) {
                }
                s(context, ysbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SELF_PURCHASE":
                M0 = ve6.M0(f(bool, 2131749584, 2131749583, 2131749583), null);
                z = false;
                if (!z) {
                }
                s(context, ysbVar, M0, bool);
                break;
            case "WALLET_UNAVAILABLE":
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ysbVar, context);
                String M02 = ve6.M0(2131749462, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M02;
                hdVar.U = ve6.M0(f(bool, 2131749575, 2131749574, 2131749574), null);
                alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                alertDialog$Builder.j(ve6.M0(2131749497, null), new at7(b2));
                alertDialog$Builder.o();
                break;
            case "STARGIFT_ONCHAIN_PRICE_CHANGED":
                M0 = ve6.M0(f(bool, 2131749594, 2131749593, 2131749593), null);
                z = false;
                if (!z) {
                }
                s(context, ysbVar, M0, bool);
                break;
            default:
                if (p31Var == null) {
                    p31.c0(str);
                    break;
                } else {
                    p31Var.f0(str, false);
                    break;
                }
        }
    }

    public static void u(Context context, int i, ysb ysbVar, p31 p31Var, TLRPC.TL_error tL_error, Boolean bool) {
        String str;
        if (tL_error == null || (str = tL_error.text) == null) {
            str = "NULL_ERROR";
        }
        t(context, i, ysbVar, p31Var, str, bool);
    }

    public static void v(TL_stars.StarGift starGift, String str) {
        gl.d3(new cp7(starGift, str, (byte) 15));
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void w(Context context, int i, ysb ysbVar, p31 p31Var, Object obj, long j) {
        String str;
        String str2;
        if (obj instanceof TLRPC.TL_error) {
            str2 = ((TLRPC.TL_error) obj).text;
        } else {
            if (!(obj instanceof String)) {
                str = null;
                if (str != null) {
                    t(context, i, ysbVar, p31Var, "NULL_ERROR", null);
                    return;
                }
                switch (str) {
                    case "USER_DISALLOWED_STARGIFTS":
                        s(context, ysbVar, ve6.a0(null, null, 2131749383, j != 0 ? bh3.r(i, j) : ""), null);
                        break;
                    case "STARGIFT_NOT_FOUND":
                    case "STARGIFT_RESELL_NOT_ALLOWED":
                        if (p31Var == null) {
                            s(context, ysbVar, ve6.M0(2131749382, null), null);
                            break;
                        } else {
                            nsb.y(null, 2131749382, p31Var, ysbVar);
                            break;
                        }
                    case "STARGIFT_ONCHAIN_SALE_DISABLED":
                        s(context, ysbVar, ve6.M0(2131749384, null), null);
                        break;
                    case "PEER_INVALID":
                        s(context, ysbVar, ve6.M0(2131749378, null), null);
                        break;
                    case "STARGIFT_ONCHAIN_PRICE_CHANGED":
                        s(context, ysbVar, ve6.M0(2131749379, null), null);
                        break;
                    case "STARGIFT_MESSAGE_INVALID":
                        s(context, ysbVar, ve6.M0(2131749380, null), null);
                        break;
                    default:
                        t(context, i, ysbVar, p31Var, str, null);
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
        double f = nj.j(j, oj.b).f();
        if (f <= 0.0d) {
            return null;
        }
        ni0.h();
        return ni0.f("USD", 2, (long) (f * 100.0d), false);
    }

    public static boolean y(TL_stars.StarGift starGift) {
        if (!(starGift instanceof TL_stars.TL_starGiftUnique)) {
            return false;
        }
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
        return tL_starGiftUnique.onchain_sale || tL_starGiftUnique.fixed_sale;
    }
}
