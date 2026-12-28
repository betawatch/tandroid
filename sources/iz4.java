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
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iz4 implements w7f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ iz4(c cVar, oqf oqfVar) {
        this.a = (byte) 5;
        this.b = oqfVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0192  */
    @Override // w7f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        d8f d8fVar;
        z35 z35Var;
        int i;
        float f;
        String str;
        int i2;
        float f2;
        String str2;
        int i3;
        qzc b2;
        TL_stars.StarsAmount starsAmount;
        rdb rdbVar;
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
                kz4 kz4Var = (kz4) obj3;
                if (obj != null && kz4Var.n1 == null && (obj instanceof uu6) && (d8fVar = kz4Var.o1) != null) {
                    d8fVar.a((uu6) obj);
                    break;
                }
                break;
            case 1:
                g15 g15Var = (g15) obj3;
                jfd jfdVar = (jfd) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (jfdVar != null && tL_error == null && (jfdVar instanceof kfd)) {
                    kfd kfdVar = (kfd) jfdVar;
                    g15Var.getMessagesController().q4(kfdVar.users, false);
                    g15Var.getMessagesController().j4(kfdVar.chats, false);
                    ArrayList<epc> arrayList2 = kfdVar.auctions;
                    int size = arrayList2.size();
                    while (b4 < size) {
                        epc epcVar = arrayList2.get(b4);
                        g15Var.a(epcVar.gift, epcVar.state, epcVar.user_state);
                        b4++;
                    }
                    break;
                }
                break;
            case 2:
                z35 z35Var2 = (z35) obj3;
                ArrayList arrayList3 = (ArrayList) obj;
                ((o4f) obj2).J = true;
                if (z35Var2.i2) {
                    float f3 = 8.0f;
                    arrayList3.add(d3f.F(nm.M(8.0f) + a.getCurrentActionBarHeight()));
                    if (TextUtils.isEmpty(z35Var2.j2)) {
                        z35Var = z35Var2;
                        rzc c2 = gj7.w1(z35Var.a).c2(b6f.h(z35Var.a).e());
                        if (c2 == null) {
                            gj7.w1(z35Var.a).k3(b6f.h(z35Var.a).f(), 0, true, null);
                        }
                        if (z35Var.U1 != null) {
                            int size2 = arrayList3.size();
                            if (z35Var.U1.b) {
                                vo2 vo2Var = z35Var.V1;
                                if (vo2Var == null) {
                                    vo2Var = z35Var.W0(R.drawable.filled_gift_send, aje.u0(aje.xi, z35Var.K0));
                                    z35Var.V1 = vo2Var;
                                }
                                String M0 = ki6.M0(2131749985, null);
                                int i8 = w35.b;
                                d3f M = d3f.M(w35.class);
                                M.d = -97;
                                M.l = vo2Var;
                                M.m = M0;
                                M.n = null;
                                arrayList3.add(M);
                            }
                            x35 x35Var = z35Var.U1;
                            if (x35Var.c) {
                                int i9 = x35Var.d;
                                CharSequence G = i9 > 0 ? ki6.G(i9, "Gift2ExportTONUnlocksIn", new Object[0]) : null;
                                if (gj7.w1(z35Var.a).r4.C0.f) {
                                    if (z35Var.W1 == null) {
                                        z35Var.W1 = z35Var.W0(R.drawable.filled_wallet_move, aje.u0(aje.xi, z35Var.K0));
                                    }
                                    String A = c.F(z35Var.a).A();
                                    if (G == null && A != null && A.length() >= 20) {
                                        G = z35.X0(aje.u0(aje.l5, z35Var.K0), A);
                                    }
                                    vo2 vo2Var2 = z35Var.W1;
                                    String M02 = ki6.M0(2131749982, null);
                                    int i10 = w35.b;
                                    d3f M2 = d3f.M(w35.class);
                                    M2.d = -98;
                                    M2.l = vo2Var2;
                                    M2.m = M02;
                                    M2.n = G;
                                    arrayList3.add(M2);
                                } else {
                                    vo2 vo2Var3 = z35Var.X1;
                                    if (vo2Var3 == null) {
                                        vo2Var3 = z35Var.W0(R.drawable.fragment, -16777216);
                                        z35Var.X1 = vo2Var3;
                                    }
                                    String M03 = ki6.M0(2131749856, null);
                                    int i11 = w35.b;
                                    d3f M3 = d3f.M(w35.class);
                                    M3.d = -99;
                                    M3.l = vo2Var3;
                                    M3.m = M03;
                                    M3.n = G;
                                    arrayList3.add(M3);
                                }
                            }
                            i = nm.M(56.0f) * (arrayList3.size() - size2);
                        } else {
                            i = 0;
                        }
                        if (!z35Var.R1 && z35Var.T1 == null && z35Var.U1 == null && c2 != null && c2.birthday == null) {
                            d3f c = d3f.c(1, R.drawable.menu_birthday, ki6.M0(2131749235, null));
                            c.r = true;
                            arrayList3.add(c);
                            i += nm.M(50.0f);
                        }
                        int i12 = i;
                        if (z35Var.S1 != null) {
                            i12 = i12 + z35Var.V0(arrayList3, 2, ki6.M0(2131753665, null), (ArrayList) z35Var.S1.d, null) + z35Var.V0(arrayList3, 3, ki6.M0(2131753658, null), (ArrayList) z35Var.S1.c, null) + z35Var.V0(arrayList3, 4, ki6.M0(2131753659, null), (ArrayList) z35Var.S1.e, null);
                        }
                        qzc f4 = b6f.h(z35Var.a).f();
                        if (!z35Var.R1 && z35Var.T1 == null && z35Var.U1 == null && f4 != null) {
                            ArrayList arrayList4 = new ArrayList(1);
                            arrayList4.add(f4);
                            i12 += z35Var.V0(arrayList3, 5, ki6.M0(2131749977, null), arrayList4, ki6.M0(2131749978, null));
                        }
                        gj7 w1 = gj7.w1(z35Var.a);
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = z35Var.d2;
                        int size3 = arrayList6.size();
                        int i13 = 0;
                        while (i13 < size3) {
                            Object obj4 = arrayList6.get(i13);
                            i13++;
                            qzc b22 = w1.b2(Long.valueOf(((tsc) obj4).peer.user_id));
                            if (b22 != null && !b22.self && !n6f.z(b22)) {
                                long j = b22.id;
                                ewf ewfVar = z35Var.S1;
                                if (ewfVar == null || !ewfVar.e(j)) {
                                    arrayList5.add(b22);
                                }
                            }
                        }
                        if (!z35Var.Y1.isEmpty()) {
                            HashSet hashSet = new HashSet();
                            int size4 = arrayList5.size();
                            int i14 = 0;
                            while (i14 < size4) {
                                Object obj5 = arrayList5.get(i14);
                                i14++;
                                hashSet.add(Long.valueOf(((qzc) obj5).id));
                            }
                            ArrayList arrayList7 = z35Var.a2;
                            int size5 = arrayList7.size();
                            int i15 = 0;
                            while (i15 < size5) {
                                Object obj6 = arrayList7.get(i15);
                                i15++;
                                hashSet.add(Long.valueOf(((rxb) obj6).user_id));
                            }
                            ArrayList arrayList8 = new ArrayList();
                            for (qzc qzcVar : z35Var.Y1.values()) {
                                if (!hashSet.contains(Long.valueOf(qzcVar.id))) {
                                    arrayList8.add(qzcVar);
                                }
                            }
                            i12 += z35Var.V0(arrayList3, 7, null, arrayList8, null);
                        }
                        int V0 = i12 + z35Var.V0(arrayList3, 6, ki6.M0(2131749361, null), arrayList5, null);
                        long e = b6f.h(z35Var.a).e();
                        int i16 = 0;
                        while (i16 < z35Var.c2.size()) {
                            String str3 = (String) z35Var.c2.get(i16);
                            ArrayList arrayList9 = (ArrayList) z35Var.b2.get(str3);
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
                                    rxb rxbVar = (rxb) obj7;
                                    String str4 = r9;
                                    int i18 = i16;
                                    long j2 = rxbVar.user_id;
                                    if (j2 != e) {
                                        float f5 = f3;
                                        ewf ewfVar2 = z35Var.S1;
                                        if ((ewfVar2 == null || !ewfVar2.e(j2)) && (b2 = w1.b2(Long.valueOf(rxbVar.user_id))) != null) {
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
                                V0 += z35Var.V0(arrayList3, i3 + 8, str3.toUpperCase(), arrayList5, null);
                            }
                            i16 = i3 + 1;
                            f3 = f2;
                            r9 = str2;
                        }
                        f = f3;
                        str = r9;
                        i2 = V0;
                    } else {
                        if (z35Var2.e2.isEmpty() && z35Var2.f2.isEmpty()) {
                            if (z35Var2.k2 >= 0) {
                                int f1 = z35.f1(null, arrayList3);
                                for (int i19 = 0; i19 < 3; i19++) {
                                    arrayList3.add(d3f.q(i19, 6));
                                }
                                i2 = nm.M(168.0f) + f1;
                            } else {
                                arrayList3.add(d32.i(ki6.M0(2131745369, null), ki6.M0(2131747736, null)));
                                i2 = nm.M(200.0f);
                            }
                            z35Var = z35Var2;
                        } else {
                            z35Var = z35Var2;
                            int V02 = z35Var.V0(arrayList3, 1, null, z35Var2.e2, null);
                            boolean isEmpty = z35Var.e2.isEmpty();
                            ArrayList arrayList10 = z35Var.f2;
                            int i20 = 0;
                            for (int i21 = 0; i21 < arrayList10.size(); i21++) {
                                if (i21 == 0 && isEmpty) {
                                    i20 += z35.f1(null, arrayList3);
                                }
                                tub tubVar = (tub) arrayList10.get(i21);
                                int i22 = u35.b;
                                d3f M4 = d3f.M(u35.class);
                                M4.d = 1;
                                M4.y = -tubVar.id;
                                M4.H = tubVar;
                                arrayList3.add(M4);
                                i20 += nm.M(56.0f);
                            }
                            i2 = V02 + i20;
                        }
                        f = 8.0f;
                        str = null;
                    }
                    arrayList3.add(d3f.E(str));
                    int M5 = nm.M(12.0f) + i2;
                    int measuredHeight = z35Var.m1.getMeasuredHeight();
                    if (measuredHeight <= 0) {
                        measuredHeight = nm.q.y;
                    }
                    arrayList3.add(d3f.F(Math.max(0, nm.M(2.0f) + (((measuredHeight - nm.m) - (nm.M(f) + a.getCurrentActionBarHeight())) - M5))));
                    break;
                }
                break;
            case 3:
                ((w45) obj3).U0((ArrayList) obj, (o4f) obj2);
                break;
            case 4:
                pqc pqcVar = (pqc) obj;
                ((m18) obj3).a(Long.valueOf(Math.max(0L, (pqcVar == null || (starsAmount = pqcVar.available_balance) == null || !pqcVar.withdrawal_enabled) ? 0L : starsAmount.amount)), (TLRPC.TL_error) obj2);
                break;
            case 5:
                oqf oqfVar = (oqf) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str5 = (String) obj2;
                if (wallettransaction == null) {
                    c.o("emulate disable backup, no transaction: ".concat(str5 != null ? str5 : "NULL_ERROR"));
                    if (str5 == null) {
                        str5 = "NULL_ERROR";
                    }
                    oqfVar.a(null, str5);
                    break;
                } else {
                    oqfVar.a(Long.valueOf(wallettransaction.fee), null);
                    break;
                }
            case 6:
                za5 za5Var = (za5) obj3;
                TL_wallet.walletStakingInfo walletstakinginfo = (TL_wallet.walletStakingInfo) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                ArrayList arrayList11 = za5Var.v;
                za5Var.e = -1;
                za5Var.d = walletstakinginfo == null ? SystemClock.elapsedRealtime() : 0L;
                if (walletstakinginfo != null) {
                    za5Var.p(walletstakinginfo);
                } else if (tL_error2 != null) {
                    tg4.d("wallet staking: getStakingInfo " + tL_error2.text);
                    if ("WALLET_STAKING_DISABLED".equals(tL_error2.text) || "WALLET_CREATING".equals(tL_error2.text) || "WALLET_UNAVAILABLE".equals(tL_error2.text)) {
                        za5Var.p(null);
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
                ((aa5) obj3).a((tL_error3 == null && emb.d(hqb.b, (TLEnumObject) obj)) ? null : sc5.z(tL_error3, "closeSession"));
                break;
            case 8:
                sc5 sc5Var = (sc5) obj3;
                kjd kjdVar = (kjd) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                c cVar = sc5Var.b;
                ArrayList arrayList13 = sc5Var.d;
                sc5Var.e = -1;
                if (tL_error4 != null || kjdVar == null) {
                    sc5.z(tL_error4, "getSessions");
                    cVar.Z();
                    break;
                } else {
                    arrayList13.clear();
                    ArrayList<ssc> arrayList14 = kjdVar.sessions;
                    if (arrayList14 != null) {
                        arrayList13.addAll(arrayList14);
                    }
                    cVar.Z();
                    break;
                }
            case 9:
                ((kd5) obj3).i0((ArrayList) obj, (o4f) obj2);
                break;
            case 10:
                ((ArrayList) obj).add(d3f.j(-1, ((lk5) obj3).S1));
                break;
            case 11:
                kl5 kl5Var = (kl5) obj3;
                ArrayList arrayList15 = (ArrayList) obj;
                ArrayList arrayList16 = new ArrayList(0);
                kl5Var.c = arrayList16;
                arrayList16.addAll(rl5.a(kl5Var.a).f);
                if (!kl5Var.c.isEmpty()) {
                    for (int i23 = 0; i23 < kl5Var.c.size(); i23++) {
                        String str6 = (String) kl5Var.c.get(i23);
                        if (str6.startsWith("#") || str6.startsWith("$")) {
                            arrayList15.add(d3f.c(i23 + 1, str6.startsWith("$") ? R.drawable.menu_cashtag : R.drawable.menu_hashtag, str6.substring(1)));
                        }
                    }
                    arrayList15.add(d3f.c(0, R.drawable.msg_clear_recent, ki6.M0(2131752012, null)));
                    break;
                }
                break;
            case 12:
                sl5 sl5Var = (sl5) obj3;
                ArrayList arrayList17 = (ArrayList) obj;
                ArrayList arrayList18 = sl5Var.U;
                boolean z3 = sl5Var.V && (rdbVar = sl5Var.W) != null && rdbVar.i.size() > 0;
                if (z3) {
                    rdb rdbVar2 = sl5Var.W;
                    int i24 = ij7.b;
                    d3f M6 = d3f.M(ij7.class);
                    M6.H = rdbVar2;
                    arrayList17.add(M6);
                }
                sl5Var.X = z3;
                while (i6 < arrayList18.size()) {
                    int i25 = i6 + 1;
                    xa7 xa7Var = (xa7) arrayList18.get(i6);
                    d3f d3fVar = new d3f(33);
                    d3fVar.d = i25;
                    d3fVar.H = xa7Var;
                    arrayList17.add(d3fVar);
                    i6 = i25;
                }
                if (sl5Var.Y || !sl5Var.b0) {
                    arrayList17.add(d3f.q(-2, 1));
                    arrayList17.add(d3f.q(-3, 1));
                    arrayList17.add(d3f.q(-4, 1));
                }
                if (!sl5Var.X && z3) {
                    nm.h3(new r45(sl5Var, (byte) 21));
                    break;
                }
                break;
            case 13:
                c16 c16Var = (c16) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Bitmap bitmap2 = (Bitmap) obj2;
                g16 g16Var = c16Var.O;
                g16Var.f.setAlpha(1.0f);
                if (g16Var.u) {
                    c16Var.d = bitmap;
                }
                y65 y65Var = g16Var.n;
                if (y65Var != null) {
                    y65Var.b(bitmap2);
                    vm0.d(g16Var.n, c16Var);
                    ViewGroup viewGroup = g16Var.H;
                    if (viewGroup != null) {
                        viewGroup.invalidate();
                        break;
                    }
                }
                break;
            case 14:
                zc6 zc6Var = (zc6) obj3;
                f5d f5dVar = (f5d) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                zc6Var.c();
                if (f5dVar instanceof g5d) {
                    g5d g5dVar = (g5d) f5dVar;
                    gj7.w1(zc6Var.b).q4(g5dVar.users, false);
                    e T = LaunchActivity.T();
                    if (T != null && !g5dVar.tones.isEmpty()) {
                        new e0(T.getContext(), g5dVar.tones.get(0), T.getResourceProvider()).show();
                        break;
                    }
                } else if (tL_error5 != null) {
                    if ("AICOMPOSE_TONE_SLUG_INVALID".equalsIgnoreCase(tL_error5.text)) {
                        du2.v(null, 2131754971, zc6.d(), R.raw.error, 36);
                        break;
                    } else {
                        zc6.d().g0(tL_error5, false);
                        break;
                    }
                }
                break;
            case 15:
                pj6 pj6Var = (pj6) obj3;
                ArrayList arrayList19 = (ArrayList) obj;
                String M04 = ki6.M0(2131752641, null);
                String M05 = ki6.M0(2131752635, null);
                d3f d3fVar2 = new d3f(2);
                d3fVar2.m = M04;
                d3fVar2.p = M05;
                d3fVar2.k = R.raw.biz_map;
                arrayList19.add(d3fVar2);
                arrayList19.add(d3f.k(pj6Var.d));
                arrayList19.add(d3f.E(null));
                d3f i26 = d3f.i(1, ki6.M0(2131752634, null));
                i26.N(pj6Var.x != null);
                arrayList19.add(i26);
                if (pj6Var.x != null) {
                    arrayList19.add(d3f.k(pj6Var.f));
                }
                arrayList19.add(d3f.E(null));
                if (pj6Var.w != null && (pj6Var.x != null || !TextUtils.isEmpty(pj6Var.y))) {
                    z2 = true;
                }
                pj6Var.J = z2;
                if (z2) {
                    d3f e2 = d3f.e(2, ki6.M0(2131752639, null));
                    e2.s = true;
                    arrayList19.add(e2);
                    arrayList19.add(d3f.E(null));
                }
                pj6Var.h0(true);
                break;
            case 16:
                bn6 bn6Var = (bn6) obj3;
                i5d i5dVar = (i5d) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                po6 po6Var = bn6Var.U;
                bn6Var.N = false;
                if (i5dVar instanceof j5d) {
                    bn6Var.n();
                    po6Var.b2(false, true);
                    bn6Var.postDelayed(new j66(bn6Var, i5dVar, (byte) 29), 150L);
                    break;
                } else {
                    po6Var.O1(false, true);
                    if (tL_error6.text.contains("PHONE_NUMBER_INVALID")) {
                        po6Var.P1(ki6.M0(2131745632, null), ki6.M0(2131748821, "InvalidPhoneNumber"));
                        break;
                    } else if (!tL_error6.text.contains("PHONE_CODE_EMPTY") && !tL_error6.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error6.text.contains("PHONE_CODE_EXPIRED")) {
                            bn6Var.c(true);
                            po6Var.a2(0, true, null, true);
                            po6Var.P1(ki6.M0(2131745632, null), ki6.M0(2131751944, "CodeExpired"));
                            break;
                        } else if (tL_error6.text.contains("FIRSTNAME_INVALID")) {
                            po6Var.P1(ki6.M0(2131745632, null), ki6.M0(2131748824, "InvalidFirstName"));
                            break;
                        } else if (tL_error6.text.contains("LASTNAME_INVALID")) {
                            po6Var.P1(ki6.M0(2131745632, null), ki6.M0(2131748822, "InvalidLastName"));
                            break;
                        } else {
                            po6Var.P1(ki6.M0(2131745632, null), tL_error6.text);
                            break;
                        }
                    } else {
                        po6Var.P1(ki6.M0(2131745632, null), ki6.M0(2131748825, "InvalidCode"));
                        break;
                    }
                }
                break;
            case 17:
                sy6 sy6Var = (sy6) obj3;
                p7d p7dVar = (p7d) obj;
                if (p7dVar instanceof q7d) {
                    q7d q7dVar = (q7d) p7dVar;
                    sy6Var.getMessagesController().q4(q7dVar.users, false);
                    sy6Var.getMessagesController().j4(q7dVar.chats, false);
                    int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    for (int i27 = 0; i27 < q7dVar.categories.size(); i27++) {
                        wsc wscVar = q7dVar.categories.get(i27);
                        usc uscVar = wscVar.category;
                        if (uscVar == usc.c) {
                            sy6Var.n1 = wscVar.peers;
                            sy6Var.getUserConfig().I = currentTimeMillis;
                        } else if (uscVar == usc.a) {
                            sy6Var.p1 = wscVar.peers;
                            sy6Var.getUserConfig().K = currentTimeMillis;
                        } else {
                            usc uscVar2 = usc.b;
                            ArrayList<tsc> arrayList20 = wscVar.peers;
                            if (uscVar == uscVar2) {
                                sy6Var.o1 = arrayList20;
                                sy6Var.getUserConfig().J = currentTimeMillis;
                            } else {
                                sy6Var.m1 = arrayList20;
                                long e3 = sy6Var.getUserConfig().e();
                                int i28 = 0;
                                while (true) {
                                    if (i28 < sy6Var.m1.size()) {
                                        if (((tsc) sy6Var.m1.get(i28)).peer.user_id == e3) {
                                            sy6Var.m1.remove(i28);
                                        } else {
                                            i28++;
                                        }
                                    }
                                }
                                sy6Var.getUserConfig().H = (int) (System.currentTimeMillis() / 1000);
                            }
                        }
                    }
                    sy6Var.getUserConfig().u(false);
                    sy6Var.p();
                    sy6Var.getNotificationCenter().k(84, new Object[0]);
                    sy6Var.getNotificationCenter().k(85, new Object[0]);
                    sy6Var.getNotificationCenter().k(86, new Object[0]);
                    sy6Var.getNotificationCenter().k(87, new Object[0]);
                    sy6Var.getMessagesStorage().a.b(new vm6((Object) sy6Var, (Object) q7dVar, (byte) 19));
                    break;
                } else if (p7dVar instanceof r7d) {
                    sy6Var.getUserConfig().Z = false;
                    sy6Var.getUserConfig().s = (int) (System.currentTimeMillis() / 1000);
                    sy6Var.getUserConfig().u(false);
                    sy6Var.I();
                    break;
                }
                break;
            case 18:
                q58 q58Var = (q58) obj3;
                q58Var.D0 = ((Integer) obj).intValue();
                q58Var.E0 = ((Integer) obj2).intValue();
                nm.i3(new av6(q58Var, b3), 60L);
                break;
            case 19:
                ov2 ov2Var = (ov2) obj3;
                pcd pcdVar = (pcd) obj;
                if (((TLRPC.TL_error) obj2) == null && pcdVar != null && (arrayList = pcdVar.messages) != null && !arrayList.isEmpty()) {
                    i5 = pcdVar.messages.get(0).id;
                }
                nm.h3(new ah7(ov2Var, i5, (byte) 1));
                break;
            case 20:
                hp2 hp2Var = (hp2) obj3;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                if (tL_error7 != null) {
                    hp2Var.a(null, tL_error7);
                    break;
                } else {
                    hp2Var.a(new TLEnumObject(hqb.b), null);
                    break;
                }
            case 21:
                t81 t81Var = (t81) obj3;
                u4d u4dVar = (u4d) obj;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj2;
                if (u4dVar instanceof v4d) {
                    v4d v4dVar = (v4d) u4dVar;
                    t81Var.a(Boolean.FALSE, v4dVar, Long.valueOf(v4dVar.hash), Boolean.TRUE);
                    break;
                } else if (u4dVar instanceof w4d) {
                    Boolean bool = Boolean.TRUE;
                    t81Var.a(bool, null, 0L, bool);
                    break;
                } else {
                    tg4.d("getting web settings error ".concat(tL_error8 != null ? tL_error8.code + " " + tL_error8.text : ""));
                    Boolean bool2 = Boolean.FALSE;
                    if (tL_error8 != null && ((i4 = tL_error8.code) == -2000 || i4 == -2001)) {
                        z = false;
                    }
                    t81Var.a(bool2, null, 0L, Boolean.valueOf(z));
                    break;
                }
            case 22:
                ((ArrayList) obj).add(d3f.k(((fs7) obj3).S1));
                break;
            case 23:
                final yt7 yt7Var = (yt7) obj3;
                final long longValue = ((Long) obj).longValue();
                g16 K = g16.K(yt7Var, (View) obj2);
                K.Z(aje.Z(nm.M(16.0f), yt7Var.getThemedColor(aje.X5)));
                K.s = (short) 51;
                K.Y(5);
                K.b(R.drawable.msg_message, ki6.M0(2131747845, null), new Runnable() { // from class: vt7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b4;
                        long j3 = longValue;
                        yt7 yt7Var2 = yt7Var;
                        switch (b5) {
                            case 0:
                                yt7Var2.q0(j3);
                                break;
                            default:
                                yt7Var2.o0(j3);
                                break;
                        }
                    }
                }, false);
                String M06 = ki6.M0(2131747376, null);
                final byte b5 = true ? (byte) 1 : (byte) 0;
                K.b(R.drawable.msg_viewintopic, M06, new Runnable() { // from class: vt7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b52 = b5;
                        long j3 = longValue;
                        yt7 yt7Var2 = yt7Var;
                        switch (b52) {
                            case 0:
                                yt7Var2.q0(j3);
                                break;
                            default:
                                yt7Var2.o0(j3);
                                break;
                        }
                    }
                }, false);
                K.c0();
                break;
            case 24:
                c18 c18Var = (c18) obj3;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                TextView textView = c18Var.Z1;
                c18Var.d2 = null;
                if (wallettransaction2 != null) {
                    long j3 = wallettransaction2.fee;
                    if (j3 > 0) {
                        c18Var.e2 = j3;
                        textView.setText(ki6.a0(null, null, 2131749480, d28.n(j3)));
                        if (!c18Var.j2) {
                            c18Var.j2 = false;
                            nm.r(c18Var.k2);
                            c18Var.b2.setLoading(false);
                            c18Var.W0();
                            break;
                        }
                    }
                }
                textView.setVisibility(8);
                if (!c18Var.j2) {
                }
                break;
            case 25:
                ((q28) obj3).j0((ArrayList) obj);
                break;
            case 26:
                s28 s28Var = (s28) obj3;
                ArrayList arrayList21 = (ArrayList) obj;
                ArrayList arrayList22 = s28Var.b;
                String M07 = ki6.M0(2131752695, null);
                d3f d3fVar3 = new d3f(9);
                d3fVar3.d = -1;
                d3fVar3.m = M07;
                d3fVar3.N(s28Var.r);
                arrayList21.add(d3fVar3);
                arrayList21.add(d3f.E(null));
                if (s28Var.r) {
                    for (int i29 = 0; i29 < arrayList22.size(); i29++) {
                        if (i29 > 0) {
                            arrayList21.add(d3f.E(null));
                        }
                        p28 p28Var = (p28) arrayList22.get(i29);
                        if (!s28Var.h0()) {
                            int i30 = i29 * 3;
                            arrayList21.add(d3f.f(ki6.M0(2131752694, null), p28.a(p28Var.a), i30));
                            arrayList21.add(d3f.f(ki6.M0(2131752700, null), p28.a(p28Var.b), i30 + 1));
                            d3f e4 = d3f.e(i30 + 2, ki6.M0(2131745885, null));
                            e4.s = true;
                            arrayList21.add(e4);
                        }
                    }
                    if (s28Var.i0()) {
                        arrayList21.add(d3f.E(null));
                        d3f c3 = d3f.c(-2, R.drawable.menu_premium_clock_add, ki6.M0(2131752701, null));
                        c3.r = true;
                        arrayList21.add(c3);
                    }
                    arrayList21.add(d3f.E(ki6.M0(2131752696, null)));
                    break;
                }
                break;
            case 27:
                y58 y58Var = (y58) obj3;
                y58Var.U(y58Var.a0((TLRPC.MessageMedia) obj, (uac) obj2));
                break;
            case 28:
                ((wjb) obj3).Q(((Float) obj2).floatValue(), (Bitmap) obj);
                break;
            default:
                vq8 vq8Var = (vq8) obj3;
                y65 y65Var2 = vq8Var.J;
                Bitmap bitmap3 = (Bitmap) obj2;
                vq8Var.s = (Bitmap) obj;
                Paint paint = new Paint(1);
                vq8Var.x = paint;
                Bitmap bitmap4 = vq8Var.s;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap4, tileMode, tileMode);
                vq8Var.w = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                nm.i(colorMatrix, aje.I.o() ? 0.05f : 0.25f);
                nm.h(colorMatrix, aje.I.o() ? -0.02f : -0.04f);
                vq8Var.x.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                vq8Var.y = new Matrix();
                y65Var2.b(bitmap3);
                vm0.d(y65Var2, vq8Var.c);
                vq8Var.K.d();
                break;
        }
    }

    public /* synthetic */ iz4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
