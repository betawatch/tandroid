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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ox4 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ox4(c cVar, p pVar) {
        this.a = (byte) 5;
        this.b = pVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0197  */
    @Override // fkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        mkc mkcVar;
        float f;
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i2;
        CharSequence charSequence;
        ArrayList arrayList3;
        ArrayList arrayList4;
        rk0 rk0Var;
        float f2;
        TL_stars.StarsAmount starsAmount;
        jdb jdbVar;
        ArrayList<TLRPC.Message> arrayList5;
        int i3;
        byte b = this.a;
        byte b2 = 10;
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
                qx4 qx4Var = (qx4) obj3;
                if (obj != null && qx4Var.k1 == null && (obj instanceof ct6) && (mkcVar = qx4Var.l1) != null) {
                    mkcVar.a((ct6) obj);
                    break;
                }
                break;
            case 1:
                mz4 mz4Var = (mz4) obj3;
                TL_payments.StarGiftActiveAuctions starGiftActiveAuctions = (TL_payments.StarGiftActiveAuctions) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (starGiftActiveAuctions != null && tL_error == null && (starGiftActiveAuctions instanceof TL_payments.TL_starGiftActiveAuctions)) {
                    TL_payments.TL_starGiftActiveAuctions tL_starGiftActiveAuctions = (TL_payments.TL_starGiftActiveAuctions) starGiftActiveAuctions;
                    mz4Var.getMessagesController().k4(tL_starGiftActiveAuctions.users, false);
                    mz4Var.getMessagesController().d4(tL_starGiftActiveAuctions.chats, false);
                    ArrayList<TL_stars.TL_StarGiftActiveAuctionState> arrayList6 = tL_starGiftActiveAuctions.auctions;
                    int size = arrayList6.size();
                    int i5 = 0;
                    while (i5 < size) {
                        TL_stars.TL_StarGiftActiveAuctionState tL_StarGiftActiveAuctionState = arrayList6.get(i5);
                        i5++;
                        TL_stars.TL_StarGiftActiveAuctionState tL_StarGiftActiveAuctionState2 = tL_StarGiftActiveAuctionState;
                        mz4Var.a(tL_StarGiftActiveAuctionState2.gift, tL_StarGiftActiveAuctionState2.state, tL_StarGiftActiveAuctionState2.user_state);
                    }
                    break;
                }
                break;
            case 2:
                z05 z05Var = (z05) obj3;
                ArrayList arrayList7 = (ArrayList) obj;
                ((hhc) obj2).G = true;
                if (z05Var.f2) {
                    arrayList7.add(yfc.E(ul.M(8.0f) + a.getCurrentActionBarHeight()));
                    if (TextUtils.isEmpty(z05Var.g2)) {
                        TLRPC.UserFull Y1 = qh7.s1(z05Var.a).Y1(uic.h(z05Var.a).e());
                        if (Y1 == null) {
                            qh7.s1(z05Var.a).f3(uic.h(z05Var.a).f(), 0, true, null);
                        }
                        if (z05Var.R1 != null) {
                            int size2 = arrayList7.size();
                            if (z05Var.R1.b) {
                                uo2 uo2Var = z05Var.S1;
                                if (uo2Var == null) {
                                    f = 8.0f;
                                    uo2Var = z05Var.V0(R.drawable.filled_gift_send, svb.w0(svb.Di, z05Var.H0));
                                    z05Var.S1 = uo2Var;
                                } else {
                                    f = 8.0f;
                                }
                                String M0 = fg6.M0(2131750059, null);
                                int i6 = w05.b;
                                f2 = 56.0f;
                                yfc L = yfc.L(w05.class);
                                L.d = -97;
                                L.l = uo2Var;
                                L.m = M0;
                                L.n = null;
                                arrayList7.add(L);
                            } else {
                                f = 8.0f;
                                f2 = 56.0f;
                            }
                            x05 x05Var = z05Var.R1;
                            if (x05Var.c) {
                                int i7 = x05Var.d;
                                String G = i7 > 0 ? fg6.G(i7, "Gift2ExportTONUnlocksIn", new Object[0]) : null;
                                if (qh7.s1(z05Var.a).n4.x0.f) {
                                    if (z05Var.T1 == null) {
                                        z05Var.T1 = z05Var.V0(R.drawable.filled_wallet_move, svb.w0(svb.Di, z05Var.H0));
                                    }
                                    String y = c.D(z05Var.a).y();
                                    if (G == null && y != null && y.length() >= 20) {
                                        int w0 = svb.w0(svb.r5, z05Var.H0);
                                        int length = y.length();
                                        int i8 = length - 8;
                                        int i9 = length - 4;
                                        String[] strArr = {y.substring(0, 4), y.substring(4, 8), y.substring(8, 10).concat(y.substring(length - 10, i8)), y.substring(i8, i9), y.substring(i9, length)};
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                        int i10 = 0;
                                        while (i10 < 5) {
                                            int length2 = spannableStringBuilder.length();
                                            spannableStringBuilder.append((CharSequence) strArr[i10]);
                                            spannableStringBuilder.setSpan(new s05(w0, i10 == 2), length2, spannableStringBuilder.length(), 33);
                                            i10++;
                                        }
                                        G = spannableStringBuilder;
                                    }
                                    uo2 uo2Var2 = z05Var.T1;
                                    String M02 = fg6.M0(2131750056, null);
                                    int i11 = w05.b;
                                    yfc L2 = yfc.L(w05.class);
                                    L2.d = -98;
                                    L2.l = uo2Var2;
                                    L2.m = M02;
                                    L2.n = G;
                                    arrayList7.add(L2);
                                } else {
                                    uo2 uo2Var3 = z05Var.U1;
                                    if (uo2Var3 == null) {
                                        uo2Var3 = z05Var.V0(R.drawable.fragment, -16777216);
                                        z05Var.U1 = uo2Var3;
                                    }
                                    String M03 = fg6.M0(2131749929, null);
                                    int i12 = w05.b;
                                    yfc L3 = yfc.L(w05.class);
                                    L3.d = -99;
                                    L3.l = uo2Var3;
                                    L3.m = M03;
                                    L3.n = G;
                                    arrayList7.add(L3);
                                }
                            }
                            i = (arrayList7.size() - size2) * ul.M(f2);
                        } else {
                            f = 8.0f;
                            i = 0;
                        }
                        if (!z05Var.O1 && z05Var.Q1 == null && z05Var.R1 == null && Y1 != null && Y1.birthday == null) {
                            yfc c = yfc.c(1, R.drawable.menu_birthday, fg6.M0(2131749340, null));
                            c.r = true;
                            arrayList7.add(c);
                            i += ul.M(50.0f);
                        }
                        if (z05Var.P1 != null) {
                            arrayList = arrayList7;
                            i = i + z05Var.U0(arrayList, 2, fg6.M0(2131753696, null), z05Var.P1.c, null) + z05Var.U0(arrayList, 3, fg6.M0(2131753689, null), z05Var.P1.b, null) + z05Var.U0(arrayList, 4, fg6.M0(2131753690, null), z05Var.P1.d, null);
                        } else {
                            arrayList = arrayList7;
                        }
                        TLRPC.User f3 = uic.h(z05Var.a).f();
                        if (!z05Var.O1 && z05Var.Q1 == null && z05Var.R1 == null && f3 != null) {
                            ArrayList arrayList8 = new ArrayList(1);
                            arrayList8.add(f3);
                            i += z05Var.U0(arrayList, 5, fg6.M0(2131750051, null), arrayList8, fg6.M0(2131750052, null));
                        }
                        qh7 s1 = qh7.s1(z05Var.a);
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = z05Var.a2;
                        int size3 = arrayList10.size();
                        int i13 = 0;
                        while (i13 < size3) {
                            Object obj4 = arrayList10.get(i13);
                            i13++;
                            TLRPC.User X1 = s1.X1(Long.valueOf(((TLRPC.TL_topPeer) obj4).peer.user_id));
                            if (X1 != null && !X1.self && !ijc.z(X1)) {
                                long j = X1.id;
                                rk0 rk0Var2 = z05Var.P1;
                                if (rk0Var2 == null || !rk0Var2.a(j)) {
                                    arrayList9.add(X1);
                                }
                            }
                        }
                        if (!z05Var.V1.isEmpty()) {
                            HashSet hashSet = new HashSet();
                            int size4 = arrayList9.size();
                            int i14 = 0;
                            while (i14 < size4) {
                                Object obj5 = arrayList9.get(i14);
                                i14++;
                                hashSet.add(Long.valueOf(((TLRPC.User) obj5).id));
                            }
                            ArrayList arrayList11 = z05Var.X1;
                            int size5 = arrayList11.size();
                            int i15 = 0;
                            while (i15 < size5) {
                                Object obj6 = arrayList11.get(i15);
                                i15++;
                                hashSet.add(Long.valueOf(((TLRPC.TL_contact) obj6).user_id));
                            }
                            ArrayList arrayList12 = new ArrayList();
                            for (TLRPC.User user : z05Var.V1.values()) {
                                if (!hashSet.contains(Long.valueOf(user.id))) {
                                    arrayList12.add(user);
                                }
                            }
                            i += z05Var.U0(arrayList, 7, null, arrayList12, null);
                        }
                        ArrayList arrayList13 = arrayList9;
                        int U0 = i + z05Var.U0(arrayList, 6, fg6.M0(2131749454, null), arrayList9, null);
                        long e = uic.h(z05Var.a).e();
                        int i16 = 0;
                        while (i16 < z05Var.Z1.size()) {
                            String str = (String) z05Var.Z1.get(i16);
                            ArrayList arrayList14 = (ArrayList) z05Var.Y1.get(str);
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
                                    if (j2 != e && ((rk0Var = z05Var.P1) == null || !rk0Var.a(j2))) {
                                        TLRPC.User X12 = s1.X1(Long.valueOf(tL_contact.user_id));
                                        if (X12 != null) {
                                            arrayList13.add(X12);
                                        }
                                    }
                                }
                                arrayList3 = arrayList13;
                                int U02 = z05Var.U0(arrayList, i16 + 8, str.toUpperCase(), arrayList3, null);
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
                        if (z05Var.b2.isEmpty() && z05Var.c2.isEmpty()) {
                            if (z05Var.h2 >= 0) {
                                int d1 = z05.d1(null, arrayList7);
                                for (int i18 = 0; i18 < 3; i18++) {
                                    arrayList7.add(yfc.q(i18, 6));
                                }
                                i2 = ul.M(168.0f) + d1;
                            } else {
                                arrayList7.add(j32.i(fg6.M0(2131745480, null), fg6.M0(2131747846, null)));
                                i2 = ul.M(200.0f);
                            }
                            arrayList2 = arrayList7;
                        } else {
                            int U03 = z05Var.U0(arrayList7, 1, null, z05Var.b2, null);
                            boolean isEmpty = z05Var.b2.isEmpty();
                            ArrayList arrayList15 = z05Var.c2;
                            int i19 = 0;
                            for (int i20 = 0; i20 < arrayList15.size(); i20++) {
                                if (i20 == 0 && isEmpty) {
                                    i19 += z05.d1(null, arrayList7);
                                }
                                TLRPC.Chat chat = (TLRPC.Chat) arrayList15.get(i20);
                                int i21 = t05.b;
                                yfc L4 = yfc.L(t05.class);
                                L4.d = 1;
                                L4.y = -chat.id;
                                L4.H = chat;
                                arrayList7.add(L4);
                                i19 += ul.M(56.0f);
                            }
                            i2 = U03 + i19;
                            arrayList2 = arrayList7;
                        }
                        f = 8.0f;
                        charSequence = null;
                    }
                    arrayList2.add(yfc.D(charSequence));
                    int M = ul.M(12.0f) + i2;
                    int measuredHeight = z05Var.j1.getMeasuredHeight();
                    if (measuredHeight <= 0) {
                        measuredHeight = ul.q.y;
                    }
                    arrayList2.add(yfc.E(Math.max(0, ul.M(2.0f) + (((measuredHeight - ul.m) - (ul.M(f) + a.getCurrentActionBarHeight())) - M))));
                    break;
                }
                break;
            case 3:
                ((w15) obj3).T0((ArrayList) obj, (hhc) obj2);
                break;
            case 4:
                TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus = (TLRPC.TL_starsRevenueStatus) obj;
                ((uz7) obj3).a(Long.valueOf(Math.max(0L, (tL_starsRevenueStatus == null || (starsAmount = tL_starsRevenueStatus.available_balance) == null || !tL_starsRevenueStatus.withdrawal_enabled) ? 0L : starsAmount.amount)), (TLRPC.TL_error) obj2);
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
                o75 o75Var = (o75) obj3;
                TL_wallet.walletStakingInfo walletstakinginfo = (TL_wallet.walletStakingInfo) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                o75Var.d = -1;
                if (walletstakinginfo != null) {
                    o75Var.l(walletstakinginfo);
                    break;
                } else if (tL_error2 != null) {
                    if4.d("wallet staking: getStakingInfo " + tL_error2.text);
                    if ("WALLET_STAKING_DISABLED".equals(tL_error2.text) || "WALLET_CREATING".equals(tL_error2.text) || "WALLET_UNAVAILABLE".equals(tL_error2.text)) {
                        o75Var.l(null);
                        break;
                    }
                }
                break;
            case 7:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((j75) obj3).a((tL_error3 == null && (((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue)) ? null : h95.z(tL_error3, "closeSession"));
                break;
            case 8:
                h95 h95Var = (h95) obj3;
                TL_wallet.tonConnectSessions tonconnectsessions = (TL_wallet.tonConnectSessions) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                c cVar = h95Var.b;
                ArrayList arrayList16 = h95Var.d;
                h95Var.e = -1;
                if (tL_error4 != null || tonconnectsessions == null) {
                    h95.z(tL_error4, "getSessions");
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
                ((y95) obj3).a0((ArrayList) obj, (hhc) obj2);
                break;
            case 10:
                ((ArrayList) obj).add(yfc.j(-1, ((gi5) obj3).P1));
                break;
            case 11:
                fj5 fj5Var = (fj5) obj3;
                ArrayList arrayList18 = (ArrayList) obj;
                ArrayList arrayList19 = new ArrayList(0);
                fj5Var.c = arrayList19;
                arrayList19.addAll(mj5.a(fj5Var.a).f);
                if (!fj5Var.c.isEmpty()) {
                    for (int i22 = 0; i22 < fj5Var.c.size(); i22++) {
                        String str3 = (String) fj5Var.c.get(i22);
                        if (str3.startsWith("#") || str3.startsWith("$")) {
                            arrayList18.add(yfc.c(i22 + 1, str3.startsWith("$") ? R.drawable.menu_cashtag : R.drawable.menu_hashtag, str3.substring(1)));
                        }
                    }
                    arrayList18.add(yfc.c(0, R.drawable.msg_clear_recent, fg6.M0(2131752047, null)));
                    break;
                }
                break;
            case 12:
                nj5 nj5Var = (nj5) obj3;
                ArrayList arrayList20 = (ArrayList) obj;
                ArrayList arrayList21 = nj5Var.R;
                boolean z3 = nj5Var.S && (jdbVar = nj5Var.T) != null && jdbVar.i.size() > 0;
                if (z3) {
                    jdb jdbVar2 = nj5Var.T;
                    int i23 = sh7.b;
                    yfc L5 = yfc.L(sh7.class);
                    L5.H = jdbVar2;
                    arrayList20.add(L5);
                }
                nj5Var.U = z3;
                while (b3 < arrayList21.size()) {
                    int i24 = b3 + 1;
                    k97 k97Var = (k97) arrayList21.get(b3);
                    yfc yfcVar = new yfc(33);
                    yfcVar.d = i24;
                    yfcVar.H = k97Var;
                    arrayList20.add(yfcVar);
                    b3 = i24;
                }
                if (nj5Var.V || !nj5Var.Y) {
                    arrayList20.add(yfc.q(-2, 1));
                    arrayList20.add(yfc.q(-3, 1));
                    arrayList20.add(yfc.q(-4, 1));
                }
                if (!nj5Var.U && z3) {
                    ul.e3(new dd5(nj5Var, b2));
                    break;
                }
                break;
            case 13:
                oy5 oy5Var = (oy5) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Bitmap bitmap2 = (Bitmap) obj2;
                sy5 sy5Var = oy5Var.L;
                sy5Var.f.setAlpha(1.0f);
                if (sy5Var.u) {
                    oy5Var.d = bitmap;
                }
                m35 m35Var = sy5Var.n;
                if (m35Var != null) {
                    m35Var.b(bitmap2);
                    yl0.d(sy5Var.n, oy5Var);
                    ViewGroup viewGroup = sy5Var.H;
                    if (viewGroup != null) {
                        viewGroup.invalidate();
                        break;
                    }
                }
                break;
            case 14:
                sa6 sa6Var = (sa6) obj3;
                TL_aicompose.Tones tones = (TL_aicompose.Tones) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                sa6Var.c();
                if (tones instanceof TL_aicompose.TL_tones) {
                    TL_aicompose.TL_tones tL_tones = (TL_aicompose.TL_tones) tones;
                    qh7.s1(sa6Var.b).k4(tL_tones.users, false);
                    e S = LaunchActivity.S();
                    if (S != null && !tL_tones.tones.isEmpty()) {
                        new f0(S.getContext(), tL_tones.tones.get(0), S.getResourceProvider()).show();
                        break;
                    }
                } else if (tL_error5 != null) {
                    if ("AICOMPOSE_TONE_SLUG_INVALID".equalsIgnoreCase(tL_error5.text)) {
                        gu2.u(null, 2131754971, sa6.d(), R.raw.error, 36);
                        break;
                    } else {
                        sa6.d().g0(tL_error5, false);
                        break;
                    }
                }
                break;
            case 15:
                kh6 kh6Var = (kh6) obj3;
                ArrayList arrayList22 = (ArrayList) obj;
                String M04 = fg6.M0(2131752672, null);
                String M05 = fg6.M0(2131752666, null);
                yfc yfcVar2 = new yfc(2);
                yfcVar2.m = M04;
                yfcVar2.p = M05;
                yfcVar2.k = R.raw.biz_map;
                arrayList22.add(yfcVar2);
                arrayList22.add(yfc.k(kh6Var.d));
                arrayList22.add(yfc.D(null));
                yfc i25 = yfc.i(1, fg6.M0(2131752665, null));
                i25.M(kh6Var.x != null);
                arrayList22.add(i25);
                if (kh6Var.x != null) {
                    arrayList22.add(yfc.k(kh6Var.f));
                }
                arrayList22.add(yfc.D(null));
                if (kh6Var.w != null && (kh6Var.x != null || !TextUtils.isEmpty(kh6Var.y))) {
                    z2 = true;
                }
                kh6Var.G = z2;
                if (z2) {
                    yfc e2 = yfc.e(2, fg6.M0(2131752670, null));
                    e2.s = true;
                    arrayList22.add(e2);
                    arrayList22.add(yfc.D(null));
                }
                kh6Var.Z(true);
                break;
            case 16:
                uk6 uk6Var = (uk6) obj3;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                im6 im6Var = uk6Var.Q;
                uk6Var.J = false;
                if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
                    uk6Var.n();
                    im6Var.K1(false, true);
                    uk6Var.postDelayed(new j86(uk6Var, auth_authorization, (byte) 17), 150L);
                    break;
                } else {
                    im6Var.y1(false, true);
                    if (tL_error6.text.contains("PHONE_NUMBER_INVALID")) {
                        im6Var.z1(fg6.M0(2131745743, null), fg6.M0(2131748926, "InvalidPhoneNumber"));
                        break;
                    } else if (!tL_error6.text.contains("PHONE_CODE_EMPTY") && !tL_error6.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error6.text.contains("PHONE_CODE_EXPIRED")) {
                            uk6Var.c(true);
                            im6Var.J1(0, true, null, true);
                            im6Var.z1(fg6.M0(2131745743, null), fg6.M0(2131751979, "CodeExpired"));
                            break;
                        } else if (tL_error6.text.contains("FIRSTNAME_INVALID")) {
                            im6Var.z1(fg6.M0(2131745743, null), fg6.M0(2131748929, "InvalidFirstName"));
                            break;
                        } else if (tL_error6.text.contains("LASTNAME_INVALID")) {
                            im6Var.z1(fg6.M0(2131745743, null), fg6.M0(2131748927, "InvalidLastName"));
                            break;
                        } else {
                            im6Var.z1(fg6.M0(2131745743, null), tL_error6.text);
                            break;
                        }
                    } else {
                        im6Var.z1(fg6.M0(2131745743, null), fg6.M0(2131748930, "InvalidCode"));
                        break;
                    }
                }
                break;
            case 17:
                yw6 yw6Var = (yw6) obj3;
                TLRPC.contacts_TopPeers contacts_toppeers = (TLRPC.contacts_TopPeers) obj;
                if (contacts_toppeers instanceof TLRPC.TL_contacts_topPeers) {
                    TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) contacts_toppeers;
                    yw6Var.getMessagesController().k4(tL_contacts_topPeers.users, false);
                    yw6Var.getMessagesController().d4(tL_contacts_topPeers.chats, false);
                    int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    for (int i26 = 0; i26 < tL_contacts_topPeers.categories.size(); i26++) {
                        TLRPC.TL_topPeerCategoryPeers tL_topPeerCategoryPeers = tL_contacts_topPeers.categories.get(i26);
                        TLRPC.TopPeerCategory topPeerCategory = tL_topPeerCategoryPeers.category;
                        boolean z4 = topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsInline;
                        ArrayList<TLRPC.TL_topPeer> arrayList23 = tL_topPeerCategoryPeers.peers;
                        if (z4) {
                            yw6Var.k1 = arrayList23;
                            yw6Var.getUserConfig().F = currentTimeMillis;
                        } else if (topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsApp) {
                            yw6Var.m1 = arrayList23;
                            yw6Var.getUserConfig().H = currentTimeMillis;
                        } else if (topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsGuestChat) {
                            yw6Var.l1 = arrayList23;
                            yw6Var.getUserConfig().G = currentTimeMillis;
                        } else {
                            yw6Var.j1 = arrayList23;
                            long e3 = yw6Var.getUserConfig().e();
                            int i27 = 0;
                            while (true) {
                                if (i27 < yw6Var.j1.size()) {
                                    if (((TLRPC.TL_topPeer) yw6Var.j1.get(i27)).peer.user_id == e3) {
                                        yw6Var.j1.remove(i27);
                                    } else {
                                        i27++;
                                    }
                                }
                            }
                            yw6Var.getUserConfig().E = (int) (System.currentTimeMillis() / 1000);
                        }
                    }
                    yw6Var.getUserConfig().u(false);
                    yw6Var.o();
                    yw6Var.getNotificationCenter().k(84, new Object[0]);
                    yw6Var.getNotificationCenter().k(85, new Object[0]);
                    yw6Var.getNotificationCenter().k(86, new Object[0]);
                    yw6Var.getNotificationCenter().k(87, new Object[0]);
                    yw6Var.getMessagesStorage().a.b(new qq6(yw6Var, tL_contacts_topPeers, b2));
                    break;
                } else if (contacts_toppeers instanceof TLRPC.TL_contacts_topPeersDisabled) {
                    yw6Var.getUserConfig().W = false;
                    yw6Var.getUserConfig().s = (int) (System.currentTimeMillis() / 1000);
                    yw6Var.getUserConfig().u(false);
                    yw6Var.H();
                    break;
                }
                break;
            case 18:
                h38 h38Var = (h38) obj3;
                h38Var.A0 = ((Integer) obj).intValue();
                h38Var.B0 = ((Integer) obj2).intValue();
                ul.f3(new pa6(h38Var, (byte) 27), 60L);
                break;
            case 19:
                pv2 pv2Var = (pv2) obj3;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                if (((TLRPC.TL_error) obj2) == null && messages_messages != null && (arrayList5 = messages_messages.messages) != null && !arrayList5.isEmpty()) {
                    i4 = messages_messages.messages.get(0).id;
                }
                ul.e3(new gf7(pv2Var, i4, (byte) 1));
                break;
            case 20:
                gp2 gp2Var = (gp2) obj3;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                if (tL_error7 != null) {
                    gp2Var.a(null, tL_error7);
                    break;
                } else {
                    gp2Var.a(new TLRPC.TL_boolTrue(), null);
                    break;
                }
            case 21:
                e81 e81Var = (e81) obj3;
                TL_account.WebBrowserSettings webBrowserSettings = (TL_account.WebBrowserSettings) obj;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj2;
                if (webBrowserSettings instanceof TL_account.TL_webBrowserSettings) {
                    TL_account.TL_webBrowserSettings tL_webBrowserSettings = (TL_account.TL_webBrowserSettings) webBrowserSettings;
                    e81Var.a(Boolean.FALSE, tL_webBrowserSettings, Long.valueOf(tL_webBrowserSettings.hash), Boolean.TRUE);
                    break;
                } else if (webBrowserSettings instanceof TL_account.TL_webBrowserSettingsNotModified) {
                    Object obj8 = Boolean.TRUE;
                    e81Var.a(obj8, null, 0L, obj8);
                    break;
                } else {
                    if4.d("getting web settings error ".concat(tL_error8 != null ? tL_error8.code + " " + tL_error8.text : ""));
                    Object obj9 = Boolean.FALSE;
                    if (tL_error8 != null && ((i3 = tL_error8.code) == -2000 || i3 == -2001)) {
                        z = false;
                    }
                    e81Var.a(obj9, null, 0L, Boolean.valueOf(z));
                    break;
                }
            case 22:
                ((ArrayList) obj).add(yfc.k(((dq7) obj3).P1));
                break;
            case 23:
                final yr7 yr7Var = (yr7) obj3;
                final long longValue = ((Long) obj).longValue();
                sy5 K = sy5.K(yr7Var, (View) obj2);
                K.Z(svb.b0(ul.M(16.0f), yr7Var.getThemedColor(svb.d6)));
                K.s = (short) 51;
                K.Y(5);
                K.b(R.drawable.msg_message, fg6.M0(2131747955, null), new Runnable() { // from class: ur7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        long j3 = longValue;
                        yr7 yr7Var2 = yr7Var;
                        switch (b4) {
                            case 0:
                                yr7Var2.i0(j3);
                                break;
                            default:
                                yr7Var2.g0(j3);
                                break;
                        }
                    }
                }, false);
                String M06 = fg6.M0(2131747486, null);
                final byte b4 = true ? (byte) 1 : (byte) 0;
                K.b(R.drawable.msg_viewintopic, M06, new Runnable() { // from class: ur7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b4;
                        long j3 = longValue;
                        yr7 yr7Var2 = yr7Var;
                        switch (b42) {
                            case 0:
                                yr7Var2.i0(j3);
                                break;
                            default:
                                yr7Var2.g0(j3);
                                break;
                        }
                    }
                }, false);
                K.c0();
                break;
            case 24:
                az7 az7Var = (az7) obj3;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                TextView textView = az7Var.W1;
                az7Var.a2 = null;
                if (wallettransaction2 != null) {
                    long j3 = wallettransaction2.fee;
                    if (j3 > 0) {
                        az7Var.b2 = j3;
                        textView.setText(fg6.a0(null, null, 2131749570, wz7.m(j3)));
                        if (!az7Var.g2) {
                            az7Var.g2 = false;
                            ul.r(az7Var.h2);
                            az7Var.Y1.setLoading(false);
                            az7Var.V0();
                            break;
                        }
                    }
                }
                textView.setVisibility(8);
                if (!az7Var.g2) {
                }
                break;
            case 25:
                ((i08) obj3).b0((ArrayList) obj);
                break;
            case 26:
                k08 k08Var = (k08) obj3;
                ArrayList arrayList24 = (ArrayList) obj;
                ArrayList arrayList25 = k08Var.b;
                String M07 = fg6.M0(2131752726, null);
                yfc yfcVar3 = new yfc(9);
                yfcVar3.d = -1;
                yfcVar3.m = M07;
                yfcVar3.M(k08Var.r);
                arrayList24.add(yfcVar3);
                arrayList24.add(yfc.D(null));
                if (k08Var.r) {
                    for (int i28 = 0; i28 < arrayList25.size(); i28++) {
                        if (i28 > 0) {
                            arrayList24.add(yfc.D(null));
                        }
                        h08 h08Var = (h08) arrayList25.get(i28);
                        if (!k08Var.Z()) {
                            int i29 = i28 * 3;
                            arrayList24.add(yfc.f(fg6.M0(2131752725, null), h08.a(h08Var.a), i29));
                            arrayList24.add(yfc.f(fg6.M0(2131752731, null), h08.a(h08Var.b), i29 + 1));
                            yfc e4 = yfc.e(i29 + 2, fg6.M0(2131745996, null));
                            e4.s = true;
                            arrayList24.add(e4);
                        }
                    }
                    if (k08Var.a0()) {
                        arrayList24.add(yfc.D(null));
                        yfc c2 = yfc.c(-2, R.drawable.menu_premium_clock_add, fg6.M0(2131752732, null));
                        c2.r = true;
                        arrayList24.add(c2);
                    }
                    arrayList24.add(yfc.D(fg6.M0(2131752727, null)));
                    break;
                }
                break;
            case 27:
                q38 q38Var = (q38) obj3;
                q38Var.U(q38Var.a0((TLRPC.MessageMedia) obj, (TL_stories.MediaArea) obj2));
                break;
            case 28:
                ((jjb) obj3).R(((Float) obj2).floatValue(), (Bitmap) obj);
                break;
            default:
                fp8 fp8Var = (fp8) obj3;
                m35 m35Var2 = fp8Var.G;
                Bitmap bitmap3 = (Bitmap) obj2;
                fp8Var.s = (Bitmap) obj;
                Paint paint = new Paint(1);
                fp8Var.x = paint;
                Bitmap bitmap4 = fp8Var.s;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap4, tileMode, tileMode);
                fp8Var.w = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                ul.i(colorMatrix, svb.I.o() ? 0.05f : 0.25f);
                ul.h(colorMatrix, svb.I.o() ? -0.02f : -0.04f);
                fp8Var.x.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                fp8Var.y = new Matrix();
                m35Var2.b(bitmap3);
                yl0.d(m35Var2, fp8Var.c);
                fp8Var.H.d();
                break;
        }
    }

    public /* synthetic */ ox4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
