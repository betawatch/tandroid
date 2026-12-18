// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k25 implements rvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ k25(c cVar, o oVar) {
        this.a = (byte) 5;
        this.b = oVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0192  */
    @Override // rvc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        yvc yvcVar;
        y65 y65Var;
        int i;
        float f;
        String str;
        int i2;
        float f2;
        String str2;
        il0 il0Var;
        TLRPC.User X1;
        TL_stars.StarsAmount starsAmount;
        jnb jnbVar;
        ArrayList<TLRPC.Message> arrayList;
        int i3;
        byte b = this.a;
        boolean z = true;
        z = true;
        final byte b2 = 0;
        r10 = 0;
        r10 = 0;
        r10 = 0;
        int i4 = 0;
        r10 = false;
        boolean z2 = false;
        int i5 = 0;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                m25 m25Var = (m25) obj3;
                if (obj != null && m25Var.n1 == null && (obj instanceof p07) && (yvcVar = m25Var.o1) != null) {
                    yvcVar.a((p07) obj);
                    break;
                }
                break;
            case 1:
                i45 i45Var = (i45) obj3;
                TL_payments.StarGiftActiveAuctions starGiftActiveAuctions = (TL_payments.StarGiftActiveAuctions) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (starGiftActiveAuctions != null && tL_error == null && (starGiftActiveAuctions instanceof TL_payments.TL_starGiftActiveAuctions)) {
                    TL_payments.TL_starGiftActiveAuctions tL_starGiftActiveAuctions = (TL_payments.TL_starGiftActiveAuctions) starGiftActiveAuctions;
                    i45Var.getMessagesController().k4(tL_starGiftActiveAuctions.users, false);
                    i45Var.getMessagesController().d4(tL_starGiftActiveAuctions.chats, false);
                    ArrayList<TL_stars.TL_StarGiftActiveAuctionState> arrayList2 = tL_starGiftActiveAuctions.auctions;
                    int size = arrayList2.size();
                    int i6 = 0;
                    while (i6 < size) {
                        TL_stars.TL_StarGiftActiveAuctionState tL_StarGiftActiveAuctionState = arrayList2.get(i6);
                        i6++;
                        TL_stars.TL_StarGiftActiveAuctionState tL_StarGiftActiveAuctionState2 = tL_StarGiftActiveAuctionState;
                        i45Var.a(tL_StarGiftActiveAuctionState2.gift, tL_StarGiftActiveAuctionState2.state, tL_StarGiftActiveAuctionState2.user_state);
                    }
                    break;
                }
                break;
            case 2:
                y65 y65Var2 = (y65) obj3;
                ArrayList arrayList3 = (ArrayList) obj;
                ((ksc) obj2).J = true;
                if (y65Var2.i2) {
                    float f3 = 8.0f;
                    arrayList3.add(zqc.F(cm.M(8.0f) + a.getCurrentActionBarHeight()));
                    if (TextUtils.isEmpty(y65Var2.j2)) {
                        y65Var = y65Var2;
                        TLRPC.UserFull Y1 = ep7.s1(y65Var.a).Y1(ztc.h(y65Var.a).e());
                        if (Y1 == null) {
                            ep7.s1(y65Var.a).f3(ztc.h(y65Var.a).f(), 0, true, null);
                        }
                        if (y65Var.U1 != null) {
                            int size2 = arrayList3.size();
                            if (y65Var.U1.b) {
                                pq2 pq2Var = y65Var.V1;
                                if (pq2Var == null) {
                                    pq2Var = y65Var.V0(R.drawable.filled_gift_send, j6c.u0(j6c.xi, y65Var.K0));
                                    y65Var.V1 = pq2Var;
                                }
                                String M0 = on6.M0(2131750032, null);
                                int i7 = v65.b;
                                zqc M = zqc.M(v65.class);
                                M.d = -97;
                                M.l = pq2Var;
                                M.m = M0;
                                M.n = null;
                                arrayList3.add(M);
                            }
                            w65 w65Var = y65Var.U1;
                            if (w65Var.c) {
                                int i8 = w65Var.d;
                                CharSequence G = i8 > 0 ? on6.G(i8, "Gift2ExportTONUnlocksIn", new Object[0]) : null;
                                if (ep7.s1(y65Var.a).q4.x0.f) {
                                    if (y65Var.W1 == null) {
                                        y65Var.W1 = y65Var.V0(R.drawable.filled_wallet_move, j6c.u0(j6c.xi, y65Var.K0));
                                    }
                                    String y = c.D(y65Var.a).y();
                                    if (G == null && y != null && y.length() >= 20) {
                                        G = y65.W0(j6c.u0(j6c.l5, y65Var.K0), y);
                                    }
                                    pq2 pq2Var2 = y65Var.W1;
                                    String M02 = on6.M0(2131750029, null);
                                    int i9 = v65.b;
                                    zqc M2 = zqc.M(v65.class);
                                    M2.d = -98;
                                    M2.l = pq2Var2;
                                    M2.m = M02;
                                    M2.n = G;
                                    arrayList3.add(M2);
                                } else {
                                    pq2 pq2Var3 = y65Var.X1;
                                    if (pq2Var3 == null) {
                                        pq2Var3 = y65Var.V0(R.drawable.fragment, -16777216);
                                        y65Var.X1 = pq2Var3;
                                    }
                                    String M03 = on6.M0(2131749903, null);
                                    int i10 = v65.b;
                                    zqc M3 = zqc.M(v65.class);
                                    M3.d = -99;
                                    M3.l = pq2Var3;
                                    M3.m = M03;
                                    M3.n = G;
                                    arrayList3.add(M3);
                                }
                            }
                            i = cm.M(56.0f) * (arrayList3.size() - size2);
                        } else {
                            i = 0;
                        }
                        if (!y65Var.R1 && y65Var.T1 == null && y65Var.U1 == null && Y1 != null && Y1.birthday == null) {
                            zqc c = zqc.c(1, R.drawable.menu_birthday, on6.M0(2131749278, null));
                            c.r = true;
                            arrayList3.add(c);
                            i += cm.M(50.0f);
                        }
                        int i11 = i;
                        if (y65Var.S1 != null) {
                            i11 = i11 + y65Var.U0(arrayList3, 2, on6.M0(2131753697, null), y65Var.S1.c, null) + y65Var.U0(arrayList3, 3, on6.M0(2131753690, null), y65Var.S1.b, null) + y65Var.U0(arrayList3, 4, on6.M0(2131753691, null), y65Var.S1.d, null);
                        }
                        TLRPC.User f4 = ztc.h(y65Var.a).f();
                        if (!y65Var.R1 && y65Var.T1 == null && y65Var.U1 == null && f4 != null) {
                            ArrayList arrayList4 = new ArrayList(1);
                            arrayList4.add(f4);
                            i11 += y65Var.U0(arrayList3, 5, on6.M0(2131750024, null), arrayList4, on6.M0(2131750025, null));
                        }
                        ep7 s1 = ep7.s1(y65Var.a);
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = y65Var.d2;
                        int size3 = arrayList6.size();
                        int i12 = 0;
                        while (i12 < size3) {
                            Object obj4 = arrayList6.get(i12);
                            i12++;
                            TLRPC.User X12 = s1.X1(Long.valueOf(((TLRPC.TL_topPeer) obj4).peer.user_id));
                            if (X12 != null && !X12.self && !muc.z(X12)) {
                                long j = X12.id;
                                il0 il0Var2 = y65Var.S1;
                                if (il0Var2 == null || !il0Var2.a(j)) {
                                    arrayList5.add(X12);
                                }
                            }
                        }
                        if (!y65Var.Y1.isEmpty()) {
                            HashSet hashSet = new HashSet();
                            int size4 = arrayList5.size();
                            int i13 = 0;
                            while (i13 < size4) {
                                Object obj5 = arrayList5.get(i13);
                                i13++;
                                hashSet.add(Long.valueOf(((TLRPC.User) obj5).id));
                            }
                            ArrayList arrayList7 = y65Var.a2;
                            int size5 = arrayList7.size();
                            int i14 = 0;
                            while (i14 < size5) {
                                Object obj6 = arrayList7.get(i14);
                                i14++;
                                hashSet.add(Long.valueOf(((TLRPC.TL_contact) obj6).user_id));
                            }
                            ArrayList arrayList8 = new ArrayList();
                            for (TLRPC.User user : y65Var.Y1.values()) {
                                if (!hashSet.contains(Long.valueOf(user.id))) {
                                    arrayList8.add(user);
                                }
                            }
                            i11 += y65Var.U0(arrayList3, 7, null, arrayList8, null);
                        }
                        int U0 = i11 + y65Var.U0(arrayList3, 6, on6.M0(2131749404, null), arrayList5, null);
                        long e = ztc.h(y65Var.a).e();
                        int i15 = 0;
                        while (i15 < y65Var.c2.size()) {
                            String str3 = (String) y65Var.c2.get(i15);
                            ArrayList arrayList9 = (ArrayList) y65Var.b2.get(str3);
                            if (arrayList9 == null) {
                                f2 = f3;
                                str2 = r8;
                            } else {
                                arrayList5.clear();
                                int size6 = arrayList9.size();
                                int i16 = b2;
                                while (i16 < size6) {
                                    Object obj7 = arrayList9.get(i16);
                                    i16++;
                                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj7;
                                    float f5 = f3;
                                    String str4 = r8;
                                    long j2 = tL_contact.user_id;
                                    if (j2 != e && (((il0Var = y65Var.S1) == null || !il0Var.a(j2)) && (X1 = s1.X1(Long.valueOf(tL_contact.user_id))) != null)) {
                                        arrayList5.add(X1);
                                    }
                                    f3 = f5;
                                    r8 = str4;
                                }
                                f2 = f3;
                                str2 = r8;
                                U0 += y65Var.U0(arrayList3, i15 + 8, str3.toUpperCase(), arrayList5, null);
                            }
                            i15++;
                            f3 = f2;
                            r8 = str2;
                            b2 = 0;
                        }
                        f = f3;
                        str = r8;
                        i2 = U0;
                    } else {
                        if (y65Var2.e2.isEmpty() && y65Var2.f2.isEmpty()) {
                            if (y65Var2.k2 >= 0) {
                                int e1 = y65.e1(null, arrayList3);
                                for (int i17 = 0; i17 < 3; i17++) {
                                    arrayList3.add(zqc.q(i17, 6));
                                }
                                i2 = cm.M(168.0f) + e1;
                            } else {
                                arrayList3.add(l42.i(on6.M0(2131745411, null), on6.M0(2131747777, null)));
                                i2 = cm.M(200.0f);
                            }
                            y65Var = y65Var2;
                        } else {
                            y65Var = y65Var2;
                            int U02 = y65Var.U0(arrayList3, 1, null, y65Var2.e2, null);
                            boolean isEmpty = y65Var.e2.isEmpty();
                            ArrayList arrayList10 = y65Var.f2;
                            int i18 = 0;
                            for (int i19 = 0; i19 < arrayList10.size(); i19++) {
                                if (i19 == 0 && isEmpty) {
                                    i18 += y65.e1(null, arrayList3);
                                }
                                TLRPC.Chat chat = (TLRPC.Chat) arrayList10.get(i19);
                                int i20 = s65.b;
                                zqc M4 = zqc.M(s65.class);
                                M4.d = 1;
                                M4.y = -chat.id;
                                M4.H = chat;
                                arrayList3.add(M4);
                                i18 += cm.M(56.0f);
                            }
                            i2 = U02 + i18;
                        }
                        f = 8.0f;
                        str = null;
                    }
                    arrayList3.add(zqc.E(str));
                    int M5 = cm.M(12.0f) + i2;
                    int measuredHeight = y65Var.m1.getMeasuredHeight();
                    if (measuredHeight <= 0) {
                        measuredHeight = cm.q.y;
                    }
                    arrayList3.add(zqc.F(Math.max(0, cm.M(2.0f) + (((measuredHeight - cm.m) - (cm.M(f) + a.getCurrentActionBarHeight())) - M5))));
                    break;
                }
                break;
            case 3:
                ((u75) obj3).T0((ArrayList) obj, (ksc) obj2);
                break;
            case 4:
                TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus = (TLRPC.TL_starsRevenueStatus) obj;
                ((s78) obj3).a(Long.valueOf(Math.max(0L, (tL_starsRevenueStatus == null || (starsAmount = tL_starsRevenueStatus.available_balance) == null || !tL_starsRevenueStatus.withdrawal_enabled) ? 0L : starsAmount.amount)), (TLRPC.TL_error) obj2);
                break;
            case 5:
                o oVar = (o) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str5 = (String) obj2;
                if (wallettransaction == null) {
                    c.m("emulate disable backup, no transaction: ".concat(str5 != null ? str5 : "NULL_ERROR"));
                    if (str5 == null) {
                        str5 = "NULL_ERROR";
                    }
                    oVar.a(null, str5);
                    break;
                } else {
                    oVar.a(Long.valueOf(wallettransaction.fee), null);
                    break;
                }
            case 6:
                ce5 ce5Var = (ce5) obj3;
                TL_wallet.walletStakingInfo walletstakinginfo = (TL_wallet.walletStakingInfo) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                ce5Var.d = -1;
                if (walletstakinginfo != null) {
                    ce5Var.l(walletstakinginfo);
                    break;
                } else if (tL_error2 != null) {
                    pj4.d("wallet staking: getStakingInfo " + tL_error2.text);
                    if ("WALLET_STAKING_DISABLED".equals(tL_error2.text) || "WALLET_CREATING".equals(tL_error2.text) || "WALLET_UNAVAILABLE".equals(tL_error2.text)) {
                        ce5Var.l(null);
                        break;
                    }
                }
                break;
            case 7:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((cd5) obj3).a((tL_error3 == null && (((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue)) ? null : wf5.z(tL_error3, "closeSession"));
                break;
            case 8:
                wf5 wf5Var = (wf5) obj3;
                TL_wallet.tonConnectSessions tonconnectsessions = (TL_wallet.tonConnectSessions) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                c cVar = wf5Var.b;
                ArrayList arrayList11 = wf5Var.d;
                wf5Var.e = -1;
                if (tL_error4 != null || tonconnectsessions == null) {
                    wf5.z(tL_error4, "getSessions");
                    cVar.W();
                    break;
                } else {
                    arrayList11.clear();
                    ArrayList<TL_wallet.tonConnectSession> arrayList12 = tonconnectsessions.sessions;
                    if (arrayList12 != null) {
                        arrayList11.addAll(arrayList12);
                    }
                    cVar.W();
                    break;
                }
            case 9:
                ((qg5) obj3).h0((ArrayList) obj, (ksc) obj2);
                break;
            case 10:
                ((ArrayList) obj).add(zqc.j(-1, ((bp5) obj3).S1));
                break;
            case 11:
                aq5 aq5Var = (aq5) obj3;
                ArrayList arrayList13 = (ArrayList) obj;
                ArrayList arrayList14 = new ArrayList(0);
                aq5Var.c = arrayList14;
                arrayList14.addAll(hq5.a(aq5Var.a).f);
                if (!aq5Var.c.isEmpty()) {
                    for (int i21 = 0; i21 < aq5Var.c.size(); i21++) {
                        String str6 = (String) aq5Var.c.get(i21);
                        if (str6.startsWith("#") || str6.startsWith("$")) {
                            arrayList13.add(zqc.c(i21 + 1, str6.startsWith("$") ? R.drawable.menu_cashtag : R.drawable.menu_hashtag, str6.substring(1)));
                        }
                    }
                    arrayList13.add(zqc.c(0, R.drawable.msg_clear_recent, on6.M0(2131752048, null)));
                    break;
                }
                break;
            case 12:
                iq5 iq5Var = (iq5) obj3;
                ArrayList arrayList15 = (ArrayList) obj;
                ArrayList arrayList16 = iq5Var.U;
                boolean z3 = iq5Var.V && (jnbVar = iq5Var.W) != null && jnbVar.i.size() > 0;
                if (z3) {
                    jnb jnbVar2 = iq5Var.W;
                    int i22 = gp7.b;
                    zqc M6 = zqc.M(gp7.class);
                    M6.H = jnbVar2;
                    arrayList15.add(M6);
                }
                iq5Var.X = z3;
                while (i5 < arrayList16.size()) {
                    int i23 = i5 + 1;
                    ug7 ug7Var = (ug7) arrayList16.get(i5);
                    zqc zqcVar = new zqc(33);
                    zqcVar.d = i23;
                    zqcVar.H = ug7Var;
                    arrayList15.add(zqcVar);
                    i5 = i23;
                }
                if (iq5Var.Y || !iq5Var.b0) {
                    arrayList15.add(zqc.q(-2, 1));
                    arrayList15.add(zqc.q(-3, 1));
                    arrayList15.add(zqc.q(-4, 1));
                }
                if (!iq5Var.X && z3) {
                    cm.f3(new ff5(iq5Var, (byte) 13));
                    break;
                }
                break;
            case 13:
                u56 u56Var = (u56) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Bitmap bitmap2 = (Bitmap) obj2;
                y56 y56Var = u56Var.O;
                y56Var.f.setAlpha(1.0f);
                if (y56Var.u) {
                    u56Var.d = bitmap;
                }
                x95 x95Var = y56Var.n;
                if (x95Var != null) {
                    x95Var.c(bitmap2);
                    um0.d(y56Var.n, u56Var);
                    ViewGroup viewGroup = y56Var.H;
                    if (viewGroup != null) {
                        viewGroup.invalidate();
                        break;
                    }
                }
                break;
            case 14:
                bi6 bi6Var = (bi6) obj3;
                TL_aicompose.Tones tones = (TL_aicompose.Tones) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                bi6Var.c();
                if (tones instanceof TL_aicompose.TL_tones) {
                    TL_aicompose.TL_tones tL_tones = (TL_aicompose.TL_tones) tones;
                    ep7.s1(bi6Var.b).k4(tL_tones.users, false);
                    e S = LaunchActivity.S();
                    if (S != null && !tL_tones.tones.isEmpty()) {
                        new e0(S.getContext(), tL_tones.tones.get(0), S.getResourceProvider()).show();
                        break;
                    }
                } else if (tL_error5 != null) {
                    if ("AICOMPOSE_TONE_SLUG_INVALID".equalsIgnoreCase(tL_error5.text)) {
                        xv2.v(null, 2131754971, bi6.d(), R.raw.error, 36);
                        break;
                    } else {
                        bi6.d().g0(tL_error5, false);
                        break;
                    }
                }
                break;
            case 15:
                uo6 uo6Var = (uo6) obj3;
                ArrayList arrayList17 = (ArrayList) obj;
                String M04 = on6.M0(2131752673, null);
                String M05 = on6.M0(2131752667, null);
                zqc zqcVar2 = new zqc(2);
                zqcVar2.m = M04;
                zqcVar2.p = M05;
                zqcVar2.k = R.raw.biz_map;
                arrayList17.add(zqcVar2);
                arrayList17.add(zqc.k(uo6Var.d));
                arrayList17.add(zqc.E(null));
                zqc i24 = zqc.i(1, on6.M0(2131752666, null));
                i24.N(uo6Var.x != null);
                arrayList17.add(i24);
                if (uo6Var.x != null) {
                    arrayList17.add(zqc.k(uo6Var.f));
                }
                arrayList17.add(zqc.E(null));
                if (uo6Var.w != null && (uo6Var.x != null || !TextUtils.isEmpty(uo6Var.y))) {
                    z2 = true;
                }
                uo6Var.J = z2;
                if (z2) {
                    zqc e2 = zqc.e(2, on6.M0(2131752671, null));
                    e2.s = true;
                    arrayList17.add(e2);
                    arrayList17.add(zqc.E(null));
                }
                uo6Var.g0(true);
                break;
            case 16:
                fs6 fs6Var = (fs6) obj3;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                ut6 ut6Var = fs6Var.T;
                fs6Var.M = false;
                if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
                    fs6Var.n();
                    ut6Var.T1(false, true);
                    fs6Var.postDelayed(new xb6(fs6Var, auth_authorization, (byte) 27), 150L);
                    break;
                } else {
                    ut6Var.G1(false, true);
                    if (tL_error6.text.contains("PHONE_NUMBER_INVALID")) {
                        ut6Var.H1(on6.M0(2131745674, null), on6.M0(2131748864, "InvalidPhoneNumber"));
                        break;
                    } else if (!tL_error6.text.contains("PHONE_CODE_EMPTY") && !tL_error6.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error6.text.contains("PHONE_CODE_EXPIRED")) {
                            fs6Var.c(true);
                            ut6Var.S1(0, true, null, true);
                            ut6Var.H1(on6.M0(2131745674, null), on6.M0(2131751980, "CodeExpired"));
                            break;
                        } else if (tL_error6.text.contains("FIRSTNAME_INVALID")) {
                            ut6Var.H1(on6.M0(2131745674, null), on6.M0(2131748867, "InvalidFirstName"));
                            break;
                        } else if (tL_error6.text.contains("LASTNAME_INVALID")) {
                            ut6Var.H1(on6.M0(2131745674, null), on6.M0(2131748865, "InvalidLastName"));
                            break;
                        } else {
                            ut6Var.H1(on6.M0(2131745674, null), tL_error6.text);
                            break;
                        }
                    } else {
                        ut6Var.H1(on6.M0(2131745674, null), on6.M0(2131748868, "InvalidCode"));
                        break;
                    }
                }
                break;
            case 17:
                l47 l47Var = (l47) obj3;
                TLRPC.contacts_TopPeers contacts_toppeers = (TLRPC.contacts_TopPeers) obj;
                if (contacts_toppeers instanceof TLRPC.TL_contacts_topPeers) {
                    TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) contacts_toppeers;
                    l47Var.getMessagesController().k4(tL_contacts_topPeers.users, false);
                    l47Var.getMessagesController().d4(tL_contacts_topPeers.chats, false);
                    int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    for (int i25 = 0; i25 < tL_contacts_topPeers.categories.size(); i25++) {
                        TLRPC.TL_topPeerCategoryPeers tL_topPeerCategoryPeers = tL_contacts_topPeers.categories.get(i25);
                        TLRPC.TopPeerCategory topPeerCategory = tL_topPeerCategoryPeers.category;
                        boolean z4 = topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsInline;
                        ArrayList<TLRPC.TL_topPeer> arrayList18 = tL_topPeerCategoryPeers.peers;
                        if (z4) {
                            l47Var.n1 = arrayList18;
                            l47Var.getUserConfig().I = currentTimeMillis;
                        } else if (topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsApp) {
                            l47Var.p1 = arrayList18;
                            l47Var.getUserConfig().K = currentTimeMillis;
                        } else if (topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsGuestChat) {
                            l47Var.o1 = arrayList18;
                            l47Var.getUserConfig().J = currentTimeMillis;
                        } else {
                            l47Var.m1 = arrayList18;
                            long e3 = l47Var.getUserConfig().e();
                            int i26 = 0;
                            while (true) {
                                if (i26 < l47Var.m1.size()) {
                                    if (((TLRPC.TL_topPeer) l47Var.m1.get(i26)).peer.user_id == e3) {
                                        l47Var.m1.remove(i26);
                                    } else {
                                        i26++;
                                    }
                                }
                            }
                            l47Var.getUserConfig().H = (int) (System.currentTimeMillis() / 1000);
                        }
                    }
                    l47Var.getUserConfig().u(false);
                    l47Var.o();
                    l47Var.getNotificationCenter().k(84, new Object[0]);
                    l47Var.getNotificationCenter().k(85, new Object[0]);
                    l47Var.getNotificationCenter().k(86, new Object[0]);
                    l47Var.getNotificationCenter().k(87, new Object[0]);
                    l47Var.getMessagesStorage().a.b(new ps6((Object) l47Var, (Object) tL_contacts_topPeers, (byte) 21));
                    break;
                } else if (contacts_toppeers instanceof TLRPC.TL_contacts_topPeersDisabled) {
                    l47Var.getUserConfig().Z = false;
                    l47Var.getUserConfig().s = (int) (System.currentTimeMillis() / 1000);
                    l47Var.getUserConfig().u(false);
                    l47Var.H();
                    break;
                }
                break;
            case 18:
                zb8 zb8Var = (zb8) obj3;
                zb8Var.D0 = ((Integer) obj).intValue();
                zb8Var.E0 = ((Integer) obj2).intValue();
                cm.g3(new vf7(zb8Var, b2), 60L);
                break;
            case 19:
                lx2 lx2Var = (lx2) obj3;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                if (((TLRPC.TL_error) obj2) == null && messages_messages != null && (arrayList = messages_messages.messages) != null && !arrayList.isEmpty()) {
                    i4 = messages_messages.messages.get(0).id;
                }
                cm.f3(new qm7(lx2Var, i4, (byte) 1));
                break;
            case 20:
                br2 br2Var = (br2) obj3;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                if (tL_error7 != null) {
                    br2Var.a(null, tL_error7);
                    break;
                } else {
                    br2Var.a(new TLRPC.TL_boolTrue(), null);
                    break;
                }
            case 21:
                d91 d91Var = (d91) obj3;
                TL_account.WebBrowserSettings webBrowserSettings = (TL_account.WebBrowserSettings) obj;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj2;
                if (webBrowserSettings instanceof TL_account.TL_webBrowserSettings) {
                    TL_account.TL_webBrowserSettings tL_webBrowserSettings = (TL_account.TL_webBrowserSettings) webBrowserSettings;
                    d91Var.a(Boolean.FALSE, tL_webBrowserSettings, Long.valueOf(tL_webBrowserSettings.hash), Boolean.TRUE);
                    break;
                } else if (webBrowserSettings instanceof TL_account.TL_webBrowserSettingsNotModified) {
                    Object obj8 = Boolean.TRUE;
                    d91Var.a(obj8, null, 0L, obj8);
                    break;
                } else {
                    pj4.d("getting web settings error ".concat(tL_error8 != null ? tL_error8.code + " " + tL_error8.text : ""));
                    Object obj9 = Boolean.FALSE;
                    if (tL_error8 != null && ((i3 = tL_error8.code) == -2000 || i3 == -2001)) {
                        z = false;
                    }
                    d91Var.a(obj9, null, 0L, Boolean.valueOf(z));
                    break;
                }
            case 22:
                ((ArrayList) obj).add(zqc.k(((dy7) obj3).S1));
                break;
            case 23:
                final vz7 vz7Var = (vz7) obj3;
                final long longValue = ((Long) obj).longValue();
                y56 K = y56.K(vz7Var, (View) obj2);
                K.Z(j6c.Y(cm.M(16.0f), vz7Var.getThemedColor(j6c.X5)));
                K.s = (short) 51;
                K.Y(5);
                K.b(R.drawable.msg_message, on6.M0(2131747886, null), new Runnable() { // from class: sz7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        long j3 = longValue;
                        vz7 vz7Var2 = vz7Var;
                        switch (b3) {
                            case 0:
                                vz7Var2.p0(j3);
                                break;
                            default:
                                vz7Var2.n0(j3);
                                break;
                        }
                    }
                }, false);
                String M06 = on6.M0(2131747417, null);
                final byte b3 = true ? (byte) 1 : (byte) 0;
                K.b(R.drawable.msg_viewintopic, M06, new Runnable() { // from class: sz7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        long j3 = longValue;
                        vz7 vz7Var2 = vz7Var;
                        switch (b32) {
                            case 0:
                                vz7Var2.p0(j3);
                                break;
                            default:
                                vz7Var2.n0(j3);
                                break;
                        }
                    }
                }, false);
                K.c0();
                break;
            case 24:
                i78 i78Var = (i78) obj3;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                TextView textView = i78Var.Z1;
                i78Var.d2 = null;
                if (wallettransaction2 != null) {
                    long j3 = wallettransaction2.fee;
                    if (j3 > 0) {
                        i78Var.e2 = j3;
                        textView.setText(on6.a0(null, null, 2131749523, j88.n(j3)));
                        if (!i78Var.j2) {
                            i78Var.j2 = false;
                            cm.r(i78Var.k2);
                            i78Var.b2.setLoading(false);
                            i78Var.V0();
                            break;
                        }
                    }
                }
                textView.setVisibility(8);
                if (!i78Var.j2) {
                }
                break;
            case 25:
                ((w88) obj3).i0((ArrayList) obj);
                break;
            case 26:
                y88 y88Var = (y88) obj3;
                ArrayList arrayList19 = (ArrayList) obj;
                ArrayList arrayList20 = y88Var.b;
                String M07 = on6.M0(2131752727, null);
                zqc zqcVar3 = new zqc(9);
                zqcVar3.d = -1;
                zqcVar3.m = M07;
                zqcVar3.N(y88Var.r);
                arrayList19.add(zqcVar3);
                arrayList19.add(zqc.E(null));
                if (y88Var.r) {
                    for (int i27 = 0; i27 < arrayList20.size(); i27++) {
                        if (i27 > 0) {
                            arrayList19.add(zqc.E(null));
                        }
                        v88 v88Var = (v88) arrayList20.get(i27);
                        if (!y88Var.g0()) {
                            int i28 = i27 * 3;
                            arrayList19.add(zqc.f(on6.M0(2131752726, null), v88.a(v88Var.a), i28));
                            arrayList19.add(zqc.f(on6.M0(2131752732, null), v88.a(v88Var.b), i28 + 1));
                            zqc e4 = zqc.e(i28 + 2, on6.M0(2131745927, null));
                            e4.s = true;
                            arrayList19.add(e4);
                        }
                    }
                    if (y88Var.h0()) {
                        arrayList19.add(zqc.E(null));
                        zqc c2 = zqc.c(-2, R.drawable.menu_premium_clock_add, on6.M0(2131752733, null));
                        c2.r = true;
                        arrayList19.add(c2);
                    }
                    arrayList19.add(zqc.E(on6.M0(2131752728, null)));
                    break;
                }
                break;
            case 27:
                ic8 ic8Var = (ic8) obj3;
                ic8Var.U(ic8Var.a0((TLRPC.MessageMedia) obj, (TL_stories.MediaArea) obj2));
                break;
            case 28:
                ((ptb) obj3).R(((Float) obj2).floatValue(), (Bitmap) obj);
                break;
            default:
                xx8 xx8Var = (xx8) obj3;
                x95 x95Var2 = xx8Var.J;
                Bitmap bitmap3 = (Bitmap) obj2;
                xx8Var.s = (Bitmap) obj;
                Paint paint = new Paint(1);
                xx8Var.x = paint;
                Bitmap bitmap4 = xx8Var.s;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap4, tileMode, tileMode);
                xx8Var.w = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                cm.i(colorMatrix, j6c.I.o() ? 0.05f : 0.25f);
                cm.h(colorMatrix, j6c.I.o() ? -0.02f : -0.04f);
                xx8Var.x.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                xx8Var.y = new Matrix();
                x95Var2.c(bitmap3);
                um0.d(x95Var2, xx8Var.c);
                xx8Var.K.d();
                break;
        }
    }

    public /* synthetic */ k25(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
