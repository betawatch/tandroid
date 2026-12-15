// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ey4 implements jmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ey4(c cVar, p pVar) {
        this.a = (byte) 5;
        this.b = pVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0199  */
    @Override // jmc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        qmc qmcVar;
        float f;
        int i;
        ArrayList arrayList;
        r25 r25Var;
        int i2;
        r25 r25Var2;
        ArrayList arrayList2;
        CharSequence charSequence;
        ArrayList arrayList3;
        r25 r25Var3;
        ArrayList arrayList4;
        xk0 xk0Var;
        float f2;
        TL_stars.StarsAmount starsAmount;
        mfb mfbVar;
        ArrayList<TLRPC.Message> arrayList5;
        int i3;
        byte b = this.a;
        byte b2 = 20;
        byte b3 = 12;
        boolean z = true;
        z = true;
        final byte b4 = 0;
        r15 = 0;
        r15 = 0;
        r15 = 0;
        int i4 = 0;
        r15 = false;
        boolean z2 = false;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                gy4 gy4Var = (gy4) obj3;
                if (obj != null && gy4Var.k1 == null && (obj instanceof qu6) && (qmcVar = gy4Var.l1) != null) {
                    qmcVar.a((qu6) obj);
                    break;
                }
                break;
            case 1:
                c05 c05Var = (c05) obj3;
                TL_payments.StarGiftActiveAuctions starGiftActiveAuctions = (TL_payments.StarGiftActiveAuctions) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (starGiftActiveAuctions != null && tL_error == null && (starGiftActiveAuctions instanceof TL_payments.TL_starGiftActiveAuctions)) {
                    TL_payments.TL_starGiftActiveAuctions tL_starGiftActiveAuctions = (TL_payments.TL_starGiftActiveAuctions) starGiftActiveAuctions;
                    c05Var.getMessagesController().k4(tL_starGiftActiveAuctions.users, false);
                    c05Var.getMessagesController().d4(tL_starGiftActiveAuctions.chats, false);
                    ArrayList<TL_stars.TL_StarGiftActiveAuctionState> arrayList6 = tL_starGiftActiveAuctions.auctions;
                    int size = arrayList6.size();
                    int i5 = 0;
                    while (i5 < size) {
                        TL_stars.TL_StarGiftActiveAuctionState tL_StarGiftActiveAuctionState = arrayList6.get(i5);
                        i5++;
                        TL_stars.TL_StarGiftActiveAuctionState tL_StarGiftActiveAuctionState2 = tL_StarGiftActiveAuctionState;
                        c05Var.a(tL_StarGiftActiveAuctionState2.gift, tL_StarGiftActiveAuctionState2.state, tL_StarGiftActiveAuctionState2.user_state);
                    }
                    break;
                }
                break;
            case 2:
                r25 r25Var4 = (r25) obj3;
                ArrayList arrayList7 = (ArrayList) obj;
                ((kjc) obj2).G = true;
                if (r25Var4.f2) {
                    arrayList7.add(zhc.F(bm.M(8.0f) + a.getCurrentActionBarHeight()));
                    if (TextUtils.isEmpty(r25Var4.g2)) {
                        TLRPC.UserFull Y1 = ij7.s1(r25Var4.a).Y1(wkc.h(r25Var4.a).e());
                        if (Y1 == null) {
                            ij7.s1(r25Var4.a).f3(wkc.h(r25Var4.a).f(), 0, true, null);
                        }
                        if (r25Var4.R1 != null) {
                            int size2 = arrayList7.size();
                            if (r25Var4.R1.b) {
                                lp2 lp2Var = r25Var4.S1;
                                if (lp2Var == null) {
                                    f = 8.0f;
                                    lp2Var = r25Var4.V0(R.drawable.filled_gift_send, vxb.u0(vxb.xi, r25Var4.H0));
                                    r25Var4.S1 = lp2Var;
                                } else {
                                    f = 8.0f;
                                }
                                String M0 = fi6.M0(2131750056, null);
                                int i6 = o25.b;
                                f2 = 56.0f;
                                zhc M = zhc.M(o25.class);
                                M.d = -97;
                                M.l = lp2Var;
                                M.m = M0;
                                M.n = null;
                                arrayList7.add(M);
                            } else {
                                f = 8.0f;
                                f2 = 56.0f;
                            }
                            p25 p25Var = r25Var4.R1;
                            if (p25Var.c) {
                                int i7 = p25Var.d;
                                String G = i7 > 0 ? fi6.G(i7, "Gift2ExportTONUnlocksIn", new Object[0]) : null;
                                if (ij7.s1(r25Var4.a).n4.w0.f) {
                                    if (r25Var4.T1 == null) {
                                        r25Var4.T1 = r25Var4.V0(R.drawable.filled_wallet_move, vxb.u0(vxb.xi, r25Var4.H0));
                                    }
                                    String y = c.D(r25Var4.a).y();
                                    if (G == null && y != null && y.length() >= 20) {
                                        int u0 = vxb.u0(vxb.l5, r25Var4.H0);
                                        int length = y.length();
                                        int i8 = length - 8;
                                        int i9 = length - 4;
                                        String[] strArr = {y.substring(0, 4), y.substring(4, 8), y.substring(8, 10).concat(y.substring(length - 10, i8)), y.substring(i8, i9), y.substring(i9, length)};
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                        int i10 = 0;
                                        while (i10 < 5) {
                                            int length2 = spannableStringBuilder.length();
                                            spannableStringBuilder.append((CharSequence) strArr[i10]);
                                            spannableStringBuilder.setSpan(new k25(u0, i10 == 2), length2, spannableStringBuilder.length(), 33);
                                            i10++;
                                        }
                                        G = spannableStringBuilder;
                                    }
                                    lp2 lp2Var2 = r25Var4.T1;
                                    String M02 = fi6.M0(2131750053, null);
                                    int i11 = o25.b;
                                    zhc M2 = zhc.M(o25.class);
                                    M2.d = -98;
                                    M2.l = lp2Var2;
                                    M2.m = M02;
                                    M2.n = G;
                                    arrayList7.add(M2);
                                } else {
                                    lp2 lp2Var3 = r25Var4.U1;
                                    if (lp2Var3 == null) {
                                        lp2Var3 = r25Var4.V0(R.drawable.fragment, -16777216);
                                        r25Var4.U1 = lp2Var3;
                                    }
                                    String M03 = fi6.M0(2131749927, null);
                                    int i12 = o25.b;
                                    zhc M3 = zhc.M(o25.class);
                                    M3.d = -99;
                                    M3.l = lp2Var3;
                                    M3.m = M03;
                                    M3.n = G;
                                    arrayList7.add(M3);
                                }
                            }
                            i = (arrayList7.size() - size2) * bm.M(f2);
                        } else {
                            f = 8.0f;
                            i = 0;
                        }
                        if (!r25Var4.O1 && r25Var4.Q1 == null && r25Var4.R1 == null && Y1 != null && Y1.birthday == null) {
                            zhc c = zhc.c(1, R.drawable.menu_birthday, fi6.M0(2131749314, null));
                            c.r = true;
                            arrayList7.add(c);
                            i += bm.M(50.0f);
                        }
                        if (r25Var4.P1 != null) {
                            arrayList = arrayList7;
                            i = i + r25Var4.U0(arrayList, 2, fi6.M0(2131753697, null), r25Var4.P1.c, null) + r25Var4.U0(arrayList, 3, fi6.M0(2131753690, null), r25Var4.P1.b, null) + r25Var4.U0(arrayList, 4, fi6.M0(2131753691, null), r25Var4.P1.d, null);
                        } else {
                            arrayList = arrayList7;
                        }
                        TLRPC.User f3 = wkc.h(r25Var4.a).f();
                        if (!r25Var4.O1 && r25Var4.Q1 == null && r25Var4.R1 == null && f3 != null) {
                            ArrayList arrayList8 = new ArrayList(1);
                            arrayList8.add(f3);
                            i += r25Var4.U0(arrayList, 5, fi6.M0(2131750048, null), arrayList8, fi6.M0(2131750049, null));
                        }
                        ij7 s1 = ij7.s1(r25Var4.a);
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = r25Var4.a2;
                        int size3 = arrayList10.size();
                        int i13 = 0;
                        while (i13 < size3) {
                            Object obj4 = arrayList10.get(i13);
                            i13++;
                            TLRPC.User X1 = s1.X1(Long.valueOf(((TLRPC.TL_topPeer) obj4).peer.user_id));
                            if (X1 != null && !X1.self && !klc.z(X1)) {
                                long j = X1.id;
                                xk0 xk0Var2 = r25Var4.P1;
                                if (xk0Var2 == null || !xk0Var2.a(j)) {
                                    arrayList9.add(X1);
                                }
                            }
                        }
                        if (r25Var4.V1.isEmpty()) {
                            r25Var = r25Var4;
                        } else {
                            HashSet hashSet = new HashSet();
                            int size4 = arrayList9.size();
                            int i14 = 0;
                            while (i14 < size4) {
                                Object obj5 = arrayList9.get(i14);
                                i14++;
                                hashSet.add(Long.valueOf(((TLRPC.User) obj5).id));
                            }
                            ArrayList arrayList11 = r25Var4.X1;
                            int size5 = arrayList11.size();
                            int i15 = 0;
                            while (i15 < size5) {
                                Object obj6 = arrayList11.get(i15);
                                i15++;
                                hashSet.add(Long.valueOf(((TLRPC.TL_contact) obj6).user_id));
                            }
                            ArrayList arrayList12 = new ArrayList();
                            for (TLRPC.User user : r25Var4.V1.values()) {
                                if (!hashSet.contains(Long.valueOf(user.id))) {
                                    arrayList12.add(user);
                                }
                            }
                            r25Var = r25Var4;
                            i += r25Var.U0(arrayList, 7, null, arrayList12, null);
                        }
                        int U0 = r25Var.U0(arrayList, 6, fi6.M0(2131749428, null), arrayList9, null);
                        r25 r25Var5 = r25Var;
                        ArrayList arrayList13 = arrayList9;
                        i2 = i + U0;
                        long e = wkc.h(r25Var5.a).e();
                        int i16 = 0;
                        while (i16 < r25Var5.Z1.size()) {
                            String str = (String) r25Var5.Z1.get(i16);
                            ArrayList arrayList14 = (ArrayList) r25Var5.Y1.get(str);
                            if (arrayList14 == null) {
                                arrayList3 = arrayList13;
                                arrayList4 = arrayList;
                                r25Var3 = r25Var5;
                            } else {
                                arrayList13.clear();
                                int size6 = arrayList14.size();
                                int i17 = 0;
                                while (i17 < size6) {
                                    Object obj7 = arrayList14.get(i17);
                                    i17++;
                                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj7;
                                    long j2 = tL_contact.user_id;
                                    if (j2 != e && ((xk0Var = r25Var5.P1) == null || !xk0Var.a(j2))) {
                                        TLRPC.User X12 = s1.X1(Long.valueOf(tL_contact.user_id));
                                        if (X12 != null) {
                                            arrayList13.add(X12);
                                        }
                                    }
                                }
                                r25 r25Var6 = r25Var5;
                                arrayList3 = arrayList13;
                                int U02 = r25Var6.U0(arrayList, i16 + 8, str.toUpperCase(), arrayList3, null);
                                r25Var3 = r25Var6;
                                arrayList4 = arrayList;
                                i2 += U02;
                            }
                            i16++;
                            r25Var5 = r25Var3;
                            arrayList = arrayList4;
                            arrayList13 = arrayList3;
                        }
                        r25Var2 = r25Var5;
                        arrayList2 = arrayList;
                        charSequence = null;
                    } else {
                        if (r25Var4.b2.isEmpty() && r25Var4.c2.isEmpty()) {
                            if (r25Var4.h2 >= 0) {
                                int d1 = r25.d1(null, arrayList7);
                                for (int i18 = 0; i18 < 3; i18++) {
                                    arrayList7.add(zhc.q(i18, 6));
                                }
                                i2 = bm.M(168.0f) + d1;
                            } else {
                                arrayList7.add(j32.i(fi6.M0(2131745447, null), fi6.M0(2131747813, null)));
                                i2 = bm.M(200.0f);
                            }
                            r25Var2 = r25Var4;
                            arrayList2 = arrayList7;
                        } else {
                            int U03 = r25Var4.U0(arrayList7, 1, null, r25Var4.b2, null);
                            boolean isEmpty = r25Var4.b2.isEmpty();
                            ArrayList arrayList15 = r25Var4.c2;
                            int i19 = 0;
                            for (int i20 = 0; i20 < arrayList15.size(); i20++) {
                                if (i20 == 0 && isEmpty) {
                                    i19 += r25.d1(null, arrayList7);
                                }
                                TLRPC.Chat chat = (TLRPC.Chat) arrayList15.get(i20);
                                int i21 = l25.b;
                                zhc M4 = zhc.M(l25.class);
                                M4.d = 1;
                                M4.y = -chat.id;
                                M4.H = chat;
                                arrayList7.add(M4);
                                i19 += bm.M(56.0f);
                            }
                            i2 = U03 + i19;
                            r25Var2 = r25Var4;
                            arrayList2 = arrayList7;
                        }
                        f = 8.0f;
                        charSequence = null;
                    }
                    arrayList2.add(zhc.E(charSequence));
                    int M5 = bm.M(12.0f) + i2;
                    int measuredHeight = r25Var2.j1.getMeasuredHeight();
                    if (measuredHeight <= 0) {
                        measuredHeight = bm.q.y;
                    }
                    arrayList2.add(zhc.F(Math.max(0, bm.M(2.0f) + (((measuredHeight - bm.m) - (bm.M(f) + a.getCurrentActionBarHeight())) - M5))));
                    break;
                }
                break;
            case 3:
                ((n35) obj3).T0((ArrayList) obj, (kjc) obj2);
                break;
            case 4:
                TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus = (TLRPC.TL_starsRevenueStatus) obj;
                ((b18) obj3).a(Long.valueOf(Math.max(0L, (tL_starsRevenueStatus == null || (starsAmount = tL_starsRevenueStatus.available_balance) == null || !tL_starsRevenueStatus.withdrawal_enabled) ? 0L : starsAmount.amount)), (TLRPC.TL_error) obj2);
                break;
            case 5:
                p pVar = (p) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (wallettransaction == null) {
                    c.m("emulate disable backup, no transaction: ".concat(str2 != null ? str2 : "NULL_ERROR"));
                    if (str2 == null) {
                        str2 = "NULL_ERROR";
                    }
                    pVar.a(null, str2);
                    break;
                } else {
                    pVar.a(Long.valueOf(wallettransaction.fee), null);
                    break;
                }
            case 6:
                j95 j95Var = (j95) obj3;
                TL_wallet.walletStakingInfo walletstakinginfo = (TL_wallet.walletStakingInfo) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                j95Var.d = -1;
                if (walletstakinginfo != null) {
                    j95Var.l(walletstakinginfo);
                    break;
                } else if (tL_error2 != null) {
                    zf4.d("wallet staking: getStakingInfo " + tL_error2.text);
                    if ("WALLET_STAKING_DISABLED".equals(tL_error2.text) || "WALLET_CREATING".equals(tL_error2.text) || "WALLET_UNAVAILABLE".equals(tL_error2.text)) {
                        j95Var.l(null);
                        break;
                    }
                }
                break;
            case 7:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((j85) obj3).a((tL_error3 == null && (((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue)) ? null : cb5.z(tL_error3, "closeSession"));
                break;
            case 8:
                cb5 cb5Var = (cb5) obj3;
                TL_wallet.tonConnectSessions tonconnectsessions = (TL_wallet.tonConnectSessions) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                c cVar = cb5Var.b;
                ArrayList arrayList16 = cb5Var.d;
                cb5Var.e = -1;
                if (tL_error4 != null || tonconnectsessions == null) {
                    cb5.z(tL_error4, "getSessions");
                    cVar.W();
                    break;
                } else {
                    arrayList16.clear();
                    ArrayList<TL_wallet.tonConnectSession> arrayList17 = tonconnectsessions.sessions;
                    if (arrayList17 != null) {
                        arrayList16.addAll(arrayList17);
                    }
                    cVar.W();
                    break;
                }
            case 9:
                ((vb5) obj3).b0((ArrayList) obj, (kjc) obj2);
                break;
            case 10:
                ((ArrayList) obj).add(zhc.j(-1, ((ek5) obj3).P1));
                break;
            case 11:
                dl5 dl5Var = (dl5) obj3;
                ArrayList arrayList18 = (ArrayList) obj;
                ArrayList arrayList19 = new ArrayList(0);
                dl5Var.c = arrayList19;
                arrayList19.addAll(kl5.a(dl5Var.a).f);
                if (!dl5Var.c.isEmpty()) {
                    for (int i22 = 0; i22 < dl5Var.c.size(); i22++) {
                        String str3 = (String) dl5Var.c.get(i22);
                        if (str3.startsWith("#") || str3.startsWith("$")) {
                            arrayList18.add(zhc.c(i22 + 1, str3.startsWith("$") ? R.drawable.menu_cashtag : R.drawable.menu_hashtag, str3.substring(1)));
                        }
                    }
                    arrayList18.add(zhc.c(0, R.drawable.msg_clear_recent, fi6.M0(2131752048, null)));
                    break;
                }
                break;
            case 12:
                ll5 ll5Var = (ll5) obj3;
                ArrayList arrayList20 = (ArrayList) obj;
                ArrayList arrayList21 = ll5Var.R;
                boolean z3 = ll5Var.S && (mfbVar = ll5Var.T) != null && mfbVar.i.size() > 0;
                if (z3) {
                    mfb mfbVar2 = ll5Var.T;
                    int i23 = kj7.b;
                    zhc M6 = zhc.M(kj7.class);
                    M6.H = mfbVar2;
                    arrayList20.add(M6);
                }
                ll5Var.U = z3;
                while (b4 < arrayList21.size()) {
                    int i24 = b4 + 1;
                    xa7 xa7Var = (xa7) arrayList21.get(b4);
                    zhc zhcVar = new zhc(33);
                    zhcVar.d = i24;
                    zhcVar.H = xa7Var;
                    arrayList20.add(zhcVar);
                    b4 = i24;
                }
                if (ll5Var.V || !ll5Var.Y) {
                    arrayList20.add(zhc.q(-2, 1));
                    arrayList20.add(zhc.q(-3, 1));
                    arrayList20.add(zhc.q(-4, 1));
                }
                if (!ll5Var.U && z3) {
                    bm.f3(new ub5(ll5Var, b3));
                    break;
                }
                break;
            case 13:
                m06 m06Var = (m06) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Bitmap bitmap2 = (Bitmap) obj2;
                q06 q06Var = m06Var.L;
                q06Var.f.setAlpha(1.0f);
                if (q06Var.u) {
                    m06Var.d = bitmap;
                }
                f55 f55Var = q06Var.n;
                if (f55Var != null) {
                    f55Var.c(bitmap2);
                    em0.d(q06Var.n, m06Var);
                    ViewGroup viewGroup = q06Var.H;
                    if (viewGroup != null) {
                        viewGroup.invalidate();
                        break;
                    }
                }
                break;
            case 14:
                sc6 sc6Var = (sc6) obj3;
                TL_aicompose.Tones tones = (TL_aicompose.Tones) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                sc6Var.c();
                if (tones instanceof TL_aicompose.TL_tones) {
                    TL_aicompose.TL_tones tL_tones = (TL_aicompose.TL_tones) tones;
                    ij7.s1(sc6Var.b).k4(tL_tones.users, false);
                    e S = LaunchActivity.S();
                    if (S != null && !tL_tones.tones.isEmpty()) {
                        new f0(S.getContext(), tL_tones.tones.get(0), S.getResourceProvider()).show();
                        break;
                    }
                } else if (tL_error5 != null) {
                    if ("AICOMPOSE_TONE_SLUG_INVALID".equalsIgnoreCase(tL_error5.text)) {
                        zu2.u(null, 2131754971, sc6.d(), R.raw.error, 36);
                        break;
                    } else {
                        sc6.d().g0(tL_error5, false);
                        break;
                    }
                }
                break;
            case 15:
                kj6 kj6Var = (kj6) obj3;
                ArrayList arrayList22 = (ArrayList) obj;
                String M04 = fi6.M0(2131752673, null);
                String M05 = fi6.M0(2131752667, null);
                zhc zhcVar2 = new zhc(2);
                zhcVar2.m = M04;
                zhcVar2.p = M05;
                zhcVar2.k = R.raw.biz_map;
                arrayList22.add(zhcVar2);
                arrayList22.add(zhc.k(kj6Var.d));
                arrayList22.add(zhc.E(null));
                zhc i25 = zhc.i(1, fi6.M0(2131752666, null));
                i25.N(kj6Var.x != null);
                arrayList22.add(i25);
                if (kj6Var.x != null) {
                    arrayList22.add(zhc.k(kj6Var.f));
                }
                arrayList22.add(zhc.E(null));
                if (kj6Var.w != null && (kj6Var.x != null || !TextUtils.isEmpty(kj6Var.y))) {
                    z2 = true;
                }
                kj6Var.G = z2;
                if (z2) {
                    zhc e2 = zhc.e(2, fi6.M0(2131752671, null));
                    e2.s = true;
                    arrayList22.add(e2);
                    arrayList22.add(zhc.E(null));
                }
                kj6Var.a0(true);
                break;
            case 16:
                vm6 vm6Var = (vm6) obj3;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                io6 io6Var = vm6Var.Q;
                vm6Var.J = false;
                if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
                    vm6Var.n();
                    io6Var.M1(false, true);
                    vm6Var.postDelayed(new x76(vm6Var, auth_authorization, b2), 150L);
                    break;
                } else {
                    io6Var.z1(false, true);
                    if (tL_error6.text.contains("PHONE_NUMBER_INVALID")) {
                        io6Var.A1(fi6.M0(2131745710, null), fi6.M0(2131748900, "InvalidPhoneNumber"));
                        break;
                    } else if (!tL_error6.text.contains("PHONE_CODE_EMPTY") && !tL_error6.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error6.text.contains("PHONE_CODE_EXPIRED")) {
                            vm6Var.c(true);
                            io6Var.L1(0, true, null, true);
                            io6Var.A1(fi6.M0(2131745710, null), fi6.M0(2131751980, "CodeExpired"));
                            break;
                        } else if (tL_error6.text.contains("FIRSTNAME_INVALID")) {
                            io6Var.A1(fi6.M0(2131745710, null), fi6.M0(2131748903, "InvalidFirstName"));
                            break;
                        } else if (tL_error6.text.contains("LASTNAME_INVALID")) {
                            io6Var.A1(fi6.M0(2131745710, null), fi6.M0(2131748901, "InvalidLastName"));
                            break;
                        } else {
                            io6Var.A1(fi6.M0(2131745710, null), tL_error6.text);
                            break;
                        }
                    } else {
                        io6Var.A1(fi6.M0(2131745710, null), fi6.M0(2131748904, "InvalidCode"));
                        break;
                    }
                }
                break;
            case 17:
                my6 my6Var = (my6) obj3;
                TLRPC.contacts_TopPeers contacts_toppeers = (TLRPC.contacts_TopPeers) obj;
                if (contacts_toppeers instanceof TLRPC.TL_contacts_topPeers) {
                    TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) contacts_toppeers;
                    my6Var.getMessagesController().k4(tL_contacts_topPeers.users, false);
                    my6Var.getMessagesController().d4(tL_contacts_topPeers.chats, false);
                    int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    for (int i26 = 0; i26 < tL_contacts_topPeers.categories.size(); i26++) {
                        TLRPC.TL_topPeerCategoryPeers tL_topPeerCategoryPeers = tL_contacts_topPeers.categories.get(i26);
                        TLRPC.TopPeerCategory topPeerCategory = tL_topPeerCategoryPeers.category;
                        boolean z4 = topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsInline;
                        ArrayList<TLRPC.TL_topPeer> arrayList23 = tL_topPeerCategoryPeers.peers;
                        if (z4) {
                            my6Var.k1 = arrayList23;
                            my6Var.getUserConfig().F = currentTimeMillis;
                        } else if (topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsApp) {
                            my6Var.m1 = arrayList23;
                            my6Var.getUserConfig().H = currentTimeMillis;
                        } else if (topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsGuestChat) {
                            my6Var.l1 = arrayList23;
                            my6Var.getUserConfig().G = currentTimeMillis;
                        } else {
                            my6Var.j1 = arrayList23;
                            long e3 = my6Var.getUserConfig().e();
                            int i27 = 0;
                            while (true) {
                                if (i27 < my6Var.j1.size()) {
                                    if (((TLRPC.TL_topPeer) my6Var.j1.get(i27)).peer.user_id == e3) {
                                        my6Var.j1.remove(i27);
                                    } else {
                                        i27++;
                                    }
                                }
                            }
                            my6Var.getUserConfig().E = (int) (System.currentTimeMillis() / 1000);
                        }
                    }
                    my6Var.getUserConfig().u(false);
                    my6Var.o();
                    my6Var.getNotificationCenter().k(84, new Object[0]);
                    my6Var.getNotificationCenter().k(85, new Object[0]);
                    my6Var.getNotificationCenter().k(86, new Object[0]);
                    my6Var.getNotificationCenter().k(87, new Object[0]);
                    my6Var.getMessagesStorage().a.b(new lo6(my6Var, tL_contacts_topPeers, b3));
                    break;
                } else if (contacts_toppeers instanceof TLRPC.TL_contacts_topPeersDisabled) {
                    my6Var.getUserConfig().W = false;
                    my6Var.getUserConfig().s = (int) (System.currentTimeMillis() / 1000);
                    my6Var.getUserConfig().u(false);
                    my6Var.H();
                    break;
                }
                break;
            case 18:
                f58 f58Var = (f58) obj3;
                f58Var.A0 = ((Integer) obj).intValue();
                f58Var.B0 = ((Integer) obj2).intValue();
                bm.g3(new z97(f58Var, b4), 60L);
                break;
            case 19:
                fw2 fw2Var = (fw2) obj3;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                if (((TLRPC.TL_error) obj2) == null && messages_messages != null && (arrayList5 = messages_messages.messages) != null && !arrayList5.isEmpty()) {
                    i4 = messages_messages.messages.get(0).id;
                }
                bm.f3(new vg7(fw2Var, i4, (byte) 1));
                break;
            case 20:
                xp2 xp2Var = (xp2) obj3;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                if (tL_error7 != null) {
                    xp2Var.a(null, tL_error7);
                    break;
                } else {
                    xp2Var.a(new TLRPC.TL_boolTrue(), null);
                    break;
                }
            case 21:
                m81 m81Var = (m81) obj3;
                TL_account.WebBrowserSettings webBrowserSettings = (TL_account.WebBrowserSettings) obj;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj2;
                if (webBrowserSettings instanceof TL_account.TL_webBrowserSettings) {
                    TL_account.TL_webBrowserSettings tL_webBrowserSettings = (TL_account.TL_webBrowserSettings) webBrowserSettings;
                    m81Var.a(Boolean.FALSE, tL_webBrowserSettings, Long.valueOf(tL_webBrowserSettings.hash), Boolean.TRUE);
                    break;
                } else if (webBrowserSettings instanceof TL_account.TL_webBrowserSettingsNotModified) {
                    Object obj8 = Boolean.TRUE;
                    m81Var.a(obj8, null, 0L, obj8);
                    break;
                } else {
                    zf4.d("getting web settings error ".concat(tL_error8 != null ? tL_error8.code + " " + tL_error8.text : ""));
                    Object obj9 = Boolean.FALSE;
                    if (tL_error8 != null && ((i3 = tL_error8.code) == -2000 || i3 == -2001)) {
                        z = false;
                    }
                    m81Var.a(obj9, null, 0L, Boolean.valueOf(z));
                    break;
                }
            case 22:
                ((ArrayList) obj).add(zhc.k(((ur7) obj3).P1));
                break;
            case 23:
                final pt7 pt7Var = (pt7) obj3;
                final long longValue = ((Long) obj).longValue();
                q06 K = q06.K(pt7Var, (View) obj2);
                K.Z(vxb.Y(bm.M(16.0f), pt7Var.getThemedColor(vxb.X5)));
                K.s = (short) 51;
                K.Y(5);
                K.b(R.drawable.msg_message, fi6.M0(2131747922, null), new Runnable() { // from class: mt7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b4;
                        long j3 = longValue;
                        pt7 pt7Var2 = pt7Var;
                        switch (b5) {
                            case 0:
                                pt7Var2.j0(j3);
                                break;
                            default:
                                pt7Var2.h0(j3);
                                break;
                        }
                    }
                }, false);
                String M06 = fi6.M0(2131747453, null);
                final byte b5 = true ? (byte) 1 : (byte) 0;
                K.b(R.drawable.msg_viewintopic, M06, new Runnable() { // from class: mt7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b52 = b5;
                        long j3 = longValue;
                        pt7 pt7Var2 = pt7Var;
                        switch (b52) {
                            case 0:
                                pt7Var2.j0(j3);
                                break;
                            default:
                                pt7Var2.h0(j3);
                                break;
                        }
                    }
                }, false);
                K.c0();
                break;
            case 24:
                r08 r08Var = (r08) obj3;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                TextView textView = r08Var.W1;
                r08Var.a2 = null;
                if (wallettransaction2 != null) {
                    long j3 = wallettransaction2.fee;
                    if (j3 > 0) {
                        r08Var.b2 = j3;
                        textView.setText(fi6.a0(null, null, 2131749547, s18.n(j3)));
                        if (!r08Var.g2) {
                            r08Var.g2 = false;
                            bm.r(r08Var.h2);
                            r08Var.Y1.setLoading(false);
                            r08Var.V0();
                            break;
                        }
                    }
                }
                textView.setVisibility(8);
                if (!r08Var.g2) {
                }
                break;
            case 25:
                ((e28) obj3).c0((ArrayList) obj);
                break;
            case 26:
                g28 g28Var = (g28) obj3;
                ArrayList arrayList24 = (ArrayList) obj;
                ArrayList arrayList25 = g28Var.b;
                String M07 = fi6.M0(2131752727, null);
                zhc zhcVar3 = new zhc(9);
                zhcVar3.d = -1;
                zhcVar3.m = M07;
                zhcVar3.N(g28Var.r);
                arrayList24.add(zhcVar3);
                arrayList24.add(zhc.E(null));
                if (g28Var.r) {
                    for (int i28 = 0; i28 < arrayList25.size(); i28++) {
                        if (i28 > 0) {
                            arrayList24.add(zhc.E(null));
                        }
                        d28 d28Var = (d28) arrayList25.get(i28);
                        if (!g28Var.a0()) {
                            int i29 = i28 * 3;
                            arrayList24.add(zhc.f(fi6.M0(2131752726, null), d28.a(d28Var.a), i29));
                            arrayList24.add(zhc.f(fi6.M0(2131752732, null), d28.a(d28Var.b), i29 + 1));
                            zhc e4 = zhc.e(i29 + 2, fi6.M0(2131745963, null));
                            e4.s = true;
                            arrayList24.add(e4);
                        }
                    }
                    if (g28Var.b0()) {
                        arrayList24.add(zhc.E(null));
                        zhc c2 = zhc.c(-2, R.drawable.menu_premium_clock_add, fi6.M0(2131752733, null));
                        c2.r = true;
                        arrayList24.add(c2);
                    }
                    arrayList24.add(zhc.E(fi6.M0(2131752728, null)));
                    break;
                }
                break;
            case 27:
                o58 o58Var = (o58) obj3;
                o58Var.U(o58Var.a0((TLRPC.MessageMedia) obj, (TL_stories.MediaArea) obj2));
                break;
            case 28:
                ((mlb) obj3).R(((Float) obj2).floatValue(), (Bitmap) obj);
                break;
            default:
                ar8 ar8Var = (ar8) obj3;
                f55 f55Var2 = ar8Var.G;
                Bitmap bitmap3 = (Bitmap) obj2;
                ar8Var.s = (Bitmap) obj;
                Paint paint = new Paint(1);
                ar8Var.x = paint;
                Bitmap bitmap4 = ar8Var.s;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap4, tileMode, tileMode);
                ar8Var.w = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                bm.i(colorMatrix, vxb.I.o() ? 0.05f : 0.25f);
                bm.h(colorMatrix, vxb.I.o() ? -0.02f : -0.04f);
                ar8Var.x.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                ar8Var.y = new Matrix();
                f55Var2.c(bitmap3);
                em0.d(f55Var2, ar8Var.c);
                ar8Var.H.d();
                break;
        }
    }

    public /* synthetic */ ey4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
