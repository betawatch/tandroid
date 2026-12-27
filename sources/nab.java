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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nab implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ nab(mee meeVar, String str, TLRPC.TL_error tL_error, TLObject tLObject) {
        this.a = (byte) 24;
        this.b = meeVar;
        this.e = str;
        this.c = tL_error;
        this.d = tLObject;
    }

    private final void a() {
        int i;
        j0e j0eVar = (j0e) this.b;
        TLObject tLObject = (TLObject) this.d;
        String str = (String) this.e;
        df dfVar = (df) this.c;
        n0e n0eVar = j0eVar.a;
        if (tLObject != null) {
            TLRPC.Updates updates = (TLRPC.Updates) tLObject;
            for (int i2 = 0; i2 < updates.updates.size(); i2++) {
                if (updates.updates.get(i2) instanceof kbc) {
                    kbc kbcVar = (kbc) updates.updates.get(i2);
                    TLRPC.TL_messageActionTopicCreate tL_messageActionTopicCreate = new TLRPC.TL_messageActionTopicCreate();
                    tL_messageActionTopicCreate.title = str;
                    TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                    tL_messageService.action = tL_messageActionTopicCreate;
                    tL_messageService.peer_id = n0eVar.getMessagesController().C1(n0eVar.a);
                    tL_messageService.dialog_id = n0eVar.a;
                    tL_messageService.id = kbcVar.id;
                    tL_messageService.date = (int) (System.currentTimeMillis() / 1000);
                    ArrayList arrayList = new ArrayList();
                    i = ((e) n0eVar).currentAccount;
                    arrayList.add(new hh7(i, tL_messageService, false, false));
                    TLRPC.Chat O0 = n0eVar.getMessagesController().O0(Long.valueOf(-n0eVar.a));
                    TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                    tL_forumTopic.id = kbcVar.id;
                    long j = n0eVar.b;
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
                    tL_forumTopic.from_id = n0eVar.getMessagesController().C1(n0eVar.getUserConfig().n);
                    tL_forumTopic.notify_settings = new TLRPC.TL_peerNotifySettings();
                    tL_forumTopic.icon_color = n0eVar.I;
                    qx1 qx1Var = n0eVar.H;
                    if (qx1Var != null) {
                        qx1Var.rb();
                        qx1Var.vb();
                        qx1Var.cc(arrayList, O0, tL_messageService.id, 1, 1, tL_forumTopic);
                        qx1Var.c = true;
                        qx1Var.X6();
                        qx1Var.Pd(true);
                        qx1Var.t1.n(true);
                        qx1Var.Vd();
                        qx1Var.k2.setCurrentTopic(qx1Var.c());
                        qx1Var.Sd(true);
                        qx1Var.fd(true);
                        qx1Var.M7(true);
                        qx1Var.N4(true, true);
                        qx1Var.kb();
                        n0eVar.getMessagesController().m4.r(n0eVar.a, tL_forumTopic, true);
                        n0eVar.finishFragment();
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", -n0eVar.a);
                        bundle.putInt("message_id", 1);
                        bundle.putInt("unread_count", 0);
                        bundle.putBoolean("historyPreloaded", false);
                        qx1 qx1Var2 = new qx1(bundle);
                        qx1Var2.cc(arrayList, O0, tL_messageService.id, 1, 1, tL_forumTopic);
                        qx1Var2.c = true;
                        n0eVar.getMessagesController().m4.r(n0eVar.a, tL_forumTopic, true);
                        n0eVar.presentFragment(qx1Var2);
                    }
                }
            }
        }
        dfVar.dismiss();
    }

    private final void b() {
        z7e z7eVar = (z7e) this.b;
        hh7 hh7Var = (hh7) this.d;
        p41 p41Var = (p41) this.e;
        jt2 jt2Var = (jt2) this.c;
        hh7Var.k.originalLanguage = "und";
        z7eVar.getMessagesStorage().d2(p41Var.a, hh7Var.k);
        z7eVar.Q.remove(p41Var);
        jt2Var.a("und");
    }

    private final void c() {
        z7e z7eVar = (z7e) this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
        String str = (String) this.e;
        x7e x7eVar = (x7e) this.c;
        storyItem.detectedLng = str;
        z7eVar.getMessagesController().S1().k.h(storyItem.dialogId, storyItem);
        z7eVar.O.remove(x7eVar);
    }

    private final void d() {
        mae maeVar = (mae) this.b;
        TLObject tLObject = (TLObject) this.d;
        String str = (String) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            maeVar.l0(new vvd((Object) maeVar, (Object) str, (byte) 17));
            return;
        }
        if (tL_error == null || tL_error.text.startsWith("CODE_INVALID")) {
            maeVar.G0();
        } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
            maeVar.O0(oo6.M0(2131743380, null), tL_error.text);
        } else {
            int intValue = Utilities.z(tL_error.text).intValue();
            maeVar.O0(oo6.M0(2131743380, null), oo6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? oo6.G(intValue, "Seconds", new Object[0]) : oo6.G(intValue / 60, "Minutes", new Object[0])));
        }
    }

    private final void e() {
        sbe sbeVar = (sbe) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        HashSet hashSet = (HashSet) this.e;
        ArrayList arrayList2 = (ArrayList) this.c;
        int i = sbeVar.a;
        wp7.w1(i).q4(arrayList, true);
        ArrayList arrayList3 = sbeVar.b;
        boolean isEmpty = arrayList3.isEmpty();
        int i2 = 0;
        while (i2 < arrayList3.size()) {
            rbe rbeVar = (rbe) arrayList3.get(i2);
            if (rbeVar == null || rbeVar.a() <= 0 || hashSet.contains(Long.valueOf(rbeVar.b))) {
                arrayList3.remove(i2);
                i2--;
            }
            i2++;
        }
        arrayList3.addAll(arrayList2);
        boolean isEmpty2 = arrayList3.isEmpty();
        sbeVar.c = true;
        sbeVar.d = false;
        if (isEmpty != isEmpty2) {
            q28.f(i).k(q28.g3, new Object[0]);
        }
        sbeVar.e();
        if (sbeVar.e) {
            sbeVar.e = false;
            sbeVar.d();
        }
    }

    private final void f() {
        String e;
        BufferedWriter bufferedWriter;
        sl4 sl4Var = (sl4) this.b;
        String str = (String) this.d;
        Map map = (Map) this.e;
        List list = (List) this.c;
        us7 us7Var = (us7) sl4Var.b;
        AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) sl4Var.h;
        if (((String) atomicMarkableReference.getReference()) != null) {
            us7Var.i(str, (String) atomicMarkableReference.getReference());
        }
        if (!map.isEmpty()) {
            us7Var.h(str, map, false);
        }
        if (list.isEmpty()) {
            return;
        }
        File b = us7Var.a.b(str, "rollouts-state");
        if (list.isEmpty()) {
            us7.g(b, "Rollout state is empty for session: " + str);
            return;
        }
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                e = us7.e(list);
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(b), us7.b));
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e2) {
            e = e2;
        }
        try {
            bufferedWriter.write(e);
            bufferedWriter.flush();
            sr2.b(bufferedWriter, "Failed to close rollouts state file.");
        } catch (Exception e3) {
            e = e3;
            bufferedWriter2 = bufferedWriter;
            Log.w("FirebaseCrashlytics", "Error serializing rollouts state.", e);
            us7.f(b);
            sr2.b(bufferedWriter2, "Failed to close rollouts state file.");
        } catch (Throwable th2) {
            th = th2;
            bufferedWriter2 = bufferedWriter;
            sr2.b(bufferedWriter2, "Failed to close rollouts state file.");
            throw th;
        }
    }

    private final void g() {
        e R;
        mee meeVar = (mee) this.b;
        String str = (String) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        int i = meeVar.a;
        ArrayList arrayList = (ArrayList) meeVar.c.remove(str);
        if (arrayList != null) {
            int i2 = 0;
            if (tL_error == null) {
                aic aicVar = (aic) tLObject;
                wp7.w1(i).q4(aicVar.users, false);
                wp7.w1(i).j4(aicVar.chats, false);
                ms7.b0(i).r1(aicVar.users, aicVar.chats, false, true);
                long F1 = hh7.F1(aicVar.peer);
                meeVar.b.put(str, new lee(F1));
                while (i2 < arrayList.size()) {
                    ((ege) arrayList.get(i2)).a(Long.valueOf(F1));
                    i2++;
                }
                return;
            }
            String str2 = tL_error.text;
            if (str2 != null && "STARREF_EXPIRED".equals(str2)) {
                while (i2 < arrayList.size()) {
                    ((ege) arrayList.get(i2)).a(Long.MAX_VALUE);
                    i2++;
                }
                return;
            }
            while (i2 < arrayList.size()) {
                ((ege) arrayList.get(i2)).a(null);
                i2++;
            }
            String str3 = tL_error.text;
            if (str3 == null || !str3.contains("FLOOD_WAIT") || (R = LaunchActivity.R()) == null) {
                return;
            }
            uwb.v(null, 2131750605, w51.b0(R), null);
        }
    }

    private final void h() {
        efe efeVar = (efe) this.b;
        df dfVar = (df) this.e;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        if (efeVar.p) {
            efeVar.p = false;
            dfVar.dismiss();
            if (!(tLObject instanceof sic)) {
                gfe.j(efeVar.o, tL_error != null ? tL_error.text : null);
                return;
            }
            sic sicVar = (sic) tLObject;
            gfe.b(efeVar, null, oo6.M0(2131750404, null), oo6.a0(null, null, 2131750405, "@" + efeVar.d, oo6.a0(null, null, 2131749483, c.u(sicVar.amount, false))), new vvd((Object) efeVar, (Object) sicVar, (byte) 28));
        }
    }

    private final void i() {
        ((VideoAds) this.b).lambda$show$14((Context) this.d, (TLRPC.TL_sponsoredMessage) this.e, (w66) this.c);
    }

    private final void j() {
        VoIPPreNotificationService.lambda$acknowledge$2((TLObject) this.d, (TLRPC.TL_error) this.c, (Context) this.b, (Runnable) this.e);
    }

    private final void k() {
        ((VoIPService) this.b).lambda$startConferenceGroupCall$34((TLObject) this.d, (k5) this.e, (TLRPC.TL_error) this.c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:292:0x072c A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0731 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r15v14, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v17 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        TLRPC.StickerSet stickerSet;
        char c;
        e T;
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLitePreparedStatement sQLitePreparedStatement2;
        byte b;
        int i2;
        int i3;
        float f;
        long j;
        float f2;
        x07 x07Var;
        long j2;
        long j3;
        long j4;
        long j5;
        ArrayList arrayList;
        boolean z;
        TLRPC.WallPaperSettings wallPaperSettings;
        switch (this.a) {
            case 0:
                hdb hdbVar = (hdb) this.b;
                TLObject tLObject = (TLObject) this.d;
                hxa hxaVar = (hxa) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (!(tLObject instanceof tjc)) {
                    p51 Z = hdbVar.j().Z(tL_error);
                    Z.u = true;
                    Z.j();
                    return;
                }
                tjc tjcVar = (tjc) tLObject;
                wp7.w1(hdbVar.a).q4(tjcVar.users, false);
                wp7.w1(hdbVar.a).j4(tjcVar.chats, false);
                wp7.w1(hdbVar.a).i4(tjcVar.full_chat);
                if (tjcVar.full_chat.stargifts_available) {
                    hxaVar.run();
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hdbVar.K0, hdbVar.getContext());
                alertDialog$Builder.a.V = oo6.M0(2131750140, null);
                alertDialog$Builder.a.X = oo6.M0(2131750141, null);
                w50.v(null, 2131747396, alertDialog$Builder, null);
                return;
            case 1:
                hdb hdbVar2 = (hdb) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                m3c m3cVar = (m3c) this.e;
                if (tL_error2 != null || !(tLObject2 instanceof TLRPC.Updates)) {
                    hdbVar2.j().g0(tL_error2, false);
                    return;
                }
                hdbVar2.o2 = true;
                hdbVar2.w3 = null;
                hdbVar2.Z0(m3cVar, (TLRPC.Updates) tLObject2, new n9b(hdbVar2, (byte) 13));
                Utilities.d.b(new uab((Object) hdbVar2, (Object) tLObject2, (byte) 3));
                return;
            case 2:
                hdb hdbVar3 = (hdb) this.b;
                hh7 hh7Var = (hh7) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.c;
                hdbVar3.p3 = true;
                hdbVar3.l2(hh7Var, null);
                hdbVar3.D2(0, true, null);
                gs4 gs4Var = hdbVar3.U1;
                if (gs4Var != null) {
                    gs4Var.c(true);
                }
                tfb.v(hdbVar3.a, false).L();
                kfb D = tfb.v(hdbVar3.a, false).D(aee.h(hdbVar3.a).e(), false);
                if (D != null) {
                    D.m(arrayList2, starGift);
                    return;
                }
                return;
            case 3:
                gcb gcbVar = (gcb) this.b;
                TL_stars.StarGift starGift2 = (TL_stars.StarGift) this.d;
                ArrayList arrayList3 = (ArrayList) this.e;
                Runnable runnable = (Runnable) this.c;
                ip ipVar = gcbVar.L;
                gcbVar.m0 = false;
                if (starGift2 != null) {
                    an.h3(runnable);
                    return;
                }
                ti9 ti9Var = gcbVar.q0;
                if (ti9Var != null) {
                    ti9Var.d();
                    an.i3(new xab((byte) 1), 750L);
                }
                gcbVar.U.animate().alpha(0.0f).start();
                gcbVar.W.animate().alpha(1.0f).start();
                gcbVar.K.animate().alpha(1.0f).start();
                gcbVar.V.animate().alpha(0.0f).start();
                gcbVar.T.animate().alpha(1.0f).start();
                gcbVar.Q.setText(an.X2(oo6.G(arrayList3.size(), "GiftCraftFailedText", new Object[0])));
                ipVar.setText(oo6.M0(2131749661, null));
                ipVar.setTranslationY(an.M(6.0f));
                gcbVar.M.setAlpha(0.0f);
                if (gcbVar.S != null) {
                    int i4 = 0;
                    while (true) {
                        q85[] q85VarArr = gcbVar.S;
                        if (i4 < q85VarArr.length) {
                            an.F2(q85VarArr[i4]);
                            i4++;
                        } else {
                            gcbVar.S = null;
                        }
                    }
                }
                gcbVar.S = new q85[arrayList3.size()];
                int i5 = 0;
                while (i5 < arrayList3.size()) {
                    TL_stars.StarGift starGift3 = (TL_stars.StarGift) arrayList3.get(i5);
                    q85 q85Var = new q85(gcbVar.d0, gcbVar.a, gcbVar.getContext());
                    q85Var.h(starGift3, false, false, false, false, true);
                    q85Var.y.setVisibility(8);
                    q85Var.setRibbonColor(-3065286);
                    vg0 vg0Var = q85Var.H;
                    FrameLayout.LayoutParams e = hyg.e(42, 42, 17);
                    q85Var.I = e;
                    vg0Var.setLayoutParams(e);
                    int i6 = i5 + 1;
                    boolean z2 = i6 >= arrayList3.size();
                    LinearLayout linearLayout = gcbVar.R;
                    gcbVar.S[i5] = q85Var;
                    linearLayout.addView(q85Var, hyg.q(74, 74, 0.0f, 51, 0, 0, z2 ? 0 : 6, 0));
                    i5 = i6;
                }
                return;
            case 4:
                rjb rjbVar = (rjb) this.b;
                nn1 nn1Var = (nn1) this.d;
                String str = (String) this.e;
                jz jzVar = (jz) this.c;
                fkb fkbVar = rjbVar.x;
                if (nn1Var != null) {
                    fkbVar.Y.p(str, nn1Var);
                    if (!jzVar.b && (i = jzVar.a) >= 0) {
                        View m = fkbVar.X.m(i);
                        if (m instanceof rjb) {
                            rjbVar.r.e = nn1Var;
                            rjb rjbVar2 = (rjb) m;
                            rjbVar2.b.x0.d(false, false);
                            rjbVar2.g(false);
                        }
                    }
                }
                fkbVar.k0();
                return;
            case 5:
                sjb sjbVar = (sjb) this.b;
                nn1 nn1Var2 = (nn1) this.d;
                String str2 = (String) this.e;
                wfe wfeVar = (wfe) this.c;
                sjbVar.k = false;
                sjbVar.d = nn1Var2;
                sjbVar.g = str2;
                qjb qjbVar = (qjb) wfeVar.run();
                if (qjbVar != null) {
                    qjbVar.e(sjbVar, true);
                    return;
                }
                return;
            case 6:
                vlb vlbVar = (vlb) this.b;
                TLObject tLObject3 = (TLObject) this.d;
                tlb tlbVar = (tlb) this.e;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                if (!(tLObject3 instanceof TLRPC.TL_messageMediaDocument)) {
                    vlbVar.i();
                    vlbVar.n(tL_error3);
                    return;
                } else {
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) tLObject3;
                    tlbVar.e = c57.d0(tL_messageMediaDocument.document, tlbVar.c);
                    tlbVar.f = tL_messageMediaDocument;
                    vlbVar.b();
                    return;
                }
            case 7:
                vlb vlbVar2 = (vlb) this.b;
                ArrayList arrayList4 = (ArrayList) this.d;
                wp8 wp8Var = (wp8) this.e;
                slb slbVar = (slb) this.c;
                vlbVar2.K = true;
                vlbVar2.L = (slb[]) arrayList4.toArray(new slb[0]);
                wp8Var.a(slbVar);
                return;
            case 8:
                cnb cnbVar = (cnb) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                c57 c57Var = (c57) this.e;
                cnbVar.Y1 = 0;
                if (tL_error4 != null) {
                    cnbVar.dismiss();
                    e eVar = cnbVar.E1;
                    if (eVar != null) {
                        uwb.v(null, 2131754378, w51.b0(eVar), null);
                        return;
                    }
                    return;
                }
                fs8 fs8Var = new fs8(cnbVar, (byte) 3);
                fs8Var.addTarget(cnbVar.b);
                TransitionManager.beginDelayedTransition(cnbVar.c, fs8Var);
                cnbVar.q1.setVisibility(0);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject4;
                cnbVar.L1 = tL_messages_stickerSet;
                c57Var.N1(tL_messages_stickerSet, false);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = cnbVar.L1;
                if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.documents.isEmpty()) {
                    cnbVar.dismiss();
                    return;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = cnbVar.L1;
                cnbVar.a2 = (tL_messages_stickerSet3 == null || (stickerSet = tL_messages_stickerSet3.set) == null || stickerSet.masks) ? false : true;
                cnbVar.z0();
                c57Var.t1(cnbVar.L1);
                cnbVar.R0();
                cnbVar.P0();
                cnbVar.O0();
                cnbVar.m1.f();
                return;
            case 9:
                xq8 xq8Var = (xq8) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                d4d d4dVar = (d4d) this.e;
                xq8Var.Y1 = 0;
                if (tL_error5 != null || !(tLObject5 instanceof Vector)) {
                    dl.c0(xq8Var.a, tL_error5, xq8Var.E1, d4dVar, new Object[0]);
                    xq8Var.dismiss();
                    return;
                }
                Vector vector = (Vector) tLObject5;
                if (vector.objects.isEmpty()) {
                    xq8Var.dismiss();
                    return;
                }
                if (vector.objects.size() == 1) {
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) vector.objects.get(0);
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                    xq8Var.O1 = tL_inputStickerSetID;
                    TLRPC.StickerSet stickerSet2 = stickerSetCovered.set;
                    tL_inputStickerSetID.id = stickerSet2.id;
                    tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                    xq8Var.H0();
                    return;
                }
                ArrayList arrayList5 = new ArrayList();
                xq8Var.P1 = arrayList5;
                arrayList5.addAll(vector.objects);
                xq8Var.l1.setLayoutParams(hyg.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
                xq8Var.p1.setVisibility(8);
                xq8Var.C1[0].setVisibility(8);
                xq8Var.m1.f();
                return;
            case 10:
                cob cobVar = (cob) this.b;
                TLObject tLObject6 = (TLObject) this.d;
                ege egeVar = (ege) this.e;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.c;
                cobVar.i = false;
                if (tLObject6 instanceof TL_stories.TL_storyAlbum) {
                    hob a = hob.a((TL_stories.TL_storyAlbum) tLObject6);
                    cobVar.h.add(a);
                    cobVar.g(true);
                    egeVar.a(a);
                    return;
                }
                if (tL_error6 == null || (T = LaunchActivity.T()) == null) {
                    c = 0;
                } else {
                    c = 0;
                    w51.b0(T).g0(tL_error6, false);
                }
                q28 f3 = q28.f(cobVar.a);
                Object[] objArr = new Object[2];
                objArr[c] = Long.valueOf(cobVar.b);
                objArr[1] = cobVar;
                f3.k(q28.p3, objArr);
                return;
            case 11:
                int i7 = 2;
                int i8 = 5;
                int i9 = 3;
                int i10 = 4;
                gob gobVar = (gob) this.b;
                ArrayList arrayList6 = (ArrayList) this.d;
                ms7 ms7Var = (ms7) this.e;
                ArrayList arrayList7 = (ArrayList) this.c;
                int i11 = gobVar.f;
                StringBuilder sb = new StringBuilder("StoriesList ");
                byte b2 = gobVar.e;
                sb.append((int) b2);
                sb.append("{");
                long j6 = gobVar.d;
                sb.append(j6);
                sb.append("} saveCache {");
                sb.append(nob.k0(arrayList6));
                dd9.r("}", sb);
                try {
                    SQLiteDatabase sQLiteDatabase = ms7Var.b;
                    SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("REPLACE INTO profile_stories VALUES(?, ?, ?, ?, ?, ?)");
                    try {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("DELETE FROM profile_stories_albums_links WHERE dialog_id = " + j6 + " AND album_id = " + i11).stepThis().dispose();
                        SQLitePreparedStatement executeFast2 = sQLiteDatabase.executeFast("REPLACE INTO profile_stories_albums_links VALUES(?, ?, ?, ?)");
                        int i12 = 0;
                        while (i12 < arrayList6.size()) {
                            try {
                                TL_stories.StoryItem storyItem = ((hh7) arrayList6.get(i12)).l;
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
                                    executeFast.bindInteger(i8, gobVar.m.contains(Integer.valueOf(storyItem.id)) ? 1 : 0);
                                    executeFast.bindInteger(6, arrayList7.indexOf(Integer.valueOf(storyItem.id)) + 1);
                                    executeFast.step();
                                    nativeByteBuffer.reuse();
                                    executeFast2.requery();
                                    executeFast2.bindLong(1, j6);
                                    i8 = 5;
                                    executeFast2.bindInteger(2, i11);
                                    executeFast2.bindInteger(3, storyItem.id);
                                    i2 = 4;
                                    executeFast2.bindInteger(4, i12);
                                    executeFast2.step();
                                }
                                i12++;
                                i10 = i2;
                                i9 = 3;
                                i7 = 2;
                            } catch (Throwable th) {
                                th = th;
                                sQLitePreparedStatement = executeFast2;
                                b = 1;
                                sQLitePreparedStatement2 = executeFast;
                                try {
                                    ms7Var.p(th, b);
                                    an.h3(new dob(gobVar, b));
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
                        if (executeFast2 != null) {
                            executeFast2.dispose();
                        }
                        b = 1;
                    } catch (Throwable th2) {
                        th = th2;
                        sQLitePreparedStatement2 = executeFast;
                        sQLitePreparedStatement = null;
                        b = 1;
                        ms7Var.p(th, b);
                        an.h3(new dob(gobVar, b));
                        return;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    sQLitePreparedStatement = null;
                    sQLitePreparedStatement2 = null;
                }
                an.h3(new dob(gobVar, b));
                return;
            case 12:
                vqb vqbVar = (vqb) this.b;
                String str3 = (String) this.d;
                int[][] iArr = (int[][]) this.e;
                ege egeVar2 = (ege) this.c;
                vqbVar.getClass();
                die dieVar = new die();
                dieVar.K = true;
                dieVar.a0 = vqbVar.c1;
                dieVar.h = vqbVar.k0;
                dieVar.i = vqbVar.l0;
                dieVar.k = vqbVar.i0;
                dieVar.l = vqbVar.j0;
                File file = vqbVar.P0;
                dieVar.C = file == null ? null : file.getPath();
                File file2 = vqbVar.W0;
                dieVar.E = file2 == null ? null : file2.getPath();
                File file3 = vqbVar.X0;
                dieVar.F = file3 == null ? null : file3.getPath();
                File file4 = vqbVar.Y0;
                dieVar.G = file4 == null ? null : file4.getPath();
                int q = MediaController.q(dieVar.k, dieVar.l, dieVar.m, true);
                float f4 = 8.0f;
                if (!vqbVar.K || str3 == null || vqbVar.v()) {
                    i3 = 0;
                    File file5 = vqbVar.Z0;
                    if (file5 != null) {
                        dieVar.o = file5.getAbsolutePath();
                    } else {
                        dieVar.o = str3;
                    }
                    dieVar.J = true;
                    dieVar.M = vqbVar.S;
                    if (vqbVar.v()) {
                        int i13 = 0;
                        boolean z3 = false;
                        while (i13 < vqbVar.T.size()) {
                            vqb vqbVar2 = (vqb) vqbVar.T.get(i13);
                            if (vqbVar2.K) {
                                vqbVar2.k0 = Math.max(vqbVar2.k0, iArr[i13][1]);
                                vqbVar2.l0 = Math.max(vqbVar2.l0, iArr[i13][2]);
                                f2 = f4;
                                vqbVar2.h0 = Math.max(vqbVar2.h0, iArr[i13][4]);
                                z3 = true;
                            } else {
                                f2 = f4;
                            }
                            i13++;
                            f4 = f2;
                            z3 = z3;
                        }
                        f = f4;
                        ArrayList a2 = cie.a(vqbVar);
                        dieVar.N = a2;
                        if (z3) {
                            int size = a2.size();
                            int i14 = 0;
                            cie cieVar = null;
                            long j7 = 0;
                            while (i14 < size) {
                                Object obj = a2.get(i14);
                                i14++;
                                cie cieVar2 = (cie) obj;
                                long j8 = j7;
                                if (cieVar2.b) {
                                    long j9 = cieVar2.o;
                                    if (j9 > j8) {
                                        j7 = j9;
                                        cieVar = cieVar2;
                                    }
                                }
                                j7 = j8;
                            }
                            if (cieVar != null) {
                                float f5 = cieVar.o;
                                float f6 = cieVar.k;
                                float f7 = cieVar.j;
                                long j10 = (long) ((f6 - f7) * f5);
                                vqbVar.h0 = j10;
                                dieVar.w = j10;
                                dieVar.r = j10;
                                j = -(cieVar.f + ((long) (f7 * f5)));
                                cieVar.f = j;
                                ArrayList arrayList8 = dieVar.N;
                                int size2 = arrayList8.size();
                                int i15 = 0;
                                while (i15 < size2) {
                                    Object obj2 = arrayList8.get(i15);
                                    i15++;
                                    cie cieVar3 = (cie) obj2;
                                    if (cieVar3.b && cieVar3 != cieVar) {
                                        cieVar3.f += j;
                                    }
                                }
                                dieVar.a = -1L;
                                dieVar.b = -1L;
                                dieVar.u = true;
                                dieVar.j = -1;
                                dieVar.v = 1.0f;
                                dieVar.m = -1;
                                dieVar.n = 30;
                                dieVar.q = (long) (((vqbVar.h0 / 1000.0f) * q) / f);
                                dieVar.B = null;
                            }
                        } else {
                            long j11 = vqbVar.S0;
                            vqbVar.h0 = j11;
                            dieVar.w = j11;
                            dieVar.r = j11;
                        }
                    } else {
                        f = 8.0f;
                        if (vqbVar.o0 != null) {
                            long j12 = (long) ((vqbVar.t0 - vqbVar.s0) * vqbVar.q0);
                            vqbVar.h0 = j12;
                            dieVar.w = j12;
                            dieVar.r = j12;
                        } else if (vqbVar.y != null) {
                            long j13 = (long) ((vqbVar.F - vqbVar.E) * vqbVar.C);
                            vqbVar.h0 = j13;
                            dieVar.w = j13;
                            dieVar.r = j13;
                        } else {
                            long j14 = vqbVar.S0;
                            vqbVar.h0 = j14;
                            dieVar.w = j14;
                            dieVar.r = j14;
                        }
                    }
                    j = 0;
                    dieVar.a = -1L;
                    dieVar.b = -1L;
                    dieVar.u = true;
                    dieVar.j = -1;
                    dieVar.v = 1.0f;
                    dieVar.m = -1;
                    dieVar.n = 30;
                    dieVar.q = (long) (((vqbVar.h0 / 1000.0f) * q) / f);
                    dieVar.B = null;
                } else {
                    dieVar.o = str3;
                    dieVar.J = false;
                    i3 = 0;
                    dieVar.n = Math.min(59, iArr[0][7]);
                    int B = MediaController.B(str3);
                    if (B == -1) {
                        B = iArr[0][3];
                    }
                    dieVar.j = B;
                    if (B >= 1000000 || (arrayList = vqbVar.T0) == null || arrayList.isEmpty()) {
                        int i16 = dieVar.j;
                        if (i16 < 500000) {
                            dieVar.m = 2500000;
                            dieVar.j = -1;
                        } else {
                            dieVar.m = Utilities.j(i16, 3000000, 500000);
                        }
                    } else {
                        dieVar.m = 2000000;
                        dieVar.j = -1;
                    }
                    StringBuilder sb2 = new StringBuilder("story bitrate, original = ");
                    sb2.append(dieVar.j);
                    sb2.append(" => ");
                    w50.q(dieVar.m, sb2);
                    int i17 = iArr[0][4];
                    long j15 = i17;
                    vqbVar.h0 = j15;
                    dieVar.w = j15 * 1000;
                    float f8 = j15;
                    long j16 = ((long) (vqbVar.Z * f8)) * 1000;
                    dieVar.a = j16;
                    long j17 = ((long) (vqbVar.a0 * f8)) * 1000;
                    dieVar.b = j17;
                    dieVar.r = j17 - j16;
                    dieVar.v = vqbVar.P;
                    dieVar.u = vqbVar.Y;
                    dieVar.q = (long) cz6.c(i17 / 1000.0f, q, 8.0f, r2[5]);
                    dieVar.q = Math.max(vqbVar.L.length(), dieVar.q);
                    dieVar.B = vqbVar.a1;
                    File file6 = vqbVar.Q0;
                    dieVar.D = file6 == null ? null : file6.getPath();
                    j = 0;
                }
                dieVar.S = vqbVar.a;
                dieVar.U = vqbVar.z0;
                dieVar.T = vqbVar.y0;
                dieVar.c = -1L;
                x07 x07Var2 = vqbVar.m0;
                if (x07Var2 != null) {
                    x07Var = x07Var2.clone();
                    dieVar.I = x07Var;
                } else {
                    x07Var = new x07();
                    dieVar.I = x07Var;
                }
                x07Var.B = new Matrix();
                dieVar.I.B.set(vqbVar.n0);
                dieVar.H = vqbVar.T0;
                dieVar.Q = Integer.valueOf(vqbVar.A0);
                dieVar.R = Integer.valueOf(vqbVar.B0);
                dieVar.V = true;
                dieVar.L = vqbVar.d1;
                dieVar.b0.clear();
                if (vqbVar.v() && !vqbVar.Y) {
                    ArrayList arrayList9 = dieVar.N;
                    int size3 = arrayList9.size();
                    int i18 = i3;
                    while (i18 < size3) {
                        Object obj3 = arrayList9.get(i18);
                        i18++;
                        cie cieVar4 = (cie) obj3;
                        if (cieVar4.b && cieVar4.e > 0.0f && !cieVar4.c) {
                            MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo = new MediaCodecVideoConvertor.MixedSoundInfo(cieVar4.d);
                            mixedSoundInfo.volume = cieVar4.e;
                            float f9 = cieVar4.j;
                            float f10 = cieVar4.o;
                            mixedSoundInfo.audioOffset = ((long) (f9 * f10)) * 1000;
                            mixedSoundInfo.startTime = cieVar4.f * 1000;
                            mixedSoundInfo.duration = ((long) ((cieVar4.k - f9) * f10)) * 1000;
                            dieVar.b0.add(mixedSoundInfo);
                        }
                    }
                }
                File file7 = vqbVar.o0;
                if (file7 != null) {
                    MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo2 = new MediaCodecVideoConvertor.MixedSoundInfo(file7.getAbsolutePath());
                    mixedSoundInfo2.volume = vqbVar.u0;
                    float f11 = vqbVar.s0;
                    float f12 = vqbVar.q0;
                    long j18 = ((long) (f11 * f12)) * 1000;
                    mixedSoundInfo2.audioOffset = j18;
                    if (vqbVar.K) {
                        long j19 = ((long) (vqbVar.r0 - (vqbVar.Z * vqbVar.h0))) * 1000;
                        mixedSoundInfo2.startTime = j19;
                        j5 = j19;
                        j4 = 0;
                    } else {
                        j4 = 0;
                        mixedSoundInfo2.startTime = 0L;
                        j5 = 0;
                    }
                    long j20 = j5 + j;
                    mixedSoundInfo2.startTime = j20;
                    if (j20 < j4) {
                        mixedSoundInfo2.audioOffset = j18 - j20;
                        mixedSoundInfo2.startTime = j4;
                    }
                    mixedSoundInfo2.duration = ((long) ((vqbVar.t0 - f11) * f12)) * 1000;
                    dieVar.b0.add(mixedSoundInfo2);
                }
                String str4 = vqbVar.y;
                if (str4 != null) {
                    MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo3 = new MediaCodecVideoConvertor.MixedSoundInfo(str4);
                    mixedSoundInfo3.volume = vqbVar.G;
                    float f13 = vqbVar.E;
                    float f14 = vqbVar.C;
                    long j21 = ((long) (f13 * f14)) * 1000;
                    mixedSoundInfo3.audioOffset = j21;
                    if (vqbVar.K) {
                        long j22 = ((long) (vqbVar.D - (vqbVar.Z * vqbVar.h0))) * 1000;
                        mixedSoundInfo3.startTime = j22;
                        j3 = j22;
                        j2 = 0;
                    } else {
                        j2 = 0;
                        mixedSoundInfo3.startTime = 0L;
                        j3 = 0;
                    }
                    long j23 = j3 + j;
                    mixedSoundInfo3.startTime = j23;
                    if (j23 < j2) {
                        mixedSoundInfo3.audioOffset = j21 - j23;
                        mixedSoundInfo3.startTime = j2;
                    }
                    mixedSoundInfo3.duration = ((long) ((vqbVar.F - f13) * f14)) * 1000;
                    dieVar.b0.add(mixedSoundInfo3);
                }
                egeVar2.a(dieVar);
                return;
            case 13:
                smd smdVar = (smd) this.b;
                df dfVar = (df) this.e;
                TLObject tLObject7 = (TLObject) this.d;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.c;
                try {
                    dfVar.dismiss();
                } catch (Exception e2) {
                    lk4.g(e2, true);
                }
                if (tLObject7 instanceof TLRPC.TL_boolTrue) {
                    wp7.w1(smdVar.e).Q3(0);
                    return;
                }
                if (tL_error7 == null || tL_error7.code != -1000) {
                    String M0 = oo6.M0(2131751028, null);
                    if (tL_error7 != null) {
                        StringBuilder l = w50.l(M0, "\n");
                        l.append(tL_error7.text);
                        M0 = l.toString();
                    }
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(smdVar.getContext());
                    String M02 = oo6.M0(R.string.AppName, null);
                    df dfVar2 = alertDialog$Builder2.a;
                    dfVar2.V = M02;
                    dfVar2.X = M0;
                    w50.v(null, 2131747396, alertDialog$Builder2, null);
                    return;
                }
                return;
            case 14:
                TLObject tLObject8 = (TLObject) this.d;
                dqd dqdVar = (dqd) this.b;
                eqd eqdVar = (eqd) this.e;
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.c;
                fqd.A--;
                if (tLObject8 instanceof TLRPC.TL_theme) {
                    TLRPC.TL_theme tL_theme2 = (TLRPC.TL_theme) tLObject8;
                    TLRPC.ThemeSettings themeSettings = tL_theme2.settings.size() > 0 ? tL_theme2.settings.get(0) : null;
                    if (dqdVar == null || themeSettings == null) {
                        TLRPC.Document document = tL_theme2.document;
                        if (document != null && document.id != tL_theme.document.id) {
                            if (dqdVar != null) {
                                dqdVar.r = tL_theme2;
                            } else {
                                eqdVar.J = tL_theme2;
                                eqdVar.K = false;
                                eqdVar.k0 = null;
                                eqdVar.l0 = null;
                                q28.f(eqdVar.I).a(eqdVar, q28.a2);
                                q28.f(eqdVar.I).a(eqdVar, q28.b2);
                                gk4 I = gk4.I(eqdVar.I);
                                TLRPC.TL_theme tL_theme3 = eqdVar.J;
                                I.a0(tL_theme3.document, tL_theme3, 1, 1);
                            }
                        }
                    } else {
                        if (eqd.a(dqdVar, themeSettings)) {
                            z = false;
                        } else {
                            eqd.g(dqdVar, themeSettings);
                            eqd eqdVar2 = fqd.I;
                            if (eqdVar2 == eqdVar && eqdVar2.c0 == dqdVar.a) {
                                fqd.s1(false, false);
                                fqd.H(a.b, false);
                                eqd eqdVar3 = fqd.I;
                                fqd.K1(eqdVar3, fqd.J == eqdVar3, -1, null);
                            }
                            z = true;
                        }
                        TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                        dqdVar.q = (wallPaper == null || (wallPaperSettings = wallPaper.settings) == null || !wallPaperSettings.motion) ? false : true;
                        r9 = z;
                    }
                    if (fqd.A != 0) {
                        fqd.B = (int) (System.currentTimeMillis() / 1000);
                        fqd.x1(r9, false);
                        return;
                    }
                    return;
                }
                r9 = false;
                if (fqd.A != 0) {
                }
                break;
            case 15:
                ((e91) this.b).a(fqd.T0((File) this.d, (String) this.e, (String[]) this.c));
                return;
            case 16:
                a();
                return;
            case 17:
                o6e o6eVar = (o6e) this.b;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.c;
                TLObject tLObject9 = (TLObject) this.d;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.e;
                y5e y5eVar = o6eVar.x1;
                n6e n6eVar = o6eVar.G1;
                o6eVar.k1 = null;
                if (tL_error8 != null && "TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error8.text)) {
                    o6eVar.Q0();
                    return;
                }
                if (tLObject9 instanceof TLRPC.TL_messages_translateResult) {
                    TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) tLObject9;
                    if (!tL_messages_translateResult.result.isEmpty() && tL_messages_translateResult.result.get(0) != null && tL_messages_translateResult.result.get(0).text != null) {
                        o6eVar.N1 = false;
                        TLRPC.TL_textWithEntities I0 = o6e.I0(tL_textWithEntities, tL_messages_translateResult.result.get(0));
                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(I0.text);
                        hh7.b(valueOf, I0.entities, false, true, false, false, 0);
                        o6eVar.y1.setText(o6eVar.J0(valueOf));
                        n6eVar.D(y5eVar);
                        return;
                    }
                }
                if (o6eVar.N1) {
                    o6eVar.dismiss();
                    q28.e().k(q28.Y4, 1, oo6.M0(2131743395, null));
                    return;
                }
                uwb.v(null, 2131743395, new w51((FrameLayout) o6eVar.b, o6eVar.K0), null);
                j6e j6eVar = o6eVar.v1.e;
                String str5 = o6eVar.u1;
                o6eVar.t1 = str5;
                j6eVar.setText(o6e.G0(str5, null, null));
                n6eVar.D(y5eVar);
                return;
            case 18:
                b();
                return;
            case 19:
                c();
                return;
            case 20:
                ((TwoStepVerificationActivity) this.b).w0((byte[]) this.e, (TLObject) this.d, (byte[]) this.c);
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
                ((VoIPService) this.b).lambda$startOutgoingCall$9((TLRPC.TL_error) this.c, (TLObject) this.d, (byte[]) this.e);
                return;
        }
    }

    public /* synthetic */ nab(m28 m28Var, TLRPC.TL_error tL_error, TLObject tLObject, Object obj, byte b) {
        this.a = b;
        this.b = m28Var;
        this.c = tL_error;
        this.d = tLObject;
        this.e = obj;
    }

    public /* synthetic */ nab(Context context, Runnable runnable, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 27;
        this.d = tLObject;
        this.c = tL_error;
        this.b = context;
        this.e = runnable;
    }

    public /* synthetic */ nab(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = obj4;
    }

    public /* synthetic */ nab(Object obj, Object obj2, TLObject tLObject, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.d = tLObject;
        this.c = obj3;
    }

    public /* synthetic */ nab(TLObject tLObject, dqd dqdVar, eqd eqdVar, TLRPC.TL_theme tL_theme) {
        this.a = (byte) 14;
        this.d = tLObject;
        this.b = dqdVar;
        this.e = eqdVar;
        this.c = tL_theme;
    }
}
