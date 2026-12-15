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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d2b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ d2b(t3b t3bVar, TL_stars.StarGift starGift, ArrayList arrayList, Runnable runnable) {
        this.a = (byte) 2;
        this.b = t3bVar;
        this.e = starGift;
        this.d = arrayList;
        this.c = runnable;
    }

    private final void a() {
        int i;
        f8c f8cVar = (f8c) this.b;
        TLObject tLObject = (TLObject) this.c;
        String str = (String) this.d;
        de deVar = (de) this.e;
        j8c j8cVar = f8cVar.a;
        if (tLObject != null) {
            TLRPC.Updates updates = (TLRPC.Updates) tLObject;
            for (int i2 = 0; i2 < updates.updates.size(); i2++) {
                if (updates.updates.get(i2) instanceof TL_update.TL_updateMessageID) {
                    TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) updates.updates.get(i2);
                    TLRPC.TL_messageActionTopicCreate tL_messageActionTopicCreate = new TLRPC.TL_messageActionTopicCreate();
                    tL_messageActionTopicCreate.title = str;
                    TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                    tL_messageService.action = tL_messageActionTopicCreate;
                    tL_messageService.peer_id = j8cVar.getMessagesController().y1(j8cVar.a);
                    tL_messageService.dialog_id = j8cVar.a;
                    tL_messageService.id = tL_updateMessageID.id;
                    tL_messageService.date = (int) (System.currentTimeMillis() / 1000);
                    ArrayList arrayList = new ArrayList();
                    i = ((e) j8cVar).currentAccount;
                    arrayList.add(new db7(i, tL_messageService, false, false));
                    TLRPC.Chat M0 = j8cVar.getMessagesController().M0(Long.valueOf(-j8cVar.a));
                    TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                    tL_forumTopic.id = tL_updateMessageID.id;
                    long j = j8cVar.b;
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
                    tL_forumTopic.from_id = j8cVar.getMessagesController().y1(j8cVar.getUserConfig().n);
                    tL_forumTopic.notify_settings = new TLRPC.TL_peerNotifySettings();
                    tL_forumTopic.icon_color = j8cVar.F;
                    gw1 gw1Var = j8cVar.E;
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
                        j8cVar.getMessagesController().j4.q(j8cVar.a, tL_forumTopic, true);
                        j8cVar.finishFragment();
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", -j8cVar.a);
                        bundle.putInt("message_id", 1);
                        bundle.putInt("unread_count", 0);
                        bundle.putBoolean("historyPreloaded", false);
                        gw1 gw1Var2 = new gw1(bundle);
                        gw1Var2.Nb(arrayList, M0, tL_messageService.id, 1, 1, tL_forumTopic);
                        gw1Var2.c = true;
                        j8cVar.getMessagesController().j4.q(j8cVar.a, tL_forumTopic, true);
                        j8cVar.presentFragment(gw1Var2);
                    }
                }
            }
        }
        deVar.dismiss();
    }

    private final void b() {
        xhc xhcVar = (xhc) this.b;
        TLObject tLObject = (TLObject) this.c;
        String str = (String) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            xhcVar.e0(new cpb((Object) xhcVar, (Object) str, (byte) 26));
            return;
        }
        if (tL_error == null || tL_error.text.startsWith("CODE_INVALID")) {
            xhcVar.z0();
        } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
            xhcVar.H0(ki6.M0(2131743489, null), tL_error.text);
        } else {
            int intValue = Utilities.z(tL_error.text).intValue();
            xhcVar.H0(ki6.M0(2131743489, null), ki6.a0("FloodWaitTime", null, 2131750640, intValue < 60 ? ki6.G(intValue, "Seconds", new Object[0]) : ki6.G(intValue / 60, "Minutes", new Object[0])));
        }
    }

    private final void c() {
        djc djcVar = (djc) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        HashSet hashSet = (HashSet) this.c;
        ArrayList arrayList2 = (ArrayList) this.e;
        int i = djcVar.a;
        oj7.s1(i).k4(arrayList, true);
        ArrayList arrayList3 = djcVar.b;
        boolean isEmpty = arrayList3.isEmpty();
        int i2 = 0;
        while (i2 < arrayList3.size()) {
            cjc cjcVar = (cjc) arrayList3.get(i2);
            if (cjcVar == null || cjcVar.a() <= 0 || hashSet.contains(Long.valueOf(cjcVar.b))) {
                arrayList3.remove(i2);
                i2--;
            }
            i2++;
        }
        arrayList3.addAll(arrayList2);
        boolean isEmpty2 = arrayList3.isEmpty();
        djcVar.c = true;
        djcVar.d = false;
        if (isEmpty != isEmpty2) {
            uv7.f(i).k(uv7.g3, new Object[0]);
        }
        djcVar.e();
        if (djcVar.e) {
            djcVar.e = false;
            djcVar.d();
        }
    }

    private final void d() {
        String e;
        BufferedWriter bufferedWriter;
        it2 it2Var = (it2) this.b;
        String str = (String) this.c;
        Map map = (Map) this.d;
        List list = (List) this.e;
        jm7 jm7Var = (jm7) it2Var.a;
        AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) it2Var.h;
        if (((String) atomicMarkableReference.getReference()) != null) {
            jm7Var.i(str, (String) atomicMarkableReference.getReference());
        }
        if (!map.isEmpty()) {
            jm7Var.h(str, map, false);
        }
        if (list.isEmpty()) {
            return;
        }
        File b = jm7Var.a.b(str, "rollouts-state");
        if (list.isEmpty()) {
            jm7.g(b, "Rollout state is empty for session: " + str);
            return;
        }
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                e = jm7.e(list);
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(b), jm7.b));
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
            jm7.f(b);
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
        vlc vlcVar = (vlc) this.b;
        String str = (String) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        TLObject tLObject = (TLObject) this.e;
        int i = vlcVar.a;
        ArrayList arrayList = (ArrayList) vlcVar.c.remove(str);
        if (arrayList != null) {
            int i2 = 0;
            if (tL_error == null) {
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                oj7.s1(i).k4(tL_contacts_resolvedPeer.users, false);
                oj7.s1(i).d4(tL_contacts_resolvedPeer.chats, false);
                cm7.a0(i).q1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
                long C1 = db7.C1(tL_contacts_resolvedPeer.peer);
                vlcVar.b.put(str, new ulc(C1));
                while (i2 < arrayList.size()) {
                    ((cnc) arrayList.get(i2)).a(Long.valueOf(C1));
                    i2++;
                }
                return;
            }
            String str2 = tL_error.text;
            if (str2 != null && "STARREF_EXPIRED".equals(str2)) {
                while (i2 < arrayList.size()) {
                    ((cnc) arrayList.get(i2)).a(Long.MAX_VALUE);
                    i2++;
                }
                return;
            }
            while (i2 < arrayList.size()) {
                ((cnc) arrayList.get(i2)).a(null);
                i2++;
            }
            String str3 = tL_error.text;
            if (str3 == null || !str3.contains("FLOOD_WAIT") || (Q = LaunchActivity.Q()) == null) {
                return;
            }
            n4c.x(null, 2131750641, m41.b0(Q), null);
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
        nu6 nu6Var;
        long j2;
        long j3;
        long j4;
        long j5;
        ArrayList arrayList;
        boolean z2;
        TLRPC.WallPaperSettings wallPaperSettings;
        switch (this.a) {
            case 0:
                v4b v4bVar = (v4b) this.b;
                db7 db7Var = (db7) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.e;
                v4bVar.j3 = true;
                v4bVar.h2(db7Var, null);
                v4bVar.w2(0, true, null);
                rn4 rn4Var = v4bVar.R1;
                if (rn4Var != null) {
                    rn4Var.c(true);
                }
                g7b.v(v4bVar.a, false).L();
                x6b D = g7b.v(v4bVar.a, false).D(ilc.h(v4bVar.a).e(), false);
                if (D != null) {
                    D.m(arrayList2, starGift);
                    return;
                }
                return;
            case 1:
                v4b v4bVar2 = (v4b) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) this.e;
                if (tL_error != null || !(tLObject instanceof TLRPC.Updates)) {
                    v4bVar2.j().g0(tL_error, false);
                    return;
                }
                v4bVar2.l2 = true;
                v4bVar2.q3 = null;
                v4bVar2.X0(inputSavedStarGift, (TLRPC.Updates) tLObject, new d1b(v4bVar2, (byte) 13));
                Utilities.d.b(new dra((Object) v4bVar2, (Object) tLObject, (byte) 14));
                return;
            case 2:
                t3b t3bVar = (t3b) this.b;
                TL_stars.StarGift starGift2 = (TL_stars.StarGift) this.e;
                ArrayList arrayList3 = (ArrayList) this.d;
                Runnable runnable = (Runnable) this.c;
                jo joVar = t3bVar.I;
                t3bVar.j0 = false;
                if (starGift2 != null) {
                    bm.f3(runnable);
                    return;
                }
                jb9 jb9Var = t3bVar.n0;
                if (jb9Var != null) {
                    jb9Var.d();
                    bm.g3(new jxa((byte) 3), 750L);
                }
                t3bVar.R.animate().alpha(0.0f).start();
                t3bVar.T.animate().alpha(1.0f).start();
                t3bVar.H.animate().alpha(1.0f).start();
                t3bVar.S.animate().alpha(0.0f).start();
                t3bVar.Q.animate().alpha(1.0f).start();
                t3bVar.N.setText(bm.V2(ki6.G(arrayList3.size(), "GiftCraftFailedText", new Object[0])));
                joVar.setText(ki6.M0(2131749732, null));
                joVar.setTranslationY(bm.M(6.0f));
                t3bVar.J.setAlpha(0.0f);
                if (t3bVar.P != null) {
                    int i4 = 0;
                    while (true) {
                        m35[] m35VarArr = t3bVar.P;
                        if (i4 < m35VarArr.length) {
                            bm.E2(m35VarArr[i4]);
                            i4++;
                        } else {
                            t3bVar.P = null;
                        }
                    }
                }
                t3bVar.P = new m35[arrayList3.size()];
                int i5 = 0;
                while (i5 < arrayList3.size()) {
                    TL_stars.StarGift starGift3 = (TL_stars.StarGift) arrayList3.get(i5);
                    m35 m35Var = new m35(t3bVar.a0, t3bVar.a, t3bVar.getContext());
                    m35Var.h(starGift3, false, false, false, false, true);
                    m35Var.y.setVisibility(8);
                    m35Var.setRibbonColor(-3065286);
                    mf0 mf0Var = m35Var.E;
                    FrameLayout.LayoutParams e = l3f.e(42, 42, 17);
                    m35Var.F = e;
                    mf0Var.setLayoutParams(e);
                    int i6 = i5 + 1;
                    boolean z3 = i6 >= arrayList3.size();
                    LinearLayout linearLayout = t3bVar.O;
                    t3bVar.P[i5] = m35Var;
                    linearLayout.addView(m35Var, l3f.q(74, 74, 0.0f, 51, 0, 0, z3 ? 0 : 6, 0));
                    i5 = i6;
                }
                return;
            case 3:
                gbb gbbVar = (gbb) this.b;
                am1 am1Var = (am1) this.c;
                String str = (String) this.d;
                ubb ubbVar = (ubb) this.e;
                vbb vbbVar = gbbVar.x;
                if (am1Var != null) {
                    vbbVar.V.o(str, am1Var);
                    if (!ubbVar.b && (i = ubbVar.a) >= 0) {
                        View m = vbbVar.U.m(i);
                        if (m instanceof gbb) {
                            gbbVar.r.e = am1Var;
                            gbb gbbVar2 = (gbb) m;
                            gbbVar2.b.u0.d(false, false);
                            gbbVar2.g(false);
                        }
                    }
                }
                vbbVar.d0();
                return;
            case 4:
                hbb hbbVar = (hbb) this.b;
                am1 am1Var2 = (am1) this.c;
                String str2 = (String) this.d;
                umc umcVar = (umc) this.e;
                hbbVar.k = false;
                hbbVar.d = am1Var2;
                hbbVar.g = str2;
                fbb fbbVar = (fbb) umcVar.run();
                if (fbbVar != null) {
                    fbbVar.e(hbbVar, true);
                    return;
                }
                return;
            case 5:
                ldb ldbVar = (ldb) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                jdb jdbVar = (jdb) this.d;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                if (!(tLObject2 instanceof TLRPC.TL_messageMediaDocument)) {
                    ldbVar.i();
                    ldbVar.n(tL_error2);
                    return;
                } else {
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) tLObject2;
                    jdbVar.e = sy6.c0(tL_messageMediaDocument.document, jdbVar.c);
                    jdbVar.f = tL_messageMediaDocument;
                    ldbVar.b();
                    return;
                }
            case 6:
                ldb ldbVar2 = (ldb) this.b;
                ArrayList arrayList4 = (ArrayList) this.d;
                xi8 xi8Var = (xi8) this.c;
                idb idbVar = (idb) this.e;
                ldbVar2.H = true;
                ldbVar2.I = (idb[]) arrayList4.toArray(new idb[0]);
                xi8Var.a(idbVar);
                return;
            case 7:
                yj8 yj8Var = (yj8) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers = (TLRPC.TL_messages_getAttachedStickers) this.e;
                yj8Var.V1 = 0;
                if (tL_error3 != null || !(tLObject3 instanceof Vector)) {
                    dk.c0(yj8Var.a, tL_error3, yj8Var.B1, tL_messages_getAttachedStickers, new Object[0]);
                    yj8Var.dismiss();
                    return;
                }
                Vector vector = (Vector) tLObject3;
                if (vector.objects.isEmpty()) {
                    yj8Var.dismiss();
                    return;
                }
                if (vector.objects.size() == 1) {
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) vector.objects.get(0);
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                    yj8Var.L1 = tL_inputStickerSetID;
                    TLRPC.StickerSet stickerSet2 = stickerSetCovered.set;
                    tL_inputStickerSetID.id = stickerSet2.id;
                    tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                    yj8Var.G0();
                    return;
                }
                ArrayList arrayList5 = new ArrayList();
                yj8Var.M1 = arrayList5;
                arrayList5.addAll(vector.objects);
                yj8Var.i1.setLayoutParams(l3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
                yj8Var.m1.setVisibility(8);
                yj8Var.z1[0].setVisibility(8);
                yj8Var.j1.f();
                return;
            case 8:
                seb sebVar = (seb) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                sy6 sy6Var = (sy6) this.e;
                sebVar.V1 = 0;
                if (tL_error4 != null) {
                    sebVar.dismiss();
                    e eVar = sebVar.B1;
                    if (eVar != null) {
                        n4c.x(null, 2131754378, m41.b0(eVar), null);
                        return;
                    }
                    return;
                }
                fl8 fl8Var = new fl8(sebVar, (byte) 3);
                fl8Var.addTarget(sebVar.b);
                TransitionManager.beginDelayedTransition(sebVar.c, fl8Var);
                sebVar.n1.setVisibility(0);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject4;
                sebVar.I1 = tL_messages_stickerSet;
                sy6Var.M1(tL_messages_stickerSet, false);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = sebVar.I1;
                if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.documents.isEmpty()) {
                    sebVar.dismiss();
                    return;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = sebVar.I1;
                sebVar.X1 = (tL_messages_stickerSet3 == null || (stickerSet = tL_messages_stickerSet3.set) == null || stickerSet.masks) ? false : true;
                sebVar.y0();
                sy6Var.s1(sebVar.I1);
                sebVar.Q0();
                sebVar.O0();
                sebVar.N0();
                sebVar.j1.f();
                return;
            case 9:
                tfb tfbVar = (tfb) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                cnc cncVar = (cnc) this.d;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.e;
                tfbVar.i = false;
                if (tLObject5 instanceof TL_stories.TL_storyAlbum) {
                    yfb a = yfb.a((TL_stories.TL_storyAlbum) tLObject5);
                    tfbVar.h.add(a);
                    tfbVar.g(true);
                    cncVar.a(a);
                    return;
                }
                if (tL_error5 == null || (S = LaunchActivity.S()) == null) {
                    c = 0;
                } else {
                    c = 0;
                    m41.b0(S).g0(tL_error5, false);
                }
                uv7 f3 = uv7.f(tfbVar.a);
                Object[] objArr = new Object[2];
                objArr[c] = Long.valueOf(tfbVar.b);
                objArr[1] = tfbVar;
                f3.k(uv7.m3, objArr);
                return;
            case 10:
                int i7 = 2;
                int i8 = 5;
                int i9 = 3;
                int i10 = 4;
                xfb xfbVar = (xfb) this.b;
                ArrayList arrayList6 = (ArrayList) this.d;
                cm7 cm7Var = (cm7) this.c;
                ArrayList arrayList7 = (ArrayList) this.e;
                int i11 = xfbVar.f;
                StringBuilder sb = new StringBuilder("StoriesList ");
                byte b2 = xfbVar.e;
                sb.append((int) b2);
                sb.append("{");
                long j6 = xfbVar.d;
                sb.append(j6);
                sb.append("} saveCache {");
                sb.append(egb.k0(arrayList6));
                ss9.r("}", sb);
                try {
                    SQLiteDatabase sQLiteDatabase = cm7Var.b;
                    SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("REPLACE INTO profile_stories VALUES(?, ?, ?, ?, ?, ?)");
                    try {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("DELETE FROM profile_stories_albums_links WHERE dialog_id = " + j6 + " AND album_id = " + i11).stepThis().dispose();
                        SQLitePreparedStatement executeFast2 = sQLiteDatabase.executeFast("REPLACE INTO profile_stories_albums_links VALUES(?, ?, ?, ?)");
                        int i12 = 0;
                        while (i12 < arrayList6.size()) {
                            try {
                                TL_stories.StoryItem storyItem = ((db7) arrayList6.get(i12)).l;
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
                                    executeFast.bindInteger(i8, xfbVar.m.contains(Integer.valueOf(storyItem.id)) ? 1 : 0);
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
                                    cm7Var.p(th, b);
                                    bm.f3(new ufb(xfbVar, b));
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
                        cm7Var.p(th, b);
                        bm.f3(new ufb(xfbVar, b));
                        return;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    z = true;
                    sQLitePreparedStatement = null;
                }
                bm.f3(new ufb(xfbVar, b));
                return;
            case 11:
                iib iibVar = (iib) this.b;
                String str3 = (String) this.c;
                int[][] iArr = (int[][]) this.d;
                cnc cncVar2 = (cnc) this.e;
                iibVar.getClass();
                bpc bpcVar = new bpc();
                bpcVar.J = true;
                bpcVar.Z = iibVar.c1;
                bpcVar.h = iibVar.k0;
                bpcVar.i = iibVar.l0;
                bpcVar.k = iibVar.i0;
                bpcVar.l = iibVar.j0;
                File file = iibVar.P0;
                bpcVar.B = file == null ? null : file.getPath();
                File file2 = iibVar.W0;
                bpcVar.D = file2 == null ? null : file2.getPath();
                File file3 = iibVar.X0;
                bpcVar.E = file3 == null ? null : file3.getPath();
                File file4 = iibVar.Y0;
                bpcVar.F = file4 == null ? null : file4.getPath();
                int r = MediaController.r(bpcVar.k, bpcVar.l, bpcVar.m, true);
                float f4 = 8.0f;
                if (!iibVar.K || str3 == null || iibVar.v()) {
                    i3 = 0;
                    File file5 = iibVar.Z0;
                    if (file5 != null) {
                        bpcVar.o = file5.getAbsolutePath();
                    } else {
                        bpcVar.o = str3;
                    }
                    bpcVar.I = true;
                    bpcVar.L = iibVar.S;
                    if (iibVar.v()) {
                        int i13 = 0;
                        boolean z4 = false;
                        while (i13 < iibVar.T.size()) {
                            iib iibVar2 = (iib) iibVar.T.get(i13);
                            if (iibVar2.K) {
                                iibVar2.k0 = Math.max(iibVar2.k0, iArr[i13][1]);
                                iibVar2.l0 = Math.max(iibVar2.l0, iArr[i13][2]);
                                f2 = f4;
                                iibVar2.h0 = Math.max(iibVar2.h0, iArr[i13][4]);
                                z4 = true;
                            } else {
                                f2 = f4;
                            }
                            i13++;
                            f4 = f2;
                            z4 = z4;
                        }
                        f = f4;
                        ArrayList a2 = apc.a(iibVar);
                        bpcVar.M = a2;
                        if (z4) {
                            int size = a2.size();
                            apc apcVar = null;
                            int i14 = 0;
                            long j7 = 0;
                            while (i14 < size) {
                                Object obj = a2.get(i14);
                                i14++;
                                apc apcVar2 = (apc) obj;
                                if (apcVar2.b) {
                                    long j8 = apcVar2.o;
                                    if (j8 > j7) {
                                        apcVar = apcVar2;
                                        j7 = j8;
                                    }
                                }
                            }
                            if (apcVar != null) {
                                float f5 = apcVar.o;
                                float f6 = apcVar.k;
                                float f7 = apcVar.j;
                                long j9 = (long) ((f6 - f7) * f5);
                                iibVar.h0 = j9;
                                bpcVar.v = j9;
                                bpcVar.r = j9;
                                j = -(apcVar.f + ((long) (f7 * f5)));
                                apcVar.f = j;
                                ArrayList arrayList8 = bpcVar.M;
                                int size2 = arrayList8.size();
                                int i15 = 0;
                                while (i15 < size2) {
                                    Object obj2 = arrayList8.get(i15);
                                    i15++;
                                    apc apcVar3 = (apc) obj2;
                                    if (apcVar3.b && apcVar3 != apcVar) {
                                        apcVar3.f += j;
                                    }
                                }
                                bpcVar.a = -1L;
                                bpcVar.b = -1L;
                                bpcVar.t = true;
                                bpcVar.j = -1;
                                bpcVar.u = 1.0f;
                                bpcVar.m = -1;
                                bpcVar.n = 30;
                                bpcVar.q = (long) (((iibVar.h0 / 1000.0f) * r) / f);
                                bpcVar.A = null;
                            }
                        } else {
                            long j10 = iibVar.S0;
                            iibVar.h0 = j10;
                            bpcVar.v = j10;
                            bpcVar.r = j10;
                        }
                    } else {
                        f = 8.0f;
                        if (iibVar.o0 != null) {
                            long j11 = (long) ((iibVar.t0 - iibVar.s0) * iibVar.q0);
                            iibVar.h0 = j11;
                            bpcVar.v = j11;
                            bpcVar.r = j11;
                        } else if (iibVar.y != null) {
                            long j12 = (long) ((iibVar.F - iibVar.E) * iibVar.C);
                            iibVar.h0 = j12;
                            bpcVar.v = j12;
                            bpcVar.r = j12;
                        } else {
                            long j13 = iibVar.S0;
                            iibVar.h0 = j13;
                            bpcVar.v = j13;
                            bpcVar.r = j13;
                        }
                    }
                    j = 0;
                    bpcVar.a = -1L;
                    bpcVar.b = -1L;
                    bpcVar.t = true;
                    bpcVar.j = -1;
                    bpcVar.u = 1.0f;
                    bpcVar.m = -1;
                    bpcVar.n = 30;
                    bpcVar.q = (long) (((iibVar.h0 / 1000.0f) * r) / f);
                    bpcVar.A = null;
                } else {
                    bpcVar.o = str3;
                    bpcVar.I = false;
                    i3 = 0;
                    bpcVar.n = Math.min(59, iArr[0][7]);
                    int B = MediaController.B(str3);
                    if (B == -1) {
                        B = iArr[0][3];
                    }
                    bpcVar.j = B;
                    if (B >= 1000000 || (arrayList = iibVar.T0) == null || arrayList.isEmpty()) {
                        int i16 = bpcVar.j;
                        if (i16 < 500000) {
                            bpcVar.m = 2500000;
                            bpcVar.j = -1;
                        } else {
                            bpcVar.m = Utilities.j(i16, 3000000, 500000);
                        }
                    } else {
                        bpcVar.m = 2000000;
                        bpcVar.j = -1;
                    }
                    StringBuilder sb2 = new StringBuilder("story bitrate, original = ");
                    sb2.append(bpcVar.j);
                    sb2.append(" => ");
                    o40.q(bpcVar.m, sb2);
                    int i17 = iArr[0][4];
                    long j14 = i17;
                    iibVar.h0 = j14;
                    bpcVar.v = j14 * 1000;
                    float f8 = j14;
                    long j15 = ((long) (iibVar.Z * f8)) * 1000;
                    bpcVar.a = j15;
                    long j16 = ((long) (iibVar.a0 * f8)) * 1000;
                    bpcVar.b = j16;
                    bpcVar.r = j16 - j15;
                    bpcVar.u = iibVar.P;
                    bpcVar.t = iibVar.Y;
                    bpcVar.q = (long) jo4.A(i17 / 1000.0f, r, 8.0f, r2[5]);
                    bpcVar.q = Math.max(iibVar.L.length(), bpcVar.q);
                    bpcVar.A = iibVar.a1;
                    File file6 = iibVar.Q0;
                    bpcVar.C = file6 != null ? file6.getPath() : null;
                    j = 0;
                }
                bpcVar.R = iibVar.a;
                bpcVar.T = iibVar.z0;
                bpcVar.S = iibVar.y0;
                bpcVar.c = -1L;
                nu6 nu6Var2 = iibVar.m0;
                if (nu6Var2 != null) {
                    nu6Var = nu6Var2.clone();
                    bpcVar.H = nu6Var;
                } else {
                    nu6Var = new nu6();
                    bpcVar.H = nu6Var;
                }
                nu6Var.B = new Matrix();
                bpcVar.H.B.set(iibVar.n0);
                bpcVar.G = iibVar.T0;
                bpcVar.P = Integer.valueOf(iibVar.A0);
                bpcVar.Q = Integer.valueOf(iibVar.B0);
                bpcVar.U = true;
                bpcVar.K = iibVar.d1;
                bpcVar.a0.clear();
                if (iibVar.v() && !iibVar.Y) {
                    ArrayList arrayList9 = bpcVar.M;
                    int size3 = arrayList9.size();
                    int i18 = i3;
                    while (i18 < size3) {
                        Object obj3 = arrayList9.get(i18);
                        i18++;
                        apc apcVar4 = (apc) obj3;
                        if (apcVar4.b && apcVar4.e > 0.0f && !apcVar4.c) {
                            MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo = new MediaCodecVideoConvertor.MixedSoundInfo(apcVar4.d);
                            mixedSoundInfo.volume = apcVar4.e;
                            float f9 = apcVar4.j;
                            float f10 = apcVar4.o;
                            mixedSoundInfo.audioOffset = ((long) (f9 * f10)) * 1000;
                            mixedSoundInfo.startTime = apcVar4.f * 1000;
                            mixedSoundInfo.duration = ((long) ((apcVar4.k - f9) * f10)) * 1000;
                            bpcVar.a0.add(mixedSoundInfo);
                        }
                    }
                }
                File file7 = iibVar.o0;
                if (file7 != null) {
                    MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo2 = new MediaCodecVideoConvertor.MixedSoundInfo(file7.getAbsolutePath());
                    mixedSoundInfo2.volume = iibVar.u0;
                    float f11 = iibVar.s0;
                    float f12 = iibVar.q0;
                    long j17 = ((long) (f11 * f12)) * 1000;
                    mixedSoundInfo2.audioOffset = j17;
                    if (iibVar.K) {
                        long j18 = ((long) (iibVar.r0 - (iibVar.Z * iibVar.h0))) * 1000;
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
                    mixedSoundInfo2.duration = ((long) ((iibVar.t0 - f11) * f12)) * 1000;
                    bpcVar.a0.add(mixedSoundInfo2);
                }
                String str4 = iibVar.y;
                if (str4 != null) {
                    MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo3 = new MediaCodecVideoConvertor.MixedSoundInfo(str4);
                    mixedSoundInfo3.volume = iibVar.G;
                    float f13 = iibVar.E;
                    float f14 = iibVar.C;
                    long j20 = ((long) (f13 * f14)) * 1000;
                    mixedSoundInfo3.audioOffset = j20;
                    if (iibVar.K) {
                        long j21 = ((long) (iibVar.D - (iibVar.Z * iibVar.h0))) * 1000;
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
                    mixedSoundInfo3.duration = ((long) ((iibVar.F - f13) * f14)) * 1000;
                    bpcVar.a0.add(mixedSoundInfo3);
                }
                cncVar2.a(bpcVar);
                return;
            case 12:
                wub wubVar = (wub) this.b;
                de deVar = (de) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.e;
                try {
                    deVar.dismiss();
                } catch (Exception e2) {
                    cg4.g(e2, true);
                }
                if (tLObject6 instanceof TLRPC.TL_boolTrue) {
                    oj7.s1(wubVar.d).K3(0);
                    return;
                }
                if (tL_error6 == null || tL_error6.code != -1000) {
                    String M0 = ki6.M0(2131751064, null);
                    if (tL_error6 != null) {
                        StringBuilder m2 = o40.m(M0, "\n");
                        m2.append(tL_error6.text);
                        M0 = m2.toString();
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wubVar.getContext());
                    String M02 = ki6.M0(R.string.AppName, null);
                    de deVar2 = alertDialog$Builder.a;
                    deVar2.S = M02;
                    deVar2.U = M0;
                    o40.v(null, 2131747473, alertDialog$Builder, null);
                    return;
                }
                return;
            case 13:
                TLObject tLObject7 = (TLObject) this.b;
                eyb eybVar = (eyb) this.c;
                fyb fybVar = (fyb) this.d;
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.e;
                gyb.A--;
                if (tLObject7 instanceof TLRPC.TL_theme) {
                    TLRPC.TL_theme tL_theme2 = (TLRPC.TL_theme) tLObject7;
                    TLRPC.ThemeSettings themeSettings = tL_theme2.settings.size() > 0 ? tL_theme2.settings.get(0) : null;
                    if (eybVar == null || themeSettings == null) {
                        TLRPC.Document document = tL_theme2.document;
                        if (document != null && document.id != tL_theme.document.id) {
                            if (eybVar != null) {
                                eybVar.r = tL_theme2;
                            } else {
                                fybVar.G = tL_theme2;
                                fybVar.H = false;
                                fybVar.h0 = null;
                                fybVar.i0 = null;
                                uv7.f(fybVar.F).a(fybVar, uv7.a2);
                                uv7.f(fybVar.F).a(fybVar, uv7.b2);
                                xf4 H = xf4.H(fybVar.F);
                                TLRPC.TL_theme tL_theme3 = fybVar.G;
                                H.Z(tL_theme3.document, tL_theme3, 1, 1);
                            }
                        }
                    } else {
                        if (fyb.a(eybVar, themeSettings)) {
                            z2 = false;
                        } else {
                            fyb.g(eybVar, themeSettings);
                            fyb fybVar2 = gyb.I;
                            if (fybVar2 == fybVar && fybVar2.Z == eybVar.a) {
                                gyb.r1(false, false);
                                gyb.G(a.b, false);
                                fyb fybVar3 = gyb.I;
                                gyb.J1(fybVar3, gyb.J == fybVar3, -1, null);
                            }
                            z2 = true;
                        }
                        TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                        eybVar.q = (wallPaper == null || (wallPaperSettings = wallPaper.settings) == null || !wallPaperSettings.motion) ? false : true;
                        r14 = z2;
                    }
                    if (gyb.A != 0) {
                        gyb.B = (int) (System.currentTimeMillis() / 1000);
                        gyb.w1(r14, false);
                        return;
                    }
                    return;
                }
                r14 = false;
                if (gyb.A != 0) {
                }
                break;
            case 14:
                ((u71) this.b).a(gyb.R0((File) this.c, (String) this.d, (String[]) this.e));
                return;
            case 15:
                a();
                return;
            case 16:
                bec becVar = (bec) this.b;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.e;
                ldc ldcVar = becVar.u1;
                aec aecVar = becVar.D1;
                becVar.h1 = null;
                if (tL_error7 != null && "TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error7.text)) {
                    becVar.P0();
                    return;
                }
                if (tLObject8 instanceof TLRPC.TL_messages_translateResult) {
                    TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) tLObject8;
                    if (!tL_messages_translateResult.result.isEmpty() && tL_messages_translateResult.result.get(0) != null && tL_messages_translateResult.result.get(0).text != null) {
                        becVar.K1 = false;
                        TLRPC.TL_textWithEntities H0 = bec.H0(tL_textWithEntities, tL_messages_translateResult.result.get(0));
                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(H0.text);
                        db7.b(valueOf, H0.entities, false, true, false, false, 0);
                        becVar.v1.setText(becVar.I0(valueOf));
                        aecVar.D(ldcVar);
                        return;
                    }
                }
                if (becVar.K1) {
                    becVar.dismiss();
                    uv7.e().k(uv7.U4, 1, ki6.M0(2131743504, null));
                    return;
                }
                n4c.x(null, 2131743504, new m41((FrameLayout) becVar.b, becVar.H0), null);
                wdc wdcVar = becVar.s1.e;
                String str5 = becVar.r1;
                becVar.q1 = str5;
                wdcVar.setText(bec.F0(str5, null, null, false));
                aecVar.D(ldcVar);
                return;
            case 17:
                lfc lfcVar = (lfc) this.b;
                db7 db7Var2 = (db7) this.c;
                e31 e31Var = (e31) this.d;
                kr2 kr2Var = (kr2) this.e;
                db7Var2.k.originalLanguage = "und";
                lfcVar.getMessagesStorage().c2(e31Var.a, db7Var2.k);
                lfcVar.M.remove(e31Var);
                kr2Var.a("und");
                return;
            case 18:
                lfc lfcVar2 = (lfc) this.b;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.c;
                String str6 = (String) this.d;
                jfc jfcVar = (jfc) this.e;
                storyItem2.detectedLng = str6;
                lfcVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                lfcVar2.K.remove(jfcVar);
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
                ((VideoAds) this.b).lambda$show$14((Context) this.c, (TLRPC.TL_sponsoredMessage) this.d, (v06) this.e);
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

    public /* synthetic */ d2b(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ d2b(Object obj, ArrayList arrayList, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = arrayList;
        this.c = obj2;
        this.e = obj3;
    }
}
