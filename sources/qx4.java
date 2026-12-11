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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class qx4 implements qkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qx4(c cVar, p pVar) {
        this.a = (byte) 5;
        this.b = pVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0195  */
    @Override // qkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        xkc xkcVar;
        float f;
        int i;
        int i2;
        CharSequence charSequence;
        ArrayList arrayList;
        xk0 xk0Var;
        float f2;
        TL_stars.StarsAmount starsAmount;
        aeb aebVar;
        ArrayList<TLRPC.Message> arrayList2;
        int i3;
        byte b = this.a;
        boolean z = true;
        z = true;
        final byte b2 = 0;
        r13 = 0;
        r13 = 0;
        r13 = 0;
        int i4 = 0;
        r13 = false;
        boolean z2 = false;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                sx4 sx4Var = (sx4) obj3;
                if (obj != null && sx4Var.k1 == null && (obj instanceof vt6) && (xkcVar = sx4Var.l1) != null) {
                    xkcVar.a((vt6) obj);
                    break;
                }
                break;
            case 1:
                oz4 oz4Var = (oz4) obj3;
                TL_payments.StarGiftActiveAuctions starGiftActiveAuctions = (TL_payments.StarGiftActiveAuctions) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (starGiftActiveAuctions != null && tL_error == null && (starGiftActiveAuctions instanceof TL_payments.TL_starGiftActiveAuctions)) {
                    TL_payments.TL_starGiftActiveAuctions tL_starGiftActiveAuctions = (TL_payments.TL_starGiftActiveAuctions) starGiftActiveAuctions;
                    oz4Var.getMessagesController().k4(tL_starGiftActiveAuctions.users, false);
                    oz4Var.getMessagesController().d4(tL_starGiftActiveAuctions.chats, false);
                    ArrayList<TL_stars.TL_StarGiftActiveAuctionState> arrayList3 = tL_starGiftActiveAuctions.auctions;
                    int size = arrayList3.size();
                    int i5 = 0;
                    while (i5 < size) {
                        TL_stars.TL_StarGiftActiveAuctionState tL_StarGiftActiveAuctionState = arrayList3.get(i5);
                        i5++;
                        TL_stars.TL_StarGiftActiveAuctionState tL_StarGiftActiveAuctionState2 = tL_StarGiftActiveAuctionState;
                        oz4Var.a(tL_StarGiftActiveAuctionState2.gift, tL_StarGiftActiveAuctionState2.state, tL_StarGiftActiveAuctionState2.user_state);
                    }
                    break;
                }
                break;
            case 2:
                d25 d25Var = (d25) obj3;
                ArrayList arrayList4 = (ArrayList) obj;
                ((rhc) obj2).G = true;
                if (d25Var.f2) {
                    arrayList4.add(ggc.E(am.M(8.0f) + a.getCurrentActionBarHeight()));
                    if (TextUtils.isEmpty(d25Var.g2)) {
                        TLRPC.UserFull Y1 = li7.s1(d25Var.a).Y1(djc.h(d25Var.a).e());
                        if (Y1 == null) {
                            li7.s1(d25Var.a).f3(djc.h(d25Var.a).f(), 0, true, null);
                        }
                        if (d25Var.R1 != null) {
                            int size2 = arrayList4.size();
                            if (d25Var.R1.b) {
                                zo2 zo2Var = d25Var.S1;
                                if (zo2Var == null) {
                                    zo2Var = d25Var.V0(R.drawable.filled_gift_send, jwb.w0(jwb.Di, d25Var.H0));
                                    d25Var.S1 = zo2Var;
                                }
                                String M0 = jh6.M0(2131750060, null);
                                int i6 = a25.b;
                                f = 8.0f;
                                ggc L = ggc.L(a25.class);
                                f2 = 56.0f;
                                L.d = -97;
                                L.l = zo2Var;
                                L.m = M0;
                                L.n = null;
                                arrayList4.add(L);
                            } else {
                                f = 8.0f;
                                f2 = 56.0f;
                            }
                            b25 b25Var = d25Var.R1;
                            if (b25Var.c) {
                                int i7 = b25Var.d;
                                String G = i7 > 0 ? jh6.G(i7, "Gift2ExportTONUnlocksIn", new Object[0]) : null;
                                if (li7.s1(d25Var.a).n4.w0.f) {
                                    if (d25Var.T1 == null) {
                                        d25Var.T1 = d25Var.V0(R.drawable.filled_wallet_move, jwb.w0(jwb.Di, d25Var.H0));
                                    }
                                    String y = c.D(d25Var.a).y();
                                    if (G == null && y != null && y.length() >= 20) {
                                        int w0 = jwb.w0(jwb.r5, d25Var.H0);
                                        int length = y.length();
                                        int i8 = length - 8;
                                        int i9 = length - 4;
                                        String[] strArr = {y.substring(0, 4), y.substring(4, 8), y.substring(8, 10).concat(y.substring(length - 10, i8)), y.substring(i8, i9), y.substring(i9, length)};
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                        int i10 = 0;
                                        while (i10 < 5) {
                                            int length2 = spannableStringBuilder.length();
                                            spannableStringBuilder.append((CharSequence) strArr[i10]);
                                            spannableStringBuilder.setSpan(new w15(w0, i10 == 2), length2, spannableStringBuilder.length(), 33);
                                            i10++;
                                        }
                                        G = spannableStringBuilder;
                                    }
                                    zo2 zo2Var2 = d25Var.T1;
                                    String M02 = jh6.M0(2131750057, null);
                                    int i11 = a25.b;
                                    ggc L2 = ggc.L(a25.class);
                                    L2.d = -98;
                                    L2.l = zo2Var2;
                                    L2.m = M02;
                                    L2.n = G;
                                    arrayList4.add(L2);
                                } else {
                                    zo2 zo2Var3 = d25Var.U1;
                                    if (zo2Var3 == null) {
                                        zo2Var3 = d25Var.V0(R.drawable.fragment, -16777216);
                                        d25Var.U1 = zo2Var3;
                                    }
                                    String M03 = jh6.M0(2131749931, null);
                                    int i12 = a25.b;
                                    ggc L3 = ggc.L(a25.class);
                                    L3.d = -99;
                                    L3.l = zo2Var3;
                                    L3.m = M03;
                                    L3.n = G;
                                    arrayList4.add(L3);
                                }
                            }
                            i = (arrayList4.size() - size2) * am.M(f2);
                        } else {
                            f = 8.0f;
                            i = 0;
                        }
                        if (!d25Var.O1 && d25Var.Q1 == null && d25Var.R1 == null && Y1 != null && Y1.birthday == null) {
                            ggc c = ggc.c(1, R.drawable.menu_birthday, jh6.M0(2131749323, null));
                            c.r = true;
                            arrayList4.add(c);
                            i += am.M(50.0f);
                        }
                        if (d25Var.P1 != null) {
                            i = i + d25Var.U0(arrayList4, 2, jh6.M0(2131753697, null), d25Var.P1.c, null) + d25Var.U0(arrayList4, 3, jh6.M0(2131753690, null), d25Var.P1.b, null) + d25Var.U0(arrayList4, 4, jh6.M0(2131753691, null), d25Var.P1.d, null);
                        }
                        TLRPC.User f3 = djc.h(d25Var.a).f();
                        if (!d25Var.O1 && d25Var.Q1 == null && d25Var.R1 == null && f3 != null) {
                            ArrayList arrayList5 = new ArrayList(1);
                            arrayList5.add(f3);
                            i += d25Var.U0(arrayList4, 5, jh6.M0(2131750052, null), arrayList5, jh6.M0(2131750053, null));
                        }
                        li7 s1 = li7.s1(d25Var.a);
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = d25Var.a2;
                        int size3 = arrayList7.size();
                        int i13 = 0;
                        while (i13 < size3) {
                            Object obj4 = arrayList7.get(i13);
                            i13++;
                            TLRPC.User X1 = s1.X1(Long.valueOf(((TLRPC.TL_topPeer) obj4).peer.user_id));
                            if (X1 != null && !X1.self && !rjc.z(X1)) {
                                long j = X1.id;
                                xk0 xk0Var2 = d25Var.P1;
                                if (xk0Var2 == null || !xk0Var2.a(j)) {
                                    arrayList6.add(X1);
                                }
                            }
                        }
                        if (!d25Var.V1.isEmpty()) {
                            HashSet hashSet = new HashSet();
                            int size4 = arrayList6.size();
                            int i14 = 0;
                            while (i14 < size4) {
                                Object obj5 = arrayList6.get(i14);
                                i14++;
                                hashSet.add(Long.valueOf(((TLRPC.User) obj5).id));
                            }
                            ArrayList arrayList8 = d25Var.X1;
                            int size5 = arrayList8.size();
                            int i15 = 0;
                            while (i15 < size5) {
                                Object obj6 = arrayList8.get(i15);
                                i15++;
                                hashSet.add(Long.valueOf(((TLRPC.TL_contact) obj6).user_id));
                            }
                            ArrayList arrayList9 = new ArrayList();
                            for (TLRPC.User user : d25Var.V1.values()) {
                                if (!hashSet.contains(Long.valueOf(user.id))) {
                                    arrayList9.add(user);
                                }
                            }
                            i += d25Var.U0(arrayList4, 7, null, arrayList9, null);
                        }
                        ArrayList arrayList10 = arrayList6;
                        int U0 = i + d25Var.U0(arrayList4, 6, jh6.M0(2131749437, null), arrayList6, null);
                        long e = djc.h(d25Var.a).e();
                        i2 = U0;
                        int i16 = 0;
                        while (i16 < d25Var.Z1.size()) {
                            String str = (String) d25Var.Z1.get(i16);
                            ArrayList arrayList11 = (ArrayList) d25Var.Y1.get(str);
                            if (arrayList11 == null) {
                                arrayList = arrayList10;
                            } else {
                                arrayList10.clear();
                                int size6 = arrayList11.size();
                                int i17 = 0;
                                while (i17 < size6) {
                                    Object obj7 = arrayList11.get(i17);
                                    i17++;
                                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj7;
                                    long j2 = tL_contact.user_id;
                                    if (j2 != e && ((xk0Var = d25Var.P1) == null || !xk0Var.a(j2))) {
                                        TLRPC.User X12 = s1.X1(Long.valueOf(tL_contact.user_id));
                                        if (X12 != null) {
                                            arrayList10.add(X12);
                                        }
                                    }
                                }
                                arrayList = arrayList10;
                                i2 += d25Var.U0(arrayList4, i16 + 8, str.toUpperCase(), arrayList, null);
                            }
                            i16++;
                            arrayList10 = arrayList;
                        }
                        charSequence = null;
                    } else {
                        if (!d25Var.b2.isEmpty() || !d25Var.c2.isEmpty()) {
                            int U02 = d25Var.U0(arrayList4, 1, null, d25Var.b2, null);
                            boolean isEmpty = d25Var.b2.isEmpty();
                            ArrayList arrayList12 = d25Var.c2;
                            int i18 = 0;
                            for (int i19 = 0; i19 < arrayList12.size(); i19++) {
                                if (i19 == 0 && isEmpty) {
                                    i18 += d25.d1(null, arrayList4);
                                }
                                TLRPC.Chat chat = (TLRPC.Chat) arrayList12.get(i19);
                                int i20 = x15.b;
                                ggc L4 = ggc.L(x15.class);
                                L4.d = 1;
                                L4.y = -chat.id;
                                L4.H = chat;
                                arrayList4.add(L4);
                                i18 += am.M(56.0f);
                            }
                            i2 = U02 + i18;
                        } else if (d25Var.h2 >= 0) {
                            int d1 = d25.d1(null, arrayList4);
                            for (int i21 = 0; i21 < 3; i21++) {
                                arrayList4.add(ggc.q(i21, 6));
                            }
                            i2 = am.M(168.0f) + d1;
                        } else {
                            arrayList4.add(j32.i(jh6.M0(2131745463, null), jh6.M0(2131747829, null)));
                            i2 = am.M(200.0f);
                        }
                        f = 8.0f;
                        charSequence = null;
                    }
                    arrayList4.add(ggc.D(charSequence));
                    int M = am.M(12.0f) + i2;
                    int measuredHeight = d25Var.j1.getMeasuredHeight();
                    if (measuredHeight <= 0) {
                        measuredHeight = am.q.y;
                    }
                    arrayList4.add(ggc.E(Math.max(0, am.M(2.0f) + (((measuredHeight - am.m) - (am.M(f) + a.getCurrentActionBarHeight())) - M))));
                    break;
                }
                break;
            case 3:
                ((a35) obj3).T0((ArrayList) obj, (rhc) obj2);
                break;
            case 4:
                TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus = (TLRPC.TL_starsRevenueStatus) obj;
                ((p08) obj3).a(Long.valueOf(Math.max(0L, (tL_starsRevenueStatus == null || (starsAmount = tL_starsRevenueStatus.available_balance) == null || !tL_starsRevenueStatus.withdrawal_enabled) ? 0L : starsAmount.amount)), (TLRPC.TL_error) obj2);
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
                s85 s85Var = (s85) obj3;
                TL_wallet.walletStakingInfo walletstakinginfo = (TL_wallet.walletStakingInfo) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                s85Var.d = -1;
                if (walletstakinginfo != null) {
                    s85Var.l(walletstakinginfo);
                    break;
                } else if (tL_error2 != null) {
                    lf4.d("wallet staking: getStakingInfo " + tL_error2.text);
                    if ("WALLET_STAKING_DISABLED".equals(tL_error2.text) || "WALLET_CREATING".equals(tL_error2.text) || "WALLET_UNAVAILABLE".equals(tL_error2.text)) {
                        s85Var.l(null);
                        break;
                    }
                }
                break;
            case 7:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((t75) obj3).a((tL_error3 == null && (((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue)) ? null : la5.z(tL_error3, "closeSession"));
                break;
            case 8:
                la5 la5Var = (la5) obj3;
                TL_wallet.tonConnectSessions tonconnectsessions = (TL_wallet.tonConnectSessions) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                c cVar = la5Var.b;
                ArrayList arrayList13 = la5Var.d;
                la5Var.e = -1;
                if (tL_error4 != null || tonconnectsessions == null) {
                    la5.z(tL_error4, "getSessions");
                    cVar.W();
                    break;
                } else {
                    arrayList13.clear();
                    ArrayList<TL_wallet.tonConnectSession> arrayList14 = tonconnectsessions.sessions;
                    if (arrayList14 != null) {
                        arrayList13.addAll(arrayList14);
                    }
                    cVar.W();
                    break;
                }
            case 9:
                ((db5) obj3).b0((ArrayList) obj, (rhc) obj2);
                break;
            case 10:
                ((ArrayList) obj).add(ggc.j(-1, ((jj5) obj3).P1));
                break;
            case 11:
                ik5 ik5Var = (ik5) obj3;
                ArrayList arrayList15 = (ArrayList) obj;
                ArrayList arrayList16 = new ArrayList(0);
                ik5Var.c = arrayList16;
                arrayList16.addAll(pk5.a(ik5Var.a).f);
                if (!ik5Var.c.isEmpty()) {
                    for (int i22 = 0; i22 < ik5Var.c.size(); i22++) {
                        String str3 = (String) ik5Var.c.get(i22);
                        if (str3.startsWith("#") || str3.startsWith("$")) {
                            arrayList15.add(ggc.c(i22 + 1, str3.startsWith("$") ? R.drawable.menu_cashtag : R.drawable.menu_hashtag, str3.substring(1)));
                        }
                    }
                    arrayList15.add(ggc.c(0, R.drawable.msg_clear_recent, jh6.M0(2131752048, null)));
                    break;
                }
                break;
            case 12:
                qk5 qk5Var = (qk5) obj3;
                ArrayList arrayList17 = (ArrayList) obj;
                ArrayList arrayList18 = qk5Var.R;
                boolean z3 = qk5Var.S && (aebVar = qk5Var.T) != null && aebVar.i.size() > 0;
                if (z3) {
                    aeb aebVar2 = qk5Var.T;
                    int i23 = ni7.b;
                    ggc L5 = ggc.L(ni7.class);
                    L5.H = aebVar2;
                    arrayList17.add(L5);
                }
                qk5Var.U = z3;
                while (b2 < arrayList18.size()) {
                    int i24 = b2 + 1;
                    ca7 ca7Var = (ca7) arrayList18.get(b2);
                    ggc ggcVar = new ggc(33);
                    ggcVar.d = i24;
                    ggcVar.H = ca7Var;
                    arrayList17.add(ggcVar);
                    b2 = i24;
                }
                if (qk5Var.V || !qk5Var.Y) {
                    arrayList17.add(ggc.q(-2, 1));
                    arrayList17.add(ggc.q(-3, 1));
                    arrayList17.add(ggc.q(-4, 1));
                }
                if (!qk5Var.U && z3) {
                    am.f3(new cb5(qk5Var, (byte) 11));
                    break;
                }
                break;
            case 13:
                qz5 qz5Var = (qz5) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Bitmap bitmap2 = (Bitmap) obj2;
                uz5 uz5Var = qz5Var.L;
                uz5Var.f.setAlpha(1.0f);
                if (uz5Var.u) {
                    qz5Var.d = bitmap;
                }
                r45 r45Var = uz5Var.n;
                if (r45Var != null) {
                    r45Var.b(bitmap2);
                    em0.d(uz5Var.n, qz5Var);
                    ViewGroup viewGroup = uz5Var.H;
                    if (viewGroup != null) {
                        viewGroup.invalidate();
                        break;
                    }
                }
                break;
            case 14:
                wb6 wb6Var = (wb6) obj3;
                TL_aicompose.Tones tones = (TL_aicompose.Tones) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                wb6Var.c();
                if (tones instanceof TL_aicompose.TL_tones) {
                    TL_aicompose.TL_tones tL_tones = (TL_aicompose.TL_tones) tones;
                    li7.s1(wb6Var.b).k4(tL_tones.users, false);
                    e S = LaunchActivity.S();
                    if (S != null && !tL_tones.tones.isEmpty()) {
                        new f0(S.getContext(), tL_tones.tones.get(0), S.getResourceProvider()).show();
                        break;
                    }
                } else if (tL_error5 != null) {
                    if ("AICOMPOSE_TONE_SLUG_INVALID".equalsIgnoreCase(tL_error5.text)) {
                        ku2.u(null, 2131754971, wb6.d(), R.raw.error, 36);
                        break;
                    } else {
                        wb6.d().g0(tL_error5, false);
                        break;
                    }
                }
                break;
            case 15:
                oi6 oi6Var = (oi6) obj3;
                ArrayList arrayList19 = (ArrayList) obj;
                String M04 = jh6.M0(2131752673, null);
                String M05 = jh6.M0(2131752667, null);
                ggc ggcVar2 = new ggc(2);
                ggcVar2.m = M04;
                ggcVar2.p = M05;
                ggcVar2.k = R.raw.biz_map;
                arrayList19.add(ggcVar2);
                arrayList19.add(ggc.k(oi6Var.d));
                arrayList19.add(ggc.D(null));
                ggc i25 = ggc.i(1, jh6.M0(2131752666, null));
                i25.M(oi6Var.x != null);
                arrayList19.add(i25);
                if (oi6Var.x != null) {
                    arrayList19.add(ggc.k(oi6Var.f));
                }
                arrayList19.add(ggc.D(null));
                if (oi6Var.w != null && (oi6Var.x != null || !TextUtils.isEmpty(oi6Var.y))) {
                    z2 = true;
                }
                oi6Var.G = z2;
                if (z2) {
                    ggc e2 = ggc.e(2, jh6.M0(2131752671, null));
                    e2.s = true;
                    arrayList19.add(e2);
                    arrayList19.add(ggc.D(null));
                }
                oi6Var.a0(true);
                break;
            case 16:
                zl6 zl6Var = (zl6) obj3;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                nn6 nn6Var = zl6Var.Q;
                zl6Var.J = false;
                if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
                    zl6Var.n();
                    nn6Var.M1(false, true);
                    zl6Var.postDelayed(new b76(zl6Var, auth_authorization, (byte) 21), 150L);
                    break;
                } else {
                    nn6Var.z1(false, true);
                    if (tL_error6.text.contains("PHONE_NUMBER_INVALID")) {
                        nn6Var.A1(jh6.M0(2131745726, null), jh6.M0(2131748909, "InvalidPhoneNumber"));
                        break;
                    } else if (!tL_error6.text.contains("PHONE_CODE_EMPTY") && !tL_error6.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error6.text.contains("PHONE_CODE_EXPIRED")) {
                            zl6Var.c(true);
                            nn6Var.L1(0, true, null, true);
                            nn6Var.A1(jh6.M0(2131745726, null), jh6.M0(2131751980, "CodeExpired"));
                            break;
                        } else if (tL_error6.text.contains("FIRSTNAME_INVALID")) {
                            nn6Var.A1(jh6.M0(2131745726, null), jh6.M0(2131748912, "InvalidFirstName"));
                            break;
                        } else if (tL_error6.text.contains("LASTNAME_INVALID")) {
                            nn6Var.A1(jh6.M0(2131745726, null), jh6.M0(2131748910, "InvalidLastName"));
                            break;
                        } else {
                            nn6Var.A1(jh6.M0(2131745726, null), tL_error6.text);
                            break;
                        }
                    } else {
                        nn6Var.A1(jh6.M0(2131745726, null), jh6.M0(2131748913, "InvalidCode"));
                        break;
                    }
                }
                break;
            case 17:
                rx6 rx6Var = (rx6) obj3;
                TLRPC.contacts_TopPeers contacts_toppeers = (TLRPC.contacts_TopPeers) obj;
                if (contacts_toppeers instanceof TLRPC.TL_contacts_topPeers) {
                    TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) contacts_toppeers;
                    rx6Var.getMessagesController().k4(tL_contacts_topPeers.users, false);
                    rx6Var.getMessagesController().d4(tL_contacts_topPeers.chats, false);
                    int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    for (int i26 = 0; i26 < tL_contacts_topPeers.categories.size(); i26++) {
                        TLRPC.TL_topPeerCategoryPeers tL_topPeerCategoryPeers = tL_contacts_topPeers.categories.get(i26);
                        TLRPC.TopPeerCategory topPeerCategory = tL_topPeerCategoryPeers.category;
                        boolean z4 = topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsInline;
                        ArrayList<TLRPC.TL_topPeer> arrayList20 = tL_topPeerCategoryPeers.peers;
                        if (z4) {
                            rx6Var.k1 = arrayList20;
                            rx6Var.getUserConfig().F = currentTimeMillis;
                        } else if (topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsApp) {
                            rx6Var.m1 = arrayList20;
                            rx6Var.getUserConfig().H = currentTimeMillis;
                        } else if (topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsGuestChat) {
                            rx6Var.l1 = arrayList20;
                            rx6Var.getUserConfig().G = currentTimeMillis;
                        } else {
                            rx6Var.j1 = arrayList20;
                            long e3 = rx6Var.getUserConfig().e();
                            int i27 = 0;
                            while (true) {
                                if (i27 < rx6Var.j1.size()) {
                                    if (((TLRPC.TL_topPeer) rx6Var.j1.get(i27)).peer.user_id == e3) {
                                        rx6Var.j1.remove(i27);
                                    } else {
                                        i27++;
                                    }
                                }
                            }
                            rx6Var.getUserConfig().E = (int) (System.currentTimeMillis() / 1000);
                        }
                    }
                    rx6Var.getUserConfig().u(false);
                    rx6Var.o();
                    rx6Var.getNotificationCenter().k(84, new Object[0]);
                    rx6Var.getNotificationCenter().k(85, new Object[0]);
                    rx6Var.getNotificationCenter().k(86, new Object[0]);
                    rx6Var.getNotificationCenter().k(87, new Object[0]);
                    rx6Var.getMessagesStorage().a.b(new jn6((Object) rx6Var, (Object) tL_contacts_topPeers, (byte) 13));
                    break;
                } else if (contacts_toppeers instanceof TLRPC.TL_contacts_topPeersDisabled) {
                    rx6Var.getUserConfig().W = false;
                    rx6Var.getUserConfig().s = (int) (System.currentTimeMillis() / 1000);
                    rx6Var.getUserConfig().u(false);
                    rx6Var.H();
                    break;
                }
                break;
            case 18:
                c48 c48Var = (c48) obj3;
                c48Var.A0 = ((Integer) obj).intValue();
                c48Var.B0 = ((Integer) obj2).intValue();
                am.g3(new s76(c48Var, (byte) 29), 60L);
                break;
            case 19:
                tv2 tv2Var = (tv2) obj3;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                if (((TLRPC.TL_error) obj2) == null && messages_messages != null && (arrayList2 = messages_messages.messages) != null && !arrayList2.isEmpty()) {
                    i4 = messages_messages.messages.get(0).id;
                }
                am.f3(new zf7(tv2Var, i4, (byte) 1));
                break;
            case 20:
                lp2 lp2Var = (lp2) obj3;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                if (tL_error7 != null) {
                    lp2Var.a(null, tL_error7);
                    break;
                } else {
                    lp2Var.a(new TLRPC.TL_boolTrue(), null);
                    break;
                }
            case 21:
                j81 j81Var = (j81) obj3;
                TL_account.WebBrowserSettings webBrowserSettings = (TL_account.WebBrowserSettings) obj;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj2;
                if (webBrowserSettings instanceof TL_account.TL_webBrowserSettings) {
                    TL_account.TL_webBrowserSettings tL_webBrowserSettings = (TL_account.TL_webBrowserSettings) webBrowserSettings;
                    j81Var.a(Boolean.FALSE, tL_webBrowserSettings, Long.valueOf(tL_webBrowserSettings.hash), Boolean.TRUE);
                    break;
                } else if (webBrowserSettings instanceof TL_account.TL_webBrowserSettingsNotModified) {
                    Object obj8 = Boolean.TRUE;
                    j81Var.a(obj8, null, 0L, obj8);
                    break;
                } else {
                    lf4.d("getting web settings error ".concat(tL_error8 != null ? tL_error8.code + " " + tL_error8.text : ""));
                    Object obj9 = Boolean.FALSE;
                    if (tL_error8 != null && ((i3 = tL_error8.code) == -2000 || i3 == -2001)) {
                        z = false;
                    }
                    j81Var.a(obj9, null, 0L, Boolean.valueOf(z));
                    break;
                }
            case 22:
                ((ArrayList) obj).add(ggc.k(((yq7) obj3).P1));
                break;
            case 23:
                final ss7 ss7Var = (ss7) obj3;
                final long longValue = ((Long) obj).longValue();
                uz5 K = uz5.K(ss7Var, (View) obj2);
                K.Z(jwb.b0(am.M(16.0f), ss7Var.getThemedColor(jwb.d6)));
                K.s = (short) 51;
                K.Y(5);
                K.b(R.drawable.msg_message, jh6.M0(2131747938, null), new Runnable() { // from class: ps7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        long j3 = longValue;
                        ss7 ss7Var2 = ss7Var;
                        switch (b3) {
                            case 0:
                                ss7Var2.j0(j3);
                                break;
                            default:
                                ss7Var2.h0(j3);
                                break;
                        }
                    }
                }, false);
                String M06 = jh6.M0(2131747469, null);
                final byte b3 = true ? (byte) 1 : (byte) 0;
                K.b(R.drawable.msg_viewintopic, M06, new Runnable() { // from class: ps7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        long j3 = longValue;
                        ss7 ss7Var2 = ss7Var;
                        switch (b32) {
                            case 0:
                                ss7Var2.j0(j3);
                                break;
                            default:
                                ss7Var2.h0(j3);
                                break;
                        }
                    }
                }, false);
                K.c0();
                break;
            case 24:
                sz7 sz7Var = (sz7) obj3;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                TextView textView = sz7Var.W1;
                sz7Var.a2 = null;
                if (wallettransaction2 != null) {
                    long j3 = wallettransaction2.fee;
                    if (j3 > 0) {
                        sz7Var.b2 = j3;
                        textView.setText(jh6.a0(null, null, 2131749556, q08.n(j3)));
                        if (!sz7Var.g2) {
                            sz7Var.g2 = false;
                            am.r(sz7Var.h2);
                            sz7Var.Y1.setLoading(false);
                            sz7Var.V0();
                            break;
                        }
                    }
                }
                textView.setVisibility(8);
                if (!sz7Var.g2) {
                }
                break;
            case 25:
                ((c18) obj3).c0((ArrayList) obj);
                break;
            case 26:
                e18 e18Var = (e18) obj3;
                ArrayList arrayList21 = (ArrayList) obj;
                ArrayList arrayList22 = e18Var.b;
                String M07 = jh6.M0(2131752727, null);
                ggc ggcVar3 = new ggc(9);
                ggcVar3.d = -1;
                ggcVar3.m = M07;
                ggcVar3.M(e18Var.r);
                arrayList21.add(ggcVar3);
                arrayList21.add(ggc.D(null));
                if (e18Var.r) {
                    for (int i28 = 0; i28 < arrayList22.size(); i28++) {
                        if (i28 > 0) {
                            arrayList21.add(ggc.D(null));
                        }
                        b18 b18Var = (b18) arrayList22.get(i28);
                        if (!e18Var.a0()) {
                            int i29 = i28 * 3;
                            arrayList21.add(ggc.f(jh6.M0(2131752726, null), b18.a(b18Var.a), i29));
                            arrayList21.add(ggc.f(jh6.M0(2131752732, null), b18.a(b18Var.b), i29 + 1));
                            ggc e4 = ggc.e(i29 + 2, jh6.M0(2131745979, null));
                            e4.s = true;
                            arrayList21.add(e4);
                        }
                    }
                    if (e18Var.b0()) {
                        arrayList21.add(ggc.D(null));
                        ggc c2 = ggc.c(-2, R.drawable.menu_premium_clock_add, jh6.M0(2131752733, null));
                        c2.r = true;
                        arrayList21.add(c2);
                    }
                    arrayList21.add(ggc.D(jh6.M0(2131752728, null)));
                    break;
                }
                break;
            case 27:
                m48 m48Var = (m48) obj3;
                m48Var.U(m48Var.a0((TLRPC.MessageMedia) obj, (TL_stories.MediaArea) obj2));
                break;
            case 28:
                ((akb) obj3).R(((Float) obj2).floatValue(), (Bitmap) obj);
                break;
            default:
                aq8 aq8Var = (aq8) obj3;
                r45 r45Var2 = aq8Var.G;
                Bitmap bitmap3 = (Bitmap) obj2;
                aq8Var.s = (Bitmap) obj;
                Paint paint = new Paint(1);
                aq8Var.x = paint;
                Bitmap bitmap4 = aq8Var.s;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap4, tileMode, tileMode);
                aq8Var.w = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                am.i(colorMatrix, jwb.I.o() ? 0.05f : 0.25f);
                am.h(colorMatrix, jwb.I.o() ? -0.02f : -0.04f);
                aq8Var.x.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                aq8Var.y = new Matrix();
                r45Var2.b(bitmap3);
                em0.d(r45Var2, aq8Var.c);
                aq8Var.H.d();
                break;
        }
    }

    public /* synthetic */ qx4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
