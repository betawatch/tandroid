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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class mz7 {
    public static final HashMap a = new HashMap();
    public static final int[] b = {3000, 3000, 4000, 5000, 10000, 15000, 30000, 60000};
    public static final int[] c = {5000, 10000, 15000, 30000, 60000, 120000, 180000, 300000};

    public static String A(long j) {
        double f = wk.j(j, xk.b).f();
        if (f <= 0.0d) {
            return null;
        }
        wj0.h();
        return wj0.f("USD", 2, (long) (f * 100.0d), false);
    }

    public static boolean B(fwc fwcVar) {
        if (!(fwcVar instanceof nxc)) {
            return false;
        }
        nxc nxcVar = (nxc) fwcVar;
        return nxcVar.onchain_sale || nxcVar.fixed_sale;
    }

    public static void a(ly7 ly7Var, String str, hwc hwcVar) {
        if (hwcVar == null) {
            return;
        }
        Integer[] numArr = new Integer[1];
        String z1 = zxa.z1(hwcVar.rarity, numArr);
        mqe mqeVar = ly7Var.X1;
        String str2 = hwcVar.name;
        if (TextUtils.isEmpty(z1)) {
            z1 = null;
        }
        mqeVar.f(str, str2, z1, null, numArr[0]);
    }

    public static void b(ly7 ly7Var, fwc fwcVar) {
        vwc vwcVar = (vwc) l0b.i(fwcVar.attributes, vwc.class);
        zwc zwcVar = (zwc) l0b.i(fwcVar.attributes, zwc.class);
        twc twcVar = (twc) l0b.i(fwcVar.attributes, twc.class);
        a(ly7Var, rf6.M0(2131750267, null), vwcVar);
        a(ly7Var, rf6.M0(2131750260, null), zwcVar);
        a(ly7Var, rf6.M0(2131750268, null), twcVar);
    }

    public static void c(ly7 ly7Var, long j, int i, wue wueVar) {
        mqe mqeVar = ly7Var.X1;
        if (i < 0) {
            return;
        }
        if (i > 0) {
            mqeVar.g(rf6.M0(2131749436, null), TextUtils.concat(l(r(i, j)), " ", h61.b(i(i), null, wueVar, null)), null, null);
        }
        mqeVar.g(rf6.M0(2131749393, null), l(j - r(i, j)), null, null);
    }

    public static void d(final Context context, final int i, final nxc nxcVar, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final wue wueVar, final yjf yjfVar, final j41 j41Var, final Runnable runnable, final Runnable runnable2, final nv8 nv8Var, final yua yuaVar) {
        if (nxcVar == null || TextUtils.isEmpty(nxcVar.slug)) {
            return;
        }
        final long e = zhf.h(i).e();
        long j2 = (j == 0 || j == e) ? 0L : j;
        h4c n1 = j2 != 0 ? gg7.w1(i).n1(j2) : null;
        if (j2 == 0 || n1 != null) {
            final c F = c.F(i);
            if (F.e == null) {
                yjfVar.a(Boolean.TRUE);
                Runnable runnable3 = new Runnable() { // from class: lz7
                    @Override // java.lang.Runnable
                    public final void run() {
                        Boolean bool = Boolean.FALSE;
                        yjf yjfVar2 = yjf.this;
                        yjfVar2.a(bool);
                        acd acdVar = F.e;
                        j41 j41Var2 = j41Var;
                        if (acdVar != null) {
                            mz7.d(context, i, nxcVar, j, tL_textWithEntities, z, wueVar, yjfVar2, j41Var2, runnable, runnable2, nv8Var, yuaVar);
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
            final long j3 = roe.c(nxcVar, xk.b).b;
            h4c h4cVar = n1;
            long C = F.C();
            if (C < j3 && q65.c(i)) {
                yjfVar.a(Boolean.TRUE);
                vy7 vy7Var = new vy7(yjfVar, C, j3, context, i, wueVar, nxcVar, j, tL_textWithEntities, z, j41Var, runnable, runnable2, nv8Var, yuaVar);
                boolean z2 = n21.a;
                tw4 tw4Var = new tw4((Object) vy7Var, (byte) 4);
                gie gieVar = new gie();
                gieVar.ton = true;
                gieVar.peer = new q4c();
                ConnectionsManager.getInstance(i).sendRequest(gieVar, new h65(tw4Var, (byte) 0));
                return;
            }
            if (ly7.U0(context, i, wueVar, j3, 2131749475)) {
                oge ogeVar = new oge();
                ogeVar.slug = nxcVar.slug;
                ogeVar.expected_amount = j3;
                ogeVar.peer = h4cVar;
                ogeVar.message = tL_textWithEntities;
                ogeVar.show_name = z;
                final String j4 = j(nxcVar);
                final long j5 = j2;
                final wy7 wy7Var = new wy7(context, i, nxcVar, j3, wueVar, yjfVar, j41Var, j, tL_textWithEntities, z, runnable, runnable2, nv8Var, yuaVar);
                s(context, i, ogeVar, Boolean.valueOf(nxcVar.fixed_sale), wueVar, yjfVar, j41Var, new rjf() { // from class: xy7
                    @Override // rjf
                    public final void a(Object obj, Object obj2) {
                        String str;
                        t75 t75Var = (t75) obj;
                        Boolean bool = (Boolean) obj2;
                        boolean booleanValue = bool.booleanValue();
                        long j6 = j3;
                        if (!booleanValue && t75Var.b != j6) {
                            wy7Var.run();
                            return;
                        }
                        t75Var.h = new qbd();
                        long j7 = t75Var.b;
                        final nxc nxcVar2 = nxcVar;
                        t75Var.i = nxcVar2;
                        Context context2 = context;
                        final int i2 = i;
                        wue wueVar2 = wueVar;
                        ly7 ly7Var = new ly7(context2, i2, nxcVar2, wueVar2);
                        String M0 = rf6.M0(2131749523, null);
                        int i3 = bool.booleanValue() ? 2131749524 : 2131749525;
                        String a0 = rf6.a0(null, null, 2131749483, wk.j(j6, xk.b).d());
                        final String str2 = j4;
                        ly7Var.c1(pm.X2(rf6.a0(null, null, i3, str2, a0)), M0);
                        String M02 = rf6.M0(2131749396, null);
                        SpannableStringBuilder o = mz7.o(j6);
                        mqe mqeVar = ly7Var.X1;
                        mqeVar.g(M02, o, null, null);
                        if (j7 > j6) {
                            mqeVar.g(rf6.M0(2131749401, null), mz7.l(j7 - j6), null, null);
                        }
                        final long j8 = j5;
                        if (j8 != 0) {
                            mqeVar.g(rf6.M0(2131742425, null), nth.k(i2, j8), null, null);
                            TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                            if (tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                str = null;
                            } else {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
                                z77.b(spannableStringBuilder, tL_textWithEntities2.entities, false, false, false, false, 0);
                                str = null;
                                mqeVar.g(rf6.M0(2131748209, null), wx3.m(spannableStringBuilder, null, false, null, 0), null, null);
                            }
                        } else {
                            str = null;
                            mqeVar.g(rf6.M0(2131749393, null), str2, null, null);
                        }
                        mz7.b(ly7Var, nxcVar2);
                        ly7Var.Z0(rf6.M0(2131749526, str));
                        ly7Var.o2 = 2131749475;
                        ly7Var.a1(t75Var);
                        Runnable runnable4 = runnable;
                        final yua yuaVar2 = yuaVar;
                        yi yiVar = new yi(runnable4, nxcVar2, j8, str2, i2, yuaVar2);
                        final nv8 nv8Var2 = nv8Var;
                        final Runnable runnable5 = runnable2;
                        final long j9 = e;
                        ly7Var.Y0(yiVar, new yjf() { // from class: yy7
                            @Override // yjf
                            public final void a(Object obj3) {
                                boolean booleanValue2 = ((Boolean) obj3).booleanValue();
                                nxc nxcVar3 = nxcVar2;
                                String str3 = str2;
                                yua yuaVar3 = yuaVar2;
                                if (!booleanValue2) {
                                    nv8 nv8Var3 = nv8.this;
                                    if (nv8Var3 != null) {
                                        nv8Var3.run();
                                    }
                                    mz7.x(nxcVar3, rf6.a0(null, null, 2131749484, str3), yuaVar3);
                                    return;
                                }
                                runnable5.run();
                                int i4 = i2;
                                l0b.v(i4, false).O(nxcVar3.slug);
                                long j10 = j8;
                                if (j10 != 0) {
                                    l0b.v(i4, false).M(j10);
                                    mz7.x(nxcVar3, rf6.a0(null, null, 2131749527, str3, nth.r(i4, j10)), yuaVar3);
                                    return;
                                }
                                l0b.v(i4, false).M(j9);
                                c F2 = c.F(i4);
                                String str4 = nxcVar3.gift_address;
                                r65 r65Var = F2.C;
                                pm.r(r65Var);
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
                                    pm.i3(r65Var, jArr[i5]);
                                }
                                mz7.x(nxcVar3, rf6.a0(null, null, 2131749528, str3), yuaVar3);
                            }
                        }, new zy7(context2, i2, wueVar2, ly7Var, bool, (byte) 0));
                        ly7Var.show();
                    }
                }, new u12(wy7Var, (byte) 6));
            }
        }
    }

    public static void e(final Context context, final int i, final nxc nxcVar, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final wue wueVar, final gva gvaVar, final j41 j41Var, final hva hvaVar, final iva ivaVar) {
        if (TextUtils.isEmpty(nxcVar.slug) || j < 0) {
            return;
        }
        final long e = zhf.h(i).e();
        final long j2 = (j == 0 || j == e) ? 0L : j;
        final h4c n1 = j2 != 0 ? gg7.w1(i).n1(j2) : null;
        if (j2 == 0 || n1 != null) {
            String str = nxcVar.slug;
            HashMap hashMap = a;
            Long l = (Long) hashMap.get(i + "_" + str);
            if (l != null) {
                if (SystemClock.elapsedRealtime() - l.longValue() <= 600000) {
                    u(context, wueVar, rf6.M0(2131749289, null), null);
                    return;
                }
                hashMap.remove(i + "_" + str);
            }
            final long a2 = roe.c(nxcVar, xk.a).a();
            final String j3 = j(nxcVar);
            t(i, nxcVar, n1, tL_textWithEntities, z, 0L, gvaVar, new rjf() { // from class: fz7
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r10v16 */
                /* JADX WARN: Type inference failed for: r10v4 */
                /* JADX WARN: Type inference failed for: r10v5, types: [fn2[], g61[], java.lang.String, lqe[]] */
                /* JADX WARN: Type inference failed for: r12v2, types: [g61[], java.lang.String, lqe[]] */
                @Override // rjf
                public final void a(Object obj, Object obj2) {
                    String str2;
                    String str3;
                    ?? r10;
                    String a0;
                    char c2;
                    String str4;
                    t75 t75Var = (t75) obj;
                    jxb jxbVar = (jxb) obj2;
                    final Context context2 = context;
                    final int i2 = i;
                    final wue wueVar2 = wueVar;
                    final j41 j41Var2 = j41Var;
                    final long j4 = j2;
                    if (t75Var == null) {
                        mz7.y(context2, i2, wueVar2, j41Var2, jxbVar, j4);
                        return;
                    }
                    if (ly7.U0(context2, i2, wueVar2, t75Var.b, 2131749475)) {
                        final long j5 = t75Var.b;
                        final nxc nxcVar2 = nxcVar;
                        final ly7 ly7Var = new ly7(context2, i2, nxcVar2, wueVar2);
                        long j6 = a2;
                        String H = rf6.H(',', "Stars", (int) j6);
                        String a02 = rf6.a0(null, null, 2131749483, wk.j(j5, xk.b).d());
                        String M0 = rf6.M0(2131749293, null);
                        String str5 = j3;
                        if (j4 != 0) {
                            Object[] objArr = {str5, H, a02, nth.r(i2, j4)};
                            str2 = a02;
                            str3 = H;
                            r10 = 0;
                            a0 = rf6.a0(null, null, 2131749294, objArr);
                        } else {
                            str2 = a02;
                            str3 = H;
                            r10 = 0;
                            a0 = rf6.a0(null, null, 2131749295, str5, str3, str2);
                        }
                        ly7Var.c1(pm.X2(a0), M0);
                        String M02 = rf6.M0(2131749396, r10);
                        SpannableStringBuilder j1 = n2b.j1(false, "⭐️ ".concat(rf6.E(j6, ',')), 0.8f, r10);
                        mqe mqeVar = ly7Var.X1;
                        mqeVar.g(M02, j1, r10, r10);
                        mqeVar.g(rf6.M0(2131749282, r10), mz7.o(j5), r10, r10);
                        final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                        if (j4 != 0) {
                            mqeVar.g(rf6.M0(2131742425, r10), nth.k(i2, j4), r10, r10);
                            if (tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                str4 = null;
                                c2 = 0;
                            } else {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
                                z77.b(spannableStringBuilder, tL_textWithEntities2.entities, false, false, false, false, 0);
                                str4 = null;
                                c2 = 0;
                                mqeVar.g(rf6.M0(2131748209, null), wx3.m(spannableStringBuilder, null, false, null, 0), null, null);
                            }
                        } else {
                            ?? r12 = r10;
                            c2 = 0;
                            mqeVar.g(rf6.M0(2131749393, r12), str5, r12, r12);
                            str4 = r12;
                        }
                        mz7.b(ly7Var, nxcVar2);
                        Object[] objArr2 = new Object[1];
                        objArr2[c2] = str3;
                        ly7Var.b1(rf6.a0(str4, str4, 2131749285, objArr2));
                        Object[] objArr3 = new Object[1];
                        objArr3[c2] = str2;
                        ly7Var.Z0(rf6.a0(str4, str4, 2131749283, objArr3));
                        ly7Var.o2 = 2131749475;
                        ly7Var.a1(t75Var);
                        final h4c h4cVar = n1;
                        final boolean z2 = z;
                        final long j7 = j;
                        final gva gvaVar2 = gvaVar;
                        final hva hvaVar2 = hvaVar;
                        final iva ivaVar2 = ivaVar;
                        ly7Var.w2 = new yjf() { // from class: hz7
                            @Override // yjf
                            public final void a(Object obj3) {
                                long j8 = j5;
                                ly7 ly7Var2 = ly7Var;
                                nxc nxcVar3 = nxcVar2;
                                Context context3 = context2;
                                int i3 = i2;
                                long j9 = j7;
                                TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                                boolean z3 = z2;
                                mz7.t(i3, nxcVar3, h4cVar, tL_textWithEntities3, z3, j8, null, new vy7(j8, (yjf) obj3, ly7Var2, nxcVar3, context3, i3, j9, tL_textWithEntities3, z3, wueVar2, gvaVar2, j41Var2, hvaVar2, ivaVar2, j4));
                            }
                        };
                        final long j8 = e;
                        ly7Var.Y0(new sc2(i2, nxcVar2, j4, j8, hvaVar2, str5, (byte) 6), new hp2(i2, nxcVar2, str5, ivaVar2, (byte) 4), new yjf() { // from class: jz7
                            @Override // yjf
                            public final void a(Object obj3) {
                                String str6 = (String) obj3;
                                boolean equals = "WALLET_SEND_UNCERTAIN".equals(str6);
                                int i3 = i2;
                                long j9 = j4;
                                if (equals) {
                                    nxc nxcVar3 = nxcVar2;
                                    mz7.q(i3, nxcVar3.slug, true);
                                    String str7 = nxcVar3.slug;
                                    long j10 = j9 != 0 ? j9 : j8;
                                    ws7 f = ws7.f(i3);
                                    iz7 iz7Var = new iz7(new ss7[]{r5}, f);
                                    kz7 kz7Var = new kz7(str7, i3, j10, iz7Var);
                                    f.a(kz7Var, 1);
                                    pm.i3(iz7Var, 600000L);
                                }
                                mz7.y(context2, i3, wueVar2, ly7Var.j(), str6, j9);
                            }
                        });
                        ly7Var.show();
                    }
                }
            });
        }
    }

    public static int f(Boolean bool, int i, int i2, int i3) {
        return bool == null ? i3 : bool.booleanValue() ? i2 : i;
    }

    public static boolean g(int i, nxc nxcVar, long j) {
        if (TextUtils.isEmpty(nxcVar.slug) || nxcVar.resale_ton_only || p(nxcVar) || nxcVar.onchain_sale || nxcVar.fixed_sale || j < 0) {
            return false;
        }
        us usVar = gg7.w1(i).r4;
        return usVar.y.f && usVar.D0.f && roe.c(nxcVar, xk.a).a() > 0;
    }

    public static int h(nxc nxcVar) {
        int i;
        if (nxcVar == null || (nxcVar.flags & TLObject.FLAG_20) == 0 || (i = nxcVar.fee_bps) < 0) {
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

    public static String j(fwc fwcVar) {
        StringBuilder sb = new StringBuilder();
        sb.append(fwcVar.title);
        sb.append(" #");
        return zo6.m(fwcVar.num, ',', sb);
    }

    public static String k(long j) {
        return rf6.a0(null, null, 2131749483, wk.j(j, xk.b).d());
    }

    public static SpannableStringBuilder l(long j) {
        return n2b.j1(true, "⭐️ ".concat(wk.j(j, xk.b).d()), 0.8f, null);
    }

    public static SpannableStringBuilder m(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l(j));
        spannableStringBuilder.setSpan(new StrikethroughSpan(), TextUtils.indexOf((CharSequence) spannableStringBuilder, ' ') + 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static String n(long j) {
        return rf6.a0(null, null, 2131749483, c.u(j, false));
    }

    public static SpannableStringBuilder o(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l(j));
        String A = A(j);
        if (A != null) {
            spannableStringBuilder.append((CharSequence) " (~").append((CharSequence) A).append((CharSequence) ")");
        }
        return spannableStringBuilder;
    }

    public static boolean p(fwc fwcVar) {
        ArrayList<xxc> arrayList;
        return (!B(fwcVar) || (arrayList = fwcVar.resell_amount) == null || arrayList.isEmpty()) ? false : true;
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

    public static void s(final Context context, final int i, TLMethod tLMethod, final Boolean bool, final wue wueVar, final yjf yjfVar, final j41 j41Var, final rjf rjfVar, final u12 u12Var) {
        yjfVar.a(Boolean.TRUE);
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new mc((byte) 0), new rjf() { // from class: bz7
            @Override // rjf
            public final void a(Object obj, Object obj2) {
                String str;
                hrd hrdVar = (hrd) obj;
                jxb jxbVar = (jxb) obj2;
                yjf.this.a(Boolean.FALSE);
                boolean z = hrdVar instanceof ird;
                Context context2 = context;
                int i2 = i;
                wue wueVar2 = wueVar;
                j41 j41Var2 = j41Var;
                t75 t75Var = null;
                try {
                    if (z) {
                        ird irdVar = (ird) hrdVar;
                        ArrayList<grd> arrayList = irdVar.messages;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            t75 b2 = t75.b(irdVar.messages);
                            ArrayList<grd> arrayList2 = irdVar.gasless_messages;
                            if (arrayList2 != null && !arrayList2.isEmpty()) {
                                t75 b3 = t75.b(irdVar.gasless_messages);
                                List list = b3.g;
                                if (list == null) {
                                    list = Collections.singletonList(b3);
                                }
                                Iterator it = list.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        t75Var = b3;
                                        break;
                                    } else if (((t75) it.next()).e != 3) {
                                        break;
                                    }
                                }
                                b2.f = t75Var;
                            }
                            t75Var = b2;
                        }
                    } else if (hrdVar instanceof jrd) {
                        jrd jrdVar = (jrd) hrdVar;
                        if (!TextUtils.isEmpty(jrdVar.nft_address)) {
                            t75Var = new t75(jrdVar.nft_address, jrdVar.amount, jrdVar.payload, null, 3);
                        }
                    }
                    if (t75Var == null) {
                        u12 u12Var2 = u12Var;
                        if (u12Var2 == null || jxbVar == null || (str = jxbVar.text) == null || !((Boolean) u12Var2.a(str)).booleanValue()) {
                            mz7.v(context2, i2, wueVar2, j41Var2, jxbVar, bool);
                            return;
                        }
                        return;
                    }
                    List list2 = t75Var.g;
                    if (list2 == null) {
                        list2 = Collections.singletonList(t75Var);
                    }
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (((t75) it2.next()).e != 3) {
                            mz7.w(context2, i2, wueVar2, j41Var2, "WALLET_UNSUPPORTED_SEND_MODE", Boolean.valueOf(z));
                            return;
                        }
                    }
                    rjfVar.a(t75Var, Boolean.valueOf(z));
                } catch (Exception e) {
                    qe4.g(e, true);
                    mz7.w(context2, i2, wueVar2, j41Var2, "WALLET_UNSUPPORTED_SEND_MODE", Boolean.valueOf(z));
                }
            }
        });
    }

    public static void t(int i, nxc nxcVar, h4c h4cVar, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, long j, gva gvaVar, rjf rjfVar) {
        oge ogeVar = new oge();
        ogeVar.slug = nxcVar.slug;
        ogeVar.expected_amount = j;
        ogeVar.peer = h4cVar;
        ogeVar.message = tL_textWithEntities;
        ogeVar.show_name = z;
        if (gvaVar != null) {
            gvaVar.a(Boolean.TRUE);
        }
        ConnectionsManager.getInstance(i).sendRequestTyped(ogeVar, new mc((byte) 0), new p((Object) gvaVar, (Object) rjfVar, (Object) nxcVar, (byte) 25), 2);
    }

    public static void u(Context context, wue wueVar, String str, Boolean bool) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, context);
        String M0 = rf6.M0(bool == null ? R.string.AppName : bool.booleanValue() ? 2131749490 : 2131749491, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = str;
        c50.v(null, 2131747363, alertDialog$Builder, null);
    }

    public static void v(Context context, int i, wue wueVar, j41 j41Var, jxb jxbVar, Boolean bool) {
        String str;
        if (jxbVar == null || (str = jxbVar.text) == null) {
            str = "NULL_ERROR";
        }
        w(context, i, wueVar, j41Var, str, bool);
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x0296 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void w(Context context, int i, wue wueVar, j41 j41Var, String str, Boolean bool) {
        byte b2;
        boolean z;
        String M0;
        str.getClass();
        b2 = 12;
        z = true;
        switch (str) {
            case "STARGIFT_ONCHAIN_OFFER_INTENT_CONFLICT":
                M0 = rf6.M0(2131749459, null);
                if (!z && j41Var != null) {
                    j41Var.t(M0, wueVar).j();
                    break;
                } else {
                    u(context, wueVar, M0, bool);
                    break;
                }
            case "STARGIFT_ONCHAIN_OFFER_ALREADY_ACTIVE":
                M0 = rf6.M0(2131749461, null);
                if (!z) {
                }
                u(context, wueVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_ITEM_NOT_FOUND":
            case "STARGIFT_ONCHAIN_NOT_FOR_SALE":
                M0 = rf6.M0(f(bool, 2131749512, 2131749511, 2131749511), null);
                if (!z) {
                }
                u(context, wueVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SALE_ACTIVE":
                M0 = rf6.M0(f(bool, 2131749501, 2131749500, 2131749500), null);
                if (!z) {
                }
                u(context, wueVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_PRICE_INVALID":
                us usVar = gg7.w1(i).r4;
                long f = usVar.q.f();
                long f2 = usVar.r.f();
                M0 = (f <= 0 || f2 <= f) ? rf6.M0(2131749503, null) : rf6.a0(null, null, 2131749502, n(f), n(f2));
                z = false;
                if (!z) {
                }
                u(context, wueVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SALE_INACTIVE":
                M0 = rf6.M0(f(bool, 2131749497, 2131749496, 2131749496), null);
                if (!z) {
                }
                u(context, wueVar, M0, bool);
                break;
            case "WALLET_UNLOCK_FAILED":
            case "LOCAL_STORAGE_ERROR":
                M0 = rf6.M0(2131742529, null);
                if (!z) {
                }
                u(context, wueVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SALE_DISABLED":
                M0 = rf6.M0(f(bool, 2131749499, 2131749498, 2131749498), null);
                z = false;
                if (!z) {
                }
                u(context, wueVar, M0, bool);
                break;
            case "WALLET_SEND_UNCERTAIN":
                M0 = rf6.M0(2131749492, null);
                z = false;
                if (!z) {
                }
                u(context, wueVar, M0, bool);
                break;
            case "WALLET_CREATING":
                M0 = rf6.M0(2131749487, null);
                if (!z) {
                }
                u(context, wueVar, M0, bool);
                break;
            case "WALLET_SEND_FAILED":
            case "WALLET_TRANSFER_SEND_FAILED":
                M0 = rf6.M0(2131749493, null);
                z = false;
                if (!z) {
                }
                u(context, wueVar, M0, bool);
                break;
            case "TRANSACTION_CREATION_FAILED":
                M0 = rf6.M0(2131749489, null);
                if (!z) {
                }
                u(context, wueVar, M0, bool);
                break;
            case "PEER_INVALID":
                M0 = rf6.M0(f(bool, 2131749514, 2131749513, 2131749513), null);
                z = false;
                if (!z) {
                }
                u(context, wueVar, M0, bool);
                break;
            case "WALLET_UNSUPPORTED_SEND_MODE":
                M0 = rf6.M0(2131749488, null);
                z = false;
                if (!z) {
                }
                u(context, wueVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_NOT_OWNER":
                M0 = rf6.M0(f(bool, 2131749508, 2131749507, 2131749508), null);
                z = false;
                if (!z) {
                }
                u(context, wueVar, M0, bool);
                break;
            case "PASSCODE_FAILED":
            case "WALLET_SEND_CANCELLED":
                break;
            case "STARGIFT_ONCHAIN_NOT_MINTED":
                M0 = rf6.M0(f(bool, 2131749510, 2131749509, 2131749509), null);
                z = false;
                if (!z) {
                }
                u(context, wueVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_OFFER_NOT_ACTIVE":
                M0 = rf6.M0(2131749506, null);
                if (!z) {
                }
                u(context, wueVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SELF_PURCHASE":
                M0 = rf6.M0(f(bool, 2131749495, 2131749494, 2131749494), null);
                z = false;
                if (!z) {
                }
                u(context, wueVar, M0, bool);
                break;
            case "WALLET_UNAVAILABLE":
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, context);
                String M02 = rf6.M0(2131749370, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M02;
                bfVar.X = rf6.M0(f(bool, 2131749486, 2131749485, 2131749485), null);
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                alertDialog$Builder.j(rf6.M0(2131749405, null), new xi7(b2));
                alertDialog$Builder.o();
                break;
            case "STARGIFT_ONCHAIN_PRICE_CHANGED":
                M0 = rf6.M0(f(bool, 2131749505, 2131749504, 2131749504), null);
                z = false;
                if (!z) {
                }
                u(context, wueVar, M0, bool);
                break;
            default:
                if (j41Var == null) {
                    j41.d0(str);
                    break;
                } else {
                    j41Var.g0(str, false);
                    break;
                }
        }
    }

    public static void x(fwc fwcVar, String str, yua yuaVar) {
        pm.h3(new ky7((Object) yuaVar, (Object) fwcVar, (Object) str, (byte) 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void y(Context context, int i, wue wueVar, j41 j41Var, Object obj, long j) {
        String str;
        String str2;
        if (obj instanceof jxb) {
            str2 = ((jxb) obj).text;
        } else {
            if (!(obj instanceof String)) {
                str = null;
                if (str != null) {
                    w(context, i, wueVar, j41Var, "NULL_ERROR", null);
                    return;
                }
                switch (str) {
                    case "USER_DISALLOWED_STARGIFTS":
                        u(context, wueVar, rf6.a0(null, null, 2131749291, j != 0 ? nth.r(i, j) : ""), null);
                        break;
                    case "STARGIFT_NOT_FOUND":
                    case "STARGIFT_RESELL_NOT_ALLOWED":
                        if (j41Var == null) {
                            u(context, wueVar, rf6.M0(2131749290, null), null);
                            break;
                        } else {
                            loa.v(null, 2131749290, j41Var, wueVar);
                            break;
                        }
                    case "STARGIFT_ONCHAIN_SALE_DISABLED":
                        u(context, wueVar, rf6.M0(2131749292, null), null);
                        break;
                    case "PEER_INVALID":
                        u(context, wueVar, rf6.M0(2131749286, null), null);
                        break;
                    case "STARGIFT_ONCHAIN_PRICE_CHANGED":
                        u(context, wueVar, rf6.M0(2131749287, null), null);
                        break;
                    case "STARGIFT_MESSAGE_INVALID":
                        u(context, wueVar, rf6.M0(2131749288, null), null);
                        break;
                    default:
                        w(context, i, wueVar, j41Var, str, null);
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

    public static void z(int i, String str, boolean z, hp2 hp2Var) {
        if (!TextUtils.isEmpty(str)) {
            pm.i3(new l31(i, 0, hp2Var, str, z), c[0]);
        } else if (hp2Var != null) {
            hp2Var.a(Boolean.FALSE);
        }
    }
}
