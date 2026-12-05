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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ix4 implements yjc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ix4(c cVar, p pVar) {
        this.a = (byte) 5;
        this.b = pVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0197  */
    @Override // yjc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        fkc fkcVar;
        float f;
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i2;
        CharSequence charSequence;
        ArrayList arrayList3;
        ArrayList arrayList4;
        mk0 mk0Var;
        float f2;
        TL_stars.StarsAmount starsAmount;
        adb adbVar;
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
                kx4 kx4Var = (kx4) obj3;
                if (obj != null && kx4Var.k1 == null && (obj instanceof ws6) && (fkcVar = kx4Var.l1) != null) {
                    fkcVar.a((ws6) obj);
                    break;
                }
                break;
            case 1:
                gz4 gz4Var = (gz4) obj3;
                TL_payments.StarGiftActiveAuctions starGiftActiveAuctions = (TL_payments.StarGiftActiveAuctions) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (starGiftActiveAuctions != null && tL_error == null && (starGiftActiveAuctions instanceof TL_payments.TL_starGiftActiveAuctions)) {
                    TL_payments.TL_starGiftActiveAuctions tL_starGiftActiveAuctions = (TL_payments.TL_starGiftActiveAuctions) starGiftActiveAuctions;
                    gz4Var.getMessagesController().k4(tL_starGiftActiveAuctions.users, false);
                    gz4Var.getMessagesController().d4(tL_starGiftActiveAuctions.chats, false);
                    ArrayList<TL_stars.TL_StarGiftActiveAuctionState> arrayList6 = tL_starGiftActiveAuctions.auctions;
                    int size = arrayList6.size();
                    int i5 = 0;
                    while (i5 < size) {
                        TL_stars.TL_StarGiftActiveAuctionState tL_StarGiftActiveAuctionState = arrayList6.get(i5);
                        i5++;
                        TL_stars.TL_StarGiftActiveAuctionState tL_StarGiftActiveAuctionState2 = tL_StarGiftActiveAuctionState;
                        gz4Var.a(tL_StarGiftActiveAuctionState2.gift, tL_StarGiftActiveAuctionState2.state, tL_StarGiftActiveAuctionState2.user_state);
                    }
                    break;
                }
                break;
            case 2:
                t05 t05Var = (t05) obj3;
                ArrayList arrayList7 = (ArrayList) obj;
                ((ahc) obj2).G = true;
                if (t05Var.f2) {
                    arrayList7.add(rfc.E(pl.M(8.0f) + a.getCurrentActionBarHeight()));
                    if (TextUtils.isEmpty(t05Var.g2)) {
                        TLRPC.UserFull Y1 = kh7.s1(t05Var.a).Y1(nic.h(t05Var.a).e());
                        if (Y1 == null) {
                            kh7.s1(t05Var.a).f3(nic.h(t05Var.a).f(), 0, true, null);
                        }
                        if (t05Var.R1 != null) {
                            int size2 = arrayList7.size();
                            if (t05Var.R1.b) {
                                qo2 qo2Var = t05Var.S1;
                                if (qo2Var == null) {
                                    f = 8.0f;
                                    qo2Var = t05Var.V0(R.drawable.filled_gift_send, lvb.v0(lvb.Fi, t05Var.H0));
                                    t05Var.S1 = qo2Var;
                                } else {
                                    f = 8.0f;
                                }
                                String M0 = ag6.M0(2131750058, null);
                                int i6 = q05.b;
                                f2 = 56.0f;
                                rfc L = rfc.L(q05.class);
                                L.d = -97;
                                L.l = qo2Var;
                                L.m = M0;
                                L.n = null;
                                arrayList7.add(L);
                            } else {
                                f = 8.0f;
                                f2 = 56.0f;
                            }
                            r05 r05Var = t05Var.R1;
                            if (r05Var.c) {
                                int i7 = r05Var.d;
                                String G = i7 > 0 ? ag6.G(i7, "Gift2ExportTONUnlocksIn", new Object[0]) : null;
                                if (kh7.s1(t05Var.a).n4.x0.f) {
                                    if (t05Var.T1 == null) {
                                        t05Var.T1 = t05Var.V0(R.drawable.filled_wallet_move, lvb.v0(lvb.Fi, t05Var.H0));
                                    }
                                    String y = c.D(t05Var.a).y();
                                    if (G == null && y != null && y.length() >= 20) {
                                        int v0 = lvb.v0(lvb.r5, t05Var.H0);
                                        int length = y.length();
                                        int i8 = length - 8;
                                        int i9 = length - 4;
                                        String[] strArr = {y.substring(0, 4), y.substring(4, 8), y.substring(8, 10).concat(y.substring(length - 10, i8)), y.substring(i8, i9), y.substring(i9, length)};
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                        int i10 = 0;
                                        while (i10 < 5) {
                                            int length2 = spannableStringBuilder.length();
                                            spannableStringBuilder.append((CharSequence) strArr[i10]);
                                            spannableStringBuilder.setSpan(new m05(v0, i10 == 2), length2, spannableStringBuilder.length(), 33);
                                            i10++;
                                        }
                                        G = spannableStringBuilder;
                                    }
                                    qo2 qo2Var2 = t05Var.T1;
                                    String M02 = ag6.M0(2131750055, null);
                                    int i11 = q05.b;
                                    rfc L2 = rfc.L(q05.class);
                                    L2.d = -98;
                                    L2.l = qo2Var2;
                                    L2.m = M02;
                                    L2.n = G;
                                    arrayList7.add(L2);
                                } else {
                                    qo2 qo2Var3 = t05Var.U1;
                                    if (qo2Var3 == null) {
                                        qo2Var3 = t05Var.V0(R.drawable.fragment, -16777216);
                                        t05Var.U1 = qo2Var3;
                                    }
                                    String M03 = ag6.M0(2131749928, null);
                                    int i12 = q05.b;
                                    rfc L3 = rfc.L(q05.class);
                                    L3.d = -99;
                                    L3.l = qo2Var3;
                                    L3.m = M03;
                                    L3.n = G;
                                    arrayList7.add(L3);
                                }
                            }
                            i = (arrayList7.size() - size2) * pl.M(f2);
                        } else {
                            f = 8.0f;
                            i = 0;
                        }
                        if (!t05Var.O1 && t05Var.Q1 == null && t05Var.R1 == null && Y1 != null && Y1.birthday == null) {
                            rfc c = rfc.c(1, R.drawable.menu_birthday, ag6.M0(2131749339, null));
                            c.r = true;
                            arrayList7.add(c);
                            i += pl.M(50.0f);
                        }
                        if (t05Var.P1 != null) {
                            arrayList = arrayList7;
                            i = i + t05Var.U0(arrayList, 2, ag6.M0(2131753696, null), t05Var.P1.c, null) + t05Var.U0(arrayList, 3, ag6.M0(2131753689, null), t05Var.P1.b, null) + t05Var.U0(arrayList, 4, ag6.M0(2131753690, null), t05Var.P1.d, null);
                        } else {
                            arrayList = arrayList7;
                        }
                        TLRPC.User f3 = nic.h(t05Var.a).f();
                        if (!t05Var.O1 && t05Var.Q1 == null && t05Var.R1 == null && f3 != null) {
                            ArrayList arrayList8 = new ArrayList(1);
                            arrayList8.add(f3);
                            i += t05Var.U0(arrayList, 5, ag6.M0(2131750050, null), arrayList8, ag6.M0(2131750051, null));
                        }
                        kh7 s1 = kh7.s1(t05Var.a);
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = t05Var.a2;
                        int size3 = arrayList10.size();
                        int i13 = 0;
                        while (i13 < size3) {
                            Object obj4 = arrayList10.get(i13);
                            i13++;
                            TLRPC.User X1 = s1.X1(Long.valueOf(((TLRPC.TL_topPeer) obj4).peer.user_id));
                            if (X1 != null && !X1.self && !bjc.z(X1)) {
                                long j = X1.id;
                                mk0 mk0Var2 = t05Var.P1;
                                if (mk0Var2 == null || !mk0Var2.a(j)) {
                                    arrayList9.add(X1);
                                }
                            }
                        }
                        if (!t05Var.V1.isEmpty()) {
                            HashSet hashSet = new HashSet();
                            int size4 = arrayList9.size();
                            int i14 = 0;
                            while (i14 < size4) {
                                Object obj5 = arrayList9.get(i14);
                                i14++;
                                hashSet.add(Long.valueOf(((TLRPC.User) obj5).id));
                            }
                            ArrayList arrayList11 = t05Var.X1;
                            int size5 = arrayList11.size();
                            int i15 = 0;
                            while (i15 < size5) {
                                Object obj6 = arrayList11.get(i15);
                                i15++;
                                hashSet.add(Long.valueOf(((TLRPC.TL_contact) obj6).user_id));
                            }
                            ArrayList arrayList12 = new ArrayList();
                            for (TLRPC.User user : t05Var.V1.values()) {
                                if (!hashSet.contains(Long.valueOf(user.id))) {
                                    arrayList12.add(user);
                                }
                            }
                            i += t05Var.U0(arrayList, 7, null, arrayList12, null);
                        }
                        ArrayList arrayList13 = arrayList9;
                        int U0 = i + t05Var.U0(arrayList, 6, ag6.M0(2131749453, null), arrayList9, null);
                        long e = nic.h(t05Var.a).e();
                        int i16 = 0;
                        while (i16 < t05Var.Z1.size()) {
                            String str = (String) t05Var.Z1.get(i16);
                            ArrayList arrayList14 = (ArrayList) t05Var.Y1.get(str);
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
                                    if (j2 != e && ((mk0Var = t05Var.P1) == null || !mk0Var.a(j2))) {
                                        TLRPC.User X12 = s1.X1(Long.valueOf(tL_contact.user_id));
                                        if (X12 != null) {
                                            arrayList13.add(X12);
                                        }
                                    }
                                }
                                arrayList3 = arrayList13;
                                int U02 = t05Var.U0(arrayList, i16 + 8, str.toUpperCase(), arrayList3, null);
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
                        if (t05Var.b2.isEmpty() && t05Var.c2.isEmpty()) {
                            if (t05Var.h2 >= 0) {
                                int d1 = t05.d1(null, arrayList7);
                                for (int i18 = 0; i18 < 3; i18++) {
                                    arrayList7.add(rfc.q(i18, 6));
                                }
                                i2 = pl.M(168.0f) + d1;
                            } else {
                                arrayList7.add(e32.i(ag6.M0(2131745479, null), ag6.M0(2131747845, null)));
                                i2 = pl.M(200.0f);
                            }
                            arrayList2 = arrayList7;
                        } else {
                            int U03 = t05Var.U0(arrayList7, 1, null, t05Var.b2, null);
                            boolean isEmpty = t05Var.b2.isEmpty();
                            ArrayList arrayList15 = t05Var.c2;
                            int i19 = 0;
                            for (int i20 = 0; i20 < arrayList15.size(); i20++) {
                                if (i20 == 0 && isEmpty) {
                                    i19 += t05.d1(null, arrayList7);
                                }
                                TLRPC.Chat chat = (TLRPC.Chat) arrayList15.get(i20);
                                int i21 = n05.b;
                                rfc L4 = rfc.L(n05.class);
                                L4.d = 1;
                                L4.y = -chat.id;
                                L4.H = chat;
                                arrayList7.add(L4);
                                i19 += pl.M(56.0f);
                            }
                            i2 = U03 + i19;
                            arrayList2 = arrayList7;
                        }
                        f = 8.0f;
                        charSequence = null;
                    }
                    arrayList2.add(rfc.D(charSequence));
                    int M = pl.M(12.0f) + i2;
                    int measuredHeight = t05Var.j1.getMeasuredHeight();
                    if (measuredHeight <= 0) {
                        measuredHeight = pl.q.y;
                    }
                    arrayList2.add(rfc.E(Math.max(0, pl.M(2.0f) + (((measuredHeight - pl.m) - (pl.M(f) + a.getCurrentActionBarHeight())) - M))));
                    break;
                }
                break;
            case 3:
                ((q15) obj3).T0((ArrayList) obj, (ahc) obj2);
                break;
            case 4:
                TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus = (TLRPC.TL_starsRevenueStatus) obj;
                ((nz7) obj3).a(Long.valueOf(Math.max(0L, (tL_starsRevenueStatus == null || (starsAmount = tL_starsRevenueStatus.available_balance) == null || !tL_starsRevenueStatus.withdrawal_enabled) ? 0L : starsAmount.amount)), (TLRPC.TL_error) obj2);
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
                i75 i75Var = (i75) obj3;
                TL_wallet.walletStakingInfo walletstakinginfo = (TL_wallet.walletStakingInfo) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                i75Var.d = -1;
                if (walletstakinginfo != null) {
                    i75Var.l(walletstakinginfo);
                    break;
                } else if (tL_error2 != null) {
                    ef4.d("wallet staking: getStakingInfo " + tL_error2.text);
                    if ("WALLET_STAKING_DISABLED".equals(tL_error2.text) || "WALLET_CREATING".equals(tL_error2.text) || "WALLET_UNAVAILABLE".equals(tL_error2.text)) {
                        i75Var.l(null);
                        break;
                    }
                }
                break;
            case 7:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((d75) obj3).a((tL_error3 == null && (((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue)) ? null : b95.z(tL_error3, "closeSession"));
                break;
            case 8:
                b95 b95Var = (b95) obj3;
                TL_wallet.tonConnectSessions tonconnectsessions = (TL_wallet.tonConnectSessions) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                c cVar = b95Var.b;
                ArrayList arrayList16 = b95Var.d;
                b95Var.e = -1;
                if (tL_error4 != null || tonconnectsessions == null) {
                    b95.z(tL_error4, "getSessions");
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
                ((s95) obj3).a0((ArrayList) obj, (ahc) obj2);
                break;
            case 10:
                ((ArrayList) obj).add(rfc.j(-1, ((ai5) obj3).P1));
                break;
            case 11:
                zi5 zi5Var = (zi5) obj3;
                ArrayList arrayList18 = (ArrayList) obj;
                ArrayList arrayList19 = new ArrayList(0);
                zi5Var.c = arrayList19;
                arrayList19.addAll(gj5.a(zi5Var.a).f);
                if (!zi5Var.c.isEmpty()) {
                    for (int i22 = 0; i22 < zi5Var.c.size(); i22++) {
                        String str3 = (String) zi5Var.c.get(i22);
                        if (str3.startsWith("#") || str3.startsWith("$")) {
                            arrayList18.add(rfc.c(i22 + 1, str3.startsWith("$") ? R.drawable.menu_cashtag : R.drawable.menu_hashtag, str3.substring(1)));
                        }
                    }
                    arrayList18.add(rfc.c(0, R.drawable.msg_clear_recent, ag6.M0(2131752046, null)));
                    break;
                }
                break;
            case 12:
                hj5 hj5Var = (hj5) obj3;
                ArrayList arrayList20 = (ArrayList) obj;
                ArrayList arrayList21 = hj5Var.R;
                boolean z3 = hj5Var.S && (adbVar = hj5Var.T) != null && adbVar.i.size() > 0;
                if (z3) {
                    adb adbVar2 = hj5Var.T;
                    int i23 = mh7.b;
                    rfc L5 = rfc.L(mh7.class);
                    L5.H = adbVar2;
                    arrayList20.add(L5);
                }
                hj5Var.U = z3;
                while (b3 < arrayList21.size()) {
                    int i24 = b3 + 1;
                    e97 e97Var = (e97) arrayList21.get(b3);
                    rfc rfcVar = new rfc(33);
                    rfcVar.d = i24;
                    rfcVar.H = e97Var;
                    arrayList20.add(rfcVar);
                    b3 = i24;
                }
                if (hj5Var.V || !hj5Var.Y) {
                    arrayList20.add(rfc.q(-2, 1));
                    arrayList20.add(rfc.q(-3, 1));
                    arrayList20.add(rfc.q(-4, 1));
                }
                if (!hj5Var.U && z3) {
                    pl.e3(new xc5(hj5Var, b2));
                    break;
                }
                break;
            case 13:
                jy5 jy5Var = (jy5) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Bitmap bitmap2 = (Bitmap) obj2;
                ny5 ny5Var = jy5Var.L;
                ny5Var.f.setAlpha(1.0f);
                if (ny5Var.u) {
                    jy5Var.d = bitmap;
                }
                g35 g35Var = ny5Var.n;
                if (g35Var != null) {
                    g35Var.a(bitmap2);
                    sl0.d(ny5Var.n, jy5Var);
                    ViewGroup viewGroup = ny5Var.G;
                    if (viewGroup != null) {
                        viewGroup.invalidate();
                        break;
                    }
                }
                break;
            case 14:
                na6 na6Var = (na6) obj3;
                TL_aicompose.Tones tones = (TL_aicompose.Tones) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                na6Var.c();
                if (tones instanceof TL_aicompose.TL_tones) {
                    TL_aicompose.TL_tones tL_tones = (TL_aicompose.TL_tones) tones;
                    kh7.s1(na6Var.b).k4(tL_tones.users, false);
                    e S = LaunchActivity.S();
                    if (S != null && !tL_tones.tones.isEmpty()) {
                        new f0(S.getContext(), tL_tones.tones.get(0), S.getResourceProvider()).show();
                        break;
                    }
                } else if (tL_error5 != null) {
                    if ("AICOMPOSE_TONE_SLUG_INVALID".equalsIgnoreCase(tL_error5.text)) {
                        zt2.u(null, 2131754971, na6.d(), R.raw.error, 36);
                        break;
                    } else {
                        na6.d().g0(tL_error5, false);
                        break;
                    }
                }
                break;
            case 15:
                fh6 fh6Var = (fh6) obj3;
                ArrayList arrayList22 = (ArrayList) obj;
                String M04 = ag6.M0(2131752671, null);
                String M05 = ag6.M0(2131752665, null);
                rfc rfcVar2 = new rfc(2);
                rfcVar2.m = M04;
                rfcVar2.p = M05;
                rfcVar2.k = R.raw.biz_map;
                arrayList22.add(rfcVar2);
                arrayList22.add(rfc.k(fh6Var.d));
                arrayList22.add(rfc.D(null));
                rfc i25 = rfc.i(1, ag6.M0(2131752664, null));
                i25.M(fh6Var.x != null);
                arrayList22.add(i25);
                if (fh6Var.x != null) {
                    arrayList22.add(rfc.k(fh6Var.f));
                }
                arrayList22.add(rfc.D(null));
                if (fh6Var.w != null && (fh6Var.x != null || !TextUtils.isEmpty(fh6Var.y))) {
                    z2 = true;
                }
                fh6Var.G = z2;
                if (z2) {
                    rfc e2 = rfc.e(2, ag6.M0(2131752669, null));
                    e2.s = true;
                    arrayList22.add(e2);
                    arrayList22.add(rfc.D(null));
                }
                fh6Var.Z(true);
                break;
            case 16:
                pk6 pk6Var = (pk6) obj3;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                dm6 dm6Var = pk6Var.Q;
                pk6Var.J = false;
                if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
                    pk6Var.n();
                    dm6Var.K1(false, true);
                    pk6Var.postDelayed(new e86(pk6Var, auth_authorization, (byte) 17), 150L);
                    break;
                } else {
                    dm6Var.y1(false, true);
                    if (tL_error6.text.contains("PHONE_NUMBER_INVALID")) {
                        dm6Var.z1(ag6.M0(2131745742, null), ag6.M0(2131748925, "InvalidPhoneNumber"));
                        break;
                    } else if (!tL_error6.text.contains("PHONE_CODE_EMPTY") && !tL_error6.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error6.text.contains("PHONE_CODE_EXPIRED")) {
                            pk6Var.c(true);
                            dm6Var.J1(0, true, null, true);
                            dm6Var.z1(ag6.M0(2131745742, null), ag6.M0(2131751978, "CodeExpired"));
                            break;
                        } else if (tL_error6.text.contains("FIRSTNAME_INVALID")) {
                            dm6Var.z1(ag6.M0(2131745742, null), ag6.M0(2131748928, "InvalidFirstName"));
                            break;
                        } else if (tL_error6.text.contains("LASTNAME_INVALID")) {
                            dm6Var.z1(ag6.M0(2131745742, null), ag6.M0(2131748926, "InvalidLastName"));
                            break;
                        } else {
                            dm6Var.z1(ag6.M0(2131745742, null), tL_error6.text);
                            break;
                        }
                    } else {
                        dm6Var.z1(ag6.M0(2131745742, null), ag6.M0(2131748929, "InvalidCode"));
                        break;
                    }
                }
                break;
            case 17:
                sw6 sw6Var = (sw6) obj3;
                TLRPC.contacts_TopPeers contacts_toppeers = (TLRPC.contacts_TopPeers) obj;
                if (contacts_toppeers instanceof TLRPC.TL_contacts_topPeers) {
                    TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) contacts_toppeers;
                    sw6Var.getMessagesController().k4(tL_contacts_topPeers.users, false);
                    sw6Var.getMessagesController().d4(tL_contacts_topPeers.chats, false);
                    int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    for (int i26 = 0; i26 < tL_contacts_topPeers.categories.size(); i26++) {
                        TLRPC.TL_topPeerCategoryPeers tL_topPeerCategoryPeers = tL_contacts_topPeers.categories.get(i26);
                        TLRPC.TopPeerCategory topPeerCategory = tL_topPeerCategoryPeers.category;
                        boolean z4 = topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsInline;
                        ArrayList<TLRPC.TL_topPeer> arrayList23 = tL_topPeerCategoryPeers.peers;
                        if (z4) {
                            sw6Var.k1 = arrayList23;
                            sw6Var.getUserConfig().F = currentTimeMillis;
                        } else if (topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsApp) {
                            sw6Var.m1 = arrayList23;
                            sw6Var.getUserConfig().H = currentTimeMillis;
                        } else if (topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsGuestChat) {
                            sw6Var.l1 = arrayList23;
                            sw6Var.getUserConfig().G = currentTimeMillis;
                        } else {
                            sw6Var.j1 = arrayList23;
                            long e3 = sw6Var.getUserConfig().e();
                            int i27 = 0;
                            while (true) {
                                if (i27 < sw6Var.j1.size()) {
                                    if (((TLRPC.TL_topPeer) sw6Var.j1.get(i27)).peer.user_id == e3) {
                                        sw6Var.j1.remove(i27);
                                    } else {
                                        i27++;
                                    }
                                }
                            }
                            sw6Var.getUserConfig().E = (int) (System.currentTimeMillis() / 1000);
                        }
                    }
                    sw6Var.getUserConfig().u(false);
                    sw6Var.o();
                    sw6Var.getNotificationCenter().k(84, new Object[0]);
                    sw6Var.getNotificationCenter().k(85, new Object[0]);
                    sw6Var.getNotificationCenter().k(86, new Object[0]);
                    sw6Var.getNotificationCenter().k(87, new Object[0]);
                    sw6Var.getMessagesStorage().a.b(new kq6(sw6Var, tL_contacts_topPeers, b2));
                    break;
                } else if (contacts_toppeers instanceof TLRPC.TL_contacts_topPeersDisabled) {
                    sw6Var.getUserConfig().W = false;
                    sw6Var.getUserConfig().s = (int) (System.currentTimeMillis() / 1000);
                    sw6Var.getUserConfig().u(false);
                    sw6Var.H();
                    break;
                }
                break;
            case 18:
                a38 a38Var = (a38) obj3;
                a38Var.A0 = ((Integer) obj).intValue();
                a38Var.B0 = ((Integer) obj2).intValue();
                pl.f3(new ka6(a38Var, (byte) 27), 60L);
                break;
            case 19:
                lv2 lv2Var = (lv2) obj3;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                if (((TLRPC.TL_error) obj2) == null && messages_messages != null && (arrayList5 = messages_messages.messages) != null && !arrayList5.isEmpty()) {
                    i4 = messages_messages.messages.get(0).id;
                }
                pl.e3(new af7(lv2Var, i4, (byte) 1));
                break;
            case 20:
                cp2 cp2Var = (cp2) obj3;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                if (tL_error7 != null) {
                    cp2Var.a(null, tL_error7);
                    break;
                } else {
                    cp2Var.a(new TLRPC.TL_boolTrue(), null);
                    break;
                }
            case 21:
                z71 z71Var = (z71) obj3;
                TL_account.WebBrowserSettings webBrowserSettings = (TL_account.WebBrowserSettings) obj;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj2;
                if (webBrowserSettings instanceof TL_account.TL_webBrowserSettings) {
                    TL_account.TL_webBrowserSettings tL_webBrowserSettings = (TL_account.TL_webBrowserSettings) webBrowserSettings;
                    z71Var.a(Boolean.FALSE, tL_webBrowserSettings, Long.valueOf(tL_webBrowserSettings.hash), Boolean.TRUE);
                    break;
                } else if (webBrowserSettings instanceof TL_account.TL_webBrowserSettingsNotModified) {
                    Object obj8 = Boolean.TRUE;
                    z71Var.a(obj8, null, 0L, obj8);
                    break;
                } else {
                    ef4.d("getting web settings error ".concat(tL_error8 != null ? tL_error8.code + " " + tL_error8.text : ""));
                    Object obj9 = Boolean.FALSE;
                    if (tL_error8 != null && ((i3 = tL_error8.code) == -2000 || i3 == -2001)) {
                        z = false;
                    }
                    z71Var.a(obj9, null, 0L, Boolean.valueOf(z));
                    break;
                }
            case 22:
                ((ArrayList) obj).add(rfc.k(((xp7) obj3).P1));
                break;
            case 23:
                final sr7 sr7Var = (sr7) obj3;
                final long longValue = ((Long) obj).longValue();
                ny5 K = ny5.K(sr7Var, (View) obj2);
                K.Z(lvb.b0(pl.M(16.0f), sr7Var.getThemedColor(lvb.d6)));
                K.s = (short) 51;
                K.Y(5);
                K.b(R.drawable.msg_message, ag6.M0(2131747954, null), new Runnable() { // from class: or7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        long j3 = longValue;
                        sr7 sr7Var2 = sr7Var;
                        switch (b4) {
                            case 0:
                                sr7Var2.i0(j3);
                                break;
                            default:
                                sr7Var2.g0(j3);
                                break;
                        }
                    }
                }, false);
                String M06 = ag6.M0(2131747485, null);
                final byte b4 = true ? (byte) 1 : (byte) 0;
                K.b(R.drawable.msg_viewintopic, M06, new Runnable() { // from class: or7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b4;
                        long j3 = longValue;
                        sr7 sr7Var2 = sr7Var;
                        switch (b42) {
                            case 0:
                                sr7Var2.i0(j3);
                                break;
                            default:
                                sr7Var2.g0(j3);
                                break;
                        }
                    }
                }, false);
                K.c0();
                break;
            case 24:
                ty7 ty7Var = (ty7) obj3;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                TextView textView = ty7Var.W1;
                ty7Var.a2 = null;
                if (wallettransaction2 != null) {
                    long j3 = wallettransaction2.fee;
                    if (j3 > 0) {
                        ty7Var.b2 = j3;
                        textView.setText(ag6.a0(null, null, 2131749569, pz7.m(j3)));
                        if (!ty7Var.g2) {
                            ty7Var.g2 = false;
                            pl.r(ty7Var.h2);
                            ty7Var.Y1.setLoading(false);
                            ty7Var.V0();
                            break;
                        }
                    }
                }
                textView.setVisibility(8);
                if (!ty7Var.g2) {
                }
                break;
            case 25:
                ((b08) obj3).b0((ArrayList) obj);
                break;
            case 26:
                d08 d08Var = (d08) obj3;
                ArrayList arrayList24 = (ArrayList) obj;
                ArrayList arrayList25 = d08Var.b;
                String M07 = ag6.M0(2131752725, null);
                rfc rfcVar3 = new rfc(9);
                rfcVar3.d = -1;
                rfcVar3.m = M07;
                rfcVar3.M(d08Var.r);
                arrayList24.add(rfcVar3);
                arrayList24.add(rfc.D(null));
                if (d08Var.r) {
                    for (int i28 = 0; i28 < arrayList25.size(); i28++) {
                        if (i28 > 0) {
                            arrayList24.add(rfc.D(null));
                        }
                        a08 a08Var = (a08) arrayList25.get(i28);
                        if (!d08Var.Z()) {
                            int i29 = i28 * 3;
                            arrayList24.add(rfc.f(ag6.M0(2131752724, null), a08.a(a08Var.a), i29));
                            arrayList24.add(rfc.f(ag6.M0(2131752730, null), a08.a(a08Var.b), i29 + 1));
                            rfc e4 = rfc.e(i29 + 2, ag6.M0(2131745995, null));
                            e4.s = true;
                            arrayList24.add(e4);
                        }
                    }
                    if (d08Var.a0()) {
                        arrayList24.add(rfc.D(null));
                        rfc c2 = rfc.c(-2, R.drawable.menu_premium_clock_add, ag6.M0(2131752731, null));
                        c2.r = true;
                        arrayList24.add(c2);
                    }
                    arrayList24.add(rfc.D(ag6.M0(2131752726, null)));
                    break;
                }
                break;
            case 27:
                j38 j38Var = (j38) obj3;
                j38Var.c0(j38Var.i0((TLRPC.MessageMedia) obj, (TL_stories.MediaArea) obj2));
                break;
            case 28:
                ((ajb) obj3).Z(((Float) obj2).floatValue(), (Bitmap) obj);
                break;
            default:
                xo8 xo8Var = (xo8) obj3;
                g35 g35Var2 = xo8Var.G;
                Bitmap bitmap3 = (Bitmap) obj2;
                xo8Var.s = (Bitmap) obj;
                Paint paint = new Paint(1);
                xo8Var.x = paint;
                Bitmap bitmap4 = xo8Var.s;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap4, tileMode, tileMode);
                xo8Var.w = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                pl.i(colorMatrix, lvb.I.o() ? 0.05f : 0.25f);
                pl.h(colorMatrix, lvb.I.o() ? -0.02f : -0.04f);
                xo8Var.x.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                xo8Var.y = new Matrix();
                g35Var2.a(bitmap3);
                sl0.d(g35Var2, xo8Var.c);
                xo8Var.H.d();
                break;
        }
    }

    public /* synthetic */ ix4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
