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
import org.telegram.tgnet.Vector;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class fqa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ fqa(yq yqVar, String str, bvb bvbVar, TLObject tLObject) {
        this.a = (byte) 25;
        this.b = yqVar;
        this.e = str;
        this.d = bvbVar;
        this.c = tLObject;
    }

    private final void a() {
        int i;
        d0f d0fVar = (d0f) this.b;
        TLObject tLObject = (TLObject) this.c;
        String str = (String) this.e;
        bf bfVar = (bf) this.d;
        a5f a5fVar = (a5f) d0fVar.b;
        if (tLObject != null) {
            k8d k8dVar = (k8d) tLObject;
            for (int i2 = 0; i2 < k8dVar.updates.size(); i2++) {
                if (k8dVar.updates.get(i2) instanceof z4d) {
                    z4d z4dVar = (z4d) k8dVar.updates.get(i2);
                    qcc qccVar = new qcc();
                    qccVar.title = str;
                    ogc ogcVar = new ogc();
                    ogcVar.action = qccVar;
                    ogcVar.peer_id = a5fVar.getMessagesController().C1(a5fVar.a);
                    ogcVar.dialog_id = a5fVar.a;
                    ogcVar.id = z4dVar.id;
                    ogcVar.date = (int) (System.currentTimeMillis() / 1000);
                    ArrayList arrayList = new ArrayList();
                    i = ((e) a5fVar).currentAccount;
                    arrayList.add(new n57(i, ogcVar, false, false));
                    jlb O0 = a5fVar.getMessagesController().O0(Long.valueOf(-a5fVar.a));
                    yvb yvbVar = new yvb();
                    yvbVar.id = z4dVar.id;
                    long j = a5fVar.b;
                    if (j != 0) {
                        yvbVar.icon_emoji_id = j;
                        yvbVar.flags |= 1;
                    }
                    yvbVar.my = true;
                    yvbVar.topicStartMessage = ogcVar;
                    yvbVar.title = str;
                    yvbVar.top_message = ogcVar.id;
                    yvbVar.topMessage = ogcVar;
                    yvbVar.from_id = a5fVar.getMessagesController().C1(a5fVar.getUserConfig().n);
                    yvbVar.notify_settings = new imc();
                    yvbVar.icon_color = a5fVar.I;
                    ku1 ku1Var = a5fVar.H;
                    if (ku1Var != null) {
                        ku1Var.rb();
                        ku1Var.vb();
                        ku1Var.cc(arrayList, O0, ogcVar.id, 1, 1, yvbVar);
                        ku1Var.c = true;
                        ku1Var.X6();
                        ku1Var.Rd(true);
                        ku1Var.t1.n(true);
                        ku1Var.Xd();
                        ku1Var.k2.setCurrentTopic(ku1Var.b());
                        ku1Var.Ud(true);
                        ku1Var.hd(true);
                        ku1Var.M7(true);
                        ku1Var.N4(true, true);
                        ku1Var.kb();
                        a5fVar.getMessagesController().m4.r(a5fVar.a, yvbVar, true);
                        a5fVar.finishFragment();
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", -a5fVar.a);
                        bundle.putInt("message_id", 1);
                        bundle.putInt("unread_count", 0);
                        bundle.putBoolean("historyPreloaded", false);
                        ku1 ku1Var2 = new ku1(bundle);
                        ku1Var2.cc(arrayList, O0, ogcVar.id, 1, 1, yvbVar);
                        ku1Var2.c = true;
                        a5fVar.getMessagesController().m4.r(a5fVar.a, yvbVar, true);
                        a5fVar.presentFragment(ku1Var2);
                    }
                }
            }
        }
        bfVar.dismiss();
    }

    private final void b() {
        qaf qafVar = (qaf) this.b;
        bvb bvbVar = (bvb) this.d;
        TLObject tLObject = (TLObject) this.c;
        h1d h1dVar = (h1d) this.e;
        eg8 eg8Var = qafVar.x1;
        paf pafVar = qafVar.G1;
        qafVar.k1 = null;
        if (bvbVar != null && "TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(bvbVar.text)) {
            qafVar.V0();
            return;
        }
        if (tLObject instanceof vpd) {
            vpd vpdVar = (vpd) tLObject;
            if (!vpdVar.result.isEmpty() && vpdVar.result.get(0) != null && vpdVar.result.get(0).text != null) {
                qafVar.N1 = false;
                h1d L0 = qaf.L0(h1dVar, vpdVar.result.get(0));
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(L0.text);
                n57.b(valueOf, L0.entities, false, true, false, false, 0);
                qafVar.y1.setText(qafVar.M0(valueOf));
                qafVar.S0();
                pafVar.D(eg8Var);
                return;
            }
        }
        if (qafVar.N1) {
            qafVar.dismiss();
            jq7.e().k(jq7.Y4, 1, md6.M0(2131743297, null));
            return;
        }
        dja.u(null, 2131743297, new d41((FrameLayout) qafVar.b, qafVar.K0), null);
        jaf jafVar = qafVar.v1.f;
        String str = qafVar.u1;
        qafVar.t1 = str;
        jafVar.setText(qaf.H0(str, null, null));
        qafVar.S0();
        pafVar.D(eg8Var);
    }

    private final void c() {
        mef mefVar = (mef) this.b;
        TLObject tLObject = (TLObject) this.c;
        String str = (String) this.e;
        bvb bvbVar = (bvb) this.d;
        if (dja.b(xfb.b, tLObject)) {
            mefVar.j0(new qwe((Object) mefVar, (Object) str, (byte) 23));
            return;
        }
        if (bvbVar == null || bvbVar.text.startsWith("CODE_INVALID")) {
            mefVar.G0();
        } else if (!bvbVar.text.startsWith("FLOOD_WAIT")) {
            mefVar.O0(md6.M0(2131743282, null), bvbVar.text);
        } else {
            int intValue = Utilities.A(bvbVar.text).intValue();
            mefVar.O0(md6.M0(2131743282, null), md6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? md6.G(intValue, "Seconds", new Object[0]) : md6.G(intValue / 60, "Minutes", new Object[0])));
        }
    }

    private final void d() {
        sff sffVar = (sff) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        int i = sffVar.a;
        rd7.w1(i).o4(arrayList, true);
        ArrayList arrayList3 = sffVar.b;
        boolean isEmpty = arrayList3.isEmpty();
        int i2 = 0;
        while (i2 < arrayList3.size()) {
            rff rffVar = (rff) arrayList3.get(i2);
            if (rffVar == null || rffVar.a() <= 0 || hashSet.contains(Long.valueOf(rffVar.b))) {
                arrayList3.remove(i2);
                i2--;
            }
            i2++;
        }
        arrayList3.addAll(arrayList2);
        boolean isEmpty2 = arrayList3.isEmpty();
        sffVar.c = true;
        sffVar.d = false;
        if (isEmpty != isEmpty2) {
            jq7.f(i).k(jq7.g3, new Object[0]);
        }
        sffVar.e();
        if (sffVar.e) {
            sffVar.e = false;
            sffVar.d();
        }
    }

    private final void e() {
        String e;
        BufferedWriter bufferedWriter;
        ee4 ee4Var = (ee4) this.b;
        String str = (String) this.e;
        Map map = (Map) this.c;
        List list = (List) this.d;
        pg7 pg7Var = (pg7) ee4Var.b;
        AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) ee4Var.h;
        if (((String) atomicMarkableReference.getReference()) != null) {
            pg7Var.i(str, (String) atomicMarkableReference.getReference());
        }
        if (!map.isEmpty()) {
            pg7Var.h(str, map, false);
        }
        if (list.isEmpty()) {
            return;
        }
        File b = pg7Var.a.b(str, "rollouts-state");
        if (list.isEmpty()) {
            pg7.g(b, "Rollout state is empty for session: " + str);
            return;
        }
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                e = pg7.e(list);
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(b), pg7.b));
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e2) {
            e = e2;
        }
        try {
            bufferedWriter.write(e);
            bufferedWriter.flush();
            vm2.b(bufferedWriter, "Failed to close rollouts state file.");
        } catch (Exception e3) {
            e = e3;
            bufferedWriter2 = bufferedWriter;
            Log.w("FirebaseCrashlytics", "Error serializing rollouts state.", e);
            pg7.f(b);
            vm2.b(bufferedWriter2, "Failed to close rollouts state file.");
        } catch (Throwable th2) {
            th = th2;
            bufferedWriter2 = bufferedWriter;
            vm2.b(bufferedWriter2, "Failed to close rollouts state file.");
            throw th;
        }
    }

    private final void f() {
        e R;
        yq yqVar = (yq) this.b;
        String str = (String) this.e;
        bvb bvbVar = (bvb) this.d;
        TLObject tLObject = (TLObject) this.c;
        int i = yqVar.b;
        ArrayList arrayList = (ArrayList) ((HashMap) yqVar.d).remove(str);
        if (arrayList != null) {
            int i2 = 0;
            if (bvbVar == null) {
                mid midVar = (mid) tLObject;
                rd7.w1(i).o4(midVar.users, false);
                rd7.w1(i).h4(midVar.chats, false);
                hg7.c0(i).s1(midVar.users, midVar.chats, false, true);
                long G1 = n57.G1(midVar.peer);
                ((LruCache) yqVar.c).put(str, new gif(G1));
                while (i2 < arrayList.size()) {
                    ((xjf) arrayList.get(i2)).a(Long.valueOf(G1));
                    i2++;
                }
                return;
            }
            String str2 = bvbVar.text;
            if (str2 != null && "STARREF_EXPIRED".equals(str2)) {
                while (i2 < arrayList.size()) {
                    ((xjf) arrayList.get(i2)).a(Long.MAX_VALUE);
                    i2++;
                }
                return;
            }
            while (i2 < arrayList.size()) {
                ((xjf) arrayList.get(i2)).a(null);
                i2++;
            }
            String str3 = bvbVar.text;
            if (str3 == null || !str3.contains("FLOOD_WAIT") || (R = LaunchActivity.R()) == null) {
                return;
            }
            dja.u(null, 2131750605, d41.b0(R), null);
        }
    }

    private final void g() {
        yif yifVar = (yif) this.b;
        bf bfVar = (bf) this.d;
        TLObject tLObject = (TLObject) this.c;
        bvb bvbVar = (bvb) this.e;
        if (yifVar.p) {
            yifVar.p = false;
            bfVar.dismiss();
            if (!(tLObject instanceof jjd)) {
                ajf.j(yifVar.o, bvbVar != null ? bvbVar.text : null);
                return;
            }
            jjd jjdVar = (jjd) tLObject;
            ajf.b(yifVar, null, md6.M0(2131750404, null), md6.a0(null, null, 2131750405, "@" + yifVar.d, md6.a0(null, null, 2131749483, c.u(jjdVar.amount, false))), new mif(yifVar, jjdVar, (byte) 4));
        }
    }

    private final void h() {
        ((VideoAds) this.b).lambda$show$14((Context) this.c, (zvc) this.d, (uv5) this.e);
    }

    private final void i() {
        cof cofVar = (cof) this.b;
        String[] strArr = (String[]) this.c;
        String str = (String) this.e;
        j5b j5bVar = (j5b) this.d;
        if (cofVar.i != strArr) {
            return;
        }
        cofVar.j = null;
        cofVar.c();
        cof.i(str);
        if (cofVar.b == j5bVar) {
            cofVar.a(false);
        }
        cofVar.a.a();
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
        uzc uzcVar;
        char c;
        e T;
        SQLitePreparedStatement sQLitePreparedStatement;
        byte b;
        SQLitePreparedStatement sQLitePreparedStatement2;
        int i2;
        float f;
        long j;
        float f2;
        op6 op6Var;
        long j2;
        long j3;
        long j4;
        long j5;
        ArrayList arrayList;
        boolean z;
        nbd nbdVar;
        byte b2 = 8;
        char c2 = 2;
        int i3 = 1;
        r15 = true;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                bta btaVar = (bta) this.b;
                TLObject tLObject = (TLObject) this.c;
                bvd bvdVar = (bvd) this.d;
                String str = (String) this.e;
                if (tLObject instanceof csd) {
                    csd csdVar = (csd) tLObject;
                    if ((csdVar.gift instanceof kxc) && !btaVar.L && btaVar.g3 == bvdVar && TextUtils.equals(btaVar.F2, str)) {
                        rd7.w1(btaVar.a).o4(csdVar.users, false);
                        rd7.w1(btaVar.a).h4(csdVar.chats, false);
                        kxc kxcVar = (kxc) csdVar.gift;
                        c.T(bvdVar.gift, kxcVar);
                        bvdVar.gift = kxcVar;
                        btaVar.p2(str, kxcVar, btaVar.D2);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                bta btaVar2 = (bta) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                y9a y9aVar = (y9a) this.d;
                bvb bvbVar = (bvb) this.e;
                if (!(tLObject2 instanceof uld)) {
                    w31 Z = btaVar2.j().Z(bvbVar);
                    Z.u = true;
                    Z.j();
                    return;
                }
                uld uldVar = (uld) tLObject2;
                rd7.w1(btaVar2.a).o4(uldVar.users, false);
                rd7.w1(btaVar2.a).h4(uldVar.chats, false);
                rd7.w1(btaVar2.a).g4(uldVar.full_chat);
                if (uldVar.full_chat.stargifts_available) {
                    y9aVar.run();
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, btaVar2.K0, btaVar2.getContext());
                alertDialog$Builder.a.V = md6.M0(2131750140, null);
                alertDialog$Builder.a.X = md6.M0(2131750141, null);
                b50.v(null, 2131747363, alertDialog$Builder, null);
                return;
            case 2:
                bta btaVar3 = (bta) this.b;
                bvb bvbVar2 = (bvb) this.d;
                TLObject tLObject3 = (TLObject) this.c;
                i4c i4cVar = (i4c) this.e;
                if (bvbVar2 != null || !(tLObject3 instanceof k8d)) {
                    btaVar3.j().f0(bvbVar2, false);
                    return;
                }
                btaVar3.o2 = true;
                btaVar3.w3 = null;
                btaVar3.Z0(i4cVar, (k8d) tLObject3, new opa(btaVar3, (byte) 11));
                Utilities.d.b(new npa(btaVar3, tLObject3, b2));
                return;
            case 3:
                bta btaVar4 = (bta) this.b;
                n57 n57Var = (n57) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                cwc cwcVar = (cwc) this.e;
                btaVar4.p3 = true;
                btaVar4.m2(n57Var, null);
                btaVar4.E2(0, true, null);
                gk4 gk4Var = btaVar4.U1;
                if (gk4Var != null) {
                    gk4Var.c(true);
                }
                nva.v(btaVar4.a, false).L();
                eva D = nva.v(btaVar4.a, false).D(yhf.h(btaVar4.a).e(), false);
                if (D != null) {
                    D.m(arrayList2, cwcVar);
                    return;
                }
                return;
            case 4:
                dsa dsaVar = (dsa) this.b;
                cwc cwcVar2 = (cwc) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                Runnable runnable = (Runnable) this.e;
                xo xoVar = dsaVar.L;
                dsaVar.m0 = false;
                if (cwcVar2 != null) {
                    pm.h3(runnable);
                    return;
                }
                p39 p39Var = dsaVar.q0;
                if (p39Var != null) {
                    p39Var.d();
                    pm.i3(new hja((byte) 5), 750L);
                }
                dsaVar.U.animate().alpha(0.0f).start();
                dsaVar.W.animate().alpha(1.0f).start();
                dsaVar.K.animate().alpha(1.0f).start();
                dsaVar.V.animate().alpha(0.0f).start();
                dsaVar.T.animate().alpha(1.0f).start();
                dsaVar.Q.setText(pm.X2(md6.G(arrayList3.size(), "GiftCraftFailedText", new Object[0])));
                xoVar.setText(md6.M0(2131749661, null));
                xoVar.setTranslationY(pm.M(6.0f));
                dsaVar.M.setAlpha(0.0f);
                if (dsaVar.S != null) {
                    int i4 = 0;
                    while (true) {
                        b05[] b05VarArr = dsaVar.S;
                        if (i4 < b05VarArr.length) {
                            pm.F2(b05VarArr[i4]);
                            i4++;
                        } else {
                            dsaVar.S = null;
                        }
                    }
                }
                dsaVar.S = new b05[arrayList3.size()];
                int i5 = 0;
                while (i5 < arrayList3.size()) {
                    cwc cwcVar3 = (cwc) arrayList3.get(i5);
                    b05 b05Var = new b05(dsaVar.d0, dsaVar.a, dsaVar.getContext());
                    b05Var.h(cwcVar3, false, false, false, false, true);
                    b05Var.y.setVisibility(8);
                    b05Var.setRibbonColor(-3065286);
                    vf0 vf0Var = b05Var.H;
                    FrameLayout.LayoutParams e = f2i.e(42, 42, 17);
                    b05Var.I = e;
                    vf0Var.setLayoutParams(e);
                    int i6 = i5 + 1;
                    boolean z3 = i6 >= arrayList3.size();
                    LinearLayout linearLayout = dsaVar.R;
                    dsaVar.S[i5] = b05Var;
                    linearLayout.addView(b05Var, f2i.q(74, 74, 0.0f, 51, 0, 0, z3 ? 0 : 6, 0));
                    i5 = i6;
                }
                return;
            case 5:
                yya yyaVar = (yya) this.b;
                el1 el1Var = (el1) this.c;
                String str2 = (String) this.e;
                py pyVar = (py) this.d;
                tza tzaVar = yyaVar.x;
                if (el1Var != null) {
                    tzaVar.Y.q(str2, el1Var);
                    if (!pyVar.b && (i = pyVar.a) >= 0) {
                        View m = tzaVar.X.m(i);
                        if (m instanceof yya) {
                            yyaVar.r.e = el1Var;
                            yya yyaVar2 = (yya) m;
                            yyaVar2.b.x0.d(false, false);
                            yyaVar2.g(false);
                        }
                    }
                }
                tzaVar.i0();
                return;
            case 6:
                hza hzaVar = (hza) this.b;
                el1 el1Var2 = (el1) this.c;
                String str3 = (String) this.e;
                pjf pjfVar = (pjf) this.d;
                hzaVar.k = false;
                hzaVar.d = el1Var2;
                hzaVar.g = str3;
                gza gzaVar = (gza) pjfVar.run();
                if (gzaVar != null) {
                    gzaVar.e(hzaVar, true);
                    return;
                }
                return;
            case 7:
                e1b e1bVar = (e1b) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                c1b c1bVar = (c1b) this.d;
                bvb bvbVar3 = (bvb) this.e;
                if (!(tLObject4 instanceof kec)) {
                    e1bVar.i();
                    e1bVar.n(bvbVar3);
                    return;
                } else {
                    kec kecVar = (kec) tLObject4;
                    c1bVar.e = ut6.d0(kecVar.document, c1bVar.c);
                    c1bVar.f = kecVar;
                    e1bVar.b();
                    return;
                }
            case 8:
                e1b e1bVar2 = (e1b) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                rc8 rc8Var = (rc8) this.d;
                b1b b1bVar = (b1b) this.e;
                e1bVar2.K = true;
                e1bVar2.L = (b1b[]) arrayList4.toArray(new b1b[0]);
                rc8Var.a(b1bVar);
                return;
            case 9:
                sd8 sd8Var = (sd8) this.b;
                bvb bvbVar4 = (bvb) this.d;
                TLObject tLObject5 = (TLObject) this.c;
                o9e o9eVar = (o9e) this.e;
                sd8Var.Y1 = 0;
                if (bvbVar4 != null || !(tLObject5 instanceof Vector)) {
                    sk.c0(sd8Var.a, bvbVar4, sd8Var.E1, o9eVar, new Object[0]);
                    sd8Var.dismiss();
                    return;
                }
                Vector vector = (Vector) tLObject5;
                if (vector.objects.isEmpty()) {
                    sd8Var.dismiss();
                    return;
                }
                if (vector.objects.size() == 1) {
                    vzc vzcVar = (vzc) vector.objects.get(0);
                    k5c k5cVar = new k5c();
                    sd8Var.O1 = k5cVar;
                    uzc uzcVar2 = vzcVar.set;
                    k5cVar.id = uzcVar2.id;
                    k5cVar.access_hash = uzcVar2.access_hash;
                    sd8Var.H0();
                    return;
                }
                ArrayList arrayList5 = new ArrayList();
                sd8Var.P1 = arrayList5;
                arrayList5.addAll(vector.objects);
                sd8Var.l1.setLayoutParams(f2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
                sd8Var.p1.setVisibility(8);
                sd8Var.C1[0].setVisibility(8);
                sd8Var.m1.f();
                return;
            case 10:
                i2b i2bVar = (i2b) this.b;
                bvb bvbVar5 = (bvb) this.d;
                TLObject tLObject6 = (TLObject) this.c;
                ut6 ut6Var = (ut6) this.e;
                i2bVar.Y1 = 0;
                if (bvbVar5 != null) {
                    i2bVar.dismiss();
                    e eVar = i2bVar.E1;
                    if (eVar != null) {
                        dja.u(null, 2131754378, d41.b0(eVar), null);
                        return;
                    }
                    return;
                }
                ye8 ye8Var = new ye8(i2bVar, (byte) 3);
                ye8Var.addTarget(i2bVar.b);
                TransitionManager.beginDelayedTransition(i2bVar.c, ye8Var);
                i2bVar.q1.setVisibility(0);
                jpd jpdVar = (jpd) tLObject6;
                i2bVar.L1 = jpdVar;
                ut6Var.N1(jpdVar, false);
                jpd jpdVar2 = i2bVar.L1;
                if (jpdVar2 != null && jpdVar2.documents.isEmpty()) {
                    i2bVar.dismiss();
                    return;
                }
                jpd jpdVar3 = i2bVar.L1;
                i2bVar.a2 = (jpdVar3 == null || (uzcVar = jpdVar3.set) == null || uzcVar.masks) ? false : true;
                i2bVar.z0();
                ut6Var.t1(i2bVar.L1);
                i2bVar.R0();
                i2bVar.P0();
                i2bVar.O0();
                i2bVar.m1.f();
                return;
            case 11:
                c3b c3bVar = (c3b) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                xjf xjfVar = (xjf) this.d;
                bvb bvbVar6 = (bvb) this.e;
                c3bVar.i = false;
                if (tLObject7 instanceof g0d) {
                    h3b a = h3b.a((g0d) tLObject7);
                    c3bVar.h.add(a);
                    c3bVar.g(true);
                    xjfVar.a(a);
                    return;
                }
                if (bvbVar6 == null || (T = LaunchActivity.T()) == null) {
                    c = 0;
                } else {
                    c = 0;
                    d41.b0(T).f0(bvbVar6, false);
                }
                jq7 f3 = jq7.f(c3bVar.a);
                Object[] objArr = new Object[2];
                objArr[c] = Long.valueOf(c3bVar.b);
                objArr[1] = c3bVar;
                f3.k(jq7.p3, objArr);
                return;
            case 12:
                int i7 = 5;
                int i8 = 4;
                int i9 = 3;
                g3b g3bVar = (g3b) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                hg7 hg7Var = (hg7) this.d;
                ArrayList arrayList7 = (ArrayList) this.e;
                int i10 = g3bVar.f;
                StringBuilder sb = new StringBuilder("StoriesList ");
                byte b3 = g3bVar.e;
                sb.append((int) b3);
                sb.append("{");
                long j6 = g3bVar.d;
                sb.append(j6);
                sb.append("} saveCache {");
                sb.append(o3b.k0(arrayList6));
                s98.q("}", sb);
                try {
                    SQLiteDatabase sQLiteDatabase = hg7Var.b;
                    SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("REPLACE INTO profile_stories VALUES(?, ?, ?, ?, ?, ?)");
                    try {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("DELETE FROM profile_stories_albums_links WHERE dialog_id = " + j6 + " AND album_id = " + i10).stepThis().dispose();
                        sQLitePreparedStatement = sQLiteDatabase.executeFast("REPLACE INTO profile_stories_albums_links VALUES(?, ?, ?, ?)");
                        int i11 = 0;
                        while (i11 < arrayList6.size()) {
                            try {
                                i0d i0dVar = ((n57) arrayList6.get(i11)).l;
                                if (i0dVar == null) {
                                    i2 = i8;
                                } else {
                                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(i0dVar.getObjectSize());
                                    i0dVar.serializeToStream(nativeByteBuffer);
                                    executeFast.requery();
                                    executeFast.bindLong(i3, j6);
                                    executeFast.bindInteger(2, i0dVar.id);
                                    executeFast.bindByteBuffer(i9, nativeByteBuffer);
                                    executeFast.bindInteger(i8, b3);
                                    executeFast.bindInteger(i7, g3bVar.m.contains(Integer.valueOf(i0dVar.id)) ? 1 : 0);
                                    executeFast.bindInteger(6, arrayList7.indexOf(Integer.valueOf(i0dVar.id)) + 1);
                                    executeFast.step();
                                    nativeByteBuffer.reuse();
                                    sQLitePreparedStatement.requery();
                                    sQLitePreparedStatement.bindLong(i3, j6);
                                    sQLitePreparedStatement.bindInteger(2, i10);
                                    sQLitePreparedStatement.bindInteger(3, i0dVar.id);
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
                                    hg7Var.p(th, b);
                                    pm.h3(new d3b(g3bVar, b));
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
                pm.h3(new d3b(g3bVar, b));
                return;
            case 13:
                s5b s5bVar = (s5b) this.b;
                String str4 = (String) this.e;
                int[][] iArr = (int[][]) this.c;
                xjf xjfVar2 = (xjf) this.d;
                s5bVar.getClass();
                bmf bmfVar = new bmf();
                bmfVar.K = true;
                bmfVar.a0 = s5bVar.c1;
                bmfVar.h = s5bVar.k0;
                bmfVar.i = s5bVar.l0;
                bmfVar.k = s5bVar.i0;
                bmfVar.l = s5bVar.j0;
                File file = s5bVar.P0;
                bmfVar.C = file == null ? null : file.getPath();
                File file2 = s5bVar.W0;
                bmfVar.E = file2 == null ? null : file2.getPath();
                File file3 = s5bVar.X0;
                bmfVar.F = file3 == null ? null : file3.getPath();
                File file4 = s5bVar.Y0;
                bmfVar.G = file4 == null ? null : file4.getPath();
                int q = MediaController.q(bmfVar.k, bmfVar.l, bmfVar.m, true);
                float f4 = 8.0f;
                if (!s5bVar.K || str4 == null || s5bVar.v()) {
                    File file5 = s5bVar.Z0;
                    if (file5 != null) {
                        bmfVar.o = file5.getAbsolutePath();
                    } else {
                        bmfVar.o = str4;
                    }
                    bmfVar.J = true;
                    bmfVar.M = s5bVar.S;
                    if (s5bVar.v()) {
                        int i12 = 0;
                        boolean z4 = false;
                        while (i12 < s5bVar.T.size()) {
                            s5b s5bVar2 = (s5b) s5bVar.T.get(i12);
                            if (s5bVar2.K) {
                                s5bVar2.k0 = Math.max(s5bVar2.k0, iArr[i12][1]);
                                s5bVar2.l0 = Math.max(s5bVar2.l0, iArr[i12][c2]);
                                f2 = f4;
                                s5bVar2.h0 = Math.max(s5bVar2.h0, iArr[i12][4]);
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
                        ArrayList a2 = amf.a(s5bVar);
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
                                s5bVar.h0 = j9;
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
                                bmfVar.q = (long) (((s5bVar.h0 / 1000.0f) * q) / f);
                                bmfVar.B = null;
                            }
                        } else {
                            long j10 = s5bVar.S0;
                            s5bVar.h0 = j10;
                            bmfVar.w = j10;
                            bmfVar.r = j10;
                        }
                    } else {
                        f = 8.0f;
                        if (s5bVar.o0 != null) {
                            long j11 = (long) ((s5bVar.t0 - s5bVar.s0) * s5bVar.q0);
                            s5bVar.h0 = j11;
                            bmfVar.w = j11;
                            bmfVar.r = j11;
                        } else if (s5bVar.y != null) {
                            long j12 = (long) ((s5bVar.F - s5bVar.E) * s5bVar.C);
                            s5bVar.h0 = j12;
                            bmfVar.w = j12;
                            bmfVar.r = j12;
                        } else {
                            long j13 = s5bVar.S0;
                            s5bVar.h0 = j13;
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
                    bmfVar.q = (long) (((s5bVar.h0 / 1000.0f) * q) / f);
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
                    if (B >= 1000000 || (arrayList = s5bVar.T0) == null || arrayList.isEmpty()) {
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
                    b50.q(bmfVar.m, sb2);
                    int i16 = iArr[0][4];
                    long j14 = i16;
                    s5bVar.h0 = j14;
                    bmfVar.w = j14 * 1000;
                    float f8 = j14;
                    long j15 = ((long) (s5bVar.Z * f8)) * 1000;
                    bmfVar.a = j15;
                    long j16 = ((long) (s5bVar.a0 * f8)) * 1000;
                    bmfVar.b = j16;
                    bmfVar.r = j16 - j15;
                    bmfVar.v = s5bVar.P;
                    bmfVar.u = s5bVar.Y;
                    bmfVar.q = (long) tm6.f(i16 / 1000.0f, q, 8.0f, r2[5]);
                    bmfVar.q = Math.max(s5bVar.L.length(), bmfVar.q);
                    bmfVar.B = s5bVar.a1;
                    File file6 = s5bVar.Q0;
                    bmfVar.D = file6 == null ? null : file6.getPath();
                    j = 0;
                }
                bmfVar.S = s5bVar.a;
                bmfVar.U = s5bVar.z0;
                bmfVar.T = s5bVar.y0;
                bmfVar.c = -1L;
                op6 op6Var2 = s5bVar.m0;
                if (op6Var2 != null) {
                    op6Var = op6Var2.clone();
                    bmfVar.I = op6Var;
                } else {
                    op6Var = new op6();
                    bmfVar.I = op6Var;
                }
                op6Var.B = new Matrix();
                bmfVar.I.B.set(s5bVar.n0);
                bmfVar.H = s5bVar.T0;
                bmfVar.Q = Integer.valueOf(s5bVar.A0);
                bmfVar.R = Integer.valueOf(s5bVar.B0);
                bmfVar.V = true;
                bmfVar.L = s5bVar.d1;
                bmfVar.b0.clear();
                if (s5bVar.v() && !s5bVar.Y) {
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
                File file7 = s5bVar.o0;
                if (file7 != null) {
                    MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo2 = new MediaCodecVideoConvertor.MixedSoundInfo(file7.getAbsolutePath());
                    mixedSoundInfo2.volume = s5bVar.u0;
                    float f11 = s5bVar.s0;
                    float f12 = s5bVar.q0;
                    long j17 = ((long) (f11 * f12)) * 1000;
                    mixedSoundInfo2.audioOffset = j17;
                    if (s5bVar.K) {
                        long j18 = ((long) (s5bVar.r0 - (s5bVar.Z * s5bVar.h0))) * 1000;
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
                    mixedSoundInfo2.duration = ((long) ((s5bVar.t0 - f11) * f12)) * 1000;
                    bmfVar.b0.add(mixedSoundInfo2);
                }
                String str5 = s5bVar.y;
                if (str5 != null) {
                    MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo3 = new MediaCodecVideoConvertor.MixedSoundInfo(str5);
                    mixedSoundInfo3.volume = s5bVar.G;
                    float f13 = s5bVar.E;
                    float f14 = s5bVar.C;
                    long j20 = ((long) (f13 * f14)) * 1000;
                    mixedSoundInfo3.audioOffset = j20;
                    if (s5bVar.K) {
                        long j21 = ((long) (s5bVar.D - (s5bVar.Z * s5bVar.h0))) * 1000;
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
                    mixedSoundInfo3.duration = ((long) ((s5bVar.F - f13) * f14)) * 1000;
                    bmfVar.b0.add(mixedSoundInfo3);
                }
                xjfVar2.a(bmfVar);
                return;
            case 14:
                qre qreVar = (qre) this.b;
                bf bfVar = (bf) this.d;
                TLObject tLObject8 = (TLObject) this.c;
                bvb bvbVar7 = (bvb) this.e;
                try {
                    bfVar.dismiss();
                } catch (Exception e2) {
                    xc4.g(e2, true);
                }
                if (dja.b(xfb.b, tLObject8)) {
                    rd7.w1(qreVar.e).O3(0);
                    return;
                }
                if (bvbVar7 == null || bvbVar7.code != -1000) {
                    String M0 = md6.M0(2131751028, null);
                    if (bvbVar7 != null) {
                        StringBuilder l = b50.l(M0, "\n");
                        l.append(bvbVar7.text);
                        M0 = l.toString();
                    }
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(qreVar.getContext());
                    String M02 = md6.M0(R.string.AppName, null);
                    bf bfVar2 = alertDialog$Builder2.a;
                    bfVar2.V = M02;
                    bfVar2.X = M0;
                    b50.v(null, 2131747363, alertDialog$Builder2, null);
                    return;
                }
                return;
            case 15:
                TLObject tLObject9 = (TLObject) this.c;
                cve cveVar = (cve) this.b;
                dve dveVar = (dve) this.d;
                i1d i1dVar = (i1d) this.e;
                eve.A--;
                if (tLObject9 instanceof i1d) {
                    i1d i1dVar2 = (i1d) tLObject9;
                    j1d j1dVar = i1dVar2.settings.size() > 0 ? i1dVar2.settings.get(0) : null;
                    if (cveVar == null || j1dVar == null) {
                        dsb dsbVar = i1dVar2.document;
                        if (dsbVar != null && dsbVar.id != i1dVar.document.id) {
                            if (cveVar != null) {
                                cveVar.r = i1dVar2;
                            } else {
                                dveVar.J = i1dVar2;
                                dveVar.K = false;
                                dveVar.k0 = null;
                                dveVar.l0 = null;
                                jq7.f(dveVar.I).a(dveVar, jq7.a2);
                                jq7.f(dveVar.I).a(dveVar, jq7.b2);
                                sc4 I = sc4.I(dveVar.I);
                                i1d i1dVar3 = dveVar.J;
                                I.a0(i1dVar3.document, i1dVar3, 1, 1);
                            }
                        }
                    } else {
                        if (dve.a(cveVar, j1dVar)) {
                            z = false;
                        } else {
                            dve.g(cveVar, j1dVar);
                            dve dveVar2 = eve.I;
                            if (dveVar2 == dveVar && dveVar2.c0 == cveVar.a) {
                                eve.s1(false, false);
                                eve.H(a.b, false);
                                dve dveVar3 = eve.I;
                                eve.K1(dveVar3, eve.J == dveVar3, -1, null);
                            }
                            z = true;
                        }
                        mbd mbdVar = j1dVar.wallpaper;
                        cveVar.q = (mbdVar == null || (nbdVar = mbdVar.settings) == null || !nbdVar.motion) ? false : true;
                        z2 = z;
                    }
                    if (eve.A != 0) {
                        eve.B = (int) (System.currentTimeMillis() / 1000);
                        eve.x1(z2, false);
                        return;
                    }
                    return;
                }
                z2 = false;
                if (eve.A != 0) {
                }
                break;
            case 16:
                ((j71) this.b).a(eve.T0((File) this.c, (String) this.e, (String[]) this.d));
                return;
            case 17:
                a();
                return;
            case 18:
                b();
                return;
            case 19:
                fcf fcfVar = (fcf) this.b;
                n57 n57Var2 = (n57) this.c;
                y21 y21Var = (y21) this.d;
                lo2 lo2Var = (lo2) this.e;
                n57Var2.k.originalLanguage = "und";
                fcfVar.getMessagesStorage().e2(y21Var.a, n57Var2.k);
                fcfVar.U.remove(y21Var);
                lo2Var.a("und");
                return;
            case 20:
                fcf fcfVar2 = (fcf) this.b;
                i0d i0dVar2 = (i0d) this.c;
                String str6 = (String) this.e;
                kci kciVar = (kci) this.d;
                i0dVar2.detectedLng = str6;
                fcfVar2.getMessagesController().S1().k.h(i0dVar2.dialogId, i0dVar2);
                fcfVar2.S.remove(kciVar);
                return;
            case 21:
                ((TwoStepVerificationActivity) this.b).w0((byte[]) this.d, (TLObject) this.c, (byte[]) this.e);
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
                VoIPPreNotificationService.lambda$acknowledge$2((TLObject) this.c, (bvb) this.b, (Context) this.d, (Runnable) this.e);
                return;
        }
    }

    public /* synthetic */ fqa(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ fqa(Object obj, Object obj2, String str, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = str;
        this.d = obj3;
    }

    public /* synthetic */ fqa(Object obj, Object obj2, TLObject tLObject, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = tLObject;
        this.e = obj3;
    }

    public /* synthetic */ fqa(Object obj, String str, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.e = str;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ fqa(TLObject tLObject, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = tLObject;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
    }
}
