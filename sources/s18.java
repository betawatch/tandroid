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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public abstract class s18 {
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

    public static void a(r08 r08Var, String str, TL_stars.StarGiftAttribute starGiftAttribute) {
        if (starGiftAttribute == null) {
            return;
        }
        Integer[] numArr = new Integer[1];
        String v1 = p4b.v1(starGiftAttribute.rarity, numArr);
        ctb ctbVar = r08Var.U1;
        String str2 = starGiftAttribute.name;
        if (TextUtils.isEmpty(v1)) {
            v1 = null;
        }
        ctbVar.f(str, str2, v1, null, numArr[0]);
    }

    public static void b(r08 r08Var, TL_stars.StarGift starGift) {
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) a7b.i(starGift.attributes, TL_stars.starGiftAttributeModel.class);
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) a7b.i(starGift.attributes, TL_stars.starGiftAttributePattern.class);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) a7b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        a(r08Var, fi6.M0(2131750338, null), stargiftattributemodel);
        a(r08Var, fi6.M0(2131750331, null), stargiftattributepattern);
        a(r08Var, fi6.M0(2131750339, null), stargiftattributebackdrop);
    }

    public static void c(r08 r08Var, long j, int i, rxb rxbVar) {
        ctb ctbVar = r08Var.U1;
        if (i < 0) {
            return;
        }
        if (i > 0) {
            ctbVar.g(fi6.M0(2131749503, null), TextUtils.concat(l(r(i, j)), " ", l61.b(i(i), null, rxbVar, null)), null, null);
        }
        ctbVar.g(fi6.M0(2131749460, null), l(j - r(i, j)), null, null);
    }

    public static void d(final Context context, final int i, final TL_stars.TL_starGiftUnique tL_starGiftUnique, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final rxb rxbVar, final qmc qmcVar, final m41 m41Var, final Runnable runnable, final Runnable runnable2, final f49 f49Var, final i1b i1bVar) {
        if (tL_starGiftUnique == null || TextUtils.isEmpty(tL_starGiftUnique.slug)) {
            return;
        }
        final long e = wkc.h(i).e();
        long j2 = (j == 0 || j == e) ? 0L : j;
        TLRPC.InputPeer j1 = j2 != 0 ? ij7.s1(i).j1(j2) : null;
        if (j2 == 0 || j1 != null) {
            final c D = c.D(i);
            if (D.e == null) {
                qmcVar.a(Boolean.TRUE);
                Runnable runnable3 = new Runnable() { // from class: r18
                    @Override // java.lang.Runnable
                    public final void run() {
                        Boolean bool = Boolean.FALSE;
                        qmc qmcVar2 = qmc.this;
                        qmcVar2.a(bool);
                        TL_wallet.WalletState walletState = D.e;
                        m41 m41Var2 = m41Var;
                        if (walletState != null) {
                            s18.d(context, i, tL_starGiftUnique, j, tL_textWithEntities, z, rxbVar, qmcVar2, m41Var2, runnable, runnable2, f49Var, i1bVar);
                        } else if (m41Var2 != null) {
                            m41Var2.Z(null).j();
                        }
                    }
                };
                if (D.e != null) {
                    runnable3.run();
                    return;
                }
                D.w.add(runnable3);
                if (D.D == -1) {
                    D.l0();
                    return;
                }
                return;
            }
            final long j3 = tL_starGiftUnique.getResellAmount(jk.b).b;
            TLRPC.InputPeer inputPeer = j1;
            long A = D.A();
            if (A < j3 && s75.c(i)) {
                qmcVar.a(Boolean.TRUE);
                b18 b18Var = new b18(qmcVar, A, j3, context, i, rxbVar, tL_starGiftUnique, j, tL_textWithEntities, z, m41Var, runnable, runnable2, f49Var, i1bVar);
                boolean z2 = o21.a;
                ey4 ey4Var = new ey4((Object) b18Var, (byte) 4);
                TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
                tL_payments_getStarsRevenueStats.ton = true;
                tL_payments_getStarsRevenueStats.peer = new TLRPC.TL_inputPeerSelf();
                ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsRevenueStats, new tf(ey4Var, (byte) 29));
                return;
            }
            if (r08.T0(context, i, rxbVar, j3, 2131749542)) {
                TL_stars.buyStarGiftOnchain buystargiftonchain = new TL_stars.buyStarGiftOnchain();
                buystargiftonchain.slug = tL_starGiftUnique.slug;
                buystargiftonchain.expected_amount = j3;
                buystargiftonchain.peer = inputPeer;
                buystargiftonchain.message = tL_textWithEntities;
                buystargiftonchain.show_name = z;
                final String j4 = j(tL_starGiftUnique);
                final long j5 = j2;
                final c18 c18Var = new c18(context, i, tL_starGiftUnique, j3, rxbVar, qmcVar, m41Var, j, tL_textWithEntities, z, runnable, runnable2, f49Var, i1bVar);
                s(context, i, buystargiftonchain, Boolean.valueOf(tL_starGiftUnique.fixed_sale), rxbVar, qmcVar, m41Var, new jmc() { // from class: d18
                    @Override // jmc
                    public final void a(Object obj, Object obj2) {
                        String str;
                        u85 u85Var = (u85) obj;
                        Boolean bool = (Boolean) obj2;
                        boolean booleanValue = bool.booleanValue();
                        long j6 = j3;
                        if (!booleanValue && u85Var.b != j6) {
                            c18Var.run();
                            return;
                        }
                        u85Var.h = new TL_wallet.walletOnchainGiftActionBuy();
                        long j7 = u85Var.b;
                        final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                        u85Var.i = tL_starGiftUnique2;
                        Context context2 = context;
                        final int i2 = i;
                        rxb rxbVar2 = rxbVar;
                        r08 r08Var = new r08(context2, i2, tL_starGiftUnique2, rxbVar2);
                        String M0 = fi6.M0(2131749590, null);
                        int i3 = bool.booleanValue() ? 2131749591 : 2131749592;
                        String a0 = fi6.a0(null, null, 2131749550, ik.j(j6, jk.b).d());
                        final String str2 = j4;
                        r08Var.b1(bm.V2(fi6.a0(null, null, i3, str2, a0)), M0);
                        String M02 = fi6.M0(2131749463, null);
                        SpannableStringBuilder o = s18.o(j6);
                        ctb ctbVar = r08Var.U1;
                        ctbVar.g(M02, o, null, null);
                        if (j7 > j6) {
                            ctbVar.g(fi6.M0(2131749468, null), s18.l(j7 - j6), null, null);
                        }
                        final long j8 = j5;
                        if (j8 != 0) {
                            ctbVar.g(fi6.M0(2131742573, null), ri3.k(i2, j8), null, null);
                            TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                            if (tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                str = null;
                            } else {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
                                xa7.b(spannableStringBuilder, tL_textWithEntities2.entities, false, false, false, false, 0);
                                str = null;
                                ctbVar.g(fi6.M0(2131748321, null), oy3.m(spannableStringBuilder, null, false, null, 0), null, null);
                            }
                        } else {
                            str = null;
                            ctbVar.g(fi6.M0(2131749460, null), str2, null, null);
                        }
                        s18.b(r08Var, tL_starGiftUnique2);
                        r08Var.Y0(fi6.M0(2131749593, str));
                        r08Var.l2 = 2131749542;
                        r08Var.Z0(u85Var);
                        Runnable runnable4 = runnable;
                        final i1b i1bVar2 = i1bVar;
                        bf bfVar = new bf(runnable4, tL_starGiftUnique2, j8, str2, i2, i1bVar2);
                        final f49 f49Var2 = f49Var;
                        final Runnable runnable5 = runnable2;
                        final long j9 = e;
                        r08Var.X0(bfVar, new qmc() { // from class: e18
                            @Override // qmc
                            public final void a(Object obj3) {
                                boolean booleanValue2 = ((Boolean) obj3).booleanValue();
                                TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                String str3 = str2;
                                i1b i1bVar3 = i1bVar2;
                                if (!booleanValue2) {
                                    f49 f49Var3 = f49.this;
                                    if (f49Var3 != null) {
                                        f49Var3.run();
                                    }
                                    s18.x(tL_starGiftUnique3, fi6.a0(null, null, 2131749551, str3), i1bVar3);
                                    return;
                                }
                                runnable5.run();
                                int i4 = i2;
                                a7b.v(i4, false).O(tL_starGiftUnique3.slug);
                                long j10 = j8;
                                if (j10 != 0) {
                                    a7b.v(i4, false).M(j10);
                                    s18.x(tL_starGiftUnique3, fi6.a0(null, null, 2131749594, str3, ri3.r(i4, j10)), i1bVar3);
                                    return;
                                }
                                a7b.v(i4, false).M(j9);
                                c D2 = c.D(i4);
                                String str4 = tL_starGiftUnique3.gift_address;
                                t75 t75Var = D2.C;
                                bm.r(t75Var);
                                D2.z = str4;
                                D2.A = null;
                                D2.B = 0;
                                D2.B().d();
                                D2.H().h();
                                D2.M();
                                int i5 = D2.B;
                                long[] jArr = c.V;
                                if (i5 < 7) {
                                    D2.B = i5 + 1;
                                    bm.g3(t75Var, jArr[i5]);
                                }
                                s18.x(tL_starGiftUnique3, fi6.a0(null, null, 2131749595, str3), i1bVar3);
                            }
                        }, new f18(context2, i2, rxbVar2, r08Var, bool, (byte) 0));
                        r08Var.show();
                    }
                }, new d32(c18Var, (byte) 6));
            }
        }
    }

    public static void e(final Context context, final int i, final TL_stars.TL_starGiftUnique tL_starGiftUnique, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final rxb rxbVar, final k1b k1bVar, final m41 m41Var, final l1b l1bVar, final m1b m1bVar) {
        if (TextUtils.isEmpty(tL_starGiftUnique.slug) || j < 0) {
            return;
        }
        final long e = wkc.h(i).e();
        final long j2 = (j == 0 || j == e) ? 0L : j;
        final TLRPC.InputPeer j1 = j2 != 0 ? ij7.s1(i).j1(j2) : null;
        if (j2 == 0 || j1 != null) {
            String str = tL_starGiftUnique.slug;
            HashMap hashMap = a;
            Long l = (Long) hashMap.get(i + "_" + str);
            if (l != null) {
                if (SystemClock.elapsedRealtime() - l.longValue() <= 600000) {
                    u(context, rxbVar, fi6.M0(2131749356, null), null);
                    return;
                }
                hashMap.remove(i + "_" + str);
            }
            final long a2 = tL_starGiftUnique.getResellAmount(jk.a).a();
            final String j3 = j(tL_starGiftUnique);
            t(i, tL_starGiftUnique, j1, tL_textWithEntities, z, 0L, k1bVar, new jmc() { // from class: l18
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r10v15 */
                /* JADX WARN: Type inference failed for: r10v4 */
                /* JADX WARN: Type inference failed for: r10v5, types: [btb[], ip2[], java.lang.String, k61[]] */
                /* JADX WARN: Type inference failed for: r12v2, types: [btb[], java.lang.String, k61[]] */
                @Override // jmc
                public final void a(Object obj, Object obj2) {
                    String str2;
                    String str3;
                    ?? r10;
                    String a0;
                    char c2;
                    String str4;
                    u85 u85Var = (u85) obj;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                    final Context context2 = context;
                    final int i2 = i;
                    final rxb rxbVar2 = rxbVar;
                    m41 m41Var2 = m41Var;
                    final long j4 = j2;
                    if (u85Var == null) {
                        s18.y(context2, i2, rxbVar2, m41Var2, tL_error, j4);
                        return;
                    }
                    if (r08.T0(context2, i2, rxbVar2, u85Var.b, 2131749542)) {
                        long j5 = u85Var.b;
                        final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                        final r08 r08Var = new r08(context2, i2, tL_starGiftUnique2, rxbVar2);
                        long j6 = a2;
                        String H = fi6.H(',', "Stars", (int) j6);
                        String a02 = fi6.a0(null, null, 2131749550, ik.j(j5, jk.b).d());
                        String M0 = fi6.M0(2131749360, null);
                        String str5 = j3;
                        if (j4 != 0) {
                            Object[] objArr = {str5, H, a02, ri3.r(i2, j4)};
                            str2 = a02;
                            str3 = H;
                            r10 = 0;
                            a0 = fi6.a0(null, null, 2131749361, objArr);
                        } else {
                            str2 = a02;
                            str3 = H;
                            r10 = 0;
                            a0 = fi6.a0(null, null, 2131749362, str5, str3, str2);
                        }
                        r08Var.b1(bm.V2(a0), M0);
                        String M02 = fi6.M0(2131749463, r10);
                        SpannableStringBuilder c1 = g9b.c1(false, "⭐️ ".concat(fi6.E(j6, ',')), 0.8f, r10);
                        ctb ctbVar = r08Var.U1;
                        ctbVar.g(M02, c1, r10, r10);
                        ctbVar.g(fi6.M0(2131749349, r10), s18.o(j5), r10, r10);
                        TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                        if (j4 != 0) {
                            ctbVar.g(fi6.M0(2131742573, r10), ri3.k(i2, j4), r10, r10);
                            if (tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                str4 = null;
                                c2 = 0;
                            } else {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
                                xa7.b(spannableStringBuilder, tL_textWithEntities2.entities, false, false, false, false, 0);
                                str4 = null;
                                c2 = 0;
                                ctbVar.g(fi6.M0(2131748321, null), oy3.m(spannableStringBuilder, null, false, null, 0), null, null);
                            }
                        } else {
                            ?? r12 = r10;
                            c2 = 0;
                            ctbVar.g(fi6.M0(2131749460, r12), str5, r12, r12);
                            str4 = r12;
                        }
                        s18.b(r08Var, tL_starGiftUnique2);
                        Object[] objArr2 = new Object[1];
                        objArr2[c2] = str3;
                        r08Var.a1(fi6.a0(str4, str4, 2131749352, objArr2));
                        Object[] objArr3 = new Object[1];
                        objArr3[c2] = str2;
                        r08Var.Y0(fi6.a0(str4, str4, 2131749350, objArr3));
                        r08Var.l2 = 2131749542;
                        r08Var.Z0(u85Var);
                        TLRPC.InputPeer inputPeer = j1;
                        boolean z2 = z;
                        long j7 = j;
                        k1b k1bVar2 = k1bVar;
                        l1b l1bVar2 = l1bVar;
                        m1b m1bVar2 = m1bVar;
                        r08Var.s2 = new m18(i2, tL_starGiftUnique2, inputPeer, tL_textWithEntities2, z2, j5, r08Var, context2, j7, rxbVar2, k1bVar2, m41Var2, l1bVar2, m1bVar2, j4);
                        final long j8 = e;
                        r08Var.X0(new le2(i2, tL_starGiftUnique2, j4, j8, l1bVar2, str5, (byte) 6), new kr2(i2, tL_starGiftUnique2, str5, m1bVar2), new qmc() { // from class: o18
                            @Override // qmc
                            public final void a(Object obj3) {
                                String str6 = (String) obj3;
                                boolean equals = "WALLET_SEND_UNCERTAIN".equals(str6);
                                int i3 = i2;
                                long j9 = j4;
                                if (equals) {
                                    TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                    s18.q(i3, tL_starGiftUnique3.slug, true);
                                    String str7 = tL_starGiftUnique3.slug;
                                    long j10 = j9 != 0 ? j9 : j8;
                                    ov7 f = ov7.f(i3);
                                    k18 k18Var = new k18(new kv7[]{r5}, f);
                                    n18 n18Var = new n18(str7, i3, j10, k18Var);
                                    f.a(n18Var, 1);
                                    bm.g3(k18Var, 600000L);
                                }
                                s18.y(context2, i3, rxbVar2, r08Var.j(), str6, j9);
                            }
                        });
                        r08Var.show();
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
        gs gsVar = ij7.s1(i).n4;
        return gsVar.x.f && gsVar.w0.f && tL_starGiftUnique.getResellAmount(jk.a).a() > 0;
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
        return a37.m(starGift.num, ',', sb);
    }

    public static String k(long j) {
        return fi6.a0(null, null, 2131749550, ik.j(j, jk.b).d());
    }

    public static SpannableStringBuilder l(long j) {
        return g9b.c1(true, "⭐️ ".concat(ik.j(j, jk.b).d()), 0.8f, null);
    }

    public static SpannableStringBuilder m(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l(j));
        spannableStringBuilder.setSpan(new StrikethroughSpan(), TextUtils.indexOf((CharSequence) spannableStringBuilder, ' ') + 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static String n(long j) {
        return fi6.a0(null, null, 2131749550, c.s(j, false));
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

    public static void s(final Context context, final int i, TLMethod tLMethod, final Boolean bool, final rxb rxbVar, final qmc qmcVar, final m41 m41Var, final jmc jmcVar, final d32 d32Var) {
        qmcVar.a(Boolean.TRUE);
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new tc((byte) 0), new jmc() { // from class: i18
            @Override // jmc
            public final void a(Object obj, Object obj2) {
                String str;
                TL_stars.StarGiftOnchainSalePayload starGiftOnchainSalePayload = (TL_stars.StarGiftOnchainSalePayload) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                qmc.this.a(Boolean.FALSE);
                boolean z = starGiftOnchainSalePayload instanceof TL_stars.TL_payments_starGiftOnchainFixedSalePayload;
                Context context2 = context;
                int i2 = i;
                rxb rxbVar2 = rxbVar;
                m41 m41Var2 = m41Var;
                u85 u85Var = null;
                try {
                    if (z) {
                        TL_stars.TL_payments_starGiftOnchainFixedSalePayload tL_payments_starGiftOnchainFixedSalePayload = (TL_stars.TL_payments_starGiftOnchainFixedSalePayload) starGiftOnchainSalePayload;
                        ArrayList<TL_stars.TL_payments_starGiftOnchainOfferTxMessage> arrayList = tL_payments_starGiftOnchainFixedSalePayload.messages;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            u85 a2 = u85.a(tL_payments_starGiftOnchainFixedSalePayload.messages);
                            ArrayList<TL_stars.TL_payments_starGiftOnchainOfferTxMessage> arrayList2 = tL_payments_starGiftOnchainFixedSalePayload.gasless_messages;
                            if (arrayList2 != null && !arrayList2.isEmpty()) {
                                u85 a3 = u85.a(tL_payments_starGiftOnchainFixedSalePayload.gasless_messages);
                                List list = a3.g;
                                if (list == null) {
                                    list = Collections.singletonList(a3);
                                }
                                Iterator it = list.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        u85Var = a3;
                                        break;
                                    } else if (((u85) it.next()).e != 3) {
                                        break;
                                    }
                                }
                                a2.f = u85Var;
                            }
                            u85Var = a2;
                        }
                    } else if (starGiftOnchainSalePayload instanceof TL_stars.TL_payments_starGiftOnchainSalePayload) {
                        TL_stars.TL_payments_starGiftOnchainSalePayload tL_payments_starGiftOnchainSalePayload = (TL_stars.TL_payments_starGiftOnchainSalePayload) starGiftOnchainSalePayload;
                        if (!TextUtils.isEmpty(tL_payments_starGiftOnchainSalePayload.nft_address)) {
                            u85Var = new u85(tL_payments_starGiftOnchainSalePayload.nft_address, tL_payments_starGiftOnchainSalePayload.amount, tL_payments_starGiftOnchainSalePayload.payload, null, 3);
                        }
                    }
                    if (u85Var == null) {
                        d32 d32Var2 = d32Var;
                        if (d32Var2 == null || tL_error == null || (str = tL_error.text) == null || !((Boolean) d32Var2.a(str)).booleanValue()) {
                            s18.w(context2, i2, rxbVar2, m41Var2, tL_error, bool);
                            return;
                        }
                        return;
                    }
                    List list2 = u85Var.g;
                    if (list2 == null) {
                        list2 = Collections.singletonList(u85Var);
                    }
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (((u85) it2.next()).e != 3) {
                            s18.v(context2, i2, rxbVar2, m41Var2, "WALLET_UNSUPPORTED_SEND_MODE", Boolean.valueOf(z));
                            return;
                        }
                    }
                    jmcVar.a(u85Var, Boolean.valueOf(z));
                } catch (Exception e) {
                    zf4.g(e, true);
                    s18.v(context2, i2, rxbVar2, m41Var2, "WALLET_UNSUPPORTED_SEND_MODE", Boolean.valueOf(z));
                }
            }
        });
    }

    public static void t(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.InputPeer inputPeer, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, long j, k1b k1bVar, jmc jmcVar) {
        TL_stars.buyStarGiftOnchain buystargiftonchain = new TL_stars.buyStarGiftOnchain();
        buystargiftonchain.slug = tL_starGiftUnique.slug;
        buystargiftonchain.expected_amount = j;
        buystargiftonchain.peer = inputPeer;
        buystargiftonchain.message = tL_textWithEntities;
        buystargiftonchain.show_name = z;
        if (k1bVar != null) {
            k1bVar.a(Boolean.TRUE);
        }
        ConnectionsManager.getInstance(i).sendRequestTyped(buystargiftonchain, new tc((byte) 0), new p((Object) k1bVar, (Object) jmcVar, (Object) tL_starGiftUnique, (byte) 24), 2);
    }

    public static void u(Context context, rxb rxbVar, String str, Boolean bool) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, context);
        String M0 = fi6.M0(bool == null ? R.string.AppName : bool.booleanValue() ? 2131749557 : 2131749558, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = str;
        o40.v(null, 2131747473, alertDialog$Builder, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x0296 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void v(Context context, int i, rxb rxbVar, m41 m41Var, String str, Boolean bool) {
        byte b2;
        boolean z;
        String M0;
        str.getClass();
        b2 = 8;
        z = true;
        switch (str) {
            case "STARGIFT_ONCHAIN_OFFER_INTENT_CONFLICT":
                M0 = fi6.M0(2131749526, null);
                if (!z && m41Var != null) {
                    m41Var.t(M0, rxbVar).j();
                    break;
                } else {
                    u(context, rxbVar, M0, bool);
                    break;
                }
            case "STARGIFT_ONCHAIN_OFFER_ALREADY_ACTIVE":
                M0 = fi6.M0(2131749528, null);
                if (!z) {
                }
                u(context, rxbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_ITEM_NOT_FOUND":
            case "STARGIFT_ONCHAIN_NOT_FOR_SALE":
                M0 = fi6.M0(f(bool, 2131749579, 2131749578, 2131749578), null);
                if (!z) {
                }
                u(context, rxbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SALE_ACTIVE":
                M0 = fi6.M0(f(bool, 2131749568, 2131749567, 2131749567), null);
                if (!z) {
                }
                u(context, rxbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_PRICE_INVALID":
                gs gsVar = ij7.s1(i).n4;
                long f = gsVar.q.f();
                long f2 = gsVar.r.f();
                M0 = (f <= 0 || f2 <= f) ? fi6.M0(2131749570, null) : fi6.a0(null, null, 2131749569, n(f), n(f2));
                z = false;
                if (!z) {
                }
                u(context, rxbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SALE_INACTIVE":
                M0 = fi6.M0(f(bool, 2131749564, 2131749563, 2131749563), null);
                if (!z) {
                }
                u(context, rxbVar, M0, bool);
                break;
            case "WALLET_UNLOCK_FAILED":
            case "LOCAL_STORAGE_ERROR":
                M0 = fi6.M0(2131742676, null);
                if (!z) {
                }
                u(context, rxbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SALE_DISABLED":
                M0 = fi6.M0(f(bool, 2131749566, 2131749565, 2131749565), null);
                z = false;
                if (!z) {
                }
                u(context, rxbVar, M0, bool);
                break;
            case "WALLET_SEND_UNCERTAIN":
                M0 = fi6.M0(2131749559, null);
                z = false;
                if (!z) {
                }
                u(context, rxbVar, M0, bool);
                break;
            case "WALLET_CREATING":
                M0 = fi6.M0(2131749554, null);
                if (!z) {
                }
                u(context, rxbVar, M0, bool);
                break;
            case "WALLET_SEND_FAILED":
            case "WALLET_TRANSFER_SEND_FAILED":
                M0 = fi6.M0(2131749560, null);
                z = false;
                if (!z) {
                }
                u(context, rxbVar, M0, bool);
                break;
            case "TRANSACTION_CREATION_FAILED":
                M0 = fi6.M0(2131749556, null);
                if (!z) {
                }
                u(context, rxbVar, M0, bool);
                break;
            case "PEER_INVALID":
                M0 = fi6.M0(f(bool, 2131749581, 2131749580, 2131749580), null);
                z = false;
                if (!z) {
                }
                u(context, rxbVar, M0, bool);
                break;
            case "WALLET_UNSUPPORTED_SEND_MODE":
                M0 = fi6.M0(2131749555, null);
                z = false;
                if (!z) {
                }
                u(context, rxbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_NOT_OWNER":
                M0 = fi6.M0(f(bool, 2131749575, 2131749574, 2131749575), null);
                z = false;
                if (!z) {
                }
                u(context, rxbVar, M0, bool);
                break;
            case "PASSCODE_FAILED":
            case "WALLET_SEND_CANCELLED":
                break;
            case "STARGIFT_ONCHAIN_NOT_MINTED":
                M0 = fi6.M0(f(bool, 2131749577, 2131749576, 2131749576), null);
                z = false;
                if (!z) {
                }
                u(context, rxbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_OFFER_NOT_ACTIVE":
                M0 = fi6.M0(2131749573, null);
                if (!z) {
                }
                u(context, rxbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SELF_PURCHASE":
                M0 = fi6.M0(f(bool, 2131749562, 2131749561, 2131749561), null);
                z = false;
                if (!z) {
                }
                u(context, rxbVar, M0, bool);
                break;
            case "WALLET_UNAVAILABLE":
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, context);
                String M02 = fi6.M0(2131749437, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M02;
                deVar.U = fi6.M0(f(bool, 2131749553, 2131749552, 2131749552), null);
                alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                alertDialog$Builder.j(fi6.M0(2131749472, null), new ms7(b2));
                alertDialog$Builder.o();
                break;
            case "STARGIFT_ONCHAIN_PRICE_CHANGED":
                M0 = fi6.M0(f(bool, 2131749572, 2131749571, 2131749571), null);
                z = false;
                if (!z) {
                }
                u(context, rxbVar, M0, bool);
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

    public static void w(Context context, int i, rxb rxbVar, m41 m41Var, TLRPC.TL_error tL_error, Boolean bool) {
        String str;
        if (tL_error == null || (str = tL_error.text) == null) {
            str = "NULL_ERROR";
        }
        v(context, i, rxbVar, m41Var, str, bool);
    }

    public static void x(TL_stars.StarGift starGift, String str, i1b i1bVar) {
        bm.f3(new cj7(i1bVar, starGift, str, (byte) 24));
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void y(Context context, int i, rxb rxbVar, m41 m41Var, Object obj, long j) {
        String str;
        String str2;
        if (obj instanceof TLRPC.TL_error) {
            str2 = ((TLRPC.TL_error) obj).text;
        } else {
            if (!(obj instanceof String)) {
                str = null;
                if (str != null) {
                    v(context, i, rxbVar, m41Var, "NULL_ERROR", null);
                    return;
                }
                switch (str) {
                    case "USER_DISALLOWED_STARGIFTS":
                        u(context, rxbVar, fi6.a0(null, null, 2131749358, j != 0 ? ri3.r(i, j) : ""), null);
                        break;
                    case "STARGIFT_NOT_FOUND":
                    case "STARGIFT_RESELL_NOT_ALLOWED":
                        if (m41Var == null) {
                            u(context, rxbVar, fi6.M0(2131749357, null), null);
                            break;
                        } else {
                            c4c.x(null, 2131749357, m41Var, rxbVar);
                            break;
                        }
                    case "STARGIFT_ONCHAIN_SALE_DISABLED":
                        u(context, rxbVar, fi6.M0(2131749359, null), null);
                        break;
                    case "PEER_INVALID":
                        u(context, rxbVar, fi6.M0(2131749353, null), null);
                        break;
                    case "STARGIFT_ONCHAIN_PRICE_CHANGED":
                        u(context, rxbVar, fi6.M0(2131749354, null), null);
                        break;
                    case "STARGIFT_MESSAGE_INVALID":
                        u(context, rxbVar, fi6.M0(2131749355, null), null);
                        break;
                    default:
                        v(context, i, rxbVar, m41Var, str, null);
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
        double f = ik.j(j, jk.b).f();
        if (f <= 0.0d) {
            return null;
        }
        mj0.h();
        return mj0.f("USD", 2, (long) (f * 100.0d), false);
    }
}
