// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.os.SystemClock;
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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ny4 implements vpc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ny4(c cVar, n3d n3dVar) {
        this.a = (byte) 5;
        this.b = n3dVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0192  */
    @Override // vpc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        cqc cqcVar;
        e35 e35Var;
        int i;
        float f;
        String str;
        int i2;
        float f2;
        String str2;
        wk0 wk0Var;
        TLRPC.User Z1;
        TL_stars.StarsAmount starsAmount;
        mhb mhbVar;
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
        int i6 = 0;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                py4 py4Var = (py4) obj3;
                if (obj != null && py4Var.k1 == null && (obj instanceof xv6) && (cqcVar = py4Var.l1) != null) {
                    cqcVar.a((xv6) obj);
                    break;
                }
                break;
            case 1:
                l05 l05Var = (l05) obj3;
                TL_payments.StarGiftActiveAuctions starGiftActiveAuctions = (TL_payments.StarGiftActiveAuctions) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (starGiftActiveAuctions != null && tL_error == null && (starGiftActiveAuctions instanceof TL_payments.TL_starGiftActiveAuctions)) {
                    TL_payments.TL_starGiftActiveAuctions tL_starGiftActiveAuctions = (TL_payments.TL_starGiftActiveAuctions) starGiftActiveAuctions;
                    l05Var.getMessagesController().m4(tL_starGiftActiveAuctions.users, false);
                    l05Var.getMessagesController().f4(tL_starGiftActiveAuctions.chats, false);
                    ArrayList<TL_stars.TL_StarGiftActiveAuctionState> arrayList2 = tL_starGiftActiveAuctions.auctions;
                    int size = arrayList2.size();
                    int i7 = 0;
                    while (i7 < size) {
                        TL_stars.TL_StarGiftActiveAuctionState tL_StarGiftActiveAuctionState = arrayList2.get(i7);
                        i7++;
                        TL_stars.TL_StarGiftActiveAuctionState tL_StarGiftActiveAuctionState2 = tL_StarGiftActiveAuctionState;
                        l05Var.a(tL_StarGiftActiveAuctionState2.gift, tL_StarGiftActiveAuctionState2.state, tL_StarGiftActiveAuctionState2.user_state);
                    }
                    break;
                }
                break;
            case 2:
                e35 e35Var2 = (e35) obj3;
                ArrayList arrayList3 = (ArrayList) obj;
                ((jmc) obj2).G = true;
                if (e35Var2.f2) {
                    float f3 = 8.0f;
                    arrayList3.add(ykc.F(bm.M(8.0f) + a.getCurrentActionBarHeight()));
                    if (TextUtils.isEmpty(e35Var2.g2)) {
                        e35Var = e35Var2;
                        TLRPC.UserFull a2 = pk7.u1(e35Var.a).a2(znc.h(e35Var.a).e());
                        if (a2 == null) {
                            pk7.u1(e35Var.a).h3(znc.h(e35Var.a).f(), 0, true, null);
                        }
                        if (e35Var.R1 != null) {
                            int size2 = arrayList3.size();
                            if (e35Var.R1.b) {
                                jp2 jp2Var = e35Var.S1;
                                if (jp2Var == null) {
                                    jp2Var = e35Var.W0(R.drawable.filled_gift_send, p0c.u0(p0c.xi, e35Var.H0));
                                    e35Var.S1 = jp2Var;
                                }
                                String M0 = wi6.M0(2131750019, null);
                                int i8 = b35.b;
                                ykc M = ykc.M(b35.class);
                                M.d = -97;
                                M.l = jp2Var;
                                M.m = M0;
                                M.n = null;
                                arrayList3.add(M);
                            }
                            c35 c35Var = e35Var.R1;
                            if (c35Var.c) {
                                int i9 = c35Var.d;
                                CharSequence G = i9 > 0 ? wi6.G(i9, "Gift2ExportTONUnlocksIn", new Object[0]) : null;
                                if (pk7.u1(e35Var.a).n4.B0.f) {
                                    if (e35Var.T1 == null) {
                                        e35Var.T1 = e35Var.W0(R.drawable.filled_wallet_move, p0c.u0(p0c.xi, e35Var.H0));
                                    }
                                    String A = c.F(e35Var.a).A();
                                    if (G == null && A != null && A.length() >= 20) {
                                        G = e35.X0(p0c.u0(p0c.l5, e35Var.H0), A);
                                    }
                                    jp2 jp2Var2 = e35Var.T1;
                                    String M02 = wi6.M0(2131750016, null);
                                    int i10 = b35.b;
                                    ykc M2 = ykc.M(b35.class);
                                    M2.d = -98;
                                    M2.l = jp2Var2;
                                    M2.m = M02;
                                    M2.n = G;
                                    arrayList3.add(M2);
                                } else {
                                    jp2 jp2Var3 = e35Var.U1;
                                    if (jp2Var3 == null) {
                                        jp2Var3 = e35Var.W0(R.drawable.fragment, -16777216);
                                        e35Var.U1 = jp2Var3;
                                    }
                                    String M03 = wi6.M0(2131749890, null);
                                    int i11 = b35.b;
                                    ykc M3 = ykc.M(b35.class);
                                    M3.d = -99;
                                    M3.l = jp2Var3;
                                    M3.m = M03;
                                    M3.n = G;
                                    arrayList3.add(M3);
                                }
                            }
                            i = bm.M(56.0f) * (arrayList3.size() - size2);
                        } else {
                            i = 0;
                        }
                        if (!e35Var.O1 && e35Var.Q1 == null && e35Var.R1 == null && a2 != null && a2.birthday == null) {
                            ykc c = ykc.c(1, R.drawable.menu_birthday, wi6.M0(2131749265, null));
                            c.r = true;
                            arrayList3.add(c);
                            i += bm.M(50.0f);
                        }
                        int i12 = i;
                        if (e35Var.P1 != null) {
                            i12 = i12 + e35Var.V0(arrayList3, 2, wi6.M0(2131753697, null), e35Var.P1.c, null) + e35Var.V0(arrayList3, 3, wi6.M0(2131753690, null), e35Var.P1.b, null) + e35Var.V0(arrayList3, 4, wi6.M0(2131753691, null), e35Var.P1.d, null);
                        }
                        TLRPC.User f4 = znc.h(e35Var.a).f();
                        if (!e35Var.O1 && e35Var.Q1 == null && e35Var.R1 == null && f4 != null) {
                            ArrayList arrayList4 = new ArrayList(1);
                            arrayList4.add(f4);
                            i12 += e35Var.V0(arrayList3, 5, wi6.M0(2131750011, null), arrayList4, wi6.M0(2131750012, null));
                        }
                        pk7 u1 = pk7.u1(e35Var.a);
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = e35Var.a2;
                        int size3 = arrayList6.size();
                        int i13 = 0;
                        while (i13 < size3) {
                            Object obj4 = arrayList6.get(i13);
                            i13++;
                            TLRPC.User Z12 = u1.Z1(Long.valueOf(((TLRPC.TL_topPeer) obj4).peer.user_id));
                            if (Z12 != null && !Z12.self && !moc.z(Z12)) {
                                long j = Z12.id;
                                wk0 wk0Var2 = e35Var.P1;
                                if (wk0Var2 == null || !wk0Var2.a(j)) {
                                    arrayList5.add(Z12);
                                }
                            }
                        }
                        if (!e35Var.V1.isEmpty()) {
                            HashSet hashSet = new HashSet();
                            int size4 = arrayList5.size();
                            int i14 = 0;
                            while (i14 < size4) {
                                Object obj5 = arrayList5.get(i14);
                                i14++;
                                hashSet.add(Long.valueOf(((TLRPC.User) obj5).id));
                            }
                            ArrayList arrayList7 = e35Var.X1;
                            int size5 = arrayList7.size();
                            int i15 = 0;
                            while (i15 < size5) {
                                Object obj6 = arrayList7.get(i15);
                                i15++;
                                hashSet.add(Long.valueOf(((TLRPC.TL_contact) obj6).user_id));
                            }
                            ArrayList arrayList8 = new ArrayList();
                            for (TLRPC.User user : e35Var.V1.values()) {
                                if (!hashSet.contains(Long.valueOf(user.id))) {
                                    arrayList8.add(user);
                                }
                            }
                            i12 += e35Var.V0(arrayList3, 7, null, arrayList8, null);
                        }
                        int V0 = i12 + e35Var.V0(arrayList3, 6, wi6.M0(2131749391, null), arrayList5, null);
                        long e = znc.h(e35Var.a).e();
                        int i16 = 0;
                        while (i16 < e35Var.Z1.size()) {
                            String str3 = (String) e35Var.Z1.get(i16);
                            ArrayList arrayList9 = (ArrayList) e35Var.Y1.get(str3);
                            if (arrayList9 == null) {
                                f2 = f3;
                                str2 = r8;
                            } else {
                                arrayList5.clear();
                                int size6 = arrayList9.size();
                                int i17 = b2;
                                while (i17 < size6) {
                                    Object obj7 = arrayList9.get(i17);
                                    i17++;
                                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj7;
                                    float f5 = f3;
                                    String str4 = r8;
                                    long j2 = tL_contact.user_id;
                                    if (j2 != e && (((wk0Var = e35Var.P1) == null || !wk0Var.a(j2)) && (Z1 = u1.Z1(Long.valueOf(tL_contact.user_id))) != null)) {
                                        arrayList5.add(Z1);
                                    }
                                    f3 = f5;
                                    r8 = str4;
                                }
                                f2 = f3;
                                str2 = r8;
                                V0 += e35Var.V0(arrayList3, i16 + 8, str3.toUpperCase(), arrayList5, null);
                            }
                            i16++;
                            f3 = f2;
                            r8 = str2;
                            b2 = 0;
                        }
                        f = f3;
                        str = r8;
                        i2 = V0;
                    } else {
                        if (e35Var2.b2.isEmpty() && e35Var2.c2.isEmpty()) {
                            if (e35Var2.h2 >= 0) {
                                int f1 = e35.f1(null, arrayList3);
                                for (int i18 = 0; i18 < 3; i18++) {
                                    arrayList3.add(ykc.q(i18, 6));
                                }
                                i2 = bm.M(168.0f) + f1;
                            } else {
                                arrayList3.add(c32.i(wi6.M0(2131745397, null), wi6.M0(2131747764, null)));
                                i2 = bm.M(200.0f);
                            }
                            e35Var = e35Var2;
                        } else {
                            e35Var = e35Var2;
                            int V02 = e35Var.V0(arrayList3, 1, null, e35Var2.b2, null);
                            boolean isEmpty = e35Var.b2.isEmpty();
                            ArrayList arrayList10 = e35Var.c2;
                            int i19 = 0;
                            for (int i20 = 0; i20 < arrayList10.size(); i20++) {
                                if (i20 == 0 && isEmpty) {
                                    i19 += e35.f1(null, arrayList3);
                                }
                                TLRPC.Chat chat = (TLRPC.Chat) arrayList10.get(i20);
                                int i21 = y25.b;
                                ykc M4 = ykc.M(y25.class);
                                M4.d = 1;
                                M4.y = -chat.id;
                                M4.H = chat;
                                arrayList3.add(M4);
                                i19 += bm.M(56.0f);
                            }
                            i2 = V02 + i19;
                        }
                        f = 8.0f;
                        str = null;
                    }
                    arrayList3.add(ykc.E(str));
                    int M5 = bm.M(12.0f) + i2;
                    int measuredHeight = e35Var.j1.getMeasuredHeight();
                    if (measuredHeight <= 0) {
                        measuredHeight = bm.q.y;
                    }
                    arrayList3.add(ykc.F(Math.max(0, bm.M(2.0f) + (((measuredHeight - bm.m) - (bm.M(f) + a.getCurrentActionBarHeight())) - M5))));
                    break;
                }
                break;
            case 3:
                ((a45) obj3).U0((ArrayList) obj, (jmc) obj2);
                break;
            case 4:
                TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus = (TLRPC.TL_starsRevenueStatus) obj;
                ((b38) obj3).a(Long.valueOf(Math.max(0L, (tL_starsRevenueStatus == null || (starsAmount = tL_starsRevenueStatus.available_balance) == null || !tL_starsRevenueStatus.withdrawal_enabled) ? 0L : starsAmount.amount)), (TLRPC.TL_error) obj2);
                break;
            case 5:
                n3d n3dVar = (n3d) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str5 = (String) obj2;
                if (wallettransaction == null) {
                    c.o("emulate disable backup, no transaction: ".concat(str5 != null ? str5 : "NULL_ERROR"));
                    if (str5 == null) {
                        str5 = "NULL_ERROR";
                    }
                    n3dVar.a(null, str5);
                    break;
                } else {
                    n3dVar.a(Long.valueOf(wallettransaction.fee), null);
                    break;
                }
            case 6:
                u95 u95Var = (u95) obj3;
                TL_wallet.walletStakingInfo walletstakinginfo = (TL_wallet.walletStakingInfo) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                ArrayList arrayList11 = u95Var.q;
                u95Var.e = -1;
                u95Var.d = walletstakinginfo == null ? SystemClock.elapsedRealtime() : 0L;
                if (walletstakinginfo != null) {
                    u95Var.o(walletstakinginfo);
                } else if (tL_error2 != null) {
                    zf4.d("wallet staking: getStakingInfo " + tL_error2.text);
                    if ("WALLET_STAKING_DISABLED".equals(tL_error2.text) || "WALLET_CREATING".equals(tL_error2.text) || "WALLET_UNAVAILABLE".equals(tL_error2.text)) {
                        u95Var.o(null);
                    }
                }
                ArrayList arrayList12 = new ArrayList(arrayList11);
                arrayList11.clear();
                int size7 = arrayList12.size();
                while (i6 < size7) {
                    Object obj8 = arrayList12.get(i6);
                    i6++;
                    ((Runnable) obj8).run();
                }
                break;
            case 7:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((w85) obj3).a((tL_error3 == null && (((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue)) ? null : pb5.z(tL_error3, "closeSession"));
                break;
            case 8:
                pb5 pb5Var = (pb5) obj3;
                TL_wallet.tonConnectSessions tonconnectsessions = (TL_wallet.tonConnectSessions) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                c cVar = pb5Var.b;
                ArrayList arrayList13 = pb5Var.d;
                pb5Var.e = -1;
                if (tL_error4 != null || tonconnectsessions == null) {
                    pb5.z(tL_error4, "getSessions");
                    cVar.Z();
                    break;
                } else {
                    arrayList13.clear();
                    ArrayList<TL_wallet.tonConnectSession> arrayList14 = tonconnectsessions.sessions;
                    if (arrayList14 != null) {
                        arrayList13.addAll(arrayList14);
                    }
                    cVar.Z();
                    break;
                }
            case 9:
                ((gc5) obj3).a0((ArrayList) obj, (jmc) obj2);
                break;
            case 10:
                ((ArrayList) obj).add(ykc.j(-1, ((uk5) obj3).P1));
                break;
            case 11:
                tl5 tl5Var = (tl5) obj3;
                ArrayList arrayList15 = (ArrayList) obj;
                ArrayList arrayList16 = new ArrayList(0);
                tl5Var.c = arrayList16;
                arrayList16.addAll(am5.a(tl5Var.a).f);
                if (!tl5Var.c.isEmpty()) {
                    for (int i22 = 0; i22 < tl5Var.c.size(); i22++) {
                        String str6 = (String) tl5Var.c.get(i22);
                        if (str6.startsWith("#") || str6.startsWith("$")) {
                            arrayList15.add(ykc.c(i22 + 1, str6.startsWith("$") ? R.drawable.menu_cashtag : R.drawable.menu_hashtag, str6.substring(1)));
                        }
                    }
                    arrayList15.add(ykc.c(0, R.drawable.msg_clear_recent, wi6.M0(2131752045, null)));
                    break;
                }
                break;
            case 12:
                bm5 bm5Var = (bm5) obj3;
                ArrayList arrayList17 = (ArrayList) obj;
                ArrayList arrayList18 = bm5Var.R;
                boolean z3 = bm5Var.S && (mhbVar = bm5Var.T) != null && mhbVar.i.size() > 0;
                if (z3) {
                    mhb mhbVar2 = bm5Var.T;
                    int i23 = rk7.b;
                    ykc M6 = ykc.M(rk7.class);
                    M6.H = mhbVar2;
                    arrayList17.add(M6);
                }
                bm5Var.U = z3;
                while (i5 < arrayList18.size()) {
                    int i24 = i5 + 1;
                    fc7 fc7Var = (fc7) arrayList18.get(i5);
                    ykc ykcVar = new ykc(33);
                    ykcVar.d = i24;
                    ykcVar.H = fc7Var;
                    arrayList17.add(ykcVar);
                    i5 = i24;
                }
                if (bm5Var.V || !bm5Var.Y) {
                    arrayList17.add(ykc.q(-2, 1));
                    arrayList17.add(ykc.q(-3, 1));
                    arrayList17.add(ykc.q(-4, 1));
                }
                if (!bm5Var.U && z3) {
                    bm.g3(new ya5(bm5Var, (byte) 13));
                    break;
                }
                break;
            case 13:
                c16 c16Var = (c16) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Bitmap bitmap2 = (Bitmap) obj2;
                g16 g16Var = c16Var.L;
                g16Var.f.setAlpha(1.0f);
                if (g16Var.u) {
                    c16Var.d = bitmap;
                }
                t55 t55Var = g16Var.n;
                if (t55Var != null) {
                    t55Var.b(bitmap2);
                    dm0.d(g16Var.n, c16Var);
                    ViewGroup viewGroup = g16Var.H;
                    if (viewGroup != null) {
                        viewGroup.invalidate();
                        break;
                    }
                }
                break;
            case 14:
                jd6 jd6Var = (jd6) obj3;
                TL_aicompose.Tones tones = (TL_aicompose.Tones) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                jd6Var.c();
                if (tones instanceof TL_aicompose.TL_tones) {
                    TL_aicompose.TL_tones tL_tones = (TL_aicompose.TL_tones) tones;
                    pk7.u1(jd6Var.b).m4(tL_tones.users, false);
                    e T = LaunchActivity.T();
                    if (T != null && !tL_tones.tones.isEmpty()) {
                        new f0(T.getContext(), tL_tones.tones.get(0), T.getResourceProvider()).show();
                        break;
                    }
                } else if (tL_error5 != null) {
                    if ("AICOMPOSE_TONE_SLUG_INVALID".equalsIgnoreCase(tL_error5.text)) {
                        xu2.u(null, 2131754971, jd6.d(), R.raw.error, 36);
                        break;
                    } else {
                        jd6.d().g0(tL_error5, false);
                        break;
                    }
                }
                break;
            case 15:
                bk6 bk6Var = (bk6) obj3;
                ArrayList arrayList19 = (ArrayList) obj;
                String M04 = wi6.M0(2131752673, null);
                String M05 = wi6.M0(2131752667, null);
                ykc ykcVar2 = new ykc(2);
                ykcVar2.m = M04;
                ykcVar2.p = M05;
                ykcVar2.k = R.raw.biz_map;
                arrayList19.add(ykcVar2);
                arrayList19.add(ykc.k(bk6Var.d));
                arrayList19.add(ykc.E(null));
                ykc i25 = ykc.i(1, wi6.M0(2131752666, null));
                i25.N(bk6Var.x != null);
                arrayList19.add(i25);
                if (bk6Var.x != null) {
                    arrayList19.add(ykc.k(bk6Var.f));
                }
                arrayList19.add(ykc.E(null));
                if (bk6Var.w != null && (bk6Var.x != null || !TextUtils.isEmpty(bk6Var.y))) {
                    z2 = true;
                }
                bk6Var.G = z2;
                if (z2) {
                    ykc e2 = ykc.e(2, wi6.M0(2131752671, null));
                    e2.s = true;
                    arrayList19.add(e2);
                    arrayList19.add(ykc.E(null));
                }
                bk6Var.Z(true);
                break;
            case 16:
                nn6 nn6Var = (nn6) obj3;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                cp6 cp6Var = nn6Var.R;
                nn6Var.K = false;
                if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
                    nn6Var.n();
                    cp6Var.U1(false, true);
                    nn6Var.postDelayed(new n86(nn6Var, auth_authorization, (byte) 21), 150L);
                    break;
                } else {
                    cp6Var.H1(false, true);
                    if (tL_error6.text.contains("PHONE_NUMBER_INVALID")) {
                        cp6Var.I1(wi6.M0(2131745660, null), wi6.M0(2131748851, "InvalidPhoneNumber"));
                        break;
                    } else if (!tL_error6.text.contains("PHONE_CODE_EMPTY") && !tL_error6.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error6.text.contains("PHONE_CODE_EXPIRED")) {
                            nn6Var.c(true);
                            cp6Var.T1(0, true, null, true);
                            cp6Var.I1(wi6.M0(2131745660, null), wi6.M0(2131751977, "CodeExpired"));
                            break;
                        } else if (tL_error6.text.contains("FIRSTNAME_INVALID")) {
                            cp6Var.I1(wi6.M0(2131745660, null), wi6.M0(2131748854, "InvalidFirstName"));
                            break;
                        } else if (tL_error6.text.contains("LASTNAME_INVALID")) {
                            cp6Var.I1(wi6.M0(2131745660, null), wi6.M0(2131748852, "InvalidLastName"));
                            break;
                        } else {
                            cp6Var.I1(wi6.M0(2131745660, null), tL_error6.text);
                            break;
                        }
                    } else {
                        cp6Var.I1(wi6.M0(2131745660, null), wi6.M0(2131748855, "InvalidCode"));
                        break;
                    }
                }
                break;
            case 17:
                uz6 uz6Var = (uz6) obj3;
                TLRPC.contacts_TopPeers contacts_toppeers = (TLRPC.contacts_TopPeers) obj;
                if (contacts_toppeers instanceof TLRPC.TL_contacts_topPeers) {
                    TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) contacts_toppeers;
                    uz6Var.getMessagesController().m4(tL_contacts_topPeers.users, false);
                    uz6Var.getMessagesController().f4(tL_contacts_topPeers.chats, false);
                    int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    for (int i26 = 0; i26 < tL_contacts_topPeers.categories.size(); i26++) {
                        TLRPC.TL_topPeerCategoryPeers tL_topPeerCategoryPeers = tL_contacts_topPeers.categories.get(i26);
                        TLRPC.TopPeerCategory topPeerCategory = tL_topPeerCategoryPeers.category;
                        boolean z4 = topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsInline;
                        ArrayList<TLRPC.TL_topPeer> arrayList20 = tL_topPeerCategoryPeers.peers;
                        if (z4) {
                            uz6Var.k1 = arrayList20;
                            uz6Var.getUserConfig().F = currentTimeMillis;
                        } else if (topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsApp) {
                            uz6Var.m1 = arrayList20;
                            uz6Var.getUserConfig().H = currentTimeMillis;
                        } else if (topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsGuestChat) {
                            uz6Var.l1 = arrayList20;
                            uz6Var.getUserConfig().G = currentTimeMillis;
                        } else {
                            uz6Var.j1 = arrayList20;
                            long e3 = uz6Var.getUserConfig().e();
                            int i27 = 0;
                            while (true) {
                                if (i27 < uz6Var.j1.size()) {
                                    if (((TLRPC.TL_topPeer) uz6Var.j1.get(i27)).peer.user_id == e3) {
                                        uz6Var.j1.remove(i27);
                                    } else {
                                        i27++;
                                    }
                                }
                            }
                            uz6Var.getUserConfig().E = (int) (System.currentTimeMillis() / 1000);
                        }
                    }
                    uz6Var.getUserConfig().u(false);
                    uz6Var.p();
                    uz6Var.getNotificationCenter().k(84, new Object[0]);
                    uz6Var.getNotificationCenter().k(85, new Object[0]);
                    uz6Var.getNotificationCenter().k(86, new Object[0]);
                    uz6Var.getNotificationCenter().k(87, new Object[0]);
                    uz6Var.getMessagesStorage().a.b(new xo6((Object) uz6Var, (Object) tL_contacts_topPeers, (byte) 14));
                    break;
                } else if (contacts_toppeers instanceof TLRPC.TL_contacts_topPeersDisabled) {
                    uz6Var.getUserConfig().W = false;
                    uz6Var.getUserConfig().s = (int) (System.currentTimeMillis() / 1000);
                    uz6Var.getUserConfig().u(false);
                    uz6Var.I();
                    break;
                }
                break;
            case 18:
                c78 c78Var = (c78) obj3;
                c78Var.A0 = ((Integer) obj).intValue();
                c78Var.B0 = ((Integer) obj2).intValue();
                bm.h3(new hb7(c78Var, b2), 60L);
                break;
            case 19:
                dw2 dw2Var = (dw2) obj3;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                if (((TLRPC.TL_error) obj2) == null && messages_messages != null && (arrayList = messages_messages.messages) != null && !arrayList.isEmpty()) {
                    i4 = messages_messages.messages.get(0).id;
                }
                bm.g3(new fi7(dw2Var, i4, (byte) 1));
                break;
            case 20:
                vp2 vp2Var = (vp2) obj3;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                if (tL_error7 != null) {
                    vp2Var.a(null, tL_error7);
                    break;
                } else {
                    vp2Var.a(new TLRPC.TL_boolTrue(), null);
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
                    Object obj9 = Boolean.TRUE;
                    j81Var.a(obj9, null, 0L, obj9);
                    break;
                } else {
                    zf4.d("getting web settings error ".concat(tL_error8 != null ? tL_error8.code + " " + tL_error8.text : ""));
                    Object obj10 = Boolean.FALSE;
                    if (tL_error8 != null && ((i3 = tL_error8.code) == -2000 || i3 == -2001)) {
                        z = false;
                    }
                    j81Var.a(obj10, null, 0L, Boolean.valueOf(z));
                    break;
                }
            case 22:
                ((ArrayList) obj).add(ykc.k(((ct7) obj3).P1));
                break;
            case 23:
                final yu7 yu7Var = (yu7) obj3;
                final long longValue = ((Long) obj).longValue();
                g16 K = g16.K(yu7Var, (View) obj2);
                K.Z(p0c.Z(bm.M(16.0f), yu7Var.getThemedColor(p0c.X5)));
                K.s = (short) 51;
                K.Y(5);
                K.b(R.drawable.msg_message, wi6.M0(2131747873, null), new Runnable() { // from class: vu7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        long j3 = longValue;
                        yu7 yu7Var2 = yu7Var;
                        switch (b3) {
                            case 0:
                                yu7Var2.i0(j3);
                                break;
                            default:
                                yu7Var2.g0(j3);
                                break;
                        }
                    }
                }, false);
                String M06 = wi6.M0(2131747404, null);
                final byte b3 = true ? (byte) 1 : (byte) 0;
                K.b(R.drawable.msg_viewintopic, M06, new Runnable() { // from class: vu7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        long j3 = longValue;
                        yu7 yu7Var2 = yu7Var;
                        switch (b32) {
                            case 0:
                                yu7Var2.i0(j3);
                                break;
                            default:
                                yu7Var2.g0(j3);
                                break;
                        }
                    }
                }, false);
                K.c0();
                break;
            case 24:
                k28 k28Var = (k28) obj3;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                TextView textView = k28Var.W1;
                k28Var.a2 = null;
                if (wallettransaction2 != null) {
                    long j3 = wallettransaction2.fee;
                    if (j3 > 0) {
                        k28Var.b2 = j3;
                        textView.setText(wi6.a0(null, null, 2131749510, l38.n(j3)));
                        if (!k28Var.g2) {
                            k28Var.g2 = false;
                            bm.r(k28Var.h2);
                            k28Var.Y1.setLoading(false);
                            k28Var.W0();
                            break;
                        }
                    }
                }
                textView.setVisibility(8);
                if (!k28Var.g2) {
                }
                break;
            case 25:
                ((y38) obj3).b0((ArrayList) obj);
                break;
            case 26:
                a48 a48Var = (a48) obj3;
                ArrayList arrayList21 = (ArrayList) obj;
                ArrayList arrayList22 = a48Var.b;
                String M07 = wi6.M0(2131752727, null);
                ykc ykcVar3 = new ykc(9);
                ykcVar3.d = -1;
                ykcVar3.m = M07;
                ykcVar3.N(a48Var.r);
                arrayList21.add(ykcVar3);
                arrayList21.add(ykc.E(null));
                if (a48Var.r) {
                    for (int i28 = 0; i28 < arrayList22.size(); i28++) {
                        if (i28 > 0) {
                            arrayList21.add(ykc.E(null));
                        }
                        x38 x38Var = (x38) arrayList22.get(i28);
                        if (!a48Var.Z()) {
                            int i29 = i28 * 3;
                            arrayList21.add(ykc.f(wi6.M0(2131752726, null), x38.a(x38Var.a), i29));
                            arrayList21.add(ykc.f(wi6.M0(2131752732, null), x38.a(x38Var.b), i29 + 1));
                            ykc e4 = ykc.e(i29 + 2, wi6.M0(2131745913, null));
                            e4.s = true;
                            arrayList21.add(e4);
                        }
                    }
                    if (a48Var.a0()) {
                        arrayList21.add(ykc.E(null));
                        ykc c2 = ykc.c(-2, R.drawable.menu_premium_clock_add, wi6.M0(2131752733, null));
                        c2.r = true;
                        arrayList21.add(c2);
                    }
                    arrayList21.add(ykc.E(wi6.M0(2131752728, null)));
                    break;
                }
                break;
            case 27:
                l78 l78Var = (l78) obj3;
                l78Var.U(l78Var.a0((TLRPC.MessageMedia) obj, (TL_stories.MediaArea) obj2));
                break;
            case 28:
                ((wnb) obj3).R(((Float) obj2).floatValue(), (Bitmap) obj);
                break;
            default:
                ws8 ws8Var = (ws8) obj3;
                t55 t55Var2 = ws8Var.G;
                Bitmap bitmap3 = (Bitmap) obj2;
                ws8Var.s = (Bitmap) obj;
                Paint paint = new Paint(1);
                ws8Var.x = paint;
                Bitmap bitmap4 = ws8Var.s;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap4, tileMode, tileMode);
                ws8Var.w = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                bm.i(colorMatrix, p0c.I.o() ? 0.05f : 0.25f);
                bm.h(colorMatrix, p0c.I.o() ? -0.02f : -0.04f);
                ws8Var.x.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                ws8Var.y = new Matrix();
                t55Var2.b(bitmap3);
                dm0.d(t55Var2, ws8Var.c);
                ws8Var.H.d();
                break;
        }
    }

    public /* synthetic */ ny4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
