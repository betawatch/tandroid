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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iv4 implements ggc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ iv4(c cVar, p pVar) {
        this.a = (byte) 5;
        this.b = pVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01b5  */
    @Override // ggc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        ngc ngcVar;
        float f;
        float f2;
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        nj0 nj0Var;
        float f3;
        TL_stars.StarsAmount starsAmount;
        n9b n9bVar;
        ArrayList<TLRPC.Message> arrayList5;
        int i3;
        byte b = this.a;
        byte b2 = 9;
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
                kv4 kv4Var = (kv4) obj3;
                if (obj != null && kv4Var.o1 == null && (obj instanceof uq6) && (ngcVar = kv4Var.p1) != null) {
                    ngcVar.a((uq6) obj);
                    break;
                }
                break;
            case 1:
                gx4 gx4Var = (gx4) obj3;
                TL_payments.StarGiftActiveAuctions starGiftActiveAuctions = (TL_payments.StarGiftActiveAuctions) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (starGiftActiveAuctions != null && tL_error == null && (starGiftActiveAuctions instanceof TL_payments.TL_starGiftActiveAuctions)) {
                    TL_payments.TL_starGiftActiveAuctions tL_starGiftActiveAuctions = (TL_payments.TL_starGiftActiveAuctions) starGiftActiveAuctions;
                    gx4Var.getMessagesController().j4(tL_starGiftActiveAuctions.users, false);
                    gx4Var.getMessagesController().c4(tL_starGiftActiveAuctions.chats, false);
                    ArrayList<TL_stars.TL_StarGiftActiveAuctionState> arrayList6 = tL_starGiftActiveAuctions.auctions;
                    int size = arrayList6.size();
                    int i6 = 0;
                    while (i6 < size) {
                        TL_stars.TL_StarGiftActiveAuctionState tL_StarGiftActiveAuctionState = arrayList6.get(i6);
                        i6++;
                        TL_stars.TL_StarGiftActiveAuctionState tL_StarGiftActiveAuctionState2 = tL_StarGiftActiveAuctionState;
                        gx4Var.a(tL_StarGiftActiveAuctionState2.gift, tL_StarGiftActiveAuctionState2.state, tL_StarGiftActiveAuctionState2.user_state);
                    }
                    break;
                }
                break;
            case 2:
                ty4 ty4Var = (ty4) obj3;
                ArrayList arrayList7 = (ArrayList) obj;
                ((jdc) obj2).G = true;
                if (ty4Var.j2) {
                    float f4 = 8.0f;
                    arrayList7.add(acc.D(hl.M(8.0f) + a.getCurrentActionBarHeight()));
                    if (TextUtils.isEmpty(ty4Var.k2)) {
                        f = 8.0f;
                        TLRPC.UserFull Y1 = ef7.s1(ty4Var.a).Y1(wec.h(ty4Var.a).e());
                        if (Y1 == null) {
                            ef7.s1(ty4Var.a).f3(wec.h(ty4Var.a).f(), 0, true, null);
                        }
                        if (ty4Var.V1 != null) {
                            int size2 = arrayList7.size();
                            if (ty4Var.V1.b) {
                                jn2 jn2Var = ty4Var.W1;
                                if (jn2Var == null) {
                                    jn2Var = ty4Var.b1(R.drawable.filled_gift_send, xrb.v0(xrb.Fi, ty4Var.J0));
                                    ty4Var.W1 = jn2Var;
                                }
                                String M0 = xd6.M0(2131750058, null);
                                int i7 = qy4.b;
                                acc K = acc.K(qy4.class);
                                f3 = 56.0f;
                                K.d = -97;
                                K.l = jn2Var;
                                K.m = M0;
                                K.n = null;
                                arrayList7.add(K);
                            } else {
                                f3 = 56.0f;
                            }
                            ry4 ry4Var = ty4Var.V1;
                            if (ry4Var.c) {
                                int i8 = ry4Var.d;
                                String G = i8 > 0 ? xd6.G(i8, "Gift2ExportTONUnlocksIn", new Object[0]) : null;
                                if (ef7.s1(ty4Var.a).l4.v0.f) {
                                    if (ty4Var.X1 == null) {
                                        ty4Var.X1 = ty4Var.b1(R.drawable.filled_wallet_move, xrb.v0(xrb.Fi, ty4Var.J0));
                                    }
                                    String y = c.D(ty4Var.a).y();
                                    if (G != null || y == null || y.length() < 20) {
                                        f2 = 12.0f;
                                    } else {
                                        int v0 = xrb.v0(xrb.r5, ty4Var.J0);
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
                                            spannableStringBuilder.setSpan(new my4(v0, i11 == 2), length2, spannableStringBuilder.length(), 33);
                                            i11++;
                                        }
                                        G = spannableStringBuilder;
                                    }
                                    jn2 jn2Var2 = ty4Var.X1;
                                    String M02 = xd6.M0(2131750055, null);
                                    int i12 = qy4.b;
                                    acc K2 = acc.K(qy4.class);
                                    K2.d = -98;
                                    K2.l = jn2Var2;
                                    K2.m = M02;
                                    K2.n = G;
                                    arrayList7.add(K2);
                                } else {
                                    f2 = 12.0f;
                                    jn2 jn2Var3 = ty4Var.Y1;
                                    if (jn2Var3 == null) {
                                        jn2Var3 = ty4Var.b1(R.drawable.fragment, -16777216);
                                        ty4Var.Y1 = jn2Var3;
                                    }
                                    String M03 = xd6.M0(2131749928, null);
                                    int i13 = qy4.b;
                                    acc K3 = acc.K(qy4.class);
                                    K3.d = -99;
                                    K3.l = jn2Var3;
                                    K3.m = M03;
                                    K3.n = G;
                                    arrayList7.add(K3);
                                }
                            } else {
                                f2 = 12.0f;
                            }
                            i = hl.M(f3) * (arrayList7.size() - size2);
                        } else {
                            f2 = 12.0f;
                            i = 0;
                        }
                        if (!ty4Var.S1 && ty4Var.U1 == null && ty4Var.V1 == null && Y1 != null && Y1.birthday == null) {
                            acc c = acc.c(1, R.drawable.menu_birthday, xd6.M0(2131749339, null));
                            c.r = true;
                            arrayList7.add(c);
                            i += hl.M(50.0f);
                        }
                        if (ty4Var.T1 != null) {
                            arrayList = arrayList7;
                            i = i + ty4Var.a1(arrayList, 2, xd6.M0(2131753696, null), ty4Var.T1.c, null) + ty4Var.a1(arrayList, 3, xd6.M0(2131753689, null), ty4Var.T1.b, null) + ty4Var.a1(arrayList, 4, xd6.M0(2131753690, null), ty4Var.T1.d, null);
                        } else {
                            arrayList = arrayList7;
                        }
                        TLRPC.User f5 = wec.h(ty4Var.a).f();
                        if (!ty4Var.S1 && ty4Var.U1 == null && ty4Var.V1 == null && f5 != null) {
                            ArrayList arrayList8 = new ArrayList(1);
                            arrayList8.add(f5);
                            i += ty4Var.a1(arrayList, 5, xd6.M0(2131750050, null), arrayList8, xd6.M0(2131750051, null));
                        }
                        ef7 s1 = ef7.s1(ty4Var.a);
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = ty4Var.e2;
                        int size3 = arrayList10.size();
                        int i14 = 0;
                        while (i14 < size3) {
                            Object obj4 = arrayList10.get(i14);
                            i14++;
                            TLRPC.User X1 = s1.X1(Long.valueOf(((TLRPC.TL_topPeer) obj4).peer.user_id));
                            if (X1 != null && !X1.self && !jfc.z(X1)) {
                                long j = X1.id;
                                nj0 nj0Var2 = ty4Var.T1;
                                if (nj0Var2 == null || !nj0Var2.a(j)) {
                                    arrayList9.add(X1);
                                }
                            }
                        }
                        if (!ty4Var.Z1.isEmpty()) {
                            HashSet hashSet = new HashSet();
                            int size4 = arrayList9.size();
                            int i15 = 0;
                            while (i15 < size4) {
                                Object obj5 = arrayList9.get(i15);
                                i15++;
                                hashSet.add(Long.valueOf(((TLRPC.User) obj5).id));
                            }
                            ArrayList arrayList11 = ty4Var.b2;
                            int size5 = arrayList11.size();
                            int i16 = 0;
                            while (i16 < size5) {
                                Object obj6 = arrayList11.get(i16);
                                i16++;
                                hashSet.add(Long.valueOf(((TLRPC.TL_contact) obj6).user_id));
                            }
                            ArrayList arrayList12 = new ArrayList();
                            for (TLRPC.User user : ty4Var.Z1.values()) {
                                if (!hashSet.contains(Long.valueOf(user.id))) {
                                    arrayList12.add(user);
                                }
                            }
                            i += ty4Var.a1(arrayList, 7, null, arrayList12, null);
                        }
                        ArrayList arrayList13 = arrayList9;
                        int a1 = i + ty4Var.a1(arrayList, 6, xd6.M0(2131749453, null), arrayList9, null);
                        long e = wec.h(ty4Var.a).e();
                        int i17 = 0;
                        while (i17 < ty4Var.d2.size()) {
                            String str = (String) ty4Var.d2.get(i17);
                            ArrayList arrayList14 = (ArrayList) ty4Var.c2.get(str);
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
                                    if (j2 != e && ((nj0Var = ty4Var.T1) == null || !nj0Var.a(j2))) {
                                        TLRPC.User X12 = s1.X1(Long.valueOf(tL_contact.user_id));
                                        if (X12 != null) {
                                            arrayList13.add(X12);
                                        }
                                    }
                                }
                                arrayList3 = arrayList13;
                                int a12 = ty4Var.a1(arrayList, i17 + 8, str.toUpperCase(), arrayList3, null);
                                arrayList4 = arrayList;
                                a1 += a12;
                            }
                            i17++;
                            arrayList = arrayList4;
                            arrayList13 = arrayList3;
                        }
                        arrayList2 = arrayList;
                        i2 = a1;
                    } else {
                        if (ty4Var.f2.isEmpty() && ty4Var.g2.isEmpty()) {
                            if (ty4Var.l2 >= 0) {
                                int j1 = ty4.j1(null, arrayList7);
                                for (int i19 = 0; i19 < 3; i19++) {
                                    arrayList7.add(acc.q(i19, 6));
                                }
                                i2 = hl.M(168.0f) + j1;
                            } else {
                                arrayList7.add(a22.i(xd6.M0(2131745527, null), xd6.M0(2131747890, null)));
                                i2 = hl.M(200.0f);
                            }
                            arrayList2 = arrayList7;
                            f = 8.0f;
                        } else {
                            int a13 = ty4Var.a1(arrayList7, 1, null, ty4Var.f2, null);
                            boolean isEmpty = ty4Var.f2.isEmpty();
                            ArrayList arrayList15 = ty4Var.g2;
                            int i20 = 0;
                            int i21 = 0;
                            while (i20 < arrayList15.size()) {
                                if (i20 == 0 && isEmpty) {
                                    i21 += ty4.j1(null, arrayList7);
                                }
                                TLRPC.Chat chat = (TLRPC.Chat) arrayList15.get(i20);
                                int i22 = ny4.b;
                                acc K4 = acc.K(ny4.class);
                                K4.d = 1;
                                K4.y = -chat.id;
                                K4.H = chat;
                                arrayList7.add(K4);
                                i21 += hl.M(56.0f);
                                i20++;
                                f4 = f4;
                                isEmpty = isEmpty;
                            }
                            f = f4;
                            i2 = a13 + i21;
                            arrayList2 = arrayList7;
                        }
                        f2 = 12.0f;
                    }
                    arrayList2.add(acc.C(null));
                    int M = hl.M(f2) + i2;
                    int measuredHeight = ty4Var.n1.getMeasuredHeight();
                    if (measuredHeight <= 0) {
                        measuredHeight = hl.q.y;
                    }
                    arrayList2.add(acc.D(Math.max(0, hl.M(2.0f) + (((measuredHeight - hl.m) - (hl.M(f) + a.getCurrentActionBarHeight())) - M))));
                    break;
                }
                break;
            case 3:
                ((qz4) obj3).Z0((ArrayList) obj, (jdc) obj2);
                break;
            case 4:
                TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus = (TLRPC.TL_starsRevenueStatus) obj;
                ((jw7) obj3).a(Long.valueOf(Math.max(0L, (tL_starsRevenueStatus == null || (starsAmount = tL_starsRevenueStatus.available_balance) == null || !tL_starsRevenueStatus.withdrawal_enabled) ? 0L : starsAmount.amount)), (TLRPC.TL_error) obj2);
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
                h55 h55Var = (h55) obj3;
                TL_wallet.walletStakingInfo walletstakinginfo = (TL_wallet.walletStakingInfo) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                h55Var.d = -1;
                if (walletstakinginfo != null) {
                    h55Var.l(walletstakinginfo);
                    break;
                } else if (tL_error2 != null) {
                    ed4.d("wallet staking: getStakingInfo " + tL_error2.text);
                    if ("WALLET_STAKING_DISABLED".equals(tL_error2.text) || "WALLET_CREATING".equals(tL_error2.text) || "WALLET_UNAVAILABLE".equals(tL_error2.text)) {
                        h55Var.l(null);
                        break;
                    }
                }
                break;
            case 7:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((c55) obj3).a((tL_error3 == null && (((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue)) ? null : a75.z(tL_error3, "closeSession"));
                break;
            case 8:
                a75 a75Var = (a75) obj3;
                TL_wallet.tonConnectSessions tonconnectsessions = (TL_wallet.tonConnectSessions) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                c cVar = a75Var.b;
                ArrayList arrayList16 = a75Var.d;
                a75Var.e = -1;
                if (tL_error4 != null || tonconnectsessions == null) {
                    a75.z(tL_error4, "getSessions");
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
                ((r75) obj3).Z((ArrayList) obj, (jdc) obj2);
                break;
            case 10:
                ((ArrayList) obj).add(acc.j(-1, ((zf5) obj3).T1));
                break;
            case 11:
                yg5 yg5Var = (yg5) obj3;
                ArrayList arrayList18 = (ArrayList) obj;
                ArrayList arrayList19 = new ArrayList(0);
                yg5Var.c = arrayList19;
                arrayList19.addAll(fh5.a(yg5Var.a).f);
                if (!yg5Var.c.isEmpty()) {
                    for (int i23 = 0; i23 < yg5Var.c.size(); i23++) {
                        String str3 = (String) yg5Var.c.get(i23);
                        if (str3.startsWith("#") || str3.startsWith("$")) {
                            arrayList18.add(acc.c(i23 + 1, str3.startsWith("$") ? R.drawable.menu_cashtag : R.drawable.menu_hashtag, str3.substring(1)));
                        }
                    }
                    arrayList18.add(acc.c(0, R.drawable.msg_clear_recent, xd6.M0(2131752046, null)));
                    break;
                }
                break;
            case 12:
                gh5 gh5Var = (gh5) obj3;
                ArrayList arrayList20 = (ArrayList) obj;
                ArrayList arrayList21 = gh5Var.R;
                boolean z3 = gh5Var.S && (n9bVar = gh5Var.T) != null && n9bVar.i.size() > 0;
                if (z3) {
                    n9b n9bVar2 = gh5Var.T;
                    int i24 = gf7.b;
                    acc K5 = acc.K(gf7.class);
                    K5.H = n9bVar2;
                    arrayList20.add(K5);
                }
                gh5Var.U = z3;
                while (i4 < arrayList21.size()) {
                    int i25 = i4 + 1;
                    a77 a77Var = (a77) arrayList21.get(i4);
                    acc accVar = new acc(33);
                    accVar.d = i25;
                    accVar.H = a77Var;
                    arrayList20.add(accVar);
                    i4 = i25;
                }
                if (gh5Var.V || !gh5Var.Y) {
                    arrayList20.add(acc.q(-2, 1));
                    arrayList20.add(acc.q(-3, 1));
                    arrayList20.add(acc.q(-4, 1));
                }
                if (!gh5Var.U && z3) {
                    hl.d3(new ub5(gh5Var, (byte) 7));
                    break;
                }
                break;
            case 13:
                fw5 fw5Var = (fw5) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Bitmap bitmap2 = (Bitmap) obj2;
                jw5 jw5Var = fw5Var.G;
                jw5Var.f.setAlpha(1.0f);
                if (jw5Var.u) {
                    fw5Var.c = bitmap;
                }
                f15 f15Var = jw5Var.n;
                if (f15Var != null) {
                    f15Var.a(bitmap2);
                    uk0.c(jw5Var.n, fw5Var);
                    ViewGroup viewGroup = jw5Var.F;
                    if (viewGroup != null) {
                        viewGroup.invalidate();
                        break;
                    }
                }
                break;
            case 14:
                k86 k86Var = (k86) obj3;
                TL_aicompose.Tones tones = (TL_aicompose.Tones) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                k86Var.c();
                if (tones instanceof TL_aicompose.TL_tones) {
                    TL_aicompose.TL_tones tL_tones = (TL_aicompose.TL_tones) tones;
                    ef7.s1(k86Var.b).j4(tL_tones.users, false);
                    e S = LaunchActivity.S();
                    if (S != null && !tL_tones.tones.isEmpty()) {
                        new f0(S.getContext(), tL_tones.tones.get(0), S.getResourceProvider()).show();
                        break;
                    }
                } else if (tL_error5 != null) {
                    if ("AICOMPOSE_TONE_SLUG_INVALID".equalsIgnoreCase(tL_error5.text)) {
                        ls2.u(null, 2131754971, k86.d(), R.raw.error, 36);
                        break;
                    } else {
                        k86.d().g0(tL_error5, false);
                        break;
                    }
                }
                break;
            case 15:
                cf6 cf6Var = (cf6) obj3;
                ArrayList arrayList22 = (ArrayList) obj;
                String M04 = xd6.M0(2131752671, null);
                String M05 = xd6.M0(2131752665, null);
                acc accVar2 = new acc(2);
                accVar2.m = M04;
                accVar2.p = M05;
                accVar2.k = R.raw.biz_map;
                arrayList22.add(accVar2);
                arrayList22.add(acc.k(cf6Var.d));
                arrayList22.add(acc.C(null));
                acc i26 = acc.i(1, xd6.M0(2131752664, null));
                i26.L(cf6Var.x != null);
                arrayList22.add(i26);
                if (cf6Var.x != null) {
                    arrayList22.add(acc.k(cf6Var.f));
                }
                arrayList22.add(acc.C(null));
                if (cf6Var.w != null && (cf6Var.x != null || !TextUtils.isEmpty(cf6Var.y))) {
                    z2 = true;
                }
                cf6Var.G = z2;
                if (z2) {
                    acc e2 = acc.e(2, xd6.M0(2131752669, null));
                    e2.s = true;
                    arrayList22.add(e2);
                    arrayList22.add(acc.C(null));
                }
                cf6Var.Y(true);
                break;
            case 16:
                mi6 mi6Var = (mi6) obj3;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                ak6 ak6Var = mi6Var.Q;
                mi6Var.J = false;
                if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
                    mi6Var.n();
                    ak6Var.J1(false, true);
                    mi6Var.postDelayed(new f66(mi6Var, auth_authorization, (byte) 16), 150L);
                    break;
                } else {
                    ak6Var.x1(false, true);
                    if (tL_error6.text.contains("PHONE_NUMBER_INVALID")) {
                        ak6Var.y1(xd6.M0(2131745790, null), xd6.M0(2131748925, "InvalidPhoneNumber"));
                        break;
                    } else if (!tL_error6.text.contains("PHONE_CODE_EMPTY") && !tL_error6.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error6.text.contains("PHONE_CODE_EXPIRED")) {
                            mi6Var.c(true);
                            ak6Var.I1(0, true, null, true);
                            ak6Var.y1(xd6.M0(2131745790, null), xd6.M0(2131751978, "CodeExpired"));
                            break;
                        } else if (tL_error6.text.contains("FIRSTNAME_INVALID")) {
                            ak6Var.y1(xd6.M0(2131745790, null), xd6.M0(2131748928, "InvalidFirstName"));
                            break;
                        } else if (tL_error6.text.contains("LASTNAME_INVALID")) {
                            ak6Var.y1(xd6.M0(2131745790, null), xd6.M0(2131748926, "InvalidLastName"));
                            break;
                        } else {
                            ak6Var.y1(xd6.M0(2131745790, null), tL_error6.text);
                            break;
                        }
                    } else {
                        ak6Var.y1(xd6.M0(2131745790, null), xd6.M0(2131748929, "InvalidCode"));
                        break;
                    }
                }
                break;
            case 17:
                qu6 qu6Var = (qu6) obj3;
                TLRPC.contacts_TopPeers contacts_toppeers = (TLRPC.contacts_TopPeers) obj;
                if (contacts_toppeers instanceof TLRPC.TL_contacts_topPeers) {
                    TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) contacts_toppeers;
                    qu6Var.getMessagesController().j4(tL_contacts_topPeers.users, false);
                    qu6Var.getMessagesController().c4(tL_contacts_topPeers.chats, false);
                    int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    for (int i27 = 0; i27 < tL_contacts_topPeers.categories.size(); i27++) {
                        TLRPC.TL_topPeerCategoryPeers tL_topPeerCategoryPeers = tL_contacts_topPeers.categories.get(i27);
                        TLRPC.TopPeerCategory topPeerCategory = tL_topPeerCategoryPeers.category;
                        boolean z4 = topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsInline;
                        ArrayList<TLRPC.TL_topPeer> arrayList23 = tL_topPeerCategoryPeers.peers;
                        if (z4) {
                            qu6Var.k1 = arrayList23;
                            qu6Var.getUserConfig().F = currentTimeMillis;
                        } else if (topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsApp) {
                            qu6Var.m1 = arrayList23;
                            qu6Var.getUserConfig().H = currentTimeMillis;
                        } else if (topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsGuestChat) {
                            qu6Var.l1 = arrayList23;
                            qu6Var.getUserConfig().G = currentTimeMillis;
                        } else {
                            qu6Var.j1 = arrayList23;
                            long e3 = qu6Var.getUserConfig().e();
                            int i28 = 0;
                            while (true) {
                                if (i28 < qu6Var.j1.size()) {
                                    if (((TLRPC.TL_topPeer) qu6Var.j1.get(i28)).peer.user_id == e3) {
                                        qu6Var.j1.remove(i28);
                                    } else {
                                        i28++;
                                    }
                                }
                            }
                            qu6Var.getUserConfig().E = (int) (System.currentTimeMillis() / 1000);
                        }
                    }
                    qu6Var.getUserConfig().u(false);
                    qu6Var.o();
                    qu6Var.getNotificationCenter().k(82, new Object[0]);
                    qu6Var.getNotificationCenter().k(83, new Object[0]);
                    qu6Var.getNotificationCenter().k(84, new Object[0]);
                    qu6Var.getNotificationCenter().k(85, new Object[0]);
                    qu6Var.getMessagesStorage().a.c(new vp6(qu6Var, tL_contacts_topPeers, b2));
                    break;
                } else if (contacts_toppeers instanceof TLRPC.TL_contacts_topPeersDisabled) {
                    qu6Var.getUserConfig().W = false;
                    qu6Var.getUserConfig().s = (int) (System.currentTimeMillis() / 1000);
                    qu6Var.getUserConfig().u(false);
                    qu6Var.H();
                    break;
                }
                break;
            case 18:
                yz7 yz7Var = (yz7) obj3;
                yz7Var.A0 = ((Integer) obj).intValue();
                yz7Var.B0 = ((Integer) obj2).intValue();
                hl.e3(new hb6(yz7Var, (byte) 24), 60L);
                break;
            case 19:
                yt2 yt2Var = (yt2) obj3;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                if (((TLRPC.TL_error) obj2) == null && messages_messages != null && (arrayList5 = messages_messages.messages) != null && !arrayList5.isEmpty()) {
                    i5 = messages_messages.messages.get(0).id;
                }
                hl.d3(new tc7(yt2Var, i5, (byte) 1));
                break;
            case 20:
                wn2 wn2Var = (wn2) obj3;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                if (tL_error7 != null) {
                    wn2Var.a(null, tL_error7);
                    break;
                } else {
                    wn2Var.a(new TLRPC.TL_boolTrue(), null);
                    break;
                }
            case 21:
                b71 b71Var = (b71) obj3;
                TL_account.WebBrowserSettings webBrowserSettings = (TL_account.WebBrowserSettings) obj;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj2;
                if (webBrowserSettings instanceof TL_account.TL_webBrowserSettings) {
                    TL_account.TL_webBrowserSettings tL_webBrowserSettings = (TL_account.TL_webBrowserSettings) webBrowserSettings;
                    b71Var.a(Boolean.FALSE, tL_webBrowserSettings, Long.valueOf(tL_webBrowserSettings.hash), Boolean.TRUE);
                    break;
                } else if (webBrowserSettings instanceof TL_account.TL_webBrowserSettingsNotModified) {
                    Object obj8 = Boolean.TRUE;
                    b71Var.a(obj8, null, 0L, obj8);
                    break;
                } else {
                    ed4.d("getting web settings error ".concat(tL_error8 != null ? tL_error8.code + " " + tL_error8.text : ""));
                    Object obj9 = Boolean.FALSE;
                    if (tL_error8 != null && ((i3 = tL_error8.code) == -2000 || i3 == -2001)) {
                        z = false;
                    }
                    b71Var.a(obj9, null, 0L, Boolean.valueOf(z));
                    break;
                }
                break;
            case 22:
                ((ArrayList) obj).add(acc.k(((wn7) obj3).T1));
                break;
            case 23:
                pv7 pv7Var = (pv7) obj3;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                TextView textView = pv7Var.a2;
                pv7Var.e2 = null;
                if (wallettransaction2 != null) {
                    long j3 = wallettransaction2.fee;
                    if (j3 > 0) {
                        pv7Var.f2 = j3;
                        textView.setText(xd6.a0(null, null, 2131749569, lw7.l(j3)));
                        if (!pv7Var.k2) {
                            pv7Var.k2 = false;
                            hl.r(pv7Var.l2);
                            pv7Var.c2.setLoading(false);
                            pv7Var.b1();
                            break;
                        }
                    }
                }
                textView.setVisibility(8);
                if (!pv7Var.k2) {
                }
                break;
            case 24:
                ((yw7) obj3).a0((ArrayList) obj);
                break;
            case 25:
                ax7 ax7Var = (ax7) obj3;
                ArrayList arrayList24 = (ArrayList) obj;
                ArrayList arrayList25 = ax7Var.b;
                String M06 = xd6.M0(2131752725, null);
                acc accVar3 = new acc(9);
                accVar3.d = -1;
                accVar3.m = M06;
                accVar3.L(ax7Var.r);
                arrayList24.add(accVar3);
                arrayList24.add(acc.C(null));
                if (ax7Var.r) {
                    for (int i29 = 0; i29 < arrayList25.size(); i29++) {
                        if (i29 > 0) {
                            arrayList24.add(acc.C(null));
                        }
                        xw7 xw7Var = (xw7) arrayList25.get(i29);
                        if (!ax7Var.Y()) {
                            int i30 = i29 * 3;
                            arrayList24.add(acc.f(xd6.M0(2131752724, null), xw7.a(xw7Var.a), i30));
                            arrayList24.add(acc.f(xd6.M0(2131752730, null), xw7.a(xw7Var.b), i30 + 1));
                            acc e4 = acc.e(i30 + 2, xd6.M0(2131746040, null));
                            e4.s = true;
                            arrayList24.add(e4);
                        }
                    }
                    if (ax7Var.Z()) {
                        arrayList24.add(acc.C(null));
                        acc c2 = acc.c(-2, R.drawable.menu_premium_clock_add, xd6.M0(2131752731, null));
                        c2.r = true;
                        arrayList24.add(c2);
                    }
                    arrayList24.add(acc.C(xd6.M0(2131752726, null)));
                    break;
                }
                break;
            case 26:
                h08 h08Var = (h08) obj3;
                h08Var.a0(h08Var.g0((TLRPC.MessageMedia) obj, (TL_stories.MediaArea) obj2));
                break;
            case 27:
                ((pfb) obj3).X(((Float) obj2).floatValue(), (Bitmap) obj);
                break;
            case 28:
                ul8 ul8Var = (ul8) obj3;
                f15 f15Var2 = ul8Var.G;
                Bitmap bitmap3 = (Bitmap) obj2;
                ul8Var.s = (Bitmap) obj;
                Paint paint = new Paint(1);
                ul8Var.x = paint;
                Bitmap bitmap4 = ul8Var.s;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap4, tileMode, tileMode);
                ul8Var.w = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                hl.i(colorMatrix, xrb.I.o() ? 0.05f : 0.25f);
                hl.h(colorMatrix, xrb.I.o() ? -0.02f : -0.04f);
                ul8Var.x.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                ul8Var.y = new Matrix();
                f15Var2.a(bitmap3);
                uk0.c(f15Var2, ul8Var.c);
                ul8Var.H.d();
                break;
            default:
                ArrayList arrayList26 = (ArrayList) obj;
                c5b c5bVar = ((xl8) obj3).T1;
                if (c5bVar != null) {
                    arrayList26.add(acc.D(hl.M(12.0f)));
                    arrayList26.add(acc.h(0, 0, c5bVar));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ iv4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
