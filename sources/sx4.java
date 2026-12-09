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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sx4 implements zkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sx4(c cVar, p pVar) {
        this.a = (byte) 5;
        this.b = pVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0197  */
    @Override // zkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        glc glcVar;
        float f;
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i2;
        CharSequence charSequence;
        ArrayList arrayList3;
        ArrayList arrayList4;
        wk0 wk0Var;
        float f2;
        TL_stars.StarsAmount starsAmount;
        feb febVar;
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
                ux4 ux4Var = (ux4) obj3;
                if (obj != null && ux4Var.k1 == null && (obj instanceof hu6) && (glcVar = ux4Var.l1) != null) {
                    glcVar.a((hu6) obj);
                    break;
                }
                break;
            case 1:
                qz4 qz4Var = (qz4) obj3;
                TL_payments.StarGiftActiveAuctions starGiftActiveAuctions = (TL_payments.StarGiftActiveAuctions) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (starGiftActiveAuctions != null && tL_error == null && (starGiftActiveAuctions instanceof TL_payments.TL_starGiftActiveAuctions)) {
                    TL_payments.TL_starGiftActiveAuctions tL_starGiftActiveAuctions = (TL_payments.TL_starGiftActiveAuctions) starGiftActiveAuctions;
                    qz4Var.getMessagesController().k4(tL_starGiftActiveAuctions.users, false);
                    qz4Var.getMessagesController().d4(tL_starGiftActiveAuctions.chats, false);
                    ArrayList<TL_stars.TL_StarGiftActiveAuctionState> arrayList6 = tL_starGiftActiveAuctions.auctions;
                    int size = arrayList6.size();
                    int i5 = 0;
                    while (i5 < size) {
                        TL_stars.TL_StarGiftActiveAuctionState tL_StarGiftActiveAuctionState = arrayList6.get(i5);
                        i5++;
                        TL_stars.TL_StarGiftActiveAuctionState tL_StarGiftActiveAuctionState2 = tL_StarGiftActiveAuctionState;
                        qz4Var.a(tL_StarGiftActiveAuctionState2.gift, tL_StarGiftActiveAuctionState2.state, tL_StarGiftActiveAuctionState2.user_state);
                    }
                    break;
                }
                break;
            case 2:
                d25 d25Var = (d25) obj3;
                ArrayList arrayList7 = (ArrayList) obj;
                ((bic) obj2).G = true;
                if (d25Var.f2) {
                    arrayList7.add(sgc.E(bm.M(8.0f) + a.getCurrentActionBarHeight()));
                    if (TextUtils.isEmpty(d25Var.g2)) {
                        TLRPC.UserFull Y1 = xi7.s1(d25Var.a).Y1(njc.h(d25Var.a).e());
                        if (Y1 == null) {
                            xi7.s1(d25Var.a).f3(njc.h(d25Var.a).f(), 0, true, null);
                        }
                        if (d25Var.R1 != null) {
                            int size2 = arrayList7.size();
                            if (d25Var.R1.b) {
                                zo2 zo2Var = d25Var.S1;
                                if (zo2Var == null) {
                                    f = 8.0f;
                                    zo2Var = d25Var.V0(R.drawable.filled_gift_send, nwb.w0(nwb.Di, d25Var.H0));
                                    d25Var.S1 = zo2Var;
                                } else {
                                    f = 8.0f;
                                }
                                String M0 = kh6.M0(2131750059, null);
                                int i6 = a25.b;
                                f2 = 56.0f;
                                sgc L = sgc.L(a25.class);
                                L.d = -97;
                                L.l = zo2Var;
                                L.m = M0;
                                L.n = null;
                                arrayList7.add(L);
                            } else {
                                f = 8.0f;
                                f2 = 56.0f;
                            }
                            b25 b25Var = d25Var.R1;
                            if (b25Var.c) {
                                int i7 = b25Var.d;
                                String G = i7 > 0 ? kh6.G(i7, "Gift2ExportTONUnlocksIn", new Object[0]) : null;
                                if (xi7.s1(d25Var.a).n4.x0.f) {
                                    if (d25Var.T1 == null) {
                                        d25Var.T1 = d25Var.V0(R.drawable.filled_wallet_move, nwb.w0(nwb.Di, d25Var.H0));
                                    }
                                    String y = c.D(d25Var.a).y();
                                    if (G == null && y != null && y.length() >= 20) {
                                        int w0 = nwb.w0(nwb.r5, d25Var.H0);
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
                                    String M02 = kh6.M0(2131750056, null);
                                    int i11 = a25.b;
                                    sgc L2 = sgc.L(a25.class);
                                    L2.d = -98;
                                    L2.l = zo2Var2;
                                    L2.m = M02;
                                    L2.n = G;
                                    arrayList7.add(L2);
                                } else {
                                    zo2 zo2Var3 = d25Var.U1;
                                    if (zo2Var3 == null) {
                                        zo2Var3 = d25Var.V0(R.drawable.fragment, -16777216);
                                        d25Var.U1 = zo2Var3;
                                    }
                                    String M03 = kh6.M0(2131749930, null);
                                    int i12 = a25.b;
                                    sgc L3 = sgc.L(a25.class);
                                    L3.d = -99;
                                    L3.l = zo2Var3;
                                    L3.m = M03;
                                    L3.n = G;
                                    arrayList7.add(L3);
                                }
                            }
                            i = (arrayList7.size() - size2) * bm.M(f2);
                        } else {
                            f = 8.0f;
                            i = 0;
                        }
                        if (!d25Var.O1 && d25Var.Q1 == null && d25Var.R1 == null && Y1 != null && Y1.birthday == null) {
                            sgc c = sgc.c(1, R.drawable.menu_birthday, kh6.M0(2131749331, null));
                            c.r = true;
                            arrayList7.add(c);
                            i += bm.M(50.0f);
                        }
                        if (d25Var.P1 != null) {
                            arrayList = arrayList7;
                            i = i + d25Var.U0(arrayList, 2, kh6.M0(2131753696, null), d25Var.P1.c, null) + d25Var.U0(arrayList, 3, kh6.M0(2131753689, null), d25Var.P1.b, null) + d25Var.U0(arrayList, 4, kh6.M0(2131753690, null), d25Var.P1.d, null);
                        } else {
                            arrayList = arrayList7;
                        }
                        TLRPC.User f3 = njc.h(d25Var.a).f();
                        if (!d25Var.O1 && d25Var.Q1 == null && d25Var.R1 == null && f3 != null) {
                            ArrayList arrayList8 = new ArrayList(1);
                            arrayList8.add(f3);
                            i += d25Var.U0(arrayList, 5, kh6.M0(2131750051, null), arrayList8, kh6.M0(2131750052, null));
                        }
                        xi7 s1 = xi7.s1(d25Var.a);
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = d25Var.a2;
                        int size3 = arrayList10.size();
                        int i13 = 0;
                        while (i13 < size3) {
                            Object obj4 = arrayList10.get(i13);
                            i13++;
                            TLRPC.User X1 = s1.X1(Long.valueOf(((TLRPC.TL_topPeer) obj4).peer.user_id));
                            if (X1 != null && !X1.self && !bkc.z(X1)) {
                                long j = X1.id;
                                wk0 wk0Var2 = d25Var.P1;
                                if (wk0Var2 == null || !wk0Var2.a(j)) {
                                    arrayList9.add(X1);
                                }
                            }
                        }
                        if (!d25Var.V1.isEmpty()) {
                            HashSet hashSet = new HashSet();
                            int size4 = arrayList9.size();
                            int i14 = 0;
                            while (i14 < size4) {
                                Object obj5 = arrayList9.get(i14);
                                i14++;
                                hashSet.add(Long.valueOf(((TLRPC.User) obj5).id));
                            }
                            ArrayList arrayList11 = d25Var.X1;
                            int size5 = arrayList11.size();
                            int i15 = 0;
                            while (i15 < size5) {
                                Object obj6 = arrayList11.get(i15);
                                i15++;
                                hashSet.add(Long.valueOf(((TLRPC.TL_contact) obj6).user_id));
                            }
                            ArrayList arrayList12 = new ArrayList();
                            for (TLRPC.User user : d25Var.V1.values()) {
                                if (!hashSet.contains(Long.valueOf(user.id))) {
                                    arrayList12.add(user);
                                }
                            }
                            i += d25Var.U0(arrayList, 7, null, arrayList12, null);
                        }
                        ArrayList arrayList13 = arrayList9;
                        int U0 = i + d25Var.U0(arrayList, 6, kh6.M0(2131749445, null), arrayList9, null);
                        long e = njc.h(d25Var.a).e();
                        int i16 = 0;
                        while (i16 < d25Var.Z1.size()) {
                            String str = (String) d25Var.Z1.get(i16);
                            ArrayList arrayList14 = (ArrayList) d25Var.Y1.get(str);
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
                                    if (j2 != e && ((wk0Var = d25Var.P1) == null || !wk0Var.a(j2))) {
                                        TLRPC.User X12 = s1.X1(Long.valueOf(tL_contact.user_id));
                                        if (X12 != null) {
                                            arrayList13.add(X12);
                                        }
                                    }
                                }
                                arrayList3 = arrayList13;
                                int U02 = d25Var.U0(arrayList, i16 + 8, str.toUpperCase(), arrayList3, null);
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
                        if (d25Var.b2.isEmpty() && d25Var.c2.isEmpty()) {
                            if (d25Var.h2 >= 0) {
                                int d1 = d25.d1(null, arrayList7);
                                for (int i18 = 0; i18 < 3; i18++) {
                                    arrayList7.add(sgc.q(i18, 6));
                                }
                                i2 = bm.M(168.0f) + d1;
                            } else {
                                arrayList7.add(n32.i(kh6.M0(2131745471, null), kh6.M0(2131747837, null)));
                                i2 = bm.M(200.0f);
                            }
                            arrayList2 = arrayList7;
                        } else {
                            int U03 = d25Var.U0(arrayList7, 1, null, d25Var.b2, null);
                            boolean isEmpty = d25Var.b2.isEmpty();
                            ArrayList arrayList15 = d25Var.c2;
                            int i19 = 0;
                            for (int i20 = 0; i20 < arrayList15.size(); i20++) {
                                if (i20 == 0 && isEmpty) {
                                    i19 += d25.d1(null, arrayList7);
                                }
                                TLRPC.Chat chat = (TLRPC.Chat) arrayList15.get(i20);
                                int i21 = x15.b;
                                sgc L4 = sgc.L(x15.class);
                                L4.d = 1;
                                L4.y = -chat.id;
                                L4.H = chat;
                                arrayList7.add(L4);
                                i19 += bm.M(56.0f);
                            }
                            i2 = U03 + i19;
                            arrayList2 = arrayList7;
                        }
                        f = 8.0f;
                        charSequence = null;
                    }
                    arrayList2.add(sgc.D(charSequence));
                    int M = bm.M(12.0f) + i2;
                    int measuredHeight = d25Var.j1.getMeasuredHeight();
                    if (measuredHeight <= 0) {
                        measuredHeight = bm.q.y;
                    }
                    arrayList2.add(sgc.E(Math.max(0, bm.M(2.0f) + (((measuredHeight - bm.m) - (bm.M(f) + a.getCurrentActionBarHeight())) - M))));
                    break;
                }
                break;
            case 3:
                ((a35) obj3).T0((ArrayList) obj, (bic) obj2);
                break;
            case 4:
                TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus = (TLRPC.TL_starsRevenueStatus) obj;
                ((z08) obj3).a(Long.valueOf(Math.max(0L, (tL_starsRevenueStatus == null || (starsAmount = tL_starsRevenueStatus.available_balance) == null || !tL_starsRevenueStatus.withdrawal_enabled) ? 0L : starsAmount.amount)), (TLRPC.TL_error) obj2);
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
                t85 t85Var = (t85) obj3;
                TL_wallet.walletStakingInfo walletstakinginfo = (TL_wallet.walletStakingInfo) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                t85Var.d = -1;
                if (walletstakinginfo != null) {
                    t85Var.l(walletstakinginfo);
                    break;
                } else if (tL_error2 != null) {
                    mf4.d("wallet staking: getStakingInfo " + tL_error2.text);
                    if ("WALLET_STAKING_DISABLED".equals(tL_error2.text) || "WALLET_CREATING".equals(tL_error2.text) || "WALLET_UNAVAILABLE".equals(tL_error2.text)) {
                        t85Var.l(null);
                        break;
                    }
                }
                break;
            case 7:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((u75) obj3).a((tL_error3 == null && (((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue)) ? null : ma5.z(tL_error3, "closeSession"));
                break;
            case 8:
                ma5 ma5Var = (ma5) obj3;
                TL_wallet.tonConnectSessions tonconnectsessions = (TL_wallet.tonConnectSessions) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                c cVar = ma5Var.b;
                ArrayList arrayList16 = ma5Var.d;
                ma5Var.e = -1;
                if (tL_error4 != null || tonconnectsessions == null) {
                    ma5.z(tL_error4, "getSessions");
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
                ((db5) obj3).a0((ArrayList) obj, (bic) obj2);
                break;
            case 10:
                ((ArrayList) obj).add(sgc.j(-1, ((kj5) obj3).P1));
                break;
            case 11:
                jk5 jk5Var = (jk5) obj3;
                ArrayList arrayList18 = (ArrayList) obj;
                ArrayList arrayList19 = new ArrayList(0);
                jk5Var.c = arrayList19;
                arrayList19.addAll(qk5.a(jk5Var.a).f);
                if (!jk5Var.c.isEmpty()) {
                    for (int i22 = 0; i22 < jk5Var.c.size(); i22++) {
                        String str3 = (String) jk5Var.c.get(i22);
                        if (str3.startsWith("#") || str3.startsWith("$")) {
                            arrayList18.add(sgc.c(i22 + 1, str3.startsWith("$") ? R.drawable.menu_cashtag : R.drawable.menu_hashtag, str3.substring(1)));
                        }
                    }
                    arrayList18.add(sgc.c(0, R.drawable.msg_clear_recent, kh6.M0(2131752047, null)));
                    break;
                }
                break;
            case 12:
                rk5 rk5Var = (rk5) obj3;
                ArrayList arrayList20 = (ArrayList) obj;
                ArrayList arrayList21 = rk5Var.R;
                boolean z3 = rk5Var.S && (febVar = rk5Var.T) != null && febVar.i.size() > 0;
                if (z3) {
                    feb febVar2 = rk5Var.T;
                    int i23 = zi7.b;
                    sgc L5 = sgc.L(zi7.class);
                    L5.H = febVar2;
                    arrayList20.add(L5);
                }
                rk5Var.U = z3;
                while (b3 < arrayList21.size()) {
                    int i24 = b3 + 1;
                    pa7 pa7Var = (pa7) arrayList21.get(b3);
                    sgc sgcVar = new sgc(33);
                    sgcVar.d = i24;
                    sgcVar.H = pa7Var;
                    arrayList20.add(sgcVar);
                    b3 = i24;
                }
                if (rk5Var.V || !rk5Var.Y) {
                    arrayList20.add(sgc.q(-2, 1));
                    arrayList20.add(sgc.q(-3, 1));
                    arrayList20.add(sgc.q(-4, 1));
                }
                if (!rk5Var.U && z3) {
                    bm.f3(new k75(rk5Var, (byte) 14));
                    break;
                }
                break;
            case 13:
                sz5 sz5Var = (sz5) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Bitmap bitmap2 = (Bitmap) obj2;
                wz5 wz5Var = sz5Var.L;
                wz5Var.f.setAlpha(1.0f);
                if (wz5Var.u) {
                    sz5Var.d = bitmap;
                }
                r45 r45Var = wz5Var.n;
                if (r45Var != null) {
                    r45Var.b(bitmap2);
                    dm0.d(wz5Var.n, sz5Var);
                    ViewGroup viewGroup = wz5Var.H;
                    if (viewGroup != null) {
                        viewGroup.invalidate();
                        break;
                    }
                }
                break;
            case 14:
                xb6 xb6Var = (xb6) obj3;
                TL_aicompose.Tones tones = (TL_aicompose.Tones) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                xb6Var.c();
                if (tones instanceof TL_aicompose.TL_tones) {
                    TL_aicompose.TL_tones tL_tones = (TL_aicompose.TL_tones) tones;
                    xi7.s1(xb6Var.b).k4(tL_tones.users, false);
                    e S = LaunchActivity.S();
                    if (S != null && !tL_tones.tones.isEmpty()) {
                        new f0(S.getContext(), tL_tones.tones.get(0), S.getResourceProvider()).show();
                        break;
                    }
                } else if (tL_error5 != null) {
                    if ("AICOMPOSE_TONE_SLUG_INVALID".equalsIgnoreCase(tL_error5.text)) {
                        lu2.u(null, 2131754971, xb6.d(), R.raw.error, 36);
                        break;
                    } else {
                        xb6.d().g0(tL_error5, false);
                        break;
                    }
                }
                break;
            case 15:
                pi6 pi6Var = (pi6) obj3;
                ArrayList arrayList22 = (ArrayList) obj;
                String M04 = kh6.M0(2131752672, null);
                String M05 = kh6.M0(2131752666, null);
                sgc sgcVar2 = new sgc(2);
                sgcVar2.m = M04;
                sgcVar2.p = M05;
                sgcVar2.k = R.raw.biz_map;
                arrayList22.add(sgcVar2);
                arrayList22.add(sgc.k(pi6Var.d));
                arrayList22.add(sgc.D(null));
                sgc i25 = sgc.i(1, kh6.M0(2131752665, null));
                i25.M(pi6Var.x != null);
                arrayList22.add(i25);
                if (pi6Var.x != null) {
                    arrayList22.add(sgc.k(pi6Var.f));
                }
                arrayList22.add(sgc.D(null));
                if (pi6Var.w != null && (pi6Var.x != null || !TextUtils.isEmpty(pi6Var.y))) {
                    z2 = true;
                }
                pi6Var.G = z2;
                if (z2) {
                    sgc e2 = sgc.e(2, kh6.M0(2131752670, null));
                    e2.s = true;
                    arrayList22.add(e2);
                    arrayList22.add(sgc.D(null));
                }
                pi6Var.Z(true);
                break;
            case 16:
                am6 am6Var = (am6) obj3;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                nn6 nn6Var = am6Var.Q;
                am6Var.J = false;
                if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
                    am6Var.n();
                    nn6Var.L1(false, true);
                    am6Var.postDelayed(new g76(am6Var, auth_authorization, b2), 150L);
                    break;
                } else {
                    nn6Var.y1(false, true);
                    if (tL_error6.text.contains("PHONE_NUMBER_INVALID")) {
                        nn6Var.z1(kh6.M0(2131745734, null), kh6.M0(2131748917, "InvalidPhoneNumber"));
                        break;
                    } else if (!tL_error6.text.contains("PHONE_CODE_EMPTY") && !tL_error6.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error6.text.contains("PHONE_CODE_EXPIRED")) {
                            am6Var.c(true);
                            nn6Var.K1(0, true, null, true);
                            nn6Var.z1(kh6.M0(2131745734, null), kh6.M0(2131751979, "CodeExpired"));
                            break;
                        } else if (tL_error6.text.contains("FIRSTNAME_INVALID")) {
                            nn6Var.z1(kh6.M0(2131745734, null), kh6.M0(2131748920, "InvalidFirstName"));
                            break;
                        } else if (tL_error6.text.contains("LASTNAME_INVALID")) {
                            nn6Var.z1(kh6.M0(2131745734, null), kh6.M0(2131748918, "InvalidLastName"));
                            break;
                        } else {
                            nn6Var.z1(kh6.M0(2131745734, null), tL_error6.text);
                            break;
                        }
                    } else {
                        nn6Var.z1(kh6.M0(2131745734, null), kh6.M0(2131748921, "InvalidCode"));
                        break;
                    }
                }
                break;
            case 17:
                dy6 dy6Var = (dy6) obj3;
                TLRPC.contacts_TopPeers contacts_toppeers = (TLRPC.contacts_TopPeers) obj;
                if (contacts_toppeers instanceof TLRPC.TL_contacts_topPeers) {
                    TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) contacts_toppeers;
                    dy6Var.getMessagesController().k4(tL_contacts_topPeers.users, false);
                    dy6Var.getMessagesController().d4(tL_contacts_topPeers.chats, false);
                    int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    for (int i26 = 0; i26 < tL_contacts_topPeers.categories.size(); i26++) {
                        TLRPC.TL_topPeerCategoryPeers tL_topPeerCategoryPeers = tL_contacts_topPeers.categories.get(i26);
                        TLRPC.TopPeerCategory topPeerCategory = tL_topPeerCategoryPeers.category;
                        boolean z4 = topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsInline;
                        ArrayList<TLRPC.TL_topPeer> arrayList23 = tL_topPeerCategoryPeers.peers;
                        if (z4) {
                            dy6Var.k1 = arrayList23;
                            dy6Var.getUserConfig().F = currentTimeMillis;
                        } else if (topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsApp) {
                            dy6Var.m1 = arrayList23;
                            dy6Var.getUserConfig().H = currentTimeMillis;
                        } else if (topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsGuestChat) {
                            dy6Var.l1 = arrayList23;
                            dy6Var.getUserConfig().G = currentTimeMillis;
                        } else {
                            dy6Var.j1 = arrayList23;
                            long e3 = dy6Var.getUserConfig().e();
                            int i27 = 0;
                            while (true) {
                                if (i27 < dy6Var.j1.size()) {
                                    if (((TLRPC.TL_topPeer) dy6Var.j1.get(i27)).peer.user_id == e3) {
                                        dy6Var.j1.remove(i27);
                                    } else {
                                        i27++;
                                    }
                                }
                            }
                            dy6Var.getUserConfig().E = (int) (System.currentTimeMillis() / 1000);
                        }
                    }
                    dy6Var.getUserConfig().u(false);
                    dy6Var.o();
                    dy6Var.getNotificationCenter().k(84, new Object[0]);
                    dy6Var.getNotificationCenter().k(85, new Object[0]);
                    dy6Var.getNotificationCenter().k(86, new Object[0]);
                    dy6Var.getNotificationCenter().k(87, new Object[0]);
                    dy6Var.getMessagesStorage().a.b(new qn6((Object) dy6Var, (Object) tL_contacts_topPeers, (byte) 13));
                    break;
                } else if (contacts_toppeers instanceof TLRPC.TL_contacts_topPeersDisabled) {
                    dy6Var.getUserConfig().W = false;
                    dy6Var.getUserConfig().s = (int) (System.currentTimeMillis() / 1000);
                    dy6Var.getUserConfig().u(false);
                    dy6Var.H();
                    break;
                }
                break;
            case 18:
                o48 o48Var = (o48) obj3;
                o48Var.A0 = ((Integer) obj).intValue();
                o48Var.B0 = ((Integer) obj2).intValue();
                bm.g3(new o97(o48Var, true ? (byte) 1 : (byte) 0), 60L);
                break;
            case 19:
                vv2 vv2Var = (vv2) obj3;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                if (((TLRPC.TL_error) obj2) == null && messages_messages != null && (arrayList5 = messages_messages.messages) != null && !arrayList5.isEmpty()) {
                    i4 = messages_messages.messages.get(0).id;
                }
                bm.f3(new mg7(vv2Var, i4, (byte) 1));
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
                    mf4.d("getting web settings error ".concat(tL_error8 != null ? tL_error8.code + " " + tL_error8.text : ""));
                    Object obj9 = Boolean.FALSE;
                    if (tL_error8 != null && ((i3 = tL_error8.code) == -2000 || i3 == -2001)) {
                        z = false;
                    }
                    j81Var.a(obj9, null, 0L, Boolean.valueOf(z));
                    break;
                }
            case 22:
                ((ArrayList) obj).add(sgc.k(((lr7) obj3).P1));
                break;
            case 23:
                final ft7 ft7Var = (ft7) obj3;
                final long longValue = ((Long) obj).longValue();
                wz5 K = wz5.K(ft7Var, (View) obj2);
                K.Z(nwb.b0(bm.M(16.0f), ft7Var.getThemedColor(nwb.d6)));
                K.s = (short) 51;
                K.Y(5);
                K.b(R.drawable.msg_message, kh6.M0(2131747946, null), new Runnable() { // from class: ct7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        long j3 = longValue;
                        ft7 ft7Var2 = ft7Var;
                        switch (b4) {
                            case 0:
                                ft7Var2.i0(j3);
                                break;
                            default:
                                ft7Var2.g0(j3);
                                break;
                        }
                    }
                }, false);
                String M06 = kh6.M0(2131747477, null);
                final byte b4 = true ? (byte) 1 : (byte) 0;
                K.b(R.drawable.msg_viewintopic, M06, new Runnable() { // from class: ct7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b4;
                        long j3 = longValue;
                        ft7 ft7Var2 = ft7Var;
                        switch (b42) {
                            case 0:
                                ft7Var2.i0(j3);
                                break;
                            default:
                                ft7Var2.g0(j3);
                                break;
                        }
                    }
                }, false);
                K.c0();
                break;
            case 24:
                f08 f08Var = (f08) obj3;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                TextView textView = f08Var.W1;
                f08Var.a2 = null;
                if (wallettransaction2 != null) {
                    long j3 = wallettransaction2.fee;
                    if (j3 > 0) {
                        f08Var.b2 = j3;
                        textView.setText(kh6.a0(null, null, 2131749561, b18.m(j3)));
                        if (!f08Var.g2) {
                            f08Var.g2 = false;
                            bm.r(f08Var.h2);
                            f08Var.Y1.setLoading(false);
                            f08Var.V0();
                            break;
                        }
                    }
                }
                textView.setVisibility(8);
                if (!f08Var.g2) {
                }
                break;
            case 25:
                ((n18) obj3).b0((ArrayList) obj);
                break;
            case 26:
                p18 p18Var = (p18) obj3;
                ArrayList arrayList24 = (ArrayList) obj;
                ArrayList arrayList25 = p18Var.b;
                String M07 = kh6.M0(2131752726, null);
                sgc sgcVar3 = new sgc(9);
                sgcVar3.d = -1;
                sgcVar3.m = M07;
                sgcVar3.M(p18Var.r);
                arrayList24.add(sgcVar3);
                arrayList24.add(sgc.D(null));
                if (p18Var.r) {
                    for (int i28 = 0; i28 < arrayList25.size(); i28++) {
                        if (i28 > 0) {
                            arrayList24.add(sgc.D(null));
                        }
                        m18 m18Var = (m18) arrayList25.get(i28);
                        if (!p18Var.Z()) {
                            int i29 = i28 * 3;
                            arrayList24.add(sgc.f(kh6.M0(2131752725, null), m18.a(m18Var.a), i29));
                            arrayList24.add(sgc.f(kh6.M0(2131752731, null), m18.a(m18Var.b), i29 + 1));
                            sgc e4 = sgc.e(i29 + 2, kh6.M0(2131745987, null));
                            e4.s = true;
                            arrayList24.add(e4);
                        }
                    }
                    if (p18Var.a0()) {
                        arrayList24.add(sgc.D(null));
                        sgc c2 = sgc.c(-2, R.drawable.menu_premium_clock_add, kh6.M0(2131752732, null));
                        c2.r = true;
                        arrayList24.add(c2);
                    }
                    arrayList24.add(sgc.D(kh6.M0(2131752727, null)));
                    break;
                }
                break;
            case 27:
                y48 y48Var = (y48) obj3;
                y48Var.U(y48Var.a0((TLRPC.MessageMedia) obj, (TL_stories.MediaArea) obj2));
                break;
            case 28:
                ((fkb) obj3).R(((Float) obj2).floatValue(), (Bitmap) obj);
                break;
            default:
                kq8 kq8Var = (kq8) obj3;
                r45 r45Var2 = kq8Var.G;
                Bitmap bitmap3 = (Bitmap) obj2;
                kq8Var.s = (Bitmap) obj;
                Paint paint = new Paint(1);
                kq8Var.x = paint;
                Bitmap bitmap4 = kq8Var.s;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap4, tileMode, tileMode);
                kq8Var.w = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                bm.i(colorMatrix, nwb.I.o() ? 0.05f : 0.25f);
                bm.h(colorMatrix, nwb.I.o() ? -0.02f : -0.04f);
                kq8Var.x.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                kq8Var.y = new Matrix();
                r45Var2.b(bitmap3);
                dm0.d(r45Var2, kq8Var.c);
                kq8Var.H.d();
                break;
        }
    }

    public /* synthetic */ sx4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
