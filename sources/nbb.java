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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nbb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ nbb(yfe yfeVar, String str, TLRPC.TL_error tL_error, TLObject tLObject) {
        this.a = (byte) 24;
        this.b = yfeVar;
        this.e = str;
        this.c = tL_error;
        this.d = tLObject;
    }

    private final void a() {
        int i;
        w1e w1eVar = (w1e) this.b;
        TLObject tLObject = (TLObject) this.d;
        String str = (String) this.e;
        df dfVar = (df) this.c;
        a2e a2eVar = w1eVar.a;
        if (tLObject != null) {
            TLRPC.Updates updates = (TLRPC.Updates) tLObject;
            for (int i2 = 0; i2 < updates.updates.size(); i2++) {
                if (updates.updates.get(i2) instanceof scc) {
                    scc sccVar = (scc) updates.updates.get(i2);
                    TLRPC.TL_messageActionTopicCreate tL_messageActionTopicCreate = new TLRPC.TL_messageActionTopicCreate();
                    tL_messageActionTopicCreate.title = str;
                    TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                    tL_messageService.action = tL_messageActionTopicCreate;
                    tL_messageService.peer_id = a2eVar.getMessagesController().C1(a2eVar.a);
                    tL_messageService.dialog_id = a2eVar.a;
                    tL_messageService.id = sccVar.id;
                    tL_messageService.date = (int) (System.currentTimeMillis() / 1000);
                    ArrayList arrayList = new ArrayList();
                    i = ((e) a2eVar).currentAccount;
                    arrayList.add(new vh7(i, tL_messageService, false, false));
                    TLRPC.Chat O0 = a2eVar.getMessagesController().O0(Long.valueOf(-a2eVar.a));
                    TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                    tL_forumTopic.id = sccVar.id;
                    long j = a2eVar.b;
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
                    tL_forumTopic.from_id = a2eVar.getMessagesController().C1(a2eVar.getUserConfig().n);
                    tL_forumTopic.notify_settings = new TLRPC.TL_peerNotifySettings();
                    tL_forumTopic.icon_color = a2eVar.I;
                    rx1 rx1Var = a2eVar.H;
                    if (rx1Var != null) {
                        rx1Var.rb();
                        rx1Var.vb();
                        rx1Var.cc(arrayList, O0, tL_messageService.id, 1, 1, tL_forumTopic);
                        rx1Var.c = true;
                        rx1Var.X6();
                        rx1Var.Pd(true);
                        rx1Var.t1.n(true);
                        rx1Var.Vd();
                        rx1Var.k2.setCurrentTopic(rx1Var.c());
                        rx1Var.Sd(true);
                        rx1Var.fd(true);
                        rx1Var.M7(true);
                        rx1Var.N4(true, true);
                        rx1Var.kb();
                        a2eVar.getMessagesController().m4.r(a2eVar.a, tL_forumTopic, true);
                        a2eVar.finishFragment();
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", -a2eVar.a);
                        bundle.putInt("message_id", 1);
                        bundle.putInt("unread_count", 0);
                        bundle.putBoolean("historyPreloaded", false);
                        rx1 rx1Var2 = new rx1(bundle);
                        rx1Var2.cc(arrayList, O0, tL_messageService.id, 1, 1, tL_forumTopic);
                        rx1Var2.c = true;
                        a2eVar.getMessagesController().m4.r(a2eVar.a, tL_forumTopic, true);
                        a2eVar.presentFragment(rx1Var2);
                    }
                }
            }
        }
        dfVar.dismiss();
    }

    private final void b() {
        l9e l9eVar = (l9e) this.b;
        vh7 vh7Var = (vh7) this.d;
        q41 q41Var = (q41) this.e;
        kt2 kt2Var = (kt2) this.c;
        vh7Var.k.originalLanguage = "und";
        l9eVar.getMessagesStorage().d2(q41Var.a, vh7Var.k);
        l9eVar.Q.remove(q41Var);
        kt2Var.a("und");
    }

    private final void c() {
        l9e l9eVar = (l9e) this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
        String str = (String) this.e;
        j9e j9eVar = (j9e) this.c;
        storyItem.detectedLng = str;
        l9eVar.getMessagesController().S1().k.h(storyItem.dialogId, storyItem);
        l9eVar.O.remove(j9eVar);
    }

    private final void d() {
        ybe ybeVar = (ybe) this.b;
        TLObject tLObject = (TLObject) this.d;
        String str = (String) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            ybeVar.l0(new rud((Object) ybeVar, (Object) str, (byte) 20));
            return;
        }
        if (tL_error == null || tL_error.text.startsWith("CODE_INVALID")) {
            ybeVar.G0();
        } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
            ybeVar.O0(qo6.M0(2131743380, null), tL_error.text);
        } else {
            int intValue = Utilities.z(tL_error.text).intValue();
            ybeVar.O0(qo6.M0(2131743380, null), qo6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? qo6.G(intValue, "Seconds", new Object[0]) : qo6.G(intValue / 60, "Minutes", new Object[0])));
        }
    }

    private final void e() {
        ede edeVar = (ede) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        HashSet hashSet = (HashSet) this.e;
        ArrayList arrayList2 = (ArrayList) this.c;
        int i = edeVar.a;
        kq7.w1(i).q4(arrayList, true);
        ArrayList arrayList3 = edeVar.b;
        boolean isEmpty = arrayList3.isEmpty();
        int i2 = 0;
        while (i2 < arrayList3.size()) {
            dde ddeVar = (dde) arrayList3.get(i2);
            if (ddeVar == null || ddeVar.a() <= 0 || hashSet.contains(Long.valueOf(ddeVar.b))) {
                arrayList3.remove(i2);
                i2--;
            }
            i2++;
        }
        arrayList3.addAll(arrayList2);
        boolean isEmpty2 = arrayList3.isEmpty();
        edeVar.c = true;
        edeVar.d = false;
        if (isEmpty != isEmpty2) {
            e38.f(i).k(e38.g3, new Object[0]);
        }
        edeVar.e();
        if (edeVar.e) {
            edeVar.e = false;
            edeVar.d();
        }
    }

    private final void f() {
        String e;
        BufferedWriter bufferedWriter;
        tl4 tl4Var = (tl4) this.b;
        String str = (String) this.d;
        Map map = (Map) this.e;
        List list = (List) this.c;
        it7 it7Var = (it7) tl4Var.b;
        AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) tl4Var.h;
        if (((String) atomicMarkableReference.getReference()) != null) {
            it7Var.i(str, (String) atomicMarkableReference.getReference());
        }
        if (!map.isEmpty()) {
            it7Var.h(str, map, false);
        }
        if (list.isEmpty()) {
            return;
        }
        File b = it7Var.a.b(str, "rollouts-state");
        if (list.isEmpty()) {
            it7.g(b, "Rollout state is empty for session: " + str);
            return;
        }
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                e = it7.e(list);
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(b), it7.b));
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e2) {
            e = e2;
        }
        try {
            bufferedWriter.write(e);
            bufferedWriter.flush();
            tr2.b(bufferedWriter, "Failed to close rollouts state file.");
        } catch (Exception e3) {
            e = e3;
            bufferedWriter2 = bufferedWriter;
            Log.w("FirebaseCrashlytics", "Error serializing rollouts state.", e);
            it7.f(b);
            tr2.b(bufferedWriter2, "Failed to close rollouts state file.");
        } catch (Throwable th2) {
            th = th2;
            bufferedWriter2 = bufferedWriter;
            tr2.b(bufferedWriter2, "Failed to close rollouts state file.");
            throw th;
        }
    }

    private final void g() {
        e R;
        yfe yfeVar = (yfe) this.b;
        String str = (String) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        int i = yfeVar.a;
        ArrayList arrayList = (ArrayList) yfeVar.c.remove(str);
        if (arrayList != null) {
            int i2 = 0;
            if (tL_error == null) {
                ijc ijcVar = (ijc) tLObject;
                kq7.w1(i).q4(ijcVar.users, false);
                kq7.w1(i).j4(ijcVar.chats, false);
                at7.b0(i).r1(ijcVar.users, ijcVar.chats, false, true);
                long F1 = vh7.F1(ijcVar.peer);
                yfeVar.b.put(str, new xfe(F1));
                while (i2 < arrayList.size()) {
                    ((qhe) arrayList.get(i2)).a(Long.valueOf(F1));
                    i2++;
                }
                return;
            }
            String str2 = tL_error.text;
            if (str2 != null && "STARREF_EXPIRED".equals(str2)) {
                while (i2 < arrayList.size()) {
                    ((qhe) arrayList.get(i2)).a(Long.MAX_VALUE);
                    i2++;
                }
                return;
            }
            while (i2 < arrayList.size()) {
                ((qhe) arrayList.get(i2)).a(null);
                i2++;
            }
            String str3 = tL_error.text;
            if (str3 == null || !str3.contains("FLOOD_WAIT") || (R = LaunchActivity.R()) == null) {
                return;
            }
            ayb.v(null, 2131750605, x51.b0(R), null);
        }
    }

    private final void h() {
        rge rgeVar = (rge) this.b;
        df dfVar = (df) this.e;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        if (rgeVar.p) {
            rgeVar.p = false;
            dfVar.dismiss();
            if (!(tLObject instanceof akc)) {
                tge.j(rgeVar.o, tL_error != null ? tL_error.text : null);
                return;
            }
            akc akcVar = (akc) tLObject;
            tge.b(rgeVar, null, qo6.M0(2131750404, null), qo6.a0(null, null, 2131750405, "@" + rgeVar.d, qo6.a0(null, null, 2131749483, c.u(akcVar.amount, false))), new mge(rgeVar, akcVar, (byte) 1));
        }
    }

    private final void i() {
        ((VideoAds) this.b).lambda$show$14((Context) this.d, (TLRPC.TL_sponsoredMessage) this.e, (y66) this.c);
    }

    private final void j() {
        VoIPPreNotificationService.lambda$acknowledge$2((TLObject) this.d, (TLRPC.TL_error) this.c, (Context) this.b, (Runnable) this.e);
    }

    private final void k() {
        ((VoIPService) this.b).lambda$startConferenceGroupCall$34((TLObject) this.d, (k5) this.e, (TLRPC.TL_error) this.c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v21, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v30 */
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
        byte b;
        SQLitePreparedStatement sQLitePreparedStatement2;
        int i2;
        int i3;
        float f;
        long j;
        int i4;
        float f2;
        long j2;
        l17 l17Var;
        long j3;
        long j4;
        long j5;
        long j6;
        ArrayList arrayList;
        boolean z;
        TLRPC.WallPaperSettings wallPaperSettings;
        byte b2 = 6;
        int i5 = 1;
        r8 = true;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                geb gebVar = (geb) this.b;
                TLObject tLObject = (TLObject) this.d;
                kta ktaVar = (kta) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (!(tLObject instanceof blc)) {
                    q51 Z = gebVar.j().Z(tL_error);
                    Z.u = true;
                    Z.j();
                    return;
                }
                blc blcVar = (blc) tLObject;
                kq7.w1(gebVar.a).q4(blcVar.users, false);
                kq7.w1(gebVar.a).j4(blcVar.chats, false);
                kq7.w1(gebVar.a).i4(blcVar.full_chat);
                if (blcVar.full_chat.stargifts_available) {
                    ktaVar.run();
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, gebVar.K0, gebVar.getContext());
                alertDialog$Builder.a.V = qo6.M0(2131750140, null);
                alertDialog$Builder.a.X = qo6.M0(2131750141, null);
                w50.v(null, 2131747396, alertDialog$Builder, null);
                return;
            case 1:
                geb gebVar2 = (geb) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                t4c t4cVar = (t4c) this.e;
                if (tL_error2 != null || !(tLObject2 instanceof TLRPC.Updates)) {
                    gebVar2.j().g0(tL_error2, false);
                    return;
                }
                gebVar2.o2 = true;
                gebVar2.w3 = null;
                gebVar2.Z0(t4cVar, (TLRPC.Updates) tLObject2, new mab(gebVar2, (byte) 13));
                Utilities.d.b(new jbb(gebVar2, tLObject2, b2));
                return;
            case 2:
                geb gebVar3 = (geb) this.b;
                vh7 vh7Var = (vh7) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.c;
                gebVar3.p3 = true;
                gebVar3.l2(vh7Var, null);
                gebVar3.D2(0, true, null);
                hs4 hs4Var = gebVar3.U1;
                if (hs4Var != null) {
                    hs4Var.c(true);
                }
                sgb.v(gebVar3.a, false).L();
                jgb D = sgb.v(gebVar3.a, false).D(mfe.h(gebVar3.a).e(), false);
                if (D != null) {
                    D.m(arrayList2, starGift);
                    return;
                }
                return;
            case 3:
                fdb fdbVar = (fdb) this.b;
                TL_stars.StarGift starGift2 = (TL_stars.StarGift) this.d;
                ArrayList arrayList3 = (ArrayList) this.e;
                Runnable runnable = (Runnable) this.c;
                ip ipVar = fdbVar.L;
                fdbVar.m0 = false;
                if (starGift2 != null) {
                    an.h3(runnable);
                    return;
                }
                tj9 tj9Var = fdbVar.q0;
                if (tj9Var != null) {
                    tj9Var.d();
                    an.i3(new wbb((byte) 1), 750L);
                }
                fdbVar.U.animate().alpha(0.0f).start();
                fdbVar.W.animate().alpha(1.0f).start();
                fdbVar.K.animate().alpha(1.0f).start();
                fdbVar.V.animate().alpha(0.0f).start();
                fdbVar.T.animate().alpha(1.0f).start();
                fdbVar.Q.setText(an.X2(qo6.G(arrayList3.size(), "GiftCraftFailedText", new Object[0])));
                ipVar.setText(qo6.M0(2131749661, null));
                ipVar.setTranslationY(an.M(6.0f));
                fdbVar.M.setAlpha(0.0f);
                if (fdbVar.S != null) {
                    int i6 = 0;
                    while (true) {
                        r85[] r85VarArr = fdbVar.S;
                        if (i6 < r85VarArr.length) {
                            an.F2(r85VarArr[i6]);
                            i6++;
                        } else {
                            fdbVar.S = null;
                        }
                    }
                }
                fdbVar.S = new r85[arrayList3.size()];
                int i7 = 0;
                while (i7 < arrayList3.size()) {
                    TL_stars.StarGift starGift3 = (TL_stars.StarGift) arrayList3.get(i7);
                    r85 r85Var = new r85(fdbVar.d0, fdbVar.a, fdbVar.getContext());
                    r85Var.h(starGift3, false, false, false, false, true);
                    r85Var.y.setVisibility(8);
                    r85Var.setRibbonColor(-3065286);
                    vg0 vg0Var = r85Var.H;
                    FrameLayout.LayoutParams e = tzg.e(42, 42, 17);
                    r85Var.I = e;
                    vg0Var.setLayoutParams(e);
                    int i8 = i7 + 1;
                    boolean z3 = i8 >= arrayList3.size();
                    LinearLayout linearLayout = fdbVar.R;
                    fdbVar.S[i7] = r85Var;
                    linearLayout.addView(r85Var, tzg.q(74, 74, 0.0f, 51, 0, 0, z3 ? 0 : 6, 0));
                    i7 = i8;
                }
                return;
            case 4:
                qkb qkbVar = (qkb) this.b;
                on1 on1Var = (on1) this.d;
                String str = (String) this.e;
                jz jzVar = (jz) this.c;
                elb elbVar = qkbVar.x;
                if (on1Var != null) {
                    elbVar.Y.p(str, on1Var);
                    if (!jzVar.b && (i = jzVar.a) >= 0) {
                        View m = elbVar.X.m(i);
                        if (m instanceof qkb) {
                            qkbVar.r.e = on1Var;
                            qkb qkbVar2 = (qkb) m;
                            qkbVar2.b.x0.d(false, false);
                            qkbVar2.g(false);
                        }
                    }
                }
                elbVar.k0();
                return;
            case 5:
                rkb rkbVar = (rkb) this.b;
                on1 on1Var2 = (on1) this.d;
                String str2 = (String) this.e;
                ihe iheVar = (ihe) this.c;
                rkbVar.k = false;
                rkbVar.d = on1Var2;
                rkbVar.g = str2;
                pkb pkbVar = (pkb) iheVar.run();
                if (pkbVar != null) {
                    pkbVar.e(rkbVar, true);
                    return;
                }
                return;
            case 6:
                umb umbVar = (umb) this.b;
                TLObject tLObject3 = (TLObject) this.d;
                smb smbVar = (smb) this.e;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                if (!(tLObject3 instanceof TLRPC.TL_messageMediaDocument)) {
                    umbVar.i();
                    umbVar.n(tL_error3);
                    return;
                } else {
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) tLObject3;
                    smbVar.e = q57.d0(tL_messageMediaDocument.document, smbVar.c);
                    smbVar.f = tL_messageMediaDocument;
                    umbVar.b();
                    return;
                }
            case 7:
                umb umbVar2 = (umb) this.b;
                ArrayList arrayList4 = (ArrayList) this.d;
                wq8 wq8Var = (wq8) this.e;
                rmb rmbVar = (rmb) this.c;
                umbVar2.K = true;
                umbVar2.L = (rmb[]) arrayList4.toArray(new rmb[0]);
                wq8Var.a(rmbVar);
                return;
            case 8:
                bob bobVar = (bob) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                q57 q57Var = (q57) this.e;
                bobVar.Y1 = 0;
                if (tL_error4 != null) {
                    bobVar.dismiss();
                    e eVar = bobVar.E1;
                    if (eVar != null) {
                        ayb.v(null, 2131754378, x51.b0(eVar), null);
                        return;
                    }
                    return;
                }
                ft8 ft8Var = new ft8(bobVar, (byte) 3);
                ft8Var.addTarget(bobVar.b);
                TransitionManager.beginDelayedTransition(bobVar.c, ft8Var);
                bobVar.q1.setVisibility(0);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject4;
                bobVar.L1 = tL_messages_stickerSet;
                q57Var.N1(tL_messages_stickerSet, false);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = bobVar.L1;
                if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.documents.isEmpty()) {
                    bobVar.dismiss();
                    return;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = bobVar.L1;
                bobVar.a2 = (tL_messages_stickerSet3 == null || (stickerSet = tL_messages_stickerSet3.set) == null || stickerSet.masks) ? false : true;
                bobVar.z0();
                q57Var.t1(bobVar.L1);
                bobVar.R0();
                bobVar.P0();
                bobVar.O0();
                bobVar.m1.f();
                return;
            case 9:
                xr8 xr8Var = (xr8) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                l5d l5dVar = (l5d) this.e;
                xr8Var.Y1 = 0;
                if (tL_error5 != null || !(tLObject5 instanceof Vector)) {
                    dl.c0(xr8Var.a, tL_error5, xr8Var.E1, l5dVar, new Object[0]);
                    xr8Var.dismiss();
                    return;
                }
                Vector vector = (Vector) tLObject5;
                if (vector.objects.isEmpty()) {
                    xr8Var.dismiss();
                    return;
                }
                if (vector.objects.size() == 1) {
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) vector.objects.get(0);
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                    xr8Var.O1 = tL_inputStickerSetID;
                    TLRPC.StickerSet stickerSet2 = stickerSetCovered.set;
                    tL_inputStickerSetID.id = stickerSet2.id;
                    tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                    xr8Var.H0();
                    return;
                }
                ArrayList arrayList5 = new ArrayList();
                xr8Var.P1 = arrayList5;
                arrayList5.addAll(vector.objects);
                xr8Var.l1.setLayoutParams(tzg.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
                xr8Var.p1.setVisibility(8);
                xr8Var.C1[0].setVisibility(8);
                xr8Var.m1.f();
                return;
            case 10:
                bpb bpbVar = (bpb) this.b;
                TLObject tLObject6 = (TLObject) this.d;
                qhe qheVar = (qhe) this.e;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.c;
                bpbVar.i = false;
                if (tLObject6 instanceof TL_stories.TL_storyAlbum) {
                    gpb a = gpb.a((TL_stories.TL_storyAlbum) tLObject6);
                    bpbVar.h.add(a);
                    bpbVar.g(true);
                    qheVar.a(a);
                    return;
                }
                if (tL_error6 == null || (T = LaunchActivity.T()) == null) {
                    c = 0;
                } else {
                    c = 0;
                    x51.b0(T).g0(tL_error6, false);
                }
                e38 f3 = e38.f(bpbVar.a);
                Object[] objArr = new Object[2];
                objArr[c] = Long.valueOf(bpbVar.b);
                objArr[1] = bpbVar;
                f3.k(e38.p3, objArr);
                return;
            case 11:
                int i9 = 2;
                int i10 = 5;
                int i11 = 4;
                int i12 = 3;
                fpb fpbVar = (fpb) this.b;
                ArrayList arrayList6 = (ArrayList) this.d;
                at7 at7Var = (at7) this.e;
                ArrayList arrayList7 = (ArrayList) this.c;
                int i13 = fpbVar.f;
                StringBuilder sb = new StringBuilder("StoriesList ");
                byte b3 = fpbVar.e;
                sb.append((int) b3);
                sb.append("{");
                long j7 = fpbVar.d;
                sb.append(j7);
                sb.append("} saveCache {");
                sb.append(npb.k0(arrayList6));
                de9.r("}", sb);
                try {
                    SQLiteDatabase sQLiteDatabase = at7Var.b;
                    SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("REPLACE INTO profile_stories VALUES(?, ?, ?, ?, ?, ?)");
                    try {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("DELETE FROM profile_stories_albums_links WHERE dialog_id = " + j7 + " AND album_id = " + i13).stepThis().dispose();
                        SQLitePreparedStatement executeFast2 = sQLiteDatabase.executeFast("REPLACE INTO profile_stories_albums_links VALUES(?, ?, ?, ?)");
                        int i14 = 0;
                        while (i14 < arrayList6.size()) {
                            try {
                                TL_stories.StoryItem storyItem = ((vh7) arrayList6.get(i14)).l;
                                if (storyItem == null) {
                                    i2 = i10;
                                    i3 = i11;
                                } else {
                                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(storyItem.getObjectSize());
                                    storyItem.serializeToStream(nativeByteBuffer);
                                    executeFast.requery();
                                    executeFast.bindLong(i5, j7);
                                    int i15 = i5;
                                    executeFast.bindInteger(i9, storyItem.id);
                                    executeFast.bindByteBuffer(i12, nativeByteBuffer);
                                    executeFast.bindInteger(i11, b3);
                                    i2 = i10;
                                    executeFast.bindInteger(i2, fpbVar.m.contains(Integer.valueOf(storyItem.id)) ? 1 : 0);
                                    executeFast.bindInteger(6, arrayList7.indexOf(Integer.valueOf(storyItem.id)) + 1);
                                    executeFast.step();
                                    nativeByteBuffer.reuse();
                                    executeFast2.requery();
                                    executeFast2.bindLong(i15, j7);
                                    executeFast2.bindInteger(2, i13);
                                    executeFast2.bindInteger(3, storyItem.id);
                                    i3 = 4;
                                    executeFast2.bindInteger(4, i14);
                                    executeFast2.step();
                                }
                                i14++;
                                i11 = i3;
                                i10 = i2;
                                i5 = 1;
                                i12 = 3;
                                i9 = 2;
                            } catch (Throwable th) {
                                th = th;
                                sQLitePreparedStatement = executeFast2;
                                b = 1;
                                sQLitePreparedStatement2 = executeFast;
                                try {
                                    at7Var.p(th, b);
                                    an.h3(new cpb(fpbVar, b));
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
                    }
                } catch (Throwable th3) {
                    th = th3;
                    sQLitePreparedStatement = null;
                    b = 1;
                    sQLitePreparedStatement2 = null;
                }
                an.h3(new cpb(fpbVar, b));
                return;
            case 12:
                urb urbVar = (urb) this.b;
                String str3 = (String) this.d;
                int[][] iArr = (int[][]) this.e;
                qhe qheVar2 = (qhe) this.c;
                urbVar.getClass();
                sje sjeVar = new sje();
                sjeVar.K = true;
                sjeVar.a0 = urbVar.c1;
                sjeVar.h = urbVar.k0;
                sjeVar.i = urbVar.l0;
                sjeVar.k = urbVar.i0;
                sjeVar.l = urbVar.j0;
                File file = urbVar.P0;
                sjeVar.C = file == null ? null : file.getPath();
                File file2 = urbVar.W0;
                sjeVar.E = file2 == null ? null : file2.getPath();
                File file3 = urbVar.X0;
                sjeVar.F = file3 == null ? null : file3.getPath();
                File file4 = urbVar.Y0;
                sjeVar.G = file4 == null ? null : file4.getPath();
                int q = MediaController.q(sjeVar.k, sjeVar.l, sjeVar.m, true);
                float f4 = 8.0f;
                if (!urbVar.K || str3 == null || urbVar.v()) {
                    File file5 = urbVar.Z0;
                    if (file5 != null) {
                        sjeVar.o = file5.getAbsolutePath();
                    } else {
                        sjeVar.o = str3;
                    }
                    sjeVar.J = true;
                    sjeVar.M = urbVar.S;
                    if (urbVar.v()) {
                        boolean z4 = false;
                        for (int i16 = 0; i16 < urbVar.T.size(); i16++) {
                            urb urbVar2 = (urb) urbVar.T.get(i16);
                            if (urbVar2.K) {
                                urbVar2.k0 = Math.max(urbVar2.k0, iArr[i16][1]);
                                urbVar2.l0 = Math.max(urbVar2.l0, iArr[i16][2]);
                                urbVar2.h0 = Math.max(urbVar2.h0, iArr[i16][4]);
                                z4 = true;
                            }
                        }
                        ArrayList a2 = rje.a(urbVar);
                        sjeVar.N = a2;
                        if (z4) {
                            int size = a2.size();
                            rje rjeVar = null;
                            int i17 = 0;
                            long j8 = 0;
                            while (i17 < size) {
                                Object obj = a2.get(i17);
                                i17++;
                                rje rjeVar2 = (rje) obj;
                                if (rjeVar2.b) {
                                    f2 = f4;
                                    j2 = j8;
                                    long j9 = rjeVar2.o;
                                    if (j9 > j2) {
                                        j8 = j9;
                                        rjeVar = rjeVar2;
                                        f4 = f2;
                                    }
                                } else {
                                    f2 = f4;
                                    j2 = j8;
                                }
                                j8 = j2;
                                f4 = f2;
                            }
                            f = f4;
                            if (rjeVar != null) {
                                float f5 = rjeVar.o;
                                float f6 = rjeVar.k;
                                float f7 = rjeVar.j;
                                long j10 = (long) ((f6 - f7) * f5);
                                urbVar.h0 = j10;
                                sjeVar.w = j10;
                                sjeVar.r = j10;
                                j = -(rjeVar.f + ((long) (f7 * f5)));
                                rjeVar.f = j;
                                ArrayList arrayList8 = sjeVar.N;
                                int size2 = arrayList8.size();
                                int i18 = 0;
                                while (i18 < size2) {
                                    Object obj2 = arrayList8.get(i18);
                                    i18++;
                                    rje rjeVar3 = (rje) obj2;
                                    if (!rjeVar3.b || rjeVar3 == rjeVar) {
                                        i4 = size2;
                                    } else {
                                        i4 = size2;
                                        rjeVar3.f += j;
                                    }
                                    size2 = i4;
                                }
                                sjeVar.a = -1L;
                                sjeVar.b = -1L;
                                sjeVar.u = true;
                                sjeVar.j = -1;
                                sjeVar.v = 1.0f;
                                sjeVar.m = -1;
                                sjeVar.n = 30;
                                sjeVar.q = (long) (((urbVar.h0 / 1000.0f) * q) / f);
                                sjeVar.B = null;
                            }
                        } else {
                            long j11 = urbVar.S0;
                            urbVar.h0 = j11;
                            sjeVar.w = j11;
                            sjeVar.r = j11;
                            f = 8.0f;
                        }
                    } else {
                        f = 8.0f;
                        if (urbVar.o0 != null) {
                            long j12 = (long) ((urbVar.t0 - urbVar.s0) * urbVar.q0);
                            urbVar.h0 = j12;
                            sjeVar.w = j12;
                            sjeVar.r = j12;
                        } else if (urbVar.y != null) {
                            long j13 = (long) ((urbVar.F - urbVar.E) * urbVar.C);
                            urbVar.h0 = j13;
                            sjeVar.w = j13;
                            sjeVar.r = j13;
                        } else {
                            long j14 = urbVar.S0;
                            urbVar.h0 = j14;
                            sjeVar.w = j14;
                            sjeVar.r = j14;
                        }
                    }
                    j = 0;
                    sjeVar.a = -1L;
                    sjeVar.b = -1L;
                    sjeVar.u = true;
                    sjeVar.j = -1;
                    sjeVar.v = 1.0f;
                    sjeVar.m = -1;
                    sjeVar.n = 30;
                    sjeVar.q = (long) (((urbVar.h0 / 1000.0f) * q) / f);
                    sjeVar.B = null;
                } else {
                    sjeVar.o = str3;
                    sjeVar.J = false;
                    sjeVar.n = Math.min(59, iArr[0][7]);
                    int B = MediaController.B(str3);
                    if (B == -1) {
                        B = iArr[0][3];
                    }
                    sjeVar.j = B;
                    if (B >= 1000000 || (arrayList = urbVar.T0) == null || arrayList.isEmpty()) {
                        int i19 = sjeVar.j;
                        if (i19 < 500000) {
                            sjeVar.m = 2500000;
                            sjeVar.j = -1;
                        } else {
                            sjeVar.m = Utilities.j(i19, 3000000, 500000);
                        }
                    } else {
                        sjeVar.m = 2000000;
                        sjeVar.j = -1;
                    }
                    StringBuilder sb2 = new StringBuilder("story bitrate, original = ");
                    sb2.append(sjeVar.j);
                    sb2.append(" => ");
                    w50.q(sjeVar.m, sb2);
                    int i20 = iArr[0][4];
                    long j15 = i20;
                    urbVar.h0 = j15;
                    sjeVar.w = j15 * 1000;
                    float f8 = j15;
                    long j16 = ((long) (urbVar.Z * f8)) * 1000;
                    sjeVar.a = j16;
                    long j17 = ((long) (urbVar.a0 * f8)) * 1000;
                    sjeVar.b = j17;
                    sjeVar.r = j17 - j16;
                    sjeVar.v = urbVar.P;
                    sjeVar.u = urbVar.Y;
                    sjeVar.q = (long) qz6.c(i20 / 1000.0f, q, 8.0f, r2[5]);
                    sjeVar.q = Math.max(urbVar.L.length(), sjeVar.q);
                    sjeVar.B = urbVar.a1;
                    File file6 = urbVar.Q0;
                    sjeVar.D = file6 == null ? null : file6.getPath();
                    j = 0;
                }
                sjeVar.S = urbVar.a;
                sjeVar.U = urbVar.z0;
                sjeVar.T = urbVar.y0;
                sjeVar.c = -1L;
                l17 l17Var2 = urbVar.m0;
                if (l17Var2 != null) {
                    l17Var = l17Var2.clone();
                    sjeVar.I = l17Var;
                } else {
                    l17Var = new l17();
                    sjeVar.I = l17Var;
                }
                l17Var.B = new Matrix();
                sjeVar.I.B.set(urbVar.n0);
                sjeVar.H = urbVar.T0;
                sjeVar.Q = Integer.valueOf(urbVar.A0);
                sjeVar.R = Integer.valueOf(urbVar.B0);
                sjeVar.V = true;
                sjeVar.L = urbVar.d1;
                sjeVar.b0.clear();
                if (urbVar.v() && !urbVar.Y) {
                    ArrayList arrayList9 = sjeVar.N;
                    int size3 = arrayList9.size();
                    int i21 = 0;
                    while (i21 < size3) {
                        Object obj3 = arrayList9.get(i21);
                        i21++;
                        rje rjeVar4 = (rje) obj3;
                        if (rjeVar4.b && rjeVar4.e > 0.0f && !rjeVar4.c) {
                            MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo = new MediaCodecVideoConvertor.MixedSoundInfo(rjeVar4.d);
                            mixedSoundInfo.volume = rjeVar4.e;
                            float f9 = rjeVar4.j;
                            float f10 = rjeVar4.o;
                            mixedSoundInfo.audioOffset = ((long) (f9 * f10)) * 1000;
                            mixedSoundInfo.startTime = rjeVar4.f * 1000;
                            mixedSoundInfo.duration = ((long) ((rjeVar4.k - f9) * f10)) * 1000;
                            sjeVar.b0.add(mixedSoundInfo);
                        }
                    }
                }
                File file7 = urbVar.o0;
                if (file7 != null) {
                    MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo2 = new MediaCodecVideoConvertor.MixedSoundInfo(file7.getAbsolutePath());
                    mixedSoundInfo2.volume = urbVar.u0;
                    float f11 = urbVar.s0;
                    float f12 = urbVar.q0;
                    long j18 = ((long) (f11 * f12)) * 1000;
                    mixedSoundInfo2.audioOffset = j18;
                    if (urbVar.K) {
                        long j19 = ((long) (urbVar.r0 - (urbVar.Z * urbVar.h0))) * 1000;
                        mixedSoundInfo2.startTime = j19;
                        j6 = j19;
                        j5 = 0;
                    } else {
                        j5 = 0;
                        mixedSoundInfo2.startTime = 0L;
                        j6 = 0;
                    }
                    long j20 = j6 + j;
                    mixedSoundInfo2.startTime = j20;
                    if (j20 < j5) {
                        mixedSoundInfo2.audioOffset = j18 - j20;
                        mixedSoundInfo2.startTime = j5;
                    }
                    mixedSoundInfo2.duration = ((long) ((urbVar.t0 - f11) * f12)) * 1000;
                    sjeVar.b0.add(mixedSoundInfo2);
                }
                String str4 = urbVar.y;
                if (str4 != null) {
                    MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo3 = new MediaCodecVideoConvertor.MixedSoundInfo(str4);
                    mixedSoundInfo3.volume = urbVar.G;
                    float f13 = urbVar.E;
                    float f14 = urbVar.C;
                    long j21 = ((long) (f13 * f14)) * 1000;
                    mixedSoundInfo3.audioOffset = j21;
                    if (urbVar.K) {
                        long j22 = ((long) (urbVar.D - (urbVar.Z * urbVar.h0))) * 1000;
                        mixedSoundInfo3.startTime = j22;
                        j4 = j22;
                        j3 = 0;
                    } else {
                        j3 = 0;
                        mixedSoundInfo3.startTime = 0L;
                        j4 = 0;
                    }
                    long j23 = j4 + j;
                    mixedSoundInfo3.startTime = j23;
                    if (j23 < j3) {
                        mixedSoundInfo3.audioOffset = j21 - j23;
                        mixedSoundInfo3.startTime = j3;
                    }
                    mixedSoundInfo3.duration = ((long) ((urbVar.F - f13) * f14)) * 1000;
                    sjeVar.b0.add(mixedSoundInfo3);
                }
                qheVar2.a(sjeVar);
                return;
            case 13:
                bod bodVar = (bod) this.b;
                df dfVar = (df) this.e;
                TLObject tLObject7 = (TLObject) this.d;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.c;
                try {
                    dfVar.dismiss();
                } catch (Exception e2) {
                    mk4.g(e2, true);
                }
                if (tLObject7 instanceof TLRPC.TL_boolTrue) {
                    kq7.w1(bodVar.e).Q3(0);
                    return;
                }
                if (tL_error7 == null || tL_error7.code != -1000) {
                    String M0 = qo6.M0(2131751028, null);
                    if (tL_error7 != null) {
                        StringBuilder l = w50.l(M0, "\n");
                        l.append(tL_error7.text);
                        M0 = l.toString();
                    }
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(bodVar.getContext());
                    String M02 = qo6.M0(R.string.AppName, null);
                    df dfVar2 = alertDialog$Builder2.a;
                    dfVar2.V = M02;
                    dfVar2.X = M0;
                    w50.v(null, 2131747396, alertDialog$Builder2, null);
                    return;
                }
                return;
            case 14:
                TLObject tLObject8 = (TLObject) this.d;
                mrd mrdVar = (mrd) this.b;
                nrd nrdVar = (nrd) this.e;
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.c;
                ord.A--;
                if (tLObject8 instanceof TLRPC.TL_theme) {
                    TLRPC.TL_theme tL_theme2 = (TLRPC.TL_theme) tLObject8;
                    TLRPC.ThemeSettings themeSettings = tL_theme2.settings.size() > 0 ? tL_theme2.settings.get(0) : null;
                    if (mrdVar == null || themeSettings == null) {
                        TLRPC.Document document = tL_theme2.document;
                        if (document != null && document.id != tL_theme.document.id) {
                            if (mrdVar != null) {
                                mrdVar.r = tL_theme2;
                            } else {
                                nrdVar.J = tL_theme2;
                                nrdVar.K = false;
                                nrdVar.k0 = null;
                                nrdVar.l0 = null;
                                e38.f(nrdVar.I).a(nrdVar, e38.a2);
                                e38.f(nrdVar.I).a(nrdVar, e38.b2);
                                hk4 I = hk4.I(nrdVar.I);
                                TLRPC.TL_theme tL_theme3 = nrdVar.J;
                                I.a0(tL_theme3.document, tL_theme3, 1, 1);
                            }
                        }
                    } else {
                        if (nrd.a(mrdVar, themeSettings)) {
                            z = false;
                        } else {
                            nrd.g(mrdVar, themeSettings);
                            nrd nrdVar2 = ord.I;
                            if (nrdVar2 == nrdVar && nrdVar2.c0 == mrdVar.a) {
                                ord.s1(false, false);
                                ord.H(a.b, false);
                                nrd nrdVar3 = ord.I;
                                ord.K1(nrdVar3, ord.J == nrdVar3, -1, null);
                            }
                            z = true;
                        }
                        TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                        mrdVar.q = (wallPaper == null || (wallPaperSettings = wallPaper.settings) == null || !wallPaperSettings.motion) ? false : true;
                        z2 = z;
                    }
                    if (ord.A != 0) {
                        ord.B = (int) (System.currentTimeMillis() / 1000);
                        ord.x1(z2, false);
                        return;
                    }
                    return;
                }
                z2 = false;
                if (ord.A != 0) {
                }
                break;
            case 15:
                ((f91) this.b).a(ord.T0((File) this.d, (String) this.e, (String[]) this.c));
                return;
            case 16:
                a();
                return;
            case 17:
                a8e a8eVar = (a8e) this.b;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.c;
                TLObject tLObject9 = (TLObject) this.d;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.e;
                k7e k7eVar = a8eVar.x1;
                z7e z7eVar = a8eVar.G1;
                a8eVar.k1 = null;
                if (tL_error8 != null && "TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error8.text)) {
                    a8eVar.Q0();
                    return;
                }
                if (tLObject9 instanceof TLRPC.TL_messages_translateResult) {
                    TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) tLObject9;
                    if (!tL_messages_translateResult.result.isEmpty() && tL_messages_translateResult.result.get(0) != null && tL_messages_translateResult.result.get(0).text != null) {
                        a8eVar.N1 = false;
                        TLRPC.TL_textWithEntities I0 = a8e.I0(tL_textWithEntities, tL_messages_translateResult.result.get(0));
                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(I0.text);
                        vh7.b(valueOf, I0.entities, false, true, false, false, 0);
                        a8eVar.y1.setText(a8eVar.J0(valueOf));
                        z7eVar.D(k7eVar);
                        return;
                    }
                }
                if (a8eVar.N1) {
                    a8eVar.dismiss();
                    e38.e().k(e38.Y4, 1, qo6.M0(2131743395, null));
                    return;
                }
                ayb.v(null, 2131743395, new x51((FrameLayout) a8eVar.b, a8eVar.K0), null);
                v7e v7eVar = a8eVar.v1.e;
                String str5 = a8eVar.u1;
                a8eVar.t1 = str5;
                v7eVar.setText(a8e.G0(str5, null, null));
                z7eVar.D(k7eVar);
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

    public /* synthetic */ nbb(a38 a38Var, TLRPC.TL_error tL_error, TLObject tLObject, Object obj, byte b) {
        this.a = b;
        this.b = a38Var;
        this.c = tL_error;
        this.d = tLObject;
        this.e = obj;
    }

    public /* synthetic */ nbb(Context context, Runnable runnable, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 27;
        this.d = tLObject;
        this.c = tL_error;
        this.b = context;
        this.e = runnable;
    }

    public /* synthetic */ nbb(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = obj4;
    }

    public /* synthetic */ nbb(Object obj, Object obj2, TLObject tLObject, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.d = tLObject;
        this.c = obj3;
    }

    public /* synthetic */ nbb(TLObject tLObject, mrd mrdVar, nrd nrdVar, TLRPC.TL_theme tL_theme) {
        this.a = (byte) 14;
        this.d = tLObject;
        this.b = mrdVar;
        this.e = nrdVar;
        this.c = tL_theme;
    }
}
