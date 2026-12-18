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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class j88 {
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

    public static void a(i78 i78Var, String str, TL_stars.StarGiftAttribute starGiftAttribute) {
        if (starGiftAttribute == null) {
            return;
        }
        Integer[] numArr = new Integer[1];
        String w1 = pcb.w1(starGiftAttribute.rarity, numArr);
        q1c q1cVar = i78Var.X1;
        String str2 = starGiftAttribute.name;
        if (TextUtils.isEmpty(w1)) {
            w1 = null;
        }
        q1cVar.f(str, str2, w1, null, numArr[0]);
    }

    public static void b(i78 i78Var, TL_stars.StarGift starGift) {
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) afb.i(starGift.attributes, TL_stars.starGiftAttributeModel.class);
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) afb.i(starGift.attributes, TL_stars.starGiftAttributePattern.class);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) afb.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        a(i78Var, on6.M0(2131750314, null), stargiftattributemodel);
        a(i78Var, on6.M0(2131750307, null), stargiftattributepattern);
        a(i78Var, on6.M0(2131750315, null), stargiftattributebackdrop);
    }

    public static void c(i78 i78Var, long j, int i, f6c f6cVar) {
        q1c q1cVar = i78Var.X1;
        if (i < 0) {
            return;
        }
        if (i > 0) {
            q1cVar.g(on6.M0(2131749479, null), TextUtils.concat(l(r(i, j)), " ", c71.b(i(i), null, f6cVar, null)), null, null);
        }
        q1cVar.g(on6.M0(2131749436, null), l(j - r(i, j)), null, null);
    }

    public static void d(final Context context, final int i, final TL_stars.TL_starGiftUnique tL_starGiftUnique, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final f6c f6cVar, final yvc yvcVar, final d51 d51Var, final Runnable runnable, final Runnable runnable2, final bb9 bb9Var, final h9b h9bVar) {
        if (tL_starGiftUnique == null || TextUtils.isEmpty(tL_starGiftUnique.slug)) {
            return;
        }
        final long e = ztc.h(i).e();
        long j2 = (j == 0 || j == e) ? 0L : j;
        TLRPC.InputPeer j1 = j2 != 0 ? ep7.s1(i).j1(j2) : null;
        if (j2 == 0 || j1 != null) {
            final c D = c.D(i);
            if (D.e == null) {
                yvcVar.a(Boolean.TRUE);
                Runnable runnable3 = new Runnable() { // from class: i88
                    @Override // java.lang.Runnable
                    public final void run() {
                        Boolean bool = Boolean.FALSE;
                        yvc yvcVar2 = yvc.this;
                        yvcVar2.a(bool);
                        TL_wallet.WalletState walletState = D.e;
                        d51 d51Var2 = d51Var;
                        if (walletState != null) {
                            j88.d(context, i, tL_starGiftUnique, j, tL_textWithEntities, z, f6cVar, yvcVar2, d51Var2, runnable, runnable2, bb9Var, h9bVar);
                        } else if (d51Var2 != null) {
                            d51Var2.Z(null).j();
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
            final long j3 = tL_starGiftUnique.getResellAmount(kk.b).b;
            TLRPC.InputPeer inputPeer = j1;
            long A = D.A();
            if (A < j3 && lc5.c(i)) {
                yvcVar.a(Boolean.TRUE);
                s78 s78Var = new s78(yvcVar, A, j3, context, i, f6cVar, tL_starGiftUnique, j, tL_textWithEntities, z, d51Var, runnable, runnable2, bb9Var, h9bVar);
                boolean z2 = g31.a;
                k25 k25Var = new k25((Object) s78Var, (byte) 4);
                TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
                tL_payments_getStarsRevenueStats.ton = true;
                tL_payments_getStarsRevenueStats.peer = new TLRPC.TL_inputPeerSelf();
                ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsRevenueStats, new uf(k25Var, (byte) 29));
                return;
            }
            if (i78.T0(context, i, f6cVar, j3, 2131749518)) {
                TL_stars.buyStarGiftOnchain buystargiftonchain = new TL_stars.buyStarGiftOnchain();
                buystargiftonchain.slug = tL_starGiftUnique.slug;
                buystargiftonchain.expected_amount = j3;
                buystargiftonchain.peer = inputPeer;
                buystargiftonchain.message = tL_textWithEntities;
                buystargiftonchain.show_name = z;
                final String j4 = j(tL_starGiftUnique);
                final long j5 = j2;
                final t78 t78Var = new t78(context, i, tL_starGiftUnique, j3, f6cVar, yvcVar, d51Var, j, tL_textWithEntities, z, runnable, runnable2, bb9Var, h9bVar);
                s(context, i, buystargiftonchain, Boolean.valueOf(tL_starGiftUnique.fixed_sale), f6cVar, yvcVar, d51Var, new rvc() { // from class: u78
                    @Override // rvc
                    public final void a(Object obj, Object obj2) {
                        String str;
                        nd5 nd5Var = (nd5) obj;
                        Boolean bool = (Boolean) obj2;
                        boolean booleanValue = bool.booleanValue();
                        long j6 = j3;
                        if (!booleanValue && nd5Var.b != j6) {
                            t78Var.run();
                            return;
                        }
                        nd5Var.h = new TL_wallet.walletOnchainGiftActionBuy();
                        long j7 = nd5Var.b;
                        final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                        nd5Var.i = tL_starGiftUnique2;
                        Context context2 = context;
                        final int i2 = i;
                        f6c f6cVar2 = f6cVar;
                        i78 i78Var = new i78(context2, i2, tL_starGiftUnique2, f6cVar2);
                        String M0 = on6.M0(2131749566, null);
                        int i3 = bool.booleanValue() ? 2131749567 : 2131749568;
                        String a0 = on6.a0(null, null, 2131749526, jk.j(j6, kk.b).d());
                        final String str2 = j4;
                        i78Var.b1(cm.V2(on6.a0(null, null, i3, str2, a0)), M0);
                        String M02 = on6.M0(2131749439, null);
                        SpannableStringBuilder o = j88.o(j6);
                        q1c q1cVar = i78Var.X1;
                        q1cVar.g(M02, o, null, null);
                        if (j7 > j6) {
                            q1cVar.g(on6.M0(2131749444, null), j88.l(j7 - j6), null, null);
                        }
                        final long j8 = j5;
                        if (j8 != 0) {
                            q1cVar.g(on6.M0(2131742535, null), gl3.k(i2, j8), null, null);
                            TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                            if (tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                str = null;
                            } else {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
                                ug7.b(spannableStringBuilder, tL_textWithEntities2.entities, false, false, false, false, 0);
                                str = null;
                                q1cVar.g(on6.M0(2131748285, null), m14.m(spannableStringBuilder, null, false, null, 0), null, null);
                            }
                        } else {
                            str = null;
                            q1cVar.g(on6.M0(2131749436, null), str2, null, null);
                        }
                        j88.b(i78Var, tL_starGiftUnique2);
                        i78Var.Y0(on6.M0(2131749569, str));
                        i78Var.o2 = 2131749518;
                        i78Var.Z0(nd5Var);
                        Runnable runnable4 = runnable;
                        final h9b h9bVar2 = h9bVar;
                        cf cfVar = new cf(runnable4, tL_starGiftUnique2, j8, str2, i2, h9bVar2);
                        final bb9 bb9Var2 = bb9Var;
                        final Runnable runnable5 = runnable2;
                        final long j9 = e;
                        i78Var.X0(cfVar, new yvc() { // from class: v78
                            @Override // yvc
                            public final void a(Object obj3) {
                                boolean booleanValue2 = ((Boolean) obj3).booleanValue();
                                TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                String str3 = str2;
                                h9b h9bVar3 = h9bVar2;
                                if (!booleanValue2) {
                                    bb9 bb9Var3 = bb9.this;
                                    if (bb9Var3 != null) {
                                        bb9Var3.run();
                                    }
                                    j88.x(tL_starGiftUnique3, on6.a0(null, null, 2131749527, str3), h9bVar3);
                                    return;
                                }
                                runnable5.run();
                                int i4 = i2;
                                afb.v(i4, false).O(tL_starGiftUnique3.slug);
                                long j10 = j8;
                                if (j10 != 0) {
                                    afb.v(i4, false).M(j10);
                                    j88.x(tL_starGiftUnique3, on6.a0(null, null, 2131749570, str3, gl3.r(i4, j10)), h9bVar3);
                                    return;
                                }
                                afb.v(i4, false).M(j9);
                                c D2 = c.D(i4);
                                String str4 = tL_starGiftUnique3.gift_address;
                                mc5 mc5Var = D2.C;
                                cm.r(mc5Var);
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
                                    cm.g3(mc5Var, jArr[i5]);
                                }
                                j88.x(tL_starGiftUnique3, on6.a0(null, null, 2131749571, str3), h9bVar3);
                            }
                        }, new w78(context2, i2, f6cVar2, i78Var, bool, (byte) 0));
                        i78Var.show();
                    }
                }, new f42(t78Var, (byte) 6));
            }
        }
    }

    public static void e(final Context context, final int i, final TL_stars.TL_starGiftUnique tL_starGiftUnique, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final f6c f6cVar, final i9b i9bVar, final d51 d51Var, final j9b j9bVar, final k9b k9bVar) {
        if (TextUtils.isEmpty(tL_starGiftUnique.slug) || j < 0) {
            return;
        }
        final long e = ztc.h(i).e();
        final long j2 = (j == 0 || j == e) ? 0L : j;
        final TLRPC.InputPeer j1 = j2 != 0 ? ep7.s1(i).j1(j2) : null;
        if (j2 == 0 || j1 != null) {
            String str = tL_starGiftUnique.slug;
            HashMap hashMap = a;
            Long l = (Long) hashMap.get(i + "_" + str);
            if (l != null) {
                if (SystemClock.elapsedRealtime() - l.longValue() <= 600000) {
                    u(context, f6cVar, on6.M0(2131749332, null), null);
                    return;
                }
                hashMap.remove(i + "_" + str);
            }
            final long a2 = tL_starGiftUnique.getResellAmount(kk.a).a();
            final String j3 = j(tL_starGiftUnique);
            t(i, tL_starGiftUnique, j1, tL_textWithEntities, z, 0L, i9bVar, new rvc() { // from class: c88
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r10v15 */
                /* JADX WARN: Type inference failed for: r10v4 */
                /* JADX WARN: Type inference failed for: r10v5, types: [b71[], java.lang.String, mq2[], p1c[]] */
                /* JADX WARN: Type inference failed for: r12v2, types: [b71[], java.lang.String, p1c[]] */
                @Override // rvc
                public final void a(Object obj, Object obj2) {
                    String str2;
                    String str3;
                    ?? r10;
                    String a0;
                    char c2;
                    String str4;
                    nd5 nd5Var = (nd5) obj;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                    final Context context2 = context;
                    final int i2 = i;
                    final f6c f6cVar2 = f6cVar;
                    d51 d51Var2 = d51Var;
                    final long j4 = j2;
                    if (nd5Var == null) {
                        j88.y(context2, i2, f6cVar2, d51Var2, tL_error, j4);
                        return;
                    }
                    if (i78.T0(context2, i2, f6cVar2, nd5Var.b, 2131749518)) {
                        long j5 = nd5Var.b;
                        final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                        final i78 i78Var = new i78(context2, i2, tL_starGiftUnique2, f6cVar2);
                        long j6 = a2;
                        String H = on6.H(',', "Stars", (int) j6);
                        String a02 = on6.a0(null, null, 2131749526, jk.j(j5, kk.b).d());
                        String M0 = on6.M0(2131749336, null);
                        String str5 = j3;
                        if (j4 != 0) {
                            Object[] objArr = {str5, H, a02, gl3.r(i2, j4)};
                            str2 = a02;
                            str3 = H;
                            r10 = 0;
                            a0 = on6.a0(null, null, 2131749337, objArr);
                        } else {
                            str2 = a02;
                            str3 = H;
                            r10 = 0;
                            a0 = on6.a0(null, null, 2131749338, str5, str3, str2);
                        }
                        i78Var.b1(cm.V2(a0), M0);
                        String M02 = on6.M0(2131749439, r10);
                        SpannableStringBuilder j12 = fhb.j1(false, "⭐️ ".concat(on6.E(j6, ',')), 0.8f, r10);
                        q1c q1cVar = i78Var.X1;
                        q1cVar.g(M02, j12, r10, r10);
                        q1cVar.g(on6.M0(2131749325, r10), j88.o(j5), r10, r10);
                        TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                        if (j4 != 0) {
                            q1cVar.g(on6.M0(2131742535, r10), gl3.k(i2, j4), r10, r10);
                            if (tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                str4 = null;
                                c2 = 0;
                            } else {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
                                ug7.b(spannableStringBuilder, tL_textWithEntities2.entities, false, false, false, false, 0);
                                str4 = null;
                                c2 = 0;
                                q1cVar.g(on6.M0(2131748285, null), m14.m(spannableStringBuilder, null, false, null, 0), null, null);
                            }
                        } else {
                            ?? r12 = r10;
                            c2 = 0;
                            q1cVar.g(on6.M0(2131749436, r12), str5, r12, r12);
                            str4 = r12;
                        }
                        j88.b(i78Var, tL_starGiftUnique2);
                        Object[] objArr2 = new Object[1];
                        objArr2[c2] = str3;
                        i78Var.a1(on6.a0(str4, str4, 2131749328, objArr2));
                        Object[] objArr3 = new Object[1];
                        objArr3[c2] = str2;
                        i78Var.Y0(on6.a0(str4, str4, 2131749326, objArr3));
                        i78Var.o2 = 2131749518;
                        i78Var.Z0(nd5Var);
                        TLRPC.InputPeer inputPeer = j1;
                        boolean z2 = z;
                        long j7 = j;
                        i9b i9bVar2 = i9bVar;
                        j9b j9bVar2 = j9bVar;
                        k9b k9bVar2 = k9bVar;
                        i78Var.v2 = new d88(i2, tL_starGiftUnique2, inputPeer, tL_textWithEntities2, z2, j5, i78Var, context2, j7, f6cVar2, i9bVar2, d51Var2, j9bVar2, k9bVar2, j4);
                        final long j8 = e;
                        i78Var.X0(new of2(i2, tL_starGiftUnique2, j4, j8, j9bVar2, str5, (byte) 6), new ps2(i2, tL_starGiftUnique2, str5, k9bVar2), new yvc() { // from class: f88
                            @Override // yvc
                            public final void a(Object obj3) {
                                String str6 = (String) obj3;
                                boolean equals = "WALLET_SEND_UNCERTAIN".equals(str6);
                                int i3 = i2;
                                long j9 = j4;
                                if (equals) {
                                    TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                    j88.q(i3, tL_starGiftUnique3.slug, true);
                                    String str7 = tL_starGiftUnique3.slug;
                                    long j10 = j9 != 0 ? j9 : j8;
                                    v18 f = v18.f(i3);
                                    b88 b88Var = new b88(new r18[]{r5}, f);
                                    e88 e88Var = new e88(str7, i3, j10, b88Var);
                                    f.a(e88Var, 1);
                                    cm.g3(b88Var, 600000L);
                                }
                                j88.y(context2, i3, f6cVar2, i78Var.j(), str6, j9);
                            }
                        });
                        i78Var.show();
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
        hs hsVar = ep7.s1(i).q4;
        return hsVar.x.f && hsVar.x0.f && tL_starGiftUnique.getResellAmount(kk.a).a() > 0;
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
        return ny6.k(starGift.num, ',', sb);
    }

    public static String k(long j) {
        return on6.a0(null, null, 2131749526, jk.j(j, kk.b).d());
    }

    public static SpannableStringBuilder l(long j) {
        return fhb.j1(true, "⭐️ ".concat(jk.j(j, kk.b).d()), 0.8f, null);
    }

    public static SpannableStringBuilder m(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l(j));
        spannableStringBuilder.setSpan(new StrikethroughSpan(), TextUtils.indexOf((CharSequence) spannableStringBuilder, ' ') + 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static String n(long j) {
        return on6.a0(null, null, 2131749526, c.s(j, false));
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

    public static void s(final Context context, final int i, TLMethod tLMethod, final Boolean bool, final f6c f6cVar, final yvc yvcVar, final d51 d51Var, final rvc rvcVar, final f42 f42Var) {
        yvcVar.a(Boolean.TRUE);
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new tc((byte) 0), new rvc() { // from class: z78
            @Override // rvc
            public final void a(Object obj, Object obj2) {
                String str;
                TL_stars.StarGiftOnchainSalePayload starGiftOnchainSalePayload = (TL_stars.StarGiftOnchainSalePayload) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                yvc.this.a(Boolean.FALSE);
                boolean z = starGiftOnchainSalePayload instanceof TL_stars.TL_payments_starGiftOnchainFixedSalePayload;
                Context context2 = context;
                int i2 = i;
                f6c f6cVar2 = f6cVar;
                d51 d51Var2 = d51Var;
                nd5 nd5Var = null;
                try {
                    if (z) {
                        TL_stars.TL_payments_starGiftOnchainFixedSalePayload tL_payments_starGiftOnchainFixedSalePayload = (TL_stars.TL_payments_starGiftOnchainFixedSalePayload) starGiftOnchainSalePayload;
                        ArrayList<TL_stars.TL_payments_starGiftOnchainOfferTxMessage> arrayList = tL_payments_starGiftOnchainFixedSalePayload.messages;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            nd5 a2 = nd5.a(tL_payments_starGiftOnchainFixedSalePayload.messages);
                            ArrayList<TL_stars.TL_payments_starGiftOnchainOfferTxMessage> arrayList2 = tL_payments_starGiftOnchainFixedSalePayload.gasless_messages;
                            if (arrayList2 != null && !arrayList2.isEmpty()) {
                                nd5 a3 = nd5.a(tL_payments_starGiftOnchainFixedSalePayload.gasless_messages);
                                List list = a3.g;
                                if (list == null) {
                                    list = Collections.singletonList(a3);
                                }
                                Iterator it = list.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        nd5Var = a3;
                                        break;
                                    } else if (((nd5) it.next()).e != 3) {
                                        break;
                                    }
                                }
                                a2.f = nd5Var;
                            }
                            nd5Var = a2;
                        }
                    } else if (starGiftOnchainSalePayload instanceof TL_stars.TL_payments_starGiftOnchainSalePayload) {
                        TL_stars.TL_payments_starGiftOnchainSalePayload tL_payments_starGiftOnchainSalePayload = (TL_stars.TL_payments_starGiftOnchainSalePayload) starGiftOnchainSalePayload;
                        if (!TextUtils.isEmpty(tL_payments_starGiftOnchainSalePayload.nft_address)) {
                            nd5Var = new nd5(tL_payments_starGiftOnchainSalePayload.nft_address, tL_payments_starGiftOnchainSalePayload.amount, tL_payments_starGiftOnchainSalePayload.payload, null, 3);
                        }
                    }
                    if (nd5Var == null) {
                        f42 f42Var2 = f42Var;
                        if (f42Var2 == null || tL_error == null || (str = tL_error.text) == null || !((Boolean) f42Var2.a(str)).booleanValue()) {
                            j88.w(context2, i2, f6cVar2, d51Var2, tL_error, bool);
                            return;
                        }
                        return;
                    }
                    List list2 = nd5Var.g;
                    if (list2 == null) {
                        list2 = Collections.singletonList(nd5Var);
                    }
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (((nd5) it2.next()).e != 3) {
                            j88.v(context2, i2, f6cVar2, d51Var2, "WALLET_UNSUPPORTED_SEND_MODE", Boolean.valueOf(z));
                            return;
                        }
                    }
                    rvcVar.a(nd5Var, Boolean.valueOf(z));
                } catch (Exception e) {
                    pj4.g(e, true);
                    j88.v(context2, i2, f6cVar2, d51Var2, "WALLET_UNSUPPORTED_SEND_MODE", Boolean.valueOf(z));
                }
            }
        });
    }

    public static void t(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.InputPeer inputPeer, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, long j, i9b i9bVar, rvc rvcVar) {
        TL_stars.buyStarGiftOnchain buystargiftonchain = new TL_stars.buyStarGiftOnchain();
        buystargiftonchain.slug = tL_starGiftUnique.slug;
        buystargiftonchain.expected_amount = j;
        buystargiftonchain.peer = inputPeer;
        buystargiftonchain.message = tL_textWithEntities;
        buystargiftonchain.show_name = z;
        if (i9bVar != null) {
            i9bVar.a(Boolean.TRUE);
        }
        ConnectionsManager.getInstance(i).sendRequestTyped(buystargiftonchain, new tc((byte) 0), new o((Object) i9bVar, (Object) rvcVar, (Object) tL_starGiftUnique, (byte) 24), 2);
    }

    public static void u(Context context, f6c f6cVar, String str, Boolean bool) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, context);
        String M0 = on6.M0(bool == null ? R.string.AppName : bool.booleanValue() ? 2131749533 : 2131749534, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        eeVar.X = str;
        y40.v(null, 2131747437, alertDialog$Builder, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x0296 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void v(Context context, int i, f6c f6cVar, d51 d51Var, String str, Boolean bool) {
        byte b2;
        boolean z;
        String M0;
        str.getClass();
        b2 = 13;
        z = true;
        switch (str) {
            case "STARGIFT_ONCHAIN_OFFER_INTENT_CONFLICT":
                M0 = on6.M0(2131749502, null);
                if (!z && d51Var != null) {
                    d51Var.t(M0, f6cVar).j();
                    break;
                } else {
                    u(context, f6cVar, M0, bool);
                    break;
                }
            case "STARGIFT_ONCHAIN_OFFER_ALREADY_ACTIVE":
                M0 = on6.M0(2131749504, null);
                if (!z) {
                }
                u(context, f6cVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_ITEM_NOT_FOUND":
            case "STARGIFT_ONCHAIN_NOT_FOR_SALE":
                M0 = on6.M0(f(bool, 2131749555, 2131749554, 2131749554), null);
                if (!z) {
                }
                u(context, f6cVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SALE_ACTIVE":
                M0 = on6.M0(f(bool, 2131749544, 2131749543, 2131749543), null);
                if (!z) {
                }
                u(context, f6cVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_PRICE_INVALID":
                hs hsVar = ep7.s1(i).q4;
                long f = hsVar.q.f();
                long f2 = hsVar.r.f();
                M0 = (f <= 0 || f2 <= f) ? on6.M0(2131749546, null) : on6.a0(null, null, 2131749545, n(f), n(f2));
                z = false;
                if (!z) {
                }
                u(context, f6cVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SALE_INACTIVE":
                M0 = on6.M0(f(bool, 2131749540, 2131749539, 2131749539), null);
                if (!z) {
                }
                u(context, f6cVar, M0, bool);
                break;
            case "WALLET_UNLOCK_FAILED":
            case "LOCAL_STORAGE_ERROR":
                M0 = on6.M0(2131742639, null);
                if (!z) {
                }
                u(context, f6cVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SALE_DISABLED":
                M0 = on6.M0(f(bool, 2131749542, 2131749541, 2131749541), null);
                z = false;
                if (!z) {
                }
                u(context, f6cVar, M0, bool);
                break;
            case "WALLET_SEND_UNCERTAIN":
                M0 = on6.M0(2131749535, null);
                z = false;
                if (!z) {
                }
                u(context, f6cVar, M0, bool);
                break;
            case "WALLET_CREATING":
                M0 = on6.M0(2131749530, null);
                if (!z) {
                }
                u(context, f6cVar, M0, bool);
                break;
            case "WALLET_SEND_FAILED":
            case "WALLET_TRANSFER_SEND_FAILED":
                M0 = on6.M0(2131749536, null);
                z = false;
                if (!z) {
                }
                u(context, f6cVar, M0, bool);
                break;
            case "TRANSACTION_CREATION_FAILED":
                M0 = on6.M0(2131749532, null);
                if (!z) {
                }
                u(context, f6cVar, M0, bool);
                break;
            case "PEER_INVALID":
                M0 = on6.M0(f(bool, 2131749557, 2131749556, 2131749556), null);
                z = false;
                if (!z) {
                }
                u(context, f6cVar, M0, bool);
                break;
            case "WALLET_UNSUPPORTED_SEND_MODE":
                M0 = on6.M0(2131749531, null);
                z = false;
                if (!z) {
                }
                u(context, f6cVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_NOT_OWNER":
                M0 = on6.M0(f(bool, 2131749551, 2131749550, 2131749551), null);
                z = false;
                if (!z) {
                }
                u(context, f6cVar, M0, bool);
                break;
            case "PASSCODE_FAILED":
            case "WALLET_SEND_CANCELLED":
                break;
            case "STARGIFT_ONCHAIN_NOT_MINTED":
                M0 = on6.M0(f(bool, 2131749553, 2131749552, 2131749552), null);
                z = false;
                if (!z) {
                }
                u(context, f6cVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_OFFER_NOT_ACTIVE":
                M0 = on6.M0(2131749549, null);
                if (!z) {
                }
                u(context, f6cVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SELF_PURCHASE":
                M0 = on6.M0(f(bool, 2131749538, 2131749537, 2131749537), null);
                z = false;
                if (!z) {
                }
                u(context, f6cVar, M0, bool);
                break;
            case "WALLET_UNAVAILABLE":
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, context);
                String M02 = on6.M0(2131749413, null);
                ee eeVar = alertDialog$Builder.a;
                eeVar.V = M02;
                eeVar.X = on6.M0(f(bool, 2131749529, 2131749528, 2131749528), null);
                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                alertDialog$Builder.j(on6.M0(2131749448, null), new tr7(b2));
                alertDialog$Builder.o();
                break;
            case "STARGIFT_ONCHAIN_PRICE_CHANGED":
                M0 = on6.M0(f(bool, 2131749548, 2131749547, 2131749547), null);
                z = false;
                if (!z) {
                }
                u(context, f6cVar, M0, bool);
                break;
            default:
                if (d51Var == null) {
                    d51.c0(str);
                    break;
                } else {
                    d51Var.f0(str, false);
                    break;
                }
        }
    }

    public static void w(Context context, int i, f6c f6cVar, d51 d51Var, TLRPC.TL_error tL_error, Boolean bool) {
        String str;
        if (tL_error == null || (str = tL_error.text) == null) {
            str = "NULL_ERROR";
        }
        v(context, i, f6cVar, d51Var, str, bool);
    }

    public static void x(TL_stars.StarGift starGift, String str, h9b h9bVar) {
        cm.f3(new ln7((Object) h9bVar, (Object) starGift, (Object) str, (byte) 26));
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void y(Context context, int i, f6c f6cVar, d51 d51Var, Object obj, long j) {
        String str;
        String str2;
        if (obj instanceof TLRPC.TL_error) {
            str2 = ((TLRPC.TL_error) obj).text;
        } else {
            if (!(obj instanceof String)) {
                str = null;
                if (str != null) {
                    v(context, i, f6cVar, d51Var, "NULL_ERROR", null);
                    return;
                }
                switch (str) {
                    case "USER_DISALLOWED_STARGIFTS":
                        u(context, f6cVar, on6.a0(null, null, 2131749334, j != 0 ? gl3.r(i, j) : ""), null);
                        break;
                    case "STARGIFT_NOT_FOUND":
                    case "STARGIFT_RESELL_NOT_ALLOWED":
                        if (d51Var == null) {
                            u(context, f6cVar, on6.M0(2131749333, null), null);
                            break;
                        } else {
                            cyb.v(null, 2131749333, d51Var, f6cVar);
                            break;
                        }
                    case "STARGIFT_ONCHAIN_SALE_DISABLED":
                        u(context, f6cVar, on6.M0(2131749335, null), null);
                        break;
                    case "PEER_INVALID":
                        u(context, f6cVar, on6.M0(2131749329, null), null);
                        break;
                    case "STARGIFT_ONCHAIN_PRICE_CHANGED":
                        u(context, f6cVar, on6.M0(2131749330, null), null);
                        break;
                    case "STARGIFT_MESSAGE_INVALID":
                        u(context, f6cVar, on6.M0(2131749331, null), null);
                        break;
                    default:
                        v(context, i, f6cVar, d51Var, str, null);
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
        double f = jk.j(j, kk.b).f();
        if (f <= 0.0d) {
            return null;
        }
        yj0.h();
        return yj0.f("USD", 2, (long) (f * 100.0d), false);
    }
}
