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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b2b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ b2b(r3b r3bVar, TL_stars.StarGift starGift, ArrayList arrayList, Runnable runnable) {
        this.a = (byte) 2;
        this.b = r3bVar;
        this.e = starGift;
        this.d = arrayList;
        this.c = runnable;
    }

    private final void a() {
        int i;
        d8c d8cVar = (d8c) this.b;
        TLObject tLObject = (TLObject) this.c;
        String str = (String) this.d;
        de deVar = (de) this.e;
        h8c h8cVar = d8cVar.a;
        if (tLObject != null) {
            TLRPC.Updates updates = (TLRPC.Updates) tLObject;
            for (int i2 = 0; i2 < updates.updates.size(); i2++) {
                if (updates.updates.get(i2) instanceof TL_update.TL_updateMessageID) {
                    TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) updates.updates.get(i2);
                    TLRPC.TL_messageActionTopicCreate tL_messageActionTopicCreate = new TLRPC.TL_messageActionTopicCreate();
                    tL_messageActionTopicCreate.title = str;
                    TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                    tL_messageService.action = tL_messageActionTopicCreate;
                    tL_messageService.peer_id = h8cVar.getMessagesController().y1(h8cVar.a);
                    tL_messageService.dialog_id = h8cVar.a;
                    tL_messageService.id = tL_updateMessageID.id;
                    tL_messageService.date = (int) (System.currentTimeMillis() / 1000);
                    ArrayList arrayList = new ArrayList();
                    i = ((e) h8cVar).currentAccount;
                    arrayList.add(new bb7(i, tL_messageService, false, false));
                    TLRPC.Chat M0 = h8cVar.getMessagesController().M0(Long.valueOf(-h8cVar.a));
                    TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                    tL_forumTopic.id = tL_updateMessageID.id;
                    long j = h8cVar.b;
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
                    tL_forumTopic.from_id = h8cVar.getMessagesController().y1(h8cVar.getUserConfig().n);
                    tL_forumTopic.notify_settings = new TLRPC.TL_peerNotifySettings();
                    tL_forumTopic.icon_color = h8cVar.F;
                    gw1 gw1Var = h8cVar.E;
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
                        h8cVar.getMessagesController().j4.q(h8cVar.a, tL_forumTopic, true);
                        h8cVar.finishFragment();
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", -h8cVar.a);
                        bundle.putInt("message_id", 1);
                        bundle.putInt("unread_count", 0);
                        bundle.putBoolean("historyPreloaded", false);
                        gw1 gw1Var2 = new gw1(bundle);
                        gw1Var2.Nb(arrayList, M0, tL_messageService.id, 1, 1, tL_forumTopic);
                        gw1Var2.c = true;
                        h8cVar.getMessagesController().j4.q(h8cVar.a, tL_forumTopic, true);
                        h8cVar.presentFragment(gw1Var2);
                    }
                }
            }
        }
        deVar.dismiss();
    }

    private final void b() {
        vhc vhcVar = (vhc) this.b;
        TLObject tLObject = (TLObject) this.c;
        String str = (String) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            vhcVar.e0(new apb((Object) vhcVar, (Object) str, (byte) 26));
            return;
        }
        if (tL_error == null || tL_error.text.startsWith("CODE_INVALID")) {
            vhcVar.z0();
        } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
            vhcVar.H0(ii6.M0(2131743489, null), tL_error.text);
        } else {
            int intValue = Utilities.z(tL_error.text).intValue();
            vhcVar.H0(ii6.M0(2131743489, null), ii6.a0("FloodWaitTime", null, 2131750640, intValue < 60 ? ii6.G(intValue, "Seconds", new Object[0]) : ii6.G(intValue / 60, "Minutes", new Object[0])));
        }
    }

    private final void c() {
        bjc bjcVar = (bjc) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        HashSet hashSet = (HashSet) this.c;
        ArrayList arrayList2 = (ArrayList) this.e;
        int i = bjcVar.a;
        mj7.s1(i).k4(arrayList, true);
        ArrayList arrayList3 = bjcVar.b;
        boolean isEmpty = arrayList3.isEmpty();
        int i2 = 0;
        while (i2 < arrayList3.size()) {
            ajc ajcVar = (ajc) arrayList3.get(i2);
            if (ajcVar == null || ajcVar.a() <= 0 || hashSet.contains(Long.valueOf(ajcVar.b))) {
                arrayList3.remove(i2);
                i2--;
            }
            i2++;
        }
        arrayList3.addAll(arrayList2);
        boolean isEmpty2 = arrayList3.isEmpty();
        bjcVar.c = true;
        bjcVar.d = false;
        if (isEmpty != isEmpty2) {
            sv7.f(i).k(sv7.g3, new Object[0]);
        }
        bjcVar.e();
        if (bjcVar.e) {
            bjcVar.e = false;
            bjcVar.d();
        }
    }

    private final void d() {
        String e;
        BufferedWriter bufferedWriter;
        it2 it2Var = (it2) this.b;
        String str = (String) this.c;
        Map map = (Map) this.d;
        List list = (List) this.e;
        hm7 hm7Var = (hm7) it2Var.a;
        AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) it2Var.h;
        if (((String) atomicMarkableReference.getReference()) != null) {
            hm7Var.i(str, (String) atomicMarkableReference.getReference());
        }
        if (!map.isEmpty()) {
            hm7Var.h(str, map, false);
        }
        if (list.isEmpty()) {
            return;
        }
        File b = hm7Var.a.b(str, "rollouts-state");
        if (list.isEmpty()) {
            hm7.g(b, "Rollout state is empty for session: " + str);
            return;
        }
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                e = hm7.e(list);
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(b), hm7.b));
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
            hm7.f(b);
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
        slc slcVar = (slc) this.b;
        String str = (String) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        TLObject tLObject = (TLObject) this.e;
        int i = slcVar.a;
        ArrayList arrayList = (ArrayList) slcVar.c.remove(str);
        if (arrayList != null) {
            int i2 = 0;
            if (tL_error == null) {
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                mj7.s1(i).k4(tL_contacts_resolvedPeer.users, false);
                mj7.s1(i).d4(tL_contacts_resolvedPeer.chats, false);
                am7.a0(i).q1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
                long C1 = bb7.C1(tL_contacts_resolvedPeer.peer);
                slcVar.b.put(str, new rlc(C1));
                while (i2 < arrayList.size()) {
                    ((zmc) arrayList.get(i2)).a(Long.valueOf(C1));
                    i2++;
                }
                return;
            }
            String str2 = tL_error.text;
            if (str2 != null && "STARREF_EXPIRED".equals(str2)) {
                while (i2 < arrayList.size()) {
                    ((zmc) arrayList.get(i2)).a(Long.MAX_VALUE);
                    i2++;
                }
                return;
            }
            while (i2 < arrayList.size()) {
                ((zmc) arrayList.get(i2)).a(null);
                i2++;
            }
            String str3 = tL_error.text;
            if (str3 == null || !str3.contains("FLOOD_WAIT") || (Q = LaunchActivity.Q()) == null) {
                return;
            }
            l4c.x(null, 2131750641, m41.b0(Q), null);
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
        lu6 lu6Var;
        long j2;
        long j3;
        long j4;
        long j5;
        ArrayList arrayList;
        boolean z2;
        TLRPC.WallPaperSettings wallPaperSettings;
        switch (this.a) {
            case 0:
                t4b t4bVar = (t4b) this.b;
                bb7 bb7Var = (bb7) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.e;
                t4bVar.j3 = true;
                t4bVar.h2(bb7Var, null);
                t4bVar.w2(0, true, null);
                rn4 rn4Var = t4bVar.R1;
                if (rn4Var != null) {
                    rn4Var.c(true);
                }
                e7b.v(t4bVar.a, false).L();
                v6b D = e7b.v(t4bVar.a, false).D(glc.h(t4bVar.a).e(), false);
                if (D != null) {
                    D.m(arrayList2, starGift);
                    return;
                }
                return;
            case 1:
                t4b t4bVar2 = (t4b) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) this.e;
                if (tL_error != null || !(tLObject instanceof TLRPC.Updates)) {
                    t4bVar2.j().g0(tL_error, false);
                    return;
                }
                t4bVar2.l2 = true;
                t4bVar2.q3 = null;
                t4bVar2.X0(inputSavedStarGift, (TLRPC.Updates) tLObject, new b1b(t4bVar2, (byte) 13));
                Utilities.d.b(new bra((Object) t4bVar2, (Object) tLObject, (byte) 14));
                return;
            case 2:
                r3b r3bVar = (r3b) this.b;
                TL_stars.StarGift starGift2 = (TL_stars.StarGift) this.e;
                ArrayList arrayList3 = (ArrayList) this.d;
                Runnable runnable = (Runnable) this.c;
                jo joVar = r3bVar.I;
                r3bVar.j0 = false;
                if (starGift2 != null) {
                    bm.f3(runnable);
                    return;
                }
                hb9 hb9Var = r3bVar.n0;
                if (hb9Var != null) {
                    hb9Var.d();
                    bm.g3(new hxa((byte) 3), 750L);
                }
                r3bVar.R.animate().alpha(0.0f).start();
                r3bVar.T.animate().alpha(1.0f).start();
                r3bVar.H.animate().alpha(1.0f).start();
                r3bVar.S.animate().alpha(0.0f).start();
                r3bVar.Q.animate().alpha(1.0f).start();
                r3bVar.N.setText(bm.V2(ii6.G(arrayList3.size(), "GiftCraftFailedText", new Object[0])));
                joVar.setText(ii6.M0(2131749732, null));
                joVar.setTranslationY(bm.M(6.0f));
                r3bVar.J.setAlpha(0.0f);
                if (r3bVar.P != null) {
                    int i4 = 0;
                    while (true) {
                        k35[] k35VarArr = r3bVar.P;
                        if (i4 < k35VarArr.length) {
                            bm.E2(k35VarArr[i4]);
                            i4++;
                        } else {
                            r3bVar.P = null;
                        }
                    }
                }
                r3bVar.P = new k35[arrayList3.size()];
                int i5 = 0;
                while (i5 < arrayList3.size()) {
                    TL_stars.StarGift starGift3 = (TL_stars.StarGift) arrayList3.get(i5);
                    k35 k35Var = new k35(r3bVar.a0, r3bVar.a, r3bVar.getContext());
                    k35Var.h(starGift3, false, false, false, false, true);
                    k35Var.y.setVisibility(8);
                    k35Var.setRibbonColor(-3065286);
                    mf0 mf0Var = k35Var.E;
                    FrameLayout.LayoutParams e = j3f.e(42, 42, 17);
                    k35Var.F = e;
                    mf0Var.setLayoutParams(e);
                    int i6 = i5 + 1;
                    boolean z3 = i6 >= arrayList3.size();
                    LinearLayout linearLayout = r3bVar.O;
                    r3bVar.P[i5] = k35Var;
                    linearLayout.addView(k35Var, j3f.q(74, 74, 0.0f, 51, 0, 0, z3 ? 0 : 6, 0));
                    i5 = i6;
                }
                return;
            case 3:
                ebb ebbVar = (ebb) this.b;
                am1 am1Var = (am1) this.c;
                String str = (String) this.d;
                sbb sbbVar = (sbb) this.e;
                tbb tbbVar = ebbVar.x;
                if (am1Var != null) {
                    tbbVar.V.o(str, am1Var);
                    if (!sbbVar.b && (i = sbbVar.a) >= 0) {
                        View m = tbbVar.U.m(i);
                        if (m instanceof ebb) {
                            ebbVar.r.e = am1Var;
                            ebb ebbVar2 = (ebb) m;
                            ebbVar2.b.u0.d(false, false);
                            ebbVar2.g(false);
                        }
                    }
                }
                tbbVar.d0();
                return;
            case 4:
                fbb fbbVar = (fbb) this.b;
                am1 am1Var2 = (am1) this.c;
                String str2 = (String) this.d;
                rmc rmcVar = (rmc) this.e;
                fbbVar.k = false;
                fbbVar.d = am1Var2;
                fbbVar.g = str2;
                dbb dbbVar = (dbb) rmcVar.run();
                if (dbbVar != null) {
                    dbbVar.e(fbbVar, true);
                    return;
                }
                return;
            case 5:
                jdb jdbVar = (jdb) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                hdb hdbVar = (hdb) this.d;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                if (!(tLObject2 instanceof TLRPC.TL_messageMediaDocument)) {
                    jdbVar.i();
                    jdbVar.n(tL_error2);
                    return;
                } else {
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) tLObject2;
                    hdbVar.e = qy6.c0(tL_messageMediaDocument.document, hdbVar.c);
                    hdbVar.f = tL_messageMediaDocument;
                    jdbVar.b();
                    return;
                }
            case 6:
                jdb jdbVar2 = (jdb) this.b;
                ArrayList arrayList4 = (ArrayList) this.d;
                vi8 vi8Var = (vi8) this.c;
                gdb gdbVar = (gdb) this.e;
                jdbVar2.H = true;
                jdbVar2.I = (gdb[]) arrayList4.toArray(new gdb[0]);
                vi8Var.a(gdbVar);
                return;
            case 7:
                wj8 wj8Var = (wj8) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers = (TLRPC.TL_messages_getAttachedStickers) this.e;
                wj8Var.V1 = 0;
                if (tL_error3 != null || !(tLObject3 instanceof Vector)) {
                    dk.c0(wj8Var.a, tL_error3, wj8Var.B1, tL_messages_getAttachedStickers, new Object[0]);
                    wj8Var.dismiss();
                    return;
                }
                Vector vector = (Vector) tLObject3;
                if (vector.objects.isEmpty()) {
                    wj8Var.dismiss();
                    return;
                }
                if (vector.objects.size() == 1) {
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) vector.objects.get(0);
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                    wj8Var.L1 = tL_inputStickerSetID;
                    TLRPC.StickerSet stickerSet2 = stickerSetCovered.set;
                    tL_inputStickerSetID.id = stickerSet2.id;
                    tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                    wj8Var.G0();
                    return;
                }
                ArrayList arrayList5 = new ArrayList();
                wj8Var.M1 = arrayList5;
                arrayList5.addAll(vector.objects);
                wj8Var.i1.setLayoutParams(j3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
                wj8Var.m1.setVisibility(8);
                wj8Var.z1[0].setVisibility(8);
                wj8Var.j1.f();
                return;
            case 8:
                qeb qebVar = (qeb) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                qy6 qy6Var = (qy6) this.e;
                qebVar.V1 = 0;
                if (tL_error4 != null) {
                    qebVar.dismiss();
                    e eVar = qebVar.B1;
                    if (eVar != null) {
                        l4c.x(null, 2131754378, m41.b0(eVar), null);
                        return;
                    }
                    return;
                }
                dl8 dl8Var = new dl8(qebVar, (byte) 3);
                dl8Var.addTarget(qebVar.b);
                TransitionManager.beginDelayedTransition(qebVar.c, dl8Var);
                qebVar.n1.setVisibility(0);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject4;
                qebVar.I1 = tL_messages_stickerSet;
                qy6Var.M1(tL_messages_stickerSet, false);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = qebVar.I1;
                if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.documents.isEmpty()) {
                    qebVar.dismiss();
                    return;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = qebVar.I1;
                qebVar.X1 = (tL_messages_stickerSet3 == null || (stickerSet = tL_messages_stickerSet3.set) == null || stickerSet.masks) ? false : true;
                qebVar.y0();
                qy6Var.s1(qebVar.I1);
                qebVar.Q0();
                qebVar.O0();
                qebVar.N0();
                qebVar.j1.f();
                return;
            case 9:
                rfb rfbVar = (rfb) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                zmc zmcVar = (zmc) this.d;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.e;
                rfbVar.i = false;
                if (tLObject5 instanceof TL_stories.TL_storyAlbum) {
                    wfb a = wfb.a((TL_stories.TL_storyAlbum) tLObject5);
                    rfbVar.h.add(a);
                    rfbVar.g(true);
                    zmcVar.a(a);
                    return;
                }
                if (tL_error5 == null || (S = LaunchActivity.S()) == null) {
                    c = 0;
                } else {
                    c = 0;
                    m41.b0(S).g0(tL_error5, false);
                }
                sv7 f3 = sv7.f(rfbVar.a);
                Object[] objArr = new Object[2];
                objArr[c] = Long.valueOf(rfbVar.b);
                objArr[1] = rfbVar;
                f3.k(sv7.m3, objArr);
                return;
            case 10:
                int i7 = 2;
                int i8 = 5;
                int i9 = 3;
                int i10 = 4;
                vfb vfbVar = (vfb) this.b;
                ArrayList arrayList6 = (ArrayList) this.d;
                am7 am7Var = (am7) this.c;
                ArrayList arrayList7 = (ArrayList) this.e;
                int i11 = vfbVar.f;
                StringBuilder sb = new StringBuilder("StoriesList ");
                byte b2 = vfbVar.e;
                sb.append((int) b2);
                sb.append("{");
                long j6 = vfbVar.d;
                sb.append(j6);
                sb.append("} saveCache {");
                sb.append(cgb.k0(arrayList6));
                qs9.r("}", sb);
                try {
                    SQLiteDatabase sQLiteDatabase = am7Var.b;
                    SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("REPLACE INTO profile_stories VALUES(?, ?, ?, ?, ?, ?)");
                    try {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("DELETE FROM profile_stories_albums_links WHERE dialog_id = " + j6 + " AND album_id = " + i11).stepThis().dispose();
                        SQLitePreparedStatement executeFast2 = sQLiteDatabase.executeFast("REPLACE INTO profile_stories_albums_links VALUES(?, ?, ?, ?)");
                        int i12 = 0;
                        while (i12 < arrayList6.size()) {
                            try {
                                TL_stories.StoryItem storyItem = ((bb7) arrayList6.get(i12)).l;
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
                                    executeFast.bindInteger(i8, vfbVar.m.contains(Integer.valueOf(storyItem.id)) ? 1 : 0);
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
                                    am7Var.p(th, b);
                                    bm.f3(new sfb(vfbVar, b));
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
                        am7Var.p(th, b);
                        bm.f3(new sfb(vfbVar, b));
                        return;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    z = true;
                    sQLitePreparedStatement = null;
                }
                bm.f3(new sfb(vfbVar, b));
                return;
            case 11:
                gib gibVar = (gib) this.b;
                String str3 = (String) this.c;
                int[][] iArr = (int[][]) this.d;
                zmc zmcVar2 = (zmc) this.e;
                gibVar.getClass();
                zoc zocVar = new zoc();
                zocVar.J = true;
                zocVar.Z = gibVar.c1;
                zocVar.h = gibVar.k0;
                zocVar.i = gibVar.l0;
                zocVar.k = gibVar.i0;
                zocVar.l = gibVar.j0;
                File file = gibVar.P0;
                zocVar.B = file == null ? null : file.getPath();
                File file2 = gibVar.W0;
                zocVar.D = file2 == null ? null : file2.getPath();
                File file3 = gibVar.X0;
                zocVar.E = file3 == null ? null : file3.getPath();
                File file4 = gibVar.Y0;
                zocVar.F = file4 == null ? null : file4.getPath();
                int r = MediaController.r(zocVar.k, zocVar.l, zocVar.m, true);
                float f4 = 8.0f;
                if (!gibVar.K || str3 == null || gibVar.v()) {
                    i3 = 0;
                    File file5 = gibVar.Z0;
                    if (file5 != null) {
                        zocVar.o = file5.getAbsolutePath();
                    } else {
                        zocVar.o = str3;
                    }
                    zocVar.I = true;
                    zocVar.L = gibVar.S;
                    if (gibVar.v()) {
                        int i13 = 0;
                        boolean z4 = false;
                        while (i13 < gibVar.T.size()) {
                            gib gibVar2 = (gib) gibVar.T.get(i13);
                            if (gibVar2.K) {
                                gibVar2.k0 = Math.max(gibVar2.k0, iArr[i13][1]);
                                gibVar2.l0 = Math.max(gibVar2.l0, iArr[i13][2]);
                                f2 = f4;
                                gibVar2.h0 = Math.max(gibVar2.h0, iArr[i13][4]);
                                z4 = true;
                            } else {
                                f2 = f4;
                            }
                            i13++;
                            f4 = f2;
                            z4 = z4;
                        }
                        f = f4;
                        ArrayList a2 = yoc.a(gibVar);
                        zocVar.M = a2;
                        if (z4) {
                            int size = a2.size();
                            yoc yocVar = null;
                            int i14 = 0;
                            long j7 = 0;
                            while (i14 < size) {
                                Object obj = a2.get(i14);
                                i14++;
                                yoc yocVar2 = (yoc) obj;
                                if (yocVar2.b) {
                                    long j8 = yocVar2.o;
                                    if (j8 > j7) {
                                        yocVar = yocVar2;
                                        j7 = j8;
                                    }
                                }
                            }
                            if (yocVar != null) {
                                float f5 = yocVar.o;
                                float f6 = yocVar.k;
                                float f7 = yocVar.j;
                                long j9 = (long) ((f6 - f7) * f5);
                                gibVar.h0 = j9;
                                zocVar.v = j9;
                                zocVar.r = j9;
                                j = -(yocVar.f + ((long) (f7 * f5)));
                                yocVar.f = j;
                                ArrayList arrayList8 = zocVar.M;
                                int size2 = arrayList8.size();
                                int i15 = 0;
                                while (i15 < size2) {
                                    Object obj2 = arrayList8.get(i15);
                                    i15++;
                                    yoc yocVar3 = (yoc) obj2;
                                    if (yocVar3.b && yocVar3 != yocVar) {
                                        yocVar3.f += j;
                                    }
                                }
                                zocVar.a = -1L;
                                zocVar.b = -1L;
                                zocVar.t = true;
                                zocVar.j = -1;
                                zocVar.u = 1.0f;
                                zocVar.m = -1;
                                zocVar.n = 30;
                                zocVar.q = (long) (((gibVar.h0 / 1000.0f) * r) / f);
                                zocVar.A = null;
                            }
                        } else {
                            long j10 = gibVar.S0;
                            gibVar.h0 = j10;
                            zocVar.v = j10;
                            zocVar.r = j10;
                        }
                    } else {
                        f = 8.0f;
                        if (gibVar.o0 != null) {
                            long j11 = (long) ((gibVar.t0 - gibVar.s0) * gibVar.q0);
                            gibVar.h0 = j11;
                            zocVar.v = j11;
                            zocVar.r = j11;
                        } else if (gibVar.y != null) {
                            long j12 = (long) ((gibVar.F - gibVar.E) * gibVar.C);
                            gibVar.h0 = j12;
                            zocVar.v = j12;
                            zocVar.r = j12;
                        } else {
                            long j13 = gibVar.S0;
                            gibVar.h0 = j13;
                            zocVar.v = j13;
                            zocVar.r = j13;
                        }
                    }
                    j = 0;
                    zocVar.a = -1L;
                    zocVar.b = -1L;
                    zocVar.t = true;
                    zocVar.j = -1;
                    zocVar.u = 1.0f;
                    zocVar.m = -1;
                    zocVar.n = 30;
                    zocVar.q = (long) (((gibVar.h0 / 1000.0f) * r) / f);
                    zocVar.A = null;
                } else {
                    zocVar.o = str3;
                    zocVar.I = false;
                    i3 = 0;
                    zocVar.n = Math.min(59, iArr[0][7]);
                    int B = MediaController.B(str3);
                    if (B == -1) {
                        B = iArr[0][3];
                    }
                    zocVar.j = B;
                    if (B >= 1000000 || (arrayList = gibVar.T0) == null || arrayList.isEmpty()) {
                        int i16 = zocVar.j;
                        if (i16 < 500000) {
                            zocVar.m = 2500000;
                            zocVar.j = -1;
                        } else {
                            zocVar.m = Utilities.j(i16, 3000000, 500000);
                        }
                    } else {
                        zocVar.m = 2000000;
                        zocVar.j = -1;
                    }
                    StringBuilder sb2 = new StringBuilder("story bitrate, original = ");
                    sb2.append(zocVar.j);
                    sb2.append(" => ");
                    o40.q(zocVar.m, sb2);
                    int i17 = iArr[0][4];
                    long j14 = i17;
                    gibVar.h0 = j14;
                    zocVar.v = j14 * 1000;
                    float f8 = j14;
                    long j15 = ((long) (gibVar.Z * f8)) * 1000;
                    zocVar.a = j15;
                    long j16 = ((long) (gibVar.a0 * f8)) * 1000;
                    zocVar.b = j16;
                    zocVar.r = j16 - j15;
                    zocVar.u = gibVar.P;
                    zocVar.t = gibVar.Y;
                    zocVar.q = (long) jo4.A(i17 / 1000.0f, r, 8.0f, r2[5]);
                    zocVar.q = Math.max(gibVar.L.length(), zocVar.q);
                    zocVar.A = gibVar.a1;
                    File file6 = gibVar.Q0;
                    zocVar.C = file6 != null ? file6.getPath() : null;
                    j = 0;
                }
                zocVar.R = gibVar.a;
                zocVar.T = gibVar.z0;
                zocVar.S = gibVar.y0;
                zocVar.c = -1L;
                lu6 lu6Var2 = gibVar.m0;
                if (lu6Var2 != null) {
                    lu6Var = lu6Var2.clone();
                    zocVar.H = lu6Var;
                } else {
                    lu6Var = new lu6();
                    zocVar.H = lu6Var;
                }
                lu6Var.B = new Matrix();
                zocVar.H.B.set(gibVar.n0);
                zocVar.G = gibVar.T0;
                zocVar.P = Integer.valueOf(gibVar.A0);
                zocVar.Q = Integer.valueOf(gibVar.B0);
                zocVar.U = true;
                zocVar.K = gibVar.d1;
                zocVar.a0.clear();
                if (gibVar.v() && !gibVar.Y) {
                    ArrayList arrayList9 = zocVar.M;
                    int size3 = arrayList9.size();
                    int i18 = i3;
                    while (i18 < size3) {
                        Object obj3 = arrayList9.get(i18);
                        i18++;
                        yoc yocVar4 = (yoc) obj3;
                        if (yocVar4.b && yocVar4.e > 0.0f && !yocVar4.c) {
                            MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo = new MediaCodecVideoConvertor.MixedSoundInfo(yocVar4.d);
                            mixedSoundInfo.volume = yocVar4.e;
                            float f9 = yocVar4.j;
                            float f10 = yocVar4.o;
                            mixedSoundInfo.audioOffset = ((long) (f9 * f10)) * 1000;
                            mixedSoundInfo.startTime = yocVar4.f * 1000;
                            mixedSoundInfo.duration = ((long) ((yocVar4.k - f9) * f10)) * 1000;
                            zocVar.a0.add(mixedSoundInfo);
                        }
                    }
                }
                File file7 = gibVar.o0;
                if (file7 != null) {
                    MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo2 = new MediaCodecVideoConvertor.MixedSoundInfo(file7.getAbsolutePath());
                    mixedSoundInfo2.volume = gibVar.u0;
                    float f11 = gibVar.s0;
                    float f12 = gibVar.q0;
                    long j17 = ((long) (f11 * f12)) * 1000;
                    mixedSoundInfo2.audioOffset = j17;
                    if (gibVar.K) {
                        long j18 = ((long) (gibVar.r0 - (gibVar.Z * gibVar.h0))) * 1000;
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
                    mixedSoundInfo2.duration = ((long) ((gibVar.t0 - f11) * f12)) * 1000;
                    zocVar.a0.add(mixedSoundInfo2);
                }
                String str4 = gibVar.y;
                if (str4 != null) {
                    MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo3 = new MediaCodecVideoConvertor.MixedSoundInfo(str4);
                    mixedSoundInfo3.volume = gibVar.G;
                    float f13 = gibVar.E;
                    float f14 = gibVar.C;
                    long j20 = ((long) (f13 * f14)) * 1000;
                    mixedSoundInfo3.audioOffset = j20;
                    if (gibVar.K) {
                        long j21 = ((long) (gibVar.D - (gibVar.Z * gibVar.h0))) * 1000;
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
                    mixedSoundInfo3.duration = ((long) ((gibVar.F - f13) * f14)) * 1000;
                    zocVar.a0.add(mixedSoundInfo3);
                }
                zmcVar2.a(zocVar);
                return;
            case 12:
                uub uubVar = (uub) this.b;
                de deVar = (de) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.e;
                try {
                    deVar.dismiss();
                } catch (Exception e2) {
                    cg4.g(e2, true);
                }
                if (tLObject6 instanceof TLRPC.TL_boolTrue) {
                    mj7.s1(uubVar.d).K3(0);
                    return;
                }
                if (tL_error6 == null || tL_error6.code != -1000) {
                    String M0 = ii6.M0(2131751064, null);
                    if (tL_error6 != null) {
                        StringBuilder m2 = o40.m(M0, "\n");
                        m2.append(tL_error6.text);
                        M0 = m2.toString();
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(uubVar.getContext());
                    String M02 = ii6.M0(R.string.AppName, null);
                    de deVar2 = alertDialog$Builder.a;
                    deVar2.S = M02;
                    deVar2.U = M0;
                    o40.v(null, 2131747473, alertDialog$Builder, null);
                    return;
                }
                return;
            case 13:
                TLObject tLObject7 = (TLObject) this.b;
                cyb cybVar = (cyb) this.c;
                dyb dybVar = (dyb) this.d;
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.e;
                eyb.A--;
                if (tLObject7 instanceof TLRPC.TL_theme) {
                    TLRPC.TL_theme tL_theme2 = (TLRPC.TL_theme) tLObject7;
                    TLRPC.ThemeSettings themeSettings = tL_theme2.settings.size() > 0 ? tL_theme2.settings.get(0) : null;
                    if (cybVar == null || themeSettings == null) {
                        TLRPC.Document document = tL_theme2.document;
                        if (document != null && document.id != tL_theme.document.id) {
                            if (cybVar != null) {
                                cybVar.r = tL_theme2;
                            } else {
                                dybVar.G = tL_theme2;
                                dybVar.H = false;
                                dybVar.h0 = null;
                                dybVar.i0 = null;
                                sv7.f(dybVar.F).a(dybVar, sv7.a2);
                                sv7.f(dybVar.F).a(dybVar, sv7.b2);
                                xf4 H = xf4.H(dybVar.F);
                                TLRPC.TL_theme tL_theme3 = dybVar.G;
                                H.Z(tL_theme3.document, tL_theme3, 1, 1);
                            }
                        }
                    } else {
                        if (dyb.a(cybVar, themeSettings)) {
                            z2 = false;
                        } else {
                            dyb.g(cybVar, themeSettings);
                            dyb dybVar2 = eyb.I;
                            if (dybVar2 == dybVar && dybVar2.Z == cybVar.a) {
                                eyb.r1(false, false);
                                eyb.G(a.b, false);
                                dyb dybVar3 = eyb.I;
                                eyb.J1(dybVar3, eyb.J == dybVar3, -1, null);
                            }
                            z2 = true;
                        }
                        TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                        cybVar.q = (wallPaper == null || (wallPaperSettings = wallPaper.settings) == null || !wallPaperSettings.motion) ? false : true;
                        r14 = z2;
                    }
                    if (eyb.A != 0) {
                        eyb.B = (int) (System.currentTimeMillis() / 1000);
                        eyb.w1(r14, false);
                        return;
                    }
                    return;
                }
                r14 = false;
                if (eyb.A != 0) {
                }
                break;
            case 14:
                ((u71) this.b).a(eyb.R0((File) this.c, (String) this.d, (String[]) this.e));
                return;
            case 15:
                a();
                return;
            case 16:
                zdc zdcVar = (zdc) this.b;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.e;
                jdc jdcVar = zdcVar.u1;
                ydc ydcVar = zdcVar.D1;
                zdcVar.h1 = null;
                if (tL_error7 != null && "TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error7.text)) {
                    zdcVar.P0();
                    return;
                }
                if (tLObject8 instanceof TLRPC.TL_messages_translateResult) {
                    TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) tLObject8;
                    if (!tL_messages_translateResult.result.isEmpty() && tL_messages_translateResult.result.get(0) != null && tL_messages_translateResult.result.get(0).text != null) {
                        zdcVar.K1 = false;
                        TLRPC.TL_textWithEntities H0 = zdc.H0(tL_textWithEntities, tL_messages_translateResult.result.get(0));
                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(H0.text);
                        bb7.b(valueOf, H0.entities, false, true, false, false, 0);
                        zdcVar.v1.setText(zdcVar.I0(valueOf));
                        ydcVar.D(jdcVar);
                        return;
                    }
                }
                if (zdcVar.K1) {
                    zdcVar.dismiss();
                    sv7.e().k(sv7.U4, 1, ii6.M0(2131743504, null));
                    return;
                }
                l4c.x(null, 2131743504, new m41((FrameLayout) zdcVar.b, zdcVar.H0), null);
                udc udcVar = zdcVar.s1.e;
                String str5 = zdcVar.r1;
                zdcVar.q1 = str5;
                udcVar.setText(zdc.F0(str5, null, null, false));
                ydcVar.D(jdcVar);
                return;
            case 17:
                jfc jfcVar = (jfc) this.b;
                bb7 bb7Var2 = (bb7) this.c;
                e31 e31Var = (e31) this.d;
                kr2 kr2Var = (kr2) this.e;
                bb7Var2.k.originalLanguage = "und";
                jfcVar.getMessagesStorage().c2(e31Var.a, bb7Var2.k);
                jfcVar.M.remove(e31Var);
                kr2Var.a("und");
                return;
            case 18:
                jfc jfcVar2 = (jfc) this.b;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.c;
                String str6 = (String) this.d;
                hfc hfcVar = (hfc) this.e;
                storyItem2.detectedLng = str6;
                jfcVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                jfcVar2.K.remove(hfcVar);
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
                ((VideoAds) this.b).lambda$show$14((Context) this.c, (TLRPC.TL_sponsoredMessage) this.d, (t06) this.e);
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

    public /* synthetic */ b2b(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ b2b(Object obj, ArrayList arrayList, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = arrayList;
        this.c = obj2;
        this.e = obj3;
    }
}
