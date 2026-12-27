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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j35 implements jhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j35(c cVar, b0f b0fVar) {
        this.a = (byte) 5;
        this.b = b0fVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0195  */
    @Override // jhe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        qhe qheVar;
        float f;
        int i;
        int i2;
        String str;
        ArrayList arrayList;
        TLRPC.User b2;
        TL_stars.StarsAmount starsAmount;
        apb apbVar;
        ArrayList<TLRPC.Message> arrayList2;
        int i3;
        byte b = this.a;
        byte b3 = 20;
        byte b4 = 6;
        boolean z = true;
        z = true;
        final byte b5 = 0;
        r12 = 0;
        r12 = 0;
        r12 = 0;
        int i4 = 0;
        r12 = false;
        boolean z2 = false;
        int i5 = 0;
        int i6 = 0;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                l35 l35Var = (l35) obj3;
                if (obj != null && l35Var.n1 == null && (obj instanceof t17) && (qheVar = l35Var.o1) != null) {
                    qheVar.a((t17) obj);
                    break;
                }
                break;
            case 1:
                h55 h55Var = (h55) obj3;
                joc jocVar = (joc) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (jocVar != null && tL_error == null && (jocVar instanceof koc)) {
                    koc kocVar = (koc) jocVar;
                    h55Var.getMessagesController().q4(kocVar.users, false);
                    h55Var.getMessagesController().j4(kocVar.chats, false);
                    ArrayList<y8c> arrayList3 = kocVar.auctions;
                    int size = arrayList3.size();
                    int i7 = 0;
                    while (i7 < size) {
                        y8c y8cVar = arrayList3.get(i7);
                        i7++;
                        y8c y8cVar2 = y8cVar;
                        h55Var.a(y8cVar2.gift, y8cVar2.state, y8cVar2.user_state);
                    }
                    break;
                }
                break;
            case 2:
                b85 b85Var = (b85) obj3;
                ArrayList arrayList4 = (ArrayList) obj;
                ((wde) obj2).J = true;
                if (b85Var.i2) {
                    float f2 = 8.0f;
                    arrayList4.add(lce.F(an.M(8.0f) + a.getCurrentActionBarHeight()));
                    if (TextUtils.isEmpty(b85Var.j2)) {
                        f = 8.0f;
                        TLRPC.UserFull c2 = kq7.w1(b85Var.a).c2(mfe.h(b85Var.a).e());
                        if (c2 == null) {
                            kq7.w1(b85Var.a).k3(mfe.h(b85Var.a).f(), 0, true, null);
                        }
                        if (b85Var.U1 != null) {
                            int size2 = arrayList4.size();
                            if (b85Var.U1.b) {
                                kr2 kr2Var = b85Var.V1;
                                if (kr2Var == null) {
                                    kr2Var = b85Var.W0(R.drawable.filled_gift_send, ord.u0(ord.xi, b85Var.K0));
                                    b85Var.V1 = kr2Var;
                                }
                                String M0 = qo6.M0(2131749985, null);
                                int i8 = y75.b;
                                lce M = lce.M(y75.class);
                                M.d = -97;
                                M.l = kr2Var;
                                M.m = M0;
                                M.n = null;
                                arrayList4.add(M);
                            }
                            z75 z75Var = b85Var.U1;
                            if (z75Var.c) {
                                int i9 = z75Var.d;
                                CharSequence G = i9 > 0 ? qo6.G(i9, "Gift2ExportTONUnlocksIn", new Object[0]) : null;
                                if (kq7.w1(b85Var.a).r4.D0.f) {
                                    if (b85Var.W1 == null) {
                                        b85Var.W1 = b85Var.W0(R.drawable.filled_wallet_move, ord.u0(ord.xi, b85Var.K0));
                                    }
                                    String A = c.F(b85Var.a).A();
                                    if (G == null && A != null && A.length() >= 20) {
                                        G = b85.X0(ord.u0(ord.l5, b85Var.K0), A);
                                    }
                                    kr2 kr2Var2 = b85Var.W1;
                                    String M02 = qo6.M0(2131749982, null);
                                    int i10 = y75.b;
                                    lce M2 = lce.M(y75.class);
                                    M2.d = -98;
                                    M2.l = kr2Var2;
                                    M2.m = M02;
                                    M2.n = G;
                                    arrayList4.add(M2);
                                } else {
                                    kr2 kr2Var3 = b85Var.X1;
                                    if (kr2Var3 == null) {
                                        kr2Var3 = b85Var.W0(R.drawable.fragment, -16777216);
                                        b85Var.X1 = kr2Var3;
                                    }
                                    String M03 = qo6.M0(2131749856, null);
                                    int i11 = y75.b;
                                    lce M3 = lce.M(y75.class);
                                    M3.d = -99;
                                    M3.l = kr2Var3;
                                    M3.m = M03;
                                    M3.n = G;
                                    arrayList4.add(M3);
                                }
                            }
                            i = an.M(56.0f) * (arrayList4.size() - size2);
                        } else {
                            i = 0;
                        }
                        if (!b85Var.R1 && b85Var.T1 == null && b85Var.U1 == null && c2 != null && c2.birthday == null) {
                            lce c = lce.c(1, R.drawable.menu_birthday, qo6.M0(2131749235, null));
                            c.r = true;
                            arrayList4.add(c);
                            i += an.M(50.0f);
                        }
                        if (b85Var.S1 != null) {
                            i = i + b85Var.V0(arrayList4, 2, qo6.M0(2131753665, null), b85Var.S1.c, null) + b85Var.V0(arrayList4, 3, qo6.M0(2131753658, null), b85Var.S1.b, null) + b85Var.V0(arrayList4, 4, qo6.M0(2131753659, null), b85Var.S1.d, null);
                        }
                        TLRPC.User f3 = mfe.h(b85Var.a).f();
                        if (!b85Var.R1 && b85Var.T1 == null && b85Var.U1 == null && f3 != null) {
                            ArrayList arrayList5 = new ArrayList(1);
                            arrayList5.add(f3);
                            i += b85Var.V0(arrayList4, 5, qo6.M0(2131749977, null), arrayList5, qo6.M0(2131749978, null));
                        }
                        kq7 w1 = kq7.w1(b85Var.a);
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = b85Var.d2;
                        int size3 = arrayList7.size();
                        int i12 = 0;
                        while (i12 < size3) {
                            Object obj4 = arrayList7.get(i12);
                            i12++;
                            TLRPC.User b22 = w1.b2(Long.valueOf(((t9c) obj4).peer.user_id));
                            if (b22 != null && !b22.self && !zfe.z(b22)) {
                                long j = b22.id;
                                fm0 fm0Var = b85Var.S1;
                                if (fm0Var == null || !fm0Var.a(j)) {
                                    arrayList6.add(b22);
                                }
                            }
                        }
                        if (!b85Var.Y1.isEmpty()) {
                            HashSet hashSet = new HashSet();
                            int size4 = arrayList6.size();
                            int i13 = 0;
                            while (i13 < size4) {
                                Object obj5 = arrayList6.get(i13);
                                i13++;
                                hashSet.add(Long.valueOf(((TLRPC.User) obj5).id));
                            }
                            ArrayList arrayList8 = b85Var.a2;
                            int size5 = arrayList8.size();
                            int i14 = 0;
                            while (i14 < size5) {
                                Object obj6 = arrayList8.get(i14);
                                i14++;
                                hashSet.add(Long.valueOf(((TLRPC.TL_contact) obj6).user_id));
                            }
                            ArrayList arrayList9 = new ArrayList();
                            for (TLRPC.User user : b85Var.Y1.values()) {
                                if (!hashSet.contains(Long.valueOf(user.id))) {
                                    arrayList9.add(user);
                                }
                            }
                            i += b85Var.V0(arrayList4, 7, null, arrayList9, null);
                        }
                        ArrayList arrayList10 = arrayList6;
                        int V0 = i + b85Var.V0(arrayList4, 6, qo6.M0(2131749361, null), arrayList6, null);
                        long e = mfe.h(b85Var.a).e();
                        i2 = V0;
                        int i15 = 0;
                        while (i15 < b85Var.c2.size()) {
                            String str2 = (String) b85Var.c2.get(i15);
                            ArrayList arrayList11 = (ArrayList) b85Var.b2.get(str2);
                            if (arrayList11 == null) {
                                arrayList = arrayList10;
                                str = r10;
                            } else {
                                arrayList10.clear();
                                int size6 = arrayList11.size();
                                int i16 = b5;
                                while (i16 < size6) {
                                    Object obj7 = arrayList11.get(i16);
                                    i16++;
                                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj7;
                                    b85 b85Var2 = b85Var;
                                    long j2 = tL_contact.user_id;
                                    if (j2 != e) {
                                        String str3 = r10;
                                        fm0 fm0Var2 = b85Var2.S1;
                                        if ((fm0Var2 == null || !fm0Var2.a(j2)) && (b2 = w1.b2(Long.valueOf(tL_contact.user_id))) != null) {
                                            arrayList10.add(b2);
                                        }
                                        b85Var = b85Var2;
                                        r10 = str3;
                                    } else {
                                        b85Var = b85Var2;
                                    }
                                }
                                str = r10;
                                arrayList = arrayList10;
                                i2 += b85Var.V0(arrayList4, i15 + 8, str2.toUpperCase(), arrayList, null);
                            }
                            i15++;
                            arrayList10 = arrayList;
                            r10 = str;
                            b5 = 0;
                        }
                    } else if (b85Var.e2.isEmpty() && b85Var.f2.isEmpty()) {
                        if (b85Var.k2 >= 0) {
                            int f1 = b85.f1(null, arrayList4);
                            for (int i17 = 0; i17 < 3; i17++) {
                                arrayList4.add(lce.q(i17, 6));
                            }
                            i2 = an.M(168.0f) + f1;
                        } else {
                            arrayList4.add(b52.i(qo6.M0(2131745369, null), qo6.M0(2131747736, null)));
                            i2 = an.M(200.0f);
                        }
                        f = 8.0f;
                    } else {
                        int V02 = b85Var.V0(arrayList4, 1, null, b85Var.e2, null);
                        boolean isEmpty = b85Var.e2.isEmpty();
                        ArrayList arrayList12 = b85Var.f2;
                        int i18 = 0;
                        int i19 = 0;
                        while (i18 < arrayList12.size()) {
                            if (i18 == 0 && isEmpty) {
                                i19 += b85.f1(null, arrayList4);
                            }
                            TLRPC.Chat chat = (TLRPC.Chat) arrayList12.get(i18);
                            int i20 = v75.b;
                            lce M4 = lce.M(v75.class);
                            M4.d = 1;
                            M4.y = -chat.id;
                            M4.H = chat;
                            arrayList4.add(M4);
                            i19 += an.M(56.0f);
                            i18++;
                            f2 = f2;
                        }
                        f = f2;
                        i2 = V02 + i19;
                    }
                    arrayList4.add(lce.E(r10));
                    int M5 = an.M(12.0f) + i2;
                    int measuredHeight = b85Var.m1.getMeasuredHeight();
                    if (measuredHeight <= 0) {
                        measuredHeight = an.q.y;
                    }
                    arrayList4.add(lce.F(Math.max(0, an.M(2.0f) + (((measuredHeight - an.m) - (an.M(f) + a.getCurrentActionBarHeight())) - M5))));
                    break;
                }
                break;
            case 3:
                ((x85) obj3).U0((ArrayList) obj, (wde) obj2);
                break;
            case 4:
                TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus = (TLRPC.TL_starsRevenueStatus) obj;
                ((j98) obj3).a(Long.valueOf(Math.max(0L, (tL_starsRevenueStatus == null || (starsAmount = tL_starsRevenueStatus.available_balance) == null || !tL_starsRevenueStatus.withdrawal_enabled) ? 0L : starsAmount.amount)), (TLRPC.TL_error) obj2);
                break;
            case 5:
                b0f b0fVar = (b0f) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str4 = (String) obj2;
                if (wallettransaction == null) {
                    c.o("emulate disable backup, no transaction: ".concat(str4 != null ? str4 : "NULL_ERROR"));
                    if (str4 == null) {
                        str4 = "NULL_ERROR";
                    }
                    b0fVar.a(null, str4);
                    break;
                } else {
                    b0fVar.a(Long.valueOf(wallettransaction.fee), null);
                    break;
                }
            case 6:
                df5 df5Var = (df5) obj3;
                TL_wallet.walletStakingInfo walletstakinginfo = (TL_wallet.walletStakingInfo) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                ArrayList arrayList13 = df5Var.v;
                df5Var.e = -1;
                df5Var.d = walletstakinginfo == null ? SystemClock.elapsedRealtime() : 0L;
                if (walletstakinginfo != null) {
                    df5Var.p(walletstakinginfo);
                } else if (tL_error2 != null) {
                    mk4.d("wallet staking: getStakingInfo " + tL_error2.text);
                    if ("WALLET_STAKING_DISABLED".equals(tL_error2.text) || "WALLET_CREATING".equals(tL_error2.text) || "WALLET_UNAVAILABLE".equals(tL_error2.text)) {
                        df5Var.p(null);
                    }
                }
                ArrayList arrayList14 = new ArrayList(arrayList13);
                arrayList13.clear();
                int size7 = arrayList14.size();
                while (i6 < size7) {
                    Object obj8 = arrayList14.get(i6);
                    i6++;
                    ((Runnable) obj8).run();
                }
                break;
            case 7:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((ee5) obj3).a((tL_error3 == null && (((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue)) ? null : wg5.z(tL_error3, "closeSession"));
                break;
            case 8:
                wg5 wg5Var = (wg5) obj3;
                brc brcVar = (brc) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                c cVar = wg5Var.b;
                ArrayList arrayList15 = wg5Var.d;
                wg5Var.e = -1;
                if (tL_error4 != null || brcVar == null) {
                    wg5.z(tL_error4, "getSessions");
                    cVar.Z();
                    break;
                } else {
                    arrayList15.clear();
                    ArrayList<TL_wallet.tonConnectSession> arrayList16 = brcVar.sessions;
                    if (arrayList16 != null) {
                        arrayList15.addAll(arrayList16);
                    }
                    cVar.Z();
                    break;
                }
            case 9:
                ((oh5) obj3).i0((ArrayList) obj, (wde) obj2);
                break;
            case 10:
                ((ArrayList) obj).add(lce.j(-1, ((zp5) obj3).S1));
                break;
            case 11:
                yq5 yq5Var = (yq5) obj3;
                ArrayList arrayList17 = (ArrayList) obj;
                ArrayList arrayList18 = new ArrayList(0);
                yq5Var.c = arrayList18;
                arrayList18.addAll(fr5.a(yq5Var.a).f);
                if (!yq5Var.c.isEmpty()) {
                    for (int i21 = 0; i21 < yq5Var.c.size(); i21++) {
                        String str5 = (String) yq5Var.c.get(i21);
                        if (str5.startsWith("#") || str5.startsWith("$")) {
                            arrayList17.add(lce.c(i21 + 1, str5.startsWith("$") ? R.drawable.menu_cashtag : R.drawable.menu_hashtag, str5.substring(1)));
                        }
                    }
                    arrayList17.add(lce.c(0, R.drawable.msg_clear_recent, qo6.M0(2131752012, null)));
                    break;
                }
                break;
            case 12:
                gr5 gr5Var = (gr5) obj3;
                ArrayList arrayList19 = (ArrayList) obj;
                ArrayList arrayList20 = gr5Var.U;
                boolean z3 = gr5Var.V && (apbVar = gr5Var.W) != null && apbVar.i.size() > 0;
                if (z3) {
                    apb apbVar2 = gr5Var.W;
                    int i22 = mq7.b;
                    lce M6 = lce.M(mq7.class);
                    M6.H = apbVar2;
                    arrayList19.add(M6);
                }
                gr5Var.X = z3;
                while (i5 < arrayList20.size()) {
                    int i23 = i5 + 1;
                    vh7 vh7Var = (vh7) arrayList20.get(i5);
                    lce lceVar = new lce(33);
                    lceVar.d = i23;
                    lceVar.H = vh7Var;
                    arrayList19.add(lceVar);
                    i5 = i23;
                }
                if (gr5Var.Y || !gr5Var.b0) {
                    arrayList19.add(lce.q(-2, 1));
                    arrayList19.add(lce.q(-3, 1));
                    arrayList19.add(lce.q(-4, 1));
                }
                if (!gr5Var.X && z3) {
                    an.h3(new lb5(gr5Var, (byte) 19));
                    break;
                }
                break;
            case 13:
                u66 u66Var = (u66) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Bitmap bitmap2 = (Bitmap) obj2;
                y66 y66Var = u66Var.O;
                y66Var.f.setAlpha(1.0f);
                if (y66Var.u) {
                    u66Var.d = bitmap;
                }
                ab5 ab5Var = y66Var.n;
                if (ab5Var != null) {
                    ab5Var.b(bitmap2);
                    rn0.d(y66Var.n, u66Var);
                    ViewGroup viewGroup = y66Var.H;
                    if (viewGroup != null) {
                        viewGroup.invalidate();
                        break;
                    }
                }
                break;
            case 14:
                ej6 ej6Var = (ej6) obj3;
                TL_aicompose.Tones tones = (TL_aicompose.Tones) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                ej6Var.c();
                if (tones instanceof TL_aicompose.TL_tones) {
                    TL_aicompose.TL_tones tL_tones = (TL_aicompose.TL_tones) tones;
                    kq7.w1(ej6Var.b).q4(tL_tones.users, false);
                    e T = LaunchActivity.T();
                    if (T != null && !tL_tones.tones.isEmpty()) {
                        new e0(T.getContext(), tL_tones.tones.get(0), T.getResourceProvider()).show();
                        break;
                    }
                } else if (tL_error5 != null) {
                    if ("AICOMPOSE_TONE_SLUG_INVALID".equalsIgnoreCase(tL_error5.text)) {
                        sw2.v(null, 2131754971, ej6.d(), R.raw.error, 36);
                        break;
                    } else {
                        ej6.d().g0(tL_error5, false);
                        break;
                    }
                }
                break;
            case 15:
                wp6 wp6Var = (wp6) obj3;
                ArrayList arrayList21 = (ArrayList) obj;
                String M04 = qo6.M0(2131752641, null);
                String M05 = qo6.M0(2131752635, null);
                lce lceVar2 = new lce(2);
                lceVar2.m = M04;
                lceVar2.p = M05;
                lceVar2.k = R.raw.biz_map;
                arrayList21.add(lceVar2);
                arrayList21.add(lce.k(wp6Var.d));
                arrayList21.add(lce.E(null));
                lce i24 = lce.i(1, qo6.M0(2131752634, null));
                i24.N(wp6Var.x != null);
                arrayList21.add(i24);
                if (wp6Var.x != null) {
                    arrayList21.add(lce.k(wp6Var.f));
                }
                arrayList21.add(lce.E(null));
                if (wp6Var.w != null && (wp6Var.x != null || !TextUtils.isEmpty(wp6Var.y))) {
                    z2 = true;
                }
                wp6Var.J = z2;
                if (z2) {
                    lce e2 = lce.e(2, qo6.M0(2131752639, null));
                    e2.s = true;
                    arrayList21.add(e2);
                    arrayList21.add(lce.E(null));
                }
                wp6Var.h0(true);
                break;
            case 16:
                jt6 jt6Var = (jt6) obj3;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                xu6 xu6Var = jt6Var.U;
                jt6Var.N = false;
                if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
                    jt6Var.n();
                    xu6Var.b2(false, true);
                    jt6Var.postDelayed(new hc6(jt6Var, auth_authorization, (byte) 29), 150L);
                    break;
                } else {
                    xu6Var.O1(false, true);
                    if (tL_error6.text.contains("PHONE_NUMBER_INVALID")) {
                        xu6Var.P1(qo6.M0(2131745632, null), qo6.M0(2131748821, "InvalidPhoneNumber"));
                        break;
                    } else if (!tL_error6.text.contains("PHONE_CODE_EMPTY") && !tL_error6.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error6.text.contains("PHONE_CODE_EXPIRED")) {
                            jt6Var.c(true);
                            xu6Var.a2(0, true, null, true);
                            xu6Var.P1(qo6.M0(2131745632, null), qo6.M0(2131751944, "CodeExpired"));
                            break;
                        } else if (tL_error6.text.contains("FIRSTNAME_INVALID")) {
                            xu6Var.P1(qo6.M0(2131745632, null), qo6.M0(2131748824, "InvalidFirstName"));
                            break;
                        } else if (tL_error6.text.contains("LASTNAME_INVALID")) {
                            xu6Var.P1(qo6.M0(2131745632, null), qo6.M0(2131748822, "InvalidLastName"));
                            break;
                        } else {
                            xu6Var.P1(qo6.M0(2131745632, null), tL_error6.text);
                            break;
                        }
                    } else {
                        xu6Var.P1(qo6.M0(2131745632, null), qo6.M0(2131748825, "InvalidCode"));
                        break;
                    }
                }
                break;
            case 17:
                q57 q57Var = (q57) obj3;
                mjc mjcVar = (mjc) obj;
                if (mjcVar instanceof njc) {
                    njc njcVar = (njc) mjcVar;
                    q57Var.getMessagesController().q4(njcVar.users, false);
                    q57Var.getMessagesController().j4(njcVar.chats, false);
                    int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    for (int i25 = 0; i25 < njcVar.categories.size(); i25++) {
                        v9c v9cVar = njcVar.categories.get(i25);
                        u9c u9cVar = v9cVar.category;
                        if (u9cVar == u9c.c) {
                            q57Var.n1 = v9cVar.peers;
                            q57Var.getUserConfig().I = currentTimeMillis;
                        } else if (u9cVar == u9c.a) {
                            q57Var.p1 = v9cVar.peers;
                            q57Var.getUserConfig().K = currentTimeMillis;
                        } else {
                            u9c u9cVar2 = u9c.b;
                            ArrayList<t9c> arrayList22 = v9cVar.peers;
                            if (u9cVar == u9cVar2) {
                                q57Var.o1 = arrayList22;
                                q57Var.getUserConfig().J = currentTimeMillis;
                            } else {
                                q57Var.m1 = arrayList22;
                                long e3 = q57Var.getUserConfig().e();
                                int i26 = 0;
                                while (true) {
                                    if (i26 < q57Var.m1.size()) {
                                        if (((t9c) q57Var.m1.get(i26)).peer.user_id == e3) {
                                            q57Var.m1.remove(i26);
                                        } else {
                                            i26++;
                                        }
                                    }
                                }
                                q57Var.getUserConfig().H = (int) (System.currentTimeMillis() / 1000);
                            }
                        }
                    }
                    q57Var.getUserConfig().u(false);
                    q57Var.p();
                    q57Var.getNotificationCenter().k(84, new Object[0]);
                    q57Var.getNotificationCenter().k(85, new Object[0]);
                    q57Var.getNotificationCenter().k(86, new Object[0]);
                    q57Var.getNotificationCenter().k(87, new Object[0]);
                    q57Var.getMessagesStorage().a.b(new dt6(q57Var, njcVar, b3));
                    break;
                } else if (mjcVar instanceof ojc) {
                    q57Var.getUserConfig().Z = false;
                    q57Var.getUserConfig().s = (int) (System.currentTimeMillis() / 1000);
                    q57Var.getUserConfig().u(false);
                    q57Var.I();
                    break;
                }
                break;
            case 18:
                kd8 kd8Var = (kd8) obj3;
                kd8Var.D0 = ((Integer) obj).intValue();
                kd8Var.E0 = ((Integer) obj2).intValue();
                an.i3(new c57(kd8Var, b4), 60L);
                break;
            case 19:
                gy2 gy2Var = (gy2) obj3;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                if (((TLRPC.TL_error) obj2) == null && messages_messages != null && (arrayList2 = messages_messages.messages) != null && !arrayList2.isEmpty()) {
                    i4 = messages_messages.messages.get(0).id;
                }
                an.h3(new do7(gy2Var, i4, (byte) 1));
                break;
            case 20:
                wr2 wr2Var = (wr2) obj3;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                if (tL_error7 != null) {
                    wr2Var.a(null, tL_error7);
                    break;
                } else {
                    wr2Var.a(new TLRPC.TL_boolTrue(), null);
                    break;
                }
            case 21:
                y91 y91Var = (y91) obj3;
                TL_account.WebBrowserSettings webBrowserSettings = (TL_account.WebBrowserSettings) obj;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj2;
                if (webBrowserSettings instanceof TL_account.TL_webBrowserSettings) {
                    TL_account.TL_webBrowserSettings tL_webBrowserSettings = (TL_account.TL_webBrowserSettings) webBrowserSettings;
                    y91Var.a(Boolean.FALSE, tL_webBrowserSettings, Long.valueOf(tL_webBrowserSettings.hash), Boolean.TRUE);
                    break;
                } else if (webBrowserSettings instanceof TL_account.TL_webBrowserSettingsNotModified) {
                    Object obj9 = Boolean.TRUE;
                    y91Var.a(obj9, null, 0L, obj9);
                    break;
                } else {
                    mk4.d("getting web settings error ".concat(tL_error8 != null ? tL_error8.code + " " + tL_error8.text : ""));
                    Object obj10 = Boolean.FALSE;
                    if (tL_error8 != null && ((i3 = tL_error8.code) == -2000 || i3 == -2001)) {
                        z = false;
                    }
                    y91Var.a(obj10, null, 0L, Boolean.valueOf(z));
                    break;
                }
            case 22:
                ((ArrayList) obj).add(lce.k(((lz7) obj3).S1));
                break;
            case 23:
                final e18 e18Var = (e18) obj3;
                final long longValue = ((Long) obj).longValue();
                y66 K = y66.K(e18Var, (View) obj2);
                K.Z(ord.Z(an.M(16.0f), e18Var.getThemedColor(ord.X5)));
                K.s = (short) 51;
                K.Y(5);
                K.b(R.drawable.msg_message, qo6.M0(2131747845, null), new Runnable() { // from class: b18
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b6 = b5;
                        long j3 = longValue;
                        e18 e18Var2 = e18Var;
                        switch (b6) {
                            case 0:
                                e18Var2.q0(j3);
                                break;
                            default:
                                e18Var2.o0(j3);
                                break;
                        }
                    }
                }, false);
                String M06 = qo6.M0(2131747376, null);
                final byte b6 = true ? (byte) 1 : (byte) 0;
                K.b(R.drawable.msg_viewintopic, M06, new Runnable() { // from class: b18
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b62 = b6;
                        long j3 = longValue;
                        e18 e18Var2 = e18Var;
                        switch (b62) {
                            case 0:
                                e18Var2.q0(j3);
                                break;
                            default:
                                e18Var2.o0(j3);
                                break;
                        }
                    }
                }, false);
                K.c0();
                break;
            case 24:
                s88 s88Var = (s88) obj3;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                TextView textView = s88Var.Z1;
                s88Var.d2 = null;
                if (wallettransaction2 != null) {
                    long j3 = wallettransaction2.fee;
                    if (j3 > 0) {
                        s88Var.e2 = j3;
                        textView.setText(qo6.a0(null, null, 2131749480, u98.n(j3)));
                        if (!s88Var.j2) {
                            s88Var.j2 = false;
                            an.r(s88Var.k2);
                            s88Var.b2.setLoading(false);
                            s88Var.W0();
                            break;
                        }
                    }
                }
                textView.setVisibility(8);
                if (!s88Var.j2) {
                }
                break;
            case 25:
                ((ga8) obj3).j0((ArrayList) obj);
                break;
            case 26:
                ja8 ja8Var = (ja8) obj3;
                ArrayList arrayList23 = (ArrayList) obj;
                ArrayList arrayList24 = ja8Var.b;
                String M07 = qo6.M0(2131752695, null);
                lce lceVar3 = new lce(9);
                lceVar3.d = -1;
                lceVar3.m = M07;
                lceVar3.N(ja8Var.r);
                arrayList23.add(lceVar3);
                arrayList23.add(lce.E(null));
                if (ja8Var.r) {
                    for (int i27 = 0; i27 < arrayList24.size(); i27++) {
                        if (i27 > 0) {
                            arrayList23.add(lce.E(null));
                        }
                        fa8 fa8Var = (fa8) arrayList24.get(i27);
                        if (!ja8Var.h0()) {
                            int i28 = i27 * 3;
                            arrayList23.add(lce.f(qo6.M0(2131752694, null), fa8.a(fa8Var.a), i28));
                            arrayList23.add(lce.f(qo6.M0(2131752700, null), fa8.a(fa8Var.b), i28 + 1));
                            lce e4 = lce.e(i28 + 2, qo6.M0(2131745885, null));
                            e4.s = true;
                            arrayList23.add(e4);
                        }
                    }
                    if (ja8Var.i0()) {
                        arrayList23.add(lce.E(null));
                        lce c3 = lce.c(-2, R.drawable.menu_premium_clock_add, qo6.M0(2131752701, null));
                        c3.r = true;
                        arrayList23.add(c3);
                    }
                    arrayList23.add(lce.E(qo6.M0(2131752696, null)));
                    break;
                }
                break;
            case 27:
                sd8 sd8Var = (sd8) obj3;
                sd8Var.U(sd8Var.a0((TLRPC.MessageMedia) obj, (TL_stories.MediaArea) obj2));
                break;
            case 28:
                ((kvb) obj3).R(((Float) obj2).floatValue(), (Bitmap) obj);
                break;
            default:
                fz8 fz8Var = (fz8) obj3;
                ab5 ab5Var2 = fz8Var.J;
                Bitmap bitmap3 = (Bitmap) obj2;
                fz8Var.s = (Bitmap) obj;
                Paint paint = new Paint(1);
                fz8Var.x = paint;
                Bitmap bitmap4 = fz8Var.s;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap4, tileMode, tileMode);
                fz8Var.w = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                an.i(colorMatrix, ord.I.o() ? 0.05f : 0.25f);
                an.h(colorMatrix, ord.I.o() ? -0.02f : -0.04f);
                fz8Var.x.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                fz8Var.y = new Matrix();
                ab5Var2.b(bitmap3);
                rn0.d(ab5Var2, fz8Var.c);
                fz8Var.K.d();
                break;
        }
    }

    public /* synthetic */ j35(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
