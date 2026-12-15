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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hy4 implements smc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hy4(c cVar, p pVar) {
        this.a = (byte) 5;
        this.b = pVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0199  */
    @Override // smc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        zmc zmcVar;
        float f;
        int i;
        ArrayList arrayList;
        u25 u25Var;
        int i2;
        u25 u25Var2;
        ArrayList arrayList2;
        CharSequence charSequence;
        ArrayList arrayList3;
        u25 u25Var3;
        ArrayList arrayList4;
        xk0 xk0Var;
        float f2;
        TL_stars.StarsAmount starsAmount;
        qfb qfbVar;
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
                jy4 jy4Var = (jy4) obj3;
                if (obj != null && jy4Var.k1 == null && (obj instanceof uu6) && (zmcVar = jy4Var.l1) != null) {
                    zmcVar.a((uu6) obj);
                    break;
                }
                break;
            case 1:
                f05 f05Var = (f05) obj3;
                TL_payments.StarGiftActiveAuctions starGiftActiveAuctions = (TL_payments.StarGiftActiveAuctions) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (starGiftActiveAuctions != null && tL_error == null && (starGiftActiveAuctions instanceof TL_payments.TL_starGiftActiveAuctions)) {
                    TL_payments.TL_starGiftActiveAuctions tL_starGiftActiveAuctions = (TL_payments.TL_starGiftActiveAuctions) starGiftActiveAuctions;
                    f05Var.getMessagesController().k4(tL_starGiftActiveAuctions.users, false);
                    f05Var.getMessagesController().d4(tL_starGiftActiveAuctions.chats, false);
                    ArrayList<TL_stars.TL_StarGiftActiveAuctionState> arrayList6 = tL_starGiftActiveAuctions.auctions;
                    int size = arrayList6.size();
                    int i5 = 0;
                    while (i5 < size) {
                        TL_stars.TL_StarGiftActiveAuctionState tL_StarGiftActiveAuctionState = arrayList6.get(i5);
                        i5++;
                        TL_stars.TL_StarGiftActiveAuctionState tL_StarGiftActiveAuctionState2 = tL_StarGiftActiveAuctionState;
                        f05Var.a(tL_StarGiftActiveAuctionState2.gift, tL_StarGiftActiveAuctionState2.state, tL_StarGiftActiveAuctionState2.user_state);
                    }
                    break;
                }
                break;
            case 2:
                u25 u25Var4 = (u25) obj3;
                ArrayList arrayList7 = (ArrayList) obj;
                ((tjc) obj2).G = true;
                if (u25Var4.f2) {
                    arrayList7.add(iic.F(bm.M(8.0f) + a.getCurrentActionBarHeight()));
                    if (TextUtils.isEmpty(u25Var4.g2)) {
                        TLRPC.UserFull Y1 = mj7.s1(u25Var4.a).Y1(glc.h(u25Var4.a).e());
                        if (Y1 == null) {
                            mj7.s1(u25Var4.a).f3(glc.h(u25Var4.a).f(), 0, true, null);
                        }
                        if (u25Var4.R1 != null) {
                            int size2 = arrayList7.size();
                            if (u25Var4.R1.b) {
                                lp2 lp2Var = u25Var4.S1;
                                if (lp2Var == null) {
                                    f = 8.0f;
                                    lp2Var = u25Var4.V0(R.drawable.filled_gift_send, eyb.u0(eyb.xi, u25Var4.H0));
                                    u25Var4.S1 = lp2Var;
                                } else {
                                    f = 8.0f;
                                }
                                String M0 = ii6.M0(2131750056, null);
                                int i6 = r25.b;
                                f2 = 56.0f;
                                iic M = iic.M(r25.class);
                                M.d = -97;
                                M.l = lp2Var;
                                M.m = M0;
                                M.n = null;
                                arrayList7.add(M);
                            } else {
                                f = 8.0f;
                                f2 = 56.0f;
                            }
                            s25 s25Var = u25Var4.R1;
                            if (s25Var.c) {
                                int i7 = s25Var.d;
                                String G = i7 > 0 ? ii6.G(i7, "Gift2ExportTONUnlocksIn", new Object[0]) : null;
                                if (mj7.s1(u25Var4.a).n4.w0.f) {
                                    if (u25Var4.T1 == null) {
                                        u25Var4.T1 = u25Var4.V0(R.drawable.filled_wallet_move, eyb.u0(eyb.xi, u25Var4.H0));
                                    }
                                    String y = c.D(u25Var4.a).y();
                                    if (G == null && y != null && y.length() >= 20) {
                                        int u0 = eyb.u0(eyb.l5, u25Var4.H0);
                                        int length = y.length();
                                        int i8 = length - 8;
                                        int i9 = length - 4;
                                        String[] strArr = {y.substring(0, 4), y.substring(4, 8), y.substring(8, 10).concat(y.substring(length - 10, i8)), y.substring(i8, i9), y.substring(i9, length)};
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                        int i10 = 0;
                                        while (i10 < 5) {
                                            int length2 = spannableStringBuilder.length();
                                            spannableStringBuilder.append((CharSequence) strArr[i10]);
                                            spannableStringBuilder.setSpan(new n25(u0, i10 == 2), length2, spannableStringBuilder.length(), 33);
                                            i10++;
                                        }
                                        G = spannableStringBuilder;
                                    }
                                    lp2 lp2Var2 = u25Var4.T1;
                                    String M02 = ii6.M0(2131750053, null);
                                    int i11 = r25.b;
                                    iic M2 = iic.M(r25.class);
                                    M2.d = -98;
                                    M2.l = lp2Var2;
                                    M2.m = M02;
                                    M2.n = G;
                                    arrayList7.add(M2);
                                } else {
                                    lp2 lp2Var3 = u25Var4.U1;
                                    if (lp2Var3 == null) {
                                        lp2Var3 = u25Var4.V0(R.drawable.fragment, -16777216);
                                        u25Var4.U1 = lp2Var3;
                                    }
                                    String M03 = ii6.M0(2131749927, null);
                                    int i12 = r25.b;
                                    iic M3 = iic.M(r25.class);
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
                        if (!u25Var4.O1 && u25Var4.Q1 == null && u25Var4.R1 == null && Y1 != null && Y1.birthday == null) {
                            iic c = iic.c(1, R.drawable.menu_birthday, ii6.M0(2131749314, null));
                            c.r = true;
                            arrayList7.add(c);
                            i += bm.M(50.0f);
                        }
                        if (u25Var4.P1 != null) {
                            arrayList = arrayList7;
                            i = i + u25Var4.U0(arrayList, 2, ii6.M0(2131753697, null), u25Var4.P1.c, null) + u25Var4.U0(arrayList, 3, ii6.M0(2131753690, null), u25Var4.P1.b, null) + u25Var4.U0(arrayList, 4, ii6.M0(2131753691, null), u25Var4.P1.d, null);
                        } else {
                            arrayList = arrayList7;
                        }
                        TLRPC.User f3 = glc.h(u25Var4.a).f();
                        if (!u25Var4.O1 && u25Var4.Q1 == null && u25Var4.R1 == null && f3 != null) {
                            ArrayList arrayList8 = new ArrayList(1);
                            arrayList8.add(f3);
                            i += u25Var4.U0(arrayList, 5, ii6.M0(2131750048, null), arrayList8, ii6.M0(2131750049, null));
                        }
                        mj7 s1 = mj7.s1(u25Var4.a);
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = u25Var4.a2;
                        int size3 = arrayList10.size();
                        int i13 = 0;
                        while (i13 < size3) {
                            Object obj4 = arrayList10.get(i13);
                            i13++;
                            TLRPC.User X1 = s1.X1(Long.valueOf(((TLRPC.TL_topPeer) obj4).peer.user_id));
                            if (X1 != null && !X1.self && !tlc.z(X1)) {
                                long j = X1.id;
                                xk0 xk0Var2 = u25Var4.P1;
                                if (xk0Var2 == null || !xk0Var2.a(j)) {
                                    arrayList9.add(X1);
                                }
                            }
                        }
                        if (u25Var4.V1.isEmpty()) {
                            u25Var = u25Var4;
                        } else {
                            HashSet hashSet = new HashSet();
                            int size4 = arrayList9.size();
                            int i14 = 0;
                            while (i14 < size4) {
                                Object obj5 = arrayList9.get(i14);
                                i14++;
                                hashSet.add(Long.valueOf(((TLRPC.User) obj5).id));
                            }
                            ArrayList arrayList11 = u25Var4.X1;
                            int size5 = arrayList11.size();
                            int i15 = 0;
                            while (i15 < size5) {
                                Object obj6 = arrayList11.get(i15);
                                i15++;
                                hashSet.add(Long.valueOf(((TLRPC.TL_contact) obj6).user_id));
                            }
                            ArrayList arrayList12 = new ArrayList();
                            for (TLRPC.User user : u25Var4.V1.values()) {
                                if (!hashSet.contains(Long.valueOf(user.id))) {
                                    arrayList12.add(user);
                                }
                            }
                            u25Var = u25Var4;
                            i += u25Var.U0(arrayList, 7, null, arrayList12, null);
                        }
                        int U0 = u25Var.U0(arrayList, 6, ii6.M0(2131749428, null), arrayList9, null);
                        u25 u25Var5 = u25Var;
                        ArrayList arrayList13 = arrayList9;
                        i2 = i + U0;
                        long e = glc.h(u25Var5.a).e();
                        int i16 = 0;
                        while (i16 < u25Var5.Z1.size()) {
                            String str = (String) u25Var5.Z1.get(i16);
                            ArrayList arrayList14 = (ArrayList) u25Var5.Y1.get(str);
                            if (arrayList14 == null) {
                                arrayList3 = arrayList13;
                                arrayList4 = arrayList;
                                u25Var3 = u25Var5;
                            } else {
                                arrayList13.clear();
                                int size6 = arrayList14.size();
                                int i17 = 0;
                                while (i17 < size6) {
                                    Object obj7 = arrayList14.get(i17);
                                    i17++;
                                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj7;
                                    long j2 = tL_contact.user_id;
                                    if (j2 != e && ((xk0Var = u25Var5.P1) == null || !xk0Var.a(j2))) {
                                        TLRPC.User X12 = s1.X1(Long.valueOf(tL_contact.user_id));
                                        if (X12 != null) {
                                            arrayList13.add(X12);
                                        }
                                    }
                                }
                                u25 u25Var6 = u25Var5;
                                arrayList3 = arrayList13;
                                int U02 = u25Var6.U0(arrayList, i16 + 8, str.toUpperCase(), arrayList3, null);
                                u25Var3 = u25Var6;
                                arrayList4 = arrayList;
                                i2 += U02;
                            }
                            i16++;
                            u25Var5 = u25Var3;
                            arrayList = arrayList4;
                            arrayList13 = arrayList3;
                        }
                        u25Var2 = u25Var5;
                        arrayList2 = arrayList;
                        charSequence = null;
                    } else {
                        if (u25Var4.b2.isEmpty() && u25Var4.c2.isEmpty()) {
                            if (u25Var4.h2 >= 0) {
                                int d1 = u25.d1(null, arrayList7);
                                for (int i18 = 0; i18 < 3; i18++) {
                                    arrayList7.add(iic.q(i18, 6));
                                }
                                i2 = bm.M(168.0f) + d1;
                            } else {
                                arrayList7.add(j32.i(ii6.M0(2131745447, null), ii6.M0(2131747813, null)));
                                i2 = bm.M(200.0f);
                            }
                            u25Var2 = u25Var4;
                            arrayList2 = arrayList7;
                        } else {
                            int U03 = u25Var4.U0(arrayList7, 1, null, u25Var4.b2, null);
                            boolean isEmpty = u25Var4.b2.isEmpty();
                            ArrayList arrayList15 = u25Var4.c2;
                            int i19 = 0;
                            for (int i20 = 0; i20 < arrayList15.size(); i20++) {
                                if (i20 == 0 && isEmpty) {
                                    i19 += u25.d1(null, arrayList7);
                                }
                                TLRPC.Chat chat = (TLRPC.Chat) arrayList15.get(i20);
                                int i21 = o25.b;
                                iic M4 = iic.M(o25.class);
                                M4.d = 1;
                                M4.y = -chat.id;
                                M4.H = chat;
                                arrayList7.add(M4);
                                i19 += bm.M(56.0f);
                            }
                            i2 = U03 + i19;
                            u25Var2 = u25Var4;
                            arrayList2 = arrayList7;
                        }
                        f = 8.0f;
                        charSequence = null;
                    }
                    arrayList2.add(iic.E(charSequence));
                    int M5 = bm.M(12.0f) + i2;
                    int measuredHeight = u25Var2.j1.getMeasuredHeight();
                    if (measuredHeight <= 0) {
                        measuredHeight = bm.q.y;
                    }
                    arrayList2.add(iic.F(Math.max(0, bm.M(2.0f) + (((measuredHeight - bm.m) - (bm.M(f) + a.getCurrentActionBarHeight())) - M5))));
                    break;
                }
                break;
            case 3:
                ((q35) obj3).T0((ArrayList) obj, (tjc) obj2);
                break;
            case 4:
                TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus = (TLRPC.TL_starsRevenueStatus) obj;
                ((f18) obj3).a(Long.valueOf(Math.max(0L, (tL_starsRevenueStatus == null || (starsAmount = tL_starsRevenueStatus.available_balance) == null || !tL_starsRevenueStatus.withdrawal_enabled) ? 0L : starsAmount.amount)), (TLRPC.TL_error) obj2);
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
                m95 m95Var = (m95) obj3;
                TL_wallet.walletStakingInfo walletstakinginfo = (TL_wallet.walletStakingInfo) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                m95Var.d = -1;
                if (walletstakinginfo != null) {
                    m95Var.l(walletstakinginfo);
                    break;
                } else if (tL_error2 != null) {
                    cg4.d("wallet staking: getStakingInfo " + tL_error2.text);
                    if ("WALLET_STAKING_DISABLED".equals(tL_error2.text) || "WALLET_CREATING".equals(tL_error2.text) || "WALLET_UNAVAILABLE".equals(tL_error2.text)) {
                        m95Var.l(null);
                        break;
                    }
                }
                break;
            case 7:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((m85) obj3).a((tL_error3 == null && (((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue)) ? null : fb5.z(tL_error3, "closeSession"));
                break;
            case 8:
                fb5 fb5Var = (fb5) obj3;
                TL_wallet.tonConnectSessions tonconnectsessions = (TL_wallet.tonConnectSessions) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                c cVar = fb5Var.b;
                ArrayList arrayList16 = fb5Var.d;
                fb5Var.e = -1;
                if (tL_error4 != null || tonconnectsessions == null) {
                    fb5.z(tL_error4, "getSessions");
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
                ((yb5) obj3).b0((ArrayList) obj, (tjc) obj2);
                break;
            case 10:
                ((ArrayList) obj).add(iic.j(-1, ((hk5) obj3).P1));
                break;
            case 11:
                gl5 gl5Var = (gl5) obj3;
                ArrayList arrayList18 = (ArrayList) obj;
                ArrayList arrayList19 = new ArrayList(0);
                gl5Var.c = arrayList19;
                arrayList19.addAll(nl5.a(gl5Var.a).f);
                if (!gl5Var.c.isEmpty()) {
                    for (int i22 = 0; i22 < gl5Var.c.size(); i22++) {
                        String str3 = (String) gl5Var.c.get(i22);
                        if (str3.startsWith("#") || str3.startsWith("$")) {
                            arrayList18.add(iic.c(i22 + 1, str3.startsWith("$") ? R.drawable.menu_cashtag : R.drawable.menu_hashtag, str3.substring(1)));
                        }
                    }
                    arrayList18.add(iic.c(0, R.drawable.msg_clear_recent, ii6.M0(2131752048, null)));
                    break;
                }
                break;
            case 12:
                ol5 ol5Var = (ol5) obj3;
                ArrayList arrayList20 = (ArrayList) obj;
                ArrayList arrayList21 = ol5Var.R;
                boolean z3 = ol5Var.S && (qfbVar = ol5Var.T) != null && qfbVar.i.size() > 0;
                if (z3) {
                    qfb qfbVar2 = ol5Var.T;
                    int i23 = oj7.b;
                    iic M6 = iic.M(oj7.class);
                    M6.H = qfbVar2;
                    arrayList20.add(M6);
                }
                ol5Var.U = z3;
                while (b4 < arrayList21.size()) {
                    int i24 = b4 + 1;
                    bb7 bb7Var = (bb7) arrayList21.get(b4);
                    iic iicVar = new iic(33);
                    iicVar.d = i24;
                    iicVar.H = bb7Var;
                    arrayList20.add(iicVar);
                    b4 = i24;
                }
                if (ol5Var.V || !ol5Var.Y) {
                    arrayList20.add(iic.q(-2, 1));
                    arrayList20.add(iic.q(-3, 1));
                    arrayList20.add(iic.q(-4, 1));
                }
                if (!ol5Var.U && z3) {
                    bm.f3(new xb5(ol5Var, b3));
                    break;
                }
                break;
            case 13:
                p06 p06Var = (p06) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Bitmap bitmap2 = (Bitmap) obj2;
                t06 t06Var = p06Var.L;
                t06Var.f.setAlpha(1.0f);
                if (t06Var.u) {
                    p06Var.d = bitmap;
                }
                i55 i55Var = t06Var.n;
                if (i55Var != null) {
                    i55Var.c(bitmap2);
                    em0.d(t06Var.n, p06Var);
                    ViewGroup viewGroup = t06Var.H;
                    if (viewGroup != null) {
                        viewGroup.invalidate();
                        break;
                    }
                }
                break;
            case 14:
                vc6 vc6Var = (vc6) obj3;
                TL_aicompose.Tones tones = (TL_aicompose.Tones) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                vc6Var.c();
                if (tones instanceof TL_aicompose.TL_tones) {
                    TL_aicompose.TL_tones tL_tones = (TL_aicompose.TL_tones) tones;
                    mj7.s1(vc6Var.b).k4(tL_tones.users, false);
                    e S = LaunchActivity.S();
                    if (S != null && !tL_tones.tones.isEmpty()) {
                        new f0(S.getContext(), tL_tones.tones.get(0), S.getResourceProvider()).show();
                        break;
                    }
                } else if (tL_error5 != null) {
                    if ("AICOMPOSE_TONE_SLUG_INVALID".equalsIgnoreCase(tL_error5.text)) {
                        zu2.u(null, 2131754971, vc6.d(), R.raw.error, 36);
                        break;
                    } else {
                        vc6.d().g0(tL_error5, false);
                        break;
                    }
                }
                break;
            case 15:
                nj6 nj6Var = (nj6) obj3;
                ArrayList arrayList22 = (ArrayList) obj;
                String M04 = ii6.M0(2131752673, null);
                String M05 = ii6.M0(2131752667, null);
                iic iicVar2 = new iic(2);
                iicVar2.m = M04;
                iicVar2.p = M05;
                iicVar2.k = R.raw.biz_map;
                arrayList22.add(iicVar2);
                arrayList22.add(iic.k(nj6Var.d));
                arrayList22.add(iic.E(null));
                iic i25 = iic.i(1, ii6.M0(2131752666, null));
                i25.N(nj6Var.x != null);
                arrayList22.add(i25);
                if (nj6Var.x != null) {
                    arrayList22.add(iic.k(nj6Var.f));
                }
                arrayList22.add(iic.E(null));
                if (nj6Var.w != null && (nj6Var.x != null || !TextUtils.isEmpty(nj6Var.y))) {
                    z2 = true;
                }
                nj6Var.G = z2;
                if (z2) {
                    iic e2 = iic.e(2, ii6.M0(2131752671, null));
                    e2.s = true;
                    arrayList22.add(e2);
                    arrayList22.add(iic.E(null));
                }
                nj6Var.a0(true);
                break;
            case 16:
                ym6 ym6Var = (ym6) obj3;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                lo6 lo6Var = ym6Var.Q;
                ym6Var.J = false;
                if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
                    ym6Var.n();
                    lo6Var.M1(false, true);
                    ym6Var.postDelayed(new a86(ym6Var, auth_authorization, b2), 150L);
                    break;
                } else {
                    lo6Var.z1(false, true);
                    if (tL_error6.text.contains("PHONE_NUMBER_INVALID")) {
                        lo6Var.A1(ii6.M0(2131745710, null), ii6.M0(2131748900, "InvalidPhoneNumber"));
                        break;
                    } else if (!tL_error6.text.contains("PHONE_CODE_EMPTY") && !tL_error6.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error6.text.contains("PHONE_CODE_EXPIRED")) {
                            ym6Var.c(true);
                            lo6Var.L1(0, true, null, true);
                            lo6Var.A1(ii6.M0(2131745710, null), ii6.M0(2131751980, "CodeExpired"));
                            break;
                        } else if (tL_error6.text.contains("FIRSTNAME_INVALID")) {
                            lo6Var.A1(ii6.M0(2131745710, null), ii6.M0(2131748903, "InvalidFirstName"));
                            break;
                        } else if (tL_error6.text.contains("LASTNAME_INVALID")) {
                            lo6Var.A1(ii6.M0(2131745710, null), ii6.M0(2131748901, "InvalidLastName"));
                            break;
                        } else {
                            lo6Var.A1(ii6.M0(2131745710, null), tL_error6.text);
                            break;
                        }
                    } else {
                        lo6Var.A1(ii6.M0(2131745710, null), ii6.M0(2131748904, "InvalidCode"));
                        break;
                    }
                }
                break;
            case 17:
                qy6 qy6Var = (qy6) obj3;
                TLRPC.contacts_TopPeers contacts_toppeers = (TLRPC.contacts_TopPeers) obj;
                if (contacts_toppeers instanceof TLRPC.TL_contacts_topPeers) {
                    TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) contacts_toppeers;
                    qy6Var.getMessagesController().k4(tL_contacts_topPeers.users, false);
                    qy6Var.getMessagesController().d4(tL_contacts_topPeers.chats, false);
                    int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    for (int i26 = 0; i26 < tL_contacts_topPeers.categories.size(); i26++) {
                        TLRPC.TL_topPeerCategoryPeers tL_topPeerCategoryPeers = tL_contacts_topPeers.categories.get(i26);
                        TLRPC.TopPeerCategory topPeerCategory = tL_topPeerCategoryPeers.category;
                        boolean z4 = topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsInline;
                        ArrayList<TLRPC.TL_topPeer> arrayList23 = tL_topPeerCategoryPeers.peers;
                        if (z4) {
                            qy6Var.k1 = arrayList23;
                            qy6Var.getUserConfig().F = currentTimeMillis;
                        } else if (topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsApp) {
                            qy6Var.m1 = arrayList23;
                            qy6Var.getUserConfig().H = currentTimeMillis;
                        } else if (topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsGuestChat) {
                            qy6Var.l1 = arrayList23;
                            qy6Var.getUserConfig().G = currentTimeMillis;
                        } else {
                            qy6Var.j1 = arrayList23;
                            long e3 = qy6Var.getUserConfig().e();
                            int i27 = 0;
                            while (true) {
                                if (i27 < qy6Var.j1.size()) {
                                    if (((TLRPC.TL_topPeer) qy6Var.j1.get(i27)).peer.user_id == e3) {
                                        qy6Var.j1.remove(i27);
                                    } else {
                                        i27++;
                                    }
                                }
                            }
                            qy6Var.getUserConfig().E = (int) (System.currentTimeMillis() / 1000);
                        }
                    }
                    qy6Var.getUserConfig().u(false);
                    qy6Var.o();
                    qy6Var.getNotificationCenter().k(84, new Object[0]);
                    qy6Var.getNotificationCenter().k(85, new Object[0]);
                    qy6Var.getNotificationCenter().k(86, new Object[0]);
                    qy6Var.getNotificationCenter().k(87, new Object[0]);
                    qy6Var.getMessagesStorage().a.b(new oo6(qy6Var, tL_contacts_topPeers, b3));
                    break;
                } else if (contacts_toppeers instanceof TLRPC.TL_contacts_topPeersDisabled) {
                    qy6Var.getUserConfig().W = false;
                    qy6Var.getUserConfig().s = (int) (System.currentTimeMillis() / 1000);
                    qy6Var.getUserConfig().u(false);
                    qy6Var.H();
                    break;
                }
                break;
            case 18:
                j58 j58Var = (j58) obj3;
                j58Var.A0 = ((Integer) obj).intValue();
                j58Var.B0 = ((Integer) obj2).intValue();
                bm.g3(new da7(j58Var, b4), 60L);
                break;
            case 19:
                fw2 fw2Var = (fw2) obj3;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                if (((TLRPC.TL_error) obj2) == null && messages_messages != null && (arrayList5 = messages_messages.messages) != null && !arrayList5.isEmpty()) {
                    i4 = messages_messages.messages.get(0).id;
                }
                bm.f3(new zg7(fw2Var, i4, (byte) 1));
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
                ((ArrayList) obj).add(iic.k(((yr7) obj3).P1));
                break;
            case 23:
                final tt7 tt7Var = (tt7) obj3;
                final long longValue = ((Long) obj).longValue();
                t06 K = t06.K(tt7Var, (View) obj2);
                K.Z(eyb.Y(bm.M(16.0f), tt7Var.getThemedColor(eyb.X5)));
                K.s = (short) 51;
                K.Y(5);
                K.b(R.drawable.msg_message, ii6.M0(2131747922, null), new Runnable() { // from class: qt7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b4;
                        long j3 = longValue;
                        tt7 tt7Var2 = tt7Var;
                        switch (b5) {
                            case 0:
                                tt7Var2.j0(j3);
                                break;
                            default:
                                tt7Var2.h0(j3);
                                break;
                        }
                    }
                }, false);
                String M06 = ii6.M0(2131747453, null);
                final byte b5 = true ? (byte) 1 : (byte) 0;
                K.b(R.drawable.msg_viewintopic, M06, new Runnable() { // from class: qt7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b52 = b5;
                        long j3 = longValue;
                        tt7 tt7Var2 = tt7Var;
                        switch (b52) {
                            case 0:
                                tt7Var2.j0(j3);
                                break;
                            default:
                                tt7Var2.h0(j3);
                                break;
                        }
                    }
                }, false);
                K.c0();
                break;
            case 24:
                v08 v08Var = (v08) obj3;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                TextView textView = v08Var.W1;
                v08Var.a2 = null;
                if (wallettransaction2 != null) {
                    long j3 = wallettransaction2.fee;
                    if (j3 > 0) {
                        v08Var.b2 = j3;
                        textView.setText(ii6.a0(null, null, 2131749547, w18.n(j3)));
                        if (!v08Var.g2) {
                            v08Var.g2 = false;
                            bm.r(v08Var.h2);
                            v08Var.Y1.setLoading(false);
                            v08Var.V0();
                            break;
                        }
                    }
                }
                textView.setVisibility(8);
                if (!v08Var.g2) {
                }
                break;
            case 25:
                ((j28) obj3).c0((ArrayList) obj);
                break;
            case 26:
                l28 l28Var = (l28) obj3;
                ArrayList arrayList24 = (ArrayList) obj;
                ArrayList arrayList25 = l28Var.b;
                String M07 = ii6.M0(2131752727, null);
                iic iicVar3 = new iic(9);
                iicVar3.d = -1;
                iicVar3.m = M07;
                iicVar3.N(l28Var.r);
                arrayList24.add(iicVar3);
                arrayList24.add(iic.E(null));
                if (l28Var.r) {
                    for (int i28 = 0; i28 < arrayList25.size(); i28++) {
                        if (i28 > 0) {
                            arrayList24.add(iic.E(null));
                        }
                        i28 i28Var = (i28) arrayList25.get(i28);
                        if (!l28Var.a0()) {
                            int i29 = i28 * 3;
                            arrayList24.add(iic.f(ii6.M0(2131752726, null), i28.a(i28Var.a), i29));
                            arrayList24.add(iic.f(ii6.M0(2131752732, null), i28.a(i28Var.b), i29 + 1));
                            iic e4 = iic.e(i29 + 2, ii6.M0(2131745963, null));
                            e4.s = true;
                            arrayList24.add(e4);
                        }
                    }
                    if (l28Var.b0()) {
                        arrayList24.add(iic.E(null));
                        iic c2 = iic.c(-2, R.drawable.menu_premium_clock_add, ii6.M0(2131752733, null));
                        c2.r = true;
                        arrayList24.add(c2);
                    }
                    arrayList24.add(iic.E(ii6.M0(2131752728, null)));
                    break;
                }
                break;
            case 27:
                s58 s58Var = (s58) obj3;
                s58Var.U(s58Var.a0((TLRPC.MessageMedia) obj, (TL_stories.MediaArea) obj2));
                break;
            case 28:
                ((wlb) obj3).R(((Float) obj2).floatValue(), (Bitmap) obj);
                break;
            default:
                er8 er8Var = (er8) obj3;
                i55 i55Var2 = er8Var.G;
                Bitmap bitmap3 = (Bitmap) obj2;
                er8Var.s = (Bitmap) obj;
                Paint paint = new Paint(1);
                er8Var.x = paint;
                Bitmap bitmap4 = er8Var.s;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap4, tileMode, tileMode);
                er8Var.w = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                bm.i(colorMatrix, eyb.I.o() ? 0.05f : 0.25f);
                bm.h(colorMatrix, eyb.I.o() ? -0.02f : -0.04f);
                er8Var.x.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                er8Var.y = new Matrix();
                i55Var2.c(bitmap3);
                em0.d(i55Var2, er8Var.c);
                er8Var.H.d();
                break;
        }
    }

    public /* synthetic */ hy4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
