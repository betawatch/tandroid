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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class r9b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ r9b(luc lucVar, String str, TLRPC.TL_error tL_error, TLObject tLObject) {
        this.a = (byte) 24;
        this.b = lucVar;
        this.d = str;
        this.e = tL_error;
        this.c = tLObject;
    }

    private final void a() {
        int i;
        mgc mgcVar = (mgc) this.b;
        TLObject tLObject = (TLObject) this.c;
        String str = (String) this.d;
        ee eeVar = (ee) this.e;
        qgc qgcVar = mgcVar.a;
        if (tLObject != null) {
            TLRPC.Updates updates = (TLRPC.Updates) tLObject;
            for (int i2 = 0; i2 < updates.updates.size(); i2++) {
                if (updates.updates.get(i2) instanceof TL_update.TL_updateMessageID) {
                    TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) updates.updates.get(i2);
                    TLRPC.TL_messageActionTopicCreate tL_messageActionTopicCreate = new TLRPC.TL_messageActionTopicCreate();
                    tL_messageActionTopicCreate.title = str;
                    TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                    tL_messageService.action = tL_messageActionTopicCreate;
                    tL_messageService.peer_id = qgcVar.getMessagesController().y1(qgcVar.a);
                    tL_messageService.dialog_id = qgcVar.a;
                    tL_messageService.id = tL_updateMessageID.id;
                    tL_messageService.date = (int) (System.currentTimeMillis() / 1000);
                    ArrayList arrayList = new ArrayList();
                    i = ((e) qgcVar).currentAccount;
                    arrayList.add(new ug7(i, tL_messageService, false, false));
                    TLRPC.Chat M0 = qgcVar.getMessagesController().M0(Long.valueOf(-qgcVar.a));
                    TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                    tL_forumTopic.id = tL_updateMessageID.id;
                    long j = qgcVar.b;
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
                    tL_forumTopic.from_id = qgcVar.getMessagesController().y1(qgcVar.getUserConfig().n);
                    tL_forumTopic.notify_settings = new TLRPC.TL_peerNotifySettings();
                    tL_forumTopic.icon_color = qgcVar.I;
                    zw1 zw1Var = qgcVar.H;
                    if (zw1Var != null) {
                        zw1Var.kb();
                        zw1Var.ob();
                        zw1Var.Vb(arrayList, M0, tL_messageService.id, 1, 1, tL_forumTopic);
                        zw1Var.c = true;
                        zw1Var.T6();
                        zw1Var.Ed(true);
                        zw1Var.s1.n(true);
                        zw1Var.Kd();
                        zw1Var.j2.setCurrentTopic(zw1Var.c());
                        zw1Var.Hd(true);
                        zw1Var.Vc(true);
                        zw1Var.H7(true);
                        zw1Var.N4(true, true);
                        zw1Var.db();
                        qgcVar.getMessagesController().m4.q(qgcVar.a, tL_forumTopic, true);
                        qgcVar.finishFragment();
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", -qgcVar.a);
                        bundle.putInt("message_id", 1);
                        bundle.putInt("unread_count", 0);
                        bundle.putBoolean("historyPreloaded", false);
                        zw1 zw1Var2 = new zw1(bundle);
                        zw1Var2.Vb(arrayList, M0, tL_messageService.id, 1, 1, tL_forumTopic);
                        zw1Var2.c = true;
                        qgcVar.getMessagesController().m4.q(qgcVar.a, tL_forumTopic, true);
                        qgcVar.presentFragment(zw1Var2);
                    }
                }
            }
        }
        eeVar.dismiss();
    }

    private final void b() {
        boc bocVar = (boc) this.b;
        ug7 ug7Var = (ug7) this.c;
        w31 w31Var = (w31) this.d;
        ps2 ps2Var = (ps2) this.e;
        ug7Var.k.originalLanguage = "und";
        bocVar.getMessagesStorage().c2(w31Var.a, ug7Var.k);
        bocVar.P.remove(w31Var);
        ps2Var.a("und");
    }

    private final void c() {
        boc bocVar = (boc) this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
        String str = (String) this.d;
        znc zncVar = (znc) this.e;
        storyItem.detectedLng = str;
        bocVar.getMessagesController().O1().k.h(storyItem.dialogId, storyItem);
        bocVar.N.remove(zncVar);
    }

    private final void d() {
        mqc mqcVar = (mqc) this.b;
        TLObject tLObject = (TLObject) this.c;
        String str = (String) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            mqcVar.k0(new nic((Object) mqcVar, (Object) str, (byte) 12));
            return;
        }
        if (tL_error == null || tL_error.text.startsWith("CODE_INVALID")) {
            mqcVar.G0();
        } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
            mqcVar.O0(on6.M0(2131743453, null), tL_error.text);
        } else {
            int intValue = Utilities.z(tL_error.text).intValue();
            mqcVar.O0(on6.M0(2131743453, null), on6.a0("FloodWaitTime", null, 2131750640, intValue < 60 ? on6.G(intValue, "Seconds", new Object[0]) : on6.G(intValue / 60, "Minutes", new Object[0])));
        }
    }

    private final void e() {
        src srcVar = (src) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        int i = srcVar.a;
        ep7.s1(i).k4(arrayList, true);
        ArrayList arrayList3 = srcVar.b;
        boolean isEmpty = arrayList3.isEmpty();
        int i2 = 0;
        while (i2 < arrayList3.size()) {
            rrc rrcVar = (rrc) arrayList3.get(i2);
            if (rrcVar == null || rrcVar.a() <= 0 || hashSet.contains(Long.valueOf(rrcVar.b))) {
                arrayList3.remove(i2);
                i2--;
            }
            i2++;
        }
        arrayList3.addAll(arrayList2);
        boolean isEmpty2 = arrayList3.isEmpty();
        srcVar.c = true;
        srcVar.d = false;
        if (isEmpty != isEmpty2) {
            v18.f(i).k(v18.g3, new Object[0]);
        }
        srcVar.e();
        if (srcVar.e) {
            srcVar.e = false;
            srcVar.d();
        }
    }

    private final void f() {
        String e;
        BufferedWriter bufferedWriter;
        nu2 nu2Var = (nu2) this.b;
        String str = (String) this.c;
        Map map = (Map) this.d;
        List list = (List) this.e;
        as7 as7Var = (as7) nu2Var.a;
        AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) nu2Var.h;
        if (((String) atomicMarkableReference.getReference()) != null) {
            as7Var.i(str, (String) atomicMarkableReference.getReference());
        }
        if (!map.isEmpty()) {
            as7Var.h(str, map, false);
        }
        if (list.isEmpty()) {
            return;
        }
        File b = as7Var.a.b(str, "rollouts-state");
        if (list.isEmpty()) {
            as7.g(b, "Rollout state is empty for session: " + str);
            return;
        }
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                e = as7.e(list);
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(b), as7.b));
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e2) {
            e = e2;
        }
        try {
            bufferedWriter.write(e);
            bufferedWriter.flush();
            yq2.b(bufferedWriter, "Failed to close rollouts state file.");
        } catch (Exception e3) {
            e = e3;
            bufferedWriter2 = bufferedWriter;
            Log.w("FirebaseCrashlytics", "Error serializing rollouts state.", e);
            as7.f(b);
            yq2.b(bufferedWriter2, "Failed to close rollouts state file.");
        } catch (Throwable th2) {
            th = th2;
            bufferedWriter2 = bufferedWriter;
            yq2.b(bufferedWriter2, "Failed to close rollouts state file.");
            throw th;
        }
    }

    private final void g() {
        e Q;
        luc lucVar = (luc) this.b;
        String str = (String) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        TLObject tLObject = (TLObject) this.c;
        int i = lucVar.a;
        ArrayList arrayList = (ArrayList) lucVar.c.remove(str);
        if (arrayList != null) {
            int i2 = 0;
            if (tL_error == null) {
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                ep7.s1(i).k4(tL_contacts_resolvedPeer.users, false);
                ep7.s1(i).d4(tL_contacts_resolvedPeer.chats, false);
                sr7.a0(i).q1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
                long C1 = ug7.C1(tL_contacts_resolvedPeer.peer);
                lucVar.b.put(str, new kuc(C1));
                while (i2 < arrayList.size()) {
                    ((yvc) arrayList.get(i2)).a(Long.valueOf(C1));
                    i2++;
                }
                return;
            }
            String str2 = tL_error.text;
            if (str2 != null && "STARREF_EXPIRED".equals(str2)) {
                while (i2 < arrayList.size()) {
                    ((yvc) arrayList.get(i2)).a(Long.MAX_VALUE);
                    i2++;
                }
                return;
            }
            while (i2 < arrayList.size()) {
                ((yvc) arrayList.get(i2)).a(null);
                i2++;
            }
            String str3 = tL_error.text;
            if (str3 == null || !str3.contains("FLOOD_WAIT") || (Q = LaunchActivity.Q()) == null) {
                return;
            }
            cyb.v(null, 2131750641, d51.b0(Q), null);
        }
    }

    private final void h() {
        ((VideoAds) this.b).lambda$show$14((Context) this.c, (TLRPC.TL_sponsoredMessage) this.d, (y56) this.e);
    }

    private final void i() {
        VoIPPreNotificationService.lambda$acknowledge$2((TLObject) this.c, (TLRPC.TL_error) this.e, (Context) this.b, (Runnable) this.d);
    }

    private final void j() {
        ((VoIPService) this.b).lambda$startGroupCheckShortpoll$66((TLRPC.TL_error) this.e, (TLObject) this.c, (TL_phone.checkGroupCall) this.d);
    }

    private final void k() {
        ((VoIPService) this.b).lambda$startConferenceGroupCall$34((TLObject) this.c, (k5) this.d, (TLRPC.TL_error) this.e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v9, types: [boolean] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        TLRPC.StickerSet stickerSet;
        char c;
        e S;
        SQLitePreparedStatement sQLitePreparedStatement;
        byte b;
        int i2;
        int i3;
        int i4;
        float f;
        long j;
        float f2;
        h07 h07Var;
        long j2;
        long j3;
        long j4;
        long j5;
        ArrayList arrayList;
        boolean z;
        TLRPC.WallPaperSettings wallPaperSettings;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        SQLitePreparedStatement sQLitePreparedStatement3 = null;
        int i5 = 1;
        r15 = true;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                pcb pcbVar = (pcb) this.b;
                TLObject tLObject = (TLObject) this.c;
                eza ezaVar = (eza) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                if (!(tLObject instanceof TLRPC.TL_messages_chatFull)) {
                    w41 Z = pcbVar.j().Z(tL_error);
                    Z.u = true;
                    Z.j();
                    return;
                }
                TLRPC.TL_messages_chatFull tL_messages_chatFull = (TLRPC.TL_messages_chatFull) tLObject;
                ep7.s1(pcbVar.a).k4(tL_messages_chatFull.users, false);
                ep7.s1(pcbVar.a).d4(tL_messages_chatFull.chats, false);
                ep7.s1(pcbVar.a).c4(tL_messages_chatFull.full_chat);
                if (tL_messages_chatFull.full_chat.stargifts_available) {
                    ezaVar.run();
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, pcbVar.K0, pcbVar.getContext());
                alertDialog$Builder.a.V = on6.M0(2131750187, null);
                alertDialog$Builder.a.X = on6.M0(2131750188, null);
                y40.v(null, 2131747437, alertDialog$Builder, null);
                return;
            case 1:
                pcb pcbVar2 = (pcb) this.b;
                ug7 ug7Var = (ug7) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.e;
                pcbVar2.n3 = true;
                pcbVar2.i2(ug7Var, null);
                pcbVar2.z2(0, true, null);
                jr4 jr4Var = pcbVar2.U1;
                if (jr4Var != null) {
                    jr4Var.c(true);
                }
                afb.v(pcbVar2.a, false).L();
                reb D = afb.v(pcbVar2.a, false).D(ztc.h(pcbVar2.a).e(), false);
                if (D != null) {
                    D.m(arrayList2, starGift);
                    return;
                }
                return;
            case 2:
                pcb pcbVar3 = (pcb) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                TLObject tLObject2 = (TLObject) this.c;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) this.d;
                if (tL_error2 != null || !(tLObject2 instanceof TLRPC.Updates)) {
                    pcbVar3.j().g0(tL_error2, false);
                    return;
                }
                pcbVar3.o2 = true;
                pcbVar3.u3 = null;
                pcbVar3.X0(inputSavedStarGift, (TLRPC.Updates) tLObject2, new u8b(pcbVar3, (byte) 14));
                Utilities.d.b(new gka((Object) pcbVar3, (Object) tLObject2, (byte) 27));
                return;
            case 3:
                obb obbVar = (obb) this.b;
                TL_stars.StarGift starGift2 = (TL_stars.StarGift) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                Runnable runnable = (Runnable) this.e;
                ko koVar = obbVar.L;
                obbVar.m0 = false;
                if (starGift2 != null) {
                    cm.f3(runnable);
                    return;
                }
                ei9 ei9Var = obbVar.q0;
                if (ei9Var != null) {
                    ei9Var.d();
                    cm.g3(new f5b((byte) 3), 750L);
                }
                obbVar.U.animate().alpha(0.0f).start();
                obbVar.W.animate().alpha(1.0f).start();
                obbVar.K.animate().alpha(1.0f).start();
                obbVar.V.animate().alpha(0.0f).start();
                obbVar.T.animate().alpha(1.0f).start();
                obbVar.Q.setText(cm.V2(on6.G(arrayList3.size(), "GiftCraftFailedText", new Object[0])));
                koVar.setText(on6.M0(2131749708, null));
                koVar.setTranslationY(cm.M(6.0f));
                obbVar.M.setAlpha(0.0f);
                if (obbVar.S != null) {
                    int i6 = 0;
                    while (true) {
                        o75[] o75VarArr = obbVar.S;
                        if (i6 < o75VarArr.length) {
                            cm.E2(o75VarArr[i6]);
                            i6++;
                        } else {
                            obbVar.S = null;
                        }
                    }
                }
                obbVar.S = new o75[arrayList3.size()];
                int i7 = 0;
                while (i7 < arrayList3.size()) {
                    TL_stars.StarGift starGift3 = (TL_stars.StarGift) arrayList3.get(i7);
                    o75 o75Var = new o75(obbVar.d0, obbVar.a, obbVar.getContext());
                    o75Var.h(starGift3, false, false, false, false, true);
                    o75Var.y.setVisibility(8);
                    o75Var.setRibbonColor(-3065286);
                    xf0 xf0Var = o75Var.H;
                    FrameLayout.LayoutParams e = zdf.e(42, 42, 17);
                    o75Var.I = e;
                    xf0Var.setLayoutParams(e);
                    int i8 = i7 + 1;
                    boolean z3 = i8 >= arrayList3.size();
                    LinearLayout linearLayout = obbVar.R;
                    obbVar.S[i7] = o75Var;
                    linearLayout.addView(o75Var, zdf.q(74, 74, 0.0f, 51, 0, 0, z3 ? 0 : 6, 0));
                    i7 = i8;
                }
                return;
            case 4:
                zib zibVar = (zib) this.b;
                wm1 wm1Var = (wm1) this.c;
                String str = (String) this.d;
                ly lyVar = (ly) this.e;
                njb njbVar = zibVar.x;
                if (wm1Var != null) {
                    njbVar.Y.p(str, wm1Var);
                    if (!lyVar.b && (i = lyVar.a) >= 0) {
                        View m = njbVar.X.m(i);
                        if (m instanceof zib) {
                            zibVar.r.e = wm1Var;
                            zib zibVar2 = (zib) m;
                            zibVar2.b.x0.d(false, false);
                            zibVar2.g(false);
                        }
                    }
                }
                njbVar.j0();
                return;
            case 5:
                ajb ajbVar = (ajb) this.b;
                wm1 wm1Var2 = (wm1) this.c;
                String str2 = (String) this.d;
                qvc qvcVar = (qvc) this.e;
                ajbVar.k = false;
                ajbVar.d = wm1Var2;
                ajbVar.g = str2;
                yib yibVar = (yib) qvcVar.run();
                if (yibVar != null) {
                    yibVar.e(ajbVar, true);
                    return;
                }
                return;
            case 6:
                dlb dlbVar = (dlb) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                blb blbVar = (blb) this.d;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.e;
                if (!(tLObject3 instanceof TLRPC.TL_messageMediaDocument)) {
                    dlbVar.i();
                    dlbVar.n(tL_error3);
                    return;
                } else {
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) tLObject3;
                    blbVar.e = l47.c0(tL_messageMediaDocument.document, blbVar.c);
                    blbVar.f = tL_messageMediaDocument;
                    dlbVar.b();
                    return;
                }
            case 7:
                dlb dlbVar2 = (dlb) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                np8 np8Var = (np8) this.d;
                alb albVar = (alb) this.e;
                dlbVar2.K = true;
                dlbVar2.L = (alb[]) arrayList4.toArray(new alb[0]);
                np8Var.a(albVar);
                return;
            case 8:
                oq8 oq8Var = (oq8) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                TLObject tLObject4 = (TLObject) this.c;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers = (TLRPC.TL_messages_getAttachedStickers) this.d;
                oq8Var.Y1 = 0;
                if (tL_error4 != null || !(tLObject4 instanceof Vector)) {
                    ek.c0(oq8Var.a, tL_error4, oq8Var.E1, tL_messages_getAttachedStickers, new Object[0]);
                    oq8Var.dismiss();
                    return;
                }
                Vector vector = (Vector) tLObject4;
                if (vector.objects.isEmpty()) {
                    oq8Var.dismiss();
                    return;
                }
                if (vector.objects.size() == 1) {
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) vector.objects.get(0);
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                    oq8Var.O1 = tL_inputStickerSetID;
                    TLRPC.StickerSet stickerSet2 = stickerSetCovered.set;
                    tL_inputStickerSetID.id = stickerSet2.id;
                    tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                    oq8Var.G0();
                    return;
                }
                ArrayList arrayList5 = new ArrayList();
                oq8Var.P1 = arrayList5;
                arrayList5.addAll(vector.objects);
                oq8Var.l1.setLayoutParams(zdf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
                oq8Var.p1.setVisibility(8);
                oq8Var.C1[0].setVisibility(8);
                oq8Var.m1.f();
                return;
            case 9:
                lmb lmbVar = (lmb) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.e;
                TLObject tLObject5 = (TLObject) this.c;
                l47 l47Var = (l47) this.d;
                lmbVar.Y1 = 0;
                if (tL_error5 != null) {
                    lmbVar.dismiss();
                    e eVar = lmbVar.E1;
                    if (eVar != null) {
                        cyb.v(null, 2131754378, d51.b0(eVar), null);
                        return;
                    }
                    return;
                }
                wr8 wr8Var = new wr8(lmbVar, (byte) 3);
                wr8Var.addTarget(lmbVar.b);
                TransitionManager.beginDelayedTransition(lmbVar.c, wr8Var);
                lmbVar.q1.setVisibility(0);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject5;
                lmbVar.L1 = tL_messages_stickerSet;
                l47Var.M1(tL_messages_stickerSet, false);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = lmbVar.L1;
                if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.documents.isEmpty()) {
                    lmbVar.dismiss();
                    return;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = lmbVar.L1;
                lmbVar.a2 = (tL_messages_stickerSet3 == null || (stickerSet = tL_messages_stickerSet3.set) == null || stickerSet.masks) ? false : true;
                lmbVar.x0();
                l47Var.s1(lmbVar.L1);
                lmbVar.Q0();
                lmbVar.O0();
                lmbVar.N0();
                lmbVar.m1.f();
                return;
            case 10:
                knb knbVar = (knb) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                yvc yvcVar = (yvc) this.d;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.e;
                knbVar.i = false;
                if (tLObject6 instanceof TL_stories.TL_storyAlbum) {
                    pnb a = pnb.a((TL_stories.TL_storyAlbum) tLObject6);
                    knbVar.h.add(a);
                    knbVar.g(true);
                    yvcVar.a(a);
                    return;
                }
                if (tL_error6 == null || (S = LaunchActivity.S()) == null) {
                    c = 0;
                } else {
                    c = 0;
                    d51.b0(S).g0(tL_error6, false);
                }
                v18 f3 = v18.f(knbVar.a);
                Object[] objArr = new Object[2];
                objArr[c] = Long.valueOf(knbVar.b);
                objArr[1] = knbVar;
                f3.k(v18.m3, objArr);
                return;
            case 11:
                int i9 = 2;
                int i10 = 5;
                int i11 = 3;
                int i12 = 4;
                onb onbVar = (onb) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                sr7 sr7Var = (sr7) this.d;
                ArrayList arrayList7 = (ArrayList) this.e;
                int i13 = onbVar.f;
                StringBuilder sb = new StringBuilder("StoriesList ");
                byte b2 = onbVar.e;
                sb.append((int) b2);
                sb.append("{");
                long j6 = onbVar.d;
                sb.append(j6);
                sb.append("} saveCache {");
                sb.append(vnb.k0(arrayList6));
                le9.s("}", sb);
                try {
                    SQLiteDatabase sQLiteDatabase = sr7Var.b;
                    SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("REPLACE INTO profile_stories VALUES(?, ?, ?, ?, ?, ?)");
                    try {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("DELETE FROM profile_stories_albums_links WHERE dialog_id = " + j6 + " AND album_id = " + i13).stepThis().dispose();
                        sQLitePreparedStatement3 = sQLiteDatabase.executeFast("REPLACE INTO profile_stories_albums_links VALUES(?, ?, ?, ?)");
                        int i14 = 0;
                        while (i14 < arrayList6.size()) {
                            TL_stories.StoryItem storyItem = ((ug7) arrayList6.get(i14)).l;
                            if (storyItem == null) {
                                i2 = i10;
                                i3 = i12;
                            } else {
                                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(storyItem.getObjectSize());
                                storyItem.serializeToStream(nativeByteBuffer);
                                executeFast.requery();
                                executeFast.bindLong(i5, j6);
                                int i15 = i5;
                                executeFast.bindInteger(i9, storyItem.id);
                                executeFast.bindByteBuffer(i11, nativeByteBuffer);
                                executeFast.bindInteger(i12, b2);
                                i2 = i10;
                                executeFast.bindInteger(i2, onbVar.m.contains(Integer.valueOf(storyItem.id)) ? 1 : 0);
                                executeFast.bindInteger(6, arrayList7.indexOf(Integer.valueOf(storyItem.id)) + 1);
                                executeFast.step();
                                nativeByteBuffer.reuse();
                                sQLitePreparedStatement3.requery();
                                sQLitePreparedStatement3.bindLong(i15, j6);
                                sQLitePreparedStatement3.bindInteger(2, i13);
                                sQLitePreparedStatement3.bindInteger(3, storyItem.id);
                                i3 = 4;
                                sQLitePreparedStatement3.bindInteger(4, i14);
                                sQLitePreparedStatement3.step();
                            }
                            i14++;
                            i12 = i3;
                            i10 = i2;
                            i5 = 1;
                            i11 = 3;
                            i9 = 2;
                        }
                        if (executeFast != null) {
                            executeFast.dispose();
                        }
                        if (sQLitePreparedStatement3 != null) {
                            sQLitePreparedStatement3.dispose();
                        }
                        b = 1;
                    } catch (Throwable th) {
                        th = th;
                        sQLitePreparedStatement = sQLitePreparedStatement3;
                        b = 1;
                        sQLitePreparedStatement2 = executeFast;
                        try {
                            sr7Var.p(th, b);
                            cm.f3(new lnb(onbVar, b));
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
                } catch (Throwable th2) {
                    th = th2;
                    sQLitePreparedStatement = null;
                    b = 1;
                }
                cm.f3(new lnb(onbVar, b));
                return;
            case 12:
                aqb aqbVar = (aqb) this.b;
                String str3 = (String) this.c;
                int[][] iArr = (int[][]) this.d;
                yvc yvcVar2 = (yvc) this.e;
                aqbVar.getClass();
                byc bycVar = new byc();
                bycVar.K = true;
                bycVar.a0 = aqbVar.c1;
                bycVar.h = aqbVar.k0;
                bycVar.i = aqbVar.l0;
                bycVar.k = aqbVar.i0;
                bycVar.l = aqbVar.j0;
                File file = aqbVar.P0;
                bycVar.C = file == null ? null : file.getPath();
                File file2 = aqbVar.W0;
                bycVar.E = file2 == null ? null : file2.getPath();
                File file3 = aqbVar.X0;
                bycVar.F = file3 == null ? null : file3.getPath();
                File file4 = aqbVar.Y0;
                bycVar.G = file4 == null ? null : file4.getPath();
                int q = MediaController.q(bycVar.k, bycVar.l, bycVar.m, true);
                float f4 = 8.0f;
                if (!aqbVar.K || str3 == null || aqbVar.v()) {
                    i4 = 0;
                    File file5 = aqbVar.Z0;
                    if (file5 != null) {
                        bycVar.o = file5.getAbsolutePath();
                    } else {
                        bycVar.o = str3;
                    }
                    bycVar.J = true;
                    bycVar.M = aqbVar.S;
                    if (aqbVar.v()) {
                        int i16 = 0;
                        boolean z4 = false;
                        while (i16 < aqbVar.T.size()) {
                            aqb aqbVar2 = (aqb) aqbVar.T.get(i16);
                            if (aqbVar2.K) {
                                aqbVar2.k0 = Math.max(aqbVar2.k0, iArr[i16][1]);
                                aqbVar2.l0 = Math.max(aqbVar2.l0, iArr[i16][2]);
                                f2 = f4;
                                aqbVar2.h0 = Math.max(aqbVar2.h0, iArr[i16][4]);
                                z4 = true;
                            } else {
                                f2 = f4;
                            }
                            i16++;
                            f4 = f2;
                            z4 = z4;
                        }
                        f = f4;
                        ArrayList a2 = ayc.a(aqbVar);
                        bycVar.N = a2;
                        if (z4) {
                            int size = a2.size();
                            ayc aycVar = null;
                            int i17 = 0;
                            long j7 = 0;
                            while (i17 < size) {
                                Object obj = a2.get(i17);
                                i17++;
                                ayc aycVar2 = (ayc) obj;
                                if (aycVar2.b) {
                                    long j8 = aycVar2.o;
                                    if (j8 > j7) {
                                        aycVar = aycVar2;
                                        j7 = j8;
                                    }
                                }
                            }
                            if (aycVar != null) {
                                float f5 = aycVar.o;
                                float f6 = aycVar.k;
                                float f7 = aycVar.j;
                                long j9 = (long) ((f6 - f7) * f5);
                                aqbVar.h0 = j9;
                                bycVar.w = j9;
                                bycVar.r = j9;
                                j = -(aycVar.f + ((long) (f7 * f5)));
                                aycVar.f = j;
                                ArrayList arrayList8 = bycVar.N;
                                int size2 = arrayList8.size();
                                int i18 = 0;
                                while (i18 < size2) {
                                    Object obj2 = arrayList8.get(i18);
                                    i18++;
                                    ayc aycVar3 = (ayc) obj2;
                                    if (aycVar3.b && aycVar3 != aycVar) {
                                        aycVar3.f += j;
                                    }
                                }
                                bycVar.a = -1L;
                                bycVar.b = -1L;
                                bycVar.u = true;
                                bycVar.j = -1;
                                bycVar.v = 1.0f;
                                bycVar.m = -1;
                                bycVar.n = 30;
                                bycVar.q = (long) (((aqbVar.h0 / 1000.0f) * q) / f);
                                bycVar.B = null;
                            }
                        } else {
                            long j10 = aqbVar.S0;
                            aqbVar.h0 = j10;
                            bycVar.w = j10;
                            bycVar.r = j10;
                        }
                    } else {
                        f = 8.0f;
                        if (aqbVar.o0 != null) {
                            long j11 = (long) ((aqbVar.t0 - aqbVar.s0) * aqbVar.q0);
                            aqbVar.h0 = j11;
                            bycVar.w = j11;
                            bycVar.r = j11;
                        } else if (aqbVar.y != null) {
                            long j12 = (long) ((aqbVar.F - aqbVar.E) * aqbVar.C);
                            aqbVar.h0 = j12;
                            bycVar.w = j12;
                            bycVar.r = j12;
                        } else {
                            long j13 = aqbVar.S0;
                            aqbVar.h0 = j13;
                            bycVar.w = j13;
                            bycVar.r = j13;
                        }
                    }
                    j = 0;
                    bycVar.a = -1L;
                    bycVar.b = -1L;
                    bycVar.u = true;
                    bycVar.j = -1;
                    bycVar.v = 1.0f;
                    bycVar.m = -1;
                    bycVar.n = 30;
                    bycVar.q = (long) (((aqbVar.h0 / 1000.0f) * q) / f);
                    bycVar.B = null;
                } else {
                    bycVar.o = str3;
                    bycVar.J = false;
                    i4 = 0;
                    bycVar.n = Math.min(59, iArr[0][7]);
                    int B = MediaController.B(str3);
                    if (B == -1) {
                        B = iArr[0][3];
                    }
                    bycVar.j = B;
                    if (B >= 1000000 || (arrayList = aqbVar.T0) == null || arrayList.isEmpty()) {
                        int i19 = bycVar.j;
                        if (i19 < 500000) {
                            bycVar.m = 2500000;
                            bycVar.j = -1;
                        } else {
                            bycVar.m = Utilities.j(i19, 3000000, 500000);
                        }
                    } else {
                        bycVar.m = 2000000;
                        bycVar.j = -1;
                    }
                    StringBuilder sb2 = new StringBuilder("story bitrate, original = ");
                    sb2.append(bycVar.j);
                    sb2.append(" => ");
                    y40.q(bycVar.m, sb2);
                    int i20 = iArr[0][4];
                    long j14 = i20;
                    aqbVar.h0 = j14;
                    bycVar.w = j14 * 1000;
                    float f8 = j14;
                    long j15 = ((long) (aqbVar.Z * f8)) * 1000;
                    bycVar.a = j15;
                    long j16 = ((long) (aqbVar.a0 * f8)) * 1000;
                    bycVar.b = j16;
                    bycVar.r = j16 - j15;
                    bycVar.v = aqbVar.P;
                    bycVar.u = aqbVar.Y;
                    bycVar.q = (long) ny6.b(i20 / 1000.0f, q, 8.0f, r2[5]);
                    bycVar.q = Math.max(aqbVar.L.length(), bycVar.q);
                    bycVar.B = aqbVar.a1;
                    File file6 = aqbVar.Q0;
                    bycVar.D = file6 != null ? file6.getPath() : null;
                    j = 0;
                }
                bycVar.S = aqbVar.a;
                bycVar.U = aqbVar.z0;
                bycVar.T = aqbVar.y0;
                bycVar.c = -1L;
                h07 h07Var2 = aqbVar.m0;
                if (h07Var2 != null) {
                    h07Var = h07Var2.clone();
                    bycVar.I = h07Var;
                } else {
                    h07Var = new h07();
                    bycVar.I = h07Var;
                }
                h07Var.B = new Matrix();
                bycVar.I.B.set(aqbVar.n0);
                bycVar.H = aqbVar.T0;
                bycVar.Q = Integer.valueOf(aqbVar.A0);
                bycVar.R = Integer.valueOf(aqbVar.B0);
                bycVar.V = true;
                bycVar.L = aqbVar.d1;
                bycVar.b0.clear();
                if (aqbVar.v() && !aqbVar.Y) {
                    ArrayList arrayList9 = bycVar.N;
                    int size3 = arrayList9.size();
                    int i21 = i4;
                    while (i21 < size3) {
                        Object obj3 = arrayList9.get(i21);
                        i21++;
                        ayc aycVar4 = (ayc) obj3;
                        if (aycVar4.b && aycVar4.e > 0.0f && !aycVar4.c) {
                            MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo = new MediaCodecVideoConvertor.MixedSoundInfo(aycVar4.d);
                            mixedSoundInfo.volume = aycVar4.e;
                            float f9 = aycVar4.j;
                            float f10 = aycVar4.o;
                            mixedSoundInfo.audioOffset = ((long) (f9 * f10)) * 1000;
                            mixedSoundInfo.startTime = aycVar4.f * 1000;
                            mixedSoundInfo.duration = ((long) ((aycVar4.k - f9) * f10)) * 1000;
                            bycVar.b0.add(mixedSoundInfo);
                        }
                    }
                }
                File file7 = aqbVar.o0;
                if (file7 != null) {
                    MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo2 = new MediaCodecVideoConvertor.MixedSoundInfo(file7.getAbsolutePath());
                    mixedSoundInfo2.volume = aqbVar.u0;
                    float f11 = aqbVar.s0;
                    float f12 = aqbVar.q0;
                    long j17 = ((long) (f11 * f12)) * 1000;
                    mixedSoundInfo2.audioOffset = j17;
                    if (aqbVar.K) {
                        long j18 = ((long) (aqbVar.r0 - (aqbVar.Z * aqbVar.h0))) * 1000;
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
                    mixedSoundInfo2.duration = ((long) ((aqbVar.t0 - f11) * f12)) * 1000;
                    bycVar.b0.add(mixedSoundInfo2);
                }
                String str4 = aqbVar.y;
                if (str4 != null) {
                    MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo3 = new MediaCodecVideoConvertor.MixedSoundInfo(str4);
                    mixedSoundInfo3.volume = aqbVar.G;
                    float f13 = aqbVar.E;
                    float f14 = aqbVar.C;
                    long j20 = ((long) (f13 * f14)) * 1000;
                    mixedSoundInfo3.audioOffset = j20;
                    if (aqbVar.K) {
                        long j21 = ((long) (aqbVar.D - (aqbVar.Z * aqbVar.h0))) * 1000;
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
                    mixedSoundInfo3.duration = ((long) ((aqbVar.F - f13) * f14)) * 1000;
                    bycVar.b0.add(mixedSoundInfo3);
                }
                yvcVar2.a(bycVar);
                return;
            case 13:
                v2c v2cVar = (v2c) this.b;
                ee eeVar = (ee) this.d;
                TLObject tLObject7 = (TLObject) this.c;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.e;
                try {
                    eeVar.dismiss();
                } catch (Exception e2) {
                    pj4.g(e2, true);
                }
                if (tLObject7 instanceof TLRPC.TL_boolTrue) {
                    ep7.s1(v2cVar.e).K3(0);
                    return;
                }
                if (tL_error7 == null || tL_error7.code != -1000) {
                    String M0 = on6.M0(2131751064, null);
                    if (tL_error7 != null) {
                        StringBuilder l = y40.l(M0, "\n");
                        l.append(tL_error7.text);
                        M0 = l.toString();
                    }
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(v2cVar.getContext());
                    String M02 = on6.M0(R.string.AppName, null);
                    ee eeVar2 = alertDialog$Builder2.a;
                    eeVar2.V = M02;
                    eeVar2.X = M0;
                    y40.v(null, 2131747437, alertDialog$Builder2, null);
                    return;
                }
                return;
            case 14:
                TLObject tLObject8 = (TLObject) this.c;
                h6c h6cVar = (h6c) this.b;
                i6c i6cVar = (i6c) this.d;
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.e;
                j6c.A--;
                if (tLObject8 instanceof TLRPC.TL_theme) {
                    TLRPC.TL_theme tL_theme2 = (TLRPC.TL_theme) tLObject8;
                    TLRPC.ThemeSettings themeSettings = tL_theme2.settings.size() > 0 ? tL_theme2.settings.get(0) : null;
                    if (h6cVar == null || themeSettings == null) {
                        TLRPC.Document document = tL_theme2.document;
                        if (document != null && document.id != tL_theme.document.id) {
                            if (h6cVar != null) {
                                h6cVar.r = tL_theme2;
                            } else {
                                i6cVar.J = tL_theme2;
                                i6cVar.K = false;
                                i6cVar.k0 = null;
                                i6cVar.l0 = null;
                                v18.f(i6cVar.I).a(i6cVar, v18.a2);
                                v18.f(i6cVar.I).a(i6cVar, v18.b2);
                                kj4 H = kj4.H(i6cVar.I);
                                TLRPC.TL_theme tL_theme3 = i6cVar.J;
                                H.Z(tL_theme3.document, tL_theme3, 1, 1);
                            }
                        }
                    } else {
                        if (i6c.a(h6cVar, themeSettings)) {
                            z = false;
                        } else {
                            i6c.g(h6cVar, themeSettings);
                            i6c i6cVar2 = j6c.I;
                            if (i6cVar2 == i6cVar && i6cVar2.c0 == h6cVar.a) {
                                j6c.r1(false, false);
                                j6c.G(a.b, false);
                                i6c i6cVar3 = j6c.I;
                                j6c.J1(i6cVar3, j6c.J == i6cVar3, -1, null);
                            }
                            z = true;
                        }
                        TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                        h6cVar.q = (wallPaper == null || (wallPaperSettings = wallPaper.settings) == null || !wallPaperSettings.motion) ? false : true;
                        z2 = z;
                    }
                    if (j6c.A != 0) {
                        j6c.B = (int) (System.currentTimeMillis() / 1000);
                        j6c.w1(z2, false);
                        return;
                    }
                    return;
                }
                z2 = false;
                if (j6c.A != 0) {
                }
                break;
            case 15:
                ((l81) this.b).a(j6c.R0((File) this.c, (String) this.d, (String[]) this.e));
                return;
            case 16:
                a();
                return;
            case 17:
                rmc rmcVar = (rmc) this.b;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.e;
                TLObject tLObject9 = (TLObject) this.c;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.d;
                bmc bmcVar = rmcVar.x1;
                qmc qmcVar = rmcVar.G1;
                rmcVar.k1 = null;
                if (tL_error8 != null && "TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error8.text)) {
                    rmcVar.P0();
                    return;
                }
                if (tLObject9 instanceof TLRPC.TL_messages_translateResult) {
                    TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) tLObject9;
                    if (!tL_messages_translateResult.result.isEmpty() && tL_messages_translateResult.result.get(0) != null && tL_messages_translateResult.result.get(0).text != null) {
                        rmcVar.N1 = false;
                        TLRPC.TL_textWithEntities H0 = rmc.H0(tL_textWithEntities, tL_messages_translateResult.result.get(0));
                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(H0.text);
                        ug7.b(valueOf, H0.entities, false, true, false, false, 0);
                        rmcVar.y1.setText(rmcVar.I0(valueOf));
                        qmcVar.D(bmcVar);
                        return;
                    }
                }
                if (rmcVar.N1) {
                    rmcVar.dismiss();
                    v18.e().k(v18.U4, 1, on6.M0(2131743468, null));
                    return;
                }
                cyb.v(null, 2131743468, new d51((FrameLayout) rmcVar.b, rmcVar.K0), null);
                mmc mmcVar = rmcVar.v1.e;
                String str5 = rmcVar.u1;
                rmcVar.t1 = str5;
                mmcVar.setText(rmc.F0(str5, null, null, false));
                qmcVar.D(bmcVar);
                return;
            case 18:
                b();
                return;
            case 19:
                c();
                return;
            case 20:
                ((TwoStepVerificationActivity) this.b).v0((byte[]) this.d, (TLObject) this.c, (byte[]) this.e);
                return;
            case 21:
                d();
                return;
            case 22:
                e();
                return;
            case 23:
                f();
                return;
            case 24:
                g();
                return;
            case 25:
                h();
                return;
            case 26:
                i();
                return;
            case 27:
                j();
                return;
            case 28:
                k();
                return;
            default:
                ((VoIPService) this.b).lambda$startOutgoingCall$9((TLRPC.TL_error) this.e, (TLObject) this.c, (byte[]) this.d);
                return;
        }
    }

    public /* synthetic */ r9b(r18 r18Var, TLRPC.TL_error tL_error, TLObject tLObject, Object obj, byte b) {
        this.a = b;
        this.b = r18Var;
        this.e = tL_error;
        this.c = tLObject;
        this.d = obj;
    }

    public /* synthetic */ r9b(byte b, Object obj, Object obj2, Object obj3, TLObject tLObject) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = tLObject;
        this.e = obj3;
    }

    public /* synthetic */ r9b(Context context, Runnable runnable, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 26;
        this.c = tLObject;
        this.e = tL_error;
        this.b = context;
        this.d = runnable;
    }

    public /* synthetic */ r9b(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ r9b(TLObject tLObject, h6c h6cVar, i6c i6cVar, TLRPC.TL_theme tL_theme) {
        this.a = (byte) 14;
        this.c = tLObject;
        this.b = h6cVar;
        this.d = i6cVar;
        this.e = tL_theme;
    }
}
