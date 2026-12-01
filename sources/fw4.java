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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fw4 implements lhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fw4(c cVar, p pVar) {
        this.a = (byte) 5;
        this.b = pVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01b5  */
    @Override // lhc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        shc shcVar;
        float f;
        float f2;
        int i;
        int i2;
        String str;
        ArrayList arrayList;
        TLRPC.User X1;
        TL_stars.StarsAmount starsAmount;
        rab rabVar;
        ArrayList<TLRPC.Message> arrayList2;
        int i3;
        byte b = this.a;
        byte b2 = 8;
        boolean z = true;
        int i4 = 0;
        r13 = 0;
        r13 = 0;
        r13 = 0;
        int i5 = 0;
        r13 = false;
        boolean z2 = false;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                hw4 hw4Var = (hw4) obj3;
                if (obj != null && hw4Var.k1 == null && (obj instanceof sr6) && (shcVar = hw4Var.l1) != null) {
                    shcVar.a((sr6) obj);
                    break;
                }
                break;
            case 1:
                dy4 dy4Var = (dy4) obj3;
                TL_payments.StarGiftActiveAuctions starGiftActiveAuctions = (TL_payments.StarGiftActiveAuctions) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (starGiftActiveAuctions != null && tL_error == null && (starGiftActiveAuctions instanceof TL_payments.TL_starGiftActiveAuctions)) {
                    TL_payments.TL_starGiftActiveAuctions tL_starGiftActiveAuctions = (TL_payments.TL_starGiftActiveAuctions) starGiftActiveAuctions;
                    dy4Var.getMessagesController().j4(tL_starGiftActiveAuctions.users, false);
                    dy4Var.getMessagesController().c4(tL_starGiftActiveAuctions.chats, false);
                    ArrayList<TL_stars.TL_StarGiftActiveAuctionState> arrayList3 = tL_starGiftActiveAuctions.auctions;
                    int size = arrayList3.size();
                    int i6 = 0;
                    while (i6 < size) {
                        TL_stars.TL_StarGiftActiveAuctionState tL_StarGiftActiveAuctionState = arrayList3.get(i6);
                        i6++;
                        TL_stars.TL_StarGiftActiveAuctionState tL_StarGiftActiveAuctionState2 = tL_StarGiftActiveAuctionState;
                        dy4Var.a(tL_StarGiftActiveAuctionState2.gift, tL_StarGiftActiveAuctionState2.state, tL_StarGiftActiveAuctionState2.user_state);
                    }
                    break;
                }
                break;
            case 2:
                qz4 qz4Var = (qz4) obj3;
                ArrayList arrayList4 = (ArrayList) obj;
                ((oec) obj2).G = true;
                if (qz4Var.f2) {
                    float f3 = 8.0f;
                    arrayList4.add(fdc.E(gl.M(8.0f) + a.getCurrentActionBarHeight()));
                    if (TextUtils.isEmpty(qz4Var.g2)) {
                        f = 8.0f;
                        TLRPC.UserFull Y1 = fg7.s1(qz4Var.a).Y1(bgc.h(qz4Var.a).e());
                        if (Y1 == null) {
                            fg7.s1(qz4Var.a).f3(bgc.h(qz4Var.a).f(), 0, true, null);
                        }
                        if (qz4Var.R1 != null) {
                            int size2 = arrayList4.size();
                            if (qz4Var.R1.b) {
                                co2 co2Var = qz4Var.S1;
                                if (co2Var == null) {
                                    co2Var = qz4Var.V0(R.drawable.filled_gift_send, ctb.v0(ctb.Fi, qz4Var.H0));
                                    qz4Var.S1 = co2Var;
                                }
                                String M0 = ve6.M0(2131750058, null);
                                int i7 = nz4.b;
                                fdc L = fdc.L(nz4.class);
                                L.d = -97;
                                L.l = co2Var;
                                L.m = M0;
                                L.n = null;
                                arrayList4.add(L);
                            }
                            oz4 oz4Var = qz4Var.R1;
                            if (oz4Var.c) {
                                int i8 = oz4Var.d;
                                String G = i8 > 0 ? ve6.G(i8, "Gift2ExportTONUnlocksIn", new Object[0]) : null;
                                if (fg7.s1(qz4Var.a).l4.v0.f) {
                                    if (qz4Var.T1 == null) {
                                        qz4Var.T1 = qz4Var.V0(R.drawable.filled_wallet_move, ctb.v0(ctb.Fi, qz4Var.H0));
                                    }
                                    String y = c.D(qz4Var.a).y();
                                    if (G != null || y == null || y.length() < 20) {
                                        f2 = 12.0f;
                                    } else {
                                        int v0 = ctb.v0(ctb.r5, qz4Var.H0);
                                        int length = y.length();
                                        f2 = 12.0f;
                                        int i9 = length - 8;
                                        int i10 = length - 4;
                                        String[] strArr = {y.substring(0, 4), y.substring(4, 8), y.substring(8, 10).concat(y.substring(length - 10, i9)), y.substring(i9, i10), y.substring(i10, length)};
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                        int i11 = 0;
                                        while (i11 < 5) {
                                            int length2 = spannableStringBuilder.length();
                                            spannableStringBuilder.append((CharSequence) strArr[i11]);
                                            spannableStringBuilder.setSpan(new jz4(v0, i11 == 2), length2, spannableStringBuilder.length(), 33);
                                            i11++;
                                        }
                                        G = spannableStringBuilder;
                                    }
                                    co2 co2Var2 = qz4Var.T1;
                                    String M02 = ve6.M0(2131750055, null);
                                    int i12 = nz4.b;
                                    fdc L2 = fdc.L(nz4.class);
                                    L2.d = -98;
                                    L2.l = co2Var2;
                                    L2.m = M02;
                                    L2.n = G;
                                    arrayList4.add(L2);
                                } else {
                                    f2 = 12.0f;
                                    co2 co2Var3 = qz4Var.U1;
                                    if (co2Var3 == null) {
                                        co2Var3 = qz4Var.V0(R.drawable.fragment, -16777216);
                                        qz4Var.U1 = co2Var3;
                                    }
                                    String M03 = ve6.M0(2131749928, null);
                                    int i13 = nz4.b;
                                    fdc L3 = fdc.L(nz4.class);
                                    L3.d = -99;
                                    L3.l = co2Var3;
                                    L3.m = M03;
                                    L3.n = G;
                                    arrayList4.add(L3);
                                }
                            } else {
                                f2 = 12.0f;
                            }
                            i = gl.M(56.0f) * (arrayList4.size() - size2);
                        } else {
                            f2 = 12.0f;
                            i = 0;
                        }
                        if (!qz4Var.O1 && qz4Var.Q1 == null && qz4Var.R1 == null && Y1 != null && Y1.birthday == null) {
                            fdc c = fdc.c(1, R.drawable.menu_birthday, ve6.M0(2131749339, null));
                            c.r = true;
                            arrayList4.add(c);
                            i += gl.M(50.0f);
                        }
                        if (qz4Var.P1 != null) {
                            i = i + qz4Var.U0(arrayList4, 2, ve6.M0(2131753696, null), qz4Var.P1.c, null) + qz4Var.U0(arrayList4, 3, ve6.M0(2131753689, null), qz4Var.P1.b, null) + qz4Var.U0(arrayList4, 4, ve6.M0(2131753690, null), qz4Var.P1.d, null);
                        }
                        TLRPC.User f4 = bgc.h(qz4Var.a).f();
                        if (!qz4Var.O1 && qz4Var.Q1 == null && qz4Var.R1 == null && f4 != null) {
                            ArrayList arrayList5 = new ArrayList(1);
                            arrayList5.add(f4);
                            i += qz4Var.U0(arrayList4, 5, ve6.M0(2131750050, null), arrayList5, ve6.M0(2131750051, null));
                        }
                        fg7 s1 = fg7.s1(qz4Var.a);
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = qz4Var.a2;
                        int size3 = arrayList7.size();
                        int i14 = 0;
                        while (i14 < size3) {
                            Object obj4 = arrayList7.get(i14);
                            i14++;
                            TLRPC.User X12 = s1.X1(Long.valueOf(((TLRPC.TL_topPeer) obj4).peer.user_id));
                            if (X12 != null && !X12.self && !ogc.z(X12)) {
                                long j = X12.id;
                                yj0 yj0Var = qz4Var.P1;
                                if (yj0Var == null || !yj0Var.a(j)) {
                                    arrayList6.add(X12);
                                }
                            }
                        }
                        if (!qz4Var.V1.isEmpty()) {
                            HashSet hashSet = new HashSet();
                            int size4 = arrayList6.size();
                            int i15 = 0;
                            while (i15 < size4) {
                                Object obj5 = arrayList6.get(i15);
                                i15++;
                                hashSet.add(Long.valueOf(((TLRPC.User) obj5).id));
                            }
                            ArrayList arrayList8 = qz4Var.X1;
                            int size5 = arrayList8.size();
                            int i16 = 0;
                            while (i16 < size5) {
                                Object obj6 = arrayList8.get(i16);
                                i16++;
                                hashSet.add(Long.valueOf(((TLRPC.TL_contact) obj6).user_id));
                            }
                            ArrayList arrayList9 = new ArrayList();
                            for (TLRPC.User user : qz4Var.V1.values()) {
                                if (!hashSet.contains(Long.valueOf(user.id))) {
                                    arrayList9.add(user);
                                }
                            }
                            i += qz4Var.U0(arrayList4, 7, null, arrayList9, null);
                        }
                        ArrayList arrayList10 = arrayList6;
                        int U0 = i + qz4Var.U0(arrayList4, 6, ve6.M0(2131749453, null), arrayList6, null);
                        long e = bgc.h(qz4Var.a).e();
                        i2 = U0;
                        int i17 = 0;
                        while (i17 < qz4Var.Z1.size()) {
                            String str2 = (String) qz4Var.Z1.get(i17);
                            ArrayList arrayList11 = (ArrayList) qz4Var.Y1.get(str2);
                            if (arrayList11 == null) {
                                arrayList = arrayList10;
                                str = r11;
                            } else {
                                arrayList10.clear();
                                int size6 = arrayList11.size();
                                int i18 = 0;
                                while (i18 < size6) {
                                    Object obj7 = arrayList11.get(i18);
                                    i18++;
                                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj7;
                                    long j2 = tL_contact.user_id;
                                    if (j2 != e) {
                                        String str3 = r11;
                                        yj0 yj0Var2 = qz4Var.P1;
                                        if ((yj0Var2 == null || !yj0Var2.a(j2)) && (X1 = s1.X1(Long.valueOf(tL_contact.user_id))) != null) {
                                            arrayList10.add(X1);
                                        }
                                        r11 = str3;
                                    }
                                }
                                str = r11;
                                arrayList = arrayList10;
                                i2 += qz4Var.U0(arrayList4, i17 + 8, str2.toUpperCase(), arrayList, null);
                            }
                            i17++;
                            arrayList10 = arrayList;
                            r11 = str;
                        }
                    } else {
                        if (qz4Var.b2.isEmpty() && qz4Var.c2.isEmpty()) {
                            if (qz4Var.h2 >= 0) {
                                int d1 = qz4.d1(null, arrayList4);
                                for (int i19 = 0; i19 < 3; i19++) {
                                    arrayList4.add(fdc.q(i19, 6));
                                }
                                i2 = gl.M(168.0f) + d1;
                            } else {
                                arrayList4.add(r22.i(ve6.M0(2131745527, null), ve6.M0(2131747890, null)));
                                i2 = gl.M(200.0f);
                            }
                            f = 8.0f;
                        } else {
                            int U02 = qz4Var.U0(arrayList4, 1, null, qz4Var.b2, null);
                            boolean isEmpty = qz4Var.b2.isEmpty();
                            ArrayList arrayList12 = qz4Var.c2;
                            int i20 = 0;
                            int i21 = 0;
                            while (i20 < arrayList12.size()) {
                                if (i20 == 0 && isEmpty) {
                                    i21 += qz4.d1(null, arrayList4);
                                }
                                TLRPC.Chat chat = (TLRPC.Chat) arrayList12.get(i20);
                                int i22 = kz4.b;
                                fdc L4 = fdc.L(kz4.class);
                                L4.d = 1;
                                L4.y = -chat.id;
                                L4.H = chat;
                                arrayList4.add(L4);
                                i21 += gl.M(56.0f);
                                i20++;
                                f3 = f3;
                            }
                            f = f3;
                            i2 = U02 + i21;
                        }
                        f2 = 12.0f;
                    }
                    arrayList4.add(fdc.D(r11));
                    int M = gl.M(f2) + i2;
                    int measuredHeight = qz4Var.j1.getMeasuredHeight();
                    if (measuredHeight <= 0) {
                        measuredHeight = gl.q.y;
                    }
                    arrayList4.add(fdc.E(Math.max(0, gl.M(2.0f) + (((measuredHeight - gl.m) - (gl.M(f) + a.getCurrentActionBarHeight())) - M))));
                    break;
                }
                break;
            case 3:
                ((n05) obj3).T0((ArrayList) obj, (oec) obj2);
                break;
            case 4:
                TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus = (TLRPC.TL_starsRevenueStatus) obj;
                ((nx7) obj3).a(Long.valueOf(Math.max(0L, (tL_starsRevenueStatus == null || (starsAmount = tL_starsRevenueStatus.available_balance) == null || !tL_starsRevenueStatus.withdrawal_enabled) ? 0L : starsAmount.amount)), (TLRPC.TL_error) obj2);
                break;
            case 5:
                p pVar = (p) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str4 = (String) obj2;
                if (wallettransaction == null) {
                    c.m("emulate disable backup, no transaction: ".concat(str4 != null ? str4 : "NULL_ERROR"));
                    if (str4 == null) {
                        str4 = "NULL_ERROR";
                    }
                    pVar.a(null, str4);
                    break;
                } else {
                    pVar.a(Long.valueOf(wallettransaction.fee), null);
                    break;
                }
            case 6:
                f65 f65Var = (f65) obj3;
                TL_wallet.walletStakingInfo walletstakinginfo = (TL_wallet.walletStakingInfo) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                f65Var.d = -1;
                if (walletstakinginfo != null) {
                    f65Var.l(walletstakinginfo);
                    break;
                } else if (tL_error2 != null) {
                    ae4.d("wallet staking: getStakingInfo " + tL_error2.text);
                    if ("WALLET_STAKING_DISABLED".equals(tL_error2.text) || "WALLET_CREATING".equals(tL_error2.text) || "WALLET_UNAVAILABLE".equals(tL_error2.text)) {
                        f65Var.l(null);
                        break;
                    }
                }
                break;
            case 7:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((a65) obj3).a((tL_error3 == null && (((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue)) ? null : y75.z(tL_error3, "closeSession"));
                break;
            case 8:
                y75 y75Var = (y75) obj3;
                TL_wallet.tonConnectSessions tonconnectsessions = (TL_wallet.tonConnectSessions) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                c cVar = y75Var.b;
                ArrayList arrayList13 = y75Var.d;
                y75Var.e = -1;
                if (tL_error4 != null || tonconnectsessions == null) {
                    y75.z(tL_error4, "getSessions");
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
                ((p85) obj3).Z((ArrayList) obj, (oec) obj2);
                break;
            case 10:
                ((ArrayList) obj).add(fdc.j(-1, ((xg5) obj3).P1));
                break;
            case 11:
                wh5 wh5Var = (wh5) obj3;
                ArrayList arrayList15 = (ArrayList) obj;
                ArrayList arrayList16 = new ArrayList(0);
                wh5Var.c = arrayList16;
                arrayList16.addAll(di5.a(wh5Var.a).f);
                if (!wh5Var.c.isEmpty()) {
                    for (int i23 = 0; i23 < wh5Var.c.size(); i23++) {
                        String str5 = (String) wh5Var.c.get(i23);
                        if (str5.startsWith("#") || str5.startsWith("$")) {
                            arrayList15.add(fdc.c(i23 + 1, str5.startsWith("$") ? R.drawable.menu_cashtag : R.drawable.menu_hashtag, str5.substring(1)));
                        }
                    }
                    arrayList15.add(fdc.c(0, R.drawable.msg_clear_recent, ve6.M0(2131752046, null)));
                    break;
                }
                break;
            case 12:
                ei5 ei5Var = (ei5) obj3;
                ArrayList arrayList17 = (ArrayList) obj;
                ArrayList arrayList18 = ei5Var.R;
                boolean z3 = ei5Var.S && (rabVar = ei5Var.T) != null && rabVar.i.size() > 0;
                if (z3) {
                    rab rabVar2 = ei5Var.T;
                    int i24 = ig7.b;
                    fdc L5 = fdc.L(ig7.class);
                    L5.H = rabVar2;
                    arrayList17.add(L5);
                }
                ei5Var.U = z3;
                while (i4 < arrayList18.size()) {
                    int i25 = i4 + 1;
                    a87 a87Var = (a87) arrayList18.get(i4);
                    fdc fdcVar = new fdc(33);
                    fdcVar.d = i25;
                    fdcVar.H = a87Var;
                    arrayList17.add(fdcVar);
                    i4 = i25;
                }
                if (ei5Var.V || !ei5Var.Y) {
                    arrayList17.add(fdc.q(-2, 1));
                    arrayList17.add(fdc.q(-3, 1));
                    arrayList17.add(fdc.q(-4, 1));
                }
                if (!ei5Var.U && z3) {
                    gl.d3(new kc5(ei5Var, b2));
                    break;
                }
                break;
            case 13:
                ex5 ex5Var = (ex5) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Bitmap bitmap2 = (Bitmap) obj2;
                ix5 ix5Var = ex5Var.G;
                ix5Var.f.setAlpha(1.0f);
                if (ix5Var.u) {
                    ex5Var.c = bitmap;
                }
                d25 d25Var = ix5Var.n;
                if (d25Var != null) {
                    d25Var.a(bitmap2);
                    fl0.d(ix5Var.n, ex5Var);
                    ViewGroup viewGroup = ix5Var.F;
                    if (viewGroup != null) {
                        viewGroup.invalidate();
                        break;
                    }
                }
                break;
            case 14:
                i96 i96Var = (i96) obj3;
                TL_aicompose.Tones tones = (TL_aicompose.Tones) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                i96Var.c();
                if (tones instanceof TL_aicompose.TL_tones) {
                    TL_aicompose.TL_tones tL_tones = (TL_aicompose.TL_tones) tones;
                    fg7.s1(i96Var.b).j4(tL_tones.users, false);
                    e S = LaunchActivity.S();
                    if (S != null && !tL_tones.tones.isEmpty()) {
                        new f0(S.getContext(), tL_tones.tones.get(0), S.getResourceProvider()).show();
                        break;
                    }
                } else if (tL_error5 != null) {
                    if ("AICOMPOSE_TONE_SLUG_INVALID".equalsIgnoreCase(tL_error5.text)) {
                        et2.u(null, 2131754971, i96.d(), R.raw.error, 36);
                        break;
                    } else {
                        i96.d().g0(tL_error5, false);
                        break;
                    }
                }
                break;
            case 15:
                ag6 ag6Var = (ag6) obj3;
                ArrayList arrayList19 = (ArrayList) obj;
                String M04 = ve6.M0(2131752671, null);
                String M05 = ve6.M0(2131752665, null);
                fdc fdcVar2 = new fdc(2);
                fdcVar2.m = M04;
                fdcVar2.p = M05;
                fdcVar2.k = R.raw.biz_map;
                arrayList19.add(fdcVar2);
                arrayList19.add(fdc.k(ag6Var.d));
                arrayList19.add(fdc.D(null));
                fdc i26 = fdc.i(1, ve6.M0(2131752664, null));
                i26.M(ag6Var.x != null);
                arrayList19.add(i26);
                if (ag6Var.x != null) {
                    arrayList19.add(fdc.k(ag6Var.f));
                }
                arrayList19.add(fdc.D(null));
                if (ag6Var.w != null && (ag6Var.x != null || !TextUtils.isEmpty(ag6Var.y))) {
                    z2 = true;
                }
                ag6Var.G = z2;
                if (z2) {
                    fdc e2 = fdc.e(2, ve6.M0(2131752669, null));
                    e2.s = true;
                    arrayList19.add(e2);
                    arrayList19.add(fdc.D(null));
                }
                ag6Var.Y(true);
                break;
            case 16:
                kj6 kj6Var = (kj6) obj3;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                yk6 yk6Var = kj6Var.Q;
                kj6Var.J = false;
                if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
                    kj6Var.n();
                    yk6Var.J1(false, true);
                    kj6Var.postDelayed(new d96(kj6Var, auth_authorization, (byte) 15), 150L);
                    break;
                } else {
                    yk6Var.x1(false, true);
                    if (tL_error6.text.contains("PHONE_NUMBER_INVALID")) {
                        yk6Var.y1(ve6.M0(2131745790, null), ve6.M0(2131748925, "InvalidPhoneNumber"));
                        break;
                    } else if (!tL_error6.text.contains("PHONE_CODE_EMPTY") && !tL_error6.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error6.text.contains("PHONE_CODE_EXPIRED")) {
                            kj6Var.c(true);
                            yk6Var.I1(0, true, null, true);
                            yk6Var.y1(ve6.M0(2131745790, null), ve6.M0(2131751978, "CodeExpired"));
                            break;
                        } else if (tL_error6.text.contains("FIRSTNAME_INVALID")) {
                            yk6Var.y1(ve6.M0(2131745790, null), ve6.M0(2131748928, "InvalidFirstName"));
                            break;
                        } else if (tL_error6.text.contains("LASTNAME_INVALID")) {
                            yk6Var.y1(ve6.M0(2131745790, null), ve6.M0(2131748926, "InvalidLastName"));
                            break;
                        } else {
                            yk6Var.y1(ve6.M0(2131745790, null), tL_error6.text);
                            break;
                        }
                    } else {
                        yk6Var.y1(ve6.M0(2131745790, null), ve6.M0(2131748929, "InvalidCode"));
                        break;
                    }
                }
                break;
            case 17:
                ov6 ov6Var = (ov6) obj3;
                TLRPC.contacts_TopPeers contacts_toppeers = (TLRPC.contacts_TopPeers) obj;
                if (contacts_toppeers instanceof TLRPC.TL_contacts_topPeers) {
                    TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) contacts_toppeers;
                    ov6Var.getMessagesController().j4(tL_contacts_topPeers.users, false);
                    ov6Var.getMessagesController().c4(tL_contacts_topPeers.chats, false);
                    int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    for (int i27 = 0; i27 < tL_contacts_topPeers.categories.size(); i27++) {
                        TLRPC.TL_topPeerCategoryPeers tL_topPeerCategoryPeers = tL_contacts_topPeers.categories.get(i27);
                        TLRPC.TopPeerCategory topPeerCategory = tL_topPeerCategoryPeers.category;
                        boolean z4 = topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsInline;
                        ArrayList<TLRPC.TL_topPeer> arrayList20 = tL_topPeerCategoryPeers.peers;
                        if (z4) {
                            ov6Var.k1 = arrayList20;
                            ov6Var.getUserConfig().F = currentTimeMillis;
                        } else if (topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsApp) {
                            ov6Var.m1 = arrayList20;
                            ov6Var.getUserConfig().H = currentTimeMillis;
                        } else if (topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsGuestChat) {
                            ov6Var.l1 = arrayList20;
                            ov6Var.getUserConfig().G = currentTimeMillis;
                        } else {
                            ov6Var.j1 = arrayList20;
                            long e3 = ov6Var.getUserConfig().e();
                            int i28 = 0;
                            while (true) {
                                if (i28 < ov6Var.j1.size()) {
                                    if (((TLRPC.TL_topPeer) ov6Var.j1.get(i28)).peer.user_id == e3) {
                                        ov6Var.j1.remove(i28);
                                    } else {
                                        i28++;
                                    }
                                }
                            }
                            ov6Var.getUserConfig().E = (int) (System.currentTimeMillis() / 1000);
                        }
                    }
                    ov6Var.getUserConfig().u(false);
                    ov6Var.o();
                    ov6Var.getNotificationCenter().k(82, new Object[0]);
                    ov6Var.getNotificationCenter().k(83, new Object[0]);
                    ov6Var.getNotificationCenter().k(84, new Object[0]);
                    ov6Var.getNotificationCenter().k(85, new Object[0]);
                    ov6Var.getMessagesStorage().a.c(new tq6(ov6Var, tL_contacts_topPeers, b2));
                    break;
                } else if (contacts_toppeers instanceof TLRPC.TL_contacts_topPeersDisabled) {
                    ov6Var.getUserConfig().W = false;
                    ov6Var.getUserConfig().s = (int) (System.currentTimeMillis() / 1000);
                    ov6Var.getUserConfig().u(false);
                    ov6Var.H();
                    break;
                }
                break;
            case 18:
                c18 c18Var = (c18) obj3;
                c18Var.A0 = ((Integer) obj).intValue();
                c18Var.B0 = ((Integer) obj2).intValue();
                gl.e3(new ac6(c18Var, (byte) 25), 60L);
                break;
            case 19:
                su2 su2Var = (su2) obj3;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                if (((TLRPC.TL_error) obj2) == null && messages_messages != null && (arrayList2 = messages_messages.messages) != null && !arrayList2.isEmpty()) {
                    i5 = messages_messages.messages.get(0).id;
                }
                gl.d3(new ud7(su2Var, i5, (byte) 1));
                break;
            case 20:
                oo2 oo2Var = (oo2) obj3;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                if (tL_error7 != null) {
                    oo2Var.a(null, tL_error7);
                    break;
                } else {
                    oo2Var.a(new TLRPC.TL_boolTrue(), null);
                    break;
                }
            case 21:
                m71 m71Var = (m71) obj3;
                TL_account.WebBrowserSettings webBrowserSettings = (TL_account.WebBrowserSettings) obj;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj2;
                if (webBrowserSettings instanceof TL_account.TL_webBrowserSettings) {
                    TL_account.TL_webBrowserSettings tL_webBrowserSettings = (TL_account.TL_webBrowserSettings) webBrowserSettings;
                    m71Var.a(Boolean.FALSE, tL_webBrowserSettings, Long.valueOf(tL_webBrowserSettings.hash), Boolean.TRUE);
                    break;
                } else if (webBrowserSettings instanceof TL_account.TL_webBrowserSettingsNotModified) {
                    Object obj8 = Boolean.TRUE;
                    m71Var.a(obj8, null, 0L, obj8);
                    break;
                } else {
                    ae4.d("getting web settings error ".concat(tL_error8 != null ? tL_error8.code + " " + tL_error8.text : ""));
                    Object obj9 = Boolean.FALSE;
                    if (tL_error8 != null && ((i3 = tL_error8.code) == -2000 || i3 == -2001)) {
                        z = false;
                    }
                    m71Var.a(obj9, null, 0L, Boolean.valueOf(z));
                    break;
                }
                break;
            case 22:
                ((ArrayList) obj).add(fdc.k(((wo7) obj3).P1));
                break;
            case 23:
                tw7 tw7Var = (tw7) obj3;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                TextView textView = tw7Var.W1;
                tw7Var.a2 = null;
                if (wallettransaction2 != null) {
                    long j3 = wallettransaction2.fee;
                    if (j3 > 0) {
                        tw7Var.b2 = j3;
                        textView.setText(ve6.a0(null, null, 2131749569, px7.l(j3)));
                        if (!tw7Var.g2) {
                            tw7Var.g2 = false;
                            gl.r(tw7Var.h2);
                            tw7Var.Y1.setLoading(false);
                            tw7Var.V0();
                            break;
                        }
                    }
                }
                textView.setVisibility(8);
                if (!tw7Var.g2) {
                }
                break;
            case 24:
                ((cy7) obj3).a0((ArrayList) obj);
                break;
            case 25:
                ey7 ey7Var = (ey7) obj3;
                ArrayList arrayList21 = (ArrayList) obj;
                ArrayList arrayList22 = ey7Var.b;
                String M06 = ve6.M0(2131752725, null);
                fdc fdcVar3 = new fdc(9);
                fdcVar3.d = -1;
                fdcVar3.m = M06;
                fdcVar3.M(ey7Var.r);
                arrayList21.add(fdcVar3);
                arrayList21.add(fdc.D(null));
                if (ey7Var.r) {
                    for (int i29 = 0; i29 < arrayList22.size(); i29++) {
                        if (i29 > 0) {
                            arrayList21.add(fdc.D(null));
                        }
                        by7 by7Var = (by7) arrayList22.get(i29);
                        if (!ey7Var.Y()) {
                            int i30 = i29 * 3;
                            arrayList21.add(fdc.f(ve6.M0(2131752724, null), by7.a(by7Var.a), i30));
                            arrayList21.add(fdc.f(ve6.M0(2131752730, null), by7.a(by7Var.b), i30 + 1));
                            fdc e4 = fdc.e(i30 + 2, ve6.M0(2131746040, null));
                            e4.s = true;
                            arrayList21.add(e4);
                        }
                    }
                    if (ey7Var.Z()) {
                        arrayList21.add(fdc.D(null));
                        fdc c2 = fdc.c(-2, R.drawable.menu_premium_clock_add, ve6.M0(2131752731, null));
                        c2.r = true;
                        arrayList21.add(c2);
                    }
                    arrayList21.add(fdc.D(ve6.M0(2131752726, null)));
                    break;
                }
                break;
            case 26:
                l18 l18Var = (l18) obj3;
                l18Var.a0(l18Var.g0((TLRPC.MessageMedia) obj, (TL_stories.MediaArea) obj2));
                break;
            case 27:
                ((tgb) obj3).X(((Float) obj2).floatValue(), (Bitmap) obj);
                break;
            case 28:
                zm8 zm8Var = (zm8) obj3;
                d25 d25Var2 = zm8Var.G;
                Bitmap bitmap3 = (Bitmap) obj2;
                zm8Var.s = (Bitmap) obj;
                Paint paint = new Paint(1);
                zm8Var.x = paint;
                Bitmap bitmap4 = zm8Var.s;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap4, tileMode, tileMode);
                zm8Var.w = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                gl.i(colorMatrix, ctb.I.o() ? 0.05f : 0.25f);
                gl.h(colorMatrix, ctb.I.o() ? -0.02f : -0.04f);
                zm8Var.x.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                zm8Var.y = new Matrix();
                d25Var2.a(bitmap3);
                fl0.d(d25Var2, zm8Var.c);
                zm8Var.H.d();
                break;
            default:
                ArrayList arrayList23 = (ArrayList) obj;
                h6b h6bVar = ((cn8) obj3).P1;
                if (h6bVar != null) {
                    arrayList23.add(fdc.E(gl.M(12.0f)));
                    arrayList23.add(fdc.h(0, 0, h6bVar));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ fw4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
