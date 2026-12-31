// default package

import android.content.Context;
import android.graphics.Matrix;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.transition.TransitionManager;
import android.util.Log;
import android.util.LruCache;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicMarkableReference;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.video.MediaCodecVideoConvertor;
import org.telegram.messenger.video.VideoAds;
import org.telegram.messenger.voip.VoIPPreNotificationService;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class cva implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ cva(yq yqVar, String str, jxb jxbVar, TLObject tLObject) {
        this.a = (byte) 25;
        this.b = yqVar;
        this.e = str;
        this.d = jxbVar;
        this.c = tLObject;
    }

    private final void a() {
        int i;
        u4f u4fVar = (u4f) this.b;
        TLObject tLObject = (TLObject) this.c;
        String str = (String) this.e;
        bf bfVar = (bf) this.d;
        y4f y4fVar = (y4f) u4fVar.b;
        if (tLObject != null) {
            g8d g8dVar = (g8d) tLObject;
            for (int i2 = 0; i2 < g8dVar.updates.size(); i2++) {
                if (g8dVar.updates.get(i2) instanceof v4d) {
                    v4d v4dVar = (v4d) g8dVar.updates.get(i2);
                    zdc zdcVar = new zdc();
                    zdcVar.title = str;
                    whc whcVar = new whc();
                    whcVar.action = zdcVar;
                    whcVar.peer_id = y4fVar.getMessagesController().C1(y4fVar.a);
                    whcVar.dialog_id = y4fVar.a;
                    whcVar.id = v4dVar.id;
                    whcVar.date = (int) (System.currentTimeMillis() / 1000);
                    ArrayList arrayList = new ArrayList();
                    i = ((e) y4fVar).currentAccount;
                    arrayList.add(new z77(i, whcVar, false, false));
                    iqb O0 = y4fVar.getMessagesController().O0(Long.valueOf(-y4fVar.a));
                    gyb gybVar = new gyb();
                    gybVar.id = v4dVar.id;
                    long j = y4fVar.b;
                    if (j != 0) {
                        gybVar.icon_emoji_id = j;
                        gybVar.flags |= 1;
                    }
                    gybVar.my = true;
                    gybVar.flags |= 2;
                    gybVar.topicStartMessage = whcVar;
                    gybVar.title = str;
                    gybVar.top_message = whcVar.id;
                    gybVar.topMessage = whcVar;
                    gybVar.from_id = y4fVar.getMessagesController().C1(y4fVar.getUserConfig().n);
                    gybVar.notify_settings = new lnc();
                    gybVar.icon_color = y4fVar.I;
                    wu1 wu1Var = y4fVar.H;
                    if (wu1Var != null) {
                        wu1Var.rb();
                        wu1Var.vb();
                        wu1Var.cc(arrayList, O0, whcVar.id, 1, 1, gybVar);
                        wu1Var.c = true;
                        wu1Var.X6();
                        wu1Var.Rd(true);
                        wu1Var.t1.n(true);
                        wu1Var.Xd();
                        wu1Var.k2.setCurrentTopic(wu1Var.b());
                        wu1Var.Ud(true);
                        wu1Var.hd(true);
                        wu1Var.M7(true);
                        wu1Var.N4(true, true);
                        wu1Var.kb();
                        y4fVar.getMessagesController().m4.r(y4fVar.a, gybVar, true);
                        y4fVar.finishFragment();
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", -y4fVar.a);
                        bundle.putInt("message_id", 1);
                        bundle.putInt("unread_count", 0);
                        bundle.putBoolean("historyPreloaded", false);
                        wu1 wu1Var2 = new wu1(bundle);
                        wu1Var2.cc(arrayList, O0, whcVar.id, 1, 1, gybVar);
                        wu1Var2.c = true;
                        y4fVar.getMessagesController().m4.r(y4fVar.a, gybVar, true);
                        y4fVar.presentFragment(wu1Var2);
                    }
                }
            }
        }
        bfVar.dismiss();
    }

    private final void b() {
        paf pafVar = (paf) this.b;
        jxb jxbVar = (jxb) this.d;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.e;
        yi8 yi8Var = pafVar.x1;
        oaf oafVar = pafVar.G1;
        pafVar.k1 = null;
        if (jxbVar != null && "TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(jxbVar.text)) {
            pafVar.V0();
            return;
        }
        if (tLObject instanceof qpd) {
            qpd qpdVar = (qpd) tLObject;
            if (!qpdVar.result.isEmpty() && qpdVar.result.get(0) != null && qpdVar.result.get(0).text != null) {
                pafVar.N1 = false;
                TLRPC.TL_textWithEntities L0 = paf.L0(tL_textWithEntities, qpdVar.result.get(0));
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(L0.text);
                z77.b(valueOf, L0.entities, false, true, false, false, 0);
                pafVar.y1.setText(pafVar.M0(valueOf));
                pafVar.S0();
                oafVar.D(yi8Var);
                return;
            }
        }
        if (pafVar.N1) {
            pafVar.dismiss();
            ws7.e().k(ws7.Y4, 1, rf6.M0(2131743359, null));
            return;
        }
        loa.v(null, 2131743359, new j41((FrameLayout) pafVar.b, pafVar.K0), null);
        iaf iafVar = pafVar.v1.f;
        String str = pafVar.u1;
        pafVar.t1 = str;
        iafVar.setText(paf.H0(str, null, null));
        pafVar.S0();
        oafVar.D(yi8Var);
    }

    private final void c() {
        nef nefVar = (nef) this.b;
        TLObject tLObject = (TLObject) this.c;
        String str = (String) this.e;
        jxb jxbVar = (jxb) this.d;
        if (loa.d(flb.b, tLObject)) {
            nefVar.k0(new mwe((Object) nefVar, (Object) str, (byte) 23));
            return;
        }
        if (jxbVar == null || jxbVar.text.startsWith("CODE_INVALID")) {
            nefVar.F0();
        } else if (!jxbVar.text.startsWith("FLOOD_WAIT")) {
            nefVar.O0(rf6.M0(2131743344, null), jxbVar.text);
        } else {
            int intValue = Utilities.A(jxbVar.text).intValue();
            nefVar.O0(rf6.M0(2131743344, null), rf6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? rf6.G(intValue, "Seconds", new Object[0]) : rf6.G(intValue / 60, "Minutes", new Object[0])));
        }
    }

    private final void d() {
        tff tffVar = (tff) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        int i = tffVar.a;
        gg7.w1(i).o4(arrayList, true);
        ArrayList arrayList3 = tffVar.b;
        boolean isEmpty = arrayList3.isEmpty();
        int i2 = 0;
        while (i2 < arrayList3.size()) {
            sff sffVar = (sff) arrayList3.get(i2);
            if (sffVar == null || sffVar.a() <= 0 || hashSet.contains(Long.valueOf(sffVar.b))) {
                arrayList3.remove(i2);
                i2--;
            }
            i2++;
        }
        arrayList3.addAll(arrayList2);
        boolean isEmpty2 = arrayList3.isEmpty();
        tffVar.c = true;
        tffVar.d = false;
        if (isEmpty != isEmpty2) {
            ws7.f(i).k(ws7.g3, new Object[0]);
        }
        tffVar.e();
        if (tffVar.e) {
            tffVar.e = false;
            tffVar.d();
        }
    }

    private final void e() {
        String e;
        BufferedWriter bufferedWriter;
        xf4 xf4Var = (xf4) this.b;
        String str = (String) this.e;
        Map map = (Map) this.c;
        List list = (List) this.d;
        ej7 ej7Var = (ej7) xf4Var.b;
        AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) xf4Var.h;
        if (((String) atomicMarkableReference.getReference()) != null) {
            ej7Var.i(str, (String) atomicMarkableReference.getReference());
        }
        if (!map.isEmpty()) {
            ej7Var.h(str, map, false);
        }
        if (list.isEmpty()) {
            return;
        }
        File b = ej7Var.a.b(str, "rollouts-state");
        if (list.isEmpty()) {
            ej7.g(b, "Rollout state is empty for session: " + str);
            return;
        }
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                e = ej7.e(list);
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(b), ej7.b));
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e2) {
            e = e2;
        }
        try {
            bufferedWriter.write(e);
            bufferedWriter.flush();
            rn2.b(bufferedWriter, "Failed to close rollouts state file.");
        } catch (Exception e3) {
            e = e3;
            bufferedWriter2 = bufferedWriter;
            Log.w("FirebaseCrashlytics", "Error serializing rollouts state.", e);
            ej7.f(b);
            rn2.b(bufferedWriter2, "Failed to close rollouts state file.");
        } catch (Throwable th2) {
            th = th2;
            bufferedWriter2 = bufferedWriter;
            rn2.b(bufferedWriter2, "Failed to close rollouts state file.");
            throw th;
        }
    }

    private final void f() {
        e R;
        yq yqVar = (yq) this.b;
        String str = (String) this.e;
        jxb jxbVar = (jxb) this.d;
        TLObject tLObject = (TLObject) this.c;
        int i = yqVar.b;
        ArrayList arrayList = (ArrayList) ((HashMap) yqVar.d).remove(str);
        if (arrayList != null) {
            int i2 = 0;
            if (jxbVar == null) {
                hid hidVar = (hid) tLObject;
                gg7.w1(i).o4(hidVar.users, false);
                gg7.w1(i).h4(hidVar.chats, false);
                wi7.c0(i).s1(hidVar.users, hidVar.chats, false, true);
                long G1 = z77.G1(hidVar.peer);
                ((LruCache) yqVar.c).put(str, new hif(G1));
                while (i2 < arrayList.size()) {
                    ((yjf) arrayList.get(i2)).a(Long.valueOf(G1));
                    i2++;
                }
                return;
            }
            String str2 = jxbVar.text;
            if (str2 != null && "STARREF_EXPIRED".equals(str2)) {
                while (i2 < arrayList.size()) {
                    ((yjf) arrayList.get(i2)).a(Long.MAX_VALUE);
                    i2++;
                }
                return;
            }
            while (i2 < arrayList.size()) {
                ((yjf) arrayList.get(i2)).a(null);
                i2++;
            }
            String str3 = jxbVar.text;
            if (str3 == null || !str3.contains("FLOOD_WAIT") || (R = LaunchActivity.R()) == null) {
                return;
            }
            loa.v(null, 2131750605, j41.b0(R), null);
        }
    }

    private final void g() {
        zif zifVar = (zif) this.b;
        bf bfVar = (bf) this.d;
        TLObject tLObject = (TLObject) this.c;
        jxb jxbVar = (jxb) this.e;
        if (zifVar.p) {
            zifVar.p = false;
            bfVar.dismiss();
            if (!(tLObject instanceof fjd)) {
                bjf.j(zifVar.o, jxbVar != null ? jxbVar.text : null);
                return;
            }
            fjd fjdVar = (fjd) tLObject;
            bjf.b(zifVar, null, rf6.M0(2131750404, null), rf6.a0(null, null, 2131750405, "@" + zifVar.d, rf6.a0(null, null, 2131749483, c.u(fjdVar.amount, false))), new nif(zifVar, fjdVar, (byte) 4));
        }
    }

    private final void h() {
        ((VideoAds) this.b).lambda$show$14((Context) this.c, (cwc) this.d, (wx5) this.e);
    }

    private final void i() {
        dof dofVar = (dof) this.b;
        String[] strArr = (String[]) this.c;
        String str = (String) this.e;
        qab qabVar = (qab) this.d;
        if (dofVar.i != strArr) {
            return;
        }
        dofVar.j = null;
        dofVar.c();
        dof.i(str);
        if (dofVar.b == qabVar) {
            dofVar.a(false);
        }
        dofVar.a.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v8, types: [boolean] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        rzc rzcVar;
        char c;
        e T;
        SQLitePreparedStatement sQLitePreparedStatement;
        byte b;
        SQLitePreparedStatement sQLitePreparedStatement2;
        int i2;
        float f;
        long j;
        float f2;
        wr6 wr6Var;
        long j2;
        long j3;
        long j4;
        long j5;
        ArrayList arrayList;
        boolean z;
        jbd jbdVar;
        byte b2 = 8;
        char c2 = 2;
        int i3 = 1;
        r15 = true;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                zxa zxaVar = (zxa) this.b;
                TLObject tLObject = (TLObject) this.c;
                wud wudVar = (wud) this.d;
                String str = (String) this.e;
                if (tLObject instanceof xrd) {
                    xrd xrdVar = (xrd) tLObject;
                    if ((xrdVar.gift instanceof nxc) && !zxaVar.L && zxaVar.g3 == wudVar && TextUtils.equals(zxaVar.F2, str)) {
                        gg7.w1(zxaVar.a).o4(xrdVar.users, false);
                        gg7.w1(zxaVar.a).h4(xrdVar.chats, false);
                        nxc nxcVar = (nxc) xrdVar.gift;
                        c.T(wudVar.gift, nxcVar);
                        wudVar.gift = nxcVar;
                        zxaVar.p2(str, nxcVar, zxaVar.D2);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                zxa zxaVar2 = (zxa) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                lea leaVar = (lea) this.d;
                jxb jxbVar = (jxb) this.e;
                if (!(tLObject2 instanceof qld)) {
                    c41 Z = zxaVar2.j().Z(jxbVar);
                    Z.u = true;
                    Z.j();
                    return;
                }
                qld qldVar = (qld) tLObject2;
                gg7.w1(zxaVar2.a).o4(qldVar.users, false);
                gg7.w1(zxaVar2.a).h4(qldVar.chats, false);
                gg7.w1(zxaVar2.a).g4(qldVar.full_chat);
                if (qldVar.full_chat.stargifts_available) {
                    leaVar.run();
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zxaVar2.K0, zxaVar2.getContext());
                alertDialog$Builder.a.V = rf6.M0(2131750140, null);
                alertDialog$Builder.a.X = rf6.M0(2131750141, null);
                c50.v(null, 2131747363, alertDialog$Builder, null);
                return;
            case 2:
                zxa zxaVar3 = (zxa) this.b;
                jxb jxbVar2 = (jxb) this.d;
                TLObject tLObject3 = (TLObject) this.c;
                y5c y5cVar = (y5c) this.e;
                if (jxbVar2 != null || !(tLObject3 instanceof g8d)) {
                    zxaVar3.j().f0(jxbVar2, false);
                    return;
                }
                zxaVar3.o2 = true;
                zxaVar3.w3 = null;
                zxaVar3.Z0(y5cVar, (g8d) tLObject3, new rua(zxaVar3, (byte) 10));
                Utilities.d.b(new jua(zxaVar3, tLObject3, b2));
                return;
            case 3:
                zxa zxaVar4 = (zxa) this.b;
                z77 z77Var = (z77) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                fwc fwcVar = (fwc) this.e;
                zxaVar4.p3 = true;
                zxaVar4.m2(z77Var, null);
                zxaVar4.E2(0, true, null);
                zl4 zl4Var = zxaVar4.U1;
                if (zl4Var != null) {
                    zl4Var.c(true);
                }
                l0b.v(zxaVar4.a, false).L();
                c0b D = l0b.v(zxaVar4.a, false).D(zhf.h(zxaVar4.a).e(), false);
                if (D != null) {
                    D.m(arrayList2, fwcVar);
                    return;
                }
                return;
            case 4:
                axa axaVar = (axa) this.b;
                fwc fwcVar2 = (fwc) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                Runnable runnable = (Runnable) this.e;
                xo xoVar = axaVar.L;
                axaVar.m0 = false;
                if (fwcVar2 != null) {
                    pm.h3(runnable);
                    return;
                }
                d79 d79Var = axaVar.q0;
                if (d79Var != null) {
                    d79Var.d();
                    pm.i3(new doa((byte) 5), 750L);
                }
                axaVar.U.animate().alpha(0.0f).start();
                axaVar.W.animate().alpha(1.0f).start();
                axaVar.K.animate().alpha(1.0f).start();
                axaVar.V.animate().alpha(0.0f).start();
                axaVar.T.animate().alpha(1.0f).start();
                axaVar.Q.setText(pm.X2(rf6.G(arrayList3.size(), "GiftCraftFailedText", new Object[0])));
                xoVar.setText(rf6.M0(2131749661, null));
                xoVar.setTranslationY(pm.M(6.0f));
                axaVar.M.setAlpha(0.0f);
                if (axaVar.S != null) {
                    int i4 = 0;
                    while (true) {
                        x15[] x15VarArr = axaVar.S;
                        if (i4 < x15VarArr.length) {
                            pm.F2(x15VarArr[i4]);
                            i4++;
                        } else {
                            axaVar.S = null;
                        }
                    }
                }
                axaVar.S = new x15[arrayList3.size()];
                int i5 = 0;
                while (i5 < arrayList3.size()) {
                    fwc fwcVar3 = (fwc) arrayList3.get(i5);
                    x15 x15Var = new x15(axaVar.d0, axaVar.a, axaVar.getContext());
                    x15Var.h(fwcVar3, false, false, false, false, true);
                    x15Var.y.setVisibility(8);
                    x15Var.setRibbonColor(-3065286);
                    wf0 wf0Var = x15Var.H;
                    FrameLayout.LayoutParams e = g2i.e(42, 42, 17);
                    x15Var.I = e;
                    wf0Var.setLayoutParams(e);
                    int i6 = i5 + 1;
                    boolean z3 = i6 >= arrayList3.size();
                    LinearLayout linearLayout = axaVar.R;
                    axaVar.S[i5] = x15Var;
                    linearLayout.addView(x15Var, g2i.q(74, 74, 0.0f, 51, 0, 0, z3 ? 0 : 6, 0));
                    i5 = i6;
                }
                return;
            case 5:
                x3b x3bVar = (x3b) this.b;
                ll1 ll1Var = (ll1) this.c;
                String str2 = (String) this.e;
                qy qyVar = (qy) this.d;
                t4b t4bVar = x3bVar.x;
                if (ll1Var != null) {
                    t4bVar.Y.p(str2, ll1Var);
                    if (!qyVar.b && (i = qyVar.a) >= 0) {
                        View m = t4bVar.X.m(i);
                        if (m instanceof x3b) {
                            x3bVar.r.e = ll1Var;
                            x3b x3bVar2 = (x3b) m;
                            x3bVar2.b.x0.d(false, false);
                            x3bVar2.g(false);
                        }
                    }
                }
                t4bVar.j0();
                return;
            case 6:
                g4b g4bVar = (g4b) this.b;
                ll1 ll1Var2 = (ll1) this.c;
                String str3 = (String) this.e;
                qjf qjfVar = (qjf) this.d;
                g4bVar.k = false;
                g4bVar.d = ll1Var2;
                g4bVar.g = str3;
                f4b f4bVar = (f4b) qjfVar.run();
                if (f4bVar != null) {
                    f4bVar.e(g4bVar, true);
                    return;
                }
                return;
            case 7:
                e6b e6bVar = (e6b) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                c6b c6bVar = (c6b) this.d;
                jxb jxbVar3 = (jxb) this.e;
                if (!(tLObject4 instanceof rfc)) {
                    e6bVar.i();
                    e6bVar.n(jxbVar3);
                    return;
                } else {
                    rfc rfcVar = (rfc) tLObject4;
                    c6bVar.e = cw6.d0(rfcVar.document, c6bVar.c);
                    c6bVar.f = rfcVar;
                    e6bVar.b();
                    return;
                }
            case 8:
                e6b e6bVar2 = (e6b) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                kf8 kf8Var = (kf8) this.d;
                b6b b6bVar = (b6b) this.e;
                e6bVar2.K = true;
                e6bVar2.L = (b6b[]) arrayList4.toArray(new b6b[0]);
                kf8Var.a(b6bVar);
                return;
            case 9:
                lg8 lg8Var = (lg8) this.b;
                jxb jxbVar4 = (jxb) this.d;
                TLObject tLObject5 = (TLObject) this.c;
                j9e j9eVar = (j9e) this.e;
                lg8Var.Y1 = 0;
                if (jxbVar4 != null || !(tLObject5 instanceof Vector)) {
                    sk.c0(lg8Var.a, jxbVar4, lg8Var.E1, j9eVar, new Object[0]);
                    lg8Var.dismiss();
                    return;
                }
                Vector vector = (Vector) tLObject5;
                if (vector.objects.isEmpty()) {
                    lg8Var.dismiss();
                    return;
                }
                if (vector.objects.size() == 1) {
                    szc szcVar = (szc) vector.objects.get(0);
                    a7c a7cVar = new a7c();
                    lg8Var.O1 = a7cVar;
                    rzc rzcVar2 = szcVar.set;
                    a7cVar.id = rzcVar2.id;
                    a7cVar.access_hash = rzcVar2.access_hash;
                    lg8Var.H0();
                    return;
                }
                ArrayList arrayList5 = new ArrayList();
                lg8Var.P1 = arrayList5;
                arrayList5.addAll(vector.objects);
                lg8Var.l1.setLayoutParams(g2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
                lg8Var.p1.setVisibility(8);
                lg8Var.C1[0].setVisibility(8);
                lg8Var.m1.f();
                return;
            case 10:
                l7b l7bVar = (l7b) this.b;
                jxb jxbVar5 = (jxb) this.d;
                TLObject tLObject6 = (TLObject) this.c;
                cw6 cw6Var = (cw6) this.e;
                l7bVar.Y1 = 0;
                if (jxbVar5 != null) {
                    l7bVar.dismiss();
                    e eVar = l7bVar.E1;
                    if (eVar != null) {
                        loa.v(null, 2131754378, j41.b0(eVar), null);
                        return;
                    }
                    return;
                }
                sh8 sh8Var = new sh8(l7bVar, (byte) 3);
                sh8Var.addTarget(l7bVar.b);
                TransitionManager.beginDelayedTransition(l7bVar.c, sh8Var);
                l7bVar.q1.setVisibility(0);
                dpd dpdVar = (dpd) tLObject6;
                l7bVar.L1 = dpdVar;
                cw6Var.N1(dpdVar, false);
                dpd dpdVar2 = l7bVar.L1;
                if (dpdVar2 != null && dpdVar2.documents.isEmpty()) {
                    l7bVar.dismiss();
                    return;
                }
                dpd dpdVar3 = l7bVar.L1;
                l7bVar.a2 = (dpdVar3 == null || (rzcVar = dpdVar3.set) == null || rzcVar.masks) ? false : true;
                l7bVar.y0();
                cw6Var.t1(l7bVar.L1);
                l7bVar.R0();
                l7bVar.P0();
                l7bVar.O0();
                l7bVar.m1.f();
                return;
            case 11:
                h8b h8bVar = (h8b) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                yjf yjfVar = (yjf) this.d;
                jxb jxbVar6 = (jxb) this.e;
                h8bVar.i = false;
                if (tLObject7 instanceof c0d) {
                    m8b a = m8b.a((c0d) tLObject7);
                    h8bVar.h.add(a);
                    h8bVar.g(true);
                    yjfVar.a(a);
                    return;
                }
                if (jxbVar6 == null || (T = LaunchActivity.T()) == null) {
                    c = 0;
                } else {
                    c = 0;
                    j41.b0(T).f0(jxbVar6, false);
                }
                ws7 f3 = ws7.f(h8bVar.a);
                Object[] objArr = new Object[2];
                objArr[c] = Long.valueOf(h8bVar.b);
                objArr[1] = h8bVar;
                f3.k(ws7.p3, objArr);
                return;
            case 12:
                int i7 = 5;
                int i8 = 4;
                int i9 = 3;
                l8b l8bVar = (l8b) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                wi7 wi7Var = (wi7) this.d;
                ArrayList arrayList7 = (ArrayList) this.e;
                int i10 = l8bVar.f;
                StringBuilder sb = new StringBuilder("StoriesList ");
                byte b3 = l8bVar.e;
                sb.append((int) b3);
                sb.append("{");
                long j6 = l8bVar.d;
                sb.append(j6);
                sb.append("} saveCache {");
                sb.append(t8b.k0(arrayList6));
                dd8.q("}", sb);
                try {
                    SQLiteDatabase sQLiteDatabase = wi7Var.b;
                    SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("REPLACE INTO profile_stories VALUES(?, ?, ?, ?, ?, ?)");
                    try {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("DELETE FROM profile_stories_albums_links WHERE dialog_id = " + j6 + " AND album_id = " + i10).stepThis().dispose();
                        sQLitePreparedStatement = sQLiteDatabase.executeFast("REPLACE INTO profile_stories_albums_links VALUES(?, ?, ?, ?)");
                        int i11 = 0;
                        while (i11 < arrayList6.size()) {
                            try {
                                e0d e0dVar = ((z77) arrayList6.get(i11)).l;
                                if (e0dVar == null) {
                                    i2 = i8;
                                } else {
                                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(e0dVar.getObjectSize());
                                    e0dVar.serializeToStream(nativeByteBuffer);
                                    executeFast.requery();
                                    executeFast.bindLong(i3, j6);
                                    executeFast.bindInteger(2, e0dVar.id);
                                    executeFast.bindByteBuffer(i9, nativeByteBuffer);
                                    executeFast.bindInteger(i8, b3);
                                    executeFast.bindInteger(i7, l8bVar.m.contains(Integer.valueOf(e0dVar.id)) ? 1 : 0);
                                    executeFast.bindInteger(6, arrayList7.indexOf(Integer.valueOf(e0dVar.id)) + 1);
                                    executeFast.step();
                                    nativeByteBuffer.reuse();
                                    sQLitePreparedStatement.requery();
                                    sQLitePreparedStatement.bindLong(i3, j6);
                                    sQLitePreparedStatement.bindInteger(2, i10);
                                    sQLitePreparedStatement.bindInteger(3, e0dVar.id);
                                    i2 = 4;
                                    sQLitePreparedStatement.bindInteger(4, i11);
                                    sQLitePreparedStatement.step();
                                }
                                i11++;
                                i8 = i2;
                                i3 = 1;
                                i7 = 5;
                                i9 = 3;
                            } catch (Throwable th) {
                                th = th;
                                sQLitePreparedStatement2 = executeFast;
                                b = 1;
                                try {
                                    wi7Var.p(th, b);
                                    pm.h3(new i8b(l8bVar, b));
                                    return;
                                } finally {
                                    if (sQLitePreparedStatement2 != null) {
                                        sQLitePreparedStatement2.dispose();
                                    }
                                    if (sQLitePreparedStatement != null) {
                                        sQLitePreparedStatement.dispose();
                                    }
                                }
                            }
                        }
                        if (executeFast != null) {
                            executeFast.dispose();
                        }
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        b = 1;
                    } catch (Throwable th2) {
                        th = th2;
                        sQLitePreparedStatement2 = executeFast;
                        sQLitePreparedStatement = null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    sQLitePreparedStatement = null;
                    b = 1;
                    sQLitePreparedStatement2 = null;
                }
                pm.h3(new i8b(l8bVar, b));
                return;
            case 13:
                bbb bbbVar = (bbb) this.b;
                String str4 = (String) this.e;
                int[][] iArr = (int[][]) this.c;
                yjf yjfVar2 = (yjf) this.d;
                bbbVar.getClass();
                bmf bmfVar = new bmf();
                bmfVar.K = true;
                bmfVar.a0 = bbbVar.c1;
                bmfVar.h = bbbVar.k0;
                bmfVar.i = bbbVar.l0;
                bmfVar.k = bbbVar.i0;
                bmfVar.l = bbbVar.j0;
                File file = bbbVar.P0;
                bmfVar.C = file == null ? null : file.getPath();
                File file2 = bbbVar.W0;
                bmfVar.E = file2 == null ? null : file2.getPath();
                File file3 = bbbVar.X0;
                bmfVar.F = file3 == null ? null : file3.getPath();
                File file4 = bbbVar.Y0;
                bmfVar.G = file4 == null ? null : file4.getPath();
                int q = MediaController.q(bmfVar.k, bmfVar.l, bmfVar.m, true);
                float f4 = 8.0f;
                if (!bbbVar.K || str4 == null || bbbVar.v()) {
                    File file5 = bbbVar.Z0;
                    if (file5 != null) {
                        bmfVar.o = file5.getAbsolutePath();
                    } else {
                        bmfVar.o = str4;
                    }
                    bmfVar.J = true;
                    bmfVar.M = bbbVar.S;
                    if (bbbVar.v()) {
                        int i12 = 0;
                        boolean z4 = false;
                        while (i12 < bbbVar.T.size()) {
                            bbb bbbVar2 = (bbb) bbbVar.T.get(i12);
                            if (bbbVar2.K) {
                                bbbVar2.k0 = Math.max(bbbVar2.k0, iArr[i12][1]);
                                bbbVar2.l0 = Math.max(bbbVar2.l0, iArr[i12][c2]);
                                f2 = f4;
                                bbbVar2.h0 = Math.max(bbbVar2.h0, iArr[i12][4]);
                                z4 = true;
                            } else {
                                f2 = f4;
                            }
                            i12++;
                            c2 = 2;
                            f4 = f2;
                            z4 = z4;
                        }
                        f = f4;
                        ArrayList a2 = amf.a(bbbVar);
                        bmfVar.N = a2;
                        if (z4) {
                            int size = a2.size();
                            int i13 = 0;
                            amf amfVar = null;
                            long j7 = 0;
                            while (i13 < size) {
                                Object obj = a2.get(i13);
                                i13++;
                                amf amfVar2 = (amf) obj;
                                if (amfVar2.b) {
                                    long j8 = amfVar2.o;
                                    if (j8 > j7) {
                                        j7 = j8;
                                        amfVar = amfVar2;
                                    }
                                }
                            }
                            if (amfVar != null) {
                                float f5 = amfVar.o;
                                float f6 = amfVar.k;
                                float f7 = amfVar.j;
                                long j9 = (long) ((f6 - f7) * f5);
                                bbbVar.h0 = j9;
                                bmfVar.w = j9;
                                bmfVar.r = j9;
                                j = -(amfVar.f + ((long) (f7 * f5)));
                                amfVar.f = j;
                                ArrayList arrayList8 = bmfVar.N;
                                int size2 = arrayList8.size();
                                int i14 = 0;
                                while (i14 < size2) {
                                    Object obj2 = arrayList8.get(i14);
                                    i14++;
                                    amf amfVar3 = (amf) obj2;
                                    if (amfVar3.b && amfVar3 != amfVar) {
                                        amfVar3.f += j;
                                    }
                                }
                                bmfVar.a = -1L;
                                bmfVar.b = -1L;
                                bmfVar.u = true;
                                bmfVar.j = -1;
                                bmfVar.v = 1.0f;
                                bmfVar.m = -1;
                                bmfVar.n = 30;
                                bmfVar.q = (long) (((bbbVar.h0 / 1000.0f) * q) / f);
                                bmfVar.B = null;
                            }
                        } else {
                            long j10 = bbbVar.S0;
                            bbbVar.h0 = j10;
                            bmfVar.w = j10;
                            bmfVar.r = j10;
                        }
                    } else {
                        f = 8.0f;
                        if (bbbVar.o0 != null) {
                            long j11 = (long) ((bbbVar.t0 - bbbVar.s0) * bbbVar.q0);
                            bbbVar.h0 = j11;
                            bmfVar.w = j11;
                            bmfVar.r = j11;
                        } else if (bbbVar.y != null) {
                            long j12 = (long) ((bbbVar.F - bbbVar.E) * bbbVar.C);
                            bbbVar.h0 = j12;
                            bmfVar.w = j12;
                            bmfVar.r = j12;
                        } else {
                            long j13 = bbbVar.S0;
                            bbbVar.h0 = j13;
                            bmfVar.w = j13;
                            bmfVar.r = j13;
                        }
                    }
                    j = 0;
                    bmfVar.a = -1L;
                    bmfVar.b = -1L;
                    bmfVar.u = true;
                    bmfVar.j = -1;
                    bmfVar.v = 1.0f;
                    bmfVar.m = -1;
                    bmfVar.n = 30;
                    bmfVar.q = (long) (((bbbVar.h0 / 1000.0f) * q) / f);
                    bmfVar.B = null;
                } else {
                    bmfVar.o = str4;
                    bmfVar.J = false;
                    bmfVar.n = Math.min(59, iArr[0][7]);
                    int B = MediaController.B(str4);
                    if (B == -1) {
                        B = iArr[0][3];
                    }
                    bmfVar.j = B;
                    if (B >= 1000000 || (arrayList = bbbVar.T0) == null || arrayList.isEmpty()) {
                        int i15 = bmfVar.j;
                        if (i15 < 500000) {
                            bmfVar.m = 2500000;
                            bmfVar.j = -1;
                        } else {
                            bmfVar.m = Utilities.j(i15, 3000000, 500000);
                        }
                    } else {
                        bmfVar.m = 2000000;
                        bmfVar.j = -1;
                    }
                    StringBuilder sb2 = new StringBuilder("story bitrate, original = ");
                    sb2.append(bmfVar.j);
                    sb2.append(" => ");
                    c50.q(bmfVar.m, sb2);
                    int i16 = iArr[0][4];
                    long j14 = i16;
                    bbbVar.h0 = j14;
                    bmfVar.w = j14 * 1000;
                    float f8 = j14;
                    long j15 = ((long) (bbbVar.Z * f8)) * 1000;
                    bmfVar.a = j15;
                    long j16 = ((long) (bbbVar.a0 * f8)) * 1000;
                    bmfVar.b = j16;
                    bmfVar.r = j16 - j15;
                    bmfVar.v = bbbVar.P;
                    bmfVar.u = bbbVar.Y;
                    bmfVar.q = (long) zo6.e(i16 / 1000.0f, q, 8.0f, r2[5]);
                    bmfVar.q = Math.max(bbbVar.L.length(), bmfVar.q);
                    bmfVar.B = bbbVar.a1;
                    File file6 = bbbVar.Q0;
                    bmfVar.D = file6 == null ? null : file6.getPath();
                    j = 0;
                }
                bmfVar.S = bbbVar.a;
                bmfVar.U = bbbVar.z0;
                bmfVar.T = bbbVar.y0;
                bmfVar.c = -1L;
                wr6 wr6Var2 = bbbVar.m0;
                if (wr6Var2 != null) {
                    wr6Var = wr6Var2.clone();
                    bmfVar.I = wr6Var;
                } else {
                    wr6Var = new wr6();
                    bmfVar.I = wr6Var;
                }
                wr6Var.B = new Matrix();
                bmfVar.I.B.set(bbbVar.n0);
                bmfVar.H = bbbVar.T0;
                bmfVar.Q = Integer.valueOf(bbbVar.A0);
                bmfVar.R = Integer.valueOf(bbbVar.B0);
                bmfVar.V = true;
                bmfVar.L = bbbVar.d1;
                bmfVar.b0.clear();
                if (bbbVar.v() && !bbbVar.Y) {
                    ArrayList arrayList9 = bmfVar.N;
                    int size3 = arrayList9.size();
                    int i17 = 0;
                    while (i17 < size3) {
                        Object obj3 = arrayList9.get(i17);
                        i17++;
                        amf amfVar4 = (amf) obj3;
                        if (amfVar4.b && amfVar4.e > 0.0f && !amfVar4.c) {
                            MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo = new MediaCodecVideoConvertor.MixedSoundInfo(amfVar4.d);
                            mixedSoundInfo.volume = amfVar4.e;
                            float f9 = amfVar4.j;
                            float f10 = amfVar4.o;
                            mixedSoundInfo.audioOffset = ((long) (f9 * f10)) * 1000;
                            mixedSoundInfo.startTime = amfVar4.f * 1000;
                            mixedSoundInfo.duration = ((long) ((amfVar4.k - f9) * f10)) * 1000;
                            bmfVar.b0.add(mixedSoundInfo);
                        }
                    }
                }
                File file7 = bbbVar.o0;
                if (file7 != null) {
                    MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo2 = new MediaCodecVideoConvertor.MixedSoundInfo(file7.getAbsolutePath());
                    mixedSoundInfo2.volume = bbbVar.u0;
                    float f11 = bbbVar.s0;
                    float f12 = bbbVar.q0;
                    long j17 = ((long) (f11 * f12)) * 1000;
                    mixedSoundInfo2.audioOffset = j17;
                    if (bbbVar.K) {
                        long j18 = ((long) (bbbVar.r0 - (bbbVar.Z * bbbVar.h0))) * 1000;
                        mixedSoundInfo2.startTime = j18;
                        j5 = j18;
                        j4 = 0;
                    } else {
                        j4 = 0;
                        mixedSoundInfo2.startTime = 0L;
                        j5 = 0;
                    }
                    long j19 = j5 + j;
                    mixedSoundInfo2.startTime = j19;
                    if (j19 < j4) {
                        mixedSoundInfo2.audioOffset = j17 - j19;
                        mixedSoundInfo2.startTime = j4;
                    }
                    mixedSoundInfo2.duration = ((long) ((bbbVar.t0 - f11) * f12)) * 1000;
                    bmfVar.b0.add(mixedSoundInfo2);
                }
                String str5 = bbbVar.y;
                if (str5 != null) {
                    MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo3 = new MediaCodecVideoConvertor.MixedSoundInfo(str5);
                    mixedSoundInfo3.volume = bbbVar.G;
                    float f13 = bbbVar.E;
                    float f14 = bbbVar.C;
                    long j20 = ((long) (f13 * f14)) * 1000;
                    mixedSoundInfo3.audioOffset = j20;
                    if (bbbVar.K) {
                        long j21 = ((long) (bbbVar.D - (bbbVar.Z * bbbVar.h0))) * 1000;
                        mixedSoundInfo3.startTime = j21;
                        j3 = j21;
                        j2 = 0;
                    } else {
                        j2 = 0;
                        mixedSoundInfo3.startTime = 0L;
                        j3 = 0;
                    }
                    long j22 = j3 + j;
                    mixedSoundInfo3.startTime = j22;
                    if (j22 < j2) {
                        mixedSoundInfo3.audioOffset = j20 - j22;
                        mixedSoundInfo3.startTime = j2;
                    }
                    mixedSoundInfo3.duration = ((long) ((bbbVar.F - f13) * f14)) * 1000;
                    bmfVar.b0.add(mixedSoundInfo3);
                }
                yjfVar2.a(bmfVar);
                return;
            case 14:
                lre lreVar = (lre) this.b;
                bf bfVar = (bf) this.d;
                TLObject tLObject8 = (TLObject) this.c;
                jxb jxbVar7 = (jxb) this.e;
                try {
                    bfVar.dismiss();
                } catch (Exception e2) {
                    qe4.g(e2, true);
                }
                if (loa.d(flb.b, tLObject8)) {
                    gg7.w1(lreVar.e).O3(0);
                    return;
                }
                if (jxbVar7 == null || jxbVar7.code != -1000) {
                    String M0 = rf6.M0(2131751028, null);
                    if (jxbVar7 != null) {
                        StringBuilder l = c50.l(M0, "\n");
                        l.append(jxbVar7.text);
                        M0 = l.toString();
                    }
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(lreVar.getContext());
                    String M02 = rf6.M0(R.string.AppName, null);
                    bf bfVar2 = alertDialog$Builder2.a;
                    bfVar2.V = M02;
                    bfVar2.X = M0;
                    c50.v(null, 2131747363, alertDialog$Builder2, null);
                    return;
                }
                return;
            case 15:
                TLObject tLObject9 = (TLObject) this.c;
                yue yueVar = (yue) this.b;
                zue zueVar = (zue) this.d;
                c1d c1dVar = (c1d) this.e;
                ave.A--;
                if (tLObject9 instanceof c1d) {
                    c1d c1dVar2 = (c1d) tLObject9;
                    d1d d1dVar = c1dVar2.settings.size() > 0 ? c1dVar2.settings.get(0) : null;
                    if (yueVar == null || d1dVar == null) {
                        TLRPC.Document document = c1dVar2.document;
                        if (document != null && document.id != c1dVar.document.id) {
                            if (yueVar != null) {
                                yueVar.r = c1dVar2;
                            } else {
                                zueVar.J = c1dVar2;
                                zueVar.K = false;
                                zueVar.k0 = null;
                                zueVar.l0 = null;
                                ws7.f(zueVar.I).a(zueVar, ws7.a2);
                                ws7.f(zueVar.I).a(zueVar, ws7.b2);
                                le4 I = le4.I(zueVar.I);
                                c1d c1dVar3 = zueVar.J;
                                I.a0(c1dVar3.document, c1dVar3, 1, 1);
                            }
                        }
                    } else {
                        if (zue.a(yueVar, d1dVar)) {
                            z = false;
                        } else {
                            zue.g(yueVar, d1dVar);
                            zue zueVar2 = ave.I;
                            if (zueVar2 == zueVar && zueVar2.c0 == yueVar.a) {
                                ave.s1(false, false);
                                ave.H(a.b, false);
                                zue zueVar3 = ave.I;
                                ave.K1(zueVar3, ave.J == zueVar3, -1, null);
                            }
                            z = true;
                        }
                        ibd ibdVar = d1dVar.wallpaper;
                        yueVar.q = (ibdVar == null || (jbdVar = ibdVar.settings) == null || !jbdVar.motion) ? false : true;
                        z2 = z;
                    }
                    if (ave.A != 0) {
                        ave.B = (int) (System.currentTimeMillis() / 1000);
                        ave.x1(z2, false);
                        return;
                    }
                    return;
                }
                z2 = false;
                if (ave.A != 0) {
                }
                break;
            case 16:
                ((p71) this.b).a(ave.T0((File) this.c, (String) this.e, (String[]) this.d));
                return;
            case 17:
                a();
                return;
            case 18:
                b();
                return;
            case 19:
                ecf ecfVar = (ecf) this.b;
                z77 z77Var2 = (z77) this.c;
                d31 d31Var = (d31) this.d;
                hp2 hp2Var = (hp2) this.e;
                z77Var2.k.originalLanguage = "und";
                ecfVar.getMessagesStorage().e2(d31Var.a, z77Var2.k);
                ecfVar.U.remove(d31Var);
                hp2Var.a("und");
                return;
            case 20:
                ecf ecfVar2 = (ecf) this.b;
                e0d e0dVar2 = (e0d) this.c;
                String str6 = (String) this.e;
                qci qciVar = (qci) this.d;
                e0dVar2.detectedLng = str6;
                ecfVar2.getMessagesController().S1().k.h(e0dVar2.dialogId, e0dVar2);
                ecfVar2.S.remove(qciVar);
                return;
            case 21:
                ((TwoStepVerificationActivity) this.b).v0((byte[]) this.d, (TLObject) this.c, (byte[]) this.e);
                return;
            case 22:
                c();
                return;
            case 23:
                d();
                return;
            case 24:
                e();
                return;
            case 25:
                f();
                return;
            case 26:
                g();
                return;
            case 27:
                h();
                return;
            case 28:
                i();
                return;
            default:
                VoIPPreNotificationService.lambda$acknowledge$2((TLObject) this.c, (jxb) this.b, (Context) this.d, (Runnable) this.e);
                return;
        }
    }

    public /* synthetic */ cva(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ cva(Object obj, Object obj2, String str, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = str;
        this.d = obj3;
    }

    public /* synthetic */ cva(Object obj, Object obj2, TLObject tLObject, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = tLObject;
        this.e = obj3;
    }

    public /* synthetic */ cva(Object obj, String str, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.e = str;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ cva(TLObject tLObject, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = tLObject;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
    }
}
