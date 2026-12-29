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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class jz4 implements nbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jz4(c cVar, huf hufVar) {
        this.a = (byte) 5;
        this.b = hufVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0192  */
    @Override // nbf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        ubf ubfVar;
        a45 a45Var;
        int i;
        float f;
        String str;
        int i2;
        float f2;
        String str2;
        zzf zzfVar;
        k2d b2;
        TL_stars.StarsAmount starsAmount;
        kfb kfbVar;
        ArrayList<TLRPC.Message> arrayList;
        int i3;
        byte b = this.a;
        boolean z = true;
        z = true;
        final byte b3 = 0;
        r10 = 0;
        r10 = 0;
        r10 = 0;
        int i4 = 0;
        r10 = false;
        boolean z2 = false;
        int i5 = 0;
        int i6 = 0;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                lz4 lz4Var = (lz4) obj3;
                if (obj != null && lz4Var.n1 == null && (obj instanceof bw6) && (ubfVar = lz4Var.o1) != null) {
                    ubfVar.a((bw6) obj);
                    break;
                }
                break;
            case 1:
                h15 h15Var = (h15) obj3;
                did didVar = (did) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (didVar != null && tL_error == null && (didVar instanceof eid)) {
                    eid eidVar = (eid) didVar;
                    h15Var.getMessagesController().o4(eidVar.users, false);
                    h15Var.getMessagesController().h4(eidVar.chats, false);
                    ArrayList<wrc> arrayList2 = eidVar.auctions;
                    int size = arrayList2.size();
                    int i7 = 0;
                    while (i7 < size) {
                        wrc wrcVar = arrayList2.get(i7);
                        i7++;
                        wrc wrcVar2 = wrcVar;
                        h15Var.a(wrcVar2.gift, wrcVar2.state, wrcVar2.user_state);
                    }
                    break;
                }
                break;
            case 2:
                a45 a45Var2 = (a45) obj3;
                ArrayList arrayList3 = (ArrayList) obj;
                ((f8f) obj2).J = true;
                if (a45Var2.i2) {
                    float f3 = 8.0f;
                    arrayList3.add(v6f.F(nm.M(8.0f) + a.getCurrentActionBarHeight()));
                    if (TextUtils.isEmpty(a45Var2.j2)) {
                        a45Var = a45Var2;
                        l2d c2 = mk7.w1(a45Var.a).c2(t9f.h(a45Var.a).e());
                        if (c2 == null) {
                            mk7.w1(a45Var.a).i3(t9f.h(a45Var.a).f(), 0, true, null);
                        }
                        if (a45Var.U1 != null) {
                            int size2 = arrayList3.size();
                            if (a45Var.U1.b) {
                                wo2 wo2Var = a45Var.V1;
                                if (wo2Var == null) {
                                    wo2Var = a45Var.W0(R.drawable.filled_gift_send, yle.u0(yle.xi, a45Var.K0));
                                    a45Var.V1 = wo2Var;
                                }
                                String M0 = fj6.M0(2131749985, null);
                                int i8 = x35.b;
                                v6f M = v6f.M(x35.class);
                                M.d = -97;
                                M.l = wo2Var;
                                M.m = M0;
                                M.n = null;
                                arrayList3.add(M);
                            }
                            y35 y35Var = a45Var.U1;
                            if (y35Var.c) {
                                int i9 = y35Var.d;
                                CharSequence G = i9 > 0 ? fj6.G(i9, "Gift2ExportTONUnlocksIn", new Object[0]) : null;
                                if (mk7.w1(a45Var.a).r4.D0.f) {
                                    if (a45Var.W1 == null) {
                                        a45Var.W1 = a45Var.W0(R.drawable.filled_wallet_move, yle.u0(yle.xi, a45Var.K0));
                                    }
                                    String A = c.F(a45Var.a).A();
                                    if (G == null && A != null && A.length() >= 20) {
                                        G = a45.X0(yle.u0(yle.l5, a45Var.K0), A);
                                    }
                                    wo2 wo2Var2 = a45Var.W1;
                                    String M02 = fj6.M0(2131749982, null);
                                    int i10 = x35.b;
                                    v6f M2 = v6f.M(x35.class);
                                    M2.d = -98;
                                    M2.l = wo2Var2;
                                    M2.m = M02;
                                    M2.n = G;
                                    arrayList3.add(M2);
                                } else {
                                    wo2 wo2Var3 = a45Var.X1;
                                    if (wo2Var3 == null) {
                                        wo2Var3 = a45Var.W0(R.drawable.fragment, -16777216);
                                        a45Var.X1 = wo2Var3;
                                    }
                                    String M03 = fj6.M0(2131749856, null);
                                    int i11 = x35.b;
                                    v6f M3 = v6f.M(x35.class);
                                    M3.d = -99;
                                    M3.l = wo2Var3;
                                    M3.m = M03;
                                    M3.n = G;
                                    arrayList3.add(M3);
                                }
                            }
                            i = nm.M(56.0f) * (arrayList3.size() - size2);
                        } else {
                            i = 0;
                        }
                        if (!a45Var.R1 && a45Var.T1 == null && a45Var.U1 == null && c2 != null && c2.birthday == null) {
                            v6f c = v6f.c(1, R.drawable.menu_birthday, fj6.M0(2131749235, null));
                            c.r = true;
                            arrayList3.add(c);
                            i += nm.M(50.0f);
                        }
                        int i12 = i;
                        if (a45Var.S1 != null) {
                            i12 = i12 + a45Var.V0(arrayList3, 2, fj6.M0(2131753665, null), (ArrayList) a45Var.S1.d, null) + a45Var.V0(arrayList3, 3, fj6.M0(2131753658, null), (ArrayList) a45Var.S1.c, null) + a45Var.V0(arrayList3, 4, fj6.M0(2131753659, null), (ArrayList) a45Var.S1.e, null);
                        }
                        k2d f4 = t9f.h(a45Var.a).f();
                        if (!a45Var.R1 && a45Var.T1 == null && a45Var.U1 == null && f4 != null) {
                            ArrayList arrayList4 = new ArrayList(1);
                            arrayList4.add(f4);
                            i12 += a45Var.V0(arrayList3, 5, fj6.M0(2131749977, null), arrayList4, fj6.M0(2131749978, null));
                        }
                        mk7 w1 = mk7.w1(a45Var.a);
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = a45Var.d2;
                        int size3 = arrayList6.size();
                        int i13 = 0;
                        while (i13 < size3) {
                            Object obj4 = arrayList6.get(i13);
                            i13++;
                            k2d b22 = w1.b2(Long.valueOf(((mvc) obj4).peer.user_id));
                            if (b22 != null && !b22.self && !faf.z(b22)) {
                                long j = b22.id;
                                zzf zzfVar2 = a45Var.S1;
                                if (zzfVar2 == null || !zzfVar2.e(j)) {
                                    arrayList5.add(b22);
                                }
                            }
                        }
                        if (!a45Var.Y1.isEmpty()) {
                            HashSet hashSet = new HashSet();
                            int size4 = arrayList5.size();
                            int i14 = 0;
                            while (i14 < size4) {
                                Object obj5 = arrayList5.get(i14);
                                i14++;
                                hashSet.add(Long.valueOf(((k2d) obj5).id));
                            }
                            ArrayList arrayList7 = a45Var.a2;
                            int size5 = arrayList7.size();
                            int i15 = 0;
                            while (i15 < size5) {
                                Object obj6 = arrayList7.get(i15);
                                i15++;
                                hashSet.add(Long.valueOf(((zzb) obj6).user_id));
                            }
                            ArrayList arrayList8 = new ArrayList();
                            for (k2d k2dVar : a45Var.Y1.values()) {
                                if (!hashSet.contains(Long.valueOf(k2dVar.id))) {
                                    arrayList8.add(k2dVar);
                                }
                            }
                            i12 += a45Var.V0(arrayList3, 7, null, arrayList8, null);
                        }
                        int V0 = i12 + a45Var.V0(arrayList3, 6, fj6.M0(2131749361, null), arrayList5, null);
                        long e = t9f.h(a45Var.a).e();
                        int i16 = 0;
                        while (i16 < a45Var.c2.size()) {
                            String str3 = (String) a45Var.c2.get(i16);
                            ArrayList arrayList9 = (ArrayList) a45Var.b2.get(str3);
                            if (arrayList9 == null) {
                                f2 = f3;
                                str2 = r8;
                            } else {
                                arrayList5.clear();
                                int size6 = arrayList9.size();
                                int i17 = b3;
                                while (i17 < size6) {
                                    Object obj7 = arrayList9.get(i17);
                                    i17++;
                                    zzb zzbVar = (zzb) obj7;
                                    float f5 = f3;
                                    String str4 = r8;
                                    long j2 = zzbVar.user_id;
                                    if (j2 != e && (((zzfVar = a45Var.S1) == null || !zzfVar.e(j2)) && (b2 = w1.b2(Long.valueOf(zzbVar.user_id))) != null)) {
                                        arrayList5.add(b2);
                                    }
                                    f3 = f5;
                                    r8 = str4;
                                }
                                f2 = f3;
                                str2 = r8;
                                V0 += a45Var.V0(arrayList3, i16 + 8, str3.toUpperCase(), arrayList5, null);
                            }
                            i16++;
                            f3 = f2;
                            r8 = str2;
                            b3 = 0;
                        }
                        f = f3;
                        str = r8;
                        i2 = V0;
                    } else {
                        if (a45Var2.e2.isEmpty() && a45Var2.f2.isEmpty()) {
                            if (a45Var2.k2 >= 0) {
                                int f1 = a45.f1(null, arrayList3);
                                for (int i18 = 0; i18 < 3; i18++) {
                                    arrayList3.add(v6f.q(i18, 6));
                                }
                                i2 = nm.M(168.0f) + f1;
                            } else {
                                arrayList3.add(e32.i(fj6.M0(2131745336, null), fj6.M0(2131747703, null)));
                                i2 = nm.M(200.0f);
                            }
                            a45Var = a45Var2;
                        } else {
                            a45Var = a45Var2;
                            int V02 = a45Var.V0(arrayList3, 1, null, a45Var2.e2, null);
                            boolean isEmpty = a45Var.e2.isEmpty();
                            ArrayList arrayList10 = a45Var.f2;
                            int i19 = 0;
                            for (int i20 = 0; i20 < arrayList10.size(); i20++) {
                                if (i20 == 0 && isEmpty) {
                                    i19 += a45.f1(null, arrayList3);
                                }
                                bxb bxbVar = (bxb) arrayList10.get(i20);
                                int i21 = v35.b;
                                v6f M4 = v6f.M(v35.class);
                                M4.d = 1;
                                M4.y = -bxbVar.id;
                                M4.H = bxbVar;
                                arrayList3.add(M4);
                                i19 += nm.M(56.0f);
                            }
                            i2 = V02 + i19;
                        }
                        f = 8.0f;
                        str = null;
                    }
                    arrayList3.add(v6f.E(str));
                    int M5 = nm.M(12.0f) + i2;
                    int measuredHeight = a45Var.m1.getMeasuredHeight();
                    if (measuredHeight <= 0) {
                        measuredHeight = nm.q.y;
                    }
                    arrayList3.add(v6f.F(Math.max(0, nm.M(2.0f) + (((measuredHeight - nm.m) - (nm.M(f) + a.getCurrentActionBarHeight())) - M5))));
                    break;
                }
                break;
            case 3:
                ((x45) obj3).U0((ArrayList) obj, (f8f) obj2);
                break;
            case 4:
                htc htcVar = (htc) obj;
                ((e38) obj3).a(Long.valueOf(Math.max(0L, (htcVar == null || (starsAmount = htcVar.available_balance) == null || !htcVar.withdrawal_enabled) ? 0L : starsAmount.amount)), (TLRPC.TL_error) obj2);
                break;
            case 5:
                huf hufVar = (huf) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str5 = (String) obj2;
                if (wallettransaction == null) {
                    c.o("emulate disable backup, no transaction: ".concat(str5 != null ? str5 : "NULL_ERROR"));
                    if (str5 == null) {
                        str5 = "NULL_ERROR";
                    }
                    hufVar.a(null, str5);
                    break;
                } else {
                    hufVar.a(Long.valueOf(wallettransaction.fee), null);
                    break;
                }
            case 6:
                bb5 bb5Var = (bb5) obj3;
                TL_wallet.walletStakingInfo walletstakinginfo = (TL_wallet.walletStakingInfo) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                ArrayList arrayList11 = bb5Var.v;
                bb5Var.e = -1;
                bb5Var.d = walletstakinginfo == null ? SystemClock.elapsedRealtime() : 0L;
                if (walletstakinginfo != null) {
                    bb5Var.p(walletstakinginfo);
                } else if (tL_error2 != null) {
                    ug4.d("wallet staking: getStakingInfo " + tL_error2.text);
                    if ("WALLET_STAKING_DISABLED".equals(tL_error2.text) || "WALLET_CREATING".equals(tL_error2.text) || "WALLET_UNAVAILABLE".equals(tL_error2.text)) {
                        bb5Var.p(null);
                    }
                }
                ArrayList arrayList12 = new ArrayList(arrayList11);
                arrayList11.clear();
                int size7 = arrayList12.size();
                while (i6 < size7) {
                    Object obj8 = arrayList12.get(i6);
                    i6++;
                    ((Runnable) obj8).run();
                }
                break;
            case 7:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((ca5) obj3).a((tL_error3 == null && mob.d(psb.b, (TLEnumObject) obj)) ? null : uc5.z(tL_error3, "closeSession"));
                break;
            case 8:
                uc5 uc5Var = (uc5) obj3;
                emd emdVar = (emd) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                c cVar = uc5Var.b;
                ArrayList arrayList13 = uc5Var.d;
                uc5Var.e = -1;
                if (tL_error4 != null || emdVar == null) {
                    uc5.z(tL_error4, "getSessions");
                    cVar.Z();
                    break;
                } else {
                    arrayList13.clear();
                    ArrayList<lvc> arrayList14 = emdVar.sessions;
                    if (arrayList14 != null) {
                        arrayList13.addAll(arrayList14);
                    }
                    cVar.Z();
                    break;
                }
            case 9:
                ((md5) obj3).i0((ArrayList) obj, (f8f) obj2);
                break;
            case 10:
                ((ArrayList) obj).add(v6f.j(-1, ((nk5) obj3).S1));
                break;
            case 11:
                ml5 ml5Var = (ml5) obj3;
                ArrayList arrayList15 = (ArrayList) obj;
                ArrayList arrayList16 = new ArrayList(0);
                ml5Var.c = arrayList16;
                arrayList16.addAll(tl5.a(ml5Var.a).f);
                if (!ml5Var.c.isEmpty()) {
                    for (int i22 = 0; i22 < ml5Var.c.size(); i22++) {
                        String str6 = (String) ml5Var.c.get(i22);
                        if (str6.startsWith("#") || str6.startsWith("$")) {
                            arrayList15.add(v6f.c(i22 + 1, str6.startsWith("$") ? R.drawable.menu_cashtag : R.drawable.menu_hashtag, str6.substring(1)));
                        }
                    }
                    arrayList15.add(v6f.c(0, R.drawable.msg_clear_recent, fj6.M0(2131752012, null)));
                    break;
                }
                break;
            case 12:
                ul5 ul5Var = (ul5) obj3;
                ArrayList arrayList17 = (ArrayList) obj;
                ArrayList arrayList18 = ul5Var.U;
                boolean z3 = ul5Var.V && (kfbVar = ul5Var.W) != null && kfbVar.i.size() > 0;
                if (z3) {
                    kfb kfbVar2 = ul5Var.W;
                    int i23 = ok7.b;
                    v6f M6 = v6f.M(ok7.class);
                    M6.H = kfbVar2;
                    arrayList17.add(M6);
                }
                ul5Var.X = z3;
                while (i5 < arrayList18.size()) {
                    int i24 = i5 + 1;
                    dc7 dc7Var = (dc7) arrayList18.get(i5);
                    v6f v6fVar = new v6f(33);
                    v6fVar.d = i24;
                    v6fVar.H = dc7Var;
                    arrayList17.add(v6fVar);
                    i5 = i24;
                }
                if (ul5Var.Y || !ul5Var.b0) {
                    arrayList17.add(v6f.q(-2, 1));
                    arrayList17.add(v6f.q(-3, 1));
                    arrayList17.add(v6f.q(-4, 1));
                }
                if (!ul5Var.X && z3) {
                    nm.h3(new s45(ul5Var, (byte) 21));
                    break;
                }
                break;
            case 13:
                d16 d16Var = (d16) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Bitmap bitmap2 = (Bitmap) obj2;
                h16 h16Var = d16Var.O;
                h16Var.f.setAlpha(1.0f);
                if (h16Var.u) {
                    d16Var.d = bitmap;
                }
                z65 z65Var = h16Var.n;
                if (z65Var != null) {
                    z65Var.b(bitmap2);
                    vm0.d(h16Var.n, d16Var);
                    ViewGroup viewGroup = h16Var.H;
                    if (viewGroup != null) {
                        viewGroup.invalidate();
                        break;
                    }
                }
                break;
            case 14:
                dd6 dd6Var = (dd6) obj3;
                z7d z7dVar = (z7d) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                dd6Var.c();
                if (z7dVar instanceof a8d) {
                    a8d a8dVar = (a8d) z7dVar;
                    mk7.w1(dd6Var.b).o4(a8dVar.users, false);
                    e T = LaunchActivity.T();
                    if (T != null && !a8dVar.tones.isEmpty()) {
                        new e0(T.getContext(), a8dVar.tones.get(0), T.getResourceProvider()).show();
                        break;
                    }
                } else if (tL_error5 != null) {
                    if ("AICOMPOSE_TONE_SLUG_INVALID".equalsIgnoreCase(tL_error5.text)) {
                        eu2.v(null, 2131754971, dd6.d(), R.raw.error, 36);
                        break;
                    } else {
                        dd6.d().g0(tL_error5, false);
                        break;
                    }
                }
                break;
            case 15:
                kk6 kk6Var = (kk6) obj3;
                ArrayList arrayList19 = (ArrayList) obj;
                String M04 = fj6.M0(2131752641, null);
                String M05 = fj6.M0(2131752635, null);
                v6f v6fVar2 = new v6f(2);
                v6fVar2.m = M04;
                v6fVar2.p = M05;
                v6fVar2.k = R.raw.biz_map;
                arrayList19.add(v6fVar2);
                arrayList19.add(v6f.k(kk6Var.d));
                arrayList19.add(v6f.E(null));
                v6f i25 = v6f.i(1, fj6.M0(2131752634, null));
                i25.N(kk6Var.x != null);
                arrayList19.add(i25);
                if (kk6Var.x != null) {
                    arrayList19.add(v6f.k(kk6Var.f));
                }
                arrayList19.add(v6f.E(null));
                if (kk6Var.w != null && (kk6Var.x != null || !TextUtils.isEmpty(kk6Var.y))) {
                    z2 = true;
                }
                kk6Var.J = z2;
                if (z2) {
                    v6f e2 = v6f.e(2, fj6.M0(2131752639, null));
                    e2.s = true;
                    arrayList19.add(e2);
                    arrayList19.add(v6f.E(null));
                }
                kk6Var.h0(true);
                break;
            case 16:
                xn6 xn6Var = (xn6) obj3;
                c8d c8dVar = (c8d) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                kp6 kp6Var = xn6Var.U;
                xn6Var.N = false;
                if (c8dVar instanceof d8d) {
                    xn6Var.n();
                    kp6Var.b2(false, true);
                    xn6Var.postDelayed(new dn6(xn6Var, c8dVar, true ? (byte) 1 : (byte) 0), 150L);
                    break;
                } else {
                    kp6Var.O1(false, true);
                    if (tL_error6.text.contains("PHONE_NUMBER_INVALID")) {
                        kp6Var.P1(fj6.M0(2131745599, null), fj6.M0(2131748821, "InvalidPhoneNumber"));
                        break;
                    } else if (!tL_error6.text.contains("PHONE_CODE_EMPTY") && !tL_error6.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error6.text.contains("PHONE_CODE_EXPIRED")) {
                            xn6Var.c(true);
                            kp6Var.a2(0, true, null, true);
                            kp6Var.P1(fj6.M0(2131745599, null), fj6.M0(2131751944, "CodeExpired"));
                            break;
                        } else if (tL_error6.text.contains("FIRSTNAME_INVALID")) {
                            kp6Var.P1(fj6.M0(2131745599, null), fj6.M0(2131748824, "InvalidFirstName"));
                            break;
                        } else if (tL_error6.text.contains("LASTNAME_INVALID")) {
                            kp6Var.P1(fj6.M0(2131745599, null), fj6.M0(2131748822, "InvalidLastName"));
                            break;
                        } else {
                            kp6Var.P1(fj6.M0(2131745599, null), tL_error6.text);
                            break;
                        }
                    } else {
                        kp6Var.P1(fj6.M0(2131745599, null), fj6.M0(2131748825, "InvalidCode"));
                        break;
                    }
                }
                break;
            case 17:
                zz6 zz6Var = (zz6) obj3;
                jad jadVar = (jad) obj;
                if (jadVar instanceof kad) {
                    kad kadVar = (kad) jadVar;
                    zz6Var.getMessagesController().o4(kadVar.users, false);
                    zz6Var.getMessagesController().h4(kadVar.chats, false);
                    int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    for (int i26 = 0; i26 < kadVar.categories.size(); i26++) {
                        ovc ovcVar = kadVar.categories.get(i26);
                        nvc nvcVar = ovcVar.category;
                        if (nvcVar == nvc.c) {
                            zz6Var.n1 = ovcVar.peers;
                            zz6Var.getUserConfig().I = currentTimeMillis;
                        } else if (nvcVar == nvc.a) {
                            zz6Var.p1 = ovcVar.peers;
                            zz6Var.getUserConfig().K = currentTimeMillis;
                        } else {
                            nvc nvcVar2 = nvc.b;
                            ArrayList<mvc> arrayList20 = ovcVar.peers;
                            if (nvcVar == nvcVar2) {
                                zz6Var.o1 = arrayList20;
                                zz6Var.getUserConfig().J = currentTimeMillis;
                            } else {
                                zz6Var.m1 = arrayList20;
                                long e3 = zz6Var.getUserConfig().e();
                                int i27 = 0;
                                while (true) {
                                    if (i27 < zz6Var.m1.size()) {
                                        if (((mvc) zz6Var.m1.get(i27)).peer.user_id == e3) {
                                            zz6Var.m1.remove(i27);
                                        } else {
                                            i27++;
                                        }
                                    }
                                }
                                zz6Var.getUserConfig().H = (int) (System.currentTimeMillis() / 1000);
                            }
                        }
                    }
                    zz6Var.getUserConfig().u(false);
                    zz6Var.p();
                    zz6Var.getNotificationCenter().k(84, new Object[0]);
                    zz6Var.getNotificationCenter().k(85, new Object[0]);
                    zz6Var.getNotificationCenter().k(86, new Object[0]);
                    zz6Var.getNotificationCenter().k(87, new Object[0]);
                    zz6Var.getMessagesStorage().a.b(new dn6((Object) zz6Var, (Object) kadVar, (byte) 22));
                    break;
                } else if (jadVar instanceof lad) {
                    zz6Var.getUserConfig().Z = false;
                    zz6Var.getUserConfig().s = (int) (System.currentTimeMillis() / 1000);
                    zz6Var.getUserConfig().u(false);
                    zz6Var.I();
                    break;
                }
                break;
            case 18:
                i78 i78Var = (i78) obj3;
                i78Var.D0 = ((Integer) obj).intValue();
                i78Var.E0 = ((Integer) obj2).intValue();
                nm.i3(new yv6(i78Var, (byte) 10), 60L);
                break;
            case 19:
                pv2 pv2Var = (pv2) obj3;
                ifd ifdVar = (ifd) obj;
                if (((TLRPC.TL_error) obj2) == null && ifdVar != null && (arrayList = ifdVar.messages) != null && !arrayList.isEmpty()) {
                    i4 = ifdVar.messages.get(0).id;
                }
                nm.h3(new gi7(pv2Var, i4, (byte) 1));
                break;
            case 20:
                ip2 ip2Var = (ip2) obj3;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                if (tL_error7 != null) {
                    ip2Var.a(null, tL_error7);
                    break;
                } else {
                    ip2Var.a(new TLEnumObject(psb.b), null);
                    break;
                }
            case 21:
                u81 u81Var = (u81) obj3;
                o7d o7dVar = (o7d) obj;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj2;
                if (o7dVar instanceof p7d) {
                    p7d p7dVar = (p7d) o7dVar;
                    u81Var.a(Boolean.FALSE, p7dVar, Long.valueOf(p7dVar.hash), Boolean.TRUE);
                    break;
                } else if (o7dVar instanceof q7d) {
                    Object obj9 = Boolean.TRUE;
                    u81Var.a(obj9, null, 0L, obj9);
                    break;
                } else {
                    ug4.d("getting web settings error ".concat(tL_error8 != null ? tL_error8.code + " " + tL_error8.text : ""));
                    Object obj10 = Boolean.FALSE;
                    if (tL_error8 != null && ((i3 = tL_error8.code) == -2000 || i3 == -2001)) {
                        z = false;
                    }
                    u81Var.a(obj10, null, 0L, Boolean.valueOf(z));
                    break;
                }
            case 22:
                ((ArrayList) obj).add(v6f.k(((kt7) obj3).S1));
                break;
            case 23:
                final dv7 dv7Var = (dv7) obj3;
                final long longValue = ((Long) obj).longValue();
                h16 K = h16.K(dv7Var, (View) obj2);
                K.Z(yle.Z(nm.M(16.0f), dv7Var.getThemedColor(yle.X5)));
                K.s = (short) 51;
                K.Y(5);
                K.b(R.drawable.msg_message, fj6.M0(2131747812, null), new Runnable() { // from class: av7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        long j3 = longValue;
                        dv7 dv7Var2 = dv7Var;
                        switch (b4) {
                            case 0:
                                dv7Var2.q0(j3);
                                break;
                            default:
                                dv7Var2.o0(j3);
                                break;
                        }
                    }
                }, false);
                String M06 = fj6.M0(2131747343, null);
                final byte b4 = true ? (byte) 1 : (byte) 0;
                K.b(R.drawable.msg_viewintopic, M06, new Runnable() { // from class: av7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b4;
                        long j3 = longValue;
                        dv7 dv7Var2 = dv7Var;
                        switch (b42) {
                            case 0:
                                dv7Var2.q0(j3);
                                break;
                            default:
                                dv7Var2.o0(j3);
                                break;
                        }
                    }
                }, false);
                K.c0();
                break;
            case 24:
                u28 u28Var = (u28) obj3;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                TextView textView = u28Var.Z1;
                u28Var.d2 = null;
                if (wallettransaction2 != null) {
                    long j3 = wallettransaction2.fee;
                    if (j3 > 0) {
                        u28Var.e2 = j3;
                        textView.setText(fj6.a0(null, null, 2131749480, v38.n(j3)));
                        if (!u28Var.j2) {
                            u28Var.j2 = false;
                            nm.r(u28Var.k2);
                            u28Var.b2.setLoading(false);
                            u28Var.W0();
                            break;
                        }
                    }
                }
                textView.setVisibility(8);
                if (!u28Var.j2) {
                }
                break;
            case 25:
                ((h48) obj3).j0((ArrayList) obj);
                break;
            case 26:
                j48 j48Var = (j48) obj3;
                ArrayList arrayList21 = (ArrayList) obj;
                ArrayList arrayList22 = j48Var.b;
                String M07 = fj6.M0(2131752695, null);
                v6f v6fVar3 = new v6f(9);
                v6fVar3.d = -1;
                v6fVar3.m = M07;
                v6fVar3.N(j48Var.r);
                arrayList21.add(v6fVar3);
                arrayList21.add(v6f.E(null));
                if (j48Var.r) {
                    for (int i28 = 0; i28 < arrayList22.size(); i28++) {
                        if (i28 > 0) {
                            arrayList21.add(v6f.E(null));
                        }
                        g48 g48Var = (g48) arrayList22.get(i28);
                        if (!j48Var.h0()) {
                            int i29 = i28 * 3;
                            arrayList21.add(v6f.f(fj6.M0(2131752694, null), g48.a(g48Var.a), i29));
                            arrayList21.add(v6f.f(fj6.M0(2131752700, null), g48.a(g48Var.b), i29 + 1));
                            v6f e4 = v6f.e(i29 + 2, fj6.M0(2131745852, null));
                            e4.s = true;
                            arrayList21.add(e4);
                        }
                    }
                    if (j48Var.i0()) {
                        arrayList21.add(v6f.E(null));
                        v6f c3 = v6f.c(-2, R.drawable.menu_premium_clock_add, fj6.M0(2131752701, null));
                        c3.r = true;
                        arrayList21.add(c3);
                    }
                    arrayList21.add(v6f.E(fj6.M0(2131752696, null)));
                    break;
                }
                break;
            case 27:
                q78 q78Var = (q78) obj3;
                q78Var.U(q78Var.a0((TLRPC.MessageMedia) obj, (mdc) obj2));
                break;
            case 28:
                ((qlb) obj3).Q(((Float) obj2).floatValue(), (Bitmap) obj);
                break;
            default:
                ns8 ns8Var = (ns8) obj3;
                z65 z65Var2 = ns8Var.J;
                Bitmap bitmap3 = (Bitmap) obj2;
                ns8Var.s = (Bitmap) obj;
                Paint paint = new Paint(1);
                ns8Var.x = paint;
                Bitmap bitmap4 = ns8Var.s;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap4, tileMode, tileMode);
                ns8Var.w = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                nm.i(colorMatrix, yle.I.o() ? 0.05f : 0.25f);
                nm.h(colorMatrix, yle.I.o() ? -0.02f : -0.04f);
                ns8Var.x.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                ns8Var.y = new Matrix();
                z65Var2.b(bitmap3);
                vm0.d(z65Var2, ns8Var.c);
                ns8Var.K.d();
                break;
        }
    }

    public /* synthetic */ jz4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
