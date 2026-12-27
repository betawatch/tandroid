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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class u98 {
    public static final HashMap a = new HashMap();
    public static final int[] b = {3000, 3000, 4000, 5000, 10000, 15000, 30000, 60000};
    public static final int[] c = {5000, 10000, 15000, 30000, 60000, 120000, 180000, 300000};

    public static String A(long j) {
        double f = hl.j(j, il.b).f();
        if (f <= 0.0d) {
            return null;
        }
        vk0.h();
        return vk0.f("USD", 2, (long) (f * 100.0d), false);
    }

    public static boolean B(TL_stars.StarGift starGift) {
        if (!(starGift instanceof TL_stars.TL_starGiftUnique)) {
            return false;
        }
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
        return tL_starGiftUnique.onchain_sale || tL_starGiftUnique.fixed_sale;
    }

    public static void a(s88 s88Var, String str, TL_stars.StarGiftAttribute starGiftAttribute) {
        if (starGiftAttribute == null) {
            return;
        }
        Integer[] numArr = new Integer[1];
        String y1 = geb.y1(starGiftAttribute.rarity, numArr);
        wmd wmdVar = s88Var.X1;
        String str2 = starGiftAttribute.name;
        if (TextUtils.isEmpty(y1)) {
            y1 = null;
        }
        wmdVar.f(str, str2, y1, null, numArr[0]);
    }

    public static void b(s88 s88Var, TL_stars.StarGift starGift) {
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) sgb.i(starGift.attributes, TL_stars.starGiftAttributeModel.class);
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) sgb.i(starGift.attributes, TL_stars.starGiftAttributePattern.class);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) sgb.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        a(s88Var, qo6.M0(2131750267, null), stargiftattributemodel);
        a(s88Var, qo6.M0(2131750260, null), stargiftattributepattern);
        a(s88Var, qo6.M0(2131750268, null), stargiftattributebackdrop);
    }

    public static void c(s88 s88Var, long j, int i, krd krdVar) {
        wmd wmdVar = s88Var.X1;
        if (i < 0) {
            return;
        }
        if (i > 0) {
            wmdVar.g(qo6.M0(2131749436, null), TextUtils.concat(l(r(i, j)), " ", w71.b(i(i), null, krdVar, null)), null, null);
        }
        wmdVar.g(qo6.M0(2131749393, null), l(j - r(i, j)), null, null);
    }

    public static void d(final Context context, final int i, final TL_stars.TL_starGiftUnique tL_starGiftUnique, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final krd krdVar, final qhe qheVar, final x51 x51Var, final Runnable runnable, final Runnable runnable2, final d99 d99Var, final uab uabVar) {
        if (tL_starGiftUnique == null || TextUtils.isEmpty(tL_starGiftUnique.slug)) {
            return;
        }
        final long e = mfe.h(i).e();
        long j2 = (j == 0 || j == e) ? 0L : j;
        TLRPC.InputPeer n1 = j2 != 0 ? kq7.w1(i).n1(j2) : null;
        if (j2 == 0 || n1 != null) {
            final c F = c.F(i);
            if (F.e == null) {
                qheVar.a(Boolean.TRUE);
                Runnable runnable3 = new Runnable() { // from class: t98
                    @Override // java.lang.Runnable
                    public final void run() {
                        Boolean bool = Boolean.FALSE;
                        qhe qheVar2 = qhe.this;
                        qheVar2.a(bool);
                        TL_wallet.WalletState walletState = F.e;
                        x51 x51Var2 = x51Var;
                        if (walletState != null) {
                            u98.d(context, i, tL_starGiftUnique, j, tL_textWithEntities, z, krdVar, qheVar2, x51Var2, runnable, runnable2, d99Var, uabVar);
                        } else if (x51Var2 != null) {
                            x51Var2.Z(null).j();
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
            final long j3 = tL_starGiftUnique.getResellAmount(il.b).b;
            TLRPC.InputPeer inputPeer = n1;
            long C = F.C();
            if (C < j3 && nd5.c(i)) {
                qheVar.a(Boolean.TRUE);
                j98 j98Var = new j98(qheVar, C, j3, context, i, krdVar, tL_starGiftUnique, j, tL_textWithEntities, z, x51Var, runnable, runnable2, d99Var, uabVar);
                boolean z2 = a41.a;
                j35 j35Var = new j35((Object) j98Var, (byte) 4);
                ked kedVar = new ked();
                kedVar.ton = true;
                kedVar.peer = new TLRPC.TL_inputPeerSelf();
                ConnectionsManager.getInstance(i).sendRequest(kedVar, new ed5(j35Var, (byte) 0));
                return;
            }
            if (s88.U0(context, i, krdVar, j3, 2131749475)) {
                scd scdVar = new scd();
                scdVar.slug = tL_starGiftUnique.slug;
                scdVar.expected_amount = j3;
                scdVar.peer = inputPeer;
                scdVar.message = tL_textWithEntities;
                scdVar.show_name = z;
                final String j4 = j(tL_starGiftUnique);
                final long j5 = j2;
                final d98 d98Var = new d98(context, i, tL_starGiftUnique, j3, krdVar, qheVar, x51Var, j, tL_textWithEntities, z, runnable, runnable2, d99Var, uabVar);
                s(context, i, scdVar, Boolean.valueOf(tL_starGiftUnique.fixed_sale), krdVar, qheVar, x51Var, new jhe() { // from class: e98
                    @Override // jhe
                    public final void a(Object obj, Object obj2) {
                        String str;
                        pe5 pe5Var = (pe5) obj;
                        Boolean bool = (Boolean) obj2;
                        boolean booleanValue = bool.booleanValue();
                        long j6 = j3;
                        if (!booleanValue && pe5Var.b != j6) {
                            d98Var.run();
                            return;
                        }
                        pe5Var.h = new TL_wallet.walletOnchainGiftActionBuy();
                        long j7 = pe5Var.b;
                        final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                        pe5Var.i = tL_starGiftUnique2;
                        Context context2 = context;
                        final int i2 = i;
                        krd krdVar2 = krdVar;
                        s88 s88Var = new s88(context2, i2, tL_starGiftUnique2, krdVar2);
                        String M0 = qo6.M0(2131749523, null);
                        int i3 = bool.booleanValue() ? 2131749524 : 2131749525;
                        String a0 = qo6.a0(null, null, 2131749483, hl.j(j6, il.b).d());
                        final String str2 = j4;
                        s88Var.c1(an.X2(qo6.a0(null, null, i3, str2, a0)), M0);
                        String M02 = qo6.M0(2131749396, null);
                        SpannableStringBuilder o = u98.o(j6);
                        wmd wmdVar = s88Var.X1;
                        wmdVar.g(M02, o, null, null);
                        if (j7 > j6) {
                            wmdVar.g(qo6.M0(2131749401, null), u98.l(j7 - j6), null, null);
                        }
                        final long j8 = j5;
                        if (j8 != 0) {
                            wmdVar.g(qo6.M0(2131742462, null), dm3.k(i2, j8), null, null);
                            TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                            if (tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                str = null;
                            } else {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
                                vh7.b(spannableStringBuilder, tL_textWithEntities2.entities, false, false, false, false, 0);
                                str = null;
                                wmdVar.g(qo6.M0(2131748242, null), p24.m(spannableStringBuilder, null, false, null, 0), null, null);
                            }
                        } else {
                            str = null;
                            wmdVar.g(qo6.M0(2131749393, null), str2, null, null);
                        }
                        u98.b(s88Var, tL_starGiftUnique2);
                        s88Var.Z0(qo6.M0(2131749526, str));
                        s88Var.o2 = 2131749475;
                        s88Var.a1(pe5Var);
                        Runnable runnable4 = runnable;
                        final uab uabVar2 = uabVar;
                        cg cgVar = new cg(runnable4, tL_starGiftUnique2, j8, str2, i2, uabVar2);
                        final d99 d99Var2 = d99Var;
                        final Runnable runnable5 = runnable2;
                        final long j9 = e;
                        s88Var.Y0(cgVar, new qhe() { // from class: f98
                            @Override // qhe
                            public final void a(Object obj3) {
                                boolean booleanValue2 = ((Boolean) obj3).booleanValue();
                                TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                String str3 = str2;
                                uab uabVar3 = uabVar2;
                                if (!booleanValue2) {
                                    d99 d99Var3 = d99.this;
                                    if (d99Var3 != null) {
                                        d99Var3.run();
                                    }
                                    u98.x(tL_starGiftUnique3, qo6.a0(null, null, 2131749484, str3), uabVar3);
                                    return;
                                }
                                runnable5.run();
                                int i4 = i2;
                                sgb.v(i4, false).O(tL_starGiftUnique3.slug);
                                long j10 = j8;
                                if (j10 != 0) {
                                    sgb.v(i4, false).M(j10);
                                    u98.x(tL_starGiftUnique3, qo6.a0(null, null, 2131749527, str3, dm3.r(i4, j10)), uabVar3);
                                    return;
                                }
                                sgb.v(i4, false).M(j9);
                                c F2 = c.F(i4);
                                String str4 = tL_starGiftUnique3.gift_address;
                                od5 od5Var = F2.C;
                                an.r(od5Var);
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
                                    an.i3(od5Var, jArr[i5]);
                                }
                                u98.x(tL_starGiftUnique3, qo6.a0(null, null, 2131749528, str3), uabVar3);
                            }
                        }, new g98(context2, i2, krdVar2, s88Var, bool, (byte) 0));
                        s88Var.show();
                    }
                }, new v42(d98Var, (byte) 6));
            }
        }
    }

    public static void e(final Context context, final int i, final TL_stars.TL_starGiftUnique tL_starGiftUnique, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final krd krdVar, final zab zabVar, final x51 x51Var, final abb abbVar, final bbb bbbVar) {
        if (TextUtils.isEmpty(tL_starGiftUnique.slug) || j < 0) {
            return;
        }
        final long e = mfe.h(i).e();
        final long j2 = (j == 0 || j == e) ? 0L : j;
        final TLRPC.InputPeer n1 = j2 != 0 ? kq7.w1(i).n1(j2) : null;
        if (j2 == 0 || n1 != null) {
            String str = tL_starGiftUnique.slug;
            HashMap hashMap = a;
            Long l = (Long) hashMap.get(i + "_" + str);
            if (l != null) {
                if (SystemClock.elapsedRealtime() - l.longValue() <= 600000) {
                    u(context, krdVar, qo6.M0(2131749289, null), null);
                    return;
                }
                hashMap.remove(i + "_" + str);
            }
            final long a2 = tL_starGiftUnique.getResellAmount(il.a).a();
            final String j3 = j(tL_starGiftUnique);
            t(i, tL_starGiftUnique, n1, tL_textWithEntities, z, 0L, zabVar, new jhe() { // from class: n98
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r10v16 */
                /* JADX WARN: Type inference failed for: r10v4 */
                /* JADX WARN: Type inference failed for: r10v5, types: [hr2[], java.lang.String, v71[], vmd[]] */
                /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.String, v71[], vmd[]] */
                @Override // jhe
                public final void a(Object obj, Object obj2) {
                    String str2;
                    String str3;
                    ?? r10;
                    String a0;
                    char c2;
                    String str4;
                    pe5 pe5Var = (pe5) obj;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                    final Context context2 = context;
                    final int i2 = i;
                    final krd krdVar2 = krdVar;
                    final x51 x51Var2 = x51Var;
                    final long j4 = j2;
                    if (pe5Var == null) {
                        u98.y(context2, i2, krdVar2, x51Var2, tL_error, j4);
                        return;
                    }
                    if (s88.U0(context2, i2, krdVar2, pe5Var.b, 2131749475)) {
                        final long j5 = pe5Var.b;
                        final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                        final s88 s88Var = new s88(context2, i2, tL_starGiftUnique2, krdVar2);
                        long j6 = a2;
                        String H = qo6.H(',', "Stars", (int) j6);
                        String a02 = qo6.a0(null, null, 2131749483, hl.j(j5, il.b).d());
                        String M0 = qo6.M0(2131749293, null);
                        String str5 = j3;
                        if (j4 != 0) {
                            Object[] objArr = {str5, H, a02, dm3.r(i2, j4)};
                            str2 = a02;
                            str3 = H;
                            r10 = 0;
                            a0 = qo6.a0(null, null, 2131749294, objArr);
                        } else {
                            str2 = a02;
                            str3 = H;
                            r10 = 0;
                            a0 = qo6.a0(null, null, 2131749295, str5, str3, str2);
                        }
                        s88Var.c1(an.X2(a0), M0);
                        String M02 = qo6.M0(2131749396, r10);
                        SpannableStringBuilder j1 = wib.j1(false, "⭐️ ".concat(qo6.E(j6, ',')), 0.8f, r10);
                        wmd wmdVar = s88Var.X1;
                        wmdVar.g(M02, j1, r10, r10);
                        wmdVar.g(qo6.M0(2131749282, r10), u98.o(j5), r10, r10);
                        final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                        if (j4 != 0) {
                            wmdVar.g(qo6.M0(2131742462, r10), dm3.k(i2, j4), r10, r10);
                            if (tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                str4 = null;
                                c2 = 0;
                            } else {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
                                vh7.b(spannableStringBuilder, tL_textWithEntities2.entities, false, false, false, false, 0);
                                str4 = null;
                                c2 = 0;
                                wmdVar.g(qo6.M0(2131748242, null), p24.m(spannableStringBuilder, null, false, null, 0), null, null);
                            }
                        } else {
                            ?? r12 = r10;
                            c2 = 0;
                            wmdVar.g(qo6.M0(2131749393, r12), str5, r12, r12);
                            str4 = r12;
                        }
                        u98.b(s88Var, tL_starGiftUnique2);
                        Object[] objArr2 = new Object[1];
                        objArr2[c2] = str3;
                        s88Var.b1(qo6.a0(str4, str4, 2131749285, objArr2));
                        Object[] objArr3 = new Object[1];
                        objArr3[c2] = str2;
                        s88Var.Z0(qo6.a0(str4, str4, 2131749283, objArr3));
                        s88Var.o2 = 2131749475;
                        s88Var.a1(pe5Var);
                        final TLRPC.InputPeer inputPeer = n1;
                        final boolean z2 = z;
                        final long j7 = j;
                        final zab zabVar2 = zabVar;
                        final abb abbVar2 = abbVar;
                        final bbb bbbVar2 = bbbVar;
                        s88Var.w2 = new qhe() { // from class: o98
                            @Override // qhe
                            public final void a(Object obj3) {
                                long j8 = j5;
                                s88 s88Var2 = s88Var;
                                TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                Context context3 = context2;
                                int i3 = i2;
                                long j9 = j7;
                                TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                                boolean z3 = z2;
                                u98.t(i3, tL_starGiftUnique3, inputPeer, tL_textWithEntities3, z3, j8, null, new j98(j8, (qhe) obj3, s88Var2, tL_starGiftUnique3, context3, i3, j9, tL_textWithEntities3, z3, krdVar2, zabVar2, x51Var2, abbVar2, bbbVar2, j4));
                            }
                        };
                        final long j8 = e;
                        s88Var.Y0(new jg2(i2, tL_starGiftUnique2, j4, j8, abbVar2, str5, (byte) 6), new kt2(i2, tL_starGiftUnique2, str5, bbbVar2, (byte) 4), new qhe() { // from class: q98
                            @Override // qhe
                            public final void a(Object obj3) {
                                String str6 = (String) obj3;
                                boolean equals = "WALLET_SEND_UNCERTAIN".equals(str6);
                                int i3 = i2;
                                long j9 = j4;
                                if (equals) {
                                    TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                    u98.q(i3, tL_starGiftUnique3.slug, true);
                                    String str7 = tL_starGiftUnique3.slug;
                                    long j10 = j9 != 0 ? j9 : j8;
                                    e38 f = e38.f(i3);
                                    p98 p98Var = new p98(new a38[]{r5}, f);
                                    s98 s98Var = new s98(str7, i3, j10, p98Var);
                                    f.a(s98Var, 1);
                                    an.i3(p98Var, 600000L);
                                }
                                u98.y(context2, i3, krdVar2, s88Var.j(), str6, j9);
                            }
                        });
                        s88Var.show();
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
        ft ftVar = kq7.w1(i).r4;
        return ftVar.y.f && ftVar.D0.f && tL_starGiftUnique.getResellAmount(il.a).a() > 0;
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
        return qz6.l(starGift.num, ',', sb);
    }

    public static String k(long j) {
        return qo6.a0(null, null, 2131749483, hl.j(j, il.b).d());
    }

    public static SpannableStringBuilder l(long j) {
        return wib.j1(true, "⭐️ ".concat(hl.j(j, il.b).d()), 0.8f, null);
    }

    public static SpannableStringBuilder m(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l(j));
        spannableStringBuilder.setSpan(new StrikethroughSpan(), TextUtils.indexOf((CharSequence) spannableStringBuilder, ' ') + 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static String n(long j) {
        return qo6.a0(null, null, 2131749483, c.u(j, false));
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

    public static void s(final Context context, final int i, TLMethod tLMethod, final Boolean bool, final krd krdVar, final qhe qheVar, final x51 x51Var, final jhe jheVar, final v42 v42Var) {
        qheVar.a(Boolean.TRUE);
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new oc((byte) 0), new jhe() { // from class: k98
            @Override // jhe
            public final void a(Object obj, Object obj2) {
                String str;
                uoc uocVar = (uoc) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                qhe.this.a(Boolean.FALSE);
                boolean z = uocVar instanceof voc;
                Context context2 = context;
                int i2 = i;
                krd krdVar2 = krdVar;
                x51 x51Var2 = x51Var;
                pe5 pe5Var = null;
                try {
                    if (z) {
                        voc vocVar = (voc) uocVar;
                        ArrayList<toc> arrayList = vocVar.messages;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            pe5 b2 = pe5.b(vocVar.messages);
                            ArrayList<toc> arrayList2 = vocVar.gasless_messages;
                            if (arrayList2 != null && !arrayList2.isEmpty()) {
                                pe5 b3 = pe5.b(vocVar.gasless_messages);
                                List list = b3.g;
                                if (list == null) {
                                    list = Collections.singletonList(b3);
                                }
                                Iterator it = list.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        pe5Var = b3;
                                        break;
                                    } else if (((pe5) it.next()).e != 3) {
                                        break;
                                    }
                                }
                                b2.f = pe5Var;
                            }
                            pe5Var = b2;
                        }
                    } else if (uocVar instanceof woc) {
                        woc wocVar = (woc) uocVar;
                        if (!TextUtils.isEmpty(wocVar.nft_address)) {
                            pe5Var = new pe5(wocVar.nft_address, wocVar.amount, wocVar.payload, null, 3);
                        }
                    }
                    if (pe5Var == null) {
                        v42 v42Var2 = v42Var;
                        if (v42Var2 == null || tL_error == null || (str = tL_error.text) == null || !((Boolean) v42Var2.a(str)).booleanValue()) {
                            u98.w(context2, i2, krdVar2, x51Var2, tL_error, bool);
                            return;
                        }
                        return;
                    }
                    List list2 = pe5Var.g;
                    if (list2 == null) {
                        list2 = Collections.singletonList(pe5Var);
                    }
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (((pe5) it2.next()).e != 3) {
                            u98.v(context2, i2, krdVar2, x51Var2, "WALLET_UNSUPPORTED_SEND_MODE", Boolean.valueOf(z));
                            return;
                        }
                    }
                    jheVar.a(pe5Var, Boolean.valueOf(z));
                } catch (Exception e) {
                    mk4.g(e, true);
                    u98.v(context2, i2, krdVar2, x51Var2, "WALLET_UNSUPPORTED_SEND_MODE", Boolean.valueOf(z));
                }
            }
        });
    }

    public static void t(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.InputPeer inputPeer, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, long j, zab zabVar, jhe jheVar) {
        scd scdVar = new scd();
        scdVar.slug = tL_starGiftUnique.slug;
        scdVar.expected_amount = j;
        scdVar.peer = inputPeer;
        scdVar.message = tL_textWithEntities;
        scdVar.show_name = z;
        if (zabVar != null) {
            zabVar.a(Boolean.TRUE);
        }
        ConnectionsManager.getInstance(i).sendRequestTyped(scdVar, new oc((byte) 0), new o((Object) zabVar, (Object) jheVar, (Object) tL_starGiftUnique, (byte) 25), 2);
    }

    public static void u(Context context, krd krdVar, String str, Boolean bool) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context);
        String M0 = qo6.M0(bool == null ? R.string.AppName : bool.booleanValue() ? 2131749490 : 2131749491, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = str;
        w50.v(null, 2131747396, alertDialog$Builder, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x0296 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void v(Context context, int i, krd krdVar, x51 x51Var, String str, Boolean bool) {
        byte b2;
        boolean z;
        String M0;
        str.getClass();
        b2 = 13;
        z = true;
        switch (str) {
            case "STARGIFT_ONCHAIN_OFFER_INTENT_CONFLICT":
                M0 = qo6.M0(2131749459, null);
                if (!z && x51Var != null) {
                    x51Var.t(M0, krdVar).j();
                    break;
                } else {
                    u(context, krdVar, M0, bool);
                    break;
                }
            case "STARGIFT_ONCHAIN_OFFER_ALREADY_ACTIVE":
                M0 = qo6.M0(2131749461, null);
                if (!z) {
                }
                u(context, krdVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_ITEM_NOT_FOUND":
            case "STARGIFT_ONCHAIN_NOT_FOR_SALE":
                M0 = qo6.M0(f(bool, 2131749512, 2131749511, 2131749511), null);
                if (!z) {
                }
                u(context, krdVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SALE_ACTIVE":
                M0 = qo6.M0(f(bool, 2131749501, 2131749500, 2131749500), null);
                if (!z) {
                }
                u(context, krdVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_PRICE_INVALID":
                ft ftVar = kq7.w1(i).r4;
                long f = ftVar.q.f();
                long f2 = ftVar.r.f();
                M0 = (f <= 0 || f2 <= f) ? qo6.M0(2131749503, null) : qo6.a0(null, null, 2131749502, n(f), n(f2));
                z = false;
                if (!z) {
                }
                u(context, krdVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SALE_INACTIVE":
                M0 = qo6.M0(f(bool, 2131749497, 2131749496, 2131749496), null);
                if (!z) {
                }
                u(context, krdVar, M0, bool);
                break;
            case "WALLET_UNLOCK_FAILED":
            case "LOCAL_STORAGE_ERROR":
                M0 = qo6.M0(2131742566, null);
                if (!z) {
                }
                u(context, krdVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SALE_DISABLED":
                M0 = qo6.M0(f(bool, 2131749499, 2131749498, 2131749498), null);
                z = false;
                if (!z) {
                }
                u(context, krdVar, M0, bool);
                break;
            case "WALLET_SEND_UNCERTAIN":
                M0 = qo6.M0(2131749492, null);
                z = false;
                if (!z) {
                }
                u(context, krdVar, M0, bool);
                break;
            case "WALLET_CREATING":
                M0 = qo6.M0(2131749487, null);
                if (!z) {
                }
                u(context, krdVar, M0, bool);
                break;
            case "WALLET_SEND_FAILED":
            case "WALLET_TRANSFER_SEND_FAILED":
                M0 = qo6.M0(2131749493, null);
                z = false;
                if (!z) {
                }
                u(context, krdVar, M0, bool);
                break;
            case "TRANSACTION_CREATION_FAILED":
                M0 = qo6.M0(2131749489, null);
                if (!z) {
                }
                u(context, krdVar, M0, bool);
                break;
            case "PEER_INVALID":
                M0 = qo6.M0(f(bool, 2131749514, 2131749513, 2131749513), null);
                z = false;
                if (!z) {
                }
                u(context, krdVar, M0, bool);
                break;
            case "WALLET_UNSUPPORTED_SEND_MODE":
                M0 = qo6.M0(2131749488, null);
                z = false;
                if (!z) {
                }
                u(context, krdVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_NOT_OWNER":
                M0 = qo6.M0(f(bool, 2131749508, 2131749507, 2131749508), null);
                z = false;
                if (!z) {
                }
                u(context, krdVar, M0, bool);
                break;
            case "PASSCODE_FAILED":
            case "WALLET_SEND_CANCELLED":
                break;
            case "STARGIFT_ONCHAIN_NOT_MINTED":
                M0 = qo6.M0(f(bool, 2131749510, 2131749509, 2131749509), null);
                z = false;
                if (!z) {
                }
                u(context, krdVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_OFFER_NOT_ACTIVE":
                M0 = qo6.M0(2131749506, null);
                if (!z) {
                }
                u(context, krdVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SELF_PURCHASE":
                M0 = qo6.M0(f(bool, 2131749495, 2131749494, 2131749494), null);
                z = false;
                if (!z) {
                }
                u(context, krdVar, M0, bool);
                break;
            case "WALLET_UNAVAILABLE":
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context);
                String M02 = qo6.M0(2131749370, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M02;
                dfVar.X = qo6.M0(f(bool, 2131749486, 2131749485, 2131749485), null);
                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                alertDialog$Builder.j(qo6.M0(2131749405, null), new bt7(b2));
                alertDialog$Builder.o();
                break;
            case "STARGIFT_ONCHAIN_PRICE_CHANGED":
                M0 = qo6.M0(f(bool, 2131749505, 2131749504, 2131749504), null);
                z = false;
                if (!z) {
                }
                u(context, krdVar, M0, bool);
                break;
            default:
                if (x51Var == null) {
                    x51.c0(str);
                    break;
                } else {
                    x51Var.f0(str, false);
                    break;
                }
        }
    }

    public static void w(Context context, int i, krd krdVar, x51 x51Var, TLRPC.TL_error tL_error, Boolean bool) {
        String str;
        if (tL_error == null || (str = tL_error.text) == null) {
            str = "NULL_ERROR";
        }
        v(context, i, krdVar, x51Var, str, bool);
    }

    public static void x(TL_stars.StarGift starGift, String str, uab uabVar) {
        an.h3(new m98((Object) uabVar, (Object) starGift, (Object) str, (byte) 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void y(Context context, int i, krd krdVar, x51 x51Var, Object obj, long j) {
        String str;
        String str2;
        if (obj instanceof TLRPC.TL_error) {
            str2 = ((TLRPC.TL_error) obj).text;
        } else {
            if (!(obj instanceof String)) {
                str = null;
                if (str != null) {
                    v(context, i, krdVar, x51Var, "NULL_ERROR", null);
                    return;
                }
                switch (str) {
                    case "USER_DISALLOWED_STARGIFTS":
                        u(context, krdVar, qo6.a0(null, null, 2131749291, j != 0 ? dm3.r(i, j) : ""), null);
                        break;
                    case "STARGIFT_NOT_FOUND":
                    case "STARGIFT_RESELL_NOT_ALLOWED":
                        if (x51Var == null) {
                            u(context, krdVar, qo6.M0(2131749290, null), null);
                            break;
                        } else {
                            ayb.v(null, 2131749290, x51Var, krdVar);
                            break;
                        }
                    case "STARGIFT_ONCHAIN_SALE_DISABLED":
                        u(context, krdVar, qo6.M0(2131749292, null), null);
                        break;
                    case "PEER_INVALID":
                        u(context, krdVar, qo6.M0(2131749286, null), null);
                        break;
                    case "STARGIFT_ONCHAIN_PRICE_CHANGED":
                        u(context, krdVar, qo6.M0(2131749287, null), null);
                        break;
                    case "STARGIFT_MESSAGE_INVALID":
                        u(context, krdVar, qo6.M0(2131749288, null), null);
                        break;
                    default:
                        v(context, i, krdVar, x51Var, str, null);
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

    public static void z(int i, String str, boolean z, kt2 kt2Var) {
        if (!TextUtils.isEmpty(str)) {
            an.i3(new z41(i, 0, kt2Var, str, z), c[0]);
        } else if (kt2Var != null) {
            kt2Var.a(Boolean.FALSE);
        }
    }
}
