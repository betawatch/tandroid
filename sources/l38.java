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
import org.telegram.tlgen.TLMethod_payments_buyStarGiftOnchain;
import org.telegram.tlgen.TLMethod_payments_getStarsRevenueStats;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public abstract class l38 {
    public static final HashMap a = new HashMap();
    public static final int[] b = {3000, 3000, 4000, 5000, 10000, 15000, 30000, 60000};
    public static final int[] c = {5000, 10000, 15000, 30000, 60000, 120000, 180000, 300000};

    public static String A(long j) {
        double f = ik.j(j, jk.b).f();
        if (f <= 0.0d) {
            return null;
        }
        mj0.h();
        return mj0.f("USD", 2, (long) (f * 100.0d), false);
    }

    public static boolean B(TL_stars.StarGift starGift) {
        if (!(starGift instanceof TL_stars.TL_starGiftUnique)) {
            return false;
        }
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
        return tL_starGiftUnique.onchain_sale || tL_starGiftUnique.fixed_sale;
    }

    public static void a(k28 k28Var, String str, TL_stars.StarGiftAttribute starGiftAttribute) {
        if (starGiftAttribute == null) {
            return;
        }
        Integer[] numArr = new Integer[1];
        String y1 = o6b.y1(starGiftAttribute.rarity, numArr);
        vvb vvbVar = k28Var.U1;
        String str2 = starGiftAttribute.name;
        if (TextUtils.isEmpty(y1)) {
            y1 = null;
        }
        vvbVar.f(str, str2, y1, null, numArr[0]);
    }

    public static void b(k28 k28Var, TL_stars.StarGift starGift) {
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) a9b.i(starGift.attributes, TL_stars.starGiftAttributeModel.class);
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) a9b.i(starGift.attributes, TL_stars.starGiftAttributePattern.class);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) a9b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        a(k28Var, wi6.M0(2131750301, null), stargiftattributemodel);
        a(k28Var, wi6.M0(2131750294, null), stargiftattributepattern);
        a(k28Var, wi6.M0(2131750302, null), stargiftattributebackdrop);
    }

    public static void c(k28 k28Var, long j, int i, k0c k0cVar) {
        vvb vvbVar = k28Var.U1;
        if (i < 0) {
            return;
        }
        if (i > 0) {
            vvbVar.g(wi6.M0(2131749466, null), TextUtils.concat(l(r(i, j)), " ", i61.b(i(i), null, k0cVar, null)), null, null);
        }
        vvbVar.g(wi6.M0(2131749423, null), l(j - r(i, j)), null, null);
    }

    public static void d(final Context context, final int i, final TL_stars.TL_starGiftUnique tL_starGiftUnique, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final k0c k0cVar, final cqc cqcVar, final j41 j41Var, final Runnable runnable, final Runnable runnable2, final j69 j69Var, final f3b f3bVar) {
        if (tL_starGiftUnique == null || TextUtils.isEmpty(tL_starGiftUnique.slug)) {
            return;
        }
        final long e = znc.h(i).e();
        long j2 = (j == 0 || j == e) ? 0L : j;
        TLRPC.InputPeer l1 = j2 != 0 ? pk7.u1(i).l1(j2) : null;
        if (j2 == 0 || l1 != null) {
            final c F = c.F(i);
            if (F.e == null) {
                cqcVar.a(Boolean.TRUE);
                Runnable runnable3 = new Runnable() { // from class: k38
                    @Override // java.lang.Runnable
                    public final void run() {
                        Boolean bool = Boolean.FALSE;
                        cqc cqcVar2 = cqc.this;
                        cqcVar2.a(bool);
                        TL_wallet.WalletState walletState = F.e;
                        j41 j41Var2 = j41Var;
                        if (walletState != null) {
                            l38.d(context, i, tL_starGiftUnique, j, tL_textWithEntities, z, k0cVar, cqcVar2, j41Var2, runnable, runnable2, j69Var, f3bVar);
                        } else if (j41Var2 != null) {
                            j41Var2.Z(null).j();
                        }
                    }
                };
                if (F.e != null) {
                    runnable3.run();
                    return;
                }
                F.w.add(runnable3);
                if (F.D == -1) {
                    F.o0();
                    return;
                }
                return;
            }
            final long j3 = tL_starGiftUnique.getResellAmount(jk.b).b;
            TLRPC.InputPeer inputPeer = l1;
            long C = F.C();
            if (C < j3 && f85.c(i)) {
                cqcVar.a(Boolean.TRUE);
                b38 b38Var = new b38(cqcVar, C, j3, context, i, k0cVar, tL_starGiftUnique, j, tL_textWithEntities, z, j41Var, runnable, runnable2, j69Var, f3bVar);
                boolean z2 = l21.a;
                ny4 ny4Var = new ny4((Object) b38Var, (byte) 4);
                TLMethod_payments_getStarsRevenueStats tLMethod_payments_getStarsRevenueStats = new TLMethod_payments_getStarsRevenueStats();
                tLMethod_payments_getStarsRevenueStats.ton = true;
                tLMethod_payments_getStarsRevenueStats.peer = new TLRPC.TL_inputPeerSelf();
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_payments_getStarsRevenueStats, new v75(ny4Var, (byte) 0));
                return;
            }
            if (k28.U0(context, i, k0cVar, j3, 2131749505)) {
                TLMethod_payments_buyStarGiftOnchain tLMethod_payments_buyStarGiftOnchain = new TLMethod_payments_buyStarGiftOnchain();
                tLMethod_payments_buyStarGiftOnchain.slug = tL_starGiftUnique.slug;
                tLMethod_payments_buyStarGiftOnchain.expected_amount = j3;
                tLMethod_payments_buyStarGiftOnchain.peer = inputPeer;
                tLMethod_payments_buyStarGiftOnchain.message = tL_textWithEntities;
                tLMethod_payments_buyStarGiftOnchain.show_name = z;
                final String j4 = j(tL_starGiftUnique);
                final long j5 = j2;
                final v28 v28Var = new v28(context, i, tL_starGiftUnique, j3, k0cVar, cqcVar, j41Var, j, tL_textWithEntities, z, runnable, runnable2, j69Var, f3bVar);
                s(context, i, tLMethod_payments_buyStarGiftOnchain, Boolean.valueOf(tL_starGiftUnique.fixed_sale), k0cVar, cqcVar, j41Var, new vpc() { // from class: w28
                    @Override // vpc
                    public final void a(Object obj, Object obj2) {
                        String str;
                        h95 h95Var = (h95) obj;
                        Boolean bool = (Boolean) obj2;
                        boolean booleanValue = bool.booleanValue();
                        long j6 = j3;
                        if (!booleanValue && h95Var.b != j6) {
                            v28Var.run();
                            return;
                        }
                        h95Var.h = new TL_wallet.walletOnchainGiftActionBuy();
                        long j7 = h95Var.b;
                        final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                        h95Var.i = tL_starGiftUnique2;
                        Context context2 = context;
                        final int i2 = i;
                        k0c k0cVar2 = k0cVar;
                        k28 k28Var = new k28(context2, i2, tL_starGiftUnique2, k0cVar2);
                        String M0 = wi6.M0(2131749553, null);
                        int i3 = bool.booleanValue() ? 2131749554 : 2131749555;
                        String a0 = wi6.a0(null, null, 2131749513, ik.j(j6, jk.b).d());
                        final String str2 = j4;
                        k28Var.c1(bm.W2(wi6.a0(null, null, i3, str2, a0)), M0);
                        String M02 = wi6.M0(2131749426, null);
                        SpannableStringBuilder o = l38.o(j6);
                        vvb vvbVar = k28Var.U1;
                        vvbVar.g(M02, o, null, null);
                        if (j7 > j6) {
                            vvbVar.g(wi6.M0(2131749431, null), l38.l(j7 - j6), null, null);
                        }
                        final long j8 = j5;
                        if (j8 != 0) {
                            vvbVar.g(wi6.M0(2131742490, null), qi3.k(i2, j8), null, null);
                            TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                            if (tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                str = null;
                            } else {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
                                fc7.b(spannableStringBuilder, tL_textWithEntities2.entities, false, false, false, false, 0);
                                str = null;
                                vvbVar.g(wi6.M0(2131748272, null), sy3.m(spannableStringBuilder, null, false, null, 0), null, null);
                            }
                        } else {
                            str = null;
                            vvbVar.g(wi6.M0(2131749423, null), str2, null, null);
                        }
                        l38.b(k28Var, tL_starGiftUnique2);
                        k28Var.Z0(wi6.M0(2131749556, str));
                        k28Var.l2 = 2131749505;
                        k28Var.a1(h95Var);
                        Runnable runnable4 = runnable;
                        final f3b f3bVar2 = f3bVar;
                        bf bfVar = new bf(runnable4, tL_starGiftUnique2, j8, str2, i2, f3bVar2);
                        final j69 j69Var2 = j69Var;
                        final Runnable runnable5 = runnable2;
                        final long j9 = e;
                        k28Var.Y0(bfVar, new cqc() { // from class: x28
                            @Override // cqc
                            public final void a(Object obj3) {
                                boolean booleanValue2 = ((Boolean) obj3).booleanValue();
                                TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                String str3 = str2;
                                f3b f3bVar3 = f3bVar2;
                                if (!booleanValue2) {
                                    j69 j69Var3 = j69.this;
                                    if (j69Var3 != null) {
                                        j69Var3.run();
                                    }
                                    l38.x(tL_starGiftUnique3, wi6.a0(null, null, 2131749514, str3), f3bVar3);
                                    return;
                                }
                                runnable5.run();
                                int i4 = i2;
                                a9b.v(i4, false).O(tL_starGiftUnique3.slug);
                                long j10 = j8;
                                if (j10 != 0) {
                                    a9b.v(i4, false).M(j10);
                                    l38.x(tL_starGiftUnique3, wi6.a0(null, null, 2131749557, str3, qi3.r(i4, j10)), f3bVar3);
                                    return;
                                }
                                a9b.v(i4, false).M(j9);
                                c F2 = c.F(i4);
                                String str4 = tL_starGiftUnique3.gift_address;
                                g85 g85Var = F2.C;
                                bm.r(g85Var);
                                F2.z = str4;
                                F2.A = null;
                                F2.B = 0;
                                F2.D().d();
                                F2.J().h();
                                F2.O();
                                int i5 = F2.B;
                                long[] jArr = c.V;
                                if (i5 < 7) {
                                    F2.B = i5 + 1;
                                    bm.h3(g85Var, jArr[i5]);
                                }
                                l38.x(tL_starGiftUnique3, wi6.a0(null, null, 2131749558, str3), f3bVar3);
                            }
                        }, new y28(context2, i2, k0cVar2, k28Var, bool, (byte) 0));
                        k28Var.show();
                    }
                }, new w22(v28Var, (byte) 6));
            }
        }
    }

    public static void e(final Context context, final int i, final TL_stars.TL_starGiftUnique tL_starGiftUnique, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final k0c k0cVar, final l3b l3bVar, final j41 j41Var, final m3b m3bVar, final n3b n3bVar) {
        if (TextUtils.isEmpty(tL_starGiftUnique.slug) || j < 0) {
            return;
        }
        final long e = znc.h(i).e();
        final long j2 = (j == 0 || j == e) ? 0L : j;
        final TLRPC.InputPeer l1 = j2 != 0 ? pk7.u1(i).l1(j2) : null;
        if (j2 == 0 || l1 != null) {
            String str = tL_starGiftUnique.slug;
            HashMap hashMap = a;
            Long l = (Long) hashMap.get(i + "_" + str);
            if (l != null) {
                if (SystemClock.elapsedRealtime() - l.longValue() <= 600000) {
                    u(context, k0cVar, wi6.M0(2131749319, null), null);
                    return;
                }
                hashMap.remove(i + "_" + str);
            }
            final long a2 = tL_starGiftUnique.getResellAmount(jk.a).a();
            final String j3 = j(tL_starGiftUnique);
            t(i, tL_starGiftUnique, l1, tL_textWithEntities, z, 0L, l3bVar, new vpc() { // from class: e38
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r10v16 */
                /* JADX WARN: Type inference failed for: r10v4 */
                /* JADX WARN: Type inference failed for: r10v5, types: [gp2[], h61[], java.lang.String, uvb[]] */
                /* JADX WARN: Type inference failed for: r12v2, types: [h61[], java.lang.String, uvb[]] */
                @Override // vpc
                public final void a(Object obj, Object obj2) {
                    String str2;
                    String str3;
                    ?? r10;
                    String a0;
                    char c2;
                    String str4;
                    h95 h95Var = (h95) obj;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                    final Context context2 = context;
                    final int i2 = i;
                    final k0c k0cVar2 = k0cVar;
                    final j41 j41Var2 = j41Var;
                    final long j4 = j2;
                    if (h95Var == null) {
                        l38.y(context2, i2, k0cVar2, j41Var2, tL_error, j4);
                        return;
                    }
                    if (k28.U0(context2, i2, k0cVar2, h95Var.b, 2131749505)) {
                        final long j5 = h95Var.b;
                        final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                        final k28 k28Var = new k28(context2, i2, tL_starGiftUnique2, k0cVar2);
                        long j6 = a2;
                        String H = wi6.H(',', "Stars", (int) j6);
                        String a02 = wi6.a0(null, null, 2131749513, ik.j(j5, jk.b).d());
                        String M0 = wi6.M0(2131749323, null);
                        String str5 = j3;
                        if (j4 != 0) {
                            Object[] objArr = {str5, H, a02, qi3.r(i2, j4)};
                            str2 = a02;
                            str3 = H;
                            r10 = 0;
                            a0 = wi6.a0(null, null, 2131749324, objArr);
                        } else {
                            str2 = a02;
                            str3 = H;
                            r10 = 0;
                            a0 = wi6.a0(null, null, 2131749325, str5, str3, str2);
                        }
                        k28Var.c1(bm.W2(a0), M0);
                        String M02 = wi6.M0(2131749426, r10);
                        SpannableStringBuilder c1 = fbb.c1(false, "⭐️ ".concat(wi6.E(j6, ',')), 0.8f, r10);
                        vvb vvbVar = k28Var.U1;
                        vvbVar.g(M02, c1, r10, r10);
                        vvbVar.g(wi6.M0(2131749312, r10), l38.o(j5), r10, r10);
                        final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                        if (j4 != 0) {
                            vvbVar.g(wi6.M0(2131742490, r10), qi3.k(i2, j4), r10, r10);
                            if (tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                str4 = null;
                                c2 = 0;
                            } else {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
                                fc7.b(spannableStringBuilder, tL_textWithEntities2.entities, false, false, false, false, 0);
                                str4 = null;
                                c2 = 0;
                                vvbVar.g(wi6.M0(2131748272, null), sy3.m(spannableStringBuilder, null, false, null, 0), null, null);
                            }
                        } else {
                            ?? r12 = r10;
                            c2 = 0;
                            vvbVar.g(wi6.M0(2131749423, r12), str5, r12, r12);
                            str4 = r12;
                        }
                        l38.b(k28Var, tL_starGiftUnique2);
                        Object[] objArr2 = new Object[1];
                        objArr2[c2] = str3;
                        k28Var.b1(wi6.a0(str4, str4, 2131749315, objArr2));
                        Object[] objArr3 = new Object[1];
                        objArr3[c2] = str2;
                        k28Var.Z0(wi6.a0(str4, str4, 2131749313, objArr3));
                        k28Var.l2 = 2131749505;
                        k28Var.a1(h95Var);
                        final TLRPC.InputPeer inputPeer = l1;
                        final boolean z2 = z;
                        final long j7 = j;
                        final l3b l3bVar2 = l3bVar;
                        final m3b m3bVar2 = m3bVar;
                        final n3b n3bVar2 = n3bVar;
                        k28Var.t2 = new cqc() { // from class: f38
                            @Override // cqc
                            public final void a(Object obj3) {
                                long j8 = j5;
                                k28 k28Var2 = k28Var;
                                TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                Context context3 = context2;
                                int i3 = i2;
                                long j9 = j7;
                                TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                                boolean z3 = z2;
                                l38.t(i3, tL_starGiftUnique3, inputPeer, tL_textWithEntities3, z3, j8, null, new b38(j8, (cqc) obj3, k28Var2, tL_starGiftUnique3, context3, i3, j9, tL_textWithEntities3, z3, k0cVar2, l3bVar2, j41Var2, m3bVar2, n3bVar2, j4));
                            }
                        };
                        final long j8 = e;
                        k28Var.Y0(new le2(i2, tL_starGiftUnique2, j4, j8, m3bVar2, str5, (byte) 6), new ir2(i2, tL_starGiftUnique2, str5, n3bVar2, (byte) 4), new cqc() { // from class: h38
                            @Override // cqc
                            public final void a(Object obj3) {
                                String str6 = (String) obj3;
                                boolean equals = "WALLET_SEND_UNCERTAIN".equals(str6);
                                int i3 = i2;
                                long j9 = j4;
                                if (equals) {
                                    TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                    l38.q(i3, tL_starGiftUnique3.slug, true);
                                    String str7 = tL_starGiftUnique3.slug;
                                    long j10 = j9 != 0 ? j9 : j8;
                                    xw7 f = xw7.f(i3);
                                    g38 g38Var = new g38(new tw7[]{r5}, f);
                                    j38 j38Var = new j38(str7, i3, j10, g38Var);
                                    f.a(j38Var, 1);
                                    bm.h3(g38Var, 600000L);
                                }
                                l38.y(context2, i3, k0cVar2, k28Var.j(), str6, j9);
                            }
                        });
                        k28Var.show();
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
        gs gsVar = pk7.u1(i).n4;
        return gsVar.x.f && gsVar.B0.f && tL_starGiftUnique.getResellAmount(jk.a).a() > 0;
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
        return j47.m(starGift.num, ',', sb);
    }

    public static String k(long j) {
        return wi6.a0(null, null, 2131749513, ik.j(j, jk.b).d());
    }

    public static SpannableStringBuilder l(long j) {
        return fbb.c1(true, "⭐️ ".concat(ik.j(j, jk.b).d()), 0.8f, null);
    }

    public static SpannableStringBuilder m(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l(j));
        spannableStringBuilder.setSpan(new StrikethroughSpan(), TextUtils.indexOf((CharSequence) spannableStringBuilder, ' ') + 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static String n(long j) {
        return wi6.a0(null, null, 2131749513, c.u(j, false));
    }

    public static SpannableStringBuilder o(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l(j));
        String A = A(j);
        if (A != null) {
            spannableStringBuilder.append((CharSequence) " (~").append((CharSequence) A).append((CharSequence) ")");
        }
        return spannableStringBuilder;
    }

    public static boolean p(TL_stars.StarGift starGift) {
        ArrayList<TL_stars.StarsAmount> arrayList;
        return (!B(starGift) || (arrayList = starGift.resell_amount) == null || arrayList.isEmpty()) ? false : true;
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

    public static void s(final Context context, final int i, TLMethod tLMethod, final Boolean bool, final k0c k0cVar, final cqc cqcVar, final j41 j41Var, final vpc vpcVar, final w22 w22Var) {
        cqcVar.a(Boolean.TRUE);
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new tc((byte) 0), new vpc() { // from class: c38
            @Override // vpc
            public final void a(Object obj, Object obj2) {
                String str;
                TL_stars.StarGiftOnchainSalePayload starGiftOnchainSalePayload = (TL_stars.StarGiftOnchainSalePayload) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                cqc.this.a(Boolean.FALSE);
                boolean z = starGiftOnchainSalePayload instanceof TL_stars.TL_payments_starGiftOnchainFixedSalePayload;
                Context context2 = context;
                int i2 = i;
                k0c k0cVar2 = k0cVar;
                j41 j41Var2 = j41Var;
                h95 h95Var = null;
                try {
                    if (z) {
                        TL_stars.TL_payments_starGiftOnchainFixedSalePayload tL_payments_starGiftOnchainFixedSalePayload = (TL_stars.TL_payments_starGiftOnchainFixedSalePayload) starGiftOnchainSalePayload;
                        ArrayList<TL_stars.TL_payments_starGiftOnchainOfferTxMessage> arrayList = tL_payments_starGiftOnchainFixedSalePayload.messages;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            h95 a2 = h95.a(tL_payments_starGiftOnchainFixedSalePayload.messages);
                            ArrayList<TL_stars.TL_payments_starGiftOnchainOfferTxMessage> arrayList2 = tL_payments_starGiftOnchainFixedSalePayload.gasless_messages;
                            if (arrayList2 != null && !arrayList2.isEmpty()) {
                                h95 a3 = h95.a(tL_payments_starGiftOnchainFixedSalePayload.gasless_messages);
                                List list = a3.g;
                                if (list == null) {
                                    list = Collections.singletonList(a3);
                                }
                                Iterator it = list.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        h95Var = a3;
                                        break;
                                    } else if (((h95) it.next()).e != 3) {
                                        break;
                                    }
                                }
                                a2.f = h95Var;
                            }
                            h95Var = a2;
                        }
                    } else if (starGiftOnchainSalePayload instanceof TL_stars.TL_payments_starGiftOnchainSalePayload) {
                        TL_stars.TL_payments_starGiftOnchainSalePayload tL_payments_starGiftOnchainSalePayload = (TL_stars.TL_payments_starGiftOnchainSalePayload) starGiftOnchainSalePayload;
                        if (!TextUtils.isEmpty(tL_payments_starGiftOnchainSalePayload.nft_address)) {
                            h95Var = new h95(tL_payments_starGiftOnchainSalePayload.nft_address, tL_payments_starGiftOnchainSalePayload.amount, tL_payments_starGiftOnchainSalePayload.payload, null, 3);
                        }
                    }
                    if (h95Var == null) {
                        w22 w22Var2 = w22Var;
                        if (w22Var2 == null || tL_error == null || (str = tL_error.text) == null || !((Boolean) w22Var2.a(str)).booleanValue()) {
                            l38.w(context2, i2, k0cVar2, j41Var2, tL_error, bool);
                            return;
                        }
                        return;
                    }
                    List list2 = h95Var.g;
                    if (list2 == null) {
                        list2 = Collections.singletonList(h95Var);
                    }
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (((h95) it2.next()).e != 3) {
                            l38.v(context2, i2, k0cVar2, j41Var2, "WALLET_UNSUPPORTED_SEND_MODE", Boolean.valueOf(z));
                            return;
                        }
                    }
                    vpcVar.a(h95Var, Boolean.valueOf(z));
                } catch (Exception e) {
                    zf4.g(e, true);
                    l38.v(context2, i2, k0cVar2, j41Var2, "WALLET_UNSUPPORTED_SEND_MODE", Boolean.valueOf(z));
                }
            }
        });
    }

    public static void t(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.InputPeer inputPeer, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, long j, l3b l3bVar, vpc vpcVar) {
        TLMethod_payments_buyStarGiftOnchain tLMethod_payments_buyStarGiftOnchain = new TLMethod_payments_buyStarGiftOnchain();
        tLMethod_payments_buyStarGiftOnchain.slug = tL_starGiftUnique.slug;
        tLMethod_payments_buyStarGiftOnchain.expected_amount = j;
        tLMethod_payments_buyStarGiftOnchain.peer = inputPeer;
        tLMethod_payments_buyStarGiftOnchain.message = tL_textWithEntities;
        tLMethod_payments_buyStarGiftOnchain.show_name = z;
        if (l3bVar != null) {
            l3bVar.a(Boolean.TRUE);
        }
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod_payments_buyStarGiftOnchain, new tc((byte) 0), new p((Object) l3bVar, (Object) vpcVar, (Object) tL_starGiftUnique, (byte) 25), 2);
    }

    public static void u(Context context, k0c k0cVar, String str, Boolean bool) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, context);
        String M0 = wi6.M0(bool == null ? R.string.AppName : bool.booleanValue() ? 2131749520 : 2131749521, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = str;
        o40.v(null, 2131747424, alertDialog$Builder, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x0296 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void v(Context context, int i, k0c k0cVar, j41 j41Var, String str, Boolean bool) {
        byte b2;
        boolean z;
        String M0;
        str.getClass();
        b2 = 8;
        z = true;
        switch (str) {
            case "STARGIFT_ONCHAIN_OFFER_INTENT_CONFLICT":
                M0 = wi6.M0(2131749489, null);
                if (!z && j41Var != null) {
                    j41Var.t(M0, k0cVar).j();
                    break;
                } else {
                    u(context, k0cVar, M0, bool);
                    break;
                }
            case "STARGIFT_ONCHAIN_OFFER_ALREADY_ACTIVE":
                M0 = wi6.M0(2131749491, null);
                if (!z) {
                }
                u(context, k0cVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_ITEM_NOT_FOUND":
            case "STARGIFT_ONCHAIN_NOT_FOR_SALE":
                M0 = wi6.M0(f(bool, 2131749542, 2131749541, 2131749541), null);
                if (!z) {
                }
                u(context, k0cVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SALE_ACTIVE":
                M0 = wi6.M0(f(bool, 2131749531, 2131749530, 2131749530), null);
                if (!z) {
                }
                u(context, k0cVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_PRICE_INVALID":
                gs gsVar = pk7.u1(i).n4;
                long f = gsVar.q.f();
                long f2 = gsVar.r.f();
                M0 = (f <= 0 || f2 <= f) ? wi6.M0(2131749533, null) : wi6.a0(null, null, 2131749532, n(f), n(f2));
                z = false;
                if (!z) {
                }
                u(context, k0cVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SALE_INACTIVE":
                M0 = wi6.M0(f(bool, 2131749527, 2131749526, 2131749526), null);
                if (!z) {
                }
                u(context, k0cVar, M0, bool);
                break;
            case "WALLET_UNLOCK_FAILED":
            case "LOCAL_STORAGE_ERROR":
                M0 = wi6.M0(2131742594, null);
                if (!z) {
                }
                u(context, k0cVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SALE_DISABLED":
                M0 = wi6.M0(f(bool, 2131749529, 2131749528, 2131749528), null);
                z = false;
                if (!z) {
                }
                u(context, k0cVar, M0, bool);
                break;
            case "WALLET_SEND_UNCERTAIN":
                M0 = wi6.M0(2131749522, null);
                z = false;
                if (!z) {
                }
                u(context, k0cVar, M0, bool);
                break;
            case "WALLET_CREATING":
                M0 = wi6.M0(2131749517, null);
                if (!z) {
                }
                u(context, k0cVar, M0, bool);
                break;
            case "WALLET_SEND_FAILED":
            case "WALLET_TRANSFER_SEND_FAILED":
                M0 = wi6.M0(2131749523, null);
                z = false;
                if (!z) {
                }
                u(context, k0cVar, M0, bool);
                break;
            case "TRANSACTION_CREATION_FAILED":
                M0 = wi6.M0(2131749519, null);
                if (!z) {
                }
                u(context, k0cVar, M0, bool);
                break;
            case "PEER_INVALID":
                M0 = wi6.M0(f(bool, 2131749544, 2131749543, 2131749543), null);
                z = false;
                if (!z) {
                }
                u(context, k0cVar, M0, bool);
                break;
            case "WALLET_UNSUPPORTED_SEND_MODE":
                M0 = wi6.M0(2131749518, null);
                z = false;
                if (!z) {
                }
                u(context, k0cVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_NOT_OWNER":
                M0 = wi6.M0(f(bool, 2131749538, 2131749537, 2131749538), null);
                z = false;
                if (!z) {
                }
                u(context, k0cVar, M0, bool);
                break;
            case "PASSCODE_FAILED":
            case "WALLET_SEND_CANCELLED":
                break;
            case "STARGIFT_ONCHAIN_NOT_MINTED":
                M0 = wi6.M0(f(bool, 2131749540, 2131749539, 2131749539), null);
                z = false;
                if (!z) {
                }
                u(context, k0cVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_OFFER_NOT_ACTIVE":
                M0 = wi6.M0(2131749536, null);
                if (!z) {
                }
                u(context, k0cVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SELF_PURCHASE":
                M0 = wi6.M0(f(bool, 2131749525, 2131749524, 2131749524), null);
                z = false;
                if (!z) {
                }
                u(context, k0cVar, M0, bool);
                break;
            case "WALLET_UNAVAILABLE":
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, context);
                String M02 = wi6.M0(2131749400, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M02;
                deVar.U = wi6.M0(f(bool, 2131749516, 2131749515, 2131749515), null);
                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                alertDialog$Builder.j(wi6.M0(2131749435, null), new ut7(b2));
                alertDialog$Builder.o();
                break;
            case "STARGIFT_ONCHAIN_PRICE_CHANGED":
                M0 = wi6.M0(f(bool, 2131749535, 2131749534, 2131749534), null);
                z = false;
                if (!z) {
                }
                u(context, k0cVar, M0, bool);
                break;
            default:
                if (j41Var == null) {
                    j41.c0(str);
                    break;
                } else {
                    j41Var.f0(str, false);
                    break;
                }
        }
    }

    public static void w(Context context, int i, k0c k0cVar, j41 j41Var, TLRPC.TL_error tL_error, Boolean bool) {
        String str;
        if (tL_error == null || (str = tL_error.text) == null) {
            str = "NULL_ERROR";
        }
        v(context, i, k0cVar, j41Var, str, bool);
    }

    public static void x(TL_stars.StarGift starGift, String str, f3b f3bVar) {
        bm.g3(new ki7((Object) f3bVar, (Object) starGift, (Object) str, (byte) 29));
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void y(Context context, int i, k0c k0cVar, j41 j41Var, Object obj, long j) {
        String str;
        String str2;
        if (obj instanceof TLRPC.TL_error) {
            str2 = ((TLRPC.TL_error) obj).text;
        } else {
            if (!(obj instanceof String)) {
                str = null;
                if (str != null) {
                    v(context, i, k0cVar, j41Var, "NULL_ERROR", null);
                    return;
                }
                switch (str) {
                    case "USER_DISALLOWED_STARGIFTS":
                        u(context, k0cVar, wi6.a0(null, null, 2131749321, j != 0 ? qi3.r(i, j) : ""), null);
                        break;
                    case "STARGIFT_NOT_FOUND":
                    case "STARGIFT_RESELL_NOT_ALLOWED":
                        if (j41Var == null) {
                            u(context, k0cVar, wi6.M0(2131749320, null), null);
                            break;
                        } else {
                            m0c.x(null, 2131749320, j41Var, k0cVar);
                            break;
                        }
                    case "STARGIFT_ONCHAIN_SALE_DISABLED":
                        u(context, k0cVar, wi6.M0(2131749322, null), null);
                        break;
                    case "PEER_INVALID":
                        u(context, k0cVar, wi6.M0(2131749316, null), null);
                        break;
                    case "STARGIFT_ONCHAIN_PRICE_CHANGED":
                        u(context, k0cVar, wi6.M0(2131749317, null), null);
                        break;
                    case "STARGIFT_MESSAGE_INVALID":
                        u(context, k0cVar, wi6.M0(2131749318, null), null);
                        break;
                    default:
                        v(context, i, k0cVar, j41Var, str, null);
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

    public static void z(int i, String str, boolean z, ir2 ir2Var) {
        if (!TextUtils.isEmpty(str)) {
            bm.h3(new k31(i, 0, ir2Var, str, z), c[0]);
        } else if (ir2Var != null) {
            ir2Var.a(Boolean.FALSE);
        }
    }
}
