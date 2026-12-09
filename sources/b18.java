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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class b18 {
    public static final HashMap a = new HashMap();
    public static final int[] b = {3000, 3000, 4000, 5000, 10000, 15000, 30000, 60000};
    public static final int[] c = {5000, 10000, 15000, 30000, 60000, 120000, 180000, 300000};

    public static void a(f08 f08Var, String str, TL_stars.StarGiftAttribute starGiftAttribute) {
        if (starGiftAttribute == null) {
            return;
        }
        Integer[] numArr = new Integer[1];
        String u1 = h3b.u1(starGiftAttribute.rarity, numArr);
        urb urbVar = f08Var.U1;
        String str2 = starGiftAttribute.name;
        if (TextUtils.isEmpty(u1)) {
            u1 = null;
        }
        urbVar.f(str, str2, u1, null, numArr[0]);
    }

    public static void b(f08 f08Var, TL_stars.StarGift starGift) {
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) s5b.i(starGift.attributes, TL_stars.starGiftAttributeModel.class);
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) s5b.i(starGift.attributes, TL_stars.starGiftAttributePattern.class);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) s5b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        a(f08Var, kh6.M0(2131750341, null), stargiftattributemodel);
        a(f08Var, kh6.M0(2131750334, null), stargiftattributepattern);
        a(f08Var, kh6.M0(2131750342, null), stargiftattributebackdrop);
    }

    public static void c(f08 f08Var, long j, int i, iwb iwbVar) {
        urb urbVar = f08Var.U1;
        if (i < 0) {
            return;
        }
        if (i > 0) {
            urbVar.g(kh6.M0(2131749520, null), TextUtils.concat(k(q(i, j)), " ", i61.b(i(i), null, iwbVar, null)), null, null);
        }
        urbVar.g(kh6.M0(2131749477, null), k(j - q(i, j)), null, null);
    }

    public static void d(final Context context, final int i, final TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, final TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, final iwb iwbVar, g0b g0bVar, m41 m41Var, final h0b h0bVar, final i0b i0bVar) {
        if (TextUtils.isEmpty(tL_starGiftUnique.slug)) {
            return;
        }
        final long e = njc.h(i).e();
        final long j2 = (j == 0 || j == e) ? 0L : j;
        TLRPC.InputPeer j1 = j2 != 0 ? xi7.s1(i).j1(j2) : null;
        if (j2 == 0 || j1 != null) {
            final long j3 = tL_starGiftUnique.getResellAmount(jk.b).b;
            long A = c.D(i).A();
            if (A < j3 && c75.c(i)) {
                g0bVar.a(Boolean.TRUE);
                z08 z08Var = new z08(g0bVar, A, j3, context, i, iwbVar, tL_starGiftUnique, j, tL_textWithEntities, z, m41Var, h0bVar, i0bVar);
                boolean z2 = o21.a;
                sx4 sx4Var = new sx4((Object) z08Var, (byte) 4);
                TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
                tL_payments_getStarsRevenueStats.ton = true;
                tL_payments_getStarsRevenueStats.peer = new TLRPC.TL_inputPeerSelf();
                ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsRevenueStats, new tf(sx4Var, (byte) 29));
                return;
            }
            if (f08.T0(context, i, iwbVar, j3, 2131749559)) {
                TL_stars.buyStarGiftOnchain buystargiftonchain = new TL_stars.buyStarGiftOnchain();
                buystargiftonchain.slug = tL_starGiftUnique.slug;
                buystargiftonchain.expected_amount = j3;
                buystargiftonchain.peer = j1;
                buystargiftonchain.message = tL_textWithEntities;
                buystargiftonchain.show_name = z;
                final String j4 = j(tL_starGiftUnique);
                r(context, i, buystargiftonchain, Boolean.valueOf(tL_starGiftUnique.fixed_sale), iwbVar, g0bVar, m41Var, new zkc() { // from class: a18
                    @Override // zkc
                    public final void a(Object obj, Object obj2) {
                        String str;
                        f85 f85Var = (f85) obj;
                        Boolean bool = (Boolean) obj2;
                        boolean booleanValue = bool.booleanValue();
                        long j5 = j3;
                        Context context2 = context;
                        iwb iwbVar2 = iwbVar;
                        if (!booleanValue && f85Var.b != j5) {
                            b18.t(context2, iwbVar2, kh6.M0(b18.f(bool, 2131749586, 2131749585, 2131749585), null), bool);
                            return;
                        }
                        f85Var.h = new TL_wallet.walletOnchainGiftActionBuy();
                        long j6 = f85Var.b;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                        f85Var.i = tL_starGiftUnique2;
                        int i2 = i;
                        f08 f08Var = new f08(context2, i2, tL_starGiftUnique2, iwbVar2);
                        String M0 = kh6.M0(2131749604, null);
                        int i3 = bool.booleanValue() ? 2131749605 : 2131749606;
                        String a0 = kh6.a0(null, null, 2131749564, ik.j(j5, jk.b).d());
                        String str2 = j4;
                        f08Var.b1(bm.V2(kh6.a0(null, null, i3, str2, a0)), M0);
                        String M02 = kh6.M0(2131749480, null);
                        SpannableStringBuilder n = b18.n(j5);
                        urb urbVar = f08Var.U1;
                        urbVar.g(M02, n, null, null);
                        if (j6 > j5) {
                            urbVar.g(kh6.M0(2131749485, null), b18.k(j6 - j5), null, null);
                        }
                        long j7 = j2;
                        if (j7 != 0) {
                            urbVar.g(kh6.M0(2131742604, null), gi3.k(i2, j7), null, null);
                            TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                            if (tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                str = null;
                            } else {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
                                pa7.b(spannableStringBuilder, tL_textWithEntities2.entities, false, false, false, false, 0);
                                str = null;
                                urbVar.g(kh6.M0(2131748338, null), dy3.m(spannableStringBuilder, null, false, null, 0), null, null);
                            }
                        } else {
                            str = null;
                            urbVar.g(kh6.M0(2131749477, null), str2, null, null);
                        }
                        b18.b(f08Var, tL_starGiftUnique2);
                        f08Var.Y0(kh6.M0(2131749607, str));
                        f08Var.l2 = 2131749559;
                        f08Var.Z0(f85Var);
                        f08Var.X0(new g00(h0bVar, tL_starGiftUnique2, j7, str2, i2), new ge2(tL_starGiftUnique2, str2, i0bVar, i2, j7, e), new q08(context2, i2, iwbVar2, f08Var, bool, (byte) 0));
                        f08Var.show();
                    }
                });
            }
        }
    }

    public static void e(final Context context, final int i, final TL_stars.TL_starGiftUnique tL_starGiftUnique, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final iwb iwbVar, final g0b g0bVar, final m41 m41Var, final h0b h0bVar, final i0b i0bVar) {
        if (TextUtils.isEmpty(tL_starGiftUnique.slug) || j < 0) {
            return;
        }
        final long e = njc.h(i).e();
        final long j2 = (j == 0 || j == e) ? 0L : j;
        final TLRPC.InputPeer j1 = j2 != 0 ? xi7.s1(i).j1(j2) : null;
        if (j2 == 0 || j1 != null) {
            String str = tL_starGiftUnique.slug;
            HashMap hashMap = a;
            Long l = (Long) hashMap.get(i + "_" + str);
            if (l != null) {
                if (SystemClock.elapsedRealtime() - l.longValue() <= 600000) {
                    t(context, iwbVar, kh6.M0(2131749373, null), null);
                    return;
                }
                hashMap.remove(i + "_" + str);
            }
            final long a2 = tL_starGiftUnique.getResellAmount(jk.a).a();
            final String j3 = j(tL_starGiftUnique);
            s(i, tL_starGiftUnique, j1, tL_textWithEntities, z, 0L, g0bVar, new zkc() { // from class: s08
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r10v15 */
                /* JADX WARN: Type inference failed for: r10v4 */
                /* JADX WARN: Type inference failed for: r10v5, types: [h61[], java.lang.String, trb[], wo2[]] */
                /* JADX WARN: Type inference failed for: r12v2, types: [h61[], java.lang.String, trb[]] */
                @Override // zkc
                public final void a(Object obj, Object obj2) {
                    String str2;
                    String str3;
                    ?? r10;
                    String a0;
                    char c2;
                    String str4;
                    f85 f85Var = (f85) obj;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                    final Context context2 = context;
                    final int i2 = i;
                    final iwb iwbVar2 = iwbVar;
                    m41 m41Var2 = m41Var;
                    final long j4 = j2;
                    if (f85Var == null) {
                        b18.x(context2, i2, iwbVar2, m41Var2, tL_error, j4);
                        return;
                    }
                    if (f08.T0(context2, i2, iwbVar2, f85Var.b, 2131749559)) {
                        long j5 = f85Var.b;
                        final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                        final f08 f08Var = new f08(context2, i2, tL_starGiftUnique2, iwbVar2);
                        long j6 = a2;
                        String H = kh6.H(',', "Stars", (int) j6);
                        String a02 = kh6.a0(null, null, 2131749564, ik.j(j5, jk.b).d());
                        String M0 = kh6.M0(2131749377, null);
                        String str5 = j3;
                        if (j4 != 0) {
                            Object[] objArr = {str5, H, a02, gi3.r(i2, j4)};
                            str2 = a02;
                            str3 = H;
                            r10 = 0;
                            a0 = kh6.a0(null, null, 2131749378, objArr);
                        } else {
                            str2 = a02;
                            str3 = H;
                            r10 = 0;
                            a0 = kh6.a0(null, null, 2131749379, str5, str3, str2);
                        }
                        f08Var.b1(bm.V2(a0), M0);
                        String M02 = kh6.M0(2131749480, r10);
                        SpannableStringBuilder b1 = y7b.b1(false, "⭐️ ".concat(kh6.E(j6, ',')), 0.8f, r10);
                        urb urbVar = f08Var.U1;
                        urbVar.g(M02, b1, r10, r10);
                        urbVar.g(kh6.M0(2131749366, r10), b18.n(j5), r10, r10);
                        TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                        if (j4 != 0) {
                            urbVar.g(kh6.M0(2131742604, r10), gi3.k(i2, j4), r10, r10);
                            if (tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                str4 = null;
                                c2 = 0;
                            } else {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
                                pa7.b(spannableStringBuilder, tL_textWithEntities2.entities, false, false, false, false, 0);
                                str4 = null;
                                c2 = 0;
                                urbVar.g(kh6.M0(2131748338, null), dy3.m(spannableStringBuilder, null, false, null, 0), null, null);
                            }
                        } else {
                            ?? r12 = r10;
                            c2 = 0;
                            urbVar.g(kh6.M0(2131749477, r12), str5, r12, r12);
                            str4 = r12;
                        }
                        b18.b(f08Var, tL_starGiftUnique2);
                        Object[] objArr2 = new Object[1];
                        objArr2[c2] = str3;
                        f08Var.a1(kh6.a0(str4, str4, 2131749369, objArr2));
                        Object[] objArr3 = new Object[1];
                        objArr3[c2] = str2;
                        f08Var.Y0(kh6.a0(str4, str4, 2131749367, objArr3));
                        f08Var.l2 = 2131749559;
                        f08Var.Z0(f85Var);
                        TLRPC.InputPeer inputPeer = j1;
                        boolean z2 = z;
                        long j7 = j;
                        g0b g0bVar2 = g0bVar;
                        h0b h0bVar2 = h0bVar;
                        i0b i0bVar2 = i0bVar;
                        f08Var.s2 = new v08(i2, tL_starGiftUnique2, inputPeer, tL_textWithEntities2, z2, j5, f08Var, context2, j7, iwbVar2, g0bVar2, m41Var2, h0bVar2, i0bVar2, j4);
                        final long j8 = e;
                        f08Var.X0(new he2(i2, tL_starGiftUnique2, j4, j8, h0bVar2, str5, (byte) 6), new zq2(i2, tL_starGiftUnique2, str5, i0bVar2), new glc() { // from class: w08
                            @Override // glc
                            public final void a(Object obj3) {
                                String str6 = (String) obj3;
                                boolean equals = "WALLET_SEND_UNCERTAIN".equals(str6);
                                int i3 = i2;
                                long j9 = j4;
                                if (equals) {
                                    TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                    b18.p(i3, tL_starGiftUnique3.slug, true);
                                    String str7 = tL_starGiftUnique3.slug;
                                    long j10 = j9 != 0 ? j9 : j8;
                                    dv7 f = dv7.f(i3);
                                    t08 t08Var = new t08(new zu7[]{r5}, f);
                                    x08 x08Var = new x08(str7, i3, j10, t08Var);
                                    f.a(x08Var, 1);
                                    bm.g3(t08Var, 600000L);
                                }
                                b18.x(context2, i3, iwbVar2, f08Var.j(), str6, j9);
                            }
                        });
                        f08Var.show();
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
        fs fsVar = xi7.s1(i).n4;
        return fsVar.x.f && fsVar.x0.f && tL_starGiftUnique.getResellAmount(jk.a).a() > 0;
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
        return j07.m(starGift.num, ',', sb);
    }

    public static SpannableStringBuilder k(long j) {
        return y7b.b1(true, "⭐️ ".concat(ik.j(j, jk.b).d()), 0.8f, null);
    }

    public static SpannableStringBuilder l(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(k(j));
        spannableStringBuilder.setSpan(new StrikethroughSpan(), TextUtils.indexOf((CharSequence) spannableStringBuilder, ' ') + 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static String m(long j) {
        return kh6.a0(null, null, 2131749564, c.s(j, false));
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

    public static void r(Context context, int i, TLMethod tLMethod, Boolean bool, iwb iwbVar, glc glcVar, m41 m41Var, zkc zkcVar) {
        glcVar.a(Boolean.TRUE);
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new tc((byte) 0), new km4(glcVar, context, i, iwbVar, m41Var, bool, zkcVar));
    }

    public static void s(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.InputPeer inputPeer, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, long j, g0b g0bVar, zkc zkcVar) {
        TL_stars.buyStarGiftOnchain buystargiftonchain = new TL_stars.buyStarGiftOnchain();
        buystargiftonchain.slug = tL_starGiftUnique.slug;
        buystargiftonchain.expected_amount = j;
        buystargiftonchain.peer = inputPeer;
        buystargiftonchain.message = tL_textWithEntities;
        buystargiftonchain.show_name = z;
        if (g0bVar != null) {
            g0bVar.a(Boolean.TRUE);
        }
        ConnectionsManager.getInstance(i).sendRequestTyped(buystargiftonchain, new tc((byte) 0), new p((Object) g0bVar, (Object) zkcVar, (Object) tL_starGiftUnique, (byte) 24), 2);
    }

    public static void t(Context context, iwb iwbVar, String str, Boolean bool) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, context);
        String M0 = kh6.M0(bool == null ? R.string.AppName : bool.booleanValue() ? 2131749571 : 2131749572, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = str;
        k10.u(null, 2131747497, alertDialog$Builder, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x0296 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void u(Context context, int i, iwb iwbVar, m41 m41Var, String str, Boolean bool) {
        byte b2;
        boolean z;
        String M0;
        str.getClass();
        b2 = 7;
        z = true;
        switch (str) {
            case "STARGIFT_ONCHAIN_OFFER_INTENT_CONFLICT":
                M0 = kh6.M0(2131749543, null);
                if (!z && m41Var != null) {
                    m41Var.t(M0, iwbVar).j();
                    break;
                } else {
                    t(context, iwbVar, M0, bool);
                    break;
                }
            case "STARGIFT_ONCHAIN_OFFER_ALREADY_ACTIVE":
                M0 = kh6.M0(2131749545, null);
                if (!z) {
                }
                t(context, iwbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_ITEM_NOT_FOUND":
            case "STARGIFT_ONCHAIN_NOT_FOR_SALE":
                M0 = kh6.M0(f(bool, 2131749593, 2131749592, 2131749592), null);
                if (!z) {
                }
                t(context, iwbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SALE_ACTIVE":
                M0 = kh6.M0(f(bool, 2131749582, 2131749581, 2131749581), null);
                if (!z) {
                }
                t(context, iwbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_PRICE_INVALID":
                fs fsVar = xi7.s1(i).n4;
                long f = fsVar.q.f();
                long f2 = fsVar.r.f();
                M0 = (f <= 0 || f2 <= f) ? kh6.M0(2131749584, null) : kh6.a0(null, null, 2131749583, m(f), m(f2));
                z = false;
                if (!z) {
                }
                t(context, iwbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SALE_INACTIVE":
                M0 = kh6.M0(f(bool, 2131749578, 2131749577, 2131749577), null);
                if (!z) {
                }
                t(context, iwbVar, M0, bool);
                break;
            case "WALLET_UNLOCK_FAILED":
            case "LOCAL_STORAGE_ERROR":
                M0 = kh6.M0(2131742707, null);
                if (!z) {
                }
                t(context, iwbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SALE_DISABLED":
                M0 = kh6.M0(f(bool, 2131749580, 2131749579, 2131749579), null);
                z = false;
                if (!z) {
                }
                t(context, iwbVar, M0, bool);
                break;
            case "WALLET_SEND_UNCERTAIN":
                M0 = kh6.M0(2131749573, null);
                z = false;
                if (!z) {
                }
                t(context, iwbVar, M0, bool);
                break;
            case "WALLET_CREATING":
                M0 = kh6.M0(2131749568, null);
                if (!z) {
                }
                t(context, iwbVar, M0, bool);
                break;
            case "WALLET_SEND_FAILED":
            case "WALLET_TRANSFER_SEND_FAILED":
                M0 = kh6.M0(2131749574, null);
                z = false;
                if (!z) {
                }
                t(context, iwbVar, M0, bool);
                break;
            case "TRANSACTION_CREATION_FAILED":
                M0 = kh6.M0(2131749570, null);
                if (!z) {
                }
                t(context, iwbVar, M0, bool);
                break;
            case "PEER_INVALID":
                M0 = kh6.M0(f(bool, 2131749595, 2131749594, 2131749594), null);
                z = false;
                if (!z) {
                }
                t(context, iwbVar, M0, bool);
                break;
            case "WALLET_UNSUPPORTED_SEND_MODE":
                M0 = kh6.M0(2131749569, null);
                z = false;
                if (!z) {
                }
                t(context, iwbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_NOT_OWNER":
                M0 = kh6.M0(f(bool, 2131749589, 2131749588, 2131749589), null);
                z = false;
                if (!z) {
                }
                t(context, iwbVar, M0, bool);
                break;
            case "PASSCODE_FAILED":
            case "WALLET_SEND_CANCELLED":
                break;
            case "STARGIFT_ONCHAIN_NOT_MINTED":
                M0 = kh6.M0(f(bool, 2131749591, 2131749590, 2131749590), null);
                z = false;
                if (!z) {
                }
                t(context, iwbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_OFFER_NOT_ACTIVE":
                M0 = kh6.M0(2131749587, null);
                if (!z) {
                }
                t(context, iwbVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SELF_PURCHASE":
                M0 = kh6.M0(f(bool, 2131749576, 2131749575, 2131749575), null);
                z = false;
                if (!z) {
                }
                t(context, iwbVar, M0, bool);
                break;
            case "WALLET_UNAVAILABLE":
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, context);
                String M02 = kh6.M0(2131749454, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M02;
                deVar.U = kh6.M0(f(bool, 2131749567, 2131749566, 2131749566), null);
                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                alertDialog$Builder.j(kh6.M0(2131749489, null), new yt7(b2));
                alertDialog$Builder.o();
                break;
            case "STARGIFT_ONCHAIN_PRICE_CHANGED":
                M0 = kh6.M0(f(bool, 2131749586, 2131749585, 2131749585), null);
                z = false;
                if (!z) {
                }
                t(context, iwbVar, M0, bool);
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

    public static void v(Context context, int i, iwb iwbVar, m41 m41Var, TLRPC.TL_error tL_error, Boolean bool) {
        String str;
        if (tL_error == null || (str = tL_error.text) == null) {
            str = "NULL_ERROR";
        }
        u(context, i, iwbVar, m41Var, str, bool);
    }

    public static void w(TL_stars.StarGift starGift, String str) {
        bm.f3(new sk7(starGift, str, (byte) 28));
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void x(Context context, int i, iwb iwbVar, m41 m41Var, Object obj, long j) {
        String str;
        String str2;
        if (obj instanceof TLRPC.TL_error) {
            str2 = ((TLRPC.TL_error) obj).text;
        } else {
            if (!(obj instanceof String)) {
                str = null;
                if (str != null) {
                    u(context, i, iwbVar, m41Var, "NULL_ERROR", null);
                    return;
                }
                switch (str) {
                    case "USER_DISALLOWED_STARGIFTS":
                        t(context, iwbVar, kh6.a0(null, null, 2131749375, j != 0 ? gi3.r(i, j) : ""), null);
                        break;
                    case "STARGIFT_NOT_FOUND":
                    case "STARGIFT_RESELL_NOT_ALLOWED":
                        if (m41Var == null) {
                            t(context, iwbVar, kh6.M0(2131749374, null), null);
                            break;
                        } else {
                            kwb.x(null, 2131749374, m41Var, iwbVar);
                            break;
                        }
                    case "STARGIFT_ONCHAIN_SALE_DISABLED":
                        t(context, iwbVar, kh6.M0(2131749376, null), null);
                        break;
                    case "PEER_INVALID":
                        t(context, iwbVar, kh6.M0(2131749370, null), null);
                        break;
                    case "STARGIFT_ONCHAIN_PRICE_CHANGED":
                        t(context, iwbVar, kh6.M0(2131749371, null), null);
                        break;
                    case "STARGIFT_MESSAGE_INVALID":
                        t(context, iwbVar, kh6.M0(2131749372, null), null);
                        break;
                    default:
                        u(context, i, iwbVar, m41Var, str, null);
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
        double f = ik.j(j, jk.b).f();
        if (f <= 0.0d) {
            return null;
        }
        lj0.h();
        return lj0.f("USD", 2, (long) (f * 100.0d), false);
    }

    public static boolean z(TL_stars.StarGift starGift) {
        if (!(starGift instanceof TL_stars.TL_starGiftUnique)) {
            return false;
        }
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
        return tL_starGiftUnique.onchain_sale || tL_starGiftUnique.fixed_sale;
    }
}
