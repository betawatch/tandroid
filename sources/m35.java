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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class m35 implements vwc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m35(c cVar, lfd lfdVar) {
        this.a = (byte) 5;
        this.b = lfdVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0192  */
    @Override // vwc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        cxc cxcVar;
        e85 e85Var;
        int i;
        float f;
        String str;
        int i2;
        float f2;
        String str2;
        int i3;
        TLRPC.User b2;
        TL_stars.StarsAmount starsAmount;
        iob iobVar;
        ArrayList<TLRPC.Message> arrayList;
        int i4;
        byte b = this.a;
        byte b3 = 8;
        boolean z = true;
        z = true;
        final byte b4 = 0;
        r11 = 0;
        r11 = 0;
        r11 = 0;
        int i5 = 0;
        r11 = false;
        boolean z2 = false;
        int i6 = 0;
        int i7 = 0;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                o35 o35Var = (o35) obj3;
                if (obj != null && o35Var.n1 == null && (obj instanceof l17) && (cxcVar = o35Var.o1) != null) {
                    cxcVar.a((l17) obj);
                    break;
                }
                break;
            case 1:
                k55 k55Var = (k55) obj3;
                TL_payments.StarGiftActiveAuctions starGiftActiveAuctions = (TL_payments.StarGiftActiveAuctions) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (starGiftActiveAuctions != null && tL_error == null && (starGiftActiveAuctions instanceof TL_payments.TL_starGiftActiveAuctions)) {
                    TL_payments.TL_starGiftActiveAuctions tL_starGiftActiveAuctions = (TL_payments.TL_starGiftActiveAuctions) starGiftActiveAuctions;
                    k55Var.getMessagesController().p4(tL_starGiftActiveAuctions.users, false);
                    k55Var.getMessagesController().i4(tL_starGiftActiveAuctions.chats, false);
                    ArrayList<TL_stars.TL_StarGiftActiveAuctionState> arrayList2 = tL_starGiftActiveAuctions.auctions;
                    int size = arrayList2.size();
                    while (b4 < size) {
                        TL_stars.TL_StarGiftActiveAuctionState tL_StarGiftActiveAuctionState = arrayList2.get(b4);
                        k55Var.a(tL_StarGiftActiveAuctionState.gift, tL_StarGiftActiveAuctionState.state, tL_StarGiftActiveAuctionState.user_state);
                        b4++;
                    }
                    break;
                }
                break;
            case 2:
                e85 e85Var2 = (e85) obj3;
                ArrayList arrayList3 = (ArrayList) obj;
                ((jtc) obj2).J = true;
                if (e85Var2.i2) {
                    float f3 = 8.0f;
                    arrayList3.add(yrc.F(cn.M(8.0f) + a.getCurrentActionBarHeight()));
                    if (TextUtils.isEmpty(e85Var2.j2)) {
                        e85Var = e85Var2;
                        TLRPC.UserFull c2 = cq7.w1(e85Var.a).c2(yuc.h(e85Var.a).e());
                        if (c2 == null) {
                            cq7.w1(e85Var.a).k3(yuc.h(e85Var.a).f(), 0, true, null);
                        }
                        if (e85Var.U1 != null) {
                            int size2 = arrayList3.size();
                            if (e85Var.U1.b) {
                                qr2 qr2Var = e85Var.V1;
                                if (qr2Var == null) {
                                    qr2Var = e85Var.W0(R.drawable.filled_gift_send, d7c.u0(d7c.xi, e85Var.K0));
                                    e85Var.V1 = qr2Var;
                                }
                                String M0 = uo6.M0(2131749985, null);
                                int i8 = b85.b;
                                yrc M = yrc.M(b85.class);
                                M.d = -97;
                                M.l = qr2Var;
                                M.m = M0;
                                M.n = null;
                                arrayList3.add(M);
                            }
                            c85 c85Var = e85Var.U1;
                            if (c85Var.c) {
                                int i9 = c85Var.d;
                                CharSequence G = i9 > 0 ? uo6.G(i9, "Gift2ExportTONUnlocksIn", new Object[0]) : null;
                                if (cq7.w1(e85Var.a).r4.B0.f) {
                                    if (e85Var.W1 == null) {
                                        e85Var.W1 = e85Var.W0(R.drawable.filled_wallet_move, d7c.u0(d7c.xi, e85Var.K0));
                                    }
                                    String A = c.F(e85Var.a).A();
                                    if (G == null && A != null && A.length() >= 20) {
                                        G = e85.X0(d7c.u0(d7c.l5, e85Var.K0), A);
                                    }
                                    qr2 qr2Var2 = e85Var.W1;
                                    String M02 = uo6.M0(2131749982, null);
                                    int i10 = b85.b;
                                    yrc M2 = yrc.M(b85.class);
                                    M2.d = -98;
                                    M2.l = qr2Var2;
                                    M2.m = M02;
                                    M2.n = G;
                                    arrayList3.add(M2);
                                } else {
                                    qr2 qr2Var3 = e85Var.X1;
                                    if (qr2Var3 == null) {
                                        qr2Var3 = e85Var.W0(R.drawable.fragment, -16777216);
                                        e85Var.X1 = qr2Var3;
                                    }
                                    String M03 = uo6.M0(2131749856, null);
                                    int i11 = b85.b;
                                    yrc M3 = yrc.M(b85.class);
                                    M3.d = -99;
                                    M3.l = qr2Var3;
                                    M3.m = M03;
                                    M3.n = G;
                                    arrayList3.add(M3);
                                }
                            }
                            i = cn.M(56.0f) * (arrayList3.size() - size2);
                        } else {
                            i = 0;
                        }
                        if (!e85Var.R1 && e85Var.T1 == null && e85Var.U1 == null && c2 != null && c2.birthday == null) {
                            yrc c = yrc.c(1, R.drawable.menu_birthday, uo6.M0(2131749235, null));
                            c.r = true;
                            arrayList3.add(c);
                            i += cn.M(50.0f);
                        }
                        int i12 = i;
                        if (e85Var.S1 != null) {
                            i12 = i12 + e85Var.V0(arrayList3, 2, uo6.M0(2131753665, null), e85Var.S1.c, null) + e85Var.V0(arrayList3, 3, uo6.M0(2131753658, null), e85Var.S1.b, null) + e85Var.V0(arrayList3, 4, uo6.M0(2131753659, null), e85Var.S1.d, null);
                        }
                        TLRPC.User f4 = yuc.h(e85Var.a).f();
                        if (!e85Var.R1 && e85Var.T1 == null && e85Var.U1 == null && f4 != null) {
                            ArrayList arrayList4 = new ArrayList(1);
                            arrayList4.add(f4);
                            i12 += e85Var.V0(arrayList3, 5, uo6.M0(2131749977, null), arrayList4, uo6.M0(2131749978, null));
                        }
                        cq7 w1 = cq7.w1(e85Var.a);
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = e85Var.d2;
                        int size3 = arrayList6.size();
                        int i13 = 0;
                        while (i13 < size3) {
                            Object obj4 = arrayList6.get(i13);
                            i13++;
                            TLRPC.User b22 = w1.b2(Long.valueOf(((TLRPC.TL_topPeer) obj4).peer.user_id));
                            if (b22 != null && !b22.self && !lvc.z(b22)) {
                                long j = b22.id;
                                im0 im0Var = e85Var.S1;
                                if (im0Var == null || !im0Var.a(j)) {
                                    arrayList5.add(b22);
                                }
                            }
                        }
                        if (!e85Var.Y1.isEmpty()) {
                            HashSet hashSet = new HashSet();
                            int size4 = arrayList5.size();
                            int i14 = 0;
                            while (i14 < size4) {
                                Object obj5 = arrayList5.get(i14);
                                i14++;
                                hashSet.add(Long.valueOf(((TLRPC.User) obj5).id));
                            }
                            ArrayList arrayList7 = e85Var.a2;
                            int size5 = arrayList7.size();
                            int i15 = 0;
                            while (i15 < size5) {
                                Object obj6 = arrayList7.get(i15);
                                i15++;
                                hashSet.add(Long.valueOf(((TLRPC.TL_contact) obj6).user_id));
                            }
                            ArrayList arrayList8 = new ArrayList();
                            for (TLRPC.User user : e85Var.Y1.values()) {
                                if (!hashSet.contains(Long.valueOf(user.id))) {
                                    arrayList8.add(user);
                                }
                            }
                            i12 += e85Var.V0(arrayList3, 7, null, arrayList8, null);
                        }
                        int V0 = i12 + e85Var.V0(arrayList3, 6, uo6.M0(2131749361, null), arrayList5, null);
                        long e = yuc.h(e85Var.a).e();
                        int i16 = 0;
                        while (i16 < e85Var.c2.size()) {
                            String str3 = (String) e85Var.c2.get(i16);
                            ArrayList arrayList9 = (ArrayList) e85Var.b2.get(str3);
                            if (arrayList9 == null) {
                                f2 = f3;
                                str2 = r9;
                                i3 = i16;
                            } else {
                                arrayList5.clear();
                                int size6 = arrayList9.size();
                                int i17 = 0;
                                while (i17 < size6) {
                                    Object obj7 = arrayList9.get(i17);
                                    i17++;
                                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj7;
                                    String str4 = r9;
                                    int i18 = i16;
                                    long j2 = tL_contact.user_id;
                                    if (j2 != e) {
                                        float f5 = f3;
                                        im0 im0Var2 = e85Var.S1;
                                        if ((im0Var2 == null || !im0Var2.a(j2)) && (b2 = w1.b2(Long.valueOf(tL_contact.user_id))) != null) {
                                            arrayList5.add(b2);
                                        }
                                        i16 = i18;
                                        f3 = f5;
                                    } else {
                                        i16 = i18;
                                    }
                                    r9 = str4;
                                }
                                f2 = f3;
                                str2 = r9;
                                i3 = i16;
                                V0 += e85Var.V0(arrayList3, i3 + 8, str3.toUpperCase(), arrayList5, null);
                            }
                            i16 = i3 + 1;
                            f3 = f2;
                            r9 = str2;
                        }
                        f = f3;
                        str = r9;
                        i2 = V0;
                    } else {
                        if (e85Var2.e2.isEmpty() && e85Var2.f2.isEmpty()) {
                            if (e85Var2.k2 >= 0) {
                                int f1 = e85.f1(null, arrayList3);
                                for (int i19 = 0; i19 < 3; i19++) {
                                    arrayList3.add(yrc.q(i19, 6));
                                }
                                i2 = cn.M(168.0f) + f1;
                            } else {
                                arrayList3.add(g52.i(uo6.M0(2131745369, null), uo6.M0(2131747736, null)));
                                i2 = cn.M(200.0f);
                            }
                            e85Var = e85Var2;
                        } else {
                            e85Var = e85Var2;
                            int V02 = e85Var.V0(arrayList3, 1, null, e85Var2.e2, null);
                            boolean isEmpty = e85Var.e2.isEmpty();
                            ArrayList arrayList10 = e85Var.f2;
                            int i20 = 0;
                            for (int i21 = 0; i21 < arrayList10.size(); i21++) {
                                if (i21 == 0 && isEmpty) {
                                    i20 += e85.f1(null, arrayList3);
                                }
                                TLRPC.Chat chat = (TLRPC.Chat) arrayList10.get(i21);
                                int i22 = y75.b;
                                yrc M4 = yrc.M(y75.class);
                                M4.d = 1;
                                M4.y = -chat.id;
                                M4.H = chat;
                                arrayList3.add(M4);
                                i20 += cn.M(56.0f);
                            }
                            i2 = V02 + i20;
                        }
                        f = 8.0f;
                        str = null;
                    }
                    arrayList3.add(yrc.E(str));
                    int M5 = cn.M(12.0f) + i2;
                    int measuredHeight = e85Var.m1.getMeasuredHeight();
                    if (measuredHeight <= 0) {
                        measuredHeight = cn.q.y;
                    }
                    arrayList3.add(yrc.F(Math.max(0, cn.M(2.0f) + (((measuredHeight - cn.m) - (cn.M(f) + a.getCurrentActionBarHeight())) - M5))));
                    break;
                }
                break;
            case 3:
                ((b95) obj3).U0((ArrayList) obj, (jtc) obj2);
                break;
            case 4:
                TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus = (TLRPC.TL_starsRevenueStatus) obj;
                ((r88) obj3).a(Long.valueOf(Math.max(0L, (tL_starsRevenueStatus == null || (starsAmount = tL_starsRevenueStatus.available_balance) == null || !tL_starsRevenueStatus.withdrawal_enabled) ? 0L : starsAmount.amount)), (TLRPC.TL_error) obj2);
                break;
            case 5:
                lfd lfdVar = (lfd) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str5 = (String) obj2;
                if (wallettransaction == null) {
                    c.o("emulate disable backup, no transaction: ".concat(str5 != null ? str5 : "NULL_ERROR"));
                    if (str5 == null) {
                        str5 = "NULL_ERROR";
                    }
                    lfdVar.a(null, str5);
                    break;
                } else {
                    lfdVar.a(Long.valueOf(wallettransaction.fee), null);
                    break;
                }
            case 6:
                hf5 hf5Var = (hf5) obj3;
                TL_wallet.walletStakingInfo walletstakinginfo = (TL_wallet.walletStakingInfo) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                ArrayList arrayList11 = hf5Var.q;
                hf5Var.e = -1;
                hf5Var.d = walletstakinginfo == null ? SystemClock.elapsedRealtime() : 0L;
                if (walletstakinginfo != null) {
                    hf5Var.o(walletstakinginfo);
                } else if (tL_error2 != null) {
                    rk4.d("wallet staking: getStakingInfo " + tL_error2.text);
                    if ("WALLET_STAKING_DISABLED".equals(tL_error2.text) || "WALLET_CREATING".equals(tL_error2.text) || "WALLET_UNAVAILABLE".equals(tL_error2.text)) {
                        hf5Var.o(null);
                    }
                }
                ArrayList arrayList12 = new ArrayList(arrayList11);
                arrayList11.clear();
                int size7 = arrayList12.size();
                while (i7 < size7) {
                    Object obj8 = arrayList12.get(i7);
                    i7++;
                    ((Runnable) obj8).run();
                }
                break;
            case 7:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((fe5) obj3).a((tL_error3 == null && (((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue)) ? null : bh5.z(tL_error3, "closeSession"));
                break;
            case 8:
                bh5 bh5Var = (bh5) obj3;
                TL_wallet.tonConnectSessions tonconnectsessions = (TL_wallet.tonConnectSessions) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                c cVar = bh5Var.b;
                ArrayList arrayList13 = bh5Var.d;
                bh5Var.e = -1;
                if (tL_error4 != null || tonconnectsessions == null) {
                    bh5.z(tL_error4, "getSessions");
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
                ((th5) obj3).h0((ArrayList) obj, (jtc) obj2);
                break;
            case 10:
                ((ArrayList) obj).add(yrc.j(-1, ((eq5) obj3).S1));
                break;
            case 11:
                dr5 dr5Var = (dr5) obj3;
                ArrayList arrayList15 = (ArrayList) obj;
                ArrayList arrayList16 = new ArrayList(0);
                dr5Var.c = arrayList16;
                arrayList16.addAll(kr5.a(dr5Var.a).f);
                if (!dr5Var.c.isEmpty()) {
                    for (int i23 = 0; i23 < dr5Var.c.size(); i23++) {
                        String str6 = (String) dr5Var.c.get(i23);
                        if (str6.startsWith("#") || str6.startsWith("$")) {
                            arrayList15.add(yrc.c(i23 + 1, str6.startsWith("$") ? R.drawable.menu_cashtag : R.drawable.menu_hashtag, str6.substring(1)));
                        }
                    }
                    arrayList15.add(yrc.c(0, R.drawable.msg_clear_recent, uo6.M0(2131752012, null)));
                    break;
                }
                break;
            case 12:
                lr5 lr5Var = (lr5) obj3;
                ArrayList arrayList17 = (ArrayList) obj;
                ArrayList arrayList18 = lr5Var.U;
                boolean z3 = lr5Var.V && (iobVar = lr5Var.W) != null && iobVar.i.size() > 0;
                if (z3) {
                    iob iobVar2 = lr5Var.W;
                    int i24 = eq7.b;
                    yrc M6 = yrc.M(eq7.class);
                    M6.H = iobVar2;
                    arrayList17.add(M6);
                }
                lr5Var.X = z3;
                while (i6 < arrayList18.size()) {
                    int i25 = i6 + 1;
                    qh7 qh7Var = (qh7) arrayList18.get(i6);
                    yrc yrcVar = new yrc(33);
                    yrcVar.d = i25;
                    yrcVar.H = qh7Var;
                    arrayList17.add(yrcVar);
                    i6 = i25;
                }
                if (lr5Var.Y || !lr5Var.b0) {
                    arrayList17.add(yrc.q(-2, 1));
                    arrayList17.add(yrc.q(-3, 1));
                    arrayList17.add(yrc.q(-4, 1));
                }
                if (!lr5Var.X && z3) {
                    cn.g3(new w85(lr5Var, (byte) 21));
                    break;
                }
                break;
            case 13:
                z66 z66Var = (z66) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Bitmap bitmap2 = (Bitmap) obj2;
                d76 d76Var = z66Var.O;
                d76Var.f.setAlpha(1.0f);
                if (d76Var.u) {
                    z66Var.d = bitmap;
                }
                eb5 eb5Var = d76Var.n;
                if (eb5Var != null) {
                    eb5Var.b(bitmap2);
                    un0.d(d76Var.n, z66Var);
                    ViewGroup viewGroup = d76Var.H;
                    if (viewGroup != null) {
                        viewGroup.invalidate();
                        break;
                    }
                }
                break;
            case 14:
                ij6 ij6Var = (ij6) obj3;
                TL_aicompose.Tones tones = (TL_aicompose.Tones) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                ij6Var.c();
                if (tones instanceof TL_aicompose.TL_tones) {
                    TL_aicompose.TL_tones tL_tones = (TL_aicompose.TL_tones) tones;
                    cq7.w1(ij6Var.b).p4(tL_tones.users, false);
                    e T = LaunchActivity.T();
                    if (T != null && !tL_tones.tones.isEmpty()) {
                        new e0(T.getContext(), tL_tones.tones.get(0), T.getResourceProvider()).show();
                        break;
                    }
                } else if (tL_error5 != null) {
                    if ("AICOMPOSE_TONE_SLUG_INVALID".equalsIgnoreCase(tL_error5.text)) {
                        yw2.v(null, 2131754971, ij6.d(), R.raw.error, 36);
                        break;
                    } else {
                        ij6.d().g0(tL_error5, false);
                        break;
                    }
                }
                break;
            case 15:
                aq6 aq6Var = (aq6) obj3;
                ArrayList arrayList19 = (ArrayList) obj;
                String M04 = uo6.M0(2131752641, null);
                String M05 = uo6.M0(2131752635, null);
                yrc yrcVar2 = new yrc(2);
                yrcVar2.m = M04;
                yrcVar2.p = M05;
                yrcVar2.k = R.raw.biz_map;
                arrayList19.add(yrcVar2);
                arrayList19.add(yrc.k(aq6Var.d));
                arrayList19.add(yrc.E(null));
                yrc i26 = yrc.i(1, uo6.M0(2131752634, null));
                i26.N(aq6Var.x != null);
                arrayList19.add(i26);
                if (aq6Var.x != null) {
                    arrayList19.add(yrc.k(aq6Var.f));
                }
                arrayList19.add(yrc.E(null));
                if (aq6Var.w != null && (aq6Var.x != null || !TextUtils.isEmpty(aq6Var.y))) {
                    z2 = true;
                }
                aq6Var.J = z2;
                if (z2) {
                    yrc e2 = yrc.e(2, uo6.M0(2131752639, null));
                    e2.s = true;
                    arrayList19.add(e2);
                    arrayList19.add(yrc.E(null));
                }
                aq6Var.g0(true);
                break;
            case 16:
                nt6 nt6Var = (nt6) obj3;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                bv6 bv6Var = nt6Var.U;
                nt6Var.N = false;
                if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
                    nt6Var.n();
                    bv6Var.b2(false, true);
                    nt6Var.postDelayed(new mc6(nt6Var, auth_authorization, (byte) 29), 150L);
                    break;
                } else {
                    bv6Var.O1(false, true);
                    if (tL_error6.text.contains("PHONE_NUMBER_INVALID")) {
                        bv6Var.P1(uo6.M0(2131745632, null), uo6.M0(2131748821, "InvalidPhoneNumber"));
                        break;
                    } else if (!tL_error6.text.contains("PHONE_CODE_EMPTY") && !tL_error6.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error6.text.contains("PHONE_CODE_EXPIRED")) {
                            nt6Var.c(true);
                            bv6Var.a2(0, true, null, true);
                            bv6Var.P1(uo6.M0(2131745632, null), uo6.M0(2131751944, "CodeExpired"));
                            break;
                        } else if (tL_error6.text.contains("FIRSTNAME_INVALID")) {
                            bv6Var.P1(uo6.M0(2131745632, null), uo6.M0(2131748824, "InvalidFirstName"));
                            break;
                        } else if (tL_error6.text.contains("LASTNAME_INVALID")) {
                            bv6Var.P1(uo6.M0(2131745632, null), uo6.M0(2131748822, "InvalidLastName"));
                            break;
                        } else {
                            bv6Var.P1(uo6.M0(2131745632, null), tL_error6.text);
                            break;
                        }
                    } else {
                        bv6Var.P1(uo6.M0(2131745632, null), uo6.M0(2131748825, "InvalidCode"));
                        break;
                    }
                }
                break;
            case 17:
                i57 i57Var = (i57) obj3;
                TLRPC.contacts_TopPeers contacts_toppeers = (TLRPC.contacts_TopPeers) obj;
                if (contacts_toppeers instanceof TLRPC.TL_contacts_topPeers) {
                    TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) contacts_toppeers;
                    i57Var.getMessagesController().p4(tL_contacts_topPeers.users, false);
                    i57Var.getMessagesController().i4(tL_contacts_topPeers.chats, false);
                    int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    for (int i27 = 0; i27 < tL_contacts_topPeers.categories.size(); i27++) {
                        TLRPC.TL_topPeerCategoryPeers tL_topPeerCategoryPeers = tL_contacts_topPeers.categories.get(i27);
                        TLRPC.TopPeerCategory topPeerCategory = tL_topPeerCategoryPeers.category;
                        boolean z4 = topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsInline;
                        ArrayList<TLRPC.TL_topPeer> arrayList20 = tL_topPeerCategoryPeers.peers;
                        if (z4) {
                            i57Var.n1 = arrayList20;
                            i57Var.getUserConfig().I = currentTimeMillis;
                        } else if (topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsApp) {
                            i57Var.p1 = arrayList20;
                            i57Var.getUserConfig().K = currentTimeMillis;
                        } else if (topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsGuestChat) {
                            i57Var.o1 = arrayList20;
                            i57Var.getUserConfig().J = currentTimeMillis;
                        } else {
                            i57Var.m1 = arrayList20;
                            long e3 = i57Var.getUserConfig().e();
                            int i28 = 0;
                            while (true) {
                                if (i28 < i57Var.m1.size()) {
                                    if (((TLRPC.TL_topPeer) i57Var.m1.get(i28)).peer.user_id == e3) {
                                        i57Var.m1.remove(i28);
                                    } else {
                                        i28++;
                                    }
                                }
                            }
                            i57Var.getUserConfig().H = (int) (System.currentTimeMillis() / 1000);
                        }
                    }
                    i57Var.getUserConfig().u(false);
                    i57Var.p();
                    i57Var.getNotificationCenter().k(84, new Object[0]);
                    i57Var.getNotificationCenter().k(85, new Object[0]);
                    i57Var.getNotificationCenter().k(86, new Object[0]);
                    i57Var.getNotificationCenter().k(87, new Object[0]);
                    i57Var.getMessagesStorage().a.b(new ht6((Object) i57Var, (Object) tL_contacts_topPeers, (byte) 22));
                    break;
                } else if (contacts_toppeers instanceof TLRPC.TL_contacts_topPeersDisabled) {
                    i57Var.getUserConfig().Z = false;
                    i57Var.getUserConfig().s = (int) (System.currentTimeMillis() / 1000);
                    i57Var.getUserConfig().u(false);
                    i57Var.I();
                    break;
                }
                break;
            case 18:
                pc8 pc8Var = (pc8) obj3;
                pc8Var.D0 = ((Integer) obj).intValue();
                pc8Var.E0 = ((Integer) obj2).intValue();
                cn.h3(new r17(pc8Var, b3), 60L);
                break;
            case 19:
                my2 my2Var = (my2) obj3;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                if (((TLRPC.TL_error) obj2) == null && messages_messages != null && (arrayList = messages_messages.messages) != null && !arrayList.isEmpty()) {
                    i5 = messages_messages.messages.get(0).id;
                }
                cn.g3(new tn7(my2Var, i5, (byte) 1));
                break;
            case 20:
                cs2 cs2Var = (cs2) obj3;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                if (tL_error7 != null) {
                    cs2Var.a(null, tL_error7);
                    break;
                } else {
                    cs2Var.a(new TLRPC.TL_boolTrue(), null);
                    break;
                }
            case 21:
                ca1 ca1Var = (ca1) obj3;
                TL_account.WebBrowserSettings webBrowserSettings = (TL_account.WebBrowserSettings) obj;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj2;
                if (webBrowserSettings instanceof TL_account.TL_webBrowserSettings) {
                    TL_account.TL_webBrowserSettings tL_webBrowserSettings = (TL_account.TL_webBrowserSettings) webBrowserSettings;
                    ca1Var.a(Boolean.FALSE, tL_webBrowserSettings, Long.valueOf(tL_webBrowserSettings.hash), Boolean.TRUE);
                    break;
                } else if (webBrowserSettings instanceof TL_account.TL_webBrowserSettingsNotModified) {
                    Boolean bool = Boolean.TRUE;
                    ca1Var.a(bool, null, 0L, bool);
                    break;
                } else {
                    rk4.d("getting web settings error ".concat(tL_error8 != null ? tL_error8.code + " " + tL_error8.text : ""));
                    Boolean bool2 = Boolean.FALSE;
                    if (tL_error8 != null && ((i4 = tL_error8.code) == -2000 || i4 == -2001)) {
                        z = false;
                    }
                    ca1Var.a(bool2, null, 0L, Boolean.valueOf(z));
                    break;
                }
            case 22:
                ((ArrayList) obj).add(yrc.k(((az7) obj3).S1));
                break;
            case 23:
                final u08 u08Var = (u08) obj3;
                final long longValue = ((Long) obj).longValue();
                d76 K = d76.K(u08Var, (View) obj2);
                K.Z(d7c.Z(cn.M(16.0f), u08Var.getThemedColor(d7c.X5)));
                K.s = (short) 51;
                K.Y(5);
                K.b(R.drawable.msg_message, uo6.M0(2131747845, null), new Runnable() { // from class: r08
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b4;
                        long j3 = longValue;
                        u08 u08Var2 = u08Var;
                        switch (b5) {
                            case 0:
                                u08Var2.p0(j3);
                                break;
                            default:
                                u08Var2.n0(j3);
                                break;
                        }
                    }
                }, false);
                String M06 = uo6.M0(2131747376, null);
                final byte b5 = true ? (byte) 1 : (byte) 0;
                K.b(R.drawable.msg_viewintopic, M06, new Runnable() { // from class: r08
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b52 = b5;
                        long j3 = longValue;
                        u08 u08Var2 = u08Var;
                        switch (b52) {
                            case 0:
                                u08Var2.p0(j3);
                                break;
                            default:
                                u08Var2.n0(j3);
                                break;
                        }
                    }
                }, false);
                K.c0();
                break;
            case 24:
                a88 a88Var = (a88) obj3;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                TextView textView = a88Var.Z1;
                a88Var.d2 = null;
                if (wallettransaction2 != null) {
                    long j3 = wallettransaction2.fee;
                    if (j3 > 0) {
                        a88Var.e2 = j3;
                        textView.setText(uo6.a0(null, null, 2131749480, b98.n(j3)));
                        if (!a88Var.j2) {
                            a88Var.j2 = false;
                            cn.r(a88Var.k2);
                            a88Var.b2.setLoading(false);
                            a88Var.W0();
                            break;
                        }
                    }
                }
                textView.setVisibility(8);
                if (!a88Var.j2) {
                }
                break;
            case 25:
                ((o98) obj3).i0((ArrayList) obj);
                break;
            case 26:
                q98 q98Var = (q98) obj3;
                ArrayList arrayList21 = (ArrayList) obj;
                ArrayList arrayList22 = q98Var.b;
                String M07 = uo6.M0(2131752695, null);
                yrc yrcVar3 = new yrc(9);
                yrcVar3.d = -1;
                yrcVar3.m = M07;
                yrcVar3.N(q98Var.r);
                arrayList21.add(yrcVar3);
                arrayList21.add(yrc.E(null));
                if (q98Var.r) {
                    for (int i29 = 0; i29 < arrayList22.size(); i29++) {
                        if (i29 > 0) {
                            arrayList21.add(yrc.E(null));
                        }
                        n98 n98Var = (n98) arrayList22.get(i29);
                        if (!q98Var.g0()) {
                            int i30 = i29 * 3;
                            arrayList21.add(yrc.f(uo6.M0(2131752694, null), n98.a(n98Var.a), i30));
                            arrayList21.add(yrc.f(uo6.M0(2131752700, null), n98.a(n98Var.b), i30 + 1));
                            yrc e4 = yrc.e(i30 + 2, uo6.M0(2131745885, null));
                            e4.s = true;
                            arrayList21.add(e4);
                        }
                    }
                    if (q98Var.h0()) {
                        arrayList21.add(yrc.E(null));
                        yrc c3 = yrc.c(-2, R.drawable.menu_premium_clock_add, uo6.M0(2131752701, null));
                        c3.r = true;
                        arrayList21.add(c3);
                    }
                    arrayList21.add(yrc.E(uo6.M0(2131752696, null)));
                    break;
                }
                break;
            case 27:
                xc8 xc8Var = (xc8) obj3;
                xc8Var.U(xc8Var.a0((TLRPC.MessageMedia) obj, (TL_stories.MediaArea) obj2));
                break;
            case 28:
                ((tub) obj3).R(((Float) obj2).floatValue(), (Bitmap) obj);
                break;
            default:
                ky8 ky8Var = (ky8) obj3;
                eb5 eb5Var2 = ky8Var.J;
                Bitmap bitmap3 = (Bitmap) obj2;
                ky8Var.s = (Bitmap) obj;
                Paint paint = new Paint(1);
                ky8Var.x = paint;
                Bitmap bitmap4 = ky8Var.s;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap4, tileMode, tileMode);
                ky8Var.w = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                cn.i(colorMatrix, d7c.I.o() ? 0.05f : 0.25f);
                cn.h(colorMatrix, d7c.I.o() ? -0.02f : -0.04f);
                ky8Var.x.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                ky8Var.y = new Matrix();
                eb5Var2.b(bitmap3);
                un0.d(eb5Var2, ky8Var.c);
                ky8Var.K.d();
                break;
        }
    }

    public /* synthetic */ m35(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
