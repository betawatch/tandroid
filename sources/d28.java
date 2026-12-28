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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class d28 {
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

    public static void a(c18 c18Var, String str, fpc fpcVar) {
        if (fpcVar == null) {
            return;
        }
        Integer[] numArr = new Integer[1];
        String y1 = c3b.y1(fpcVar.rarity, numArr);
        nee neeVar = c18Var.X1;
        String str2 = fpcVar.name;
        if (TextUtils.isEmpty(y1)) {
            y1 = null;
        }
        neeVar.f(str, str2, y1, null, numArr[0]);
    }

    public static void b(c18 c18Var, TL_stars.StarGift starGift) {
        tpc tpcVar = (tpc) o5b.i(starGift.attributes, tpc.class);
        xpc xpcVar = (xpc) o5b.i(starGift.attributes, xpc.class);
        rpc rpcVar = (rpc) o5b.i(starGift.attributes, rpc.class);
        a(c18Var, ki6.M0(2131750267, null), tpcVar);
        a(c18Var, ki6.M0(2131750260, null), xpcVar);
        a(c18Var, ki6.M0(2131750268, null), rpcVar);
    }

    public static void c(c18 c18Var, long j, int i, wie wieVar) {
        nee neeVar = c18Var.X1;
        if (i < 0) {
            return;
        }
        if (i > 0) {
            neeVar.g(ki6.M0(2131749436, null), TextUtils.concat(l(r(i, j)), " ", s61.b(i(i), null, wieVar, null)), null, null);
        }
        neeVar.g(ki6.M0(2131749393, null), l(j - r(i, j)), null, null);
    }

    public static void d(final Context context, final int i, final TL_stars.TL_starGiftUnique tL_starGiftUnique, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final wie wieVar, final d8f d8fVar, final u41 u41Var, final Runnable runnable, final Runnable runnable2, final qy8 qy8Var, final sza szaVar) {
        if (tL_starGiftUnique == null || TextUtils.isEmpty(tL_starGiftUnique.slug)) {
            return;
        }
        final long e = b6f.h(i).e();
        long j2 = (j == 0 || j == e) ? 0L : j;
        p5c n1 = j2 != 0 ? gj7.w1(i).n1(j2) : null;
        if (j2 == 0 || n1 != null) {
            final c F = c.F(i);
            if (F.e == null) {
                d8fVar.a(Boolean.TRUE);
                Runnable runnable3 = new Runnable() { // from class: c28
                    @Override // java.lang.Runnable
                    public final void run() {
                        Boolean bool = Boolean.FALSE;
                        d8f d8fVar2 = d8f.this;
                        d8fVar2.a(bool);
                        a2d a2dVar = F.e;
                        u41 u41Var2 = u41Var;
                        if (a2dVar != null) {
                            d28.d(context, i, tL_starGiftUnique, j, tL_textWithEntities, z, wieVar, d8fVar2, u41Var2, runnable, runnable2, qy8Var, szaVar);
                        } else if (u41Var2 != null) {
                            u41Var2.Z(null).j();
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
            p5c p5cVar = n1;
            long C = F.C();
            if (C < j3 && k95.c(i)) {
                d8fVar.a(Boolean.TRUE);
                m18 m18Var = new m18(d8fVar, C, j3, context, i, wieVar, tL_starGiftUnique, j, tL_textWithEntities, z, u41Var, runnable, runnable2, qy8Var, szaVar);
                boolean z2 = y21.a;
                iz4 iz4Var = new iz4((Object) m18Var, (byte) 4);
                i6e i6eVar = new i6e();
                i6eVar.ton = true;
                i6eVar.peer = new y5c();
                ConnectionsManager.getInstance(i).sendRequest(i6eVar, new b95(iz4Var, (byte) 0));
                return;
            }
            if (c18.U0(context, i, wieVar, j3, 2131749475)) {
                q4e q4eVar = new q4e();
                q4eVar.slug = tL_starGiftUnique.slug;
                q4eVar.expected_amount = j3;
                q4eVar.peer = p5cVar;
                q4eVar.message = tL_textWithEntities;
                q4eVar.show_name = z;
                final String j4 = j(tL_starGiftUnique);
                final long j5 = j2;
                final n18 n18Var = new n18(context, i, tL_starGiftUnique, j3, wieVar, d8fVar, u41Var, j, tL_textWithEntities, z, runnable, runnable2, qy8Var, szaVar);
                s(context, i, q4eVar, Boolean.valueOf(tL_starGiftUnique.fixed_sale), wieVar, d8fVar, u41Var, new w7f() { // from class: o18
                    @Override // w7f
                    public final void a(Object obj, Object obj2) {
                        String str;
                        ma5 ma5Var = (ma5) obj;
                        Boolean bool = (Boolean) obj2;
                        boolean booleanValue = bool.booleanValue();
                        long j6 = j3;
                        if (!booleanValue && ma5Var.b != j6) {
                            n18Var.run();
                            return;
                        }
                        ma5Var.h = new TL_wallet.walletOnchainGiftActionBuy();
                        long j7 = ma5Var.b;
                        final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                        ma5Var.i = tL_starGiftUnique2;
                        Context context2 = context;
                        final int i2 = i;
                        wie wieVar2 = wieVar;
                        c18 c18Var = new c18(context2, i2, tL_starGiftUnique2, wieVar2);
                        String M0 = ki6.M0(2131749523, null);
                        int i3 = bool.booleanValue() ? 2131749524 : 2131749525;
                        String a0 = ki6.a0(null, null, 2131749483, uk.j(j6, vk.b).d());
                        final String str2 = j4;
                        c18Var.c1(nm.X2(ki6.a0(null, null, i3, str2, a0)), M0);
                        String M02 = ki6.M0(2131749396, null);
                        SpannableStringBuilder o = d28.o(j6);
                        nee neeVar = c18Var.X1;
                        neeVar.g(M02, o, null, null);
                        if (j7 > j6) {
                            neeVar.g(ki6.M0(2131749401, null), d28.l(j7 - j6), null, null);
                        }
                        final long j8 = j5;
                        if (j8 != 0) {
                            neeVar.g(ki6.M0(2131742462, null), fj3.k(i2, j8), null, null);
                            TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                            if (tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                str = null;
                            } else {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
                                xa7.b(spannableStringBuilder, tL_textWithEntities2.entities, false, false, false, false, 0);
                                str = null;
                                neeVar.g(ki6.M0(2131748242, null), nz3.m(spannableStringBuilder, null, false, null, 0), null, null);
                            }
                        } else {
                            str = null;
                            neeVar.g(ki6.M0(2131749393, null), str2, null, null);
                        }
                        d28.b(c18Var, tL_starGiftUnique2);
                        c18Var.Z0(ki6.M0(2131749526, str));
                        c18Var.o2 = 2131749475;
                        c18Var.a1(ma5Var);
                        Runnable runnable4 = runnable;
                        final sza szaVar2 = szaVar;
                        tf tfVar = new tf(runnable4, tL_starGiftUnique2, j8, str2, i2, szaVar2);
                        final qy8 qy8Var2 = qy8Var;
                        final Runnable runnable5 = runnable2;
                        final long j9 = e;
                        c18Var.Y0(tfVar, new d8f() { // from class: p18
                            @Override // d8f
                            public final void a(Object obj3) {
                                boolean booleanValue2 = ((Boolean) obj3).booleanValue();
                                TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                String str3 = str2;
                                sza szaVar3 = szaVar2;
                                if (!booleanValue2) {
                                    qy8 qy8Var3 = qy8.this;
                                    if (qy8Var3 != null) {
                                        qy8Var3.run();
                                    }
                                    d28.x(tL_starGiftUnique3, ki6.a0(null, null, 2131749484, str3), szaVar3);
                                    return;
                                }
                                runnable5.run();
                                int i4 = i2;
                                o5b.v(i4, false).O(tL_starGiftUnique3.slug);
                                long j10 = j8;
                                if (j10 != 0) {
                                    o5b.v(i4, false).M(j10);
                                    d28.x(tL_starGiftUnique3, ki6.a0(null, null, 2131749527, str3, fj3.r(i4, j10)), szaVar3);
                                    return;
                                }
                                o5b.v(i4, false).M(j9);
                                c F2 = c.F(i4);
                                String str4 = tL_starGiftUnique3.gift_address;
                                l95 l95Var = F2.C;
                                nm.r(l95Var);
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
                                    nm.i3(l95Var, jArr[i5]);
                                }
                                d28.x(tL_starGiftUnique3, ki6.a0(null, null, 2131749528, str3), szaVar3);
                            }
                        }, new q18(context2, i2, wieVar2, c18Var, bool, (byte) 0));
                        c18Var.show();
                    }
                }, new x22(n18Var, (byte) 6));
            }
        }
    }

    public static void e(final Context context, final int i, final TL_stars.TL_starGiftUnique tL_starGiftUnique, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final wie wieVar, final yza yzaVar, final u41 u41Var, final zza zzaVar, final a0b a0bVar) {
        if (TextUtils.isEmpty(tL_starGiftUnique.slug) || j < 0) {
            return;
        }
        final long e = b6f.h(i).e();
        final long j2 = (j == 0 || j == e) ? 0L : j;
        final p5c n1 = j2 != 0 ? gj7.w1(i).n1(j2) : null;
        if (j2 == 0 || n1 != null) {
            String str = tL_starGiftUnique.slug;
            HashMap hashMap = a;
            Long l = (Long) hashMap.get(i + "_" + str);
            if (l != null) {
                if (SystemClock.elapsedRealtime() - l.longValue() <= 600000) {
                    u(context, wieVar, ki6.M0(2131749289, null), null);
                    return;
                }
                hashMap.remove(i + "_" + str);
            }
            final long a2 = tL_starGiftUnique.getResellAmount(vk.a).a();
            final String j3 = j(tL_starGiftUnique);
            t(i, tL_starGiftUnique, n1, tL_textWithEntities, z, 0L, yzaVar, new w7f() { // from class: w18
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r10v16 */
                /* JADX WARN: Type inference failed for: r10v4 */
                /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.String, mee[], r61[], so2[]] */
                /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.String, mee[], r61[]] */
                @Override // w7f
                public final void a(Object obj, Object obj2) {
                    String str2;
                    String str3;
                    ?? r10;
                    String a0;
                    char c2;
                    String str4;
                    ma5 ma5Var = (ma5) obj;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                    final Context context2 = context;
                    final int i2 = i;
                    final wie wieVar2 = wieVar;
                    final u41 u41Var2 = u41Var;
                    final long j4 = j2;
                    if (ma5Var == null) {
                        d28.y(context2, i2, wieVar2, u41Var2, tL_error, j4);
                        return;
                    }
                    if (c18.U0(context2, i2, wieVar2, ma5Var.b, 2131749475)) {
                        final long j5 = ma5Var.b;
                        final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                        final c18 c18Var = new c18(context2, i2, tL_starGiftUnique2, wieVar2);
                        long j6 = a2;
                        String H = ki6.H(',', "Stars", (int) j6);
                        String a02 = ki6.a0(null, null, 2131749483, uk.j(j5, vk.b).d());
                        String M0 = ki6.M0(2131749293, null);
                        String str5 = j3;
                        if (j4 != 0) {
                            Object[] objArr = {str5, H, a02, fj3.r(i2, j4)};
                            str2 = a02;
                            str3 = H;
                            r10 = 0;
                            a0 = ki6.a0(null, null, 2131749294, objArr);
                        } else {
                            str2 = a02;
                            str3 = H;
                            r10 = 0;
                            a0 = ki6.a0(null, null, 2131749295, str5, str3, str2);
                        }
                        c18Var.c1(nm.X2(a0), M0);
                        String M02 = ki6.M0(2131749396, r10);
                        SpannableStringBuilder j1 = s7b.j1(false, "⭐️ ".concat(ki6.E(j6, ',')), 0.8f, r10);
                        nee neeVar = c18Var.X1;
                        neeVar.g(M02, j1, r10, r10);
                        neeVar.g(ki6.M0(2131749282, r10), d28.o(j5), r10, r10);
                        final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                        if (j4 != 0) {
                            neeVar.g(ki6.M0(2131742462, r10), fj3.k(i2, j4), r10, r10);
                            if (tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                str4 = null;
                                c2 = 0;
                            } else {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
                                xa7.b(spannableStringBuilder, tL_textWithEntities2.entities, false, false, false, false, 0);
                                str4 = null;
                                c2 = 0;
                                neeVar.g(ki6.M0(2131748242, null), nz3.m(spannableStringBuilder, null, false, null, 0), null, null);
                            }
                        } else {
                            ?? r12 = r10;
                            c2 = 0;
                            neeVar.g(ki6.M0(2131749393, r12), str5, r12, r12);
                            str4 = r12;
                        }
                        d28.b(c18Var, tL_starGiftUnique2);
                        Object[] objArr2 = new Object[1];
                        objArr2[c2] = str3;
                        c18Var.b1(ki6.a0(str4, str4, 2131749285, objArr2));
                        Object[] objArr3 = new Object[1];
                        objArr3[c2] = str2;
                        c18Var.Z0(ki6.a0(str4, str4, 2131749283, objArr3));
                        c18Var.o2 = 2131749475;
                        c18Var.a1(ma5Var);
                        final p5c p5cVar = n1;
                        final boolean z2 = z;
                        final long j7 = j;
                        final yza yzaVar2 = yzaVar;
                        final zza zzaVar2 = zzaVar;
                        final a0b a0bVar2 = a0bVar;
                        c18Var.w2 = new d8f() { // from class: y18
                            @Override // d8f
                            public final void a(Object obj3) {
                                long j8 = j5;
                                c18 c18Var2 = c18Var;
                                TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                Context context3 = context2;
                                int i3 = i2;
                                long j9 = j7;
                                TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                                boolean z3 = z2;
                                d28.t(i3, tL_starGiftUnique3, p5cVar, tL_textWithEntities3, z3, j8, null, new m18(j8, (d8f) obj3, c18Var2, tL_starGiftUnique3, context3, i3, j9, tL_textWithEntities3, z3, wieVar2, yzaVar2, u41Var2, zzaVar2, a0bVar2, j4));
                            }
                        };
                        final long j8 = e;
                        c18Var.Y0(new be2(i2, tL_starGiftUnique2, j4, j8, zzaVar2, str5, (byte) 6), new vq2(i2, tL_starGiftUnique2, str5, a0bVar2, (byte) 4), new d8f() { // from class: a28
                            @Override // d8f
                            public final void a(Object obj3) {
                                String str6 = (String) obj3;
                                boolean equals = "WALLET_SEND_UNCERTAIN".equals(str6);
                                int i3 = i2;
                                long j9 = j4;
                                if (equals) {
                                    TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                    d28.q(i3, tL_starGiftUnique3.slug, true);
                                    String str7 = tL_starGiftUnique3.slug;
                                    long j10 = j9 != 0 ? j9 : j8;
                                    yv7 f = yv7.f(i3);
                                    z18 z18Var = new z18(new uv7[]{r5}, f);
                                    b28 b28Var = new b28(str7, i3, j10, z18Var);
                                    f.a(b28Var, 1);
                                    nm.i3(z18Var, 600000L);
                                }
                                d28.y(context2, i3, wieVar2, c18Var.i(), str6, j9);
                            }
                        });
                        c18Var.show();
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
        ss ssVar = gj7.w1(i).r4;
        return ssVar.y.f && ssVar.C0.f && tL_starGiftUnique.getResellAmount(vk.a).a() > 0;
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
        return ss6.m(starGift.num, ',', sb);
    }

    public static String k(long j) {
        return ki6.a0(null, null, 2131749483, uk.j(j, vk.b).d());
    }

    public static SpannableStringBuilder l(long j) {
        return s7b.j1(true, "⭐️ ".concat(uk.j(j, vk.b).d()), 0.8f, null);
    }

    public static SpannableStringBuilder m(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l(j));
        spannableStringBuilder.setSpan(new StrikethroughSpan(), TextUtils.indexOf((CharSequence) spannableStringBuilder, ' ') + 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static String n(long j) {
        return ki6.a0(null, null, 2131749483, c.u(j, false));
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

    public static void s(final Context context, final int i, TLMethod tLMethod, final Boolean bool, final wie wieVar, final d8f d8fVar, final u41 u41Var, final w7f w7fVar, final x22 x22Var) {
        d8fVar.a(Boolean.TRUE);
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new lc((byte) 0), new w7f() { // from class: u18
            @Override // w7f
            public final void a(Object obj, Object obj2) {
                String str;
                vfd vfdVar = (vfd) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                d8f.this.a(Boolean.FALSE);
                boolean z = vfdVar instanceof wfd;
                Context context2 = context;
                int i2 = i;
                wie wieVar2 = wieVar;
                u41 u41Var2 = u41Var;
                ma5 ma5Var = null;
                try {
                    if (z) {
                        wfd wfdVar = (wfd) vfdVar;
                        ArrayList<ufd> arrayList = wfdVar.messages;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            ma5 b2 = ma5.b(wfdVar.messages);
                            ArrayList<ufd> arrayList2 = wfdVar.gasless_messages;
                            if (arrayList2 != null && !arrayList2.isEmpty()) {
                                ma5 b3 = ma5.b(wfdVar.gasless_messages);
                                List list = b3.g;
                                if (list == null) {
                                    list = Collections.singletonList(b3);
                                }
                                Iterator it = list.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        ma5Var = b3;
                                        break;
                                    } else if (((ma5) it.next()).e != 3) {
                                        break;
                                    }
                                }
                                b2.f = ma5Var;
                            }
                            ma5Var = b2;
                        }
                    } else if (vfdVar instanceof xfd) {
                        xfd xfdVar = (xfd) vfdVar;
                        if (!TextUtils.isEmpty(xfdVar.nft_address)) {
                            ma5Var = new ma5(xfdVar.nft_address, xfdVar.amount, xfdVar.payload, null, 3);
                        }
                    }
                    if (ma5Var == null) {
                        x22 x22Var2 = x22Var;
                        if (x22Var2 == null || tL_error == null || (str = tL_error.text) == null || !((Boolean) x22Var2.a(str)).booleanValue()) {
                            d28.w(context2, i2, wieVar2, u41Var2, tL_error, bool);
                            return;
                        }
                        return;
                    }
                    List list2 = ma5Var.g;
                    if (list2 == null) {
                        list2 = Collections.singletonList(ma5Var);
                    }
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (((ma5) it2.next()).e != 3) {
                            d28.v(context2, i2, wieVar2, u41Var2, "WALLET_UNSUPPORTED_SEND_MODE", Boolean.valueOf(z));
                            return;
                        }
                    }
                    w7fVar.a(ma5Var, Boolean.valueOf(z));
                } catch (Exception e) {
                    tg4.g(e, true);
                    d28.v(context2, i2, wieVar2, u41Var2, "WALLET_UNSUPPORTED_SEND_MODE", Boolean.valueOf(z));
                }
            }
        });
    }

    public static void t(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, p5c p5cVar, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, long j, yza yzaVar, w7f w7fVar) {
        q4e q4eVar = new q4e();
        q4eVar.slug = tL_starGiftUnique.slug;
        q4eVar.expected_amount = j;
        q4eVar.peer = p5cVar;
        q4eVar.message = tL_textWithEntities;
        q4eVar.show_name = z;
        if (yzaVar != null) {
            yzaVar.a(Boolean.TRUE);
        }
        ConnectionsManager.getInstance(i).sendRequestTyped(q4eVar, new lc((byte) 0), new p((Object) yzaVar, (Object) w7fVar, (Object) tL_starGiftUnique, (byte) 25), 2);
    }

    public static void u(Context context, wie wieVar, String str, Boolean bool) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar, context);
        String M0 = ki6.M0(bool == null ? R.string.AppName : bool.booleanValue() ? 2131749490 : 2131749491, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = str;
        h50.v(null, 2131747396, alertDialog$Builder, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x0296 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void v(Context context, int i, wie wieVar, u41 u41Var, String str, Boolean bool) {
        byte b2;
        boolean z;
        String M0;
        str.getClass();
        b2 = 13;
        z = true;
        switch (str) {
            case "STARGIFT_ONCHAIN_OFFER_INTENT_CONFLICT":
                M0 = ki6.M0(2131749459, null);
                if (!z && u41Var != null) {
                    u41Var.t(M0, wieVar).j();
                    break;
                } else {
                    u(context, wieVar, M0, bool);
                    break;
                }
            case "STARGIFT_ONCHAIN_OFFER_ALREADY_ACTIVE":
                M0 = ki6.M0(2131749461, null);
                if (!z) {
                }
                u(context, wieVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_ITEM_NOT_FOUND":
            case "STARGIFT_ONCHAIN_NOT_FOR_SALE":
                M0 = ki6.M0(f(bool, 2131749512, 2131749511, 2131749511), null);
                if (!z) {
                }
                u(context, wieVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SALE_ACTIVE":
                M0 = ki6.M0(f(bool, 2131749501, 2131749500, 2131749500), null);
                if (!z) {
                }
                u(context, wieVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_PRICE_INVALID":
                ss ssVar = gj7.w1(i).r4;
                long f = ssVar.q.f();
                long f2 = ssVar.r.f();
                M0 = (f <= 0 || f2 <= f) ? ki6.M0(2131749503, null) : ki6.a0(null, null, 2131749502, n(f), n(f2));
                z = false;
                if (!z) {
                }
                u(context, wieVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SALE_INACTIVE":
                M0 = ki6.M0(f(bool, 2131749497, 2131749496, 2131749496), null);
                if (!z) {
                }
                u(context, wieVar, M0, bool);
                break;
            case "WALLET_UNLOCK_FAILED":
            case "LOCAL_STORAGE_ERROR":
                M0 = ki6.M0(2131742566, null);
                if (!z) {
                }
                u(context, wieVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SALE_DISABLED":
                M0 = ki6.M0(f(bool, 2131749499, 2131749498, 2131749498), null);
                z = false;
                if (!z) {
                }
                u(context, wieVar, M0, bool);
                break;
            case "WALLET_SEND_UNCERTAIN":
                M0 = ki6.M0(2131749492, null);
                z = false;
                if (!z) {
                }
                u(context, wieVar, M0, bool);
                break;
            case "WALLET_CREATING":
                M0 = ki6.M0(2131749487, null);
                if (!z) {
                }
                u(context, wieVar, M0, bool);
                break;
            case "WALLET_SEND_FAILED":
            case "WALLET_TRANSFER_SEND_FAILED":
                M0 = ki6.M0(2131749493, null);
                z = false;
                if (!z) {
                }
                u(context, wieVar, M0, bool);
                break;
            case "TRANSACTION_CREATION_FAILED":
                M0 = ki6.M0(2131749489, null);
                if (!z) {
                }
                u(context, wieVar, M0, bool);
                break;
            case "PEER_INVALID":
                M0 = ki6.M0(f(bool, 2131749514, 2131749513, 2131749513), null);
                z = false;
                if (!z) {
                }
                u(context, wieVar, M0, bool);
                break;
            case "WALLET_UNSUPPORTED_SEND_MODE":
                M0 = ki6.M0(2131749488, null);
                z = false;
                if (!z) {
                }
                u(context, wieVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_NOT_OWNER":
                M0 = ki6.M0(f(bool, 2131749508, 2131749507, 2131749508), null);
                z = false;
                if (!z) {
                }
                u(context, wieVar, M0, bool);
                break;
            case "PASSCODE_FAILED":
            case "WALLET_SEND_CANCELLED":
                break;
            case "STARGIFT_ONCHAIN_NOT_MINTED":
                M0 = ki6.M0(f(bool, 2131749510, 2131749509, 2131749509), null);
                z = false;
                if (!z) {
                }
                u(context, wieVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_OFFER_NOT_ACTIVE":
                M0 = ki6.M0(2131749506, null);
                if (!z) {
                }
                u(context, wieVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SELF_PURCHASE":
                M0 = ki6.M0(f(bool, 2131749495, 2131749494, 2131749494), null);
                z = false;
                if (!z) {
                }
                u(context, wieVar, M0, bool);
                break;
            case "WALLET_UNAVAILABLE":
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar, context);
                String M02 = ki6.M0(2131749370, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M02;
                zeVar.X = ki6.M0(f(bool, 2131749486, 2131749485, 2131749485), null);
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                alertDialog$Builder.j(ki6.M0(2131749405, null), new yl7(b2));
                alertDialog$Builder.o();
                break;
            case "STARGIFT_ONCHAIN_PRICE_CHANGED":
                M0 = ki6.M0(f(bool, 2131749505, 2131749504, 2131749504), null);
                z = false;
                if (!z) {
                }
                u(context, wieVar, M0, bool);
                break;
            default:
                if (u41Var == null) {
                    u41.c0(str);
                    break;
                } else {
                    u41Var.f0(str, false);
                    break;
                }
        }
    }

    public static void w(Context context, int i, wie wieVar, u41 u41Var, TLRPC.TL_error tL_error, Boolean bool) {
        String str;
        if (tL_error == null || (str = tL_error.text) == null) {
            str = "NULL_ERROR";
        }
        v(context, i, wieVar, u41Var, str, bool);
    }

    public static void x(TL_stars.StarGift starGift, String str, sza szaVar) {
        nm.h3(new jg7(szaVar, starGift, str, (byte) 29));
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void y(Context context, int i, wie wieVar, u41 u41Var, Object obj, long j) {
        String str;
        String str2;
        if (obj instanceof TLRPC.TL_error) {
            str2 = ((TLRPC.TL_error) obj).text;
        } else {
            if (!(obj instanceof String)) {
                str = null;
                if (str != null) {
                    v(context, i, wieVar, u41Var, "NULL_ERROR", null);
                    return;
                }
                switch (str) {
                    case "USER_DISALLOWED_STARGIFTS":
                        u(context, wieVar, ki6.a0(null, null, 2131749291, j != 0 ? fj3.r(i, j) : ""), null);
                        break;
                    case "STARGIFT_NOT_FOUND":
                    case "STARGIFT_RESELL_NOT_ALLOWED":
                        if (u41Var == null) {
                            u(context, wieVar, ki6.M0(2131749290, null), null);
                            break;
                        } else {
                            emb.w(null, 2131749290, u41Var, wieVar);
                            break;
                        }
                    case "STARGIFT_ONCHAIN_SALE_DISABLED":
                        u(context, wieVar, ki6.M0(2131749292, null), null);
                        break;
                    case "PEER_INVALID":
                        u(context, wieVar, ki6.M0(2131749286, null), null);
                        break;
                    case "STARGIFT_ONCHAIN_PRICE_CHANGED":
                        u(context, wieVar, ki6.M0(2131749287, null), null);
                        break;
                    case "STARGIFT_MESSAGE_INVALID":
                        u(context, wieVar, ki6.M0(2131749288, null), null);
                        break;
                    default:
                        v(context, i, wieVar, u41Var, str, null);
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

    public static void z(int i, String str, boolean z, vq2 vq2Var) {
        if (!TextUtils.isEmpty(str)) {
            nm.i3(new w31(i, 0, vq2Var, str, z), c[0]);
        } else if (vq2Var != null) {
            vq2Var.a(Boolean.FALSE);
        }
    }
}
