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
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a2b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ a2b(q3b q3bVar, TL_stars.StarGift starGift, ArrayList arrayList, Runnable runnable) {
        this.a = (byte) 2;
        this.b = q3bVar;
        this.e = starGift;
        this.d = arrayList;
        this.c = runnable;
    }

    private final void a() {
        int i;
        b8c b8cVar = (b8c) this.b;
        TLObject tLObject = (TLObject) this.c;
        String str = (String) this.d;
        de deVar = (de) this.e;
        f8c f8cVar = b8cVar.a;
        if (tLObject != null) {
            TLRPC.Updates updates = (TLRPC.Updates) tLObject;
            for (int i2 = 0; i2 < updates.updates.size(); i2++) {
                if (updates.updates.get(i2) instanceof TL_update.TL_updateMessageID) {
                    TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) updates.updates.get(i2);
                    TLRPC.TL_messageActionTopicCreate tL_messageActionTopicCreate = new TLRPC.TL_messageActionTopicCreate();
                    tL_messageActionTopicCreate.title = str;
                    TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                    tL_messageService.action = tL_messageActionTopicCreate;
                    tL_messageService.peer_id = f8cVar.getMessagesController().y1(f8cVar.a);
                    tL_messageService.dialog_id = f8cVar.a;
                    tL_messageService.id = tL_updateMessageID.id;
                    tL_messageService.date = (int) (System.currentTimeMillis() / 1000);
                    ArrayList arrayList = new ArrayList();
                    i = ((e) f8cVar).currentAccount;
                    arrayList.add(new ab7(i, tL_messageService, false, false));
                    TLRPC.Chat M0 = f8cVar.getMessagesController().M0(Long.valueOf(-f8cVar.a));
                    TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                    tL_forumTopic.id = tL_updateMessageID.id;
                    long j = f8cVar.b;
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
                    tL_forumTopic.from_id = f8cVar.getMessagesController().y1(f8cVar.getUserConfig().n);
                    tL_forumTopic.notify_settings = new TLRPC.TL_peerNotifySettings();
                    tL_forumTopic.icon_color = f8cVar.F;
                    gw1 gw1Var = f8cVar.E;
                    if (gw1Var != null) {
                        gw1Var.db();
                        gw1Var.hb();
                        gw1Var.Nb(arrayList, M0, tL_messageService.id, 1, 1, tL_forumTopic);
                        gw1Var.c = true;
                        gw1Var.M6();
                        gw1Var.xd(true);
                        gw1Var.p1.n(true);
                        gw1Var.Dd();
                        gw1Var.g2.setCurrentTopic(gw1Var.c());
                        gw1Var.Ad(true);
                        gw1Var.Oc(true);
                        gw1Var.A7(true);
                        gw1Var.G4(true, true);
                        gw1Var.Wa();
                        f8cVar.getMessagesController().j4.q(f8cVar.a, tL_forumTopic, true);
                        f8cVar.finishFragment();
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", -f8cVar.a);
                        bundle.putInt("message_id", 1);
                        bundle.putInt("unread_count", 0);
                        bundle.putBoolean("historyPreloaded", false);
                        gw1 gw1Var2 = new gw1(bundle);
                        gw1Var2.Nb(arrayList, M0, tL_messageService.id, 1, 1, tL_forumTopic);
                        gw1Var2.c = true;
                        f8cVar.getMessagesController().j4.q(f8cVar.a, tL_forumTopic, true);
                        f8cVar.presentFragment(gw1Var2);
                    }
                }
            }
        }
        deVar.dismiss();
    }

    private final void b() {
        thc thcVar = (thc) this.b;
        TLObject tLObject = (TLObject) this.c;
        String str = (String) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            thcVar.e0(new gsb((Object) thcVar, (Object) str, (byte) 25));
            return;
        }
        if (tL_error == null || tL_error.text.startsWith("CODE_INVALID")) {
            thcVar.z0();
        } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
            thcVar.H0(hi6.M0(2131743489, null), tL_error.text);
        } else {
            int intValue = Utilities.z(tL_error.text).intValue();
            thcVar.H0(hi6.M0(2131743489, null), hi6.a0("FloodWaitTime", null, 2131750640, intValue < 60 ? hi6.G(intValue, "Seconds", new Object[0]) : hi6.G(intValue / 60, "Minutes", new Object[0])));
        }
    }

    private final void c() {
        zic zicVar = (zic) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        HashSet hashSet = (HashSet) this.c;
        ArrayList arrayList2 = (ArrayList) this.e;
        int i = zicVar.a;
        lj7.s1(i).k4(arrayList, true);
        ArrayList arrayList3 = zicVar.b;
        boolean isEmpty = arrayList3.isEmpty();
        int i2 = 0;
        while (i2 < arrayList3.size()) {
            yic yicVar = (yic) arrayList3.get(i2);
            if (yicVar == null || yicVar.a() <= 0 || hashSet.contains(Long.valueOf(yicVar.b))) {
                arrayList3.remove(i2);
                i2--;
            }
            i2++;
        }
        arrayList3.addAll(arrayList2);
        boolean isEmpty2 = arrayList3.isEmpty();
        zicVar.c = true;
        zicVar.d = false;
        if (isEmpty != isEmpty2) {
            rv7.f(i).k(rv7.g3, new Object[0]);
        }
        zicVar.e();
        if (zicVar.e) {
            zicVar.e = false;
            zicVar.d();
        }
    }

    private final void d() {
        String e;
        BufferedWriter bufferedWriter;
        it2 it2Var = (it2) this.b;
        String str = (String) this.c;
        Map map = (Map) this.d;
        List list = (List) this.e;
        gm7 gm7Var = (gm7) it2Var.a;
        AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) it2Var.h;
        if (((String) atomicMarkableReference.getReference()) != null) {
            gm7Var.i(str, (String) atomicMarkableReference.getReference());
        }
        if (!map.isEmpty()) {
            gm7Var.h(str, map, false);
        }
        if (list.isEmpty()) {
            return;
        }
        File b = gm7Var.a.b(str, "rollouts-state");
        if (list.isEmpty()) {
            gm7.g(b, "Rollout state is empty for session: " + str);
            return;
        }
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                e = gm7.e(list);
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(b), gm7.b));
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e2) {
            e = e2;
        }
        try {
            bufferedWriter.write(e);
            bufferedWriter.flush();
            up2.b(bufferedWriter, "Failed to close rollouts state file.");
        } catch (Exception e3) {
            e = e3;
            bufferedWriter2 = bufferedWriter;
            Log.w("FirebaseCrashlytics", "Error serializing rollouts state.", e);
            gm7.f(b);
            up2.b(bufferedWriter2, "Failed to close rollouts state file.");
        } catch (Throwable th2) {
            th = th2;
            bufferedWriter2 = bufferedWriter;
            up2.b(bufferedWriter2, "Failed to close rollouts state file.");
            throw th;
        }
    }

    private final void e() {
        e Q;
        qlc qlcVar = (qlc) this.b;
        String str = (String) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        TLObject tLObject = (TLObject) this.e;
        int i = qlcVar.a;
        ArrayList arrayList = (ArrayList) qlcVar.c.remove(str);
        if (arrayList != null) {
            int i2 = 0;
            if (tL_error == null) {
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                lj7.s1(i).k4(tL_contacts_resolvedPeer.users, false);
                lj7.s1(i).d4(tL_contacts_resolvedPeer.chats, false);
                zl7.a0(i).q1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
                long C1 = ab7.C1(tL_contacts_resolvedPeer.peer);
                qlcVar.b.put(str, new plc(C1));
                while (i2 < arrayList.size()) {
                    ((xmc) arrayList.get(i2)).a(Long.valueOf(C1));
                    i2++;
                }
                return;
            }
            String str2 = tL_error.text;
            if (str2 != null && "STARREF_EXPIRED".equals(str2)) {
                while (i2 < arrayList.size()) {
                    ((xmc) arrayList.get(i2)).a(Long.MAX_VALUE);
                    i2++;
                }
                return;
            }
            while (i2 < arrayList.size()) {
                ((xmc) arrayList.get(i2)).a(null);
                i2++;
            }
            String str3 = tL_error.text;
            if (str3 == null || !str3.contains("FLOOD_WAIT") || (Q = LaunchActivity.Q()) == null) {
                return;
            }
            j4c.x(null, 2131750641, m41.b0(Q), null);
        }
    }

    private final void f() {
        VoIPPreNotificationService.lambda$acknowledge$2((TLObject) this.b, (TLRPC.TL_error) this.c, (Context) this.d, (Runnable) this.e);
    }

    private final void g() {
        ((VoIPService) this.b).lambda$startGroupCheckShortpoll$66((TLRPC.TL_error) this.c, (TLObject) this.d, (TL_phone.checkGroupCall) this.e);
    }

    private final void h() {
        ((VoIPService) this.b).lambda$startConferenceGroupCall$34((TLObject) this.c, (k5) this.d, (TLRPC.TL_error) this.e);
    }

    private final void i() {
        ((VoIPService) this.b).lambda$startOutgoingCall$9((TLRPC.TL_error) this.c, (TLObject) this.d, (byte[]) this.e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0783 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0788 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v33 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        TLRPC.StickerSet stickerSet;
        char c;
        e S;
        boolean z;
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLitePreparedStatement sQLitePreparedStatement2;
        byte b;
        int i2;
        int i3;
        float f;
        long j;
        float f2;
        ku6 ku6Var;
        long j2;
        long j3;
        long j4;
        long j5;
        ArrayList arrayList;
        boolean z2;
        TLRPC.WallPaperSettings wallPaperSettings;
        switch (this.a) {
            case 0:
                s4b s4bVar = (s4b) this.b;
                ab7 ab7Var = (ab7) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.e;
                s4bVar.j3 = true;
                s4bVar.h2(ab7Var, null);
                s4bVar.w2(0, true, null);
                qn4 qn4Var = s4bVar.R1;
                if (qn4Var != null) {
                    qn4Var.c(true);
                }
                d7b.v(s4bVar.a, false).L();
                u6b D = d7b.v(s4bVar.a, false).D(dlc.h(s4bVar.a).e(), false);
                if (D != null) {
                    D.m(arrayList2, starGift);
                    return;
                }
                return;
            case 1:
                s4b s4bVar2 = (s4b) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) this.e;
                if (tL_error != null || !(tLObject instanceof TLRPC.Updates)) {
                    s4bVar2.j().g0(tL_error, false);
                    return;
                }
                s4bVar2.l2 = true;
                s4bVar2.q3 = null;
                s4bVar2.X0(inputSavedStarGift, (TLRPC.Updates) tLObject, new a1b(s4bVar2, (byte) 13));
                Utilities.d.b(new ara((Object) s4bVar2, (Object) tLObject, (byte) 14));
                return;
            case 2:
                q3b q3bVar = (q3b) this.b;
                TL_stars.StarGift starGift2 = (TL_stars.StarGift) this.e;
                ArrayList arrayList3 = (ArrayList) this.d;
                Runnable runnable = (Runnable) this.c;
                jo joVar = q3bVar.I;
                q3bVar.j0 = false;
                if (starGift2 != null) {
                    bm.f3(runnable);
                    return;
                }
                gb9 gb9Var = q3bVar.n0;
                if (gb9Var != null) {
                    gb9Var.d();
                    bm.g3(new gxa((byte) 3), 750L);
                }
                q3bVar.R.animate().alpha(0.0f).start();
                q3bVar.T.animate().alpha(1.0f).start();
                q3bVar.H.animate().alpha(1.0f).start();
                q3bVar.S.animate().alpha(0.0f).start();
                q3bVar.Q.animate().alpha(1.0f).start();
                q3bVar.N.setText(bm.V2(hi6.G(arrayList3.size(), "GiftCraftFailedText", new Object[0])));
                joVar.setText(hi6.M0(2131749732, null));
                joVar.setTranslationY(bm.M(6.0f));
                q3bVar.J.setAlpha(0.0f);
                if (q3bVar.P != null) {
                    int i4 = 0;
                    while (true) {
                        j35[] j35VarArr = q3bVar.P;
                        if (i4 < j35VarArr.length) {
                            bm.E2(j35VarArr[i4]);
                            i4++;
                        } else {
                            q3bVar.P = null;
                        }
                    }
                }
                q3bVar.P = new j35[arrayList3.size()];
                int i5 = 0;
                while (i5 < arrayList3.size()) {
                    TL_stars.StarGift starGift3 = (TL_stars.StarGift) arrayList3.get(i5);
                    j35 j35Var = new j35(q3bVar.a0, q3bVar.a, q3bVar.getContext());
                    j35Var.h(starGift3, false, false, false, false, true);
                    j35Var.y.setVisibility(8);
                    j35Var.setRibbonColor(-3065286);
                    mf0 mf0Var = j35Var.E;
                    FrameLayout.LayoutParams e = h3f.e(42, 42, 17);
                    j35Var.F = e;
                    mf0Var.setLayoutParams(e);
                    int i6 = i5 + 1;
                    boolean z3 = i6 >= arrayList3.size();
                    LinearLayout linearLayout = q3bVar.O;
                    q3bVar.P[i5] = j35Var;
                    linearLayout.addView(j35Var, h3f.q(74, 74, 0.0f, 51, 0, 0, z3 ? 0 : 6, 0));
                    i5 = i6;
                }
                return;
            case 3:
                dbb dbbVar = (dbb) this.b;
                am1 am1Var = (am1) this.c;
                String str = (String) this.d;
                rbb rbbVar = (rbb) this.e;
                sbb sbbVar = dbbVar.x;
                if (am1Var != null) {
                    sbbVar.V.o(str, am1Var);
                    if (!rbbVar.b && (i = rbbVar.a) >= 0) {
                        View m = sbbVar.U.m(i);
                        if (m instanceof dbb) {
                            dbbVar.r.e = am1Var;
                            dbb dbbVar2 = (dbb) m;
                            dbbVar2.b.u0.d(false, false);
                            dbbVar2.g(false);
                        }
                    }
                }
                sbbVar.d0();
                return;
            case 4:
                ebb ebbVar = (ebb) this.b;
                am1 am1Var2 = (am1) this.c;
                String str2 = (String) this.d;
                pmc pmcVar = (pmc) this.e;
                ebbVar.k = false;
                ebbVar.d = am1Var2;
                ebbVar.g = str2;
                cbb cbbVar = (cbb) pmcVar.run();
                if (cbbVar != null) {
                    cbbVar.e(ebbVar, true);
                    return;
                }
                return;
            case 5:
                idb idbVar = (idb) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                gdb gdbVar = (gdb) this.d;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                if (!(tLObject2 instanceof TLRPC.TL_messageMediaDocument)) {
                    idbVar.i();
                    idbVar.n(tL_error2);
                    return;
                } else {
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) tLObject2;
                    gdbVar.e = py6.c0(tL_messageMediaDocument.document, gdbVar.c);
                    gdbVar.f = tL_messageMediaDocument;
                    idbVar.b();
                    return;
                }
            case 6:
                idb idbVar2 = (idb) this.b;
                ArrayList arrayList4 = (ArrayList) this.d;
                ui8 ui8Var = (ui8) this.c;
                fdb fdbVar = (fdb) this.e;
                idbVar2.H = true;
                idbVar2.I = (fdb[]) arrayList4.toArray(new fdb[0]);
                ui8Var.a(fdbVar);
                return;
            case 7:
                vj8 vj8Var = (vj8) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers = (TLRPC.TL_messages_getAttachedStickers) this.e;
                vj8Var.V1 = 0;
                if (tL_error3 != null || !(tLObject3 instanceof Vector)) {
                    dk.c0(vj8Var.a, tL_error3, vj8Var.B1, tL_messages_getAttachedStickers, new Object[0]);
                    vj8Var.dismiss();
                    return;
                }
                Vector vector = (Vector) tLObject3;
                if (vector.objects.isEmpty()) {
                    vj8Var.dismiss();
                    return;
                }
                if (vector.objects.size() == 1) {
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) vector.objects.get(0);
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                    vj8Var.L1 = tL_inputStickerSetID;
                    TLRPC.StickerSet stickerSet2 = stickerSetCovered.set;
                    tL_inputStickerSetID.id = stickerSet2.id;
                    tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                    vj8Var.G0();
                    return;
                }
                ArrayList arrayList5 = new ArrayList();
                vj8Var.M1 = arrayList5;
                arrayList5.addAll(vector.objects);
                vj8Var.i1.setLayoutParams(h3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
                vj8Var.m1.setVisibility(8);
                vj8Var.z1[0].setVisibility(8);
                vj8Var.j1.f();
                return;
            case 8:
                peb pebVar = (peb) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                py6 py6Var = (py6) this.e;
                pebVar.V1 = 0;
                if (tL_error4 != null) {
                    pebVar.dismiss();
                    e eVar = pebVar.B1;
                    if (eVar != null) {
                        j4c.x(null, 2131754378, m41.b0(eVar), null);
                        return;
                    }
                    return;
                }
                cl8 cl8Var = new cl8(pebVar, (byte) 3);
                cl8Var.addTarget(pebVar.b);
                TransitionManager.beginDelayedTransition(pebVar.c, cl8Var);
                pebVar.n1.setVisibility(0);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject4;
                pebVar.I1 = tL_messages_stickerSet;
                py6Var.M1(tL_messages_stickerSet, false);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = pebVar.I1;
                if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.documents.isEmpty()) {
                    pebVar.dismiss();
                    return;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = pebVar.I1;
                pebVar.X1 = (tL_messages_stickerSet3 == null || (stickerSet = tL_messages_stickerSet3.set) == null || stickerSet.masks) ? false : true;
                pebVar.y0();
                py6Var.s1(pebVar.I1);
                pebVar.Q0();
                pebVar.O0();
                pebVar.N0();
                pebVar.j1.f();
                return;
            case 9:
                qfb qfbVar = (qfb) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                xmc xmcVar = (xmc) this.d;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.e;
                qfbVar.i = false;
                if (tLObject5 instanceof TL_stories.TL_storyAlbum) {
                    vfb a = vfb.a((TL_stories.TL_storyAlbum) tLObject5);
                    qfbVar.h.add(a);
                    qfbVar.g(true);
                    xmcVar.a(a);
                    return;
                }
                if (tL_error5 == null || (S = LaunchActivity.S()) == null) {
                    c = 0;
                } else {
                    c = 0;
                    m41.b0(S).g0(tL_error5, false);
                }
                rv7 f3 = rv7.f(qfbVar.a);
                Object[] objArr = new Object[2];
                objArr[c] = Long.valueOf(qfbVar.b);
                objArr[1] = qfbVar;
                f3.k(rv7.m3, objArr);
                return;
            case 10:
                int i7 = 2;
                int i8 = 5;
                int i9 = 3;
                int i10 = 4;
                ufb ufbVar = (ufb) this.b;
                ArrayList arrayList6 = (ArrayList) this.d;
                zl7 zl7Var = (zl7) this.c;
                ArrayList arrayList7 = (ArrayList) this.e;
                int i11 = ufbVar.f;
                StringBuilder sb = new StringBuilder("StoriesList ");
                byte b2 = ufbVar.e;
                sb.append((int) b2);
                sb.append("{");
                long j6 = ufbVar.d;
                sb.append(j6);
                sb.append("} saveCache {");
                sb.append(bgb.k0(arrayList6));
                ps9.r("}", sb);
                try {
                    SQLiteDatabase sQLiteDatabase = zl7Var.b;
                    SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("REPLACE INTO profile_stories VALUES(?, ?, ?, ?, ?, ?)");
                    try {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("DELETE FROM profile_stories_albums_links WHERE dialog_id = " + j6 + " AND album_id = " + i11).stepThis().dispose();
                        SQLitePreparedStatement executeFast2 = sQLiteDatabase.executeFast("REPLACE INTO profile_stories_albums_links VALUES(?, ?, ?, ?)");
                        int i12 = 0;
                        while (i12 < arrayList6.size()) {
                            try {
                                TL_stories.StoryItem storyItem = ((ab7) arrayList6.get(i12)).l;
                                if (storyItem == null) {
                                    i2 = i10;
                                } else {
                                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(storyItem.getObjectSize());
                                    storyItem.serializeToStream(nativeByteBuffer);
                                    executeFast.requery();
                                    executeFast.bindLong(1, j6);
                                    executeFast.bindInteger(i7, storyItem.id);
                                    executeFast.bindByteBuffer(i9, nativeByteBuffer);
                                    executeFast.bindInteger(i10, b2);
                                    executeFast.bindInteger(i8, ufbVar.m.contains(Integer.valueOf(storyItem.id)) ? 1 : 0);
                                    executeFast.bindInteger(6, arrayList7.indexOf(Integer.valueOf(storyItem.id)) + 1);
                                    executeFast.step();
                                    nativeByteBuffer.reuse();
                                    executeFast2.requery();
                                    executeFast2.bindLong(1, j6);
                                    executeFast2.bindInteger(2, i11);
                                    executeFast2.bindInteger(3, storyItem.id);
                                    i2 = 4;
                                    executeFast2.bindInteger(4, i12);
                                    executeFast2.step();
                                }
                                i12++;
                                i10 = i2;
                                i8 = 5;
                                i9 = 3;
                                i7 = 2;
                            } catch (Throwable th) {
                                th = th;
                                sQLitePreparedStatement2 = executeFast2;
                                b = 1;
                                sQLitePreparedStatement = executeFast;
                                try {
                                    zl7Var.p(th, b);
                                    bm.f3(new rfb(ufbVar, b));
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
                        zl7Var.p(th, b);
                        bm.f3(new rfb(ufbVar, b));
                        return;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    z = true;
                    sQLitePreparedStatement = null;
                }
                bm.f3(new rfb(ufbVar, b));
                return;
            case 11:
                dib dibVar = (dib) this.b;
                String str3 = (String) this.c;
                int[][] iArr = (int[][]) this.d;
                xmc xmcVar2 = (xmc) this.e;
                dibVar.getClass();
                xoc xocVar = new xoc();
                xocVar.J = true;
                xocVar.Z = dibVar.c1;
                xocVar.h = dibVar.k0;
                xocVar.i = dibVar.l0;
                xocVar.k = dibVar.i0;
                xocVar.l = dibVar.j0;
                File file = dibVar.P0;
                xocVar.B = file == null ? null : file.getPath();
                File file2 = dibVar.W0;
                xocVar.D = file2 == null ? null : file2.getPath();
                File file3 = dibVar.X0;
                xocVar.E = file3 == null ? null : file3.getPath();
                File file4 = dibVar.Y0;
                xocVar.F = file4 == null ? null : file4.getPath();
                int r = MediaController.r(xocVar.k, xocVar.l, xocVar.m, true);
                float f4 = 8.0f;
                if (!dibVar.K || str3 == null || dibVar.v()) {
                    i3 = 0;
                    File file5 = dibVar.Z0;
                    if (file5 != null) {
                        xocVar.o = file5.getAbsolutePath();
                    } else {
                        xocVar.o = str3;
                    }
                    xocVar.I = true;
                    xocVar.L = dibVar.S;
                    if (dibVar.v()) {
                        int i13 = 0;
                        boolean z4 = false;
                        while (i13 < dibVar.T.size()) {
                            dib dibVar2 = (dib) dibVar.T.get(i13);
                            if (dibVar2.K) {
                                dibVar2.k0 = Math.max(dibVar2.k0, iArr[i13][1]);
                                dibVar2.l0 = Math.max(dibVar2.l0, iArr[i13][2]);
                                f2 = f4;
                                dibVar2.h0 = Math.max(dibVar2.h0, iArr[i13][4]);
                                z4 = true;
                            } else {
                                f2 = f4;
                            }
                            i13++;
                            f4 = f2;
                            z4 = z4;
                        }
                        f = f4;
                        ArrayList a2 = woc.a(dibVar);
                        xocVar.M = a2;
                        if (z4) {
                            int size = a2.size();
                            woc wocVar = null;
                            int i14 = 0;
                            long j7 = 0;
                            while (i14 < size) {
                                Object obj = a2.get(i14);
                                i14++;
                                woc wocVar2 = (woc) obj;
                                if (wocVar2.b) {
                                    long j8 = wocVar2.o;
                                    if (j8 > j7) {
                                        wocVar = wocVar2;
                                        j7 = j8;
                                    }
                                }
                            }
                            if (wocVar != null) {
                                float f5 = wocVar.o;
                                float f6 = wocVar.k;
                                float f7 = wocVar.j;
                                long j9 = (long) ((f6 - f7) * f5);
                                dibVar.h0 = j9;
                                xocVar.v = j9;
                                xocVar.r = j9;
                                j = -(wocVar.f + ((long) (f7 * f5)));
                                wocVar.f = j;
                                ArrayList arrayList8 = xocVar.M;
                                int size2 = arrayList8.size();
                                int i15 = 0;
                                while (i15 < size2) {
                                    Object obj2 = arrayList8.get(i15);
                                    i15++;
                                    woc wocVar3 = (woc) obj2;
                                    if (wocVar3.b && wocVar3 != wocVar) {
                                        wocVar3.f += j;
                                    }
                                }
                                xocVar.a = -1L;
                                xocVar.b = -1L;
                                xocVar.t = true;
                                xocVar.j = -1;
                                xocVar.u = 1.0f;
                                xocVar.m = -1;
                                xocVar.n = 30;
                                xocVar.q = (long) (((dibVar.h0 / 1000.0f) * r) / f);
                                xocVar.A = null;
                            }
                        } else {
                            long j10 = dibVar.S0;
                            dibVar.h0 = j10;
                            xocVar.v = j10;
                            xocVar.r = j10;
                        }
                    } else {
                        f = 8.0f;
                        if (dibVar.o0 != null) {
                            long j11 = (long) ((dibVar.t0 - dibVar.s0) * dibVar.q0);
                            dibVar.h0 = j11;
                            xocVar.v = j11;
                            xocVar.r = j11;
                        } else if (dibVar.y != null) {
                            long j12 = (long) ((dibVar.F - dibVar.E) * dibVar.C);
                            dibVar.h0 = j12;
                            xocVar.v = j12;
                            xocVar.r = j12;
                        } else {
                            long j13 = dibVar.S0;
                            dibVar.h0 = j13;
                            xocVar.v = j13;
                            xocVar.r = j13;
                        }
                    }
                    j = 0;
                    xocVar.a = -1L;
                    xocVar.b = -1L;
                    xocVar.t = true;
                    xocVar.j = -1;
                    xocVar.u = 1.0f;
                    xocVar.m = -1;
                    xocVar.n = 30;
                    xocVar.q = (long) (((dibVar.h0 / 1000.0f) * r) / f);
                    xocVar.A = null;
                } else {
                    xocVar.o = str3;
                    xocVar.I = false;
                    i3 = 0;
                    xocVar.n = Math.min(59, iArr[0][7]);
                    int B = MediaController.B(str3);
                    if (B == -1) {
                        B = iArr[0][3];
                    }
                    xocVar.j = B;
                    if (B >= 1000000 || (arrayList = dibVar.T0) == null || arrayList.isEmpty()) {
                        int i16 = xocVar.j;
                        if (i16 < 500000) {
                            xocVar.m = 2500000;
                            xocVar.j = -1;
                        } else {
                            xocVar.m = Utilities.j(i16, 3000000, 500000);
                        }
                    } else {
                        xocVar.m = 2000000;
                        xocVar.j = -1;
                    }
                    StringBuilder sb2 = new StringBuilder("story bitrate, original = ");
                    sb2.append(xocVar.j);
                    sb2.append(" => ");
                    o40.q(xocVar.m, sb2);
                    int i17 = iArr[0][4];
                    long j14 = i17;
                    dibVar.h0 = j14;
                    xocVar.v = j14 * 1000;
                    float f8 = j14;
                    long j15 = ((long) (dibVar.Z * f8)) * 1000;
                    xocVar.a = j15;
                    long j16 = ((long) (dibVar.a0 * f8)) * 1000;
                    xocVar.b = j16;
                    xocVar.r = j16 - j15;
                    xocVar.u = dibVar.P;
                    xocVar.t = dibVar.Y;
                    xocVar.q = (long) io4.A(i17 / 1000.0f, r, 8.0f, r2[5]);
                    xocVar.q = Math.max(dibVar.L.length(), xocVar.q);
                    xocVar.A = dibVar.a1;
                    File file6 = dibVar.Q0;
                    xocVar.C = file6 != null ? file6.getPath() : null;
                    j = 0;
                }
                xocVar.R = dibVar.a;
                xocVar.T = dibVar.z0;
                xocVar.S = dibVar.y0;
                xocVar.c = -1L;
                ku6 ku6Var2 = dibVar.m0;
                if (ku6Var2 != null) {
                    ku6Var = ku6Var2.clone();
                    xocVar.H = ku6Var;
                } else {
                    ku6Var = new ku6();
                    xocVar.H = ku6Var;
                }
                ku6Var.B = new Matrix();
                xocVar.H.B.set(dibVar.n0);
                xocVar.G = dibVar.T0;
                xocVar.P = Integer.valueOf(dibVar.A0);
                xocVar.Q = Integer.valueOf(dibVar.B0);
                xocVar.U = true;
                xocVar.K = dibVar.d1;
                xocVar.a0.clear();
                if (dibVar.v() && !dibVar.Y) {
                    ArrayList arrayList9 = xocVar.M;
                    int size3 = arrayList9.size();
                    int i18 = i3;
                    while (i18 < size3) {
                        Object obj3 = arrayList9.get(i18);
                        i18++;
                        woc wocVar4 = (woc) obj3;
                        if (wocVar4.b && wocVar4.e > 0.0f && !wocVar4.c) {
                            MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo = new MediaCodecVideoConvertor.MixedSoundInfo(wocVar4.d);
                            mixedSoundInfo.volume = wocVar4.e;
                            float f9 = wocVar4.j;
                            float f10 = wocVar4.o;
                            mixedSoundInfo.audioOffset = ((long) (f9 * f10)) * 1000;
                            mixedSoundInfo.startTime = wocVar4.f * 1000;
                            mixedSoundInfo.duration = ((long) ((wocVar4.k - f9) * f10)) * 1000;
                            xocVar.a0.add(mixedSoundInfo);
                        }
                    }
                }
                File file7 = dibVar.o0;
                if (file7 != null) {
                    MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo2 = new MediaCodecVideoConvertor.MixedSoundInfo(file7.getAbsolutePath());
                    mixedSoundInfo2.volume = dibVar.u0;
                    float f11 = dibVar.s0;
                    float f12 = dibVar.q0;
                    long j17 = ((long) (f11 * f12)) * 1000;
                    mixedSoundInfo2.audioOffset = j17;
                    if (dibVar.K) {
                        long j18 = ((long) (dibVar.r0 - (dibVar.Z * dibVar.h0))) * 1000;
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
                    mixedSoundInfo2.duration = ((long) ((dibVar.t0 - f11) * f12)) * 1000;
                    xocVar.a0.add(mixedSoundInfo2);
                }
                String str4 = dibVar.y;
                if (str4 != null) {
                    MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo3 = new MediaCodecVideoConvertor.MixedSoundInfo(str4);
                    mixedSoundInfo3.volume = dibVar.G;
                    float f13 = dibVar.E;
                    float f14 = dibVar.C;
                    long j20 = ((long) (f13 * f14)) * 1000;
                    mixedSoundInfo3.audioOffset = j20;
                    if (dibVar.K) {
                        long j21 = ((long) (dibVar.D - (dibVar.Z * dibVar.h0))) * 1000;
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
                    mixedSoundInfo3.duration = ((long) ((dibVar.F - f13) * f14)) * 1000;
                    xocVar.a0.add(mixedSoundInfo3);
                }
                xmcVar2.a(xocVar);
                return;
            case 12:
                sub subVar = (sub) this.b;
                de deVar = (de) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.e;
                try {
                    deVar.dismiss();
                } catch (Exception e2) {
                    bg4.g(e2, true);
                }
                if (tLObject6 instanceof TLRPC.TL_boolTrue) {
                    lj7.s1(subVar.d).K3(0);
                    return;
                }
                if (tL_error6 == null || tL_error6.code != -1000) {
                    String M0 = hi6.M0(2131751064, null);
                    if (tL_error6 != null) {
                        StringBuilder m2 = o40.m(M0, "\n");
                        m2.append(tL_error6.text);
                        M0 = m2.toString();
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(subVar.getContext());
                    String M02 = hi6.M0(R.string.AppName, null);
                    de deVar2 = alertDialog$Builder.a;
                    deVar2.S = M02;
                    deVar2.U = M0;
                    o40.v(null, 2131747473, alertDialog$Builder, null);
                    return;
                }
                return;
            case 13:
                TLObject tLObject7 = (TLObject) this.b;
                ayb aybVar = (ayb) this.c;
                byb bybVar = (byb) this.d;
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.e;
                cyb.A--;
                if (tLObject7 instanceof TLRPC.TL_theme) {
                    TLRPC.TL_theme tL_theme2 = (TLRPC.TL_theme) tLObject7;
                    TLRPC.ThemeSettings themeSettings = tL_theme2.settings.size() > 0 ? tL_theme2.settings.get(0) : null;
                    if (aybVar == null || themeSettings == null) {
                        TLRPC.Document document = tL_theme2.document;
                        if (document != null && document.id != tL_theme.document.id) {
                            if (aybVar != null) {
                                aybVar.r = tL_theme2;
                            } else {
                                bybVar.G = tL_theme2;
                                bybVar.H = false;
                                bybVar.h0 = null;
                                bybVar.i0 = null;
                                rv7.f(bybVar.F).a(bybVar, rv7.a2);
                                rv7.f(bybVar.F).a(bybVar, rv7.b2);
                                wf4 H = wf4.H(bybVar.F);
                                TLRPC.TL_theme tL_theme3 = bybVar.G;
                                H.Z(tL_theme3.document, tL_theme3, 1, 1);
                            }
                        }
                    } else {
                        if (byb.a(aybVar, themeSettings)) {
                            z2 = false;
                        } else {
                            byb.g(aybVar, themeSettings);
                            byb bybVar2 = cyb.I;
                            if (bybVar2 == bybVar && bybVar2.Z == aybVar.a) {
                                cyb.r1(false, false);
                                cyb.G(a.b, false);
                                byb bybVar3 = cyb.I;
                                cyb.J1(bybVar3, cyb.J == bybVar3, -1, null);
                            }
                            z2 = true;
                        }
                        TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                        aybVar.q = (wallPaper == null || (wallPaperSettings = wallPaper.settings) == null || !wallPaperSettings.motion) ? false : true;
                        r14 = z2;
                    }
                    if (cyb.A != 0) {
                        cyb.B = (int) (System.currentTimeMillis() / 1000);
                        cyb.w1(r14, false);
                        return;
                    }
                    return;
                }
                r14 = false;
                if (cyb.A != 0) {
                }
                break;
            case 14:
                ((u71) this.b).a(cyb.R0((File) this.c, (String) this.d, (String[]) this.e));
                return;
            case 15:
                a();
                return;
            case 16:
                xdc xdcVar = (xdc) this.b;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.e;
                hdc hdcVar = xdcVar.u1;
                wdc wdcVar = xdcVar.D1;
                xdcVar.h1 = null;
                if (tL_error7 != null && "TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error7.text)) {
                    xdcVar.P0();
                    return;
                }
                if (tLObject8 instanceof TLRPC.TL_messages_translateResult) {
                    TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) tLObject8;
                    if (!tL_messages_translateResult.result.isEmpty() && tL_messages_translateResult.result.get(0) != null && tL_messages_translateResult.result.get(0).text != null) {
                        xdcVar.K1 = false;
                        TLRPC.TL_textWithEntities H0 = xdc.H0(tL_textWithEntities, tL_messages_translateResult.result.get(0));
                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(H0.text);
                        ab7.b(valueOf, H0.entities, false, true, false, false, 0);
                        xdcVar.v1.setText(xdcVar.I0(valueOf));
                        wdcVar.D(hdcVar);
                        return;
                    }
                }
                if (xdcVar.K1) {
                    xdcVar.dismiss();
                    rv7.e().k(rv7.U4, 1, hi6.M0(2131743504, null));
                    return;
                }
                j4c.x(null, 2131743504, new m41((FrameLayout) xdcVar.b, xdcVar.H0), null);
                sdc sdcVar = xdcVar.s1.e;
                String str5 = xdcVar.r1;
                xdcVar.q1 = str5;
                sdcVar.setText(xdc.F0(str5, null, null, false));
                wdcVar.D(hdcVar);
                return;
            case 17:
                hfc hfcVar = (hfc) this.b;
                ab7 ab7Var2 = (ab7) this.c;
                e31 e31Var = (e31) this.d;
                kr2 kr2Var = (kr2) this.e;
                ab7Var2.k.originalLanguage = "und";
                hfcVar.getMessagesStorage().c2(e31Var.a, ab7Var2.k);
                hfcVar.M.remove(e31Var);
                kr2Var.a("und");
                return;
            case 18:
                hfc hfcVar2 = (hfc) this.b;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.c;
                String str6 = (String) this.d;
                ffc ffcVar = (ffc) this.e;
                storyItem2.detectedLng = str6;
                hfcVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                hfcVar2.K.remove(ffcVar);
                return;
            case 19:
                ((TwoStepVerificationActivity) this.b).p0((byte[]) this.c, (TLObject) this.d, (byte[]) this.e);
                return;
            case 20:
                b();
                return;
            case 21:
                c();
                return;
            case 22:
                d();
                return;
            case 23:
                e();
                return;
            case 24:
                ((VideoAds) this.b).lambda$show$14((Context) this.c, (TLRPC.TL_sponsoredMessage) this.d, (s06) this.e);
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
                ((VoIPService) this.b).lambda$startConferenceGroupCall$47((TLObject) this.c, (TL_phone.PhoneCall) this.d, (TL_phone.exportGroupCallInvite) this.e);
                return;
        }
    }

    public /* synthetic */ a2b(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ a2b(Object obj, ArrayList arrayList, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = arrayList;
        this.c = obj2;
        this.e = obj3;
    }
}
