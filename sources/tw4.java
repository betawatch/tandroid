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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class tw4 implements rjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tw4(c cVar, f2g f2gVar) {
        this.a = (byte) 5;
        this.b = f2gVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0192  */
    @Override // rjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        yjf yjfVar;
        i15 i15Var;
        int i;
        float f;
        String str;
        int i2;
        float f2;
        String str2;
        r7g r7gVar;
        s8d b2;
        xxc xxcVar;
        g8b g8bVar;
        ArrayList<fac> arrayList;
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
                vw4 vw4Var = (vw4) obj3;
                if (obj != null && vw4Var.n1 == null && (obj instanceof ds6) && (yjfVar = vw4Var.o1) != null) {
                    yjfVar.a((ds6) obj);
                    break;
                }
                break;
            case 1:
                ry4 ry4Var = (ry4) obj3;
                vqd vqdVar = (vqd) obj;
                jxb jxbVar = (jxb) obj2;
                if (vqdVar != null && jxbVar == null && (vqdVar instanceof wqd)) {
                    wqd wqdVar = (wqd) vqdVar;
                    ry4Var.getMessagesController().o4(wqdVar.users, false);
                    ry4Var.getMessagesController().h4(wqdVar.chats, false);
                    ArrayList<gwc> arrayList2 = wqdVar.auctions;
                    int size = arrayList2.size();
                    int i7 = 0;
                    while (i7 < size) {
                        gwc gwcVar = arrayList2.get(i7);
                        i7++;
                        gwc gwcVar2 = gwcVar;
                        ry4Var.a(gwcVar2.gift, gwcVar2.state, gwcVar2.user_state);
                    }
                    break;
                }
                break;
            case 2:
                i15 i15Var2 = (i15) obj3;
                ArrayList arrayList3 = (ArrayList) obj;
                ((kgf) obj2).J = true;
                if (i15Var2.i2) {
                    float f3 = 8.0f;
                    arrayList3.add(aff.F(pm.M(8.0f) + a.getCurrentActionBarHeight()));
                    if (TextUtils.isEmpty(i15Var2.j2)) {
                        i15Var = i15Var2;
                        t8d c2 = gg7.w1(i15Var.a).c2(zhf.h(i15Var.a).e());
                        if (c2 == null) {
                            gg7.w1(i15Var.a).i3(zhf.h(i15Var.a).f(), 0, true, null);
                        }
                        if (i15Var.U1 != null) {
                            int size2 = arrayList3.size();
                            if (i15Var.U1.a) {
                                in2 in2Var = i15Var.V1;
                                if (in2Var == null) {
                                    in2Var = i15Var.W0(R.drawable.filled_gift_send, ave.u0(ave.xi, i15Var.K0));
                                    i15Var.V1 = in2Var;
                                }
                                String M0 = rf6.M0(2131749985, null);
                                int i8 = g15.b;
                                aff M = aff.M(g15.class);
                                M.d = -97;
                                M.l = in2Var;
                                M.m = M0;
                                M.n = null;
                                arrayList3.add(M);
                            }
                            p39 p39Var = i15Var.U1;
                            if (p39Var.b) {
                                int i9 = p39Var.c;
                                CharSequence G = i9 > 0 ? rf6.G(i9, "Gift2ExportTONUnlocksIn", new Object[0]) : null;
                                if (gg7.w1(i15Var.a).r4.D0.f) {
                                    if (i15Var.W1 == null) {
                                        i15Var.W1 = i15Var.W0(R.drawable.filled_wallet_move, ave.u0(ave.xi, i15Var.K0));
                                    }
                                    String A = c.F(i15Var.a).A();
                                    if (G == null && A != null && A.length() >= 20) {
                                        G = i15.X0(ave.u0(ave.l5, i15Var.K0), A);
                                    }
                                    in2 in2Var2 = i15Var.W1;
                                    String M02 = rf6.M0(2131749982, null);
                                    int i10 = g15.b;
                                    aff M2 = aff.M(g15.class);
                                    M2.d = -98;
                                    M2.l = in2Var2;
                                    M2.m = M02;
                                    M2.n = G;
                                    arrayList3.add(M2);
                                } else {
                                    in2 in2Var3 = i15Var.X1;
                                    if (in2Var3 == null) {
                                        in2Var3 = i15Var.W0(R.drawable.fragment, -16777216);
                                        i15Var.X1 = in2Var3;
                                    }
                                    String M03 = rf6.M0(2131749856, null);
                                    int i11 = g15.b;
                                    aff M3 = aff.M(g15.class);
                                    M3.d = -99;
                                    M3.l = in2Var3;
                                    M3.m = M03;
                                    M3.n = G;
                                    arrayList3.add(M3);
                                }
                            }
                            i = pm.M(56.0f) * (arrayList3.size() - size2);
                        } else {
                            i = 0;
                        }
                        if (!i15Var.R1 && i15Var.T1 == null && i15Var.U1 == null && c2 != null && c2.birthday == null) {
                            aff c = aff.c(1, R.drawable.menu_birthday, rf6.M0(2131749235, null));
                            c.r = true;
                            arrayList3.add(c);
                            i += pm.M(50.0f);
                        }
                        int i12 = i;
                        if (i15Var.S1 != null) {
                            i12 = i12 + i15Var.V0(arrayList3, 2, rf6.M0(2131753665, null), (ArrayList) i15Var.S1.c, null) + i15Var.V0(arrayList3, 3, rf6.M0(2131753658, null), (ArrayList) i15Var.S1.b, null) + i15Var.V0(arrayList3, 4, rf6.M0(2131753659, null), (ArrayList) i15Var.S1.d, null);
                        }
                        s8d f4 = zhf.h(i15Var.a).f();
                        if (!i15Var.R1 && i15Var.T1 == null && i15Var.U1 == null && f4 != null) {
                            ArrayList arrayList4 = new ArrayList(1);
                            arrayList4.add(f4);
                            i12 += i15Var.V0(arrayList3, 5, rf6.M0(2131749977, null), arrayList4, rf6.M0(2131749978, null));
                        }
                        gg7 w1 = gg7.w1(i15Var.a);
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = i15Var.d2;
                        int size3 = arrayList6.size();
                        int i13 = 0;
                        while (i13 < size3) {
                            Object obj4 = arrayList6.get(i13);
                            i13++;
                            s8d b22 = w1.b2(Long.valueOf(((v1d) obj4).peer.user_id));
                            if (b22 != null && !b22.self && !iif.z(b22)) {
                                long j = b22.id;
                                r7g r7gVar2 = i15Var.S1;
                                if (r7gVar2 == null || !r7gVar2.j(j)) {
                                    arrayList5.add(b22);
                                }
                            }
                        }
                        if (!i15Var.Y1.isEmpty()) {
                            HashSet hashSet = new HashSet();
                            int size4 = arrayList5.size();
                            int i14 = 0;
                            while (i14 < size4) {
                                Object obj5 = arrayList5.get(i14);
                                i14++;
                                hashSet.add(Long.valueOf(((s8d) obj5).id));
                            }
                            ArrayList arrayList7 = i15Var.a2;
                            int size5 = arrayList7.size();
                            int i15 = 0;
                            while (i15 < size5) {
                                Object obj6 = arrayList7.get(i15);
                                i15++;
                                hashSet.add(Long.valueOf(((jub) obj6).user_id));
                            }
                            ArrayList arrayList8 = new ArrayList();
                            for (s8d s8dVar : i15Var.Y1.values()) {
                                if (!hashSet.contains(Long.valueOf(s8dVar.id))) {
                                    arrayList8.add(s8dVar);
                                }
                            }
                            i12 += i15Var.V0(arrayList3, 7, null, arrayList8, null);
                        }
                        int V0 = i12 + i15Var.V0(arrayList3, 6, rf6.M0(2131749361, null), arrayList5, null);
                        long e = zhf.h(i15Var.a).e();
                        int i16 = 0;
                        while (i16 < i15Var.c2.size()) {
                            String str3 = (String) i15Var.c2.get(i16);
                            ArrayList arrayList9 = (ArrayList) i15Var.b2.get(str3);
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
                                    jub jubVar = (jub) obj7;
                                    float f5 = f3;
                                    String str4 = r8;
                                    long j2 = jubVar.user_id;
                                    if (j2 != e && (((r7gVar = i15Var.S1) == null || !r7gVar.j(j2)) && (b2 = w1.b2(Long.valueOf(jubVar.user_id))) != null)) {
                                        arrayList5.add(b2);
                                    }
                                    f3 = f5;
                                    r8 = str4;
                                }
                                f2 = f3;
                                str2 = r8;
                                V0 += i15Var.V0(arrayList3, i16 + 8, str3.toUpperCase(), arrayList5, null);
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
                        if (i15Var2.e2.isEmpty() && i15Var2.f2.isEmpty()) {
                            if (i15Var2.k2 >= 0) {
                                int f1 = i15.f1(null, arrayList3);
                                for (int i18 = 0; i18 < 3; i18++) {
                                    arrayList3.add(aff.q(i18, 6));
                                }
                                i2 = pm.M(168.0f) + f1;
                            } else {
                                arrayList3.add(a22.i(rf6.M0(2131745336, null), rf6.M0(2131747703, null)));
                                i2 = pm.M(200.0f);
                            }
                            i15Var = i15Var2;
                        } else {
                            i15Var = i15Var2;
                            int V02 = i15Var.V0(arrayList3, 1, null, i15Var2.e2, null);
                            boolean isEmpty = i15Var.e2.isEmpty();
                            ArrayList arrayList10 = i15Var.f2;
                            int i19 = 0;
                            for (int i20 = 0; i20 < arrayList10.size(); i20++) {
                                if (i20 == 0 && isEmpty) {
                                    i19 += i15.f1(null, arrayList3);
                                }
                                iqb iqbVar = (iqb) arrayList10.get(i20);
                                int i21 = e15.b;
                                aff M4 = aff.M(e15.class);
                                M4.d = 1;
                                M4.y = -iqbVar.id;
                                M4.H = iqbVar;
                                arrayList3.add(M4);
                                i19 += pm.M(56.0f);
                            }
                            i2 = V02 + i19;
                        }
                        f = 8.0f;
                        str = null;
                    }
                    arrayList3.add(aff.E(str));
                    int M5 = pm.M(12.0f) + i2;
                    int measuredHeight = i15Var.m1.getMeasuredHeight();
                    if (measuredHeight <= 0) {
                        measuredHeight = pm.q.y;
                    }
                    arrayList3.add(aff.F(Math.max(0, pm.M(2.0f) + (((measuredHeight - pm.m) - (pm.M(f) + a.getCurrentActionBarHeight())) - M5))));
                    break;
                }
                break;
            case 3:
                ((d25) obj3).U0((ArrayList) obj, (kgf) obj2);
                break;
            case 4:
                eyc eycVar = (eyc) obj;
                ((vy7) obj3).a(Long.valueOf(Math.max(0L, (eycVar == null || (xxcVar = eycVar.available_balance) == null || !eycVar.withdrawal_enabled) ? 0L : xxcVar.amount)), (jxb) obj2);
                break;
            case 5:
                f2g f2gVar = (f2g) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str5 = (String) obj2;
                if (wallettransaction == null) {
                    c.o("emulate disable backup, no transaction: ".concat(str5 != null ? str5 : "NULL_ERROR"));
                    if (str5 == null) {
                        str5 = "NULL_ERROR";
                    }
                    f2gVar.a(null, str5);
                    break;
                } else {
                    f2gVar.a(Long.valueOf(wallettransaction.fee), null);
                    break;
                }
            case 6:
                h85 h85Var = (h85) obj3;
                avd avdVar = (avd) obj;
                jxb jxbVar2 = (jxb) obj2;
                ArrayList arrayList11 = h85Var.v;
                h85Var.e = -1;
                h85Var.d = avdVar == null ? SystemClock.elapsedRealtime() : 0L;
                if (avdVar != null) {
                    h85Var.p(avdVar);
                } else if (jxbVar2 != null) {
                    qe4.d("wallet staking: getStakingInfo " + jxbVar2.text);
                    if ("WALLET_STAKING_DISABLED".equals(jxbVar2.text) || "WALLET_CREATING".equals(jxbVar2.text) || "WALLET_UNAVAILABLE".equals(jxbVar2.text)) {
                        h85Var.p(null);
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
                jxb jxbVar3 = (jxb) obj2;
                ((i75) obj3).a((jxbVar3 == null && loa.d(flb.b, (TLEnumObject) obj)) ? null : aa5.z(jxbVar3, "closeSession"));
                break;
            case 8:
                aa5 aa5Var = (aa5) obj3;
                gvd gvdVar = (gvd) obj;
                jxb jxbVar4 = (jxb) obj2;
                c cVar = aa5Var.b;
                ArrayList arrayList13 = aa5Var.d;
                aa5Var.e = -1;
                if (jxbVar4 != null || gvdVar == null) {
                    aa5.z(jxbVar4, "getSessions");
                    cVar.Z();
                    break;
                } else {
                    arrayList13.clear();
                    ArrayList<u1d> arrayList14 = gvdVar.sessions;
                    if (arrayList14 != null) {
                        arrayList13.addAll(arrayList14);
                    }
                    cVar.Z();
                    break;
                }
            case 9:
                ((sa5) obj3).f0((ArrayList) obj, (kgf) obj2);
                break;
            case 10:
                ((ArrayList) obj).add(aff.j(-1, ((lh5) obj3).S1));
                break;
            case 11:
                ji5 ji5Var = (ji5) obj3;
                ArrayList arrayList15 = (ArrayList) obj;
                ArrayList arrayList16 = new ArrayList(0);
                ji5Var.c = arrayList16;
                arrayList16.addAll(qi5.a(ji5Var.a).f);
                if (!ji5Var.c.isEmpty()) {
                    for (int i22 = 0; i22 < ji5Var.c.size(); i22++) {
                        String str6 = (String) ji5Var.c.get(i22);
                        if (str6.startsWith("#") || str6.startsWith("$")) {
                            arrayList15.add(aff.c(i22 + 1, str6.startsWith("$") ? R.drawable.menu_cashtag : R.drawable.menu_hashtag, str6.substring(1)));
                        }
                    }
                    arrayList15.add(aff.c(0, R.drawable.msg_clear_recent, rf6.M0(2131752012, null)));
                    break;
                }
                break;
            case 12:
                c1a c1aVar = (c1a) obj3;
                ArrayList arrayList17 = (ArrayList) obj;
                ArrayList arrayList18 = c1aVar.U;
                boolean z3 = c1aVar.V && (g8bVar = c1aVar.W) != null && g8bVar.i.size() > 0;
                if (z3) {
                    g8b g8bVar2 = c1aVar.W;
                    int i23 = ig7.b;
                    aff M6 = aff.M(ig7.class);
                    M6.H = g8bVar2;
                    arrayList17.add(M6);
                }
                c1aVar.X = z3;
                while (i5 < arrayList18.size()) {
                    int i24 = i5 + 1;
                    z77 z77Var = (z77) arrayList18.get(i5);
                    aff affVar = new aff(33);
                    affVar.d = i24;
                    affVar.H = z77Var;
                    arrayList17.add(affVar);
                    i5 = i24;
                }
                if (c1aVar.Y || !c1aVar.b0) {
                    arrayList17.add(aff.q(-2, 1));
                    arrayList17.add(aff.q(-3, 1));
                    arrayList17.add(aff.q(-4, 1));
                }
                if (!c1aVar.X && z3) {
                    pm.h3(new u65(c1aVar, (byte) 18));
                    break;
                }
                break;
            case 13:
                sx5 sx5Var = (sx5) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Bitmap bitmap2 = (Bitmap) obj2;
                wx5 wx5Var = sx5Var.O;
                wx5Var.f.setAlpha(1.0f);
                if (wx5Var.u) {
                    sx5Var.d = bitmap;
                }
                f45 f45Var = wx5Var.n;
                if (f45Var != null) {
                    f45Var.b(bitmap2);
                    pm0.d(wx5Var.n, sx5Var);
                    ViewGroup viewGroup = wx5Var.H;
                    if (viewGroup != null) {
                        viewGroup.invalidate();
                        break;
                    }
                }
                break;
            case 14:
                p96 p96Var = (p96) obj3;
                bgd bgdVar = (bgd) obj;
                jxb jxbVar5 = (jxb) obj2;
                p96Var.c();
                if (bgdVar instanceof cgd) {
                    cgd cgdVar = (cgd) bgdVar;
                    gg7.w1(p96Var.b).o4(cgdVar.users, false);
                    e T = LaunchActivity.T();
                    if (T != null && !cgdVar.tones.isEmpty()) {
                        new e0(T.getContext(), cgdVar.tones.get(0), T.getResourceProvider()).show();
                        break;
                    }
                } else if (jxbVar5 != null) {
                    if ("AICOMPOSE_TONE_SLUG_INVALID".equalsIgnoreCase(jxbVar5.text)) {
                        os2.v(null, 2131754971, p96.d(), R.raw.error, 36);
                        break;
                    } else {
                        p96.d().f0(jxbVar5, false);
                        break;
                    }
                }
                break;
            case 15:
                ug6 ug6Var = (ug6) obj3;
                ArrayList arrayList19 = (ArrayList) obj;
                String M04 = rf6.M0(2131752641, null);
                String M05 = rf6.M0(2131752635, null);
                aff affVar2 = new aff(2);
                affVar2.m = M04;
                affVar2.p = M05;
                affVar2.k = R.raw.biz_map;
                arrayList19.add(affVar2);
                arrayList19.add(aff.k(ug6Var.d));
                arrayList19.add(aff.E(null));
                aff i25 = aff.i(1, rf6.M0(2131752634, null));
                i25.N(ug6Var.x != null);
                arrayList19.add(i25);
                if (ug6Var.x != null) {
                    arrayList19.add(aff.k(ug6Var.f));
                }
                arrayList19.add(aff.E(null));
                if (ug6Var.w != null && (ug6Var.x != null || !TextUtils.isEmpty(ug6Var.y))) {
                    z2 = true;
                }
                ug6Var.J = z2;
                if (z2) {
                    aff e2 = aff.e(2, rf6.M0(2131752639, null));
                    e2.s = true;
                    arrayList19.add(e2);
                    arrayList19.add(aff.E(null));
                }
                ug6Var.e0(true);
                break;
            case 16:
                gk6 gk6Var = (gk6) obj3;
                egd egdVar = (egd) obj;
                jxb jxbVar6 = (jxb) obj2;
                tl6 tl6Var = gk6Var.U;
                gk6Var.N = false;
                if (egdVar instanceof fgd) {
                    gk6Var.n();
                    tl6Var.b2(false, true);
                    gk6Var.postDelayed(new mj6(gk6Var, egdVar, true ? (byte) 1 : (byte) 0), 150L);
                    break;
                } else {
                    tl6Var.O1(false, true);
                    if (jxbVar6.text.contains("PHONE_NUMBER_INVALID")) {
                        tl6Var.P1(rf6.M0(2131745599, null), rf6.M0(2131748821, "InvalidPhoneNumber"));
                        break;
                    } else if (!jxbVar6.text.contains("PHONE_CODE_EMPTY") && !jxbVar6.text.contains("PHONE_CODE_INVALID")) {
                        if (jxbVar6.text.contains("PHONE_CODE_EXPIRED")) {
                            gk6Var.c(true);
                            tl6Var.a2(0, true, null, true);
                            tl6Var.P1(rf6.M0(2131745599, null), rf6.M0(2131751944, "CodeExpired"));
                            break;
                        } else if (jxbVar6.text.contains("FIRSTNAME_INVALID")) {
                            tl6Var.P1(rf6.M0(2131745599, null), rf6.M0(2131748824, "InvalidFirstName"));
                            break;
                        } else if (jxbVar6.text.contains("LASTNAME_INVALID")) {
                            tl6Var.P1(rf6.M0(2131745599, null), rf6.M0(2131748822, "InvalidLastName"));
                            break;
                        } else {
                            tl6Var.P1(rf6.M0(2131745599, null), jxbVar6.text);
                            break;
                        }
                    } else {
                        tl6Var.P1(rf6.M0(2131745599, null), rf6.M0(2131748825, "InvalidCode"));
                        break;
                    }
                }
                break;
            case 17:
                cw6 cw6Var = (cw6) obj3;
                lid lidVar = (lid) obj;
                if (lidVar instanceof nid) {
                    nid nidVar = (nid) lidVar;
                    cw6Var.getMessagesController().o4(nidVar.users, false);
                    cw6Var.getMessagesController().h4(nidVar.chats, false);
                    int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    for (int i26 = 0; i26 < nidVar.categories.size(); i26++) {
                        x1d x1dVar = nidVar.categories.get(i26);
                        w1d w1dVar = x1dVar.category;
                        if (w1dVar == w1d.c) {
                            cw6Var.n1 = x1dVar.peers;
                            cw6Var.getUserConfig().I = currentTimeMillis;
                        } else if (w1dVar == w1d.a) {
                            cw6Var.p1 = x1dVar.peers;
                            cw6Var.getUserConfig().K = currentTimeMillis;
                        } else {
                            w1d w1dVar2 = w1d.b;
                            ArrayList<v1d> arrayList20 = x1dVar.peers;
                            if (w1dVar == w1dVar2) {
                                cw6Var.o1 = arrayList20;
                                cw6Var.getUserConfig().J = currentTimeMillis;
                            } else {
                                cw6Var.m1 = arrayList20;
                                long e3 = cw6Var.getUserConfig().e();
                                int i27 = 0;
                                while (true) {
                                    if (i27 < cw6Var.m1.size()) {
                                        if (((v1d) cw6Var.m1.get(i27)).peer.user_id == e3) {
                                            cw6Var.m1.remove(i27);
                                        } else {
                                            i27++;
                                        }
                                    }
                                }
                                cw6Var.getUserConfig().H = (int) (System.currentTimeMillis() / 1000);
                            }
                        }
                    }
                    cw6Var.getUserConfig().u(false);
                    cw6Var.p();
                    cw6Var.getNotificationCenter().k(84, new Object[0]);
                    cw6Var.getNotificationCenter().k(85, new Object[0]);
                    cw6Var.getNotificationCenter().k(86, new Object[0]);
                    cw6Var.getNotificationCenter().k(87, new Object[0]);
                    cw6Var.getMessagesStorage().a.b(new mj6((Object) cw6Var, (Object) nidVar, (byte) 25));
                    break;
                } else if (lidVar instanceof oid) {
                    cw6Var.getUserConfig().Z = false;
                    cw6Var.getUserConfig().s = (int) (System.currentTimeMillis() / 1000);
                    cw6Var.getUserConfig().u(false);
                    cw6Var.I();
                    break;
                }
                break;
            case 18:
                y28 y28Var = (y28) obj3;
                y28Var.D0 = ((Integer) obj).intValue();
                y28Var.E0 = ((Integer) obj2).intValue();
                pm.i3(new pt6(y28Var, (byte) 7), 60L);
                break;
            case 19:
                au2 au2Var = (au2) obj3;
                pnd pndVar = (pnd) obj;
                if (((jxb) obj2) == null && pndVar != null && (arrayList = pndVar.messages) != null && !arrayList.isEmpty()) {
                    i4 = pndVar.messages.get(0).id;
                }
                pm.h3(new xd7(au2Var, i4, (byte) 1));
                break;
            case 20:
                un2 un2Var = (un2) obj3;
                jxb jxbVar7 = (jxb) obj2;
                if (jxbVar7 != null) {
                    un2Var.a(null, jxbVar7);
                    break;
                } else {
                    un2Var.a(new TLEnumObject(flb.b), null);
                    break;
                }
            case 21:
                i81 i81Var = (i81) obj3;
                qfd qfdVar = (qfd) obj;
                jxb jxbVar8 = (jxb) obj2;
                if (qfdVar instanceof rfd) {
                    rfd rfdVar = (rfd) qfdVar;
                    i81Var.a(Boolean.FALSE, rfdVar, Long.valueOf(rfdVar.hash), Boolean.TRUE);
                    break;
                } else if (qfdVar instanceof sfd) {
                    Object obj9 = Boolean.TRUE;
                    i81Var.a(obj9, null, 0L, obj9);
                    break;
                } else {
                    qe4.d("getting web settings error ".concat(jxbVar8 != null ? jxbVar8.code + " " + jxbVar8.text : ""));
                    Object obj10 = Boolean.FALSE;
                    if (jxbVar8 != null && ((i3 = jxbVar8.code) == -2000 || i3 == -2001)) {
                        z = false;
                    }
                    i81Var.a(obj10, null, 0L, Boolean.valueOf(z));
                    break;
                }
            case 22:
                ((ArrayList) obj).add(aff.k(((ep7) obj3).S1));
                break;
            case 23:
                final wq7 wq7Var = (wq7) obj3;
                final long longValue = ((Long) obj).longValue();
                wx5 K = wx5.K(wq7Var, (View) obj2);
                K.Z(ave.Z(pm.M(16.0f), wq7Var.getThemedColor(ave.X5)));
                K.s = (short) 51;
                K.Y(5);
                K.b(R.drawable.msg_message, rf6.M0(2131747812, null), new Runnable() { // from class: tq7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        long j3 = longValue;
                        wq7 wq7Var2 = wq7Var;
                        switch (b4) {
                            case 0:
                                wq7Var2.p0(j3);
                                break;
                            default:
                                wq7Var2.n0(j3);
                                break;
                        }
                    }
                }, false);
                String M06 = rf6.M0(2131747343, null);
                final byte b4 = true ? (byte) 1 : (byte) 0;
                K.b(R.drawable.msg_viewintopic, M06, new Runnable() { // from class: tq7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b4;
                        long j3 = longValue;
                        wq7 wq7Var2 = wq7Var;
                        switch (b42) {
                            case 0:
                                wq7Var2.p0(j3);
                                break;
                            default:
                                wq7Var2.n0(j3);
                                break;
                        }
                    }
                }, false);
                K.c0();
                break;
            case 24:
                ly7 ly7Var = (ly7) obj3;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                TextView textView = ly7Var.Z1;
                ly7Var.d2 = null;
                if (wallettransaction2 != null) {
                    long j3 = wallettransaction2.fee;
                    if (j3 > 0) {
                        ly7Var.e2 = j3;
                        textView.setText(rf6.a0(null, null, 2131749480, mz7.n(j3)));
                        if (!ly7Var.j2) {
                            ly7Var.j2 = false;
                            pm.r(ly7Var.k2);
                            ly7Var.b2.setLoading(false);
                            ly7Var.W0();
                            break;
                        }
                    }
                }
                textView.setVisibility(8);
                if (!ly7Var.j2) {
                }
                break;
            case 25:
                ((xz7) obj3).i0((ArrayList) obj);
                break;
            case 26:
                zz7 zz7Var = (zz7) obj3;
                ArrayList arrayList21 = (ArrayList) obj;
                ArrayList arrayList22 = zz7Var.b;
                String M07 = rf6.M0(2131752695, null);
                aff affVar3 = new aff(9);
                affVar3.d = -1;
                affVar3.m = M07;
                affVar3.N(zz7Var.r);
                arrayList21.add(affVar3);
                arrayList21.add(aff.E(null));
                if (zz7Var.r) {
                    for (int i28 = 0; i28 < arrayList22.size(); i28++) {
                        if (i28 > 0) {
                            arrayList21.add(aff.E(null));
                        }
                        wz7 wz7Var = (wz7) arrayList22.get(i28);
                        if (!zz7Var.e0()) {
                            int i29 = i28 * 3;
                            arrayList21.add(aff.f(rf6.M0(2131752694, null), wz7.a(wz7Var.a), i29));
                            arrayList21.add(aff.f(rf6.M0(2131752700, null), wz7.a(wz7Var.b), i29 + 1));
                            aff e4 = aff.e(i29 + 2, rf6.M0(2131745852, null));
                            e4.s = true;
                            arrayList21.add(e4);
                        }
                    }
                    if (zz7Var.f0()) {
                        arrayList21.add(aff.E(null));
                        aff c3 = aff.c(-2, R.drawable.menu_premium_clock_add, rf6.M0(2131752701, null));
                        c3.r = true;
                        arrayList21.add(c3);
                    }
                    arrayList21.add(aff.E(rf6.M0(2131752696, null)));
                    break;
                }
                break;
            case 27:
                g38 g38Var = (g38) obj3;
                g38Var.U(g38Var.a0((mfc) obj, (r9c) obj2));
                break;
            case 28:
                ((meb) obj3).R(((Float) obj2).floatValue(), (Bitmap) obj);
                break;
            default:
                sn8 sn8Var = (sn8) obj3;
                f45 f45Var2 = sn8Var.J;
                Bitmap bitmap3 = (Bitmap) obj2;
                sn8Var.s = (Bitmap) obj;
                Paint paint = new Paint(1);
                sn8Var.x = paint;
                Bitmap bitmap4 = sn8Var.s;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap4, tileMode, tileMode);
                sn8Var.w = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                pm.i(colorMatrix, ave.I.o() ? 0.05f : 0.25f);
                pm.h(colorMatrix, ave.I.o() ? -0.02f : -0.04f);
                sn8Var.x.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                sn8Var.y = new Matrix();
                f45Var2.b(bitmap3);
                pm0.d(f45Var2, sn8Var.c);
                sn8Var.K.d();
                break;
        }
    }

    public /* synthetic */ tw4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
