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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class v38 {
    public static final HashMap a = new HashMap();
    public static final int[] b = {3000, 3000, 4000, 5000, 10000, 15000, 30000, 60000};
    public static final int[] c = {5000, 10000, 15000, 30000, 60000, 120000, 180000, 300000};

    public static String A(long j) {
        double f = uk.j(j, vk.b).f();
        if (f <= 0.0d) {
            return null;
        }
        ck0.h();
        return ck0.f("USD", 2, (long) (f * 100.0d), false);
    }

    public static boolean B(TL_stars.StarGift starGift) {
        if (!(starGift instanceof TL_stars.TL_starGiftUnique)) {
            return false;
        }
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
        return tL_starGiftUnique.onchain_sale || tL_starGiftUnique.fixed_sale;
    }

    public static void a(u28 u28Var, String str, xrc xrcVar) {
        if (xrcVar == null) {
            return;
        }
        Integer[] numArr = new Integer[1];
        String y1 = v4b.y1(xrcVar.rarity, numArr);
        jhe jheVar = u28Var.X1;
        String str2 = xrcVar.name;
        if (TextUtils.isEmpty(y1)) {
            y1 = null;
        }
        jheVar.f(str, str2, y1, null, numArr[0]);
    }

    public static void b(u28 u28Var, TL_stars.StarGift starGift) {
        lsc lscVar = (lsc) h7b.i(starGift.attributes, lsc.class);
        psc pscVar = (psc) h7b.i(starGift.attributes, psc.class);
        jsc jscVar = (jsc) h7b.i(starGift.attributes, jsc.class);
        a(u28Var, fj6.M0(2131750267, null), lscVar);
        a(u28Var, fj6.M0(2131750260, null), pscVar);
        a(u28Var, fj6.M0(2131750268, null), jscVar);
    }

    public static void c(u28 u28Var, long j, int i, ule uleVar) {
        jhe jheVar = u28Var.X1;
        if (i < 0) {
            return;
        }
        if (i > 0) {
            jheVar.g(fj6.M0(2131749436, null), TextUtils.concat(l(r(i, j)), " ", t61.b(i(i), null, uleVar, null)), null, null);
        }
        jheVar.g(fj6.M0(2131749393, null), l(j - r(i, j)), null, null);
    }

    public static void d(final Context context, final int i, final TL_stars.TL_starGiftUnique tL_starGiftUnique, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final ule uleVar, final ubf ubfVar, final v41 v41Var, final Runnable runnable, final Runnable runnable2, final um9 um9Var, final m1b m1bVar) {
        if (tL_starGiftUnique == null || TextUtils.isEmpty(tL_starGiftUnique.slug)) {
            return;
        }
        final long e = t9f.h(i).e();
        long j2 = (j == 0 || j == e) ? 0L : j;
        g8c n1 = j2 != 0 ? mk7.w1(i).n1(j2) : null;
        if (j2 == 0 || n1 != null) {
            final c F = c.F(i);
            if (F.e == null) {
                ubfVar.a(Boolean.TRUE);
                Runnable runnable3 = new Runnable() { // from class: u38
                    @Override // java.lang.Runnable
                    public final void run() {
                        Boolean bool = Boolean.FALSE;
                        ubf ubfVar2 = ubf.this;
                        ubfVar2.a(bool);
                        u4d u4dVar = F.e;
                        v41 v41Var2 = v41Var;
                        if (u4dVar != null) {
                            v38.d(context, i, tL_starGiftUnique, j, tL_textWithEntities, z, uleVar, ubfVar2, v41Var2, runnable, runnable2, um9Var, m1bVar);
                        } else if (v41Var2 != null) {
                            v41Var2.Z(null).j();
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
            final long j3 = tL_starGiftUnique.getResellAmount(vk.b).b;
            g8c g8cVar = n1;
            long C = F.C();
            if (C < j3 && l95.c(i)) {
                ubfVar.a(Boolean.TRUE);
                e38 e38Var = new e38(ubfVar, C, j3, context, i, uleVar, tL_starGiftUnique, j, tL_textWithEntities, z, v41Var, runnable, runnable2, um9Var, m1bVar);
                boolean z2 = z21.a;
                jz4 jz4Var = new jz4((Object) e38Var, (byte) 4);
                f9e f9eVar = new f9e();
                f9eVar.ton = true;
                f9eVar.peer = new p8c();
                ConnectionsManager.getInstance(i).sendRequest(f9eVar, new c95(jz4Var, (byte) 0));
                return;
            }
            if (u28.U0(context, i, uleVar, j3, 2131749475)) {
                n7e n7eVar = new n7e();
                n7eVar.slug = tL_starGiftUnique.slug;
                n7eVar.expected_amount = j3;
                n7eVar.peer = g8cVar;
                n7eVar.message = tL_textWithEntities;
                n7eVar.show_name = z;
                final String j4 = j(tL_starGiftUnique);
                final long j5 = j2;
                final f38 f38Var = new f38(context, i, tL_starGiftUnique, j3, uleVar, ubfVar, v41Var, j, tL_textWithEntities, z, runnable, runnable2, um9Var, m1bVar);
                s(context, i, n7eVar, Boolean.valueOf(tL_starGiftUnique.fixed_sale), uleVar, ubfVar, v41Var, new nbf() { // from class: g38
                    @Override // nbf
                    public final void a(Object obj, Object obj2) {
                        String str;
                        na5 na5Var = (na5) obj;
                        Boolean bool = (Boolean) obj2;
                        boolean booleanValue = bool.booleanValue();
                        long j6 = j3;
                        if (!booleanValue && na5Var.b != j6) {
                            f38Var.run();
                            return;
                        }
                        na5Var.h = new TL_wallet.walletOnchainGiftActionBuy();
                        long j7 = na5Var.b;
                        final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                        na5Var.i = tL_starGiftUnique2;
                        Context context2 = context;
                        final int i2 = i;
                        ule uleVar2 = uleVar;
                        u28 u28Var = new u28(context2, i2, tL_starGiftUnique2, uleVar2);
                        String M0 = fj6.M0(2131749523, null);
                        int i3 = bool.booleanValue() ? 2131749524 : 2131749525;
                        String a0 = fj6.a0(null, null, 2131749483, uk.j(j6, vk.b).d());
                        final String str2 = j4;
                        u28Var.c1(nm.X2(fj6.a0(null, null, i3, str2, a0)), M0);
                        String M02 = fj6.M0(2131749396, null);
                        SpannableStringBuilder o = v38.o(j6);
                        jhe jheVar = u28Var.X1;
                        jheVar.g(M02, o, null, null);
                        if (j7 > j6) {
                            jheVar.g(fj6.M0(2131749401, null), v38.l(j7 - j6), null, null);
                        }
                        final long j8 = j5;
                        if (j8 != 0) {
                            jheVar.g(fj6.M0(2131742427, null), gj3.k(i2, j8), null, null);
                            TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                            if (tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                str = null;
                            } else {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
                                dc7.b(spannableStringBuilder, tL_textWithEntities2.entities, false, false, false, false, 0);
                                str = null;
                                jheVar.g(fj6.M0(2131748209, null), oz3.m(spannableStringBuilder, null, false, null, 0), null, null);
                            }
                        } else {
                            str = null;
                            jheVar.g(fj6.M0(2131749393, null), str2, null, null);
                        }
                        v38.b(u28Var, tL_starGiftUnique2);
                        u28Var.Z0(fj6.M0(2131749526, str));
                        u28Var.o2 = 2131749475;
                        u28Var.a1(na5Var);
                        Runnable runnable4 = runnable;
                        final m1b m1bVar2 = m1bVar;
                        tf tfVar = new tf(runnable4, tL_starGiftUnique2, j8, str2, i2, m1bVar2);
                        final um9 um9Var2 = um9Var;
                        final Runnable runnable5 = runnable2;
                        final long j9 = e;
                        u28Var.Y0(tfVar, new ubf() { // from class: h38
                            @Override // ubf
                            public final void a(Object obj3) {
                                boolean booleanValue2 = ((Boolean) obj3).booleanValue();
                                TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                String str3 = str2;
                                m1b m1bVar3 = m1bVar2;
                                if (!booleanValue2) {
                                    um9 um9Var3 = um9.this;
                                    if (um9Var3 != null) {
                                        um9Var3.run();
                                    }
                                    v38.x(tL_starGiftUnique3, fj6.a0(null, null, 2131749484, str3), m1bVar3);
                                    return;
                                }
                                runnable5.run();
                                int i4 = i2;
                                h7b.v(i4, false).O(tL_starGiftUnique3.slug);
                                long j10 = j8;
                                if (j10 != 0) {
                                    h7b.v(i4, false).M(j10);
                                    v38.x(tL_starGiftUnique3, fj6.a0(null, null, 2131749527, str3, gj3.r(i4, j10)), m1bVar3);
                                    return;
                                }
                                h7b.v(i4, false).M(j9);
                                c F2 = c.F(i4);
                                String str4 = tL_starGiftUnique3.gift_address;
                                m95 m95Var = F2.C;
                                nm.r(m95Var);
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
                                    nm.i3(m95Var, jArr[i5]);
                                }
                                v38.x(tL_starGiftUnique3, fj6.a0(null, null, 2131749528, str3), m1bVar3);
                            }
                        }, new i38(context2, i2, uleVar2, u28Var, bool, (byte) 0));
                        u28Var.show();
                    }
                }, new y22(f38Var, (byte) 6));
            }
        }
    }

    public static void e(final Context context, final int i, final TL_stars.TL_starGiftUnique tL_starGiftUnique, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final ule uleVar, final u1b u1bVar, final v41 v41Var, final v1b v1bVar, final w1b w1bVar) {
        if (TextUtils.isEmpty(tL_starGiftUnique.slug) || j < 0) {
            return;
        }
        final long e = t9f.h(i).e();
        final long j2 = (j == 0 || j == e) ? 0L : j;
        final g8c n1 = j2 != 0 ? mk7.w1(i).n1(j2) : null;
        if (j2 == 0 || n1 != null) {
            String str = tL_starGiftUnique.slug;
            HashMap hashMap = a;
            Long l = (Long) hashMap.get(i + "_" + str);
            if (l != null) {
                if (SystemClock.elapsedRealtime() - l.longValue() <= 600000) {
                    u(context, uleVar, fj6.M0(2131749289, null), null);
                    return;
                }
                hashMap.remove(i + "_" + str);
            }
            final long a2 = tL_starGiftUnique.getResellAmount(vk.a).a();
            final String j3 = j(tL_starGiftUnique);
            t(i, tL_starGiftUnique, n1, tL_textWithEntities, z, 0L, u1bVar, new nbf() { // from class: o38
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r10v16 */
                /* JADX WARN: Type inference failed for: r10v4 */
                /* JADX WARN: Type inference failed for: r10v5, types: [ihe[], java.lang.String, s61[], to2[]] */
                /* JADX WARN: Type inference failed for: r12v2, types: [ihe[], java.lang.String, s61[]] */
                @Override // nbf
                public final void a(Object obj, Object obj2) {
                    String str2;
                    String str3;
                    ?? r10;
                    String a0;
                    char c2;
                    String str4;
                    na5 na5Var = (na5) obj;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                    final Context context2 = context;
                    final int i2 = i;
                    final ule uleVar2 = uleVar;
                    final v41 v41Var2 = v41Var;
                    final long j4 = j2;
                    if (na5Var == null) {
                        v38.y(context2, i2, uleVar2, v41Var2, tL_error, j4);
                        return;
                    }
                    if (u28.U0(context2, i2, uleVar2, na5Var.b, 2131749475)) {
                        final long j5 = na5Var.b;
                        final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                        final u28 u28Var = new u28(context2, i2, tL_starGiftUnique2, uleVar2);
                        long j6 = a2;
                        String H = fj6.H(',', "Stars", (int) j6);
                        String a02 = fj6.a0(null, null, 2131749483, uk.j(j5, vk.b).d());
                        String M0 = fj6.M0(2131749293, null);
                        String str5 = j3;
                        if (j4 != 0) {
                            Object[] objArr = {str5, H, a02, gj3.r(i2, j4)};
                            str2 = a02;
                            str3 = H;
                            r10 = 0;
                            a0 = fj6.a0(null, null, 2131749294, objArr);
                        } else {
                            str2 = a02;
                            str3 = H;
                            r10 = 0;
                            a0 = fj6.a0(null, null, 2131749295, str5, str3, str2);
                        }
                        u28Var.c1(nm.X2(a0), M0);
                        String M02 = fj6.M0(2131749396, r10);
                        SpannableStringBuilder j1 = l9b.j1(false, "⭐️ ".concat(fj6.E(j6, ',')), 0.8f, r10);
                        jhe jheVar = u28Var.X1;
                        jheVar.g(M02, j1, r10, r10);
                        jheVar.g(fj6.M0(2131749282, r10), v38.o(j5), r10, r10);
                        final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                        if (j4 != 0) {
                            jheVar.g(fj6.M0(2131742427, r10), gj3.k(i2, j4), r10, r10);
                            if (tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                str4 = null;
                                c2 = 0;
                            } else {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
                                dc7.b(spannableStringBuilder, tL_textWithEntities2.entities, false, false, false, false, 0);
                                str4 = null;
                                c2 = 0;
                                jheVar.g(fj6.M0(2131748209, null), oz3.m(spannableStringBuilder, null, false, null, 0), null, null);
                            }
                        } else {
                            ?? r12 = r10;
                            c2 = 0;
                            jheVar.g(fj6.M0(2131749393, r12), str5, r12, r12);
                            str4 = r12;
                        }
                        v38.b(u28Var, tL_starGiftUnique2);
                        Object[] objArr2 = new Object[1];
                        objArr2[c2] = str3;
                        u28Var.b1(fj6.a0(str4, str4, 2131749285, objArr2));
                        Object[] objArr3 = new Object[1];
                        objArr3[c2] = str2;
                        u28Var.Z0(fj6.a0(str4, str4, 2131749283, objArr3));
                        u28Var.o2 = 2131749475;
                        u28Var.a1(na5Var);
                        final g8c g8cVar = n1;
                        final boolean z2 = z;
                        final long j7 = j;
                        final u1b u1bVar2 = u1bVar;
                        final v1b v1bVar2 = v1bVar;
                        final w1b w1bVar2 = w1bVar;
                        u28Var.w2 = new ubf() { // from class: q38
                            @Override // ubf
                            public final void a(Object obj3) {
                                long j8 = j5;
                                u28 u28Var2 = u28Var;
                                TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                Context context3 = context2;
                                int i3 = i2;
                                long j9 = j7;
                                TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                                boolean z3 = z2;
                                v38.t(i3, tL_starGiftUnique3, g8cVar, tL_textWithEntities3, z3, j8, null, new e38(j8, (ubf) obj3, u28Var2, tL_starGiftUnique3, context3, i3, j9, tL_textWithEntities3, z3, uleVar2, u1bVar2, v41Var2, v1bVar2, w1bVar2, j4));
                            }
                        };
                        final long j8 = e;
                        u28Var.Y0(new ce2(i2, tL_starGiftUnique2, j4, j8, v1bVar2, str5, (byte) 6), new wq2(i2, tL_starGiftUnique2, str5, w1bVar2, (byte) 4), new ubf() { // from class: s38
                            @Override // ubf
                            public final void a(Object obj3) {
                                String str6 = (String) obj3;
                                boolean equals = "WALLET_SEND_UNCERTAIN".equals(str6);
                                int i3 = i2;
                                long j9 = j4;
                                if (equals) {
                                    TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                    v38.q(i3, tL_starGiftUnique3.slug, true);
                                    String str7 = tL_starGiftUnique3.slug;
                                    long j10 = j9 != 0 ? j9 : j8;
                                    ex7 f = ex7.f(i3);
                                    r38 r38Var = new r38(new ax7[]{r5}, f);
                                    t38 t38Var = new t38(str7, i3, j10, r38Var);
                                    f.a(t38Var, 1);
                                    nm.i3(r38Var, 600000L);
                                }
                                v38.y(context2, i3, uleVar2, u28Var.i(), str6, j9);
                            }
                        });
                        u28Var.show();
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
        ss ssVar = mk7.w1(i).r4;
        return ssVar.y.f && ssVar.D0.f && tL_starGiftUnique.getResellAmount(vk.a).a() > 0;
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
        return zt6.m(starGift.num, ',', sb);
    }

    public static String k(long j) {
        return fj6.a0(null, null, 2131749483, uk.j(j, vk.b).d());
    }

    public static SpannableStringBuilder l(long j) {
        return l9b.j1(true, "⭐️ ".concat(uk.j(j, vk.b).d()), 0.8f, null);
    }

    public static SpannableStringBuilder m(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l(j));
        spannableStringBuilder.setSpan(new StrikethroughSpan(), TextUtils.indexOf((CharSequence) spannableStringBuilder, ' ') + 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static String n(long j) {
        return fj6.a0(null, null, 2131749483, c.u(j, false));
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

    public static void s(final Context context, final int i, TLMethod tLMethod, final Boolean bool, final ule uleVar, final ubf ubfVar, final v41 v41Var, final nbf nbfVar, final y22 y22Var) {
        ubfVar.a(Boolean.TRUE);
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new lc((byte) 0), new nbf() { // from class: m38
            @Override // nbf
            public final void a(Object obj, Object obj2) {
                String str;
                pid pidVar = (pid) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ubf.this.a(Boolean.FALSE);
                boolean z = pidVar instanceof qid;
                Context context2 = context;
                int i2 = i;
                ule uleVar2 = uleVar;
                v41 v41Var2 = v41Var;
                na5 na5Var = null;
                try {
                    if (z) {
                        qid qidVar = (qid) pidVar;
                        ArrayList<oid> arrayList = qidVar.messages;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            na5 b2 = na5.b(qidVar.messages);
                            ArrayList<oid> arrayList2 = qidVar.gasless_messages;
                            if (arrayList2 != null && !arrayList2.isEmpty()) {
                                na5 b3 = na5.b(qidVar.gasless_messages);
                                List list = b3.g;
                                if (list == null) {
                                    list = Collections.singletonList(b3);
                                }
                                Iterator it = list.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        na5Var = b3;
                                        break;
                                    } else if (((na5) it.next()).e != 3) {
                                        break;
                                    }
                                }
                                b2.f = na5Var;
                            }
                            na5Var = b2;
                        }
                    } else if (pidVar instanceof rid) {
                        rid ridVar = (rid) pidVar;
                        if (!TextUtils.isEmpty(ridVar.nft_address)) {
                            na5Var = new na5(ridVar.nft_address, ridVar.amount, ridVar.payload, null, 3);
                        }
                    }
                    if (na5Var == null) {
                        y22 y22Var2 = y22Var;
                        if (y22Var2 == null || tL_error == null || (str = tL_error.text) == null || !((Boolean) y22Var2.a(str)).booleanValue()) {
                            v38.w(context2, i2, uleVar2, v41Var2, tL_error, bool);
                            return;
                        }
                        return;
                    }
                    List list2 = na5Var.g;
                    if (list2 == null) {
                        list2 = Collections.singletonList(na5Var);
                    }
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (((na5) it2.next()).e != 3) {
                            v38.v(context2, i2, uleVar2, v41Var2, "WALLET_UNSUPPORTED_SEND_MODE", Boolean.valueOf(z));
                            return;
                        }
                    }
                    nbfVar.a(na5Var, Boolean.valueOf(z));
                } catch (Exception e) {
                    ug4.g(e, true);
                    v38.v(context2, i2, uleVar2, v41Var2, "WALLET_UNSUPPORTED_SEND_MODE", Boolean.valueOf(z));
                }
            }
        });
    }

    public static void t(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, g8c g8cVar, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, long j, u1b u1bVar, nbf nbfVar) {
        n7e n7eVar = new n7e();
        n7eVar.slug = tL_starGiftUnique.slug;
        n7eVar.expected_amount = j;
        n7eVar.peer = g8cVar;
        n7eVar.message = tL_textWithEntities;
        n7eVar.show_name = z;
        if (u1bVar != null) {
            u1bVar.a(Boolean.TRUE);
        }
        ConnectionsManager.getInstance(i).sendRequestTyped(n7eVar, new lc((byte) 0), new p((Object) u1bVar, (Object) nbfVar, (Object) tL_starGiftUnique, (byte) 25), 2);
    }

    public static void u(Context context, ule uleVar, String str, Boolean bool) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context);
        String M0 = fj6.M0(bool == null ? R.string.AppName : bool.booleanValue() ? 2131749490 : 2131749491, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = str;
        h50.v(null, 2131747363, alertDialog$Builder, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x0296 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void v(Context context, int i, ule uleVar, v41 v41Var, String str, Boolean bool) {
        byte b2;
        boolean z;
        String M0;
        str.getClass();
        b2 = 12;
        z = true;
        switch (str) {
            case "STARGIFT_ONCHAIN_OFFER_INTENT_CONFLICT":
                M0 = fj6.M0(2131749459, null);
                if (!z && v41Var != null) {
                    v41Var.t(M0, uleVar).j();
                    break;
                } else {
                    u(context, uleVar, M0, bool);
                    break;
                }
            case "STARGIFT_ONCHAIN_OFFER_ALREADY_ACTIVE":
                M0 = fj6.M0(2131749461, null);
                if (!z) {
                }
                u(context, uleVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_ITEM_NOT_FOUND":
            case "STARGIFT_ONCHAIN_NOT_FOR_SALE":
                M0 = fj6.M0(f(bool, 2131749512, 2131749511, 2131749511), null);
                if (!z) {
                }
                u(context, uleVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SALE_ACTIVE":
                M0 = fj6.M0(f(bool, 2131749501, 2131749500, 2131749500), null);
                if (!z) {
                }
                u(context, uleVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_PRICE_INVALID":
                ss ssVar = mk7.w1(i).r4;
                long f = ssVar.q.f();
                long f2 = ssVar.r.f();
                M0 = (f <= 0 || f2 <= f) ? fj6.M0(2131749503, null) : fj6.a0(null, null, 2131749502, n(f), n(f2));
                z = false;
                if (!z) {
                }
                u(context, uleVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SALE_INACTIVE":
                M0 = fj6.M0(f(bool, 2131749497, 2131749496, 2131749496), null);
                if (!z) {
                }
                u(context, uleVar, M0, bool);
                break;
            case "WALLET_UNLOCK_FAILED":
            case "LOCAL_STORAGE_ERROR":
                M0 = fj6.M0(2131742531, null);
                if (!z) {
                }
                u(context, uleVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SALE_DISABLED":
                M0 = fj6.M0(f(bool, 2131749499, 2131749498, 2131749498), null);
                z = false;
                if (!z) {
                }
                u(context, uleVar, M0, bool);
                break;
            case "WALLET_SEND_UNCERTAIN":
                M0 = fj6.M0(2131749492, null);
                z = false;
                if (!z) {
                }
                u(context, uleVar, M0, bool);
                break;
            case "WALLET_CREATING":
                M0 = fj6.M0(2131749487, null);
                if (!z) {
                }
                u(context, uleVar, M0, bool);
                break;
            case "WALLET_SEND_FAILED":
            case "WALLET_TRANSFER_SEND_FAILED":
                M0 = fj6.M0(2131749493, null);
                z = false;
                if (!z) {
                }
                u(context, uleVar, M0, bool);
                break;
            case "TRANSACTION_CREATION_FAILED":
                M0 = fj6.M0(2131749489, null);
                if (!z) {
                }
                u(context, uleVar, M0, bool);
                break;
            case "PEER_INVALID":
                M0 = fj6.M0(f(bool, 2131749514, 2131749513, 2131749513), null);
                z = false;
                if (!z) {
                }
                u(context, uleVar, M0, bool);
                break;
            case "WALLET_UNSUPPORTED_SEND_MODE":
                M0 = fj6.M0(2131749488, null);
                z = false;
                if (!z) {
                }
                u(context, uleVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_NOT_OWNER":
                M0 = fj6.M0(f(bool, 2131749508, 2131749507, 2131749508), null);
                z = false;
                if (!z) {
                }
                u(context, uleVar, M0, bool);
                break;
            case "PASSCODE_FAILED":
            case "WALLET_SEND_CANCELLED":
                break;
            case "STARGIFT_ONCHAIN_NOT_MINTED":
                M0 = fj6.M0(f(bool, 2131749510, 2131749509, 2131749509), null);
                z = false;
                if (!z) {
                }
                u(context, uleVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_OFFER_NOT_ACTIVE":
                M0 = fj6.M0(2131749506, null);
                if (!z) {
                }
                u(context, uleVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SELF_PURCHASE":
                M0 = fj6.M0(f(bool, 2131749495, 2131749494, 2131749494), null);
                z = false;
                if (!z) {
                }
                u(context, uleVar, M0, bool);
                break;
            case "WALLET_UNAVAILABLE":
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context);
                String M02 = fj6.M0(2131749370, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M02;
                zeVar.X = fj6.M0(f(bool, 2131749486, 2131749485, 2131749485), null);
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                alertDialog$Builder.j(fj6.M0(2131749405, null), new dn7(b2));
                alertDialog$Builder.o();
                break;
            case "STARGIFT_ONCHAIN_PRICE_CHANGED":
                M0 = fj6.M0(f(bool, 2131749505, 2131749504, 2131749504), null);
                z = false;
                if (!z) {
                }
                u(context, uleVar, M0, bool);
                break;
            default:
                if (v41Var == null) {
                    v41.c0(str);
                    break;
                } else {
                    v41Var.f0(str, false);
                    break;
                }
        }
    }

    public static void w(Context context, int i, ule uleVar, v41 v41Var, TLRPC.TL_error tL_error, Boolean bool) {
        String str;
        if (tL_error == null || (str = tL_error.text) == null) {
            str = "NULL_ERROR";
        }
        v(context, i, uleVar, v41Var, str, bool);
    }

    public static void x(TL_stars.StarGift starGift, String str, m1b m1bVar) {
        nm.h3(new s28((Object) m1bVar, (Object) starGift, (Object) str, (byte) 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void y(Context context, int i, ule uleVar, v41 v41Var, Object obj, long j) {
        String str;
        String str2;
        if (obj instanceof TLRPC.TL_error) {
            str2 = ((TLRPC.TL_error) obj).text;
        } else {
            if (!(obj instanceof String)) {
                str = null;
                if (str != null) {
                    v(context, i, uleVar, v41Var, "NULL_ERROR", null);
                    return;
                }
                switch (str) {
                    case "USER_DISALLOWED_STARGIFTS":
                        u(context, uleVar, fj6.a0(null, null, 2131749291, j != 0 ? gj3.r(i, j) : ""), null);
                        break;
                    case "STARGIFT_NOT_FOUND":
                    case "STARGIFT_RESELL_NOT_ALLOWED":
                        if (v41Var == null) {
                            u(context, uleVar, fj6.M0(2131749290, null), null);
                            break;
                        } else {
                            mob.w(null, 2131749290, v41Var, uleVar);
                            break;
                        }
                    case "STARGIFT_ONCHAIN_SALE_DISABLED":
                        u(context, uleVar, fj6.M0(2131749292, null), null);
                        break;
                    case "PEER_INVALID":
                        u(context, uleVar, fj6.M0(2131749286, null), null);
                        break;
                    case "STARGIFT_ONCHAIN_PRICE_CHANGED":
                        u(context, uleVar, fj6.M0(2131749287, null), null);
                        break;
                    case "STARGIFT_MESSAGE_INVALID":
                        u(context, uleVar, fj6.M0(2131749288, null), null);
                        break;
                    default:
                        v(context, i, uleVar, v41Var, str, null);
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

    public static void z(int i, String str, boolean z, wq2 wq2Var) {
        if (!TextUtils.isEmpty(str)) {
            nm.i3(new x31(i, 0, wq2Var, str, z), c[0]);
        } else if (wq2Var != null) {
            wq2Var.a(Boolean.FALSE);
        }
    }
}
