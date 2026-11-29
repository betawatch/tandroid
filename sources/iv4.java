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
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iv4 implements kfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ iv4(c cVar, p pVar) {
        this.a = (byte) 5;
        this.b = pVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01c3  */
    @Override // kfc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        rfc rfcVar;
        float f;
        float f2;
        int i;
        ArrayList arrayList;
        uy4 uy4Var;
        int i2;
        uy4 uy4Var2;
        ArrayList arrayList2;
        ArrayList arrayList3;
        uy4 uy4Var3;
        ArrayList arrayList4;
        nk0 nk0Var;
        TL_stars.StarsAmount starsAmount;
        n8b n8bVar;
        ArrayList<TLRPC.Message> arrayList5;
        int i3;
        byte b = this.a;
        byte b2 = 10;
        byte b3 = 9;
        boolean z = true;
        int i4 = 0;
        r15 = 0;
        r15 = 0;
        r15 = 0;
        int i5 = 0;
        r15 = false;
        boolean z2 = false;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                kv4 kv4Var = (kv4) obj3;
                if (obj != null && kv4Var.o1 == null && (obj instanceof lq6) && (rfcVar = kv4Var.p1) != null) {
                    rfcVar.a((lq6) obj);
                    break;
                }
                break;
            case 1:
                gx4 gx4Var = (gx4) obj3;
                TL_payments.StarGiftActiveAuctions starGiftActiveAuctions = (TL_payments.StarGiftActiveAuctions) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (starGiftActiveAuctions != null && tL_error == null && (starGiftActiveAuctions instanceof TL_payments.TL_starGiftActiveAuctions)) {
                    TL_payments.TL_starGiftActiveAuctions tL_starGiftActiveAuctions = (TL_payments.TL_starGiftActiveAuctions) starGiftActiveAuctions;
                    gx4Var.getMessagesController().k4(tL_starGiftActiveAuctions.users, false);
                    gx4Var.getMessagesController().d4(tL_starGiftActiveAuctions.chats, false);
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
                uy4 uy4Var4 = (uy4) obj3;
                ArrayList arrayList7 = (ArrayList) obj;
                ((ncc) obj2).G = true;
                if (uy4Var4.j2) {
                    float f3 = 8.0f;
                    arrayList7.add(ebc.D(hm.L(8.0f) + a.getCurrentActionBarHeight()));
                    if (TextUtils.isEmpty(uy4Var4.k2)) {
                        f = 8.0f;
                        TLRPC.UserFull Z1 = ye7.t1(uy4Var4.a).Z1(aec.h(uy4Var4.a).e());
                        if (Z1 == null) {
                            ye7.t1(uy4Var4.a).g3(aec.h(uy4Var4.a).f(), 0, true, null);
                        }
                        if (uy4Var4.V1 != null) {
                            int size2 = arrayList7.size();
                            if (uy4Var4.V1.b) {
                                go2 go2Var = uy4Var4.W1;
                                if (go2Var == null) {
                                    go2Var = uy4Var4.b1(R.drawable.filled_gift_send, brb.v0(brb.Fi, uy4Var4.J0));
                                    uy4Var4.W1 = go2Var;
                                }
                                String M0 = nd6.M0(2131750034, null);
                                int i7 = ry4.b;
                                ebc K = ebc.K(ry4.class);
                                f2 = 12.0f;
                                K.d = -97;
                                K.l = go2Var;
                                K.m = M0;
                                K.n = null;
                                arrayList7.add(K);
                            } else {
                                f2 = 12.0f;
                            }
                            sy4 sy4Var = uy4Var4.V1;
                            if (sy4Var.c) {
                                int i8 = sy4Var.d;
                                String G = i8 > 0 ? nd6.G(i8, "Gift2ExportTONUnlocksIn", new Object[0]) : null;
                                if (ye7.t1(uy4Var4.a).m4.v0.f) {
                                    if (uy4Var4.X1 == null) {
                                        uy4Var4.X1 = uy4Var4.b1(R.drawable.filled_wallet_move, brb.v0(brb.Fi, uy4Var4.J0));
                                    }
                                    String x = c.C(uy4Var4.a).x();
                                    if (G == null && x != null && x.length() >= 20) {
                                        int v0 = brb.v0(brb.r5, uy4Var4.J0);
                                        int length = x.length();
                                        int i9 = length - 8;
                                        int i10 = length - 4;
                                        String[] strArr = {x.substring(0, 4), x.substring(4, 8), x.substring(8, 10).concat(x.substring(length - 10, i9)), x.substring(i9, i10), x.substring(i10, length)};
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                        int i11 = 0;
                                        while (i11 < 5) {
                                            int length2 = spannableStringBuilder.length();
                                            spannableStringBuilder.append((CharSequence) strArr[i11]);
                                            spannableStringBuilder.setSpan(new ny4(v0, i11 == 2), length2, spannableStringBuilder.length(), 33);
                                            i11++;
                                        }
                                        G = spannableStringBuilder;
                                    }
                                    go2 go2Var2 = uy4Var4.X1;
                                    String M02 = nd6.M0(2131750031, null);
                                    int i12 = ry4.b;
                                    ebc K2 = ebc.K(ry4.class);
                                    K2.d = -98;
                                    K2.l = go2Var2;
                                    K2.m = M02;
                                    K2.n = G;
                                    arrayList7.add(K2);
                                } else {
                                    go2 go2Var3 = uy4Var4.Y1;
                                    if (go2Var3 == null) {
                                        go2Var3 = uy4Var4.b1(R.drawable.fragment, -16777216);
                                        uy4Var4.Y1 = go2Var3;
                                    }
                                    String M03 = nd6.M0(2131749904, null);
                                    int i13 = ry4.b;
                                    ebc K3 = ebc.K(ry4.class);
                                    K3.d = -99;
                                    K3.l = go2Var3;
                                    K3.m = M03;
                                    K3.n = G;
                                    arrayList7.add(K3);
                                }
                            }
                            i = (arrayList7.size() - size2) * hm.L(56.0f);
                        } else {
                            f2 = 12.0f;
                            i = 0;
                        }
                        if (!uy4Var4.S1 && uy4Var4.U1 == null && uy4Var4.V1 == null && Z1 != null && Z1.birthday == null) {
                            ebc c = ebc.c(1, R.drawable.menu_birthday, nd6.M0(2131749315, null));
                            c.r = true;
                            arrayList7.add(c);
                            i += hm.L(50.0f);
                        }
                        if (uy4Var4.T1 != null) {
                            arrayList = arrayList7;
                            i = i + uy4Var4.a1(arrayList, 2, nd6.M0(2131753672, null), uy4Var4.T1.c, null) + uy4Var4.a1(arrayList, 3, nd6.M0(2131753665, null), uy4Var4.T1.b, null) + uy4Var4.a1(arrayList, 4, nd6.M0(2131753666, null), uy4Var4.T1.d, null);
                        } else {
                            arrayList = arrayList7;
                        }
                        TLRPC.User f4 = aec.h(uy4Var4.a).f();
                        if (!uy4Var4.S1 && uy4Var4.U1 == null && uy4Var4.V1 == null && f4 != null) {
                            ArrayList arrayList8 = new ArrayList(1);
                            arrayList8.add(f4);
                            i += uy4Var4.a1(arrayList, 5, nd6.M0(2131750026, null), arrayList8, nd6.M0(2131750027, null));
                        }
                        ye7 t1 = ye7.t1(uy4Var4.a);
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = uy4Var4.e2;
                        int size3 = arrayList10.size();
                        int i14 = 0;
                        while (i14 < size3) {
                            Object obj4 = arrayList10.get(i14);
                            i14++;
                            TLRPC.User Y1 = t1.Y1(Long.valueOf(((TLRPC.TL_topPeer) obj4).peer.user_id));
                            if (Y1 != null && !Y1.self && !nec.z(Y1)) {
                                long j = Y1.id;
                                nk0 nk0Var2 = uy4Var4.T1;
                                if (nk0Var2 == null || !nk0Var2.a(j)) {
                                    arrayList9.add(Y1);
                                }
                            }
                        }
                        if (uy4Var4.Z1.isEmpty()) {
                            uy4Var = uy4Var4;
                        } else {
                            HashSet hashSet = new HashSet();
                            int size4 = arrayList9.size();
                            int i15 = 0;
                            while (i15 < size4) {
                                Object obj5 = arrayList9.get(i15);
                                i15++;
                                hashSet.add(Long.valueOf(((TLRPC.User) obj5).id));
                            }
                            ArrayList arrayList11 = uy4Var4.b2;
                            int size5 = arrayList11.size();
                            int i16 = 0;
                            while (i16 < size5) {
                                Object obj6 = arrayList11.get(i16);
                                i16++;
                                hashSet.add(Long.valueOf(((TLRPC.TL_contact) obj6).user_id));
                            }
                            ArrayList arrayList12 = new ArrayList();
                            for (TLRPC.User user : uy4Var4.Z1.values()) {
                                if (!hashSet.contains(Long.valueOf(user.id))) {
                                    arrayList12.add(user);
                                }
                            }
                            uy4Var = uy4Var4;
                            i += uy4Var.a1(arrayList, 7, null, arrayList12, null);
                        }
                        int a1 = uy4Var.a1(arrayList, 6, nd6.M0(2131749429, null), arrayList9, null);
                        uy4 uy4Var5 = uy4Var;
                        ArrayList arrayList13 = arrayList9;
                        i2 = i + a1;
                        long e = aec.h(uy4Var5.a).e();
                        int i17 = 0;
                        while (i17 < uy4Var5.d2.size()) {
                            String str = (String) uy4Var5.d2.get(i17);
                            ArrayList arrayList14 = (ArrayList) uy4Var5.c2.get(str);
                            if (arrayList14 == null) {
                                arrayList3 = arrayList13;
                                arrayList4 = arrayList;
                                uy4Var3 = uy4Var5;
                            } else {
                                arrayList13.clear();
                                int size6 = arrayList14.size();
                                int i18 = 0;
                                while (i18 < size6) {
                                    Object obj7 = arrayList14.get(i18);
                                    i18++;
                                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj7;
                                    long j2 = tL_contact.user_id;
                                    if (j2 != e && ((nk0Var = uy4Var5.T1) == null || !nk0Var.a(j2))) {
                                        TLRPC.User Y12 = t1.Y1(Long.valueOf(tL_contact.user_id));
                                        if (Y12 != null) {
                                            arrayList13.add(Y12);
                                        }
                                    }
                                }
                                uy4 uy4Var6 = uy4Var5;
                                arrayList3 = arrayList13;
                                int a12 = uy4Var6.a1(arrayList, i17 + 8, str.toUpperCase(), arrayList3, null);
                                uy4Var3 = uy4Var6;
                                arrayList4 = arrayList;
                                i2 += a12;
                            }
                            i17++;
                            uy4Var5 = uy4Var3;
                            arrayList = arrayList4;
                            arrayList13 = arrayList3;
                        }
                        uy4Var2 = uy4Var5;
                        arrayList2 = arrayList;
                    } else {
                        if (uy4Var4.f2.isEmpty() && uy4Var4.g2.isEmpty()) {
                            if (uy4Var4.l2 >= 0) {
                                int j1 = uy4.j1(null, arrayList7);
                                for (int i19 = 0; i19 < 3; i19++) {
                                    arrayList7.add(ebc.q(i19, 6));
                                }
                                i2 = hm.L(168.0f) + j1;
                            } else {
                                arrayList7.add(w22.i(nd6.M0(2131745503, null), nd6.M0(2131747866, null)));
                                i2 = hm.L(200.0f);
                            }
                            uy4Var2 = uy4Var4;
                            arrayList2 = arrayList7;
                            f = 8.0f;
                        } else {
                            int a13 = uy4Var4.a1(arrayList7, 1, null, uy4Var4.f2, null);
                            boolean isEmpty = uy4Var4.f2.isEmpty();
                            ArrayList arrayList15 = uy4Var4.g2;
                            int i20 = 0;
                            int i21 = 0;
                            while (i20 < arrayList15.size()) {
                                if (i20 == 0 && isEmpty) {
                                    i21 += uy4.j1(null, arrayList7);
                                }
                                TLRPC.Chat chat = (TLRPC.Chat) arrayList15.get(i20);
                                int i22 = oy4.b;
                                ebc K4 = ebc.K(oy4.class);
                                K4.d = 1;
                                K4.y = -chat.id;
                                K4.H = chat;
                                arrayList7.add(K4);
                                i21 += hm.L(56.0f);
                                i20++;
                                f3 = f3;
                            }
                            f = f3;
                            i2 = a13 + i21;
                            uy4Var2 = uy4Var4;
                            arrayList2 = arrayList7;
                        }
                        f2 = 12.0f;
                    }
                    arrayList2.add(ebc.C(null));
                    int L = hm.L(f2) + i2;
                    int measuredHeight = uy4Var2.n1.getMeasuredHeight();
                    if (measuredHeight <= 0) {
                        measuredHeight = hm.q.y;
                    }
                    arrayList2.add(ebc.D(Math.max(0, hm.L(2.0f) + (((measuredHeight - hm.m) - (hm.L(f) + a.getCurrentActionBarHeight())) - L))));
                    break;
                }
                break;
            case 3:
                ((rz4) obj3).Z0((ArrayList) obj, (ncc) obj2);
                break;
            case 4:
                TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus = (TLRPC.TL_starsRevenueStatus) obj;
                ((lv7) obj3).a(Long.valueOf(Math.max(0L, (tL_starsRevenueStatus == null || (starsAmount = tL_starsRevenueStatus.available_balance) == null || !tL_starsRevenueStatus.withdrawal_enabled) ? 0L : starsAmount.amount)), (TLRPC.TL_error) obj2);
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
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                ((i45) obj3).a((tL_error2 == null && (((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue)) ? null : s65.z(tL_error2, "closeSession"));
                break;
            case 7:
                s65 s65Var = (s65) obj3;
                TL_wallet.tonConnectSessions tonconnectsessions = (TL_wallet.tonConnectSessions) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                c cVar = s65Var.b;
                ArrayList arrayList16 = s65Var.d;
                s65Var.e = -1;
                if (tL_error3 != null || tonconnectsessions == null) {
                    s65.z(tL_error3, "getSessions");
                    cVar.T();
                    break;
                } else {
                    arrayList16.clear();
                    ArrayList<TL_wallet.tonConnectSession> arrayList17 = tonconnectsessions.sessions;
                    if (arrayList17 != null) {
                        arrayList16.addAll(arrayList17);
                    }
                    cVar.T();
                    break;
                }
            case 8:
                ((j75) obj3).a0((ArrayList) obj, (ncc) obj2);
                break;
            case 9:
                ((ArrayList) obj).add(ebc.j(-1, ((qf5) obj3).T1));
                break;
            case 10:
                pg5 pg5Var = (pg5) obj3;
                ArrayList arrayList18 = (ArrayList) obj;
                ArrayList arrayList19 = new ArrayList(0);
                pg5Var.c = arrayList19;
                arrayList19.addAll(wg5.a(pg5Var.a).f);
                if (!pg5Var.c.isEmpty()) {
                    for (int i23 = 0; i23 < pg5Var.c.size(); i23++) {
                        String str3 = (String) pg5Var.c.get(i23);
                        if (str3.startsWith("#") || str3.startsWith("$")) {
                            arrayList18.add(ebc.c(i23 + 1, str3.startsWith("$") ? R.drawable.menu_cashtag : R.drawable.menu_hashtag, str3.substring(1)));
                        }
                    }
                    arrayList18.add(ebc.c(0, R.drawable.msg_clear_recent, nd6.M0(2131752022, null)));
                    break;
                }
                break;
            case 11:
                xg5 xg5Var = (xg5) obj3;
                ArrayList arrayList20 = (ArrayList) obj;
                ArrayList arrayList21 = xg5Var.R;
                boolean z3 = xg5Var.S && (n8bVar = xg5Var.T) != null && n8bVar.i.size() > 0;
                if (z3) {
                    n8b n8bVar2 = xg5Var.T;
                    int i24 = af7.b;
                    ebc K5 = ebc.K(af7.class);
                    K5.H = n8bVar2;
                    arrayList20.add(K5);
                }
                xg5Var.U = z3;
                while (i4 < arrayList21.size()) {
                    int i25 = i4 + 1;
                    s67 s67Var = (s67) arrayList21.get(i4);
                    ebc ebcVar = new ebc(33);
                    ebcVar.d = i25;
                    ebcVar.H = s67Var;
                    arrayList20.add(ebcVar);
                    i4 = i25;
                }
                if (xg5Var.V || !xg5Var.Y) {
                    arrayList20.add(ebc.q(-2, 1));
                    arrayList20.add(ebc.q(-3, 1));
                    arrayList20.add(ebc.q(-4, 1));
                }
                if (!xg5Var.U && z3) {
                    hm.c3(new na5(xg5Var, b2));
                    break;
                }
                break;
            case 12:
                xv5 xv5Var = (xv5) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Bitmap bitmap2 = (Bitmap) obj2;
                bw5 bw5Var = xv5Var.G;
                bw5Var.f.setAlpha(1.0f);
                if (bw5Var.u) {
                    xv5Var.c = bitmap;
                }
                g15 g15Var = bw5Var.n;
                if (g15Var != null) {
                    g15Var.a(bitmap2);
                    ul0.c(bw5Var.n, xv5Var);
                    ViewGroup viewGroup = bw5Var.A;
                    if (viewGroup != null) {
                        viewGroup.invalidate();
                        break;
                    }
                }
                break;
            case 13:
                c86 c86Var = (c86) obj3;
                TL_aicompose.Tones tones = (TL_aicompose.Tones) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                c86Var.c();
                if (tones instanceof TL_aicompose.TL_tones) {
                    TL_aicompose.TL_tones tL_tones = (TL_aicompose.TL_tones) tones;
                    ye7.t1(c86Var.b).k4(tL_tones.users, false);
                    e S = LaunchActivity.S();
                    if (S != null && !tL_tones.tones.isEmpty()) {
                        new f0(S.getContext(), tL_tones.tones.get(0), S.getResourceProvider()).show();
                        break;
                    }
                } else if (tL_error4 != null) {
                    if ("AICOMPOSE_TONE_SLUG_INVALID".equalsIgnoreCase(tL_error4.text)) {
                        ht2.v(null, 2131754971, c86.d(), R.raw.error, 36);
                        break;
                    } else {
                        c86.d().g0(tL_error4, false);
                        break;
                    }
                }
                break;
            case 14:
                se6 se6Var = (se6) obj3;
                ArrayList arrayList22 = (ArrayList) obj;
                String M04 = nd6.M0(2131752647, null);
                String M05 = nd6.M0(2131752641, null);
                ebc ebcVar2 = new ebc(2);
                ebcVar2.m = M04;
                ebcVar2.p = M05;
                ebcVar2.k = R.raw.biz_map;
                arrayList22.add(ebcVar2);
                arrayList22.add(ebc.k(se6Var.d));
                arrayList22.add(ebc.C(null));
                ebc i26 = ebc.i(1, nd6.M0(2131752640, null));
                i26.L(se6Var.x != null);
                arrayList22.add(i26);
                if (se6Var.x != null) {
                    arrayList22.add(ebc.k(se6Var.f));
                }
                arrayList22.add(ebc.C(null));
                if (se6Var.w != null && (se6Var.x != null || !TextUtils.isEmpty(se6Var.y))) {
                    z2 = true;
                }
                se6Var.G = z2;
                if (z2) {
                    ebc e2 = ebc.e(2, nd6.M0(2131752645, null));
                    e2.s = true;
                    arrayList22.add(e2);
                    arrayList22.add(ebc.C(null));
                }
                se6Var.Z(true);
                break;
            case 15:
                di6 di6Var = (di6) obj3;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                rj6 rj6Var = di6Var.Q;
                di6Var.J = false;
                if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
                    di6Var.n();
                    rj6Var.K1(false, true);
                    di6Var.postDelayed(new x56(di6Var, auth_authorization, (byte) 16), 150L);
                    break;
                } else {
                    rj6Var.y1(false, true);
                    if (tL_error5.text.contains("PHONE_NUMBER_INVALID")) {
                        rj6Var.z1(nd6.M0(2131745766, null), nd6.M0(2131748901, "InvalidPhoneNumber"));
                        break;
                    } else if (!tL_error5.text.contains("PHONE_CODE_EMPTY") && !tL_error5.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error5.text.contains("PHONE_CODE_EXPIRED")) {
                            di6Var.c(true);
                            rj6Var.J1(0, true, null, true);
                            rj6Var.z1(nd6.M0(2131745766, null), nd6.M0(2131751954, "CodeExpired"));
                            break;
                        } else if (tL_error5.text.contains("FIRSTNAME_INVALID")) {
                            rj6Var.z1(nd6.M0(2131745766, null), nd6.M0(2131748904, "InvalidFirstName"));
                            break;
                        } else if (tL_error5.text.contains("LASTNAME_INVALID")) {
                            rj6Var.z1(nd6.M0(2131745766, null), nd6.M0(2131748902, "InvalidLastName"));
                            break;
                        } else {
                            rj6Var.z1(nd6.M0(2131745766, null), tL_error5.text);
                            break;
                        }
                    } else {
                        rj6Var.z1(nd6.M0(2131745766, null), nd6.M0(2131748905, "InvalidCode"));
                        break;
                    }
                }
                break;
            case 16:
                iu6 iu6Var = (iu6) obj3;
                TLRPC.contacts_TopPeers contacts_toppeers = (TLRPC.contacts_TopPeers) obj;
                if (contacts_toppeers instanceof TLRPC.TL_contacts_topPeers) {
                    TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) contacts_toppeers;
                    iu6Var.getMessagesController().k4(tL_contacts_topPeers.users, false);
                    iu6Var.getMessagesController().d4(tL_contacts_topPeers.chats, false);
                    int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    for (int i27 = 0; i27 < tL_contacts_topPeers.categories.size(); i27++) {
                        TLRPC.TL_topPeerCategoryPeers tL_topPeerCategoryPeers = tL_contacts_topPeers.categories.get(i27);
                        TLRPC.TopPeerCategory topPeerCategory = tL_topPeerCategoryPeers.category;
                        boolean z4 = topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsInline;
                        ArrayList<TLRPC.TL_topPeer> arrayList23 = tL_topPeerCategoryPeers.peers;
                        if (z4) {
                            iu6Var.k1 = arrayList23;
                            iu6Var.getUserConfig().F = currentTimeMillis;
                        } else if (topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsApp) {
                            iu6Var.m1 = arrayList23;
                            iu6Var.getUserConfig().H = currentTimeMillis;
                        } else if (topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsGuestChat) {
                            iu6Var.l1 = arrayList23;
                            iu6Var.getUserConfig().G = currentTimeMillis;
                        } else {
                            iu6Var.j1 = arrayList23;
                            long e3 = iu6Var.getUserConfig().e();
                            int i28 = 0;
                            while (true) {
                                if (i28 < iu6Var.j1.size()) {
                                    if (((TLRPC.TL_topPeer) iu6Var.j1.get(i28)).peer.user_id == e3) {
                                        iu6Var.j1.remove(i28);
                                    } else {
                                        i28++;
                                    }
                                }
                            }
                            iu6Var.getUserConfig().E = (int) (System.currentTimeMillis() / 1000);
                        }
                    }
                    iu6Var.getUserConfig().u(false);
                    iu6Var.o();
                    iu6Var.getNotificationCenter().k(82, new Object[0]);
                    iu6Var.getNotificationCenter().k(83, new Object[0]);
                    iu6Var.getNotificationCenter().k(84, new Object[0]);
                    iu6Var.getNotificationCenter().k(85, new Object[0]);
                    iu6Var.getMessagesStorage().a.c(new mp6(iu6Var, tL_contacts_topPeers, b3));
                    break;
                } else if (contacts_toppeers instanceof TLRPC.TL_contacts_topPeersDisabled) {
                    iu6Var.getUserConfig().W = false;
                    iu6Var.getUserConfig().s = (int) (System.currentTimeMillis() / 1000);
                    iu6Var.getUserConfig().u(false);
                    iu6Var.H();
                    break;
                }
                break;
            case 17:
                cz7 cz7Var = (cz7) obj3;
                cz7Var.A0 = ((Integer) obj).intValue();
                cz7Var.B0 = ((Integer) obj2).intValue();
                hm.d3(new z76(cz7Var, (byte) 27), 60L);
                break;
            case 18:
                uu2 uu2Var = (uu2) obj3;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                if (((TLRPC.TL_error) obj2) == null && messages_messages != null && (arrayList5 = messages_messages.messages) != null && !arrayList5.isEmpty()) {
                    i5 = messages_messages.messages.get(0).id;
                }
                hm.c3(new nc7(uu2Var, i5, (byte) 1));
                break;
            case 19:
                so2 so2Var = (so2) obj3;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                if (tL_error6 != null) {
                    so2Var.a(null, tL_error6);
                    break;
                } else {
                    so2Var.a(new TLRPC.TL_boolTrue(), null);
                    break;
                }
            case 20:
                a81 a81Var = (a81) obj3;
                TL_account.WebBrowserSettings webBrowserSettings = (TL_account.WebBrowserSettings) obj;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                if (webBrowserSettings instanceof TL_account.TL_webBrowserSettings) {
                    TL_account.TL_webBrowserSettings tL_webBrowserSettings = (TL_account.TL_webBrowserSettings) webBrowserSettings;
                    a81Var.a(Boolean.FALSE, tL_webBrowserSettings, Long.valueOf(tL_webBrowserSettings.hash), Boolean.TRUE);
                    break;
                } else if (webBrowserSettings instanceof TL_account.TL_webBrowserSettingsNotModified) {
                    Object obj8 = Boolean.TRUE;
                    a81Var.a(obj8, null, 0L, obj8);
                    break;
                } else {
                    fd4.d("getting web settings error ".concat(tL_error7 != null ? tL_error7.code + " " + tL_error7.text : ""));
                    Object obj9 = Boolean.FALSE;
                    if (tL_error7 != null && ((i3 = tL_error7.code) == -2000 || i3 == -2001)) {
                        z = false;
                    }
                    a81Var.a(obj9, null, 0L, Boolean.valueOf(z));
                    break;
                }
            case 21:
                ((ArrayList) obj).add(ebc.k(((pn7) obj3).T1));
                break;
            case 22:
                ru7 ru7Var = (ru7) obj3;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                TextView textView = ru7Var.a2;
                ru7Var.e2 = null;
                if (wallettransaction2 != null) {
                    long j3 = wallettransaction2.fee;
                    if (j3 > 0) {
                        ru7Var.f2 = j3;
                        textView.setText(nd6.a0(null, null, 2131749545, nv7.l(j3)));
                        if (!ru7Var.k2) {
                            ru7Var.k2 = false;
                            hm.r(ru7Var.l2);
                            ru7Var.c2.setLoading(false);
                            ru7Var.b1();
                            break;
                        }
                    }
                }
                textView.setVisibility(8);
                if (!ru7Var.k2) {
                }
                break;
            case 23:
                ((aw7) obj3).b0((ArrayList) obj);
                break;
            case 24:
                cw7 cw7Var = (cw7) obj3;
                ArrayList arrayList24 = (ArrayList) obj;
                ArrayList arrayList25 = cw7Var.b;
                String M06 = nd6.M0(2131752701, null);
                ebc ebcVar3 = new ebc(9);
                ebcVar3.d = -1;
                ebcVar3.m = M06;
                ebcVar3.L(cw7Var.r);
                arrayList24.add(ebcVar3);
                arrayList24.add(ebc.C(null));
                if (cw7Var.r) {
                    for (int i29 = 0; i29 < arrayList25.size(); i29++) {
                        if (i29 > 0) {
                            arrayList24.add(ebc.C(null));
                        }
                        zv7 zv7Var = (zv7) arrayList25.get(i29);
                        if (!cw7Var.Z()) {
                            int i30 = i29 * 3;
                            arrayList24.add(ebc.f(nd6.M0(2131752700, null), zv7.a(zv7Var.a), i30));
                            arrayList24.add(ebc.f(nd6.M0(2131752706, null), zv7.a(zv7Var.b), i30 + 1));
                            ebc e4 = ebc.e(i30 + 2, nd6.M0(2131746016, null));
                            e4.s = true;
                            arrayList24.add(e4);
                        }
                    }
                    if (cw7Var.a0()) {
                        arrayList24.add(ebc.C(null));
                        ebc c2 = ebc.c(-2, R.drawable.menu_premium_clock_add, nd6.M0(2131752707, null));
                        c2.r = true;
                        arrayList24.add(c2);
                    }
                    arrayList24.add(ebc.C(nd6.M0(2131752702, null)));
                    break;
                }
                break;
            case 25:
                mz7 mz7Var = (mz7) obj3;
                mz7Var.a0(mz7Var.g0((TLRPC.MessageMedia) obj, (TL_stories.MediaArea) obj2));
                break;
            case 26:
                ((reb) obj3).X(((Float) obj2).floatValue(), (Bitmap) obj);
                break;
            case 27:
                vk8 vk8Var = (vk8) obj3;
                g15 g15Var2 = vk8Var.G;
                Bitmap bitmap3 = (Bitmap) obj2;
                vk8Var.s = (Bitmap) obj;
                Paint paint = new Paint(1);
                vk8Var.x = paint;
                Bitmap bitmap4 = vk8Var.s;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap4, tileMode, tileMode);
                vk8Var.w = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                hm.i(colorMatrix, brb.I.o() ? 0.05f : 0.25f);
                hm.h(colorMatrix, brb.I.o() ? -0.02f : -0.04f);
                vk8Var.x.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                vk8Var.y = new Matrix();
                g15Var2.a(bitmap3);
                ul0.c(g15Var2, vk8Var.c);
                vk8Var.H.d();
                break;
            case 28:
                ArrayList arrayList26 = (ArrayList) obj;
                c4b c4bVar = ((xk8) obj3).T1;
                if (c4bVar != null) {
                    arrayList26.add(ebc.D(hm.L(12.0f)));
                    arrayList26.add(ebc.h(0, 0, c4bVar));
                    break;
                }
                break;
            default:
                ((y0) obj3).a((TL_stats.TL_statsPollStats) obj);
                break;
        }
    }

    public /* synthetic */ iv4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
