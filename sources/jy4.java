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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jy4 implements vmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jy4(c cVar, p pVar) {
        this.a = (byte) 5;
        this.b = pVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0197  */
    @Override // vmc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        cnc cncVar;
        float f;
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i2;
        CharSequence charSequence;
        ArrayList arrayList3;
        ArrayList arrayList4;
        xk0 xk0Var;
        float f2;
        TL_stars.StarsAmount starsAmount;
        sfb sfbVar;
        ArrayList<TLRPC.Message> arrayList5;
        int i3;
        byte b = this.a;
        byte b2 = 20;
        boolean z = true;
        z = true;
        final byte b3 = 0;
        r14 = 0;
        r14 = 0;
        r14 = 0;
        int i4 = 0;
        r14 = false;
        boolean z2 = false;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ly4 ly4Var = (ly4) obj3;
                if (obj != null && ly4Var.k1 == null && (obj instanceof wu6) && (cncVar = ly4Var.l1) != null) {
                    cncVar.a((wu6) obj);
                    break;
                }
                break;
            case 1:
                h05 h05Var = (h05) obj3;
                TL_payments.StarGiftActiveAuctions starGiftActiveAuctions = (TL_payments.StarGiftActiveAuctions) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (starGiftActiveAuctions != null && tL_error == null && (starGiftActiveAuctions instanceof TL_payments.TL_starGiftActiveAuctions)) {
                    TL_payments.TL_starGiftActiveAuctions tL_starGiftActiveAuctions = (TL_payments.TL_starGiftActiveAuctions) starGiftActiveAuctions;
                    h05Var.getMessagesController().k4(tL_starGiftActiveAuctions.users, false);
                    h05Var.getMessagesController().d4(tL_starGiftActiveAuctions.chats, false);
                    ArrayList<TL_stars.TL_StarGiftActiveAuctionState> arrayList6 = tL_starGiftActiveAuctions.auctions;
                    int size = arrayList6.size();
                    int i5 = 0;
                    while (i5 < size) {
                        TL_stars.TL_StarGiftActiveAuctionState tL_StarGiftActiveAuctionState = arrayList6.get(i5);
                        i5++;
                        TL_stars.TL_StarGiftActiveAuctionState tL_StarGiftActiveAuctionState2 = tL_StarGiftActiveAuctionState;
                        h05Var.a(tL_StarGiftActiveAuctionState2.gift, tL_StarGiftActiveAuctionState2.state, tL_StarGiftActiveAuctionState2.user_state);
                    }
                    break;
                }
                break;
            case 2:
                w25 w25Var = (w25) obj3;
                ArrayList arrayList7 = (ArrayList) obj;
                ((vjc) obj2).G = true;
                if (w25Var.f2) {
                    arrayList7.add(kic.F(bm.M(8.0f) + a.getCurrentActionBarHeight()));
                    if (TextUtils.isEmpty(w25Var.g2)) {
                        TLRPC.UserFull Y1 = oj7.s1(w25Var.a).Y1(ilc.h(w25Var.a).e());
                        if (Y1 == null) {
                            oj7.s1(w25Var.a).f3(ilc.h(w25Var.a).f(), 0, true, null);
                        }
                        if (w25Var.R1 != null) {
                            int size2 = arrayList7.size();
                            if (w25Var.R1.b) {
                                lp2 lp2Var = w25Var.S1;
                                if (lp2Var == null) {
                                    f = 8.0f;
                                    lp2Var = w25Var.V0(R.drawable.filled_gift_send, gyb.u0(gyb.xi, w25Var.H0));
                                    w25Var.S1 = lp2Var;
                                } else {
                                    f = 8.0f;
                                }
                                String M0 = ki6.M0(2131750056, null);
                                int i6 = t25.b;
                                f2 = 56.0f;
                                kic M = kic.M(t25.class);
                                M.d = -97;
                                M.l = lp2Var;
                                M.m = M0;
                                M.n = null;
                                arrayList7.add(M);
                            } else {
                                f = 8.0f;
                                f2 = 56.0f;
                            }
                            u25 u25Var = w25Var.R1;
                            if (u25Var.c) {
                                int i7 = u25Var.d;
                                String G = i7 > 0 ? ki6.G(i7, "Gift2ExportTONUnlocksIn", new Object[0]) : null;
                                if (oj7.s1(w25Var.a).n4.w0.f) {
                                    if (w25Var.T1 == null) {
                                        w25Var.T1 = w25Var.V0(R.drawable.filled_wallet_move, gyb.u0(gyb.xi, w25Var.H0));
                                    }
                                    String y = c.D(w25Var.a).y();
                                    if (G == null && y != null && y.length() >= 20) {
                                        int u0 = gyb.u0(gyb.l5, w25Var.H0);
                                        int length = y.length();
                                        int i8 = length - 8;
                                        int i9 = length - 4;
                                        String[] strArr = {y.substring(0, 4), y.substring(4, 8), y.substring(8, 10).concat(y.substring(length - 10, i8)), y.substring(i8, i9), y.substring(i9, length)};
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                        int i10 = 0;
                                        while (i10 < 5) {
                                            int length2 = spannableStringBuilder.length();
                                            spannableStringBuilder.append((CharSequence) strArr[i10]);
                                            spannableStringBuilder.setSpan(new p25(u0, i10 == 2), length2, spannableStringBuilder.length(), 33);
                                            i10++;
                                        }
                                        G = spannableStringBuilder;
                                    }
                                    lp2 lp2Var2 = w25Var.T1;
                                    String M02 = ki6.M0(2131750053, null);
                                    int i11 = t25.b;
                                    kic M2 = kic.M(t25.class);
                                    M2.d = -98;
                                    M2.l = lp2Var2;
                                    M2.m = M02;
                                    M2.n = G;
                                    arrayList7.add(M2);
                                } else {
                                    lp2 lp2Var3 = w25Var.U1;
                                    if (lp2Var3 == null) {
                                        lp2Var3 = w25Var.V0(R.drawable.fragment, -16777216);
                                        w25Var.U1 = lp2Var3;
                                    }
                                    String M03 = ki6.M0(2131749927, null);
                                    int i12 = t25.b;
                                    kic M3 = kic.M(t25.class);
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
                        if (!w25Var.O1 && w25Var.Q1 == null && w25Var.R1 == null && Y1 != null && Y1.birthday == null) {
                            kic c = kic.c(1, R.drawable.menu_birthday, ki6.M0(2131749314, null));
                            c.r = true;
                            arrayList7.add(c);
                            i += bm.M(50.0f);
                        }
                        if (w25Var.P1 != null) {
                            arrayList = arrayList7;
                            i = i + w25Var.U0(arrayList, 2, ki6.M0(2131753697, null), w25Var.P1.c, null) + w25Var.U0(arrayList, 3, ki6.M0(2131753690, null), w25Var.P1.b, null) + w25Var.U0(arrayList, 4, ki6.M0(2131753691, null), w25Var.P1.d, null);
                        } else {
                            arrayList = arrayList7;
                        }
                        TLRPC.User f3 = ilc.h(w25Var.a).f();
                        if (!w25Var.O1 && w25Var.Q1 == null && w25Var.R1 == null && f3 != null) {
                            ArrayList arrayList8 = new ArrayList(1);
                            arrayList8.add(f3);
                            i += w25Var.U0(arrayList, 5, ki6.M0(2131750048, null), arrayList8, ki6.M0(2131750049, null));
                        }
                        oj7 s1 = oj7.s1(w25Var.a);
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = w25Var.a2;
                        int size3 = arrayList10.size();
                        int i13 = 0;
                        while (i13 < size3) {
                            Object obj4 = arrayList10.get(i13);
                            i13++;
                            TLRPC.User X1 = s1.X1(Long.valueOf(((TLRPC.TL_topPeer) obj4).peer.user_id));
                            if (X1 != null && !X1.self && !wlc.z(X1)) {
                                long j = X1.id;
                                xk0 xk0Var2 = w25Var.P1;
                                if (xk0Var2 == null || !xk0Var2.a(j)) {
                                    arrayList9.add(X1);
                                }
                            }
                        }
                        if (!w25Var.V1.isEmpty()) {
                            HashSet hashSet = new HashSet();
                            int size4 = arrayList9.size();
                            int i14 = 0;
                            while (i14 < size4) {
                                Object obj5 = arrayList9.get(i14);
                                i14++;
                                hashSet.add(Long.valueOf(((TLRPC.User) obj5).id));
                            }
                            ArrayList arrayList11 = w25Var.X1;
                            int size5 = arrayList11.size();
                            int i15 = 0;
                            while (i15 < size5) {
                                Object obj6 = arrayList11.get(i15);
                                i15++;
                                hashSet.add(Long.valueOf(((TLRPC.TL_contact) obj6).user_id));
                            }
                            ArrayList arrayList12 = new ArrayList();
                            for (TLRPC.User user : w25Var.V1.values()) {
                                if (!hashSet.contains(Long.valueOf(user.id))) {
                                    arrayList12.add(user);
                                }
                            }
                            i += w25Var.U0(arrayList, 7, null, arrayList12, null);
                        }
                        ArrayList arrayList13 = arrayList9;
                        int U0 = i + w25Var.U0(arrayList, 6, ki6.M0(2131749428, null), arrayList9, null);
                        long e = ilc.h(w25Var.a).e();
                        int i16 = 0;
                        while (i16 < w25Var.Z1.size()) {
                            String str = (String) w25Var.Z1.get(i16);
                            ArrayList arrayList14 = (ArrayList) w25Var.Y1.get(str);
                            if (arrayList14 == null) {
                                arrayList3 = arrayList13;
                                arrayList4 = arrayList;
                            } else {
                                arrayList13.clear();
                                int size6 = arrayList14.size();
                                int i17 = 0;
                                while (i17 < size6) {
                                    Object obj7 = arrayList14.get(i17);
                                    i17++;
                                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj7;
                                    long j2 = tL_contact.user_id;
                                    if (j2 != e && ((xk0Var = w25Var.P1) == null || !xk0Var.a(j2))) {
                                        TLRPC.User X12 = s1.X1(Long.valueOf(tL_contact.user_id));
                                        if (X12 != null) {
                                            arrayList13.add(X12);
                                        }
                                    }
                                }
                                arrayList3 = arrayList13;
                                int U02 = w25Var.U0(arrayList, i16 + 8, str.toUpperCase(), arrayList3, null);
                                arrayList4 = arrayList;
                                U0 += U02;
                            }
                            i16++;
                            arrayList = arrayList4;
                            arrayList13 = arrayList3;
                        }
                        arrayList2 = arrayList;
                        i2 = U0;
                        charSequence = null;
                    } else {
                        if (w25Var.b2.isEmpty() && w25Var.c2.isEmpty()) {
                            if (w25Var.h2 >= 0) {
                                int d1 = w25.d1(null, arrayList7);
                                for (int i18 = 0; i18 < 3; i18++) {
                                    arrayList7.add(kic.q(i18, 6));
                                }
                                i2 = bm.M(168.0f) + d1;
                            } else {
                                arrayList7.add(j32.i(ki6.M0(2131745447, null), ki6.M0(2131747813, null)));
                                i2 = bm.M(200.0f);
                            }
                            arrayList2 = arrayList7;
                        } else {
                            int U03 = w25Var.U0(arrayList7, 1, null, w25Var.b2, null);
                            boolean isEmpty = w25Var.b2.isEmpty();
                            ArrayList arrayList15 = w25Var.c2;
                            int i19 = 0;
                            for (int i20 = 0; i20 < arrayList15.size(); i20++) {
                                if (i20 == 0 && isEmpty) {
                                    i19 += w25.d1(null, arrayList7);
                                }
                                TLRPC.Chat chat = (TLRPC.Chat) arrayList15.get(i20);
                                int i21 = q25.b;
                                kic M4 = kic.M(q25.class);
                                M4.d = 1;
                                M4.y = -chat.id;
                                M4.H = chat;
                                arrayList7.add(M4);
                                i19 += bm.M(56.0f);
                            }
                            i2 = U03 + i19;
                            arrayList2 = arrayList7;
                        }
                        f = 8.0f;
                        charSequence = null;
                    }
                    arrayList2.add(kic.E(charSequence));
                    int M5 = bm.M(12.0f) + i2;
                    int measuredHeight = w25Var.j1.getMeasuredHeight();
                    if (measuredHeight <= 0) {
                        measuredHeight = bm.q.y;
                    }
                    arrayList2.add(kic.F(Math.max(0, bm.M(2.0f) + (((measuredHeight - bm.m) - (bm.M(f) + a.getCurrentActionBarHeight())) - M5))));
                    break;
                }
                break;
            case 3:
                ((s35) obj3).T0((ArrayList) obj, (vjc) obj2);
                break;
            case 4:
                TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus = (TLRPC.TL_starsRevenueStatus) obj;
                ((h18) obj3).a(Long.valueOf(Math.max(0L, (tL_starsRevenueStatus == null || (starsAmount = tL_starsRevenueStatus.available_balance) == null || !tL_starsRevenueStatus.withdrawal_enabled) ? 0L : starsAmount.amount)), (TLRPC.TL_error) obj2);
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
                o95 o95Var = (o95) obj3;
                TL_wallet.walletStakingInfo walletstakinginfo = (TL_wallet.walletStakingInfo) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                o95Var.d = -1;
                if (walletstakinginfo != null) {
                    o95Var.l(walletstakinginfo);
                    break;
                } else if (tL_error2 != null) {
                    cg4.d("wallet staking: getStakingInfo " + tL_error2.text);
                    if ("WALLET_STAKING_DISABLED".equals(tL_error2.text) || "WALLET_CREATING".equals(tL_error2.text) || "WALLET_UNAVAILABLE".equals(tL_error2.text)) {
                        o95Var.l(null);
                        break;
                    }
                }
                break;
            case 7:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((o85) obj3).a((tL_error3 == null && (((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue)) ? null : ib5.z(tL_error3, "closeSession"));
                break;
            case 8:
                ib5 ib5Var = (ib5) obj3;
                TL_wallet.tonConnectSessions tonconnectsessions = (TL_wallet.tonConnectSessions) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                c cVar = ib5Var.b;
                ArrayList arrayList16 = ib5Var.d;
                ib5Var.e = -1;
                if (tL_error4 != null || tonconnectsessions == null) {
                    ib5.z(tL_error4, "getSessions");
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
                ((ac5) obj3).b0((ArrayList) obj, (vjc) obj2);
                break;
            case 10:
                ((ArrayList) obj).add(kic.j(-1, ((jk5) obj3).P1));
                break;
            case 11:
                il5 il5Var = (il5) obj3;
                ArrayList arrayList18 = (ArrayList) obj;
                ArrayList arrayList19 = new ArrayList(0);
                il5Var.c = arrayList19;
                arrayList19.addAll(pl5.a(il5Var.a).f);
                if (!il5Var.c.isEmpty()) {
                    for (int i22 = 0; i22 < il5Var.c.size(); i22++) {
                        String str3 = (String) il5Var.c.get(i22);
                        if (str3.startsWith("#") || str3.startsWith("$")) {
                            arrayList18.add(kic.c(i22 + 1, str3.startsWith("$") ? R.drawable.menu_cashtag : R.drawable.menu_hashtag, str3.substring(1)));
                        }
                    }
                    arrayList18.add(kic.c(0, R.drawable.msg_clear_recent, ki6.M0(2131752048, null)));
                    break;
                }
                break;
            case 12:
                ql5 ql5Var = (ql5) obj3;
                ArrayList arrayList20 = (ArrayList) obj;
                ArrayList arrayList21 = ql5Var.R;
                boolean z3 = ql5Var.S && (sfbVar = ql5Var.T) != null && sfbVar.i.size() > 0;
                if (z3) {
                    sfb sfbVar2 = ql5Var.T;
                    int i23 = qj7.b;
                    kic M6 = kic.M(qj7.class);
                    M6.H = sfbVar2;
                    arrayList20.add(M6);
                }
                ql5Var.U = z3;
                while (b3 < arrayList21.size()) {
                    int i24 = b3 + 1;
                    db7 db7Var = (db7) arrayList21.get(b3);
                    kic kicVar = new kic(33);
                    kicVar.d = i24;
                    kicVar.H = db7Var;
                    arrayList20.add(kicVar);
                    b3 = i24;
                }
                if (ql5Var.V || !ql5Var.Y) {
                    arrayList20.add(kic.q(-2, 1));
                    arrayList20.add(kic.q(-3, 1));
                    arrayList20.add(kic.q(-4, 1));
                }
                if (!ql5Var.U && z3) {
                    bm.f3(new ra5(ql5Var, (byte) 13));
                    break;
                }
                break;
            case 13:
                r06 r06Var = (r06) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Bitmap bitmap2 = (Bitmap) obj2;
                v06 v06Var = r06Var.L;
                v06Var.f.setAlpha(1.0f);
                if (v06Var.u) {
                    r06Var.d = bitmap;
                }
                k55 k55Var = v06Var.n;
                if (k55Var != null) {
                    k55Var.c(bitmap2);
                    em0.d(v06Var.n, r06Var);
                    ViewGroup viewGroup = v06Var.H;
                    if (viewGroup != null) {
                        viewGroup.invalidate();
                        break;
                    }
                }
                break;
            case 14:
                xc6 xc6Var = (xc6) obj3;
                TL_aicompose.Tones tones = (TL_aicompose.Tones) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                xc6Var.c();
                if (tones instanceof TL_aicompose.TL_tones) {
                    TL_aicompose.TL_tones tL_tones = (TL_aicompose.TL_tones) tones;
                    oj7.s1(xc6Var.b).k4(tL_tones.users, false);
                    e S = LaunchActivity.S();
                    if (S != null && !tL_tones.tones.isEmpty()) {
                        new f0(S.getContext(), tL_tones.tones.get(0), S.getResourceProvider()).show();
                        break;
                    }
                } else if (tL_error5 != null) {
                    if ("AICOMPOSE_TONE_SLUG_INVALID".equalsIgnoreCase(tL_error5.text)) {
                        zu2.u(null, 2131754971, xc6.d(), R.raw.error, 36);
                        break;
                    } else {
                        xc6.d().g0(tL_error5, false);
                        break;
                    }
                }
                break;
            case 15:
                pj6 pj6Var = (pj6) obj3;
                ArrayList arrayList22 = (ArrayList) obj;
                String M04 = ki6.M0(2131752673, null);
                String M05 = ki6.M0(2131752667, null);
                kic kicVar2 = new kic(2);
                kicVar2.m = M04;
                kicVar2.p = M05;
                kicVar2.k = R.raw.biz_map;
                arrayList22.add(kicVar2);
                arrayList22.add(kic.k(pj6Var.d));
                arrayList22.add(kic.E(null));
                kic i25 = kic.i(1, ki6.M0(2131752666, null));
                i25.N(pj6Var.x != null);
                arrayList22.add(i25);
                if (pj6Var.x != null) {
                    arrayList22.add(kic.k(pj6Var.f));
                }
                arrayList22.add(kic.E(null));
                if (pj6Var.w != null && (pj6Var.x != null || !TextUtils.isEmpty(pj6Var.y))) {
                    z2 = true;
                }
                pj6Var.G = z2;
                if (z2) {
                    kic e2 = kic.e(2, ki6.M0(2131752671, null));
                    e2.s = true;
                    arrayList22.add(e2);
                    arrayList22.add(kic.E(null));
                }
                pj6Var.a0(true);
                break;
            case 16:
                an6 an6Var = (an6) obj3;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                no6 no6Var = an6Var.Q;
                an6Var.J = false;
                if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
                    an6Var.n();
                    no6Var.M1(false, true);
                    an6Var.postDelayed(new d86(an6Var, auth_authorization, b2), 150L);
                    break;
                } else {
                    no6Var.z1(false, true);
                    if (tL_error6.text.contains("PHONE_NUMBER_INVALID")) {
                        no6Var.A1(ki6.M0(2131745710, null), ki6.M0(2131748900, "InvalidPhoneNumber"));
                        break;
                    } else if (!tL_error6.text.contains("PHONE_CODE_EMPTY") && !tL_error6.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error6.text.contains("PHONE_CODE_EXPIRED")) {
                            an6Var.c(true);
                            no6Var.L1(0, true, null, true);
                            no6Var.A1(ki6.M0(2131745710, null), ki6.M0(2131751980, "CodeExpired"));
                            break;
                        } else if (tL_error6.text.contains("FIRSTNAME_INVALID")) {
                            no6Var.A1(ki6.M0(2131745710, null), ki6.M0(2131748903, "InvalidFirstName"));
                            break;
                        } else if (tL_error6.text.contains("LASTNAME_INVALID")) {
                            no6Var.A1(ki6.M0(2131745710, null), ki6.M0(2131748901, "InvalidLastName"));
                            break;
                        } else {
                            no6Var.A1(ki6.M0(2131745710, null), tL_error6.text);
                            break;
                        }
                    } else {
                        no6Var.A1(ki6.M0(2131745710, null), ki6.M0(2131748904, "InvalidCode"));
                        break;
                    }
                }
                break;
            case 17:
                sy6 sy6Var = (sy6) obj3;
                TLRPC.contacts_TopPeers contacts_toppeers = (TLRPC.contacts_TopPeers) obj;
                if (contacts_toppeers instanceof TLRPC.TL_contacts_topPeers) {
                    TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) contacts_toppeers;
                    sy6Var.getMessagesController().k4(tL_contacts_topPeers.users, false);
                    sy6Var.getMessagesController().d4(tL_contacts_topPeers.chats, false);
                    int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    for (int i26 = 0; i26 < tL_contacts_topPeers.categories.size(); i26++) {
                        TLRPC.TL_topPeerCategoryPeers tL_topPeerCategoryPeers = tL_contacts_topPeers.categories.get(i26);
                        TLRPC.TopPeerCategory topPeerCategory = tL_topPeerCategoryPeers.category;
                        boolean z4 = topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsInline;
                        ArrayList<TLRPC.TL_topPeer> arrayList23 = tL_topPeerCategoryPeers.peers;
                        if (z4) {
                            sy6Var.k1 = arrayList23;
                            sy6Var.getUserConfig().F = currentTimeMillis;
                        } else if (topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsApp) {
                            sy6Var.m1 = arrayList23;
                            sy6Var.getUserConfig().H = currentTimeMillis;
                        } else if (topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsGuestChat) {
                            sy6Var.l1 = arrayList23;
                            sy6Var.getUserConfig().G = currentTimeMillis;
                        } else {
                            sy6Var.j1 = arrayList23;
                            long e3 = sy6Var.getUserConfig().e();
                            int i27 = 0;
                            while (true) {
                                if (i27 < sy6Var.j1.size()) {
                                    if (((TLRPC.TL_topPeer) sy6Var.j1.get(i27)).peer.user_id == e3) {
                                        sy6Var.j1.remove(i27);
                                    } else {
                                        i27++;
                                    }
                                }
                            }
                            sy6Var.getUserConfig().E = (int) (System.currentTimeMillis() / 1000);
                        }
                    }
                    sy6Var.getUserConfig().u(false);
                    sy6Var.o();
                    sy6Var.getNotificationCenter().k(84, new Object[0]);
                    sy6Var.getNotificationCenter().k(85, new Object[0]);
                    sy6Var.getNotificationCenter().k(86, new Object[0]);
                    sy6Var.getNotificationCenter().k(87, new Object[0]);
                    sy6Var.getMessagesStorage().a.b(new qo6((Object) sy6Var, (Object) tL_contacts_topPeers, (byte) 12));
                    break;
                } else if (contacts_toppeers instanceof TLRPC.TL_contacts_topPeersDisabled) {
                    sy6Var.getUserConfig().W = false;
                    sy6Var.getUserConfig().s = (int) (System.currentTimeMillis() / 1000);
                    sy6Var.getUserConfig().u(false);
                    sy6Var.H();
                    break;
                }
                break;
            case 18:
                l58 l58Var = (l58) obj3;
                l58Var.A0 = ((Integer) obj).intValue();
                l58Var.B0 = ((Integer) obj2).intValue();
                bm.g3(new da7(l58Var, (byte) 1), 60L);
                break;
            case 19:
                fw2 fw2Var = (fw2) obj3;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                if (((TLRPC.TL_error) obj2) == null && messages_messages != null && (arrayList5 = messages_messages.messages) != null && !arrayList5.isEmpty()) {
                    i4 = messages_messages.messages.get(0).id;
                }
                bm.f3(new bh7(fw2Var, i4, (byte) 1));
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
                    cg4.d("getting web settings error ".concat(tL_error8 != null ? tL_error8.code + " " + tL_error8.text : ""));
                    Object obj9 = Boolean.FALSE;
                    if (tL_error8 != null && ((i3 = tL_error8.code) == -2000 || i3 == -2001)) {
                        z = false;
                    }
                    m81Var.a(obj9, null, 0L, Boolean.valueOf(z));
                    break;
                }
            case 22:
                ((ArrayList) obj).add(kic.k(((as7) obj3).P1));
                break;
            case 23:
                final vt7 vt7Var = (vt7) obj3;
                final long longValue = ((Long) obj).longValue();
                v06 K = v06.K(vt7Var, (View) obj2);
                K.Z(gyb.Y(bm.M(16.0f), vt7Var.getThemedColor(gyb.X5)));
                K.s = (short) 51;
                K.Y(5);
                K.b(R.drawable.msg_message, ki6.M0(2131747922, null), new Runnable() { // from class: st7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        long j3 = longValue;
                        vt7 vt7Var2 = vt7Var;
                        switch (b4) {
                            case 0:
                                vt7Var2.j0(j3);
                                break;
                            default:
                                vt7Var2.h0(j3);
                                break;
                        }
                    }
                }, false);
                String M06 = ki6.M0(2131747453, null);
                final byte b4 = true ? (byte) 1 : (byte) 0;
                K.b(R.drawable.msg_viewintopic, M06, new Runnable() { // from class: st7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b4;
                        long j3 = longValue;
                        vt7 vt7Var2 = vt7Var;
                        switch (b42) {
                            case 0:
                                vt7Var2.j0(j3);
                                break;
                            default:
                                vt7Var2.h0(j3);
                                break;
                        }
                    }
                }, false);
                K.c0();
                break;
            case 24:
                x08 x08Var = (x08) obj3;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                TextView textView = x08Var.W1;
                x08Var.a2 = null;
                if (wallettransaction2 != null) {
                    long j3 = wallettransaction2.fee;
                    if (j3 > 0) {
                        x08Var.b2 = j3;
                        textView.setText(ki6.a0(null, null, 2131749547, y18.n(j3)));
                        if (!x08Var.g2) {
                            x08Var.g2 = false;
                            bm.r(x08Var.h2);
                            x08Var.Y1.setLoading(false);
                            x08Var.V0();
                            break;
                        }
                    }
                }
                textView.setVisibility(8);
                if (!x08Var.g2) {
                }
                break;
            case 25:
                ((m28) obj3).c0((ArrayList) obj);
                break;
            case 26:
                o28 o28Var = (o28) obj3;
                ArrayList arrayList24 = (ArrayList) obj;
                ArrayList arrayList25 = o28Var.b;
                String M07 = ki6.M0(2131752727, null);
                kic kicVar3 = new kic(9);
                kicVar3.d = -1;
                kicVar3.m = M07;
                kicVar3.N(o28Var.r);
                arrayList24.add(kicVar3);
                arrayList24.add(kic.E(null));
                if (o28Var.r) {
                    for (int i28 = 0; i28 < arrayList25.size(); i28++) {
                        if (i28 > 0) {
                            arrayList24.add(kic.E(null));
                        }
                        l28 l28Var = (l28) arrayList25.get(i28);
                        if (!o28Var.a0()) {
                            int i29 = i28 * 3;
                            arrayList24.add(kic.f(ki6.M0(2131752726, null), l28.a(l28Var.a), i29));
                            arrayList24.add(kic.f(ki6.M0(2131752732, null), l28.a(l28Var.b), i29 + 1));
                            kic e4 = kic.e(i29 + 2, ki6.M0(2131745963, null));
                            e4.s = true;
                            arrayList24.add(e4);
                        }
                    }
                    if (o28Var.b0()) {
                        arrayList24.add(kic.E(null));
                        kic c2 = kic.c(-2, R.drawable.menu_premium_clock_add, ki6.M0(2131752733, null));
                        c2.r = true;
                        arrayList24.add(c2);
                    }
                    arrayList24.add(kic.E(ki6.M0(2131752728, null)));
                    break;
                }
                break;
            case 27:
                u58 u58Var = (u58) obj3;
                u58Var.U(u58Var.a0((TLRPC.MessageMedia) obj, (TL_stories.MediaArea) obj2));
                break;
            case 28:
                ((ylb) obj3).R(((Float) obj2).floatValue(), (Bitmap) obj);
                break;
            default:
                gr8 gr8Var = (gr8) obj3;
                k55 k55Var2 = gr8Var.G;
                Bitmap bitmap3 = (Bitmap) obj2;
                gr8Var.s = (Bitmap) obj;
                Paint paint = new Paint(1);
                gr8Var.x = paint;
                Bitmap bitmap4 = gr8Var.s;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap4, tileMode, tileMode);
                gr8Var.w = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                bm.i(colorMatrix, gyb.I.o() ? 0.05f : 0.25f);
                bm.h(colorMatrix, gyb.I.o() ? -0.02f : -0.04f);
                gr8Var.x.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                gr8Var.y = new Matrix();
                k55Var2.c(bitmap3);
                em0.d(k55Var2, gr8Var.c);
                gr8Var.H.d();
                break;
        }
    }

    public /* synthetic */ jy4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
