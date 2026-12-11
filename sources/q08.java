// default package

import android.content.Context;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.StrikethroughSpan;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class q08 {
    public static final HashMap a = new HashMap();
    public static final int[] b = {3000, 3000, 4000, 5000, 10000, 15000, 30000, 60000};
    public static final int[] c = {5000, 10000, 15000, 30000, 60000, 120000, 180000, 300000};

    public static boolean A(TL_stars.StarGift starGift) {
        if (!(starGift instanceof TL_stars.TL_starGiftUnique)) {
            return false;
        }
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
        return tL_starGiftUnique.onchain_sale || tL_starGiftUnique.fixed_sale;
    }

    public static void a(sz7 sz7Var, String str, TL_stars.StarGiftAttribute starGiftAttribute) {
        if (starGiftAttribute == null) {
            return;
        }
        Integer[] numArr = new Integer[1];
        String v1 = d3b.v1(starGiftAttribute.rarity, numArr);
        qrb qrbVar = sz7Var.U1;
        String str2 = starGiftAttribute.name;
        if (TextUtils.isEmpty(v1)) {
            v1 = null;
        }
        qrbVar.f(str, str2, v1, null, numArr[0]);
    }

    public static void b(sz7 sz7Var, TL_stars.StarGift starGift) {
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) o5b.i(starGift.attributes, TL_stars.starGiftAttributeModel.class);
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) o5b.i(starGift.attributes, TL_stars.starGiftAttributePattern.class);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) o5b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        a(sz7Var, jh6.M0(2131750342, null), stargiftattributemodel);
        a(sz7Var, jh6.M0(2131750335, null), stargiftattributepattern);
        a(sz7Var, jh6.M0(2131750343, null), stargiftattributebackdrop);
    }

    public static void c(sz7 sz7Var, long j, int i, ewb ewbVar) {
        qrb qrbVar = sz7Var.U1;
        if (i < 0) {
            return;
        }
        if (i > 0) {
            qrbVar.g(jh6.M0(2131749512, null), TextUtils.concat(l(r(i, j)), " ", i61.b(i(i), null, ewbVar, null)), null, null);
        }
        qrbVar.g(jh6.M0(2131749469, null), l(j - r(i, j)), null, null);
    }

    public static void d(final Context context, final int i, final TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, final TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, final ewb ewbVar, zza zzaVar, m41 m41Var, final a0b a0bVar, final b0b b0bVar) {
        if (tL_starGiftUnique == null || TextUtils.isEmpty(tL_starGiftUnique.slug)) {
            return;
        }
        final long e = djc.h(i).e();
        long j2 = (j == 0 || j == e) ? 0L : j;
        TLRPC.InputPeer j1 = j2 != 0 ? li7.s1(i).j1(j2) : null;
        if (j2 == 0 || j1 != null) {
            final long j3 = tL_starGiftUnique.getResellAmount(ik.b).b;
            long A = c.D(i).A();
            if (A < j3 && c75.c(i)) {
                zzaVar.a(Boolean.TRUE);
                p08 p08Var = new p08(zzaVar, A, j3, context, i, ewbVar, tL_starGiftUnique, j, tL_textWithEntities, z, m41Var, a0bVar, b0bVar);
                boolean z2 = o21.a;
                qx4 qx4Var = new qx4((Object) p08Var, (byte) 4);
                TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
                tL_payments_getStarsRevenueStats.ton = true;
                tL_payments_getStarsRevenueStats.peer = new TLRPC.TL_inputPeerSelf();
                ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsRevenueStats, new sf(qx4Var, (byte) 29));
                return;
            }
            final long j4 = j2;
            if (sz7.T0(context, i, ewbVar, j3, 2131749551)) {
                TL_stars.buyStarGiftOnchain buystargiftonchain = new TL_stars.buyStarGiftOnchain();
                buystargiftonchain.slug = tL_starGiftUnique.slug;
                buystargiftonchain.expected_amount = j3;
                buystargiftonchain.peer = j1;
                buystargiftonchain.message = tL_textWithEntities;
                buystargiftonchain.show_name = z;
                final String j5 = j(tL_starGiftUnique);
                final nh1 nh1Var = new nh1(context, i, tL_starGiftUnique, j3, ewbVar, zzaVar, m41Var, j, tL_textWithEntities, z, a0bVar, b0bVar);
                s(context, i, buystargiftonchain, Boolean.valueOf(tL_starGiftUnique.fixed_sale), ewbVar, zzaVar, m41Var, new qkc() { // from class: d08
                    @Override // qkc
                    public final void a(Object obj, Object obj2) {
                        String str;
                        e85 e85Var = (e85) obj;
                        Boolean bool = (Boolean) obj2;
                        boolean booleanValue = bool.booleanValue();
                        long j6 = j3;
                        if (!booleanValue && e85Var.b != j6) {
                            nh1Var.run();
                            return;
                        }
                        e85Var.h = new TL_wallet.walletOnchainGiftActionBuy();
                        long j7 = e85Var.b;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                        e85Var.i = tL_starGiftUnique2;
                        Context context2 = context;
                        int i2 = i;
                        ewb ewbVar2 = ewbVar;
                        sz7 sz7Var = new sz7(context2, i2, tL_starGiftUnique2, ewbVar2);
                        String M0 = jh6.M0(2131749599, null);
                        int i3 = bool.booleanValue() ? 2131749600 : 2131749601;
                        String a0 = jh6.a0(null, null, 2131749559, hk.j(j6, ik.b).d());
                        String str2 = j5;
                        sz7Var.b1(am.V2(jh6.a0(null, null, i3, str2, a0)), M0);
                        String M02 = jh6.M0(2131749472, null);
                        SpannableStringBuilder o = q08.o(j6);
                        qrb qrbVar = sz7Var.U1;
                        qrbVar.g(M02, o, null, null);
                        if (j7 > j6) {
                            qrbVar.g(jh6.M0(2131749477, null), q08.l(j7 - j6), null, null);
                        }
                        long j8 = j4;
                        if (j8 != 0) {
                            qrbVar.g(jh6.M0(2131742590, null), fi3.k(i2, j8), null, null);
                            TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                            if (tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                str = null;
                            } else {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
                                ca7.b(spannableStringBuilder, tL_textWithEntities2.entities, false, false, false, false, 0);
                                str = null;
                                qrbVar.g(jh6.M0(2131748330, null), ay3.m(spannableStringBuilder, null, false, null, 0), null, null);
                            }
                        } else {
                            str = null;
                            qrbVar.g(jh6.M0(2131749469, null), str2, null, null);
                        }
                        q08.b(sz7Var, tL_starGiftUnique2);
                        sz7Var.Y0(jh6.M0(2131749602, str));
                        sz7Var.l2 = 2131749551;
                        sz7Var.Z0(e85Var);
                        sz7Var.X0(new f00(a0bVar, tL_starGiftUnique2, j8, str2, i2), new ee2(tL_starGiftUnique2, str2, b0bVar, i2, j8, e), new h08(context2, i2, ewbVar2, sz7Var, bool, (byte) 1));
                        sz7Var.show();
                    }
                }, new d32(nh1Var, (byte) 6));
            }
        }
    }

    public static void e(final Context context, final int i, final TL_stars.TL_starGiftUnique tL_starGiftUnique, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final ewb ewbVar, final zza zzaVar, final m41 m41Var, final a0b a0bVar, final b0b b0bVar) {
        if (TextUtils.isEmpty(tL_starGiftUnique.slug) || j < 0) {
            return;
        }
        final long e = djc.h(i).e();
        final long j2 = (j == 0 || j == e) ? 0L : j;
        final TLRPC.InputPeer j1 = j2 != 0 ? li7.s1(i).j1(j2) : null;
        if (j2 == 0 || j1 != null) {
            String str = tL_starGiftUnique.slug;
            HashMap hashMap = a;
            Long l = (Long) hashMap.get(i + "_" + str);
            if (l != null) {
                if (SystemClock.elapsedRealtime() - l.longValue() <= 600000) {
                    u(context, ewbVar, jh6.M0(2131749365, null), null);
                    return;
                }
                hashMap.remove(i + "_" + str);
            }
            final long a2 = tL_starGiftUnique.getResellAmount(ik.a).a();
            final String j3 = j(tL_starGiftUnique);
            t(i, tL_starGiftUnique, j1, tL_textWithEntities, z, 0L, zzaVar, new qkc() { // from class: j08
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r10v15 */
                /* JADX WARN: Type inference failed for: r10v4 */
                /* JADX WARN: Type inference failed for: r10v5, types: [h61[], java.lang.String, prb[], wo2[]] */
                /* JADX WARN: Type inference failed for: r12v2, types: [h61[], java.lang.String, prb[]] */
                @Override // qkc
                public final void a(Object obj, Object obj2) {
                    String str2;
                    String str3;
                    ?? r10;
                    String a0;
                    char c2;
                    String str4;
                    e85 e85Var = (e85) obj;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                    final Context context2 = context;
                    final int i2 = i;
                    final ewb ewbVar2 = ewbVar;
                    m41 m41Var2 = m41Var;
                    final long j4 = j2;
                    if (e85Var == null) {
                        q08.y(context2, i2, ewbVar2, m41Var2, tL_error, j4);
                        return;
                    }
                    if (sz7.T0(context2, i2, ewbVar2, e85Var.b, 2131749551)) {
                        long j5 = e85Var.b;
                        final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                        final sz7 sz7Var = new sz7(context2, i2, tL_starGiftUnique2, ewbVar2);
                        long j6 = a2;
                        String H = jh6.H(',', "Stars", (int) j6);
                        String a02 = jh6.a0(null, null, 2131749559, hk.j(j5, ik.b).d());
                        String M0 = jh6.M0(2131749369, null);
                        String str5 = j3;
                        if (j4 != 0) {
                            Object[] objArr = {str5, H, a02, fi3.r(i2, j4)};
                            str2 = a02;
                            str3 = H;
                            r10 = 0;
                            a0 = jh6.a0(null, null, 2131749370, objArr);
                        } else {
                            str2 = a02;
                            str3 = H;
                            r10 = 0;
                            a0 = jh6.a0(null, null, 2131749371, str5, str3, str2);
                        }
                        sz7Var.b1(am.V2(a0), M0);
                        String M02 = jh6.M0(2131749472, r10);
                        SpannableStringBuilder c1 = t7b.c1(false, "⭐️ ".concat(jh6.E(j6, ',')), 0.8f, r10);
                        qrb qrbVar = sz7Var.U1;
                        qrbVar.g(M02, c1, r10, r10);
                        qrbVar.g(jh6.M0(2131749358, r10), q08.o(j5), r10, r10);
                        TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                        if (j4 != 0) {
                            qrbVar.g(jh6.M0(2131742590, r10), fi3.k(i2, j4), r10, r10);
                            if (tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                str4 = null;
                                c2 = 0;
                            } else {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
                                ca7.b(spannableStringBuilder, tL_textWithEntities2.entities, false, false, false, false, 0);
                                str4 = null;
                                c2 = 0;
                                qrbVar.g(jh6.M0(2131748330, null), ay3.m(spannableStringBuilder, null, false, null, 0), null, null);
                            }
                        } else {
                            ?? r12 = r10;
                            c2 = 0;
                            qrbVar.g(jh6.M0(2131749469, r12), str5, r12, r12);
                            str4 = r12;
                        }
                        q08.b(sz7Var, tL_starGiftUnique2);
                        Object[] objArr2 = new Object[1];
                        objArr2[c2] = str3;
                        sz7Var.a1(jh6.a0(str4, str4, 2131749361, objArr2));
                        Object[] objArr3 = new Object[1];
                        objArr3[c2] = str2;
                        sz7Var.Y0(jh6.a0(str4, str4, 2131749359, objArr3));
                        sz7Var.l2 = 2131749551;
                        sz7Var.Z0(e85Var);
                        TLRPC.InputPeer inputPeer = j1;
                        boolean z2 = z;
                        long j7 = j;
                        zza zzaVar2 = zzaVar;
                        a0b a0bVar2 = a0bVar;
                        b0b b0bVar2 = b0bVar;
                        sz7Var.s2 = new l08(i2, tL_starGiftUnique2, inputPeer, tL_textWithEntities2, z2, j5, sz7Var, context2, j7, ewbVar2, zzaVar2, m41Var2, a0bVar2, b0bVar2, j4);
                        final long j8 = e;
                        sz7Var.X0(new fe2(i2, tL_starGiftUnique2, j4, j8, a0bVar2, str5, (byte) 6), new yq2(i2, tL_starGiftUnique2, str5, b0bVar2), new xkc() { // from class: m08
                            @Override // xkc
                            public final void a(Object obj3) {
                                String str6 = (String) obj3;
                                boolean equals = "WALLET_SEND_UNCERTAIN".equals(str6);
                                int i3 = i2;
                                long j9 = j4;
                                if (equals) {
                                    TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                    q08.q(i3, tL_starGiftUnique3.slug, true);
                                    String str7 = tL_starGiftUnique3.slug;
                                    long j10 = j9 != 0 ? j9 : j8;
                                    ru7 f = ru7.f(i3);
                                    n08 n08Var = new n08(new nu7[]{r5}, f);
                                    o08 o08Var = new o08(str7, i3, j10, n08Var);
                                    f.a(o08Var, 1);
                                    am.g3(n08Var, 600000L);
                                }
                                q08.y(context2, i3, ewbVar2, sz7Var.j(), str6, j9);
                            }
                        });
                        sz7Var.show();
                    }
                }
            });
        }
    }

    public static int f(Boolean bool, int i, int i2, int i3) {
        return bool == null ? i3 : bool.booleanValue() ? i2 : i;
    }

    public static boolean g(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        if (TextUtils.isEmpty(tL_starGiftUnique.slug) || tL_starGiftUnique.resale_ton_only || p(tL_starGiftUnique) || tL_starGiftUnique.onchain_sale || tL_starGiftUnique.fixed_sale || j < 0) {
            return false;
        }
        fs fsVar = li7.s1(i).n4;
        return fsVar.x.f && fsVar.w0.f && tL_starGiftUnique.getResellAmount(ik.a).a() > 0;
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
        return xz6.m(starGift.num, ',', sb);
    }

    public static String k(long j) {
        return jh6.a0(null, null, 2131749559, hk.j(j, ik.b).d());
    }

    public static SpannableStringBuilder l(long j) {
        return t7b.c1(true, "⭐️ ".concat(hk.j(j, ik.b).d()), 0.8f, null);
    }

    public static SpannableStringBuilder m(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l(j));
        spannableStringBuilder.setSpan(new StrikethroughSpan(), TextUtils.indexOf((CharSequence) spannableStringBuilder, ' ') + 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static String n(long j) {
        return jh6.a0(null, null, 2131749559, c.s(j, false));
    }

    public static SpannableStringBuilder o(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l(j));
        String z = z(j);
        if (z != null) {
            spannableStringBuilder.append((CharSequence) " (~").append((CharSequence) z).append((CharSequence) ")");
        }
        return spannableStringBuilder;
    }

    public static boolean p(TL_stars.StarGift starGift) {
        ArrayList<TL_stars.StarsAmount> arrayList;
        return (!A(starGift) || (arrayList = starGift.resell_amount) == null || arrayList.isEmpty()) ? false : true;
    }

    public static void q(int i, String str, boolean z) {
        HashMap hashMap = a;
        if (z) {
            hashMap.put(i + "_" + str, Long.valueOf(SystemClock.elapsedRealtime()));
            return;
        }
        hashMap.remove(i + "_" + str);
    }

    public static long r(int i, long j) {
        if (j <= 0 || i <= 0) {
            return 0L;
        }
        long j2 = i;
        return (((j % 10000) * j2) / 10000) + ((j / 10000) * j2);
    }

    public static void s(final Context context, final int i, TLMethod tLMethod, final Boolean bool, final ewb ewbVar, final xkc xkcVar, final m41 m41Var, final qkc qkcVar, final d32 d32Var) {
        xkcVar.a(Boolean.TRUE);
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new sc((byte) 0), new qkc() { // from class: g08
            @Override // qkc
            public final void a(Object obj, Object obj2) {
                String str;
                TL_stars.StarGiftOnchainSalePayload starGiftOnchainSalePayload = (TL_stars.StarGiftOnchainSalePayload) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                xkc.this.a(Boolean.FALSE);
                boolean z = starGiftOnchainSalePayload instanceof TL_stars.TL_payments_starGiftOnchainFixedSalePayload;
                Context context2 = context;
                int i2 = i;
                ewb ewbVar2 = ewbVar;
                m41 m41Var2 = m41Var;
                e85 e85Var = null;
                try {
                    if (z) {
                        TL_stars.TL_payments_starGiftOnchainFixedSalePayload tL_payments_starGiftOnchainFixedSalePayload = (TL_stars.TL_payments_starGiftOnchainFixedSalePayload) starGiftOnchainSalePayload;
                        ArrayList<TL_stars.TL_payments_starGiftOnchainOfferTxMessage> arrayList = tL_payments_starGiftOnchainFixedSalePayload.messages;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            e85 a2 = e85.a(tL_payments_starGiftOnchainFixedSalePayload.messages);
                            ArrayList<TL_stars.TL_payments_starGiftOnchainOfferTxMessage> arrayList2 = tL_payments_starGiftOnchainFixedSalePayload.gasless_messages;
                            if (arrayList2 != null && !arrayList2.isEmpty()) {
                                e85 a3 = e85.a(tL_payments_starGiftOnchainFixedSalePayload.gasless_messages);
                                List list = a3.g;
                                if (list == null) {
                                    list = Collections.singletonList(a3);
                                }
                                Iterator it = list.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        e85Var = a3;
                                        break;
                                    } else if (((e85) it.next()).e != 3) {
                                        break;
                                    }
                                }
                                a2.f = e85Var;
                            }
                            e85Var = a2;
                        }
                    } else if (starGiftOnchainSalePayload instanceof TL_stars.TL_payments_starGiftOnchainSalePayload) {
                        TL_stars.TL_payments_starGiftOnchainSalePayload tL_payments_starGiftOnchainSalePayload = (TL_stars.TL_payments_starGiftOnchainSalePayload) starGiftOnchainSalePayload;
                        if (!TextUtils.isEmpty(tL_payments_starGiftOnchainSalePayload.nft_address)) {
                            e85Var = new e85(tL_payments_starGiftOnchainSalePayload.nft_address, tL_payments_starGiftOnchainSalePayload.amount, tL_payments_starGiftOnchainSalePayload.payload, null, 3);
                        }
                    }
                    if (e85Var == null) {
                        d32 d32Var2 = d32Var;
                        if (d32Var2 == null || tL_error == null || (str = tL_error.text) == null || !((Boolean) d32Var2.a(str)).booleanValue()) {
                            q08.w(context2, i2, ewbVar2, m41Var2, tL_error, bool);
                            return;
                        }
                        return;
                    }
                    List list2 = e85Var.g;
                    if (list2 == null) {
                        list2 = Collections.singletonList(e85Var);
                    }
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (((e85) it2.next()).e != 3) {
                            q08.v(context2, i2, ewbVar2, m41Var2, "WALLET_UNSUPPORTED_SEND_MODE", Boolean.valueOf(z));
                            return;
                        }
                    }
                    qkcVar.a(e85Var, Boolean.valueOf(z));
                } catch (Exception e) {
                    lf4.g(e, true);
                    q08.v(context2, i2, ewbVar2, m41Var2, "WALLET_UNSUPPORTED_SEND_MODE", Boolean.valueOf(z));
                }
            }
        });
    }

    public static void t(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.InputPeer inputPeer, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, long j, zza zzaVar, qkc qkcVar) {
        TL_stars.buyStarGiftOnchain buystargiftonchain = new TL_stars.buyStarGiftOnchain();
        buystargiftonchain.slug = tL_starGiftUnique.slug;
        buystargiftonchain.expected_amount = j;
        buystargiftonchain.peer = inputPeer;
        buystargiftonchain.message = tL_textWithEntities;
        buystargiftonchain.show_name = z;
        if (zzaVar != null) {
            zzaVar.a(Boolean.TRUE);
        }
        ConnectionsManager.getInstance(i).sendRequestTyped(buystargiftonchain, new sc((byte) 0), new p((Object) zzaVar, (Object) qkcVar, (Object) tL_starGiftUnique, (byte) 24), 2);
    }

    public static void u(Context context, ewb ewbVar, String str, Boolean bool) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, context);
        String M0 = jh6.M0(bool == null ? R.string.AppName : bool.booleanValue() ? 2131749566 : 2131749567, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        ceVar.U = str;
        j10.u(null, 2131747489, alertDialog$Builder, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x0296 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void v(Context context, int i, ewb ewbVar, m41 m41Var, String str, Boolean bool) {
        byte b2;
        boolean z;
        String M0;
        str.getClass();
        b2 = 7;
        z = true;
        switch (str) {
            case "STARGIFT_ONCHAIN_OFFER_INTENT_CONFLICT":
                M0 = jh6.M0(2131749535, null);
                if (!z && m41Var != null) {
                    m41Var.t(M0, ewbVar).j();
                    break;
                } else {
                    u(context, ewbVar, M0, bool);
                    break;
                }
            case "STARGIFT_ONCHAIN_OFFER_ALREADY_ACTIVE":
                M0 = jh6.M0(2131749537, null);
                if (!z) {
                }
                u(context, ewbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_ITEM_NOT_FOUND":
            case "STARGIFT_ONCHAIN_NOT_FOR_SALE":
                M0 = jh6.M0(f(bool, 2131749588, 2131749587, 2131749587), null);
                if (!z) {
                }
                u(context, ewbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SALE_ACTIVE":
                M0 = jh6.M0(f(bool, 2131749577, 2131749576, 2131749576), null);
                if (!z) {
                }
                u(context, ewbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_PRICE_INVALID":
                fs fsVar = li7.s1(i).n4;
                long f = fsVar.q.f();
                long f2 = fsVar.r.f();
                M0 = (f <= 0 || f2 <= f) ? jh6.M0(2131749579, null) : jh6.a0(null, null, 2131749578, n(f), n(f2));
                z = false;
                if (!z) {
                }
                u(context, ewbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SALE_INACTIVE":
                M0 = jh6.M0(f(bool, 2131749573, 2131749572, 2131749572), null);
                if (!z) {
                }
                u(context, ewbVar, M0, bool);
                break;
            case "WALLET_UNLOCK_FAILED":
            case "LOCAL_STORAGE_ERROR":
                M0 = jh6.M0(2131742693, null);
                if (!z) {
                }
                u(context, ewbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SALE_DISABLED":
                M0 = jh6.M0(f(bool, 2131749575, 2131749574, 2131749574), null);
                z = false;
                if (!z) {
                }
                u(context, ewbVar, M0, bool);
                break;
            case "WALLET_SEND_UNCERTAIN":
                M0 = jh6.M0(2131749568, null);
                z = false;
                if (!z) {
                }
                u(context, ewbVar, M0, bool);
                break;
            case "WALLET_CREATING":
                M0 = jh6.M0(2131749563, null);
                if (!z) {
                }
                u(context, ewbVar, M0, bool);
                break;
            case "WALLET_SEND_FAILED":
            case "WALLET_TRANSFER_SEND_FAILED":
                M0 = jh6.M0(2131749569, null);
                z = false;
                if (!z) {
                }
                u(context, ewbVar, M0, bool);
                break;
            case "TRANSACTION_CREATION_FAILED":
                M0 = jh6.M0(2131749565, null);
                if (!z) {
                }
                u(context, ewbVar, M0, bool);
                break;
            case "PEER_INVALID":
                M0 = jh6.M0(f(bool, 2131749590, 2131749589, 2131749589), null);
                z = false;
                if (!z) {
                }
                u(context, ewbVar, M0, bool);
                break;
            case "WALLET_UNSUPPORTED_SEND_MODE":
                M0 = jh6.M0(2131749564, null);
                z = false;
                if (!z) {
                }
                u(context, ewbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_NOT_OWNER":
                M0 = jh6.M0(f(bool, 2131749584, 2131749583, 2131749584), null);
                z = false;
                if (!z) {
                }
                u(context, ewbVar, M0, bool);
                break;
            case "PASSCODE_FAILED":
            case "WALLET_SEND_CANCELLED":
                break;
            case "STARGIFT_ONCHAIN_NOT_MINTED":
                M0 = jh6.M0(f(bool, 2131749586, 2131749585, 2131749585), null);
                z = false;
                if (!z) {
                }
                u(context, ewbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_OFFER_NOT_ACTIVE":
                M0 = jh6.M0(2131749582, null);
                if (!z) {
                }
                u(context, ewbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SELF_PURCHASE":
                M0 = jh6.M0(f(bool, 2131749571, 2131749570, 2131749570), null);
                z = false;
                if (!z) {
                }
                u(context, ewbVar, M0, bool);
                break;
            case "WALLET_UNAVAILABLE":
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, context);
                String M02 = jh6.M0(2131749446, null);
                ce ceVar = alertDialog$Builder.a;
                ceVar.S = M02;
                ceVar.U = jh6.M0(f(bool, 2131749562, 2131749561, 2131749561), null);
                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                alertDialog$Builder.j(jh6.M0(2131749481, null), new mt7(b2));
                alertDialog$Builder.o();
                break;
            case "STARGIFT_ONCHAIN_PRICE_CHANGED":
                M0 = jh6.M0(f(bool, 2131749581, 2131749580, 2131749580), null);
                z = false;
                if (!z) {
                }
                u(context, ewbVar, M0, bool);
                break;
            default:
                if (m41Var == null) {
                    m41.c0(str);
                    break;
                } else {
                    m41Var.f0(str, false);
                    break;
                }
        }
    }

    public static void w(Context context, int i, ewb ewbVar, m41 m41Var, TLRPC.TL_error tL_error, Boolean bool) {
        String str;
        if (tL_error == null || (str = tL_error.text) == null) {
            str = "NULL_ERROR";
        }
        v(context, i, ewbVar, m41Var, str, bool);
    }

    public static void x(TL_stars.StarGift starGift, String str) {
        am.f3(new fk7(starGift, str, (byte) 28));
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void y(Context context, int i, ewb ewbVar, m41 m41Var, Object obj, long j) {
        String str;
        String str2;
        if (obj instanceof TLRPC.TL_error) {
            str2 = ((TLRPC.TL_error) obj).text;
        } else {
            if (!(obj instanceof String)) {
                str = null;
                if (str != null) {
                    v(context, i, ewbVar, m41Var, "NULL_ERROR", null);
                    return;
                }
                switch (str) {
                    case "USER_DISALLOWED_STARGIFTS":
                        u(context, ewbVar, jh6.a0(null, null, 2131749367, j != 0 ? fi3.r(i, j) : ""), null);
                        break;
                    case "STARGIFT_NOT_FOUND":
                    case "STARGIFT_RESELL_NOT_ALLOWED":
                        if (m41Var == null) {
                            u(context, ewbVar, jh6.M0(2131749366, null), null);
                            break;
                        } else {
                            gwb.x(null, 2131749366, m41Var, ewbVar);
                            break;
                        }
                    case "STARGIFT_ONCHAIN_SALE_DISABLED":
                        u(context, ewbVar, jh6.M0(2131749368, null), null);
                        break;
                    case "PEER_INVALID":
                        u(context, ewbVar, jh6.M0(2131749362, null), null);
                        break;
                    case "STARGIFT_ONCHAIN_PRICE_CHANGED":
                        u(context, ewbVar, jh6.M0(2131749363, null), null);
                        break;
                    case "STARGIFT_MESSAGE_INVALID":
                        u(context, ewbVar, jh6.M0(2131749364, null), null);
                        break;
                    default:
                        v(context, i, ewbVar, m41Var, str, null);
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

    public static String z(long j) {
        double f = hk.j(j, ik.b).f();
        if (f <= 0.0d) {
            return null;
        }
        mj0.h();
        return mj0.f("USD", 2, (long) (f * 100.0d), false);
    }
}
