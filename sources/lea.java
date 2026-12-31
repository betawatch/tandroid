// default package

import android.graphics.BitmapFactory;
import android.net.Uri;
import android.text.style.ClickableSpan;
import android.util.Base64;
import android.widget.TextView;
import android.widget.Toast;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class lea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ lea(zxa zxaVar, t11 t11Var, jxb jxbVar) {
        this.a = (byte) 15;
        this.b = zxaVar;
        this.d = t11Var;
        this.c = jxbVar;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:64|(3:65|66|67)|68|(6:208|209|210|211|212|(9:214|72|73|74|(6:133|134|(3:136|137|(3:161|162|(4:174|175|176|(4:81|(1:83)(2:125|(1:127))|84|(5:86|(1:88)(1:122)|89|90|(1:121)(4:(2:93|(1:98))(1:120)|(1:112)(1:104)|105|(3:107|108|109)(1:110)))(2:123|124))(1:128))))(1:189)|139|(2:151|(2:155|156))(3:145|146|147)|(0)(0))(1:76)|77|78|79|(0)(0)))(1:70)|71|72|73|74|(0)(0)|77|78|79|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(8:(6:208|209|210|211|212|(9:214|72|73|74|(6:133|134|(3:136|137|(3:161|162|(4:174|175|176|(4:81|(1:83)(2:125|(1:127))|84|(5:86|(1:88)(1:122)|89|90|(1:121)(4:(2:93|(1:98))(1:120)|(1:112)(1:104)|105|(3:107|108|109)(1:110)))(2:123|124))(1:128))))(1:189)|139|(2:151|(2:155|156))(3:145|146|147)|(0)(0))(1:76)|77|78|79|(0)(0)))(1:70)|73|74|(0)(0)|77|78|79|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0294, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0295, code lost:
    
        r6 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x029a, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x029b, code lost:
    
        r25 = r6;
        r24 = r24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x033f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0212 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02a4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0333 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:204:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02ad  */
    /* JADX WARN: Type inference failed for: r24v14 */
    /* JADX WARN: Type inference failed for: r24v18 */
    /* JADX WARN: Type inference failed for: r24v19 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        yja yjaVar;
        long G1;
        ArrayList arrayList;
        e eVar;
        byte b;
        boolean z;
        String str;
        fac facVar;
        boolean z2;
        boolean z3;
        long j;
        boolean z4;
        int i;
        Throwable th;
        InputStream inputStream;
        boolean z5;
        InputStream inputStream2;
        File file;
        boolean z6;
        int i2;
        ?? r24;
        byte[] bArr;
        byte b2;
        boolean z7;
        Exception e;
        boolean z8;
        byte b3 = 26;
        InputStream inputStream3 = null;
        boolean z9 = true;
        int i3 = 0;
        switch (this.a) {
            case 0:
                je8 je8Var = (je8) this.b;
                jxb jxbVar = (jxb) this.c;
                ykb ykbVar = (ykb) this.d;
                SessionsActivity sessionsActivity = (SessionsActivity) je8Var.b;
                if (jxbVar == null) {
                    sessionsActivity.d.remove(ykbVar);
                    sessionsActivity.e.remove(ykbVar);
                    sessionsActivity.y0();
                    st stVar = sessionsActivity.a;
                    if (stVar != null) {
                        stVar.f();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                c27 c27Var = (c27) this.b;
                String str2 = (String) this.c;
                fb1 fb1Var = (fb1) this.d;
                try {
                    byte[] decode = Base64.decode(str2.substring(17).replaceAll("\\/", "_").replaceAll("\\+", "-"), 8);
                    g0e g0eVar = new g0e();
                    g0eVar.token = decode;
                    ((SessionsActivity) c27Var.d).getConnectionsManager().sendRequest(g0eVar, new pa7(c27Var, fb1Var, (byte) 26));
                    return;
                } catch (Exception e2) {
                    qe4.e("Failed to pass qr code auth", e2);
                    pm.h3(new mea(c27Var, (byte) 1));
                    fb1Var.run();
                    return;
                }
            case 2:
                tla tlaVar = (tla) this.b;
                String str3 = (String) this.c;
                e eVar2 = (e) this.d;
                eVar2.showDialog(new v(tlaVar.getContext(), str3, str3, tlaVar.u1, (Object) eVar2, (byte) 11));
                return;
            case 3:
                tla tlaVar2 = (tla) this.b;
                e0d e0dVar = (e0d) this.c;
                wx5 wx5Var = (wx5) this.d;
                sk.P(tlaVar2.getContext(), null, tlaVar2.u1, new oja(tlaVar2, e0dVar));
                wx5Var.v();
                return;
            case 4:
                pka pkaVar = (pka) this.b;
                jxb jxbVar2 = (jxb) this.c;
                TLObject tLObject = (TLObject) this.d;
                tla tlaVar3 = pkaVar.r;
                pkaVar.n = 0;
                int b4 = pkaVar.b();
                if (jxbVar2 == null) {
                    vld vldVar = (vld) tLObject;
                    tlaVar3.k1.getMessagesController().h4(vldVar.chats, false);
                    pkaVar.h = vldVar.chats.isEmpty() || vldVar.chats.size() != 100;
                    pkaVar.d.addAll(vldVar.chats);
                } else {
                    pkaVar.h = true;
                }
                int i4 = 0;
                while (true) {
                    wka[] wkaVarArr = tlaVar3.b0;
                    if (i4 >= wkaVarArr.length) {
                        pkaVar.e = false;
                        pkaVar.f = true;
                        pkaVar.f();
                        return;
                    } else {
                        wka wkaVar = wkaVarArr[i4];
                        if (wkaVar.y == 6 && (yjaVar = wkaVar.h) != null && (pkaVar.f || b4 == 0)) {
                            tlaVar3.j(yjaVar, 0, null);
                        }
                        i4++;
                    }
                }
                break;
            case 5:
                byte b5 = 6;
                uka ukaVar = (uka) this.b;
                String str4 = (String) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                e eVar3 = ukaVar.s.k1;
                String lowerCase = str4.trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    pm.h3(new lea(ukaVar, new ArrayList(), new ArrayList(), b5));
                    return;
                }
                String S0 = rf6.D0().S0(lowerCase, true, false);
                if (lowerCase.equals(S0) || S0.length() == 0) {
                    S0 = null;
                }
                int i5 = (S0 != null ? 1 : 0) + 1;
                String[] strArr = new String[i5];
                strArr[0] = lowerCase;
                if (S0 != null) {
                    strArr[1] = S0;
                }
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                int size = arrayList2.size();
                int i6 = 0;
                while (i6 < size) {
                    TLObject tLObject2 = (TLObject) arrayList2.get(i6);
                    if (tLObject2 instanceof ksb) {
                        G1 = ((ksb) tLObject2).user_id;
                    } else {
                        if (tLObject2 instanceof TLRPC.ChannelParticipant) {
                            G1 = z77.G1(((TLRPC.ChannelParticipant) tLObject2).peer);
                        }
                        arrayList = arrayList2;
                        eVar = eVar3;
                        i6++;
                        eVar3 = eVar;
                        arrayList2 = arrayList;
                    }
                    s8d b22 = eVar3.getMessagesController().b2(Long.valueOf(G1));
                    if (b22.id != eVar3.getUserConfig().e()) {
                        String lowerCase2 = iif.r(b22).toLowerCase();
                        String S02 = rf6.D0().S0(lowerCase2, true, false);
                        if (lowerCase2.equals(S02)) {
                            S02 = null;
                        }
                        boolean z10 = false;
                        int i7 = 0;
                        while (i7 < i5) {
                            String str5 = strArr[i7];
                            arrayList = arrayList2;
                            if (lowerCase2.startsWith(str5) || dd8.t(" ", str5, lowerCase2) || (S02 != null && (S02.startsWith(str5) || dd8.t(" ", str5, S02)))) {
                                z10 = true;
                            } else {
                                String p = iif.p(b22);
                                if (p != null && p.startsWith(str5)) {
                                    z10 = 2;
                                }
                            }
                            if (z10) {
                                eVar = eVar3;
                                if (z10) {
                                    arrayList3.add(pm.s0(b22.first_name, b22.last_name, str5));
                                } else {
                                    arrayList3.add(pm.s0("@" + iif.p(b22), null, "@" + str5));
                                }
                                arrayList4.add(tLObject2);
                                i6++;
                                eVar3 = eVar;
                                arrayList2 = arrayList;
                            } else {
                                i7++;
                                arrayList2 = arrayList;
                            }
                        }
                    }
                    arrayList = arrayList2;
                    eVar = eVar3;
                    i6++;
                    eVar3 = eVar;
                    arrayList2 = arrayList;
                }
                pm.h3(new lea((Object) ukaVar, (Object) arrayList3, (Object) arrayList4, (byte) 6));
                return;
            case 6:
                int i8 = 7;
                uka ukaVar2 = (uka) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                tla tlaVar4 = ukaVar2.s;
                if (tlaVar4.M0) {
                    ukaVar2.d = arrayList5;
                    ukaVar2.r--;
                    if (!gd2.T(ukaVar2.n)) {
                        ArrayList arrayList7 = ukaVar2.e.g;
                        arrayList7.clear();
                        arrayList7.addAll(arrayList6);
                    }
                    if (ukaVar2.r == 0) {
                        int i9 = 0;
                        while (true) {
                            wka[] wkaVarArr2 = tlaVar4.b0;
                            if (i9 < wkaVarArr2.length) {
                                wka wkaVar2 = wkaVarArr2[i9];
                                int i10 = i8;
                                if (wkaVar2.y == i10) {
                                    if (ukaVar2.h == 0) {
                                        wkaVar2.r.e(false, true);
                                    } else {
                                        tlaVar4.j(wkaVar2.h, 0, null);
                                    }
                                }
                                i9++;
                                i8 = i10;
                            }
                        }
                    }
                    ukaVar2.f();
                    return;
                }
                return;
            case 7:
                byte b6 = 4;
                xka xkaVar = (xka) this.b;
                String str6 = (String) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                xkaVar.getClass();
                String lowerCase3 = str6.trim().toLowerCase();
                byte b7 = 20;
                if (lowerCase3.length() == 0) {
                    pm.h3(new s2a(xkaVar, new ArrayList(), b7));
                    return;
                }
                String S03 = rf6.D0().S0(lowerCase3, true, false);
                String str7 = (lowerCase3.equals(S03) || S03.length() == 0) ? null : S03;
                int i11 = (str7 != null ? 1 : 0) + 1;
                String[] strArr2 = new String[i11];
                strArr2[0] = lowerCase3;
                if (str7 != null) {
                    strArr2[1] = str7;
                }
                ArrayList arrayList9 = new ArrayList();
                int i12 = 0;
                while (i12 < arrayList8.size()) {
                    z77 z77Var = (z77) arrayList8.get(i12);
                    int i13 = 0;
                    while (true) {
                        if (i13 < i11) {
                            String str8 = strArr2[i13];
                            String M0 = z77Var.M0();
                            if (M0 == null || M0.length() == 0) {
                                b = b6;
                            } else if (M0.toLowerCase().contains(str8)) {
                                arrayList9.add(z77Var);
                            } else {
                                b = b6;
                                if (xkaVar.r == b) {
                                    int i14 = z77Var.D;
                                    fac facVar2 = z77Var.k;
                                    TLRPC.Document document = i14 == 0 ? z77.s1(facVar2).webpage.document : z77.s1(facVar2).document;
                                    int i15 = 0;
                                    while (true) {
                                        if (i15 < document.attributes.size()) {
                                            jvb jvbVar = document.attributes.get(i15);
                                            if (jvbVar instanceof TLRPC.TL_documentAttributeAudio) {
                                                String str9 = jvbVar.performer;
                                                boolean contains = str9 != null ? str9.toLowerCase().contains(str8) : false;
                                                z = (contains || (str = jvbVar.title) == null) ? contains : str.toLowerCase().contains(str8);
                                            } else {
                                                i15++;
                                            }
                                        } else {
                                            z = false;
                                        }
                                    }
                                    if (z) {
                                        arrayList9.add(z77Var);
                                    }
                                } else {
                                    continue;
                                }
                            }
                            i13++;
                            b6 = b;
                        }
                    }
                    b = b6;
                    i12++;
                    b6 = b;
                }
                pm.h3(new s2a(xkaVar, arrayList9, b7));
                return;
            case 8:
                ((p) this.b).a((j6c) this.c, (l6c) this.d);
                return;
            case 9:
                hoa hoaVar = (hoa) this.b;
                jxb jxbVar3 = (jxb) this.c;
                String str10 = (String) this.d;
                String h = joa.h(jxbVar3);
                if (h != null) {
                    hoaVar.S = h;
                    hoaVar.D();
                }
                if (jxbVar3 != null && "SIM_BIND_STATUS_INVALID".equals(jxbVar3.text)) {
                    hoaVar.X = null;
                }
                hoaVar.i(str10, hoaVar.U);
                return;
            case 10:
                joa joaVar = (joa) this.b;
                boolean[] zArr = (boolean[]) this.c;
                a27 a27Var = (a27) this.d;
                joaVar.getClass();
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                joaVar.g = false;
                joaVar.b();
                a27Var.run();
                return;
            case 11:
                ysa ysaVar = (ysa) this.b;
                ba6 ba6Var = (ba6) this.c;
                ClickableSpan clickableSpan = (ClickableSpan) this.d;
                z96 z96Var = ysaVar.K;
                if (z96Var == null || ysaVar.L != ba6Var) {
                    return;
                }
                z96Var.a(clickableSpan);
                ysaVar.L = null;
                ysaVar.y.e(true);
                return;
            case 12:
                ((zxa) this.b).L1((bf) this.c, (z77) this.d);
                return;
            case 13:
                zxa zxaVar = (zxa) this.b;
                Long l = (Long) this.c;
                zxaVar.d2(l.longValue(), new av6((Object) zxaVar, (Object) l, this.d, (byte) 14));
                return;
            case 14:
                zxa zxaVar2 = (zxa) this.b;
                t11 t11Var = (t11) this.c;
                nxc nxcVar = (nxc) this.d;
                t11Var.c(false);
                nxcVar.flags &= -17;
                nxcVar.resale_ton_only = false;
                nxcVar.resell_amount = null;
                zxaVar2.Z1.setResellPrice(wk.j(0L, xk.a));
                sy8 sy8Var = zxaVar2.o3;
                if (sy8Var != null) {
                    sy8Var.run();
                }
                zxaVar2.j().Q(R.raw.contact_check, 36, rf6.a0(null, null, 2131749900, zxaVar2.s1())).j();
                return;
            case 15:
                zxa zxaVar3 = (zxa) this.b;
                t11 t11Var2 = (t11) this.d;
                jxb jxbVar4 = (jxb) this.c;
                t11Var2.c(false);
                zxaVar3.j().f0(jxbVar4, false);
                return;
            case 16:
                zxa zxaVar4 = (zxa) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                z77 z77Var2 = (z77) this.d;
                pnd pndVar = (pnd) tLObject3;
                gg7.w1(zxaVar4.a).o4(pndVar.users, false);
                gg7.w1(zxaVar4.a).h4(pndVar.chats, false);
                zxaVar4.J2 = true;
                zxaVar4.I2 = false;
                if (zxaVar4.q3 != null && (facVar = z77Var2.k) != null) {
                    gac gacVar = facVar.action;
                    if (gacVar instanceof hdc) {
                        ((hdc) gacVar).saved = !r2.booleanValue();
                    } else if (gacVar instanceof ldc) {
                        ((ldc) gacVar).saved = !r2.booleanValue();
                    }
                }
                zxaVar4.m2(z77Var2, null);
                return;
            case 17:
                Runnable runnable = (Runnable) this.b;
                t11 t11Var3 = (t11) this.c;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.d;
                runnable.run();
                t11Var3.c(false);
                zxa.i2(twoStepVerificationActivity);
                return;
            case 18:
                Runnable runnable2 = (Runnable) this.b;
                TLRPC.Document document2 = (TLRPC.Document) this.c;
                CharSequence charSequence = (CharSequence) this.d;
                e T = LaunchActivity.T();
                j41 b0 = T != null ? j41.b0(T) : j41.Y();
                c41 q = runnable2 == null ? document2 != null ? b0.q(document2, charSequence) : b0.Q(R.raw.contact_check, 36, charSequence) : document2 != null ? b0.r(document2, charSequence, rf6.M0(2131749754, null), runnable2) : b0.K(R.raw.contact_check, charSequence, rf6.M0(2131749754, null), runnable2);
                q.u = true;
                q.j();
                return;
            case 19:
                zxa zxaVar5 = (zxa) this.b;
                nxc nxcVar2 = (nxc) this.c;
                String str11 = (String) this.d;
                long j2 = nxcVar2.gift_id;
                String str12 = nxcVar2.title;
                String s1 = zxaVar5.s1();
                TLRPC.Document b8 = roe.b(nxcVar2);
                String str13 = nxcVar2.slug;
                bf bfVar = new bf(3, null, a.b);
                bfVar.r(500L);
                oie oieVar = new oie();
                oieVar.slug = str13;
                ConnectionsManager.getInstance(zxaVar5.a).sendRequest(oieVar, new na7(zxaVar5, bfVar, b8, str11, str12, s1, j2));
                return;
            case 20:
                TLObject tLObject4 = (TLObject) this.b;
                e eVar4 = (e) this.c;
                String str14 = (String) this.d;
                if (tLObject4 instanceof xrd) {
                    fwc fwcVar = ((xrd) tLObject4).gift;
                    if (fwcVar instanceof nxc) {
                        nxc nxcVar3 = (nxc) fwcVar;
                        Long valueOf = Long.valueOf(nxcVar3.gift_id);
                        String str15 = nxcVar3.title;
                        if (str15 != null) {
                            str14 = str15;
                        }
                        eVar4.a(valueOf, str14);
                        return;
                    }
                }
                eVar4.a(0L, str14);
                return;
            case 21:
                l0b l0bVar = (l0b) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                Runnable runnable3 = (Runnable) this.d;
                ArrayList arrayList10 = l0bVar.v;
                boolean[] zArr2 = l0bVar.r;
                boolean[] zArr3 = l0bVar.t;
                ArrayList[] arrayListArr = l0bVar.q;
                int i16 = l0bVar.a;
                boolean z11 = !l0bVar.e;
                l0bVar.c = System.currentTimeMillis();
                if (tLObject5 instanceof trd) {
                    trd trdVar = (trd) tLObject5;
                    boolean z12 = false;
                    gg7.w1(i16).o4(trdVar.users, false);
                    gg7.w1(i16).h4(trdVar.chats, false);
                    if (!arrayListArr[0].isEmpty() || zArr3[0]) {
                        j = 0;
                        z4 = false;
                    } else {
                        ArrayList<kyc> arrayList11 = trdVar.history;
                        int size2 = arrayList11.size();
                        int i17 = 0;
                        while (i17 < size2) {
                            kyc kycVar = arrayList11.get(i17);
                            i17++;
                            kyc kycVar2 = kycVar;
                            arrayListArr[z12 ? 1 : 0].add(kycVar2);
                            arrayListArr[kycVar2.amount.amount > 0 ? (char) 1 : (char) 2].add(kycVar2);
                            z12 = false;
                        }
                        j = 0;
                        int i18 = 0;
                        for (int i19 = 3; i18 < i19; i19 = 3) {
                            zArr2[i18] = !arrayListArr[i18].isEmpty() || zArr2[i18];
                            boolean[] zArr4 = l0bVar.u;
                            boolean z13 = (trdVar.flags & 1) == 0;
                            zArr4[i18] = z13;
                            if (z13) {
                                zArr3[i18] = false;
                            }
                            l0bVar.s[i18] = zArr4[i18] ? null : trdVar.next_offset;
                            i18++;
                        }
                        z4 = true;
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList10.addAll(trdVar.subscriptions);
                        l0bVar.x = false;
                        l0bVar.w = trdVar.subscriptions_next_offset;
                        l0bVar.y = (trdVar.flags & 4) == 0;
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    long j3 = l0bVar.f.amount;
                    xxc xxcVar = trdVar.balance;
                    if (j3 != xxcVar.amount) {
                        z11 = true;
                    }
                    l0bVar.f = xxcVar;
                    l0bVar.g = j;
                    z3 = z4;
                } else {
                    z2 = false;
                    z3 = false;
                }
                l0bVar.d = false;
                l0bVar.e = true;
                if (z11) {
                    ws7.f(i16).k(ws7.E3, new Object[0]);
                }
                if (z3) {
                    ws7.f(i16).k(ws7.F3, new Object[0]);
                }
                if (z2) {
                    ws7.f(i16).k(ws7.G3, new Object[0]);
                }
                if (runnable3 != null) {
                    runnable3.run();
                    return;
                }
                return;
            case 22:
                l0b l0bVar2 = (l0b) this.b;
                HashSet hashSet = (HashSet) this.c;
                Runnable runnable4 = (Runnable) this.d;
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    num.getClass();
                    l0bVar2.Q.remove(num);
                    l0bVar2.R.remove(num);
                }
                runnable4.run();
                return;
            case 23:
                boolean[] zArr5 = (boolean[]) this.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                sy0[] sy0VarArr = (sy0[]) this.d;
                zArr5[0] = false;
                pm.x1(editTextBoldCursor);
                sy0VarArr[0].dismiss();
                return;
            case 24:
                l7b l7bVar = (l7b) this.b;
                ArrayList arrayList12 = (ArrayList) this.c;
                ArrayList arrayList13 = (ArrayList) this.d;
                ArrayList arrayList14 = new ArrayList();
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                int size3 = arrayList12.size();
                int i20 = 0;
                Boolean bool = null;
                while (i20 < size3) {
                    Object obj = arrayList12.get(i20);
                    if (obj instanceof Uri) {
                        Uri uri = (Uri) obj;
                        ConcurrentHashMap concurrentHashMap = MediaController.N1;
                        String str16 = "webp";
                        try {
                            inputStream = a.b.getContentResolver().openInputStream(uri);
                        } catch (Exception unused) {
                            inputStream = inputStream3;
                        } catch (Throwable th2) {
                            th = th2;
                            if (inputStream3 == null) {
                            }
                        }
                        try {
                            if (inputStream == null) {
                                try {
                                    try {
                                        z5 = z9;
                                        try {
                                            file = new File(uri.getPath());
                                            z8 = z5;
                                        } catch (Exception e3) {
                                            e = e3;
                                            i = i3;
                                            inputStream2 = inputStream;
                                            boolean z14 = z5;
                                            z6 = z14;
                                            qe4.g(e, z6);
                                            if (inputStream2 != null) {
                                                try {
                                                    inputStream2.close();
                                                } catch (Exception e4) {
                                                    e = e4;
                                                    qe4.g(e, z6);
                                                    str16 = null;
                                                    if (str16 != null) {
                                                    }
                                                    i20++;
                                                    i3 = i;
                                                    inputStream3 = null;
                                                    z9 = true;
                                                }
                                            }
                                            str16 = null;
                                            if (str16 != null) {
                                            }
                                            i20++;
                                            i3 = i;
                                            inputStream3 = null;
                                            z9 = true;
                                        }
                                    } catch (Exception e5) {
                                        e = e5;
                                        z5 = z9;
                                    }
                                    if (file.exists()) {
                                        inputStream2 = new FileInputStream(file);
                                        r24 = z5;
                                        bArr = new byte[12];
                                        if (inputStream2.read(bArr, i3, 12) != 12) {
                                            try {
                                                b2 = bArr[i3];
                                            } catch (Exception e6) {
                                                e = e6;
                                                i = i3;
                                            }
                                            if (b2 == -119) {
                                                i = i3;
                                                if (bArr[r24] == 80) {
                                                    try {
                                                    } catch (Exception e7) {
                                                        e = e7;
                                                        z6 = true;
                                                        qe4.g(e, z6);
                                                        if (inputStream2 != null) {
                                                        }
                                                        str16 = null;
                                                        if (str16 != null) {
                                                        }
                                                        i20++;
                                                        i3 = i;
                                                        inputStream3 = null;
                                                        z9 = true;
                                                    }
                                                    if (bArr[2] == 78 && bArr[3] == 71 && bArr[4] == 13 && bArr[5] == 10 && bArr[6] == 26 && bArr[7] == 10) {
                                                        str16 = "png";
                                                        try {
                                                            inputStream2.close();
                                                        } catch (Exception e8) {
                                                            e = e8;
                                                            z7 = r24;
                                                            qe4.g(e, z7);
                                                            if (str16 != null) {
                                                            }
                                                            i20++;
                                                            i3 = i;
                                                            inputStream3 = null;
                                                            z9 = true;
                                                        }
                                                        if (str16 != null) {
                                                            boolean equals = "tgs".equals(str16);
                                                            if (bool == null) {
                                                                bool = Boolean.valueOf(equals);
                                                            } else if (bool.booleanValue() != equals) {
                                                                continue;
                                                            }
                                                            if (l7bVar.L) {
                                                                return;
                                                            }
                                                            bba bbaVar = new bba();
                                                            bbaVar.e = equals;
                                                            String o = MediaController.o((equals ? 64 : 512) << 10, uri, str16);
                                                            bbaVar.a = o;
                                                            if (o == null) {
                                                                continue;
                                                            } else {
                                                                if (equals) {
                                                                    bbaVar.d = "application/x-tgsticker";
                                                                } else {
                                                                    BitmapFactory.decodeFile(o, options);
                                                                    int i21 = options.outWidth;
                                                                    if ((i21 == 512 && (i2 = options.outHeight) > 0 && i2 <= 512) || (options.outHeight == 512 && i21 > 0 && i21 <= 512)) {
                                                                        bbaVar.d = "image/".concat(str16);
                                                                        bbaVar.c = true;
                                                                    }
                                                                }
                                                                if (arrayList13 != null && arrayList13.size() == size3 && (arrayList13.get(i20) instanceof String)) {
                                                                    bbaVar.b = (String) arrayList13.get(i20);
                                                                } else {
                                                                    bbaVar.b = "#️⃣";
                                                                }
                                                                arrayList14.add(bbaVar);
                                                                if (arrayList14.size() >= 200) {
                                                                    pm.h3(new lea((Object) l7bVar, (Object) arrayList14, (Object) bool, (byte) 25));
                                                                    return;
                                                                }
                                                            }
                                                        } else {
                                                            continue;
                                                        }
                                                    }
                                                }
                                            } else {
                                                i = i3;
                                            }
                                            if (b2 == 31 && bArr[1] == -117) {
                                                try {
                                                    inputStream2.close();
                                                } catch (Exception e9) {
                                                    qe4.g(e9, true);
                                                }
                                                str16 = "tgs";
                                            } else {
                                                String lowerCase4 = new String(bArr).toLowerCase();
                                                if (lowerCase4.startsWith("riff") && lowerCase4.endsWith("webp")) {
                                                    try {
                                                        inputStream2.close();
                                                    } catch (Exception e10) {
                                                        e = e10;
                                                        z7 = true;
                                                        qe4.g(e, z7);
                                                        if (str16 != null) {
                                                        }
                                                        i20++;
                                                        i3 = i;
                                                        inputStream3 = null;
                                                        z9 = true;
                                                    }
                                                }
                                            }
                                            if (str16 != null) {
                                            }
                                        } else {
                                            i = i3;
                                        }
                                        inputStream2.close();
                                        str16 = null;
                                        if (str16 != null) {
                                        }
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    inputStream3 = inputStream;
                                    if (inputStream3 == null) {
                                    }
                                }
                            } else {
                                z8 = z9;
                            }
                            bArr = new byte[12];
                            if (inputStream2.read(bArr, i3, 12) != 12) {
                            }
                            inputStream2.close();
                            str16 = null;
                            if (str16 != null) {
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            inputStream3 = inputStream2;
                            if (inputStream3 == null) {
                                throw th;
                            }
                            try {
                                inputStream3.close();
                                throw th;
                            } catch (Exception e11) {
                                qe4.g(e11, true);
                                throw th;
                            }
                        }
                        inputStream2 = inputStream;
                        r24 = z8;
                    } else {
                        i = i3;
                    }
                    i20++;
                    i3 = i;
                    inputStream3 = null;
                    z9 = true;
                }
                pm.h3(new lea((Object) l7bVar, (Object) arrayList14, (Object) bool, (byte) 25));
                return;
            case 25:
                l7b l7bVar2 = (l7b) this.b;
                ArrayList arrayList15 = (ArrayList) this.c;
                Boolean bool2 = (Boolean) this.d;
                l7bVar2.R1 = arrayList15;
                if (arrayList15.isEmpty()) {
                    l7bVar2.dismiss();
                    return;
                }
                l7bVar2.m1.f();
                if (bool2.booleanValue()) {
                    l7bVar2.S1 = new HashMap();
                    int size4 = l7bVar2.R1.size();
                    for (int i22 = 0; i22 < size4; i22++) {
                        bba bbaVar2 = (bba) l7bVar2.R1.get(i22);
                        l7bVar2.S1.put(bbaVar2.a, bbaVar2);
                        le4.I(l7bVar2.a).k0(false, 67108864, bbaVar2.a, true);
                    }
                }
                l7bVar2.P0();
                return;
            case 26:
                l7b l7bVar3 = (l7b) this.b;
                String str17 = (String) this.c;
                bba bbaVar3 = (bba) this.d;
                if (l7bVar3.L) {
                    return;
                }
                l7bVar3.S1.remove(str17);
                if ("application/x-tgsticker".equals(bbaVar3.d)) {
                    bbaVar3.c = true;
                    int indexOf = l7bVar3.R1.indexOf(bbaVar3);
                    if (indexOf >= 0) {
                        rc9 N = l7bVar3.l1.N(indexOf);
                        if (N != null) {
                            ((p5b) N.a).setSticker(bbaVar3);
                        }
                    } else {
                        l7bVar3.m1.f();
                    }
                } else {
                    l7bVar3.I0(bbaVar3);
                }
                if (l7bVar3.S1.isEmpty()) {
                    l7bVar3.P0();
                    return;
                }
                return;
            case 27:
                l7b l7bVar4 = (l7b) this.b;
                jxb jxbVar5 = (jxb) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                e eVar5 = l7bVar4.E1;
                rzc rzcVar = l7bVar4.L1.set;
                int i23 = rzcVar.masks ? 1 : rzcVar.emojis ? 5 : 0;
                try {
                    if (jxbVar5 == null) {
                        if (l7bVar4.c2) {
                            c41.g(eVar5, new f6b(l7bVar4.u1.getContext(), l7bVar4.L1, 1, 2, null, l7bVar4.K0), 1500).j();
                        }
                        if (tLObject6 instanceof fpd) {
                            cw6.e0(l7bVar4.a).E1(eVar5, true, i23, (fpd) tLObject6);
                        }
                    } else {
                        Toast.makeText(l7bVar4.getContext(), rf6.M0(2131751028, null), 0).show();
                    }
                } catch (Exception e12) {
                    qe4.g(e12, true);
                }
                cw6.e0(l7bVar4.a).d1(i23, false, true);
                return;
            case 28:
                l7b l7bVar5 = (l7b) this.b;
                String str18 = (String) this.c;
                TextView textView = (TextView) this.d;
                qle qleVar = new qle();
                qleVar.short_name = str18;
                l7bVar5.i2 = ConnectionsManager.getInstance(l7bVar5.a).sendRequest(qleVar, new z78(l7bVar5, str18, textView, b3), 2);
                return;
            default:
                o7b o7bVar = (o7b) this.b;
                pee peeVar = (pee) this.c;
                dnd dndVar = (dnd) this.d;
                String str19 = peeVar.q;
                p7b p7bVar = o7bVar.a;
                String str20 = p7bVar.V;
                xc9 xc9Var = p7bVar.e;
                if (str19.equals(str20)) {
                    o7bVar.a();
                    ((edf) xc9Var.c).h.getProgressDrawable().e = false;
                    p7bVar.R = 0;
                    xc9Var.T(true);
                    p7bVar.I.addAll(dndVar.sets);
                    p7bVar.f();
                    return;
                }
                return;
        }
    }

    public /* synthetic */ lea(zxa zxaVar, Runnable runnable, t11 t11Var, TwoStepVerificationActivity twoStepVerificationActivity) {
        this.a = (byte) 17;
        this.b = runnable;
        this.c = t11Var;
        this.d = twoStepVerificationActivity;
    }

    public /* synthetic */ lea(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
