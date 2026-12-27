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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i35 implements xfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i35(c cVar, nye nyeVar) {
        this.a = (byte) 5;
        this.b = nyeVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0195  */
    @Override // xfe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        ege egeVar;
        float f;
        int i;
        int i2;
        String str;
        ArrayList arrayList;
        TLRPC.User b2;
        TL_stars.StarsAmount starsAmount;
        bob bobVar;
        ArrayList<TLRPC.Message> arrayList2;
        int i3;
        byte b = this.a;
        byte b3 = 19;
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
                k35 k35Var = (k35) obj3;
                if (obj != null && k35Var.n1 == null && (obj instanceof f17) && (egeVar = k35Var.o1) != null) {
                    egeVar.a((f17) obj);
                    break;
                }
                break;
            case 1:
                g55 g55Var = (g55) obj3;
                bnc bncVar = (bnc) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (bncVar != null && tL_error == null && (bncVar instanceof cnc)) {
                    cnc cncVar = (cnc) bncVar;
                    g55Var.getMessagesController().q4(cncVar.users, false);
                    g55Var.getMessagesController().j4(cncVar.chats, false);
                    ArrayList<q7c> arrayList3 = cncVar.auctions;
                    int size = arrayList3.size();
                    int i7 = 0;
                    while (i7 < size) {
                        q7c q7cVar = arrayList3.get(i7);
                        i7++;
                        q7c q7cVar2 = q7cVar;
                        g55Var.a(q7cVar2.gift, q7cVar2.state, q7cVar2.user_state);
                    }
                    break;
                }
                break;
            case 2:
                a85 a85Var = (a85) obj3;
                ArrayList arrayList4 = (ArrayList) obj;
                ((kce) obj2).J = true;
                if (a85Var.i2) {
                    float f2 = 8.0f;
                    arrayList4.add(zae.F(an.M(8.0f) + a.getCurrentActionBarHeight()));
                    if (TextUtils.isEmpty(a85Var.j2)) {
                        f = 8.0f;
                        TLRPC.UserFull c2 = wp7.w1(a85Var.a).c2(aee.h(a85Var.a).e());
                        if (c2 == null) {
                            wp7.w1(a85Var.a).k3(aee.h(a85Var.a).f(), 0, true, null);
                        }
                        if (a85Var.U1 != null) {
                            int size2 = arrayList4.size();
                            if (a85Var.U1.b) {
                                jr2 jr2Var = a85Var.V1;
                                if (jr2Var == null) {
                                    jr2Var = a85Var.W0(R.drawable.filled_gift_send, fqd.u0(fqd.xi, a85Var.K0));
                                    a85Var.V1 = jr2Var;
                                }
                                String M0 = oo6.M0(2131749985, null);
                                int i8 = x75.b;
                                zae M = zae.M(x75.class);
                                M.d = -97;
                                M.l = jr2Var;
                                M.m = M0;
                                M.n = null;
                                arrayList4.add(M);
                            }
                            y75 y75Var = a85Var.U1;
                            if (y75Var.c) {
                                int i9 = y75Var.d;
                                CharSequence G = i9 > 0 ? oo6.G(i9, "Gift2ExportTONUnlocksIn", new Object[0]) : null;
                                if (wp7.w1(a85Var.a).r4.C0.f) {
                                    if (a85Var.W1 == null) {
                                        a85Var.W1 = a85Var.W0(R.drawable.filled_wallet_move, fqd.u0(fqd.xi, a85Var.K0));
                                    }
                                    String A = c.F(a85Var.a).A();
                                    if (G == null && A != null && A.length() >= 20) {
                                        G = a85.X0(fqd.u0(fqd.l5, a85Var.K0), A);
                                    }
                                    jr2 jr2Var2 = a85Var.W1;
                                    String M02 = oo6.M0(2131749982, null);
                                    int i10 = x75.b;
                                    zae M2 = zae.M(x75.class);
                                    M2.d = -98;
                                    M2.l = jr2Var2;
                                    M2.m = M02;
                                    M2.n = G;
                                    arrayList4.add(M2);
                                } else {
                                    jr2 jr2Var3 = a85Var.X1;
                                    if (jr2Var3 == null) {
                                        jr2Var3 = a85Var.W0(R.drawable.fragment, -16777216);
                                        a85Var.X1 = jr2Var3;
                                    }
                                    String M03 = oo6.M0(2131749856, null);
                                    int i11 = x75.b;
                                    zae M3 = zae.M(x75.class);
                                    M3.d = -99;
                                    M3.l = jr2Var3;
                                    M3.m = M03;
                                    M3.n = G;
                                    arrayList4.add(M3);
                                }
                            }
                            i = an.M(56.0f) * (arrayList4.size() - size2);
                        } else {
                            i = 0;
                        }
                        if (!a85Var.R1 && a85Var.T1 == null && a85Var.U1 == null && c2 != null && c2.birthday == null) {
                            zae c = zae.c(1, R.drawable.menu_birthday, oo6.M0(2131749235, null));
                            c.r = true;
                            arrayList4.add(c);
                            i += an.M(50.0f);
                        }
                        if (a85Var.S1 != null) {
                            i = i + a85Var.V0(arrayList4, 2, oo6.M0(2131753665, null), a85Var.S1.c, null) + a85Var.V0(arrayList4, 3, oo6.M0(2131753658, null), a85Var.S1.b, null) + a85Var.V0(arrayList4, 4, oo6.M0(2131753659, null), a85Var.S1.d, null);
                        }
                        TLRPC.User f3 = aee.h(a85Var.a).f();
                        if (!a85Var.R1 && a85Var.T1 == null && a85Var.U1 == null && f3 != null) {
                            ArrayList arrayList5 = new ArrayList(1);
                            arrayList5.add(f3);
                            i += a85Var.V0(arrayList4, 5, oo6.M0(2131749977, null), arrayList5, oo6.M0(2131749978, null));
                        }
                        wp7 w1 = wp7.w1(a85Var.a);
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = a85Var.d2;
                        int size3 = arrayList7.size();
                        int i12 = 0;
                        while (i12 < size3) {
                            Object obj4 = arrayList7.get(i12);
                            i12++;
                            TLRPC.User b22 = w1.b2(Long.valueOf(((l8c) obj4).peer.user_id));
                            if (b22 != null && !b22.self && !nee.z(b22)) {
                                long j = b22.id;
                                fm0 fm0Var = a85Var.S1;
                                if (fm0Var == null || !fm0Var.a(j)) {
                                    arrayList6.add(b22);
                                }
                            }
                        }
                        if (!a85Var.Y1.isEmpty()) {
                            HashSet hashSet = new HashSet();
                            int size4 = arrayList6.size();
                            int i13 = 0;
                            while (i13 < size4) {
                                Object obj5 = arrayList6.get(i13);
                                i13++;
                                hashSet.add(Long.valueOf(((TLRPC.User) obj5).id));
                            }
                            ArrayList arrayList8 = a85Var.a2;
                            int size5 = arrayList8.size();
                            int i14 = 0;
                            while (i14 < size5) {
                                Object obj6 = arrayList8.get(i14);
                                i14++;
                                hashSet.add(Long.valueOf(((TLRPC.TL_contact) obj6).user_id));
                            }
                            ArrayList arrayList9 = new ArrayList();
                            for (TLRPC.User user : a85Var.Y1.values()) {
                                if (!hashSet.contains(Long.valueOf(user.id))) {
                                    arrayList9.add(user);
                                }
                            }
                            i += a85Var.V0(arrayList4, 7, null, arrayList9, null);
                        }
                        ArrayList arrayList10 = arrayList6;
                        int V0 = i + a85Var.V0(arrayList4, 6, oo6.M0(2131749361, null), arrayList6, null);
                        long e = aee.h(a85Var.a).e();
                        i2 = V0;
                        int i15 = 0;
                        while (i15 < a85Var.c2.size()) {
                            String str2 = (String) a85Var.c2.get(i15);
                            ArrayList arrayList11 = (ArrayList) a85Var.b2.get(str2);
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
                                    a85 a85Var2 = a85Var;
                                    long j2 = tL_contact.user_id;
                                    if (j2 != e) {
                                        String str3 = r10;
                                        fm0 fm0Var2 = a85Var2.S1;
                                        if ((fm0Var2 == null || !fm0Var2.a(j2)) && (b2 = w1.b2(Long.valueOf(tL_contact.user_id))) != null) {
                                            arrayList10.add(b2);
                                        }
                                        a85Var = a85Var2;
                                        r10 = str3;
                                    } else {
                                        a85Var = a85Var2;
                                    }
                                }
                                str = r10;
                                arrayList = arrayList10;
                                i2 += a85Var.V0(arrayList4, i15 + 8, str2.toUpperCase(), arrayList, null);
                            }
                            i15++;
                            arrayList10 = arrayList;
                            r10 = str;
                            b5 = 0;
                        }
                    } else if (a85Var.e2.isEmpty() && a85Var.f2.isEmpty()) {
                        if (a85Var.k2 >= 0) {
                            int f1 = a85.f1(null, arrayList4);
                            for (int i17 = 0; i17 < 3; i17++) {
                                arrayList4.add(zae.q(i17, 6));
                            }
                            i2 = an.M(168.0f) + f1;
                        } else {
                            arrayList4.add(a52.i(oo6.M0(2131745369, null), oo6.M0(2131747736, null)));
                            i2 = an.M(200.0f);
                        }
                        f = 8.0f;
                    } else {
                        int V02 = a85Var.V0(arrayList4, 1, null, a85Var.e2, null);
                        boolean isEmpty = a85Var.e2.isEmpty();
                        ArrayList arrayList12 = a85Var.f2;
                        int i18 = 0;
                        int i19 = 0;
                        while (i18 < arrayList12.size()) {
                            if (i18 == 0 && isEmpty) {
                                i19 += a85.f1(null, arrayList4);
                            }
                            TLRPC.Chat chat = (TLRPC.Chat) arrayList12.get(i18);
                            int i20 = u75.b;
                            zae M4 = zae.M(u75.class);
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
                    arrayList4.add(zae.E(r10));
                    int M5 = an.M(12.0f) + i2;
                    int measuredHeight = a85Var.m1.getMeasuredHeight();
                    if (measuredHeight <= 0) {
                        measuredHeight = an.q.y;
                    }
                    arrayList4.add(zae.F(Math.max(0, an.M(2.0f) + (((measuredHeight - an.m) - (an.M(f) + a.getCurrentActionBarHeight())) - M5))));
                    break;
                }
                break;
            case 3:
                ((w85) obj3).U0((ArrayList) obj, (kce) obj2);
                break;
            case 4:
                TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus = (TLRPC.TL_starsRevenueStatus) obj;
                ((m88) obj3).a(Long.valueOf(Math.max(0L, (tL_starsRevenueStatus == null || (starsAmount = tL_starsRevenueStatus.available_balance) == null || !tL_starsRevenueStatus.withdrawal_enabled) ? 0L : starsAmount.amount)), (TLRPC.TL_error) obj2);
                break;
            case 5:
                nye nyeVar = (nye) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str4 = (String) obj2;
                if (wallettransaction == null) {
                    c.o("emulate disable backup, no transaction: ".concat(str4 != null ? str4 : "NULL_ERROR"));
                    if (str4 == null) {
                        str4 = "NULL_ERROR";
                    }
                    nyeVar.a(null, str4);
                    break;
                } else {
                    nyeVar.a(Long.valueOf(wallettransaction.fee), null);
                    break;
                }
            case 6:
                bf5 bf5Var = (bf5) obj3;
                TL_wallet.walletStakingInfo walletstakinginfo = (TL_wallet.walletStakingInfo) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                ArrayList arrayList13 = bf5Var.v;
                bf5Var.e = -1;
                bf5Var.d = walletstakinginfo == null ? SystemClock.elapsedRealtime() : 0L;
                if (walletstakinginfo != null) {
                    bf5Var.p(walletstakinginfo);
                } else if (tL_error2 != null) {
                    lk4.d("wallet staking: getStakingInfo " + tL_error2.text);
                    if ("WALLET_STAKING_DISABLED".equals(tL_error2.text) || "WALLET_CREATING".equals(tL_error2.text) || "WALLET_UNAVAILABLE".equals(tL_error2.text)) {
                        bf5Var.p(null);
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
                ((de5) obj3).a((tL_error3 == null && (((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue)) ? null : ug5.z(tL_error3, "closeSession"));
                break;
            case 8:
                ug5 ug5Var = (ug5) obj3;
                tpc tpcVar = (tpc) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                c cVar = ug5Var.b;
                ArrayList arrayList15 = ug5Var.d;
                ug5Var.e = -1;
                if (tL_error4 != null || tpcVar == null) {
                    ug5.z(tL_error4, "getSessions");
                    cVar.Z();
                    break;
                } else {
                    arrayList15.clear();
                    ArrayList<TL_wallet.tonConnectSession> arrayList16 = tpcVar.sessions;
                    if (arrayList16 != null) {
                        arrayList15.addAll(arrayList16);
                    }
                    cVar.Z();
                    break;
                }
            case 9:
                ((mh5) obj3).i0((ArrayList) obj, (kce) obj2);
                break;
            case 10:
                ((ArrayList) obj).add(zae.j(-1, ((xp5) obj3).S1));
                break;
            case 11:
                wq5 wq5Var = (wq5) obj3;
                ArrayList arrayList17 = (ArrayList) obj;
                ArrayList arrayList18 = new ArrayList(0);
                wq5Var.c = arrayList18;
                arrayList18.addAll(dr5.a(wq5Var.a).f);
                if (!wq5Var.c.isEmpty()) {
                    for (int i21 = 0; i21 < wq5Var.c.size(); i21++) {
                        String str5 = (String) wq5Var.c.get(i21);
                        if (str5.startsWith("#") || str5.startsWith("$")) {
                            arrayList17.add(zae.c(i21 + 1, str5.startsWith("$") ? R.drawable.menu_cashtag : R.drawable.menu_hashtag, str5.substring(1)));
                        }
                    }
                    arrayList17.add(zae.c(0, R.drawable.msg_clear_recent, oo6.M0(2131752012, null)));
                    break;
                }
                break;
            case 12:
                er5 er5Var = (er5) obj3;
                ArrayList arrayList19 = (ArrayList) obj;
                ArrayList arrayList20 = er5Var.U;
                boolean z3 = er5Var.V && (bobVar = er5Var.W) != null && bobVar.i.size() > 0;
                if (z3) {
                    bob bobVar2 = er5Var.W;
                    int i22 = yp7.b;
                    zae M6 = zae.M(yp7.class);
                    M6.H = bobVar2;
                    arrayList19.add(M6);
                }
                er5Var.X = z3;
                while (i5 < arrayList20.size()) {
                    int i23 = i5 + 1;
                    hh7 hh7Var = (hh7) arrayList20.get(i5);
                    zae zaeVar = new zae(33);
                    zaeVar.d = i23;
                    zaeVar.H = hh7Var;
                    arrayList19.add(zaeVar);
                    i5 = i23;
                }
                if (er5Var.Y || !er5Var.b0) {
                    arrayList19.add(zae.q(-2, 1));
                    arrayList19.add(zae.q(-3, 1));
                    arrayList19.add(zae.q(-4, 1));
                }
                if (!er5Var.X && z3) {
                    an.h3(new kb5(er5Var, b3));
                    break;
                }
                break;
            case 13:
                s66 s66Var = (s66) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Bitmap bitmap2 = (Bitmap) obj2;
                w66 w66Var = s66Var.O;
                w66Var.f.setAlpha(1.0f);
                if (w66Var.u) {
                    s66Var.d = bitmap;
                }
                za5 za5Var = w66Var.n;
                if (za5Var != null) {
                    za5Var.b(bitmap2);
                    rn0.d(w66Var.n, s66Var);
                    ViewGroup viewGroup = w66Var.H;
                    if (viewGroup != null) {
                        viewGroup.invalidate();
                        break;
                    }
                }
                break;
            case 14:
                cj6 cj6Var = (cj6) obj3;
                TL_aicompose.Tones tones = (TL_aicompose.Tones) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                cj6Var.c();
                if (tones instanceof TL_aicompose.TL_tones) {
                    TL_aicompose.TL_tones tL_tones = (TL_aicompose.TL_tones) tones;
                    wp7.w1(cj6Var.b).q4(tL_tones.users, false);
                    e T = LaunchActivity.T();
                    if (T != null && !tL_tones.tones.isEmpty()) {
                        new e0(T.getContext(), tL_tones.tones.get(0), T.getResourceProvider()).show();
                        break;
                    }
                } else if (tL_error5 != null) {
                    if ("AICOMPOSE_TONE_SLUG_INVALID".equalsIgnoreCase(tL_error5.text)) {
                        rw2.v(null, 2131754971, cj6.d(), R.raw.error, 36);
                        break;
                    } else {
                        cj6.d().g0(tL_error5, false);
                        break;
                    }
                }
                break;
            case 15:
                up6 up6Var = (up6) obj3;
                ArrayList arrayList21 = (ArrayList) obj;
                String M04 = oo6.M0(2131752641, null);
                String M05 = oo6.M0(2131752635, null);
                zae zaeVar2 = new zae(2);
                zaeVar2.m = M04;
                zaeVar2.p = M05;
                zaeVar2.k = R.raw.biz_map;
                arrayList21.add(zaeVar2);
                arrayList21.add(zae.k(up6Var.d));
                arrayList21.add(zae.E(null));
                zae i24 = zae.i(1, oo6.M0(2131752634, null));
                i24.N(up6Var.x != null);
                arrayList21.add(i24);
                if (up6Var.x != null) {
                    arrayList21.add(zae.k(up6Var.f));
                }
                arrayList21.add(zae.E(null));
                if (up6Var.w != null && (up6Var.x != null || !TextUtils.isEmpty(up6Var.y))) {
                    z2 = true;
                }
                up6Var.J = z2;
                if (z2) {
                    zae e2 = zae.e(2, oo6.M0(2131752639, null));
                    e2.s = true;
                    arrayList21.add(e2);
                    arrayList21.add(zae.E(null));
                }
                up6Var.h0(true);
                break;
            case 16:
                ht6 ht6Var = (ht6) obj3;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                vu6 vu6Var = ht6Var.U;
                ht6Var.N = false;
                if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
                    ht6Var.n();
                    vu6Var.b2(false, true);
                    ht6Var.postDelayed(new fc6(ht6Var, auth_authorization, (byte) 29), 150L);
                    break;
                } else {
                    vu6Var.O1(false, true);
                    if (tL_error6.text.contains("PHONE_NUMBER_INVALID")) {
                        vu6Var.P1(oo6.M0(2131745632, null), oo6.M0(2131748821, "InvalidPhoneNumber"));
                        break;
                    } else if (!tL_error6.text.contains("PHONE_CODE_EMPTY") && !tL_error6.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error6.text.contains("PHONE_CODE_EXPIRED")) {
                            ht6Var.c(true);
                            vu6Var.a2(0, true, null, true);
                            vu6Var.P1(oo6.M0(2131745632, null), oo6.M0(2131751944, "CodeExpired"));
                            break;
                        } else if (tL_error6.text.contains("FIRSTNAME_INVALID")) {
                            vu6Var.P1(oo6.M0(2131745632, null), oo6.M0(2131748824, "InvalidFirstName"));
                            break;
                        } else if (tL_error6.text.contains("LASTNAME_INVALID")) {
                            vu6Var.P1(oo6.M0(2131745632, null), oo6.M0(2131748822, "InvalidLastName"));
                            break;
                        } else {
                            vu6Var.P1(oo6.M0(2131745632, null), tL_error6.text);
                            break;
                        }
                    } else {
                        vu6Var.P1(oo6.M0(2131745632, null), oo6.M0(2131748825, "InvalidCode"));
                        break;
                    }
                }
                break;
            case 17:
                c57 c57Var = (c57) obj3;
                eic eicVar = (eic) obj;
                if (eicVar instanceof fic) {
                    fic ficVar = (fic) eicVar;
                    c57Var.getMessagesController().q4(ficVar.users, false);
                    c57Var.getMessagesController().j4(ficVar.chats, false);
                    int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    for (int i25 = 0; i25 < ficVar.categories.size(); i25++) {
                        n8c n8cVar = ficVar.categories.get(i25);
                        m8c m8cVar = n8cVar.category;
                        if (m8cVar == m8c.c) {
                            c57Var.n1 = n8cVar.peers;
                            c57Var.getUserConfig().I = currentTimeMillis;
                        } else if (m8cVar == m8c.a) {
                            c57Var.p1 = n8cVar.peers;
                            c57Var.getUserConfig().K = currentTimeMillis;
                        } else {
                            m8c m8cVar2 = m8c.b;
                            ArrayList<l8c> arrayList22 = n8cVar.peers;
                            if (m8cVar == m8cVar2) {
                                c57Var.o1 = arrayList22;
                                c57Var.getUserConfig().J = currentTimeMillis;
                            } else {
                                c57Var.m1 = arrayList22;
                                long e3 = c57Var.getUserConfig().e();
                                int i26 = 0;
                                while (true) {
                                    if (i26 < c57Var.m1.size()) {
                                        if (((l8c) c57Var.m1.get(i26)).peer.user_id == e3) {
                                            c57Var.m1.remove(i26);
                                        } else {
                                            i26++;
                                        }
                                    }
                                }
                                c57Var.getUserConfig().H = (int) (System.currentTimeMillis() / 1000);
                            }
                        }
                    }
                    c57Var.getUserConfig().u(false);
                    c57Var.p();
                    c57Var.getNotificationCenter().k(84, new Object[0]);
                    c57Var.getNotificationCenter().k(85, new Object[0]);
                    c57Var.getNotificationCenter().k(86, new Object[0]);
                    c57Var.getNotificationCenter().k(87, new Object[0]);
                    c57Var.getMessagesStorage().a.b(new bt6(c57Var, ficVar, b3));
                    break;
                } else if (eicVar instanceof gic) {
                    c57Var.getUserConfig().Z = false;
                    c57Var.getUserConfig().s = (int) (System.currentTimeMillis() / 1000);
                    c57Var.getUserConfig().u(false);
                    c57Var.I();
                    break;
                }
                break;
            case 18:
                kc8 kc8Var = (kc8) obj3;
                kc8Var.D0 = ((Integer) obj).intValue();
                kc8Var.E0 = ((Integer) obj2).intValue();
                an.i3(new o47(kc8Var, b4), 60L);
                break;
            case 19:
                fy2 fy2Var = (fy2) obj3;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                if (((TLRPC.TL_error) obj2) == null && messages_messages != null && (arrayList2 = messages_messages.messages) != null && !arrayList2.isEmpty()) {
                    i4 = messages_messages.messages.get(0).id;
                }
                an.h3(new on7(fy2Var, i4, (byte) 1));
                break;
            case 20:
                vr2 vr2Var = (vr2) obj3;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                if (tL_error7 != null) {
                    vr2Var.a(null, tL_error7);
                    break;
                } else {
                    vr2Var.a(new TLRPC.TL_boolTrue(), null);
                    break;
                }
            case 21:
                x91 x91Var = (x91) obj3;
                TL_account.WebBrowserSettings webBrowserSettings = (TL_account.WebBrowserSettings) obj;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj2;
                if (webBrowserSettings instanceof TL_account.TL_webBrowserSettings) {
                    TL_account.TL_webBrowserSettings tL_webBrowserSettings = (TL_account.TL_webBrowserSettings) webBrowserSettings;
                    x91Var.a(Boolean.FALSE, tL_webBrowserSettings, Long.valueOf(tL_webBrowserSettings.hash), Boolean.TRUE);
                    break;
                } else if (webBrowserSettings instanceof TL_account.TL_webBrowserSettingsNotModified) {
                    Object obj9 = Boolean.TRUE;
                    x91Var.a(obj9, null, 0L, obj9);
                    break;
                } else {
                    lk4.d("getting web settings error ".concat(tL_error8 != null ? tL_error8.code + " " + tL_error8.text : ""));
                    Object obj10 = Boolean.FALSE;
                    if (tL_error8 != null && ((i3 = tL_error8.code) == -2000 || i3 == -2001)) {
                        z = false;
                    }
                    x91Var.a(obj10, null, 0L, Boolean.valueOf(z));
                    break;
                }
            case 22:
                ((ArrayList) obj).add(zae.k(((xy7) obj3).S1));
                break;
            case 23:
                final q08 q08Var = (q08) obj3;
                final long longValue = ((Long) obj).longValue();
                w66 K = w66.K(q08Var, (View) obj2);
                K.Z(fqd.Z(an.M(16.0f), q08Var.getThemedColor(fqd.X5)));
                K.s = (short) 51;
                K.Y(5);
                K.b(R.drawable.msg_message, oo6.M0(2131747845, null), new Runnable() { // from class: n08
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b6 = b5;
                        long j3 = longValue;
                        q08 q08Var2 = q08Var;
                        switch (b6) {
                            case 0:
                                q08Var2.q0(j3);
                                break;
                            default:
                                q08Var2.o0(j3);
                                break;
                        }
                    }
                }, false);
                String M06 = oo6.M0(2131747376, null);
                final byte b6 = true ? (byte) 1 : (byte) 0;
                K.b(R.drawable.msg_viewintopic, M06, new Runnable() { // from class: n08
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b62 = b6;
                        long j3 = longValue;
                        q08 q08Var2 = q08Var;
                        switch (b62) {
                            case 0:
                                q08Var2.q0(j3);
                                break;
                            default:
                                q08Var2.o0(j3);
                                break;
                        }
                    }
                }, false);
                K.c0();
                break;
            case 24:
                v78 v78Var = (v78) obj3;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                TextView textView = v78Var.Z1;
                v78Var.d2 = null;
                if (wallettransaction2 != null) {
                    long j3 = wallettransaction2.fee;
                    if (j3 > 0) {
                        v78Var.e2 = j3;
                        textView.setText(oo6.a0(null, null, 2131749480, w88.n(j3)));
                        if (!v78Var.j2) {
                            v78Var.j2 = false;
                            an.r(v78Var.k2);
                            v78Var.b2.setLoading(false);
                            v78Var.W0();
                            break;
                        }
                    }
                }
                textView.setVisibility(8);
                if (!v78Var.j2) {
                }
                break;
            case 25:
                ((j98) obj3).j0((ArrayList) obj);
                break;
            case 26:
                l98 l98Var = (l98) obj3;
                ArrayList arrayList23 = (ArrayList) obj;
                ArrayList arrayList24 = l98Var.b;
                String M07 = oo6.M0(2131752695, null);
                zae zaeVar3 = new zae(9);
                zaeVar3.d = -1;
                zaeVar3.m = M07;
                zaeVar3.N(l98Var.r);
                arrayList23.add(zaeVar3);
                arrayList23.add(zae.E(null));
                if (l98Var.r) {
                    for (int i27 = 0; i27 < arrayList24.size(); i27++) {
                        if (i27 > 0) {
                            arrayList23.add(zae.E(null));
                        }
                        i98 i98Var = (i98) arrayList24.get(i27);
                        if (!l98Var.h0()) {
                            int i28 = i27 * 3;
                            arrayList23.add(zae.f(oo6.M0(2131752694, null), i98.a(i98Var.a), i28));
                            arrayList23.add(zae.f(oo6.M0(2131752700, null), i98.a(i98Var.b), i28 + 1));
                            zae e4 = zae.e(i28 + 2, oo6.M0(2131745885, null));
                            e4.s = true;
                            arrayList23.add(e4);
                        }
                    }
                    if (l98Var.i0()) {
                        arrayList23.add(zae.E(null));
                        zae c3 = zae.c(-2, R.drawable.menu_premium_clock_add, oo6.M0(2131752701, null));
                        c3.r = true;
                        arrayList23.add(c3);
                    }
                    arrayList23.add(zae.E(oo6.M0(2131752696, null)));
                    break;
                }
                break;
            case 27:
                sc8 sc8Var = (sc8) obj3;
                sc8Var.U(sc8Var.a0((TLRPC.MessageMedia) obj, (TL_stories.MediaArea) obj2));
                break;
            case 28:
                ((mub) obj3).R(((Float) obj2).floatValue(), (Bitmap) obj);
                break;
            default:
                fy8 fy8Var = (fy8) obj3;
                za5 za5Var2 = fy8Var.J;
                Bitmap bitmap3 = (Bitmap) obj2;
                fy8Var.s = (Bitmap) obj;
                Paint paint = new Paint(1);
                fy8Var.x = paint;
                Bitmap bitmap4 = fy8Var.s;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap4, tileMode, tileMode);
                fy8Var.w = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                an.i(colorMatrix, fqd.I.o() ? 0.05f : 0.25f);
                an.h(colorMatrix, fqd.I.o() ? -0.02f : -0.04f);
                fy8Var.x.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                fy8Var.y = new Matrix();
                za5Var2.b(bitmap3);
                rn0.d(za5Var2, fy8Var.c);
                fy8Var.K.d();
                break;
        }
    }

    public /* synthetic */ i35(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
