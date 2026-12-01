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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ew4 implements ohc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ew4(c cVar, p pVar) {
        this.a = (byte) 5;
        this.b = pVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01b7  */
    @Override // ohc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        vhc vhcVar;
        float f;
        float f2;
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        yj0 yj0Var;
        float f3;
        TL_stars.StarsAmount starsAmount;
        sab sabVar;
        ArrayList<TLRPC.Message> arrayList5;
        int i3;
        byte b = this.a;
        byte b2 = 10;
        byte b3 = 8;
        boolean z = true;
        int i4 = 0;
        r14 = 0;
        r14 = 0;
        r14 = 0;
        int i5 = 0;
        r14 = false;
        boolean z2 = false;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                gw4 gw4Var = (gw4) obj3;
                if (obj != null && gw4Var.k1 == null && (obj instanceof rr6) && (vhcVar = gw4Var.l1) != null) {
                    vhcVar.a((rr6) obj);
                    break;
                }
                break;
            case 1:
                cy4 cy4Var = (cy4) obj3;
                TL_payments.StarGiftActiveAuctions starGiftActiveAuctions = (TL_payments.StarGiftActiveAuctions) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (starGiftActiveAuctions != null && tL_error == null && (starGiftActiveAuctions instanceof TL_payments.TL_starGiftActiveAuctions)) {
                    TL_payments.TL_starGiftActiveAuctions tL_starGiftActiveAuctions = (TL_payments.TL_starGiftActiveAuctions) starGiftActiveAuctions;
                    cy4Var.getMessagesController().j4(tL_starGiftActiveAuctions.users, false);
                    cy4Var.getMessagesController().c4(tL_starGiftActiveAuctions.chats, false);
                    ArrayList<TL_stars.TL_StarGiftActiveAuctionState> arrayList6 = tL_starGiftActiveAuctions.auctions;
                    int size = arrayList6.size();
                    int i6 = 0;
                    while (i6 < size) {
                        TL_stars.TL_StarGiftActiveAuctionState tL_StarGiftActiveAuctionState = arrayList6.get(i6);
                        i6++;
                        TL_stars.TL_StarGiftActiveAuctionState tL_StarGiftActiveAuctionState2 = tL_StarGiftActiveAuctionState;
                        cy4Var.a(tL_StarGiftActiveAuctionState2.gift, tL_StarGiftActiveAuctionState2.state, tL_StarGiftActiveAuctionState2.user_state);
                    }
                    break;
                }
                break;
            case 2:
                pz4 pz4Var = (pz4) obj3;
                ArrayList arrayList7 = (ArrayList) obj;
                ((qec) obj2).G = true;
                if (pz4Var.f2) {
                    float f4 = 8.0f;
                    arrayList7.add(hdc.E(gl.M(8.0f) + a.getCurrentActionBarHeight()));
                    if (TextUtils.isEmpty(pz4Var.g2)) {
                        f = 8.0f;
                        TLRPC.UserFull Y1 = fg7.s1(pz4Var.a).Y1(dgc.h(pz4Var.a).e());
                        if (Y1 == null) {
                            fg7.s1(pz4Var.a).f3(dgc.h(pz4Var.a).f(), 0, true, null);
                        }
                        if (pz4Var.R1 != null) {
                            int size2 = arrayList7.size();
                            if (pz4Var.R1.b) {
                                co2 co2Var = pz4Var.S1;
                                if (co2Var == null) {
                                    co2Var = pz4Var.V0(R.drawable.filled_gift_send, etb.v0(etb.Fi, pz4Var.H0));
                                    pz4Var.S1 = co2Var;
                                }
                                String M0 = ue6.M0(2131750058, null);
                                int i7 = mz4.b;
                                f3 = 56.0f;
                                hdc L = hdc.L(mz4.class);
                                f2 = 12.0f;
                                L.d = -97;
                                L.l = co2Var;
                                L.m = M0;
                                L.n = null;
                                arrayList7.add(L);
                            } else {
                                f3 = 56.0f;
                                f2 = 12.0f;
                            }
                            nz4 nz4Var = pz4Var.R1;
                            if (nz4Var.c) {
                                int i8 = nz4Var.d;
                                String G = i8 > 0 ? ue6.G(i8, "Gift2ExportTONUnlocksIn", new Object[0]) : null;
                                if (fg7.s1(pz4Var.a).l4.v0.f) {
                                    if (pz4Var.T1 == null) {
                                        pz4Var.T1 = pz4Var.V0(R.drawable.filled_wallet_move, etb.v0(etb.Fi, pz4Var.H0));
                                    }
                                    String y = c.D(pz4Var.a).y();
                                    if (G == null && y != null && y.length() >= 20) {
                                        int v0 = etb.v0(etb.r5, pz4Var.H0);
                                        int length = y.length();
                                        int i9 = length - 8;
                                        int i10 = length - 4;
                                        String[] strArr = {y.substring(0, 4), y.substring(4, 8), y.substring(8, 10).concat(y.substring(length - 10, i9)), y.substring(i9, i10), y.substring(i10, length)};
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                        int i11 = 0;
                                        while (i11 < 5) {
                                            int length2 = spannableStringBuilder.length();
                                            spannableStringBuilder.append((CharSequence) strArr[i11]);
                                            spannableStringBuilder.setSpan(new iz4(v0, i11 == 2), length2, spannableStringBuilder.length(), 33);
                                            i11++;
                                        }
                                        G = spannableStringBuilder;
                                    }
                                    co2 co2Var2 = pz4Var.T1;
                                    String M02 = ue6.M0(2131750055, null);
                                    int i12 = mz4.b;
                                    hdc L2 = hdc.L(mz4.class);
                                    L2.d = -98;
                                    L2.l = co2Var2;
                                    L2.m = M02;
                                    L2.n = G;
                                    arrayList7.add(L2);
                                } else {
                                    co2 co2Var3 = pz4Var.U1;
                                    if (co2Var3 == null) {
                                        co2Var3 = pz4Var.V0(R.drawable.fragment, -16777216);
                                        pz4Var.U1 = co2Var3;
                                    }
                                    String M03 = ue6.M0(2131749928, null);
                                    int i13 = mz4.b;
                                    hdc L3 = hdc.L(mz4.class);
                                    L3.d = -99;
                                    L3.l = co2Var3;
                                    L3.m = M03;
                                    L3.n = G;
                                    arrayList7.add(L3);
                                }
                            }
                            i = gl.M(f3) * (arrayList7.size() - size2);
                        } else {
                            f2 = 12.0f;
                            i = 0;
                        }
                        if (!pz4Var.O1 && pz4Var.Q1 == null && pz4Var.R1 == null && Y1 != null && Y1.birthday == null) {
                            hdc c = hdc.c(1, R.drawable.menu_birthday, ue6.M0(2131749339, null));
                            c.r = true;
                            arrayList7.add(c);
                            i += gl.M(50.0f);
                        }
                        if (pz4Var.P1 != null) {
                            arrayList = arrayList7;
                            i = i + pz4Var.U0(arrayList, 2, ue6.M0(2131753696, null), pz4Var.P1.c, null) + pz4Var.U0(arrayList, 3, ue6.M0(2131753689, null), pz4Var.P1.b, null) + pz4Var.U0(arrayList, 4, ue6.M0(2131753690, null), pz4Var.P1.d, null);
                        } else {
                            arrayList = arrayList7;
                        }
                        TLRPC.User f5 = dgc.h(pz4Var.a).f();
                        if (!pz4Var.O1 && pz4Var.Q1 == null && pz4Var.R1 == null && f5 != null) {
                            ArrayList arrayList8 = new ArrayList(1);
                            arrayList8.add(f5);
                            i += pz4Var.U0(arrayList, 5, ue6.M0(2131750050, null), arrayList8, ue6.M0(2131750051, null));
                        }
                        fg7 s1 = fg7.s1(pz4Var.a);
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = pz4Var.a2;
                        int size3 = arrayList10.size();
                        int i14 = 0;
                        while (i14 < size3) {
                            Object obj4 = arrayList10.get(i14);
                            i14++;
                            TLRPC.User X1 = s1.X1(Long.valueOf(((TLRPC.TL_topPeer) obj4).peer.user_id));
                            if (X1 != null && !X1.self && !rgc.z(X1)) {
                                long j = X1.id;
                                yj0 yj0Var2 = pz4Var.P1;
                                if (yj0Var2 == null || !yj0Var2.a(j)) {
                                    arrayList9.add(X1);
                                }
                            }
                        }
                        if (!pz4Var.V1.isEmpty()) {
                            HashSet hashSet = new HashSet();
                            int size4 = arrayList9.size();
                            int i15 = 0;
                            while (i15 < size4) {
                                Object obj5 = arrayList9.get(i15);
                                i15++;
                                hashSet.add(Long.valueOf(((TLRPC.User) obj5).id));
                            }
                            ArrayList arrayList11 = pz4Var.X1;
                            int size5 = arrayList11.size();
                            int i16 = 0;
                            while (i16 < size5) {
                                Object obj6 = arrayList11.get(i16);
                                i16++;
                                hashSet.add(Long.valueOf(((TLRPC.TL_contact) obj6).user_id));
                            }
                            ArrayList arrayList12 = new ArrayList();
                            for (TLRPC.User user : pz4Var.V1.values()) {
                                if (!hashSet.contains(Long.valueOf(user.id))) {
                                    arrayList12.add(user);
                                }
                            }
                            i += pz4Var.U0(arrayList, 7, null, arrayList12, null);
                        }
                        ArrayList arrayList13 = arrayList9;
                        int U0 = i + pz4Var.U0(arrayList, 6, ue6.M0(2131749453, null), arrayList9, null);
                        long e = dgc.h(pz4Var.a).e();
                        int i17 = 0;
                        while (i17 < pz4Var.Z1.size()) {
                            String str = (String) pz4Var.Z1.get(i17);
                            ArrayList arrayList14 = (ArrayList) pz4Var.Y1.get(str);
                            if (arrayList14 == null) {
                                arrayList3 = arrayList13;
                                arrayList4 = arrayList;
                            } else {
                                arrayList13.clear();
                                int size6 = arrayList14.size();
                                int i18 = 0;
                                while (i18 < size6) {
                                    Object obj7 = arrayList14.get(i18);
                                    i18++;
                                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj7;
                                    long j2 = tL_contact.user_id;
                                    if (j2 != e && ((yj0Var = pz4Var.P1) == null || !yj0Var.a(j2))) {
                                        TLRPC.User X12 = s1.X1(Long.valueOf(tL_contact.user_id));
                                        if (X12 != null) {
                                            arrayList13.add(X12);
                                        }
                                    }
                                }
                                arrayList3 = arrayList13;
                                int U02 = pz4Var.U0(arrayList, i17 + 8, str.toUpperCase(), arrayList3, null);
                                arrayList4 = arrayList;
                                U0 += U02;
                            }
                            i17++;
                            arrayList = arrayList4;
                            arrayList13 = arrayList3;
                        }
                        arrayList2 = arrayList;
                        i2 = U0;
                    } else if (pz4Var.b2.isEmpty() && pz4Var.c2.isEmpty()) {
                        if (pz4Var.h2 >= 0) {
                            int d1 = pz4.d1(null, arrayList7);
                            for (int i19 = 0; i19 < 3; i19++) {
                                arrayList7.add(hdc.q(i19, 6));
                            }
                            i2 = gl.M(168.0f) + d1;
                        } else {
                            arrayList7.add(r22.i(ue6.M0(2131745525, null), ue6.M0(2131747888, null)));
                            i2 = gl.M(200.0f);
                        }
                        f = 8.0f;
                        f2 = 12.0f;
                        arrayList2 = arrayList7;
                    } else {
                        int U03 = pz4Var.U0(arrayList7, 1, null, pz4Var.b2, null);
                        boolean isEmpty = pz4Var.b2.isEmpty();
                        ArrayList arrayList15 = pz4Var.c2;
                        int i20 = 0;
                        int i21 = 0;
                        while (i20 < arrayList15.size()) {
                            if (i20 == 0 && isEmpty) {
                                i21 += pz4.d1(null, arrayList7);
                            }
                            TLRPC.Chat chat = (TLRPC.Chat) arrayList15.get(i20);
                            int i22 = jz4.b;
                            hdc L4 = hdc.L(jz4.class);
                            L4.d = 1;
                            L4.y = -chat.id;
                            L4.H = chat;
                            arrayList7.add(L4);
                            i21 += gl.M(56.0f);
                            i20++;
                            f4 = f4;
                            isEmpty = isEmpty;
                        }
                        f = f4;
                        i2 = U03 + i21;
                        f2 = 12.0f;
                        arrayList2 = arrayList7;
                    }
                    arrayList2.add(hdc.D(null));
                    int M = gl.M(f2) + i2;
                    int measuredHeight = pz4Var.j1.getMeasuredHeight();
                    if (measuredHeight <= 0) {
                        measuredHeight = gl.q.y;
                    }
                    arrayList2.add(hdc.E(Math.max(0, gl.M(2.0f) + (((measuredHeight - gl.m) - (gl.M(f) + a.getCurrentActionBarHeight())) - M))));
                    break;
                }
                break;
            case 3:
                ((m05) obj3).T0((ArrayList) obj, (qec) obj2);
                break;
            case 4:
                TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus = (TLRPC.TL_starsRevenueStatus) obj;
                ((ox7) obj3).a(Long.valueOf(Math.max(0L, (tL_starsRevenueStatus == null || (starsAmount = tL_starsRevenueStatus.available_balance) == null || !tL_starsRevenueStatus.withdrawal_enabled) ? 0L : starsAmount.amount)), (TLRPC.TL_error) obj2);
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
                e65 e65Var = (e65) obj3;
                TL_wallet.walletStakingInfo walletstakinginfo = (TL_wallet.walletStakingInfo) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                e65Var.d = -1;
                if (walletstakinginfo != null) {
                    e65Var.l(walletstakinginfo);
                    break;
                } else if (tL_error2 != null) {
                    zd4.d("wallet staking: getStakingInfo " + tL_error2.text);
                    if ("WALLET_STAKING_DISABLED".equals(tL_error2.text) || "WALLET_CREATING".equals(tL_error2.text) || "WALLET_UNAVAILABLE".equals(tL_error2.text)) {
                        e65Var.l(null);
                        break;
                    }
                }
                break;
            case 7:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((z55) obj3).a((tL_error3 == null && (((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue)) ? null : x75.z(tL_error3, "closeSession"));
                break;
            case 8:
                x75 x75Var = (x75) obj3;
                TL_wallet.tonConnectSessions tonconnectsessions = (TL_wallet.tonConnectSessions) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                c cVar = x75Var.b;
                ArrayList arrayList16 = x75Var.d;
                x75Var.e = -1;
                if (tL_error4 != null || tonconnectsessions == null) {
                    x75.z(tL_error4, "getSessions");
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
                ((o85) obj3).a0((ArrayList) obj, (qec) obj2);
                break;
            case 10:
                ((ArrayList) obj).add(hdc.j(-1, ((wg5) obj3).P1));
                break;
            case 11:
                vh5 vh5Var = (vh5) obj3;
                ArrayList arrayList18 = (ArrayList) obj;
                ArrayList arrayList19 = new ArrayList(0);
                vh5Var.c = arrayList19;
                arrayList19.addAll(ci5.a(vh5Var.a).f);
                if (!vh5Var.c.isEmpty()) {
                    for (int i23 = 0; i23 < vh5Var.c.size(); i23++) {
                        String str3 = (String) vh5Var.c.get(i23);
                        if (str3.startsWith("#") || str3.startsWith("$")) {
                            arrayList18.add(hdc.c(i23 + 1, str3.startsWith("$") ? R.drawable.menu_cashtag : R.drawable.menu_hashtag, str3.substring(1)));
                        }
                    }
                    arrayList18.add(hdc.c(0, R.drawable.msg_clear_recent, ue6.M0(2131752046, null)));
                    break;
                }
                break;
            case 12:
                di5 di5Var = (di5) obj3;
                ArrayList arrayList20 = (ArrayList) obj;
                ArrayList arrayList21 = di5Var.R;
                boolean z3 = di5Var.S && (sabVar = di5Var.T) != null && sabVar.i.size() > 0;
                if (z3) {
                    sab sabVar2 = di5Var.T;
                    int i24 = hg7.b;
                    hdc L5 = hdc.L(hg7.class);
                    L5.H = sabVar2;
                    arrayList20.add(L5);
                }
                di5Var.U = z3;
                while (i4 < arrayList21.size()) {
                    int i25 = i4 + 1;
                    z77 z77Var = (z77) arrayList21.get(i4);
                    hdc hdcVar = new hdc(33);
                    hdcVar.d = i25;
                    hdcVar.H = z77Var;
                    arrayList20.add(hdcVar);
                    i4 = i25;
                }
                if (di5Var.V || !di5Var.Y) {
                    arrayList20.add(hdc.q(-2, 1));
                    arrayList20.add(hdc.q(-3, 1));
                    arrayList20.add(hdc.q(-4, 1));
                }
                if (!di5Var.U && z3) {
                    gl.d3(new tb5(di5Var, b2));
                    break;
                }
                break;
            case 13:
                dx5 dx5Var = (dx5) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Bitmap bitmap2 = (Bitmap) obj2;
                hx5 hx5Var = dx5Var.G;
                hx5Var.f.setAlpha(1.0f);
                if (hx5Var.u) {
                    dx5Var.c = bitmap;
                }
                c25 c25Var = hx5Var.n;
                if (c25Var != null) {
                    c25Var.a(bitmap2);
                    fl0.d(hx5Var.n, dx5Var);
                    ViewGroup viewGroup = hx5Var.F;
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
                zf6 zf6Var = (zf6) obj3;
                ArrayList arrayList22 = (ArrayList) obj;
                String M04 = ue6.M0(2131752671, null);
                String M05 = ue6.M0(2131752665, null);
                hdc hdcVar2 = new hdc(2);
                hdcVar2.m = M04;
                hdcVar2.p = M05;
                hdcVar2.k = R.raw.biz_map;
                arrayList22.add(hdcVar2);
                arrayList22.add(hdc.k(zf6Var.d));
                arrayList22.add(hdc.D(null));
                hdc i26 = hdc.i(1, ue6.M0(2131752664, null));
                i26.M(zf6Var.x != null);
                arrayList22.add(i26);
                if (zf6Var.x != null) {
                    arrayList22.add(hdc.k(zf6Var.f));
                }
                arrayList22.add(hdc.D(null));
                if (zf6Var.w != null && (zf6Var.x != null || !TextUtils.isEmpty(zf6Var.y))) {
                    z2 = true;
                }
                zf6Var.G = z2;
                if (z2) {
                    hdc e2 = hdc.e(2, ue6.M0(2131752669, null));
                    e2.s = true;
                    arrayList22.add(e2);
                    arrayList22.add(hdc.D(null));
                }
                zf6Var.Z(true);
                break;
            case 16:
                jj6 jj6Var = (jj6) obj3;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                xk6 xk6Var = jj6Var.Q;
                jj6Var.J = false;
                if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
                    jj6Var.n();
                    xk6Var.K1(false, true);
                    jj6Var.postDelayed(new c96(jj6Var, auth_authorization, (byte) 15), 150L);
                    break;
                } else {
                    xk6Var.y1(false, true);
                    if (tL_error6.text.contains("PHONE_NUMBER_INVALID")) {
                        xk6Var.z1(ue6.M0(2131745788, null), ue6.M0(2131748925, "InvalidPhoneNumber"));
                        break;
                    } else if (!tL_error6.text.contains("PHONE_CODE_EMPTY") && !tL_error6.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error6.text.contains("PHONE_CODE_EXPIRED")) {
                            jj6Var.c(true);
                            xk6Var.J1(0, true, null, true);
                            xk6Var.z1(ue6.M0(2131745788, null), ue6.M0(2131751978, "CodeExpired"));
                            break;
                        } else if (tL_error6.text.contains("FIRSTNAME_INVALID")) {
                            xk6Var.z1(ue6.M0(2131745788, null), ue6.M0(2131748928, "InvalidFirstName"));
                            break;
                        } else if (tL_error6.text.contains("LASTNAME_INVALID")) {
                            xk6Var.z1(ue6.M0(2131745788, null), ue6.M0(2131748926, "InvalidLastName"));
                            break;
                        } else {
                            xk6Var.z1(ue6.M0(2131745788, null), tL_error6.text);
                            break;
                        }
                    } else {
                        xk6Var.z1(ue6.M0(2131745788, null), ue6.M0(2131748929, "InvalidCode"));
                        break;
                    }
                }
                break;
            case 17:
                nv6 nv6Var = (nv6) obj3;
                TLRPC.contacts_TopPeers contacts_toppeers = (TLRPC.contacts_TopPeers) obj;
                if (contacts_toppeers instanceof TLRPC.TL_contacts_topPeers) {
                    TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) contacts_toppeers;
                    nv6Var.getMessagesController().j4(tL_contacts_topPeers.users, false);
                    nv6Var.getMessagesController().c4(tL_contacts_topPeers.chats, false);
                    int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    for (int i27 = 0; i27 < tL_contacts_topPeers.categories.size(); i27++) {
                        TLRPC.TL_topPeerCategoryPeers tL_topPeerCategoryPeers = tL_contacts_topPeers.categories.get(i27);
                        TLRPC.TopPeerCategory topPeerCategory = tL_topPeerCategoryPeers.category;
                        boolean z4 = topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsInline;
                        ArrayList<TLRPC.TL_topPeer> arrayList23 = tL_topPeerCategoryPeers.peers;
                        if (z4) {
                            nv6Var.k1 = arrayList23;
                            nv6Var.getUserConfig().F = currentTimeMillis;
                        } else if (topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsApp) {
                            nv6Var.m1 = arrayList23;
                            nv6Var.getUserConfig().H = currentTimeMillis;
                        } else if (topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsGuestChat) {
                            nv6Var.l1 = arrayList23;
                            nv6Var.getUserConfig().G = currentTimeMillis;
                        } else {
                            nv6Var.j1 = arrayList23;
                            long e3 = nv6Var.getUserConfig().e();
                            int i28 = 0;
                            while (true) {
                                if (i28 < nv6Var.j1.size()) {
                                    if (((TLRPC.TL_topPeer) nv6Var.j1.get(i28)).peer.user_id == e3) {
                                        nv6Var.j1.remove(i28);
                                    } else {
                                        i28++;
                                    }
                                }
                            }
                            nv6Var.getUserConfig().E = (int) (System.currentTimeMillis() / 1000);
                        }
                    }
                    nv6Var.getUserConfig().u(false);
                    nv6Var.o();
                    nv6Var.getNotificationCenter().k(82, new Object[0]);
                    nv6Var.getNotificationCenter().k(83, new Object[0]);
                    nv6Var.getNotificationCenter().k(84, new Object[0]);
                    nv6Var.getNotificationCenter().k(85, new Object[0]);
                    nv6Var.getMessagesStorage().a.c(new sq6(nv6Var, tL_contacts_topPeers, b3));
                    break;
                } else if (contacts_toppeers instanceof TLRPC.TL_contacts_topPeersDisabled) {
                    nv6Var.getUserConfig().W = false;
                    nv6Var.getUserConfig().s = (int) (System.currentTimeMillis() / 1000);
                    nv6Var.getUserConfig().u(false);
                    nv6Var.H();
                    break;
                }
                break;
            case 18:
                d18 d18Var = (d18) obj3;
                d18Var.A0 = ((Integer) obj).intValue();
                d18Var.B0 = ((Integer) obj2).intValue();
                gl.e3(new f96(d18Var, (byte) 27), 60L);
                break;
            case 19:
                su2 su2Var = (su2) obj3;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                if (((TLRPC.TL_error) obj2) == null && messages_messages != null && (arrayList5 = messages_messages.messages) != null && !arrayList5.isEmpty()) {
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
                    zd4.d("getting web settings error ".concat(tL_error8 != null ? tL_error8.code + " " + tL_error8.text : ""));
                    Object obj9 = Boolean.FALSE;
                    if (tL_error8 != null && ((i3 = tL_error8.code) == -2000 || i3 == -2001)) {
                        z = false;
                    }
                    m71Var.a(obj9, null, 0L, Boolean.valueOf(z));
                    break;
                }
                break;
            case 22:
                ((ArrayList) obj).add(hdc.k(((wo7) obj3).P1));
                break;
            case 23:
                uw7 uw7Var = (uw7) obj3;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                TextView textView = uw7Var.W1;
                uw7Var.a2 = null;
                if (wallettransaction2 != null) {
                    long j3 = wallettransaction2.fee;
                    if (j3 > 0) {
                        uw7Var.b2 = j3;
                        textView.setText(ue6.a0(null, null, 2131749569, qx7.l(j3)));
                        if (!uw7Var.g2) {
                            uw7Var.g2 = false;
                            gl.r(uw7Var.h2);
                            uw7Var.Y1.setLoading(false);
                            uw7Var.V0();
                            break;
                        }
                    }
                }
                textView.setVisibility(8);
                if (!uw7Var.g2) {
                }
                break;
            case 24:
                ((dy7) obj3).b0((ArrayList) obj);
                break;
            case 25:
                fy7 fy7Var = (fy7) obj3;
                ArrayList arrayList24 = (ArrayList) obj;
                ArrayList arrayList25 = fy7Var.b;
                String M06 = ue6.M0(2131752725, null);
                hdc hdcVar3 = new hdc(9);
                hdcVar3.d = -1;
                hdcVar3.m = M06;
                hdcVar3.M(fy7Var.r);
                arrayList24.add(hdcVar3);
                arrayList24.add(hdc.D(null));
                if (fy7Var.r) {
                    for (int i29 = 0; i29 < arrayList25.size(); i29++) {
                        if (i29 > 0) {
                            arrayList24.add(hdc.D(null));
                        }
                        cy7 cy7Var = (cy7) arrayList25.get(i29);
                        if (!fy7Var.Z()) {
                            int i30 = i29 * 3;
                            arrayList24.add(hdc.f(ue6.M0(2131752724, null), cy7.a(cy7Var.a), i30));
                            arrayList24.add(hdc.f(ue6.M0(2131752730, null), cy7.a(cy7Var.b), i30 + 1));
                            hdc e4 = hdc.e(i30 + 2, ue6.M0(2131746038, null));
                            e4.s = true;
                            arrayList24.add(e4);
                        }
                    }
                    if (fy7Var.a0()) {
                        arrayList24.add(hdc.D(null));
                        hdc c2 = hdc.c(-2, R.drawable.menu_premium_clock_add, ue6.M0(2131752731, null));
                        c2.r = true;
                        arrayList24.add(c2);
                    }
                    arrayList24.add(hdc.D(ue6.M0(2131752726, null)));
                    break;
                }
                break;
            case 26:
                m18 m18Var = (m18) obj3;
                m18Var.a0(m18Var.g0((TLRPC.MessageMedia) obj, (TL_stories.MediaArea) obj2));
                break;
            case 27:
                ((ugb) obj3).X(((Float) obj2).floatValue(), (Bitmap) obj);
                break;
            case 28:
                an8 an8Var = (an8) obj3;
                c25 c25Var2 = an8Var.G;
                Bitmap bitmap3 = (Bitmap) obj2;
                an8Var.s = (Bitmap) obj;
                Paint paint = new Paint(1);
                an8Var.x = paint;
                Bitmap bitmap4 = an8Var.s;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap4, tileMode, tileMode);
                an8Var.w = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                gl.i(colorMatrix, etb.I.o() ? 0.05f : 0.25f);
                gl.h(colorMatrix, etb.I.o() ? -0.02f : -0.04f);
                an8Var.x.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                an8Var.y = new Matrix();
                c25Var2.a(bitmap3);
                fl0.d(c25Var2, an8Var.c);
                an8Var.H.d();
                break;
            default:
                ArrayList arrayList26 = (ArrayList) obj;
                i6b i6bVar = ((dn8) obj3).P1;
                if (i6bVar != null) {
                    arrayList26.add(hdc.E(gl.M(12.0f)));
                    arrayList26.add(hdc.h(0, 0, i6bVar));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ew4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
