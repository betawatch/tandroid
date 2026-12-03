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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ax4 implements jic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ax4(c cVar, p pVar) {
        this.a = (byte) 5;
        this.b = pVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01b5  */
    @Override // jic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        qic qicVar;
        float f;
        float f2;
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        mk0 mk0Var;
        float f3;
        TL_stars.StarsAmount starsAmount;
        lbb lbbVar;
        ArrayList<TLRPC.Message> arrayList5;
        int i3;
        byte b = this.a;
        byte b2 = 9;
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
                cx4 cx4Var = (cx4) obj3;
                if (obj != null && cx4Var.k1 == null && (obj instanceof ms6) && (qicVar = cx4Var.l1) != null) {
                    qicVar.a((ms6) obj);
                    break;
                }
                break;
            case 1:
                yy4 yy4Var = (yy4) obj3;
                TL_payments.StarGiftActiveAuctions starGiftActiveAuctions = (TL_payments.StarGiftActiveAuctions) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (starGiftActiveAuctions != null && tL_error == null && (starGiftActiveAuctions instanceof TL_payments.TL_starGiftActiveAuctions)) {
                    TL_payments.TL_starGiftActiveAuctions tL_starGiftActiveAuctions = (TL_payments.TL_starGiftActiveAuctions) starGiftActiveAuctions;
                    yy4Var.getMessagesController().k4(tL_starGiftActiveAuctions.users, false);
                    yy4Var.getMessagesController().d4(tL_starGiftActiveAuctions.chats, false);
                    ArrayList<TL_stars.TL_StarGiftActiveAuctionState> arrayList6 = tL_starGiftActiveAuctions.auctions;
                    int size = arrayList6.size();
                    int i6 = 0;
                    while (i6 < size) {
                        TL_stars.TL_StarGiftActiveAuctionState tL_StarGiftActiveAuctionState = arrayList6.get(i6);
                        i6++;
                        TL_stars.TL_StarGiftActiveAuctionState tL_StarGiftActiveAuctionState2 = tL_StarGiftActiveAuctionState;
                        yy4Var.a(tL_StarGiftActiveAuctionState2.gift, tL_StarGiftActiveAuctionState2.state, tL_StarGiftActiveAuctionState2.user_state);
                    }
                    break;
                }
                break;
            case 2:
                l05 l05Var = (l05) obj3;
                ArrayList arrayList7 = (ArrayList) obj;
                ((lfc) obj2).G = true;
                if (l05Var.f2) {
                    float f4 = 8.0f;
                    arrayList7.add(cec.E(pl.M(8.0f) + a.getCurrentActionBarHeight()));
                    if (TextUtils.isEmpty(l05Var.g2)) {
                        f = 8.0f;
                        TLRPC.UserFull Y1 = ah7.s1(l05Var.a).Y1(ygc.h(l05Var.a).e());
                        if (Y1 == null) {
                            ah7.s1(l05Var.a).f3(ygc.h(l05Var.a).f(), 0, true, null);
                        }
                        if (l05Var.R1 != null) {
                            int size2 = arrayList7.size();
                            if (l05Var.R1.b) {
                                qo2 qo2Var = l05Var.S1;
                                if (qo2Var == null) {
                                    qo2Var = l05Var.V0(R.drawable.filled_gift_send, wtb.v0(wtb.Fi, l05Var.H0));
                                    l05Var.S1 = qo2Var;
                                }
                                String M0 = qf6.M0(2131750058, null);
                                int i7 = i05.b;
                                cec L = cec.L(i05.class);
                                f3 = 56.0f;
                                L.d = -97;
                                L.l = qo2Var;
                                L.m = M0;
                                L.n = null;
                                arrayList7.add(L);
                            } else {
                                f3 = 56.0f;
                            }
                            j05 j05Var = l05Var.R1;
                            if (j05Var.c) {
                                int i8 = j05Var.d;
                                String G = i8 > 0 ? qf6.G(i8, "Gift2ExportTONUnlocksIn", new Object[0]) : null;
                                if (ah7.s1(l05Var.a).n4.w0.f) {
                                    if (l05Var.T1 == null) {
                                        l05Var.T1 = l05Var.V0(R.drawable.filled_wallet_move, wtb.v0(wtb.Fi, l05Var.H0));
                                    }
                                    String y = c.D(l05Var.a).y();
                                    if (G != null || y == null || y.length() < 20) {
                                        f2 = 12.0f;
                                    } else {
                                        int v0 = wtb.v0(wtb.r5, l05Var.H0);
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
                                            spannableStringBuilder.setSpan(new e05(v0, i11 == 2), length2, spannableStringBuilder.length(), 33);
                                            i11++;
                                        }
                                        G = spannableStringBuilder;
                                    }
                                    qo2 qo2Var2 = l05Var.T1;
                                    String M02 = qf6.M0(2131750055, null);
                                    int i12 = i05.b;
                                    cec L2 = cec.L(i05.class);
                                    L2.d = -98;
                                    L2.l = qo2Var2;
                                    L2.m = M02;
                                    L2.n = G;
                                    arrayList7.add(L2);
                                } else {
                                    f2 = 12.0f;
                                    qo2 qo2Var3 = l05Var.U1;
                                    if (qo2Var3 == null) {
                                        qo2Var3 = l05Var.V0(R.drawable.fragment, -16777216);
                                        l05Var.U1 = qo2Var3;
                                    }
                                    String M03 = qf6.M0(2131749928, null);
                                    int i13 = i05.b;
                                    cec L3 = cec.L(i05.class);
                                    L3.d = -99;
                                    L3.l = qo2Var3;
                                    L3.m = M03;
                                    L3.n = G;
                                    arrayList7.add(L3);
                                }
                            } else {
                                f2 = 12.0f;
                            }
                            i = pl.M(f3) * (arrayList7.size() - size2);
                        } else {
                            f2 = 12.0f;
                            i = 0;
                        }
                        if (!l05Var.O1 && l05Var.Q1 == null && l05Var.R1 == null && Y1 != null && Y1.birthday == null) {
                            cec c = cec.c(1, R.drawable.menu_birthday, qf6.M0(2131749339, null));
                            c.r = true;
                            arrayList7.add(c);
                            i += pl.M(50.0f);
                        }
                        if (l05Var.P1 != null) {
                            arrayList = arrayList7;
                            i = i + l05Var.U0(arrayList, 2, qf6.M0(2131753696, null), l05Var.P1.c, null) + l05Var.U0(arrayList, 3, qf6.M0(2131753689, null), l05Var.P1.b, null) + l05Var.U0(arrayList, 4, qf6.M0(2131753690, null), l05Var.P1.d, null);
                        } else {
                            arrayList = arrayList7;
                        }
                        TLRPC.User f5 = ygc.h(l05Var.a).f();
                        if (!l05Var.O1 && l05Var.Q1 == null && l05Var.R1 == null && f5 != null) {
                            ArrayList arrayList8 = new ArrayList(1);
                            arrayList8.add(f5);
                            i += l05Var.U0(arrayList, 5, qf6.M0(2131750050, null), arrayList8, qf6.M0(2131750051, null));
                        }
                        ah7 s1 = ah7.s1(l05Var.a);
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = l05Var.a2;
                        int size3 = arrayList10.size();
                        int i14 = 0;
                        while (i14 < size3) {
                            Object obj4 = arrayList10.get(i14);
                            i14++;
                            TLRPC.User X1 = s1.X1(Long.valueOf(((TLRPC.TL_topPeer) obj4).peer.user_id));
                            if (X1 != null && !X1.self && !mhc.z(X1)) {
                                long j = X1.id;
                                mk0 mk0Var2 = l05Var.P1;
                                if (mk0Var2 == null || !mk0Var2.a(j)) {
                                    arrayList9.add(X1);
                                }
                            }
                        }
                        if (!l05Var.V1.isEmpty()) {
                            HashSet hashSet = new HashSet();
                            int size4 = arrayList9.size();
                            int i15 = 0;
                            while (i15 < size4) {
                                Object obj5 = arrayList9.get(i15);
                                i15++;
                                hashSet.add(Long.valueOf(((TLRPC.User) obj5).id));
                            }
                            ArrayList arrayList11 = l05Var.X1;
                            int size5 = arrayList11.size();
                            int i16 = 0;
                            while (i16 < size5) {
                                Object obj6 = arrayList11.get(i16);
                                i16++;
                                hashSet.add(Long.valueOf(((TLRPC.TL_contact) obj6).user_id));
                            }
                            ArrayList arrayList12 = new ArrayList();
                            for (TLRPC.User user : l05Var.V1.values()) {
                                if (!hashSet.contains(Long.valueOf(user.id))) {
                                    arrayList12.add(user);
                                }
                            }
                            i += l05Var.U0(arrayList, 7, null, arrayList12, null);
                        }
                        ArrayList arrayList13 = arrayList9;
                        int U0 = i + l05Var.U0(arrayList, 6, qf6.M0(2131749453, null), arrayList9, null);
                        long e = ygc.h(l05Var.a).e();
                        int i17 = 0;
                        while (i17 < l05Var.Z1.size()) {
                            String str = (String) l05Var.Z1.get(i17);
                            ArrayList arrayList14 = (ArrayList) l05Var.Y1.get(str);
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
                                    if (j2 != e && ((mk0Var = l05Var.P1) == null || !mk0Var.a(j2))) {
                                        TLRPC.User X12 = s1.X1(Long.valueOf(tL_contact.user_id));
                                        if (X12 != null) {
                                            arrayList13.add(X12);
                                        }
                                    }
                                }
                                arrayList3 = arrayList13;
                                int U02 = l05Var.U0(arrayList, i17 + 8, str.toUpperCase(), arrayList3, null);
                                arrayList4 = arrayList;
                                U0 += U02;
                            }
                            i17++;
                            arrayList = arrayList4;
                            arrayList13 = arrayList3;
                        }
                        arrayList2 = arrayList;
                        i2 = U0;
                    } else if (l05Var.b2.isEmpty() && l05Var.c2.isEmpty()) {
                        if (l05Var.h2 >= 0) {
                            int d1 = l05.d1(null, arrayList7);
                            for (int i19 = 0; i19 < 3; i19++) {
                                arrayList7.add(cec.q(i19, 6));
                            }
                            i2 = pl.M(168.0f) + d1;
                        } else {
                            arrayList7.add(f32.i(qf6.M0(2131745519, null), qf6.M0(2131747885, null)));
                            i2 = pl.M(200.0f);
                        }
                        f = 8.0f;
                        f2 = 12.0f;
                        arrayList2 = arrayList7;
                    } else {
                        int U03 = l05Var.U0(arrayList7, 1, null, l05Var.b2, null);
                        boolean isEmpty = l05Var.b2.isEmpty();
                        ArrayList arrayList15 = l05Var.c2;
                        int i20 = 0;
                        int i21 = 0;
                        while (i20 < arrayList15.size()) {
                            if (i20 == 0 && isEmpty) {
                                i21 += l05.d1(null, arrayList7);
                            }
                            TLRPC.Chat chat = (TLRPC.Chat) arrayList15.get(i20);
                            int i22 = f05.b;
                            cec L4 = cec.L(f05.class);
                            L4.d = 1;
                            L4.y = -chat.id;
                            L4.H = chat;
                            arrayList7.add(L4);
                            i21 += pl.M(56.0f);
                            i20++;
                            f4 = f4;
                            isEmpty = isEmpty;
                        }
                        f = f4;
                        i2 = U03 + i21;
                        f2 = 12.0f;
                        arrayList2 = arrayList7;
                    }
                    arrayList2.add(cec.D(null));
                    int M = pl.M(f2) + i2;
                    int measuredHeight = l05Var.j1.getMeasuredHeight();
                    if (measuredHeight <= 0) {
                        measuredHeight = pl.q.y;
                    }
                    arrayList2.add(cec.E(Math.max(0, pl.M(2.0f) + (((measuredHeight - pl.m) - (pl.M(f) + a.getCurrentActionBarHeight())) - M))));
                    break;
                }
                break;
            case 3:
                ((i15) obj3).T0((ArrayList) obj, (lfc) obj2);
                break;
            case 4:
                TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus = (TLRPC.TL_starsRevenueStatus) obj;
                ((ey7) obj3).a(Long.valueOf(Math.max(0L, (tL_starsRevenueStatus == null || (starsAmount = tL_starsRevenueStatus.available_balance) == null || !tL_starsRevenueStatus.withdrawal_enabled) ? 0L : starsAmount.amount)), (TLRPC.TL_error) obj2);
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
                a75 a75Var = (a75) obj3;
                TL_wallet.walletStakingInfo walletstakinginfo = (TL_wallet.walletStakingInfo) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                a75Var.d = -1;
                if (walletstakinginfo != null) {
                    a75Var.l(walletstakinginfo);
                    break;
                } else if (tL_error2 != null) {
                    ve4.d("wallet staking: getStakingInfo " + tL_error2.text);
                    if ("WALLET_STAKING_DISABLED".equals(tL_error2.text) || "WALLET_CREATING".equals(tL_error2.text) || "WALLET_UNAVAILABLE".equals(tL_error2.text)) {
                        a75Var.l(null);
                        break;
                    }
                }
                break;
            case 7:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((v65) obj3).a((tL_error3 == null && (((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue)) ? null : t85.z(tL_error3, "closeSession"));
                break;
            case 8:
                t85 t85Var = (t85) obj3;
                TL_wallet.tonConnectSessions tonconnectsessions = (TL_wallet.tonConnectSessions) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                c cVar = t85Var.b;
                ArrayList arrayList16 = t85Var.d;
                t85Var.e = -1;
                if (tL_error4 != null || tonconnectsessions == null) {
                    t85.z(tL_error4, "getSessions");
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
                ((k95) obj3).a0((ArrayList) obj, (lfc) obj2);
                break;
            case 10:
                ((ArrayList) obj).add(cec.j(-1, ((sh5) obj3).P1));
                break;
            case 11:
                ri5 ri5Var = (ri5) obj3;
                ArrayList arrayList18 = (ArrayList) obj;
                ArrayList arrayList19 = new ArrayList(0);
                ri5Var.c = arrayList19;
                arrayList19.addAll(yi5.a(ri5Var.a).f);
                if (!ri5Var.c.isEmpty()) {
                    for (int i23 = 0; i23 < ri5Var.c.size(); i23++) {
                        String str3 = (String) ri5Var.c.get(i23);
                        if (str3.startsWith("#") || str3.startsWith("$")) {
                            arrayList18.add(cec.c(i23 + 1, str3.startsWith("$") ? R.drawable.menu_cashtag : R.drawable.menu_hashtag, str3.substring(1)));
                        }
                    }
                    arrayList18.add(cec.c(0, R.drawable.msg_clear_recent, qf6.M0(2131752046, null)));
                    break;
                }
                break;
            case 12:
                zi5 zi5Var = (zi5) obj3;
                ArrayList arrayList20 = (ArrayList) obj;
                ArrayList arrayList21 = zi5Var.R;
                boolean z3 = zi5Var.S && (lbbVar = zi5Var.T) != null && lbbVar.i.size() > 0;
                if (z3) {
                    lbb lbbVar2 = zi5Var.T;
                    int i24 = ch7.b;
                    cec L5 = cec.L(ch7.class);
                    L5.H = lbbVar2;
                    arrayList20.add(L5);
                }
                zi5Var.U = z3;
                while (i4 < arrayList21.size()) {
                    int i25 = i4 + 1;
                    u87 u87Var = (u87) arrayList21.get(i4);
                    cec cecVar = new cec(33);
                    cecVar.d = i25;
                    cecVar.H = u87Var;
                    arrayList20.add(cecVar);
                    i4 = i25;
                }
                if (zi5Var.V || !zi5Var.Y) {
                    arrayList20.add(cec.q(-2, 1));
                    arrayList20.add(cec.q(-3, 1));
                    arrayList20.add(cec.q(-4, 1));
                }
                if (!zi5Var.U && z3) {
                    pl.e3(new sc5(zi5Var, b2));
                    break;
                }
                break;
            case 13:
                zx5 zx5Var = (zx5) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Bitmap bitmap2 = (Bitmap) obj2;
                dy5 dy5Var = zx5Var.G;
                dy5Var.f.setAlpha(1.0f);
                if (dy5Var.u) {
                    zx5Var.c = bitmap;
                }
                y25 y25Var = dy5Var.n;
                if (y25Var != null) {
                    y25Var.a(bitmap2);
                    sl0.d(dy5Var.n, zx5Var);
                    ViewGroup viewGroup = dy5Var.F;
                    if (viewGroup != null) {
                        viewGroup.invalidate();
                        break;
                    }
                }
                break;
            case 14:
                da6 da6Var = (da6) obj3;
                TL_aicompose.Tones tones = (TL_aicompose.Tones) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                da6Var.c();
                if (tones instanceof TL_aicompose.TL_tones) {
                    TL_aicompose.TL_tones tL_tones = (TL_aicompose.TL_tones) tones;
                    ah7.s1(da6Var.b).k4(tL_tones.users, false);
                    e S = LaunchActivity.S();
                    if (S != null && !tL_tones.tones.isEmpty()) {
                        new f0(S.getContext(), tL_tones.tones.get(0), S.getResourceProvider()).show();
                        break;
                    }
                } else if (tL_error5 != null) {
                    if ("AICOMPOSE_TONE_SLUG_INVALID".equalsIgnoreCase(tL_error5.text)) {
                        zt2.v(null, 2131754971, da6.d(), R.raw.error, 36);
                        break;
                    } else {
                        da6.d().g0(tL_error5, false);
                        break;
                    }
                }
                break;
            case 15:
                vg6 vg6Var = (vg6) obj3;
                ArrayList arrayList22 = (ArrayList) obj;
                String M04 = qf6.M0(2131752671, null);
                String M05 = qf6.M0(2131752665, null);
                cec cecVar2 = new cec(2);
                cecVar2.m = M04;
                cecVar2.p = M05;
                cecVar2.k = R.raw.biz_map;
                arrayList22.add(cecVar2);
                arrayList22.add(cec.k(vg6Var.d));
                arrayList22.add(cec.D(null));
                cec i26 = cec.i(1, qf6.M0(2131752664, null));
                i26.M(vg6Var.x != null);
                arrayList22.add(i26);
                if (vg6Var.x != null) {
                    arrayList22.add(cec.k(vg6Var.f));
                }
                arrayList22.add(cec.D(null));
                if (vg6Var.w != null && (vg6Var.x != null || !TextUtils.isEmpty(vg6Var.y))) {
                    z2 = true;
                }
                vg6Var.G = z2;
                if (z2) {
                    cec e2 = cec.e(2, qf6.M0(2131752669, null));
                    e2.s = true;
                    arrayList22.add(e2);
                    arrayList22.add(cec.D(null));
                }
                vg6Var.Z(true);
                break;
            case 16:
                fk6 fk6Var = (fk6) obj3;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                tl6 tl6Var = fk6Var.Q;
                fk6Var.J = false;
                if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
                    fk6Var.n();
                    tl6Var.K1(false, true);
                    fk6Var.postDelayed(new y96(fk6Var, auth_authorization, (byte) 15), 150L);
                    break;
                } else {
                    tl6Var.y1(false, true);
                    if (tL_error6.text.contains("PHONE_NUMBER_INVALID")) {
                        tl6Var.z1(qf6.M0(2131745782, null), qf6.M0(2131748925, "InvalidPhoneNumber"));
                        break;
                    } else if (!tL_error6.text.contains("PHONE_CODE_EMPTY") && !tL_error6.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error6.text.contains("PHONE_CODE_EXPIRED")) {
                            fk6Var.c(true);
                            tl6Var.J1(0, true, null, true);
                            tl6Var.z1(qf6.M0(2131745782, null), qf6.M0(2131751978, "CodeExpired"));
                            break;
                        } else if (tL_error6.text.contains("FIRSTNAME_INVALID")) {
                            tl6Var.z1(qf6.M0(2131745782, null), qf6.M0(2131748928, "InvalidFirstName"));
                            break;
                        } else if (tL_error6.text.contains("LASTNAME_INVALID")) {
                            tl6Var.z1(qf6.M0(2131745782, null), qf6.M0(2131748926, "InvalidLastName"));
                            break;
                        } else {
                            tl6Var.z1(qf6.M0(2131745782, null), tL_error6.text);
                            break;
                        }
                    } else {
                        tl6Var.z1(qf6.M0(2131745782, null), qf6.M0(2131748929, "InvalidCode"));
                        break;
                    }
                }
                break;
            case 17:
                iw6 iw6Var = (iw6) obj3;
                TLRPC.contacts_TopPeers contacts_toppeers = (TLRPC.contacts_TopPeers) obj;
                if (contacts_toppeers instanceof TLRPC.TL_contacts_topPeers) {
                    TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) contacts_toppeers;
                    iw6Var.getMessagesController().k4(tL_contacts_topPeers.users, false);
                    iw6Var.getMessagesController().d4(tL_contacts_topPeers.chats, false);
                    int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    for (int i27 = 0; i27 < tL_contacts_topPeers.categories.size(); i27++) {
                        TLRPC.TL_topPeerCategoryPeers tL_topPeerCategoryPeers = tL_contacts_topPeers.categories.get(i27);
                        TLRPC.TopPeerCategory topPeerCategory = tL_topPeerCategoryPeers.category;
                        boolean z4 = topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsInline;
                        ArrayList<TLRPC.TL_topPeer> arrayList23 = tL_topPeerCategoryPeers.peers;
                        if (z4) {
                            iw6Var.k1 = arrayList23;
                            iw6Var.getUserConfig().F = currentTimeMillis;
                        } else if (topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsApp) {
                            iw6Var.m1 = arrayList23;
                            iw6Var.getUserConfig().H = currentTimeMillis;
                        } else if (topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsGuestChat) {
                            iw6Var.l1 = arrayList23;
                            iw6Var.getUserConfig().G = currentTimeMillis;
                        } else {
                            iw6Var.j1 = arrayList23;
                            long e3 = iw6Var.getUserConfig().e();
                            int i28 = 0;
                            while (true) {
                                if (i28 < iw6Var.j1.size()) {
                                    if (((TLRPC.TL_topPeer) iw6Var.j1.get(i28)).peer.user_id == e3) {
                                        iw6Var.j1.remove(i28);
                                    } else {
                                        i28++;
                                    }
                                }
                            }
                            iw6Var.getUserConfig().E = (int) (System.currentTimeMillis() / 1000);
                        }
                    }
                    iw6Var.getUserConfig().u(false);
                    iw6Var.o();
                    iw6Var.getNotificationCenter().k(82, new Object[0]);
                    iw6Var.getNotificationCenter().k(83, new Object[0]);
                    iw6Var.getNotificationCenter().k(84, new Object[0]);
                    iw6Var.getNotificationCenter().k(85, new Object[0]);
                    iw6Var.getMessagesStorage().a.b(new nr6(iw6Var, tL_contacts_topPeers, b3));
                    break;
                } else if (contacts_toppeers instanceof TLRPC.TL_contacts_topPeersDisabled) {
                    iw6Var.getUserConfig().W = false;
                    iw6Var.getUserConfig().s = (int) (System.currentTimeMillis() / 1000);
                    iw6Var.getUserConfig().u(false);
                    iw6Var.H();
                    break;
                }
                break;
            case 18:
                t18 t18Var = (t18) obj3;
                t18Var.A0 = ((Integer) obj).intValue();
                t18Var.B0 = ((Integer) obj2).intValue();
                pl.f3(new rc6(t18Var, (byte) 26), 60L);
                break;
            case 19:
                mv2 mv2Var = (mv2) obj3;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                if (((TLRPC.TL_error) obj2) == null && messages_messages != null && (arrayList5 = messages_messages.messages) != null && !arrayList5.isEmpty()) {
                    i5 = messages_messages.messages.get(0).id;
                }
                pl.e3(new qe7(mv2Var, i5, (byte) 1));
                break;
            case 20:
                cp2 cp2Var = (cp2) obj3;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                if (tL_error7 != null) {
                    cp2Var.a(null, tL_error7);
                    break;
                } else {
                    cp2Var.a(new TLRPC.TL_boolTrue(), null);
                    break;
                }
            case 21:
                z71 z71Var = (z71) obj3;
                TL_account.WebBrowserSettings webBrowserSettings = (TL_account.WebBrowserSettings) obj;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj2;
                if (webBrowserSettings instanceof TL_account.TL_webBrowserSettings) {
                    TL_account.TL_webBrowserSettings tL_webBrowserSettings = (TL_account.TL_webBrowserSettings) webBrowserSettings;
                    z71Var.a(Boolean.FALSE, tL_webBrowserSettings, Long.valueOf(tL_webBrowserSettings.hash), Boolean.TRUE);
                    break;
                } else if (webBrowserSettings instanceof TL_account.TL_webBrowserSettingsNotModified) {
                    Object obj8 = Boolean.TRUE;
                    z71Var.a(obj8, null, 0L, obj8);
                    break;
                } else {
                    ve4.d("getting web settings error ".concat(tL_error8 != null ? tL_error8.code + " " + tL_error8.text : ""));
                    Object obj9 = Boolean.FALSE;
                    if (tL_error8 != null && ((i3 = tL_error8.code) == -2000 || i3 == -2001)) {
                        z = false;
                    }
                    z71Var.a(obj9, null, 0L, Boolean.valueOf(z));
                    break;
                }
                break;
            case 22:
                ((ArrayList) obj).add(cec.k(((mp7) obj3).P1));
                break;
            case 23:
                kx7 kx7Var = (kx7) obj3;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                TextView textView = kx7Var.W1;
                kx7Var.a2 = null;
                if (wallettransaction2 != null) {
                    long j3 = wallettransaction2.fee;
                    if (j3 > 0) {
                        kx7Var.b2 = j3;
                        textView.setText(qf6.a0(null, null, 2131749569, gy7.m(j3)));
                        if (!kx7Var.g2) {
                            kx7Var.g2 = false;
                            pl.r(kx7Var.h2);
                            kx7Var.Y1.setLoading(false);
                            kx7Var.V0();
                            break;
                        }
                    }
                }
                textView.setVisibility(8);
                if (!kx7Var.g2) {
                }
                break;
            case 24:
                ((ty7) obj3).b0((ArrayList) obj);
                break;
            case 25:
                vy7 vy7Var = (vy7) obj3;
                ArrayList arrayList24 = (ArrayList) obj;
                ArrayList arrayList25 = vy7Var.b;
                String M06 = qf6.M0(2131752725, null);
                cec cecVar3 = new cec(9);
                cecVar3.d = -1;
                cecVar3.m = M06;
                cecVar3.M(vy7Var.r);
                arrayList24.add(cecVar3);
                arrayList24.add(cec.D(null));
                if (vy7Var.r) {
                    for (int i29 = 0; i29 < arrayList25.size(); i29++) {
                        if (i29 > 0) {
                            arrayList24.add(cec.D(null));
                        }
                        sy7 sy7Var = (sy7) arrayList25.get(i29);
                        if (!vy7Var.Z()) {
                            int i30 = i29 * 3;
                            arrayList24.add(cec.f(qf6.M0(2131752724, null), sy7.a(sy7Var.a), i30));
                            arrayList24.add(cec.f(qf6.M0(2131752730, null), sy7.a(sy7Var.b), i30 + 1));
                            cec e4 = cec.e(i30 + 2, qf6.M0(2131746035, null));
                            e4.s = true;
                            arrayList24.add(e4);
                        }
                    }
                    if (vy7Var.a0()) {
                        arrayList24.add(cec.D(null));
                        cec c2 = cec.c(-2, R.drawable.menu_premium_clock_add, qf6.M0(2131752731, null));
                        c2.r = true;
                        arrayList24.add(c2);
                    }
                    arrayList24.add(cec.D(qf6.M0(2131752726, null)));
                    break;
                }
                break;
            case 26:
                c28 c28Var = (c28) obj3;
                c28Var.c0(c28Var.i0((TLRPC.MessageMedia) obj, (TL_stories.MediaArea) obj2));
                break;
            case 27:
                ((nhb) obj3).Z(((Float) obj2).floatValue(), (Bitmap) obj);
                break;
            case 28:
                pn8 pn8Var = (pn8) obj3;
                y25 y25Var2 = pn8Var.G;
                Bitmap bitmap3 = (Bitmap) obj2;
                pn8Var.s = (Bitmap) obj;
                Paint paint = new Paint(1);
                pn8Var.x = paint;
                Bitmap bitmap4 = pn8Var.s;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap4, tileMode, tileMode);
                pn8Var.w = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                pl.i(colorMatrix, wtb.I.o() ? 0.05f : 0.25f);
                pl.h(colorMatrix, wtb.I.o() ? -0.02f : -0.04f);
                pn8Var.x.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                pn8Var.y = new Matrix();
                y25Var2.a(bitmap3);
                sl0.d(y25Var2, pn8Var.c);
                pn8Var.H.d();
                break;
            default:
                ArrayList arrayList26 = (ArrayList) obj;
                b7b b7bVar = ((sn8) obj3).P1;
                if (b7bVar != null) {
                    arrayList26.add(cec.E(pl.M(12.0f)));
                    arrayList26.add(cec.h(0, 0, b7bVar));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ax4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
