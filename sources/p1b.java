// default package

import android.content.Context;
import android.graphics.Matrix;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.transition.TransitionManager;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class p1b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ p1b(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    private final void a() {
        int i;
        yve yveVar = (yve) this.b;
        TLObject tLObject = (TLObject) this.c;
        String str = (String) this.d;
        ze zeVar = (ze) this.e;
        cwe cweVar = yveVar.a;
        if (tLObject != null) {
            y1d y1dVar = (y1d) tLObject;
            for (int i2 = 0; i2 < y1dVar.updates.size(); i2++) {
                if (y1dVar.updates.get(i2) instanceof nyc) {
                    nyc nycVar = (nyc) y1dVar.updates.get(i2);
                    qhc qhcVar = new qhc();
                    qhcVar.title = str;
                    TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                    tL_messageService.action = qhcVar;
                    tL_messageService.peer_id = cweVar.getMessagesController().C1(cweVar.a);
                    tL_messageService.dialog_id = cweVar.a;
                    tL_messageService.id = nycVar.id;
                    tL_messageService.date = (int) (System.currentTimeMillis() / 1000);
                    ArrayList arrayList = new ArrayList();
                    i = ((e) cweVar).currentAccount;
                    arrayList.add(new dc7(i, tL_messageService, false, false));
                    bxb O0 = cweVar.getMessagesController().O0(Long.valueOf(-cweVar.a));
                    TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                    tL_forumTopic.id = nycVar.id;
                    long j = cweVar.b;
                    if (j != 0) {
                        tL_forumTopic.icon_emoji_id = j;
                        tL_forumTopic.flags |= 1;
                    }
                    tL_forumTopic.my = true;
                    tL_forumTopic.flags |= 2;
                    tL_forumTopic.topicStartMessage = tL_messageService;
                    tL_forumTopic.title = str;
                    tL_forumTopic.top_message = tL_messageService.id;
                    tL_forumTopic.topMessage = tL_messageService;
                    tL_forumTopic.from_id = cweVar.getMessagesController().C1(cweVar.getUserConfig().n);
                    tL_forumTopic.notify_settings = new alc();
                    tL_forumTopic.icon_color = cweVar.I;
                    yv1 yv1Var = cweVar.H;
                    if (yv1Var != null) {
                        yv1Var.rb();
                        yv1Var.vb();
                        yv1Var.cc(arrayList, O0, tL_messageService.id, 1, 1, tL_forumTopic);
                        yv1Var.c = true;
                        yv1Var.X6();
                        yv1Var.Rd(true);
                        yv1Var.t1.n(true);
                        yv1Var.Xd();
                        yv1Var.k2.setCurrentTopic(yv1Var.b());
                        yv1Var.Ud(true);
                        yv1Var.hd(true);
                        yv1Var.M7(true);
                        yv1Var.N4(true, true);
                        yv1Var.kb();
                        cweVar.getMessagesController().m4.r(cweVar.a, tL_forumTopic, true);
                        cweVar.finishFragment();
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", -cweVar.a);
                        bundle.putInt("message_id", 1);
                        bundle.putInt("unread_count", 0);
                        bundle.putBoolean("historyPreloaded", false);
                        yv1 yv1Var2 = new yv1(bundle);
                        yv1Var2.cc(arrayList, O0, tL_messageService.id, 1, 1, tL_forumTopic);
                        yv1Var2.c = true;
                        cweVar.getMessagesController().m4.r(cweVar.a, tL_forumTopic, true);
                        cweVar.presentFragment(yv1Var2);
                    }
                }
            }
        }
        zeVar.dismiss();
    }

    private final void b() {
        h2f h2fVar = (h2f) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.e;
        sn8 sn8Var = h2fVar.x1;
        g2f g2fVar = h2fVar.G1;
        h2fVar.k1 = null;
        if (tL_error != null && "TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error.text)) {
            h2fVar.V0();
            return;
        }
        if (tLObject instanceof chd) {
            chd chdVar = (chd) tLObject;
            if (!chdVar.result.isEmpty() && chdVar.result.get(0) != null && chdVar.result.get(0).text != null) {
                h2fVar.N1 = false;
                TLRPC.TL_textWithEntities L0 = h2f.L0(tL_textWithEntities, chdVar.result.get(0));
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(L0.text);
                dc7.b(valueOf, L0.entities, false, true, false, false, 0);
                h2fVar.y1.setText(h2fVar.M0(valueOf));
                h2fVar.S0();
                g2fVar.D(sn8Var);
                return;
            }
        }
        if (h2fVar.N1) {
            h2fVar.dismiss();
            ex7.e().k(ex7.Y4, 1, fj6.M0(2131743361, null));
            return;
        }
        mob.w(null, 2131743361, new v41((FrameLayout) h2fVar.b, h2fVar.K0), null);
        a2f a2fVar = h2fVar.v1.f;
        String str = h2fVar.u1;
        h2fVar.t1 = str;
        a2fVar.setText(h2f.H0(str, null, null));
        h2fVar.S0();
        g2fVar.D(sn8Var);
    }

    private final void c() {
        i6f i6fVar = (i6f) this.b;
        TLObject tLObject = (TLObject) this.c;
        String str = (String) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        if (mob.d(psb.b, tLObject)) {
            i6fVar.l0(new lne((Object) i6fVar, (Object) str, (byte) 23));
            return;
        }
        if (tL_error == null || tL_error.text.startsWith("CODE_INVALID")) {
            i6fVar.G0();
        } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
            i6fVar.O0(fj6.M0(2131743346, null), tL_error.text);
        } else {
            int intValue = Utilities.A(tL_error.text).intValue();
            i6fVar.O0(fj6.M0(2131743346, null), fj6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? fj6.G(intValue, "Seconds", new Object[0]) : fj6.G(intValue / 60, "Minutes", new Object[0])));
        }
    }

    private final void d() {
        o7f o7fVar = (o7f) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        int i = o7fVar.a;
        mk7.w1(i).o4(arrayList, true);
        ArrayList arrayList3 = o7fVar.b;
        boolean isEmpty = arrayList3.isEmpty();
        int i2 = 0;
        while (i2 < arrayList3.size()) {
            n7f n7fVar = (n7f) arrayList3.get(i2);
            if (n7fVar == null || n7fVar.a() <= 0 || hashSet.contains(Long.valueOf(n7fVar.b))) {
                arrayList3.remove(i2);
                i2--;
            }
            i2++;
        }
        arrayList3.addAll(arrayList2);
        boolean isEmpty2 = arrayList3.isEmpty();
        o7fVar.c = true;
        o7fVar.d = false;
        if (isEmpty != isEmpty2) {
            ex7.f(i).k(ex7.g3, new Object[0]);
        }
        o7fVar.e();
        if (o7fVar.e) {
            o7fVar.e = false;
            o7fVar.d();
        }
    }

    private final void e() {
        String e;
        BufferedWriter bufferedWriter;
        bi4 bi4Var = (bi4) this.b;
        String str = (String) this.c;
        Map map = (Map) this.d;
        List list = (List) this.e;
        kn7 kn7Var = (kn7) bi4Var.b;
        AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) bi4Var.h;
        if (((String) atomicMarkableReference.getReference()) != null) {
            kn7Var.i(str, (String) atomicMarkableReference.getReference());
        }
        if (!map.isEmpty()) {
            kn7Var.h(str, map, false);
        }
        if (list.isEmpty()) {
            return;
        }
        File b = kn7Var.a.b(str, "rollouts-state");
        if (list.isEmpty()) {
            kn7.g(b, "Rollout state is empty for session: " + str);
            return;
        }
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                e = kn7.e(list);
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(b), kn7.b));
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e2) {
            e = e2;
        }
        try {
            bufferedWriter.write(e);
            bufferedWriter.flush();
            fp2.b(bufferedWriter, "Failed to close rollouts state file.");
        } catch (Exception e3) {
            e = e3;
            bufferedWriter2 = bufferedWriter;
            Log.w("FirebaseCrashlytics", "Error serializing rollouts state.", e);
            kn7.f(b);
            fp2.b(bufferedWriter2, "Failed to close rollouts state file.");
        } catch (Throwable th2) {
            th = th2;
            bufferedWriter2 = bufferedWriter;
            fp2.b(bufferedWriter2, "Failed to close rollouts state file.");
            throw th;
        }
    }

    private final void f() {
        e R;
        eaf eafVar = (eaf) this.b;
        String str = (String) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        TLObject tLObject = (TLObject) this.e;
        int i = eafVar.a;
        ArrayList arrayList = (ArrayList) eafVar.c.remove(str);
        if (arrayList != null) {
            int i2 = 0;
            if (tL_error == null) {
                fad fadVar = (fad) tLObject;
                mk7.w1(i).o4(fadVar.users, false);
                mk7.w1(i).h4(fadVar.chats, false);
                cn7.c0(i).s1(fadVar.users, fadVar.chats, false, true);
                long G1 = dc7.G1(fadVar.peer);
                eafVar.b.put(str, new daf(G1));
                while (i2 < arrayList.size()) {
                    ((ubf) arrayList.get(i2)).a(Long.valueOf(G1));
                    i2++;
                }
                return;
            }
            String str2 = tL_error.text;
            if (str2 != null && "STARREF_EXPIRED".equals(str2)) {
                while (i2 < arrayList.size()) {
                    ((ubf) arrayList.get(i2)).a(Long.MAX_VALUE);
                    i2++;
                }
                return;
            }
            while (i2 < arrayList.size()) {
                ((ubf) arrayList.get(i2)).a(null);
                i2++;
            }
            String str3 = tL_error.text;
            if (str3 == null || !str3.contains("FLOOD_WAIT") || (R = LaunchActivity.R()) == null) {
                return;
            }
            mob.w(null, 2131750605, v41.b0(R), null);
        }
    }

    private final void g() {
        waf wafVar = (waf) this.b;
        ze zeVar = (ze) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        if (wafVar.p) {
            wafVar.p = false;
            zeVar.dismiss();
            if (!(tLObject instanceof cbd)) {
                yaf.j(wafVar.o, tL_error != null ? tL_error.text : null);
                return;
            }
            cbd cbdVar = (cbd) tLObject;
            yaf.b(wafVar, null, fj6.M0(2131750404, null), fj6.a0(null, null, 2131750405, "@" + wafVar.d, fj6.a0(null, null, 2131749483, c.u(cbdVar.amount, false))), new jaf(wafVar, cbdVar, (byte) 4));
        }
    }

    private final void h() {
        bgf bgfVar = (bgf) this.b;
        String[] strArr = (String[]) this.c;
        String str = (String) this.d;
        uhb uhbVar = (uhb) this.e;
        if (bgfVar.i != strArr) {
            return;
        }
        bgfVar.j = null;
        bgfVar.c();
        bgf.i(str);
        if (bgfVar.b == uhbVar) {
            bgfVar.a(false);
        }
        bgfVar.a.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:268:0x06bf A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:270:0x06c4 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v23, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v69 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        TLRPC.StickerSet stickerSet;
        char c;
        e T;
        boolean z;
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLitePreparedStatement sQLitePreparedStatement2;
        byte b;
        ArrayList arrayList;
        int i2;
        float f;
        long j;
        float f2;
        tv6 tv6Var;
        long j2;
        long j3;
        long j4;
        long j5;
        ArrayList arrayList2;
        boolean z2;
        n4d n4dVar;
        char c2 = 2;
        char c3 = 1;
        r10 = true;
        boolean z3 = true;
        switch (this.a) {
            case 0:
                v4b v4bVar = (v4b) this.b;
                boolean[] zArr = (boolean[]) this.c;
                xrc xrcVar = (xrc) this.d;
                s61[] s61VarArr = (s61[]) this.e;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                TL_stars.StarGift q1 = v4bVar.q1();
                h15.c(v4bVar.a).j(q1.gift_id, new yv0(v4bVar, q1, xrcVar, s61VarArr, zArr, (byte) 8));
                return;
            case 1:
                v4b v4bVar2 = (v4b) this.b;
                TLObject tLObject = (TLObject) this.c;
                uka ukaVar = (uka) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                if (!(tLObject instanceof jdd)) {
                    o41 Z = v4bVar2.i().Z(tL_error);
                    Z.u = true;
                    Z.j();
                    return;
                }
                jdd jddVar = (jdd) tLObject;
                mk7.w1(v4bVar2.a).o4(jddVar.users, false);
                mk7.w1(v4bVar2.a).h4(jddVar.chats, false);
                mk7.w1(v4bVar2.a).g4(jddVar.full_chat);
                if (jddVar.full_chat.stargifts_available) {
                    ukaVar.run();
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, v4bVar2.K0, v4bVar2.getContext());
                alertDialog$Builder.a.V = fj6.M0(2131750140, null);
                alertDialog$Builder.a.X = fj6.M0(2131750141, null);
                h50.v(null, 2131747363, alertDialog$Builder, null);
                return;
            case 2:
                byte b2 = 7;
                v4b v4bVar3 = (v4b) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                w9c w9cVar = (w9c) this.e;
                if (tL_error2 != null || !(tLObject2 instanceof y1d)) {
                    v4bVar3.i().g0(tL_error2, false);
                    return;
                }
                v4bVar3.o2 = true;
                v4bVar3.w3 = null;
                v4bVar3.Z0(w9cVar, (y1d) tLObject2, new f1b(v4bVar3, (byte) 13));
                Utilities.d.b(new o1b(v4bVar3, tLObject2, b2));
                return;
            case 3:
                v4b v4bVar4 = (v4b) this.b;
                dc7 dc7Var = (dc7) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.e;
                v4bVar4.p3 = true;
                v4bVar4.l2(dc7Var, null);
                v4bVar4.D2(0, true, null);
                mo4 mo4Var = v4bVar4.U1;
                if (mo4Var != null) {
                    mo4Var.c(true);
                }
                h7b.v(v4bVar4.a, false).L();
                y6b D = h7b.v(v4bVar4.a, false).D(t9f.h(v4bVar4.a).e(), false);
                if (D != null) {
                    D.m(arrayList3, starGift);
                    return;
                }
                return;
            case 4:
                u3b u3bVar = (u3b) this.b;
                TL_stars.StarGift starGift2 = (TL_stars.StarGift) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                Runnable runnable = (Runnable) this.e;
                vo voVar = u3bVar.L;
                u3bVar.m0 = false;
                if (starGift2 != null) {
                    nm.h3(runnable);
                    return;
                }
                lc9 lc9Var = u3bVar.q0;
                if (lc9Var != null) {
                    lc9Var.d();
                    nm.i3(new uua((byte) 5), 750L);
                }
                u3bVar.U.animate().alpha(0.0f).start();
                u3bVar.W.animate().alpha(1.0f).start();
                u3bVar.K.animate().alpha(1.0f).start();
                u3bVar.V.animate().alpha(0.0f).start();
                u3bVar.T.animate().alpha(1.0f).start();
                u3bVar.Q.setText(nm.X2(fj6.G(arrayList4.size(), "GiftCraftFailedText", new Object[0])));
                voVar.setText(fj6.M0(2131749661, null));
                voVar.setTranslationY(nm.M(6.0f));
                u3bVar.M.setAlpha(0.0f);
                if (u3bVar.S != null) {
                    int i3 = 0;
                    while (true) {
                        q45[] q45VarArr = u3bVar.S;
                        if (i3 < q45VarArr.length) {
                            nm.F2(q45VarArr[i3]);
                            i3++;
                        } else {
                            u3bVar.S = null;
                        }
                    }
                }
                u3bVar.S = new q45[arrayList4.size()];
                int i4 = 0;
                while (i4 < arrayList4.size()) {
                    TL_stars.StarGift starGift3 = (TL_stars.StarGift) arrayList4.get(i4);
                    q45 q45Var = new q45(u3bVar.d0, u3bVar.a, u3bVar.getContext());
                    q45Var.h(starGift3, false, false, false, false, true);
                    q45Var.y.setVisibility(8);
                    q45Var.setRibbonColor(-3065286);
                    cg0 cg0Var = q45Var.H;
                    FrameLayout.LayoutParams e = euh.e(42, 42, 17);
                    q45Var.I = e;
                    cg0Var.setLayoutParams(e);
                    int i5 = i4 + 1;
                    boolean z4 = i5 >= arrayList4.size();
                    LinearLayout linearLayout = u3bVar.R;
                    u3bVar.S[i4] = q45Var;
                    linearLayout.addView(q45Var, euh.q(74, 74, 0.0f, 51, 0, 0, z4 ? 0 : 6, 0));
                    i4 = i5;
                }
                return;
            case 5:
                ebb ebbVar = (ebb) this.b;
                em1 em1Var = (em1) this.c;
                String str = (String) this.d;
                uy uyVar = (uy) this.e;
                sbb sbbVar = ebbVar.x;
                if (em1Var != null) {
                    sbbVar.Y.p(str, em1Var);
                    if (!uyVar.b && (i = uyVar.a) >= 0) {
                        View m = sbbVar.X.m(i);
                        if (m instanceof ebb) {
                            ebbVar.r.e = em1Var;
                            ebb ebbVar2 = (ebb) m;
                            ebbVar2.b.x0.d(false, false);
                            ebbVar2.g(false);
                        }
                    }
                }
                sbbVar.k0();
                return;
            case 6:
                fbb fbbVar = (fbb) this.b;
                em1 em1Var2 = (em1) this.c;
                String str2 = (String) this.d;
                mbf mbfVar = (mbf) this.e;
                fbbVar.k = false;
                fbbVar.d = em1Var2;
                fbbVar.g = str2;
                dbb dbbVar = (dbb) mbfVar.run();
                if (dbbVar != null) {
                    dbbVar.e(fbbVar, true);
                    return;
                }
                return;
            case 7:
                fdb fdbVar = (fdb) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                ddb ddbVar = (ddb) this.d;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.e;
                if (!(tLObject3 instanceof TLRPC.TL_messageMediaDocument)) {
                    fdbVar.i();
                    fdbVar.n(tL_error3);
                    return;
                } else {
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) tLObject3;
                    ddbVar.e = zz6.d0(tL_messageMediaDocument.document, ddbVar.c);
                    ddbVar.f = tL_messageMediaDocument;
                    fdbVar.b();
                    return;
                }
            case 8:
                fdb fdbVar2 = (fdb) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                fk8 fk8Var = (fk8) this.d;
                cdb cdbVar = (cdb) this.e;
                fdbVar2.K = true;
                fdbVar2.L = (cdb[]) arrayList5.toArray(new cdb[0]);
                fk8Var.a(cdbVar);
                return;
            case 9:
                meb mebVar = (meb) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                zz6 zz6Var = (zz6) this.e;
                mebVar.Y1 = 0;
                if (tL_error4 != null) {
                    mebVar.dismiss();
                    e eVar = mebVar.E1;
                    if (eVar != null) {
                        mob.w(null, 2131754378, v41.b0(eVar), null);
                        return;
                    }
                    return;
                }
                nm8 nm8Var = new nm8(mebVar, (byte) 3);
                nm8Var.addTarget(mebVar.b);
                TransitionManager.beginDelayedTransition(mebVar.c, nm8Var);
                mebVar.q1.setVisibility(0);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject4;
                mebVar.L1 = tL_messages_stickerSet;
                zz6Var.N1(tL_messages_stickerSet, false);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = mebVar.L1;
                if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.documents.isEmpty()) {
                    mebVar.dismiss();
                    return;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = mebVar.L1;
                mebVar.a2 = (tL_messages_stickerSet3 == null || (stickerSet = tL_messages_stickerSet3.set) == null || stickerSet.masks) ? false : true;
                mebVar.z0();
                zz6Var.t1(mebVar.L1);
                mebVar.R0();
                mebVar.P0();
                mebVar.O0();
                mebVar.m1.f();
                return;
            case 10:
                gl8 gl8Var = (gl8) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                h0e h0eVar = (h0e) this.e;
                gl8Var.Y1 = 0;
                if (tL_error5 != null || !(tLObject5 instanceof Vector)) {
                    qk.c0(gl8Var.a, tL_error5, gl8Var.E1, h0eVar, new Object[0]);
                    gl8Var.dismiss();
                    return;
                }
                Vector vector = (Vector) tLObject5;
                if (vector.objects.isEmpty()) {
                    gl8Var.dismiss();
                    return;
                }
                if (vector.objects.size() == 1) {
                    juc jucVar = (juc) vector.objects.get(0);
                    wac wacVar = new wac();
                    gl8Var.O1 = wacVar;
                    TLRPC.StickerSet stickerSet2 = jucVar.set;
                    wacVar.id = stickerSet2.id;
                    wacVar.access_hash = stickerSet2.access_hash;
                    gl8Var.H0();
                    return;
                }
                ArrayList arrayList6 = new ArrayList();
                gl8Var.P1 = arrayList6;
                arrayList6.addAll(vector.objects);
                gl8Var.l1.setLayoutParams(euh.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
                gl8Var.p1.setVisibility(8);
                gl8Var.C1[0].setVisibility(8);
                gl8Var.m1.f();
                return;
            case 11:
                lfb lfbVar = (lfb) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                ubf ubfVar = (ubf) this.d;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.e;
                lfbVar.i = false;
                if (tLObject6 instanceof puc) {
                    qfb a = qfb.a((puc) tLObject6);
                    lfbVar.h.add(a);
                    lfbVar.g(true);
                    ubfVar.a(a);
                    return;
                }
                if (tL_error6 == null || (T = LaunchActivity.T()) == null) {
                    c = 0;
                } else {
                    c = 0;
                    v41.b0(T).g0(tL_error6, false);
                }
                ex7 f3 = ex7.f(lfbVar.a);
                Object[] objArr = new Object[2];
                objArr[c] = Long.valueOf(lfbVar.b);
                objArr[1] = lfbVar;
                f3.k(ex7.p3, objArr);
                return;
            case 12:
                int i6 = 5;
                int i7 = 3;
                pfb pfbVar = (pfb) this.b;
                ArrayList arrayList7 = (ArrayList) this.c;
                cn7 cn7Var = (cn7) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                int i8 = pfbVar.f;
                StringBuilder sb = new StringBuilder("StoriesList ");
                byte b3 = pfbVar.e;
                sb.append((int) b3);
                sb.append("{");
                long j6 = pfbVar.d;
                sb.append(j6);
                sb.append("} saveCache {");
                sb.append(xfb.k0(arrayList7));
                y69.r("}", sb);
                try {
                    SQLiteDatabase sQLiteDatabase = cn7Var.b;
                    SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("REPLACE INTO profile_stories VALUES(?, ?, ?, ?, ?, ?)");
                    try {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("DELETE FROM profile_stories_albums_links WHERE dialog_id = " + j6 + " AND album_id = " + i8).stepThis().dispose();
                        SQLitePreparedStatement executeFast2 = sQLiteDatabase.executeFast("REPLACE INTO profile_stories_albums_links VALUES(?, ?, ?, ?)");
                        int i9 = 0;
                        while (i9 < arrayList7.size()) {
                            try {
                                TL_stories.StoryItem storyItem = ((dc7) arrayList7.get(i9)).l;
                                if (storyItem == null) {
                                    arrayList = arrayList7;
                                } else {
                                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(storyItem.getObjectSize());
                                    storyItem.serializeToStream(nativeByteBuffer);
                                    executeFast.requery();
                                    executeFast.bindLong(1, j6);
                                    executeFast.bindInteger(2, storyItem.id);
                                    executeFast.bindByteBuffer(i7, nativeByteBuffer);
                                    executeFast.bindInteger(4, b3);
                                    executeFast.bindInteger(i6, pfbVar.m.contains(Integer.valueOf(storyItem.id)) ? 1 : 0);
                                    arrayList = arrayList7;
                                    executeFast.bindInteger(6, arrayList8.indexOf(Integer.valueOf(storyItem.id)) + 1);
                                    executeFast.step();
                                    nativeByteBuffer.reuse();
                                    executeFast2.requery();
                                    executeFast2.bindLong(1, j6);
                                    executeFast2.bindInteger(2, i8);
                                    executeFast2.bindInteger(3, storyItem.id);
                                    executeFast2.bindInteger(4, i9);
                                    executeFast2.step();
                                }
                                i9++;
                                arrayList7 = arrayList;
                                i6 = 5;
                                i7 = 3;
                            } catch (Throwable th) {
                                th = th;
                                sQLitePreparedStatement2 = executeFast2;
                                b = 1;
                                sQLitePreparedStatement = executeFast;
                                try {
                                    cn7Var.p(th, b);
                                    nm.h3(new mfb(pfbVar, b));
                                    return;
                                } finally {
                                    if (sQLitePreparedStatement != null) {
                                        sQLitePreparedStatement.dispose();
                                    }
                                    if (sQLitePreparedStatement2 != null) {
                                        sQLitePreparedStatement2.dispose();
                                    }
                                }
                            }
                        }
                        if (executeFast != null) {
                            executeFast.dispose();
                        }
                        if (executeFast2 != null) {
                            executeFast2.dispose();
                        }
                        b = 1;
                    } catch (Throwable th2) {
                        th = th2;
                        sQLitePreparedStatement = executeFast;
                        z = true;
                        sQLitePreparedStatement2 = null;
                        b = z;
                        cn7Var.p(th, b);
                        nm.h3(new mfb(pfbVar, b));
                        return;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    z = true;
                    sQLitePreparedStatement = null;
                }
                nm.h3(new mfb(pfbVar, b));
                return;
            case 13:
                fib fibVar = (fib) this.b;
                String str3 = (String) this.c;
                int[][] iArr = (int[][]) this.d;
                ubf ubfVar2 = (ubf) this.e;
                fibVar.getClass();
                ydf ydfVar = new ydf();
                ydfVar.K = true;
                ydfVar.a0 = fibVar.c1;
                ydfVar.h = fibVar.k0;
                ydfVar.i = fibVar.l0;
                ydfVar.k = fibVar.i0;
                ydfVar.l = fibVar.j0;
                File file = fibVar.P0;
                ydfVar.C = file == null ? null : file.getPath();
                File file2 = fibVar.W0;
                ydfVar.E = file2 == null ? null : file2.getPath();
                File file3 = fibVar.X0;
                ydfVar.F = file3 == null ? null : file3.getPath();
                File file4 = fibVar.Y0;
                ydfVar.G = file4 == null ? null : file4.getPath();
                int q = MediaController.q(ydfVar.k, ydfVar.l, ydfVar.m, true);
                float f4 = 8.0f;
                if (!fibVar.K || str3 == null || fibVar.v()) {
                    i2 = 0;
                    File file5 = fibVar.Z0;
                    if (file5 != null) {
                        ydfVar.o = file5.getAbsolutePath();
                    } else {
                        ydfVar.o = str3;
                    }
                    ydfVar.J = true;
                    ydfVar.M = fibVar.S;
                    if (fibVar.v()) {
                        int i10 = 0;
                        boolean z5 = false;
                        while (i10 < fibVar.T.size()) {
                            fib fibVar2 = (fib) fibVar.T.get(i10);
                            if (fibVar2.K) {
                                fibVar2.k0 = Math.max(fibVar2.k0, iArr[i10][c3]);
                                fibVar2.l0 = Math.max(fibVar2.l0, iArr[i10][c2]);
                                f2 = f4;
                                fibVar2.h0 = Math.max(fibVar2.h0, iArr[i10][4]);
                                z5 = true;
                            } else {
                                f2 = f4;
                            }
                            i10++;
                            f4 = f2;
                            c3 = 1;
                            c2 = 2;
                        }
                        f = f4;
                        ArrayList a2 = xdf.a(fibVar);
                        ydfVar.N = a2;
                        if (z5) {
                            int size = a2.size();
                            int i11 = 0;
                            xdf xdfVar = null;
                            long j7 = 0;
                            while (i11 < size) {
                                Object obj = a2.get(i11);
                                i11++;
                                xdf xdfVar2 = (xdf) obj;
                                if (xdfVar2.b) {
                                    long j8 = xdfVar2.o;
                                    if (j8 > j7) {
                                        xdfVar = xdfVar2;
                                        j7 = j8;
                                    }
                                }
                            }
                            if (xdfVar != null) {
                                float f5 = xdfVar.o;
                                float f6 = xdfVar.k;
                                float f7 = xdfVar.j;
                                long j9 = (long) ((f6 - f7) * f5);
                                fibVar.h0 = j9;
                                ydfVar.w = j9;
                                ydfVar.r = j9;
                                j = -(xdfVar.f + ((long) (f7 * f5)));
                                xdfVar.f = j;
                                ArrayList arrayList9 = ydfVar.N;
                                int size2 = arrayList9.size();
                                int i12 = 0;
                                while (i12 < size2) {
                                    Object obj2 = arrayList9.get(i12);
                                    i12++;
                                    xdf xdfVar3 = (xdf) obj2;
                                    if (xdfVar3.b && xdfVar3 != xdfVar) {
                                        xdfVar3.f += j;
                                    }
                                }
                                ydfVar.a = -1L;
                                ydfVar.b = -1L;
                                ydfVar.u = true;
                                ydfVar.j = -1;
                                ydfVar.v = 1.0f;
                                ydfVar.m = -1;
                                ydfVar.n = 30;
                                ydfVar.q = (long) (((fibVar.h0 / 1000.0f) * q) / f);
                                ydfVar.B = null;
                            }
                        } else {
                            long j10 = fibVar.S0;
                            fibVar.h0 = j10;
                            ydfVar.w = j10;
                            ydfVar.r = j10;
                        }
                    } else {
                        f = 8.0f;
                        if (fibVar.o0 != null) {
                            long j11 = (long) ((fibVar.t0 - fibVar.s0) * fibVar.q0);
                            fibVar.h0 = j11;
                            ydfVar.w = j11;
                            ydfVar.r = j11;
                        } else if (fibVar.y != null) {
                            long j12 = (long) ((fibVar.F - fibVar.E) * fibVar.C);
                            fibVar.h0 = j12;
                            ydfVar.w = j12;
                            ydfVar.r = j12;
                        } else {
                            long j13 = fibVar.S0;
                            fibVar.h0 = j13;
                            ydfVar.w = j13;
                            ydfVar.r = j13;
                        }
                    }
                    j = 0;
                    ydfVar.a = -1L;
                    ydfVar.b = -1L;
                    ydfVar.u = true;
                    ydfVar.j = -1;
                    ydfVar.v = 1.0f;
                    ydfVar.m = -1;
                    ydfVar.n = 30;
                    ydfVar.q = (long) (((fibVar.h0 / 1000.0f) * q) / f);
                    ydfVar.B = null;
                } else {
                    ydfVar.o = str3;
                    ydfVar.J = false;
                    i2 = 0;
                    ydfVar.n = Math.min(59, iArr[0][7]);
                    int B = MediaController.B(str3);
                    if (B == -1) {
                        B = iArr[0][3];
                    }
                    ydfVar.j = B;
                    if (B >= 1000000 || (arrayList2 = fibVar.T0) == null || arrayList2.isEmpty()) {
                        int i13 = ydfVar.j;
                        if (i13 < 500000) {
                            ydfVar.m = 2500000;
                            ydfVar.j = -1;
                        } else {
                            ydfVar.m = Utilities.j(i13, 3000000, 500000);
                        }
                    } else {
                        ydfVar.m = 2000000;
                        ydfVar.j = -1;
                    }
                    StringBuilder sb2 = new StringBuilder("story bitrate, original = ");
                    sb2.append(ydfVar.j);
                    sb2.append(" => ");
                    h50.q(ydfVar.m, sb2);
                    int i14 = iArr[0][4];
                    long j14 = i14;
                    fibVar.h0 = j14;
                    ydfVar.w = j14 * 1000;
                    float f8 = j14;
                    long j15 = ((long) (fibVar.Z * f8)) * 1000;
                    ydfVar.a = j15;
                    long j16 = ((long) (fibVar.a0 * f8)) * 1000;
                    ydfVar.b = j16;
                    ydfVar.r = j16 - j15;
                    ydfVar.v = fibVar.P;
                    ydfVar.u = fibVar.Y;
                    ydfVar.q = (long) zt6.d(i14 / 1000.0f, q, 8.0f, r2[5]);
                    ydfVar.q = Math.max(fibVar.L.length(), ydfVar.q);
                    ydfVar.B = fibVar.a1;
                    File file6 = fibVar.Q0;
                    ydfVar.D = file6 == null ? null : file6.getPath();
                    j = 0;
                }
                ydfVar.S = fibVar.a;
                ydfVar.U = fibVar.z0;
                ydfVar.T = fibVar.y0;
                ydfVar.c = -1L;
                tv6 tv6Var2 = fibVar.m0;
                if (tv6Var2 != null) {
                    tv6Var = tv6Var2.clone();
                    ydfVar.I = tv6Var;
                } else {
                    tv6Var = new tv6();
                    ydfVar.I = tv6Var;
                }
                tv6Var.B = new Matrix();
                ydfVar.I.B.set(fibVar.n0);
                ydfVar.H = fibVar.T0;
                ydfVar.Q = Integer.valueOf(fibVar.A0);
                ydfVar.R = Integer.valueOf(fibVar.B0);
                ydfVar.V = true;
                ydfVar.L = fibVar.d1;
                ydfVar.b0.clear();
                if (fibVar.v() && !fibVar.Y) {
                    ArrayList arrayList10 = ydfVar.N;
                    int size3 = arrayList10.size();
                    int i15 = i2;
                    while (i15 < size3) {
                        Object obj3 = arrayList10.get(i15);
                        i15++;
                        xdf xdfVar4 = (xdf) obj3;
                        if (xdfVar4.b && xdfVar4.e > 0.0f && !xdfVar4.c) {
                            MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo = new MediaCodecVideoConvertor.MixedSoundInfo(xdfVar4.d);
                            mixedSoundInfo.volume = xdfVar4.e;
                            float f9 = xdfVar4.j;
                            float f10 = xdfVar4.o;
                            mixedSoundInfo.audioOffset = ((long) (f9 * f10)) * 1000;
                            mixedSoundInfo.startTime = xdfVar4.f * 1000;
                            mixedSoundInfo.duration = ((long) ((xdfVar4.k - f9) * f10)) * 1000;
                            ydfVar.b0.add(mixedSoundInfo);
                        }
                    }
                }
                File file7 = fibVar.o0;
                if (file7 != null) {
                    MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo2 = new MediaCodecVideoConvertor.MixedSoundInfo(file7.getAbsolutePath());
                    mixedSoundInfo2.volume = fibVar.u0;
                    float f11 = fibVar.s0;
                    float f12 = fibVar.q0;
                    long j17 = ((long) (f11 * f12)) * 1000;
                    mixedSoundInfo2.audioOffset = j17;
                    if (fibVar.K) {
                        long j18 = ((long) (fibVar.r0 - (fibVar.Z * fibVar.h0))) * 1000;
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
                    mixedSoundInfo2.duration = ((long) ((fibVar.t0 - f11) * f12)) * 1000;
                    ydfVar.b0.add(mixedSoundInfo2);
                }
                String str4 = fibVar.y;
                if (str4 != null) {
                    MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo3 = new MediaCodecVideoConvertor.MixedSoundInfo(str4);
                    mixedSoundInfo3.volume = fibVar.G;
                    float f13 = fibVar.E;
                    float f14 = fibVar.C;
                    long j20 = ((long) (f13 * f14)) * 1000;
                    mixedSoundInfo3.audioOffset = j20;
                    if (fibVar.K) {
                        long j21 = ((long) (fibVar.D - (fibVar.Z * fibVar.h0))) * 1000;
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
                    mixedSoundInfo3.duration = ((long) ((fibVar.F - f13) * f14)) * 1000;
                    ydfVar.b0.add(mixedSoundInfo3);
                }
                ubfVar2.a(ydfVar);
                return;
            case 14:
                jie jieVar = (jie) this.b;
                ze zeVar = (ze) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.e;
                try {
                    zeVar.dismiss();
                } catch (Exception e2) {
                    ug4.g(e2, true);
                }
                if (mob.d(psb.b, tLObject7)) {
                    mk7.w1(jieVar.e).O3(0);
                    return;
                }
                if (tL_error7 == null || tL_error7.code != -1000) {
                    String M0 = fj6.M0(2131751028, null);
                    if (tL_error7 != null) {
                        StringBuilder l = h50.l(M0, "\n");
                        l.append(tL_error7.text);
                        M0 = l.toString();
                    }
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(jieVar.getContext());
                    String M02 = fj6.M0(R.string.AppName, null);
                    ze zeVar2 = alertDialog$Builder2.a;
                    zeVar2.V = M02;
                    zeVar2.X = M0;
                    h50.v(null, 2131747363, alertDialog$Builder2, null);
                    return;
                }
                return;
            case 15:
                TLObject tLObject8 = (TLObject) this.b;
                wle wleVar = (wle) this.c;
                xle xleVar = (xle) this.d;
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.e;
                yle.A--;
                if (tLObject8 instanceof TLRPC.TL_theme) {
                    TLRPC.TL_theme tL_theme2 = (TLRPC.TL_theme) tLObject8;
                    avc avcVar = tL_theme2.settings.size() > 0 ? tL_theme2.settings.get(0) : null;
                    if (wleVar == null || avcVar == null) {
                        TLRPC.Document document = tL_theme2.document;
                        if (document != null && document.id != tL_theme.document.id) {
                            if (wleVar != null) {
                                wleVar.r = tL_theme2;
                            } else {
                                xleVar.J = tL_theme2;
                                xleVar.K = false;
                                xleVar.k0 = null;
                                xleVar.l0 = null;
                                ex7.f(xleVar.I).a(xleVar, ex7.a2);
                                ex7.f(xleVar.I).a(xleVar, ex7.b2);
                                pg4 I = pg4.I(xleVar.I);
                                TLRPC.TL_theme tL_theme3 = xleVar.J;
                                I.a0(tL_theme3.document, tL_theme3, 1, 1);
                            }
                        }
                    } else {
                        if (xle.a(wleVar, avcVar)) {
                            z2 = false;
                        } else {
                            xle.g(wleVar, avcVar);
                            xle xleVar2 = yle.I;
                            if (xleVar2 == xleVar && xleVar2.c0 == wleVar.a) {
                                yle.s1(false, false);
                                yle.H(a.b, false);
                                xle xleVar3 = yle.I;
                                yle.K1(xleVar3, yle.J == xleVar3, -1, null);
                            }
                            z2 = true;
                        }
                        m4d m4dVar = avcVar.wallpaper;
                        wleVar.q = (m4dVar == null || (n4dVar = m4dVar.settings) == null || !n4dVar.motion) ? false : true;
                        z3 = z2;
                    }
                    if (yle.A != 0) {
                        yle.B = (int) (System.currentTimeMillis() / 1000);
                        yle.x1(z3, false);
                        return;
                    }
                    return;
                }
                z3 = false;
                if (yle.A != 0) {
                }
                break;
            case 16:
                ((b81) this.b).a(yle.T0((File) this.c, (String) this.d, (String[]) this.e));
                return;
            case 17:
                a();
                return;
            case 18:
                b();
                return;
            case 19:
                x3f x3fVar = (x3f) this.b;
                dc7 dc7Var2 = (dc7) this.c;
                p31 p31Var = (p31) this.d;
                wq2 wq2Var = (wq2) this.e;
                dc7Var2.k.originalLanguage = "und";
                x3fVar.getMessagesStorage().e2(p31Var.a, dc7Var2.k);
                x3fVar.U.remove(p31Var);
                wq2Var.a("und");
                return;
            case 20:
                x3f x3fVar2 = (x3f) this.b;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.c;
                String str5 = (String) this.d;
                v3f v3fVar = (v3f) this.e;
                storyItem2.detectedLng = str5;
                x3fVar2.getMessagesController().S1().k.h(storyItem2.dialogId, storyItem2);
                x3fVar2.S.remove(v3fVar);
                return;
            case 21:
                ((TwoStepVerificationActivity) this.b).w0((byte[]) this.c, (TLObject) this.d, (byte[]) this.e);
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
                ((VideoAds) this.b).lambda$show$14((Context) this.c, (trc) this.d, (h16) this.e);
                return;
            case 28:
                h();
                return;
            default:
                VoIPPreNotificationService.lambda$acknowledge$2((TLObject) this.b, (TLRPC.TL_error) this.c, (Context) this.d, (Runnable) this.e);
                return;
        }
    }
}
