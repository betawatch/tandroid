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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o35 implements dyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ o35(c cVar, ddd dddVar) {
        this.a = (byte) 5;
        this.b = dddVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0193  */
    @Override // dyc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        kyc kycVar;
        int i;
        int V0;
        float f;
        String str;
        ArrayList arrayList;
        TLRPC.User a2;
        TL_stars.StarsAmount starsAmount;
        hpb hpbVar;
        ArrayList<TLRPC.Message> arrayList2;
        int i2;
        byte b = this.a;
        byte b2 = 6;
        boolean z = true;
        z = true;
        final byte b3 = 0;
        r11 = 0;
        r11 = 0;
        r11 = 0;
        int i3 = 0;
        r11 = false;
        boolean z2 = false;
        int i4 = 0;
        int i5 = 0;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                q35 q35Var = (q35) obj3;
                if (obj != null && q35Var.n1 == null && (obj instanceof a27) && (kycVar = q35Var.o1) != null) {
                    kycVar.a((a27) obj);
                    break;
                }
                break;
            case 1:
                m55 m55Var = (m55) obj3;
                TL_payments.StarGiftActiveAuctions starGiftActiveAuctions = (TL_payments.StarGiftActiveAuctions) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (starGiftActiveAuctions != null && tL_error == null && (starGiftActiveAuctions instanceof TL_payments.TL_starGiftActiveAuctions)) {
                    TL_payments.TL_starGiftActiveAuctions tL_starGiftActiveAuctions = (TL_payments.TL_starGiftActiveAuctions) starGiftActiveAuctions;
                    m55Var.getMessagesController().o4(tL_starGiftActiveAuctions.users, false);
                    m55Var.getMessagesController().h4(tL_starGiftActiveAuctions.chats, false);
                    ArrayList<TL_stars.TL_StarGiftActiveAuctionState> arrayList3 = tL_starGiftActiveAuctions.auctions;
                    int size = arrayList3.size();
                    while (b3 < size) {
                        TL_stars.TL_StarGiftActiveAuctionState tL_StarGiftActiveAuctionState = arrayList3.get(b3);
                        m55Var.a(tL_StarGiftActiveAuctionState.gift, tL_StarGiftActiveAuctionState.state, tL_StarGiftActiveAuctionState.user_state);
                        b3++;
                    }
                    break;
                }
                break;
            case 2:
                g85 g85Var = (g85) obj3;
                ArrayList arrayList4 = (ArrayList) obj;
                ((suc) obj2).J = true;
                if (g85Var.i2) {
                    float f2 = 8.0f;
                    arrayList4.add(htc.F(cn.M(8.0f) + a.getCurrentActionBarHeight()));
                    if (TextUtils.isEmpty(g85Var.j2)) {
                        TLRPC.UserFull b22 = pq7.v1(g85Var.a).b2(hwc.h(g85Var.a).e());
                        if (b22 == null) {
                            pq7.v1(g85Var.a).j3(hwc.h(g85Var.a).f(), 0, true, null);
                        }
                        if (g85Var.U1 != null) {
                            int size2 = arrayList4.size();
                            if (g85Var.U1.b) {
                                sr2 sr2Var = g85Var.V1;
                                if (sr2Var == null) {
                                    sr2Var = g85Var.W0(R.drawable.filled_gift_send, l8c.u0(l8c.xi, g85Var.K0));
                                    g85Var.V1 = sr2Var;
                                }
                                String M0 = xo6.M0(2131749986, null);
                                int i6 = d85.b;
                                htc M = htc.M(d85.class);
                                M.d = -97;
                                M.l = sr2Var;
                                M.m = M0;
                                M.n = null;
                                arrayList4.add(M);
                            }
                            e85 e85Var = g85Var.U1;
                            if (e85Var.c) {
                                int i7 = e85Var.d;
                                CharSequence G = i7 > 0 ? xo6.G(i7, "Gift2ExportTONUnlocksIn", new Object[0]) : null;
                                if (pq7.v1(g85Var.a).r4.B0.f) {
                                    if (g85Var.W1 == null) {
                                        g85Var.W1 = g85Var.W0(R.drawable.filled_wallet_move, l8c.u0(l8c.xi, g85Var.K0));
                                    }
                                    String A = c.F(g85Var.a).A();
                                    if (G == null && A != null && A.length() >= 20) {
                                        G = g85.X0(l8c.u0(l8c.l5, g85Var.K0), A);
                                    }
                                    sr2 sr2Var2 = g85Var.W1;
                                    String M02 = xo6.M0(2131749983, null);
                                    int i8 = d85.b;
                                    htc M2 = htc.M(d85.class);
                                    M2.d = -98;
                                    M2.l = sr2Var2;
                                    M2.m = M02;
                                    M2.n = G;
                                    arrayList4.add(M2);
                                } else {
                                    sr2 sr2Var3 = g85Var.X1;
                                    if (sr2Var3 == null) {
                                        sr2Var3 = g85Var.W0(R.drawable.fragment, -16777216);
                                        g85Var.X1 = sr2Var3;
                                    }
                                    String M03 = xo6.M0(2131749857, null);
                                    int i9 = d85.b;
                                    htc M3 = htc.M(d85.class);
                                    M3.d = -99;
                                    M3.l = sr2Var3;
                                    M3.m = M03;
                                    M3.n = G;
                                    arrayList4.add(M3);
                                }
                            }
                            i = cn.M(56.0f) * (arrayList4.size() - size2);
                        } else {
                            i = 0;
                        }
                        if (!g85Var.R1 && g85Var.T1 == null && g85Var.U1 == null && b22 != null && b22.birthday == null) {
                            htc c = htc.c(1, R.drawable.menu_birthday, xo6.M0(2131749232, null));
                            c.r = true;
                            arrayList4.add(c);
                            i += cn.M(50.0f);
                        }
                        if (g85Var.S1 != null) {
                            i = i + g85Var.V0(arrayList4, 2, xo6.M0(2131753665, null), g85Var.S1.c, null) + g85Var.V0(arrayList4, 3, xo6.M0(2131753658, null), g85Var.S1.b, null) + g85Var.V0(arrayList4, 4, xo6.M0(2131753659, null), g85Var.S1.d, null);
                        }
                        TLRPC.User f3 = hwc.h(g85Var.a).f();
                        if (!g85Var.R1 && g85Var.T1 == null && g85Var.U1 == null && f3 != null) {
                            ArrayList arrayList5 = new ArrayList(1);
                            arrayList5.add(f3);
                            i += g85Var.V0(arrayList4, 5, xo6.M0(2131749978, null), arrayList5, xo6.M0(2131749979, null));
                        }
                        pq7 v1 = pq7.v1(g85Var.a);
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = g85Var.d2;
                        int size3 = arrayList7.size();
                        int i10 = 0;
                        while (i10 < size3) {
                            Object obj4 = arrayList7.get(i10);
                            i10++;
                            TLRPC.User a22 = v1.a2(Long.valueOf(((TLRPC.TL_topPeer) obj4).peer.user_id));
                            if (a22 != null && !a22.self && !uwc.z(a22)) {
                                long j = a22.id;
                                im0 im0Var = g85Var.S1;
                                if (im0Var == null || !im0Var.a(j)) {
                                    arrayList6.add(a22);
                                }
                            }
                        }
                        if (!g85Var.Y1.isEmpty()) {
                            HashSet hashSet = new HashSet();
                            int size4 = arrayList6.size();
                            int i11 = 0;
                            while (i11 < size4) {
                                Object obj5 = arrayList6.get(i11);
                                i11++;
                                hashSet.add(Long.valueOf(((TLRPC.User) obj5).id));
                            }
                            ArrayList arrayList8 = g85Var.a2;
                            int size5 = arrayList8.size();
                            int i12 = 0;
                            while (i12 < size5) {
                                Object obj6 = arrayList8.get(i12);
                                i12++;
                                hashSet.add(Long.valueOf(((TLRPC.TL_contact) obj6).user_id));
                            }
                            ArrayList arrayList9 = new ArrayList();
                            for (TLRPC.User user : g85Var.Y1.values()) {
                                if (!hashSet.contains(Long.valueOf(user.id))) {
                                    arrayList9.add(user);
                                }
                            }
                            i += g85Var.V0(arrayList4, 7, null, arrayList9, null);
                        }
                        ArrayList arrayList10 = arrayList6;
                        V0 = i + g85Var.V0(arrayList4, 6, xo6.M0(2131749358, null), arrayList6, null);
                        long e = hwc.h(g85Var.a).e();
                        int i13 = 0;
                        while (i13 < g85Var.c2.size()) {
                            String str2 = (String) g85Var.c2.get(i13);
                            ArrayList arrayList11 = (ArrayList) g85Var.b2.get(str2);
                            if (arrayList11 == null) {
                                f = f2;
                                arrayList = arrayList10;
                                str = r9;
                            } else {
                                arrayList10.clear();
                                int size6 = arrayList11.size();
                                int i14 = 0;
                                while (i14 < size6) {
                                    Object obj7 = arrayList11.get(i14);
                                    i14++;
                                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj7;
                                    float f4 = f2;
                                    int i15 = V0;
                                    long j2 = tL_contact.user_id;
                                    if (j2 != e) {
                                        String str3 = r9;
                                        im0 im0Var2 = g85Var.S1;
                                        if ((im0Var2 == null || !im0Var2.a(j2)) && (a2 = v1.a2(Long.valueOf(tL_contact.user_id))) != null) {
                                            arrayList10.add(a2);
                                        }
                                        f2 = f4;
                                        V0 = i15;
                                        r9 = str3;
                                    } else {
                                        f2 = f4;
                                        V0 = i15;
                                    }
                                }
                                f = f2;
                                str = r9;
                                arrayList = arrayList10;
                                V0 += g85Var.V0(arrayList4, i13 + 8, str2.toUpperCase(), arrayList, null);
                            }
                            i13++;
                            f2 = f;
                            arrayList10 = arrayList;
                            r9 = str;
                        }
                    } else if (!g85Var.e2.isEmpty() || !g85Var.f2.isEmpty()) {
                        int V02 = g85Var.V0(arrayList4, 1, null, g85Var.e2, null);
                        boolean isEmpty = g85Var.e2.isEmpty();
                        ArrayList arrayList12 = g85Var.f2;
                        int i16 = 0;
                        for (int i17 = 0; i17 < arrayList12.size(); i17++) {
                            if (i17 == 0 && isEmpty) {
                                i16 += g85.f1(null, arrayList4);
                            }
                            TLRPC.Chat chat = (TLRPC.Chat) arrayList12.get(i17);
                            int i18 = a85.b;
                            htc M4 = htc.M(a85.class);
                            M4.d = 1;
                            M4.y = -chat.id;
                            M4.H = chat;
                            arrayList4.add(M4);
                            i16 += cn.M(56.0f);
                        }
                        V0 = V02 + i16;
                    } else if (g85Var.k2 >= 0) {
                        int f1 = g85.f1(null, arrayList4);
                        for (int i19 = 0; i19 < 3; i19++) {
                            arrayList4.add(htc.q(i19, 6));
                        }
                        V0 = cn.M(168.0f) + f1;
                    } else {
                        arrayList4.add(i52.i(xo6.M0(2131745366, null), xo6.M0(2131747733, null)));
                        V0 = cn.M(200.0f);
                    }
                    float f5 = f2;
                    arrayList4.add(htc.E(r9));
                    int M5 = cn.M(12.0f) + V0;
                    int measuredHeight = g85Var.m1.getMeasuredHeight();
                    if (measuredHeight <= 0) {
                        measuredHeight = cn.q.y;
                    }
                    arrayList4.add(htc.F(Math.max(0, cn.M(2.0f) + (((measuredHeight - cn.m) - (cn.M(f5) + a.getCurrentActionBarHeight())) - M5))));
                    break;
                }
                break;
            case 3:
                ((c95) obj3).U0((ArrayList) obj, (suc) obj2);
                break;
            case 4:
                TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus = (TLRPC.TL_starsRevenueStatus) obj;
                ((o98) obj3).a(Long.valueOf(Math.max(0L, (tL_starsRevenueStatus == null || (starsAmount = tL_starsRevenueStatus.available_balance) == null || !tL_starsRevenueStatus.withdrawal_enabled) ? 0L : starsAmount.amount)), (TLRPC.TL_error) obj2);
                break;
            case 5:
                ddd dddVar = (ddd) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str4 = (String) obj2;
                if (wallettransaction == null) {
                    c.o("emulate disable backup, no transaction: ".concat(str4 != null ? str4 : "NULL_ERROR"));
                    if (str4 == null) {
                        str4 = "NULL_ERROR";
                    }
                    dddVar.a(null, str4);
                    break;
                } else {
                    dddVar.a(Long.valueOf(wallettransaction.fee), null);
                    break;
                }
            case 6:
                lf5 lf5Var = (lf5) obj3;
                TL_wallet.walletStakingInfo walletstakinginfo = (TL_wallet.walletStakingInfo) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                ArrayList arrayList13 = lf5Var.q;
                lf5Var.e = -1;
                lf5Var.d = walletstakinginfo == null ? SystemClock.elapsedRealtime() : 0L;
                if (walletstakinginfo != null) {
                    lf5Var.o(walletstakinginfo);
                } else if (tL_error2 != null) {
                    tk4.d("wallet staking: getStakingInfo " + tL_error2.text);
                    if ("WALLET_STAKING_DISABLED".equals(tL_error2.text) || "WALLET_CREATING".equals(tL_error2.text) || "WALLET_UNAVAILABLE".equals(tL_error2.text)) {
                        lf5Var.o(null);
                    }
                }
                ArrayList arrayList14 = new ArrayList(arrayList13);
                arrayList13.clear();
                int size7 = arrayList14.size();
                while (i5 < size7) {
                    Object obj8 = arrayList14.get(i5);
                    i5++;
                    ((Runnable) obj8).run();
                }
                break;
            case 7:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((je5) obj3).a((tL_error3 == null && (((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue)) ? null : fh5.z(tL_error3, "closeSession"));
                break;
            case 8:
                fh5 fh5Var = (fh5) obj3;
                TL_wallet.tonConnectSessions tonconnectsessions = (TL_wallet.tonConnectSessions) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                c cVar = fh5Var.b;
                ArrayList arrayList15 = fh5Var.d;
                fh5Var.e = -1;
                if (tL_error4 != null || tonconnectsessions == null) {
                    fh5.z(tL_error4, "getSessions");
                    cVar.Z();
                    break;
                } else {
                    arrayList15.clear();
                    ArrayList<TL_wallet.tonConnectSession> arrayList16 = tonconnectsessions.sessions;
                    if (arrayList16 != null) {
                        arrayList15.addAll(arrayList16);
                    }
                    cVar.Z();
                    break;
                }
            case 9:
                ((xh5) obj3).h0((ArrayList) obj, (suc) obj2);
                break;
            case 10:
                ((ArrayList) obj).add(htc.j(-1, ((iq5) obj3).S1));
                break;
            case 11:
                hr5 hr5Var = (hr5) obj3;
                ArrayList arrayList17 = (ArrayList) obj;
                ArrayList arrayList18 = new ArrayList(0);
                hr5Var.c = arrayList18;
                arrayList18.addAll(or5.a(hr5Var.a).f);
                if (!hr5Var.c.isEmpty()) {
                    for (int i20 = 0; i20 < hr5Var.c.size(); i20++) {
                        String str5 = (String) hr5Var.c.get(i20);
                        if (str5.startsWith("#") || str5.startsWith("$")) {
                            arrayList17.add(htc.c(i20 + 1, str5.startsWith("$") ? R.drawable.menu_cashtag : R.drawable.menu_hashtag, str5.substring(1)));
                        }
                    }
                    arrayList17.add(htc.c(0, R.drawable.msg_clear_recent, xo6.M0(2131752012, null)));
                    break;
                }
                break;
            case 12:
                pr5 pr5Var = (pr5) obj3;
                ArrayList arrayList19 = (ArrayList) obj;
                ArrayList arrayList20 = pr5Var.U;
                boolean z3 = pr5Var.V && (hpbVar = pr5Var.W) != null && hpbVar.i.size() > 0;
                if (z3) {
                    hpb hpbVar2 = pr5Var.W;
                    int i21 = rq7.b;
                    htc M6 = htc.M(rq7.class);
                    M6.H = hpbVar2;
                    arrayList19.add(M6);
                }
                pr5Var.X = z3;
                while (i4 < arrayList20.size()) {
                    int i22 = i4 + 1;
                    fi7 fi7Var = (fi7) arrayList20.get(i4);
                    htc htcVar = new htc(33);
                    htcVar.d = i22;
                    htcVar.H = fi7Var;
                    arrayList19.add(htcVar);
                    i4 = i22;
                }
                if (pr5Var.Y || !pr5Var.b0) {
                    arrayList19.add(htc.q(-2, 1));
                    arrayList19.add(htc.q(-3, 1));
                    arrayList19.add(htc.q(-4, 1));
                }
                if (!pr5Var.X && z3) {
                    cn.g3(new rb5(pr5Var, (byte) 19));
                    break;
                }
                break;
            case 13:
                c76 c76Var = (c76) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Bitmap bitmap2 = (Bitmap) obj2;
                g76 g76Var = c76Var.O;
                g76Var.f.setAlpha(1.0f);
                if (g76Var.u) {
                    c76Var.d = bitmap;
                }
                gb5 gb5Var = g76Var.n;
                if (gb5Var != null) {
                    gb5Var.b(bitmap2);
                    vn0.d(g76Var.n, c76Var);
                    ViewGroup viewGroup = g76Var.H;
                    if (viewGroup != null) {
                        viewGroup.invalidate();
                        break;
                    }
                }
                break;
            case 14:
                kj6 kj6Var = (kj6) obj3;
                TL_aicompose.Tones tones = (TL_aicompose.Tones) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                kj6Var.c();
                if (tones instanceof TL_aicompose.TL_tones) {
                    TL_aicompose.TL_tones tL_tones = (TL_aicompose.TL_tones) tones;
                    pq7.v1(kj6Var.b).o4(tL_tones.users, false);
                    e T = LaunchActivity.T();
                    if (T != null && !tL_tones.tones.isEmpty()) {
                        new e0(T.getContext(), tL_tones.tones.get(0), T.getResourceProvider()).show();
                        break;
                    }
                } else if (tL_error5 != null) {
                    if ("AICOMPOSE_TONE_SLUG_INVALID".equalsIgnoreCase(tL_error5.text)) {
                        ax2.v(null, 2131754971, kj6.d(), R.raw.error, 36);
                        break;
                    } else {
                        kj6.d().g0(tL_error5, false);
                        break;
                    }
                }
                break;
            case 15:
                dq6 dq6Var = (dq6) obj3;
                ArrayList arrayList21 = (ArrayList) obj;
                String M04 = xo6.M0(2131752641, null);
                String M05 = xo6.M0(2131752635, null);
                htc htcVar2 = new htc(2);
                htcVar2.m = M04;
                htcVar2.p = M05;
                htcVar2.k = R.raw.biz_map;
                arrayList21.add(htcVar2);
                arrayList21.add(htc.k(dq6Var.d));
                arrayList21.add(htc.E(null));
                htc i23 = htc.i(1, xo6.M0(2131752634, null));
                i23.N(dq6Var.x != null);
                arrayList21.add(i23);
                if (dq6Var.x != null) {
                    arrayList21.add(htc.k(dq6Var.f));
                }
                arrayList21.add(htc.E(null));
                if (dq6Var.w != null && (dq6Var.x != null || !TextUtils.isEmpty(dq6Var.y))) {
                    z2 = true;
                }
                dq6Var.J = z2;
                if (z2) {
                    htc e2 = htc.e(2, xo6.M0(2131752639, null));
                    e2.s = true;
                    arrayList21.add(e2);
                    arrayList21.add(htc.E(null));
                }
                dq6Var.g0(true);
                break;
            case 16:
                qt6 qt6Var = (qt6) obj3;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                ev6 ev6Var = qt6Var.U;
                qt6Var.N = false;
                if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
                    qt6Var.n();
                    ev6Var.b2(false, true);
                    qt6Var.postDelayed(new pc6(qt6Var, auth_authorization, (byte) 29), 150L);
                    break;
                } else {
                    ev6Var.O1(false, true);
                    if (tL_error6.text.contains("PHONE_NUMBER_INVALID")) {
                        ev6Var.P1(xo6.M0(2131745629, null), xo6.M0(2131748818, "InvalidPhoneNumber"));
                        break;
                    } else if (!tL_error6.text.contains("PHONE_CODE_EMPTY") && !tL_error6.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error6.text.contains("PHONE_CODE_EXPIRED")) {
                            qt6Var.c(true);
                            ev6Var.a2(0, true, null, true);
                            ev6Var.P1(xo6.M0(2131745629, null), xo6.M0(2131751944, "CodeExpired"));
                            break;
                        } else if (tL_error6.text.contains("FIRSTNAME_INVALID")) {
                            ev6Var.P1(xo6.M0(2131745629, null), xo6.M0(2131748821, "InvalidFirstName"));
                            break;
                        } else if (tL_error6.text.contains("LASTNAME_INVALID")) {
                            ev6Var.P1(xo6.M0(2131745629, null), xo6.M0(2131748819, "InvalidLastName"));
                            break;
                        } else {
                            ev6Var.P1(xo6.M0(2131745629, null), tL_error6.text);
                            break;
                        }
                    } else {
                        ev6Var.P1(xo6.M0(2131745629, null), xo6.M0(2131748822, "InvalidCode"));
                        break;
                    }
                }
                break;
            case 17:
                x57 x57Var = (x57) obj3;
                TLRPC.contacts_TopPeers contacts_toppeers = (TLRPC.contacts_TopPeers) obj;
                if (contacts_toppeers instanceof TLRPC.TL_contacts_topPeers) {
                    TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) contacts_toppeers;
                    x57Var.getMessagesController().o4(tL_contacts_topPeers.users, false);
                    x57Var.getMessagesController().h4(tL_contacts_topPeers.chats, false);
                    int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    for (int i24 = 0; i24 < tL_contacts_topPeers.categories.size(); i24++) {
                        TLRPC.TL_topPeerCategoryPeers tL_topPeerCategoryPeers = tL_contacts_topPeers.categories.get(i24);
                        TLRPC.TopPeerCategory topPeerCategory = tL_topPeerCategoryPeers.category;
                        boolean z4 = topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsInline;
                        ArrayList<TLRPC.TL_topPeer> arrayList22 = tL_topPeerCategoryPeers.peers;
                        if (z4) {
                            x57Var.n1 = arrayList22;
                            x57Var.getUserConfig().I = currentTimeMillis;
                        } else if (topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsApp) {
                            x57Var.p1 = arrayList22;
                            x57Var.getUserConfig().K = currentTimeMillis;
                        } else if (topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsGuestChat) {
                            x57Var.o1 = arrayList22;
                            x57Var.getUserConfig().J = currentTimeMillis;
                        } else {
                            x57Var.m1 = arrayList22;
                            long e3 = x57Var.getUserConfig().e();
                            int i25 = 0;
                            while (true) {
                                if (i25 < x57Var.m1.size()) {
                                    if (((TLRPC.TL_topPeer) x57Var.m1.get(i25)).peer.user_id == e3) {
                                        x57Var.m1.remove(i25);
                                    } else {
                                        i25++;
                                    }
                                }
                            }
                            x57Var.getUserConfig().H = (int) (System.currentTimeMillis() / 1000);
                        }
                    }
                    x57Var.getUserConfig().u(false);
                    x57Var.p();
                    x57Var.getNotificationCenter().k(84, new Object[0]);
                    x57Var.getNotificationCenter().k(85, new Object[0]);
                    x57Var.getNotificationCenter().k(86, new Object[0]);
                    x57Var.getNotificationCenter().k(87, new Object[0]);
                    x57Var.getMessagesStorage().a.b(new kt6((Object) x57Var, (Object) tL_contacts_topPeers, (byte) 23));
                    break;
                } else if (contacts_toppeers instanceof TLRPC.TL_contacts_topPeersDisabled) {
                    x57Var.getUserConfig().Z = false;
                    x57Var.getUserConfig().s = (int) (System.currentTimeMillis() / 1000);
                    x57Var.getUserConfig().u(false);
                    x57Var.I();
                    break;
                }
                break;
            case 18:
                pd8 pd8Var = (pd8) obj3;
                pd8Var.D0 = ((Integer) obj).intValue();
                pd8Var.E0 = ((Integer) obj2).intValue();
                cn.h3(new j57(pd8Var, b2), 60L);
                break;
            case 19:
                oy2 oy2Var = (oy2) obj3;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                if (((TLRPC.TL_error) obj2) == null && messages_messages != null && (arrayList2 = messages_messages.messages) != null && !arrayList2.isEmpty()) {
                    i3 = messages_messages.messages.get(0).id;
                }
                cn.g3(new ho7(oy2Var, i3, (byte) 1));
                break;
            case 20:
                es2 es2Var = (es2) obj3;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                if (tL_error7 != null) {
                    es2Var.a(null, tL_error7);
                    break;
                } else {
                    es2Var.a(new TLRPC.TL_boolTrue(), null);
                    break;
                }
            case 21:
                ea1 ea1Var = (ea1) obj3;
                TL_account.WebBrowserSettings webBrowserSettings = (TL_account.WebBrowserSettings) obj;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj2;
                if (webBrowserSettings instanceof TL_account.TL_webBrowserSettings) {
                    TL_account.TL_webBrowserSettings tL_webBrowserSettings = (TL_account.TL_webBrowserSettings) webBrowserSettings;
                    ea1Var.a(Boolean.FALSE, tL_webBrowserSettings, Long.valueOf(tL_webBrowserSettings.hash), Boolean.TRUE);
                    break;
                } else if (webBrowserSettings instanceof TL_account.TL_webBrowserSettingsNotModified) {
                    Boolean bool = Boolean.TRUE;
                    ea1Var.a(bool, null, 0L, bool);
                    break;
                } else {
                    tk4.d("getting web settings error ".concat(tL_error8 != null ? tL_error8.code + " " + tL_error8.text : ""));
                    Boolean bool2 = Boolean.FALSE;
                    if (tL_error8 != null && ((i2 = tL_error8.code) == -2000 || i2 == -2001)) {
                        z = false;
                    }
                    ea1Var.a(bool2, null, 0L, Boolean.valueOf(z));
                    break;
                }
            case 22:
                ((ArrayList) obj).add(htc.k(((oz7) obj3).S1));
                break;
            case 23:
                final i18 i18Var = (i18) obj3;
                final long longValue = ((Long) obj).longValue();
                g76 K = g76.K(i18Var, (View) obj2);
                K.Z(l8c.Z(cn.M(16.0f), i18Var.getThemedColor(l8c.X5)));
                K.s = (short) 51;
                K.Y(5);
                K.b(R.drawable.msg_message, xo6.M0(2131747842, null), new Runnable() { // from class: f18
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        long j3 = longValue;
                        i18 i18Var2 = i18Var;
                        switch (b4) {
                            case 0:
                                i18Var2.p0(j3);
                                break;
                            default:
                                i18Var2.n0(j3);
                                break;
                        }
                    }
                }, false);
                String M06 = xo6.M0(2131747373, null);
                final byte b4 = true ? (byte) 1 : (byte) 0;
                K.b(R.drawable.msg_viewintopic, M06, new Runnable() { // from class: f18
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b4;
                        long j3 = longValue;
                        i18 i18Var2 = i18Var;
                        switch (b42) {
                            case 0:
                                i18Var2.p0(j3);
                                break;
                            default:
                                i18Var2.n0(j3);
                                break;
                        }
                    }
                }, false);
                K.c0();
                break;
            case 24:
                x88 x88Var = (x88) obj3;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                TextView textView = x88Var.Z1;
                x88Var.d2 = null;
                if (wallettransaction2 != null) {
                    long j3 = wallettransaction2.fee;
                    if (j3 > 0) {
                        x88Var.e2 = j3;
                        textView.setText(xo6.a0(null, null, 2131749477, z98.n(j3)));
                        if (!x88Var.j2) {
                            x88Var.j2 = false;
                            cn.r(x88Var.k2);
                            x88Var.b2.setLoading(false);
                            x88Var.W0();
                            break;
                        }
                    }
                }
                textView.setVisibility(8);
                if (!x88Var.j2) {
                }
                break;
            case 25:
                ((la8) obj3).i0((ArrayList) obj);
                break;
            case 26:
                na8 na8Var = (na8) obj3;
                ArrayList arrayList23 = (ArrayList) obj;
                ArrayList arrayList24 = na8Var.b;
                String M07 = xo6.M0(2131752695, null);
                htc htcVar3 = new htc(9);
                htcVar3.d = -1;
                htcVar3.m = M07;
                htcVar3.N(na8Var.r);
                arrayList23.add(htcVar3);
                arrayList23.add(htc.E(null));
                if (na8Var.r) {
                    for (int i26 = 0; i26 < arrayList24.size(); i26++) {
                        if (i26 > 0) {
                            arrayList23.add(htc.E(null));
                        }
                        ka8 ka8Var = (ka8) arrayList24.get(i26);
                        if (!na8Var.g0()) {
                            int i27 = i26 * 3;
                            arrayList23.add(htc.f(xo6.M0(2131752694, null), ka8.a(ka8Var.a), i27));
                            arrayList23.add(htc.f(xo6.M0(2131752700, null), ka8.a(ka8Var.b), i27 + 1));
                            htc e4 = htc.e(i27 + 2, xo6.M0(2131745882, null));
                            e4.s = true;
                            arrayList23.add(e4);
                        }
                    }
                    if (na8Var.h0()) {
                        arrayList23.add(htc.E(null));
                        htc c2 = htc.c(-2, R.drawable.menu_premium_clock_add, xo6.M0(2131752701, null));
                        c2.r = true;
                        arrayList23.add(c2);
                    }
                    arrayList23.add(htc.E(xo6.M0(2131752696, null)));
                    break;
                }
                break;
            case 27:
                xd8 xd8Var = (xd8) obj3;
                xd8Var.U(xd8Var.a0((TLRPC.MessageMedia) obj, (TL_stories.MediaArea) obj2));
                break;
            case 28:
                ((rvb) obj3).R(((Float) obj2).floatValue(), (Bitmap) obj);
                break;
            default:
                kz8 kz8Var = (kz8) obj3;
                gb5 gb5Var2 = kz8Var.J;
                Bitmap bitmap3 = (Bitmap) obj2;
                kz8Var.s = (Bitmap) obj;
                Paint paint = new Paint(1);
                kz8Var.x = paint;
                Bitmap bitmap4 = kz8Var.s;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap4, tileMode, tileMode);
                kz8Var.w = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                cn.i(colorMatrix, l8c.I.o() ? 0.05f : 0.25f);
                cn.h(colorMatrix, l8c.I.o() ? -0.02f : -0.04f);
                kz8Var.x.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                kz8Var.y = new Matrix();
                gb5Var2.b(bitmap3);
                vn0.d(gb5Var2, kz8Var.c);
                kz8Var.K.d();
                break;
        }
    }

    public /* synthetic */ o35(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
