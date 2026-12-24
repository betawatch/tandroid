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
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_messages_getAttachedStickers;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bbb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ bbb(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    private final void a() {
        int i;
        sic sicVar = (sic) this.b;
        TLObject tLObject = (TLObject) this.c;
        String str = (String) this.d;
        ef efVar = (ef) this.e;
        wic wicVar = sicVar.a;
        if (tLObject != null) {
            TLRPC.Updates updates = (TLRPC.Updates) tLObject;
            for (int i2 = 0; i2 < updates.updates.size(); i2++) {
                if (updates.updates.get(i2) instanceof TL_update.TL_updateMessageID) {
                    TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) updates.updates.get(i2);
                    TLRPC.TL_messageActionTopicCreate tL_messageActionTopicCreate = new TLRPC.TL_messageActionTopicCreate();
                    tL_messageActionTopicCreate.title = str;
                    TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                    tL_messageService.action = tL_messageActionTopicCreate;
                    tL_messageService.peer_id = wicVar.getMessagesController().B1(wicVar.a);
                    tL_messageService.dialog_id = wicVar.a;
                    tL_messageService.id = tL_updateMessageID.id;
                    tL_messageService.date = (int) (System.currentTimeMillis() / 1000);
                    ArrayList arrayList = new ArrayList();
                    i = ((e) wicVar).currentAccount;
                    arrayList.add(new fi7(i, tL_messageService, false, false));
                    TLRPC.Chat N0 = wicVar.getMessagesController().N0(Long.valueOf(-wicVar.a));
                    TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                    tL_forumTopic.id = tL_updateMessageID.id;
                    long j = wicVar.b;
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
                    tL_forumTopic.from_id = wicVar.getMessagesController().B1(wicVar.getUserConfig().n);
                    tL_forumTopic.notify_settings = new TLRPC.TL_peerNotifySettings();
                    tL_forumTopic.icon_color = wicVar.I;
                    yx1 yx1Var = wicVar.H;
                    if (yx1Var != null) {
                        yx1Var.nb();
                        yx1Var.rb();
                        yx1Var.Yb(arrayList, N0, tL_messageService.id, 1, 1, tL_forumTopic);
                        yx1Var.c = true;
                        yx1Var.U6();
                        yx1Var.Kd(true);
                        yx1Var.t1.n(true);
                        yx1Var.Qd();
                        yx1Var.k2.setCurrentTopic(yx1Var.c());
                        yx1Var.Nd(true);
                        yx1Var.bd(true);
                        yx1Var.J7(true);
                        yx1Var.N4(true, true);
                        yx1Var.gb();
                        wicVar.getMessagesController().m4.r(wicVar.a, tL_forumTopic, true);
                        wicVar.finishFragment();
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", -wicVar.a);
                        bundle.putInt("message_id", 1);
                        bundle.putInt("unread_count", 0);
                        bundle.putBoolean("historyPreloaded", false);
                        yx1 yx1Var2 = new yx1(bundle);
                        yx1Var2.Yb(arrayList, N0, tL_messageService.id, 1, 1, tL_forumTopic);
                        yx1Var2.c = true;
                        wicVar.getMessagesController().m4.r(wicVar.a, tL_forumTopic, true);
                        wicVar.presentFragment(yx1Var2);
                    }
                }
            }
        }
        efVar.dismiss();
    }

    private final void b() {
        voc vocVar = (voc) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.e;
        foc focVar = vocVar.x1;
        uoc uocVar = vocVar.G1;
        vocVar.k1 = null;
        if (tL_error != null && "TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error.text)) {
            vocVar.Q0();
            return;
        }
        if (tLObject instanceof TLRPC.TL_messages_translateResult) {
            TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) tLObject;
            if (!tL_messages_translateResult.result.isEmpty() && tL_messages_translateResult.result.get(0) != null && tL_messages_translateResult.result.get(0).text != null) {
                vocVar.N1 = false;
                TLRPC.TL_textWithEntities I0 = voc.I0(tL_textWithEntities, tL_messages_translateResult.result.get(0));
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(I0.text);
                fi7.b(valueOf, I0.entities, false, true, false, false, 0);
                vocVar.y1.setText(vocVar.J0(valueOf));
                uocVar.D(focVar);
                return;
            }
        }
        if (vocVar.N1) {
            vocVar.dismiss();
            j38.e().k(j38.Y4, 1, xo6.M0(2131743392, null));
            return;
        }
        xyb.v(null, 2131743392, new d61((FrameLayout) vocVar.b, vocVar.K0), null);
        qoc qocVar = vocVar.v1.e;
        String str = vocVar.u1;
        vocVar.t1 = str;
        qocVar.setText(voc.G0(str, null, null));
        uocVar.D(focVar);
    }

    private final void c() {
        usc uscVar = (usc) this.b;
        TLObject tLObject = (TLObject) this.c;
        String str = (String) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            uscVar.k0(new y9c((Object) uscVar, (Object) str, (byte) 22));
            return;
        }
        if (tL_error == null || tL_error.text.startsWith("CODE_INVALID")) {
            uscVar.G0();
        } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
            uscVar.O0(xo6.M0(2131743377, null), tL_error.text);
        } else {
            int intValue = Utilities.z(tL_error.text).intValue();
            uscVar.O0(xo6.M0(2131743377, null), xo6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? xo6.G(intValue, "Seconds", new Object[0]) : xo6.G(intValue / 60, "Minutes", new Object[0])));
        }
    }

    private final void d() {
        auc aucVar = (auc) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        int i = aucVar.a;
        pq7.v1(i).o4(arrayList, true);
        ArrayList arrayList3 = aucVar.b;
        boolean isEmpty = arrayList3.isEmpty();
        int i2 = 0;
        while (i2 < arrayList3.size()) {
            ztc ztcVar = (ztc) arrayList3.get(i2);
            if (ztcVar == null || ztcVar.a() <= 0 || hashSet.contains(Long.valueOf(ztcVar.b))) {
                arrayList3.remove(i2);
                i2--;
            }
            i2++;
        }
        arrayList3.addAll(arrayList2);
        boolean isEmpty2 = arrayList3.isEmpty();
        aucVar.c = true;
        aucVar.d = false;
        if (isEmpty != isEmpty2) {
            j38.f(i).k(j38.g3, new Object[0]);
        }
        aucVar.e();
        if (aucVar.e) {
            aucVar.e = false;
            aucVar.d();
        }
    }

    private final void e() {
        String e;
        BufferedWriter bufferedWriter;
        am4 am4Var = (am4) this.b;
        String str = (String) this.c;
        Map map = (Map) this.d;
        List list = (List) this.e;
        mt7 mt7Var = (mt7) am4Var.b;
        AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) am4Var.h;
        if (((String) atomicMarkableReference.getReference()) != null) {
            mt7Var.i(str, (String) atomicMarkableReference.getReference());
        }
        if (!map.isEmpty()) {
            mt7Var.h(str, map, false);
        }
        if (list.isEmpty()) {
            return;
        }
        File b = mt7Var.a.b(str, "rollouts-state");
        if (list.isEmpty()) {
            mt7.g(b, "Rollout state is empty for session: " + str);
            return;
        }
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                e = mt7.e(list);
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(b), mt7.b));
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e2) {
            e = e2;
        }
        try {
            bufferedWriter.write(e);
            bufferedWriter.flush();
            bs2.b(bufferedWriter, "Failed to close rollouts state file.");
        } catch (Exception e3) {
            e = e3;
            bufferedWriter2 = bufferedWriter;
            Log.w("FirebaseCrashlytics", "Error serializing rollouts state.", e);
            mt7.f(b);
            bs2.b(bufferedWriter2, "Failed to close rollouts state file.");
        } catch (Throwable th2) {
            th = th2;
            bufferedWriter2 = bufferedWriter;
            bs2.b(bufferedWriter2, "Failed to close rollouts state file.");
            throw th;
        }
    }

    private final void f() {
        e R;
        twc twcVar = (twc) this.b;
        String str = (String) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        TLObject tLObject = (TLObject) this.e;
        int i = twcVar.a;
        ArrayList arrayList = (ArrayList) twcVar.c.remove(str);
        if (arrayList != null) {
            int i2 = 0;
            if (tL_error == null) {
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                pq7.v1(i).o4(tL_contacts_resolvedPeer.users, false);
                pq7.v1(i).h4(tL_contacts_resolvedPeer.chats, false);
                et7.a0(i).q1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
                long F1 = fi7.F1(tL_contacts_resolvedPeer.peer);
                twcVar.b.put(str, new swc(F1));
                while (i2 < arrayList.size()) {
                    ((kyc) arrayList.get(i2)).a(Long.valueOf(F1));
                    i2++;
                }
                return;
            }
            String str2 = tL_error.text;
            if (str2 != null && "STARREF_EXPIRED".equals(str2)) {
                while (i2 < arrayList.size()) {
                    ((kyc) arrayList.get(i2)).a(Long.MAX_VALUE);
                    i2++;
                }
                return;
            }
            while (i2 < arrayList.size()) {
                ((kyc) arrayList.get(i2)).a(null);
                i2++;
            }
            String str3 = tL_error.text;
            if (str3 == null || !str3.contains("FLOOD_WAIT") || (R = LaunchActivity.R()) == null) {
                return;
            }
            xyb.v(null, 2131750605, d61.b0(R), null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v23, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v32 */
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
        s17 s17Var;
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
                meb mebVar = (meb) this.b;
                boolean[] zArr = (boolean[]) this.c;
                TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) this.d;
                b81[] b81VarArr = (b81[]) this.e;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                TL_stars.StarGift q1 = mebVar.q1();
                m55.c(mebVar.a).j(q1.gift_id, new dx0(mebVar, q1, starGiftAttribute, b81VarArr, zArr, (byte) 8));
                return;
            case 1:
                meb mebVar2 = (meb) this.b;
                TLObject tLObject = (TLObject) this.c;
                sta staVar = (sta) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                if (!(tLObject instanceof TLRPC.TL_messages_chatFull)) {
                    w51 Z = mebVar2.j().Z(tL_error);
                    Z.u = true;
                    Z.j();
                    return;
                }
                TLRPC.TL_messages_chatFull tL_messages_chatFull = (TLRPC.TL_messages_chatFull) tLObject;
                pq7.v1(mebVar2.a).o4(tL_messages_chatFull.users, false);
                pq7.v1(mebVar2.a).h4(tL_messages_chatFull.chats, false);
                pq7.v1(mebVar2.a).g4(tL_messages_chatFull.full_chat);
                if (tL_messages_chatFull.full_chat.stargifts_available) {
                    staVar.run();
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, mebVar2.K0, mebVar2.getContext());
                alertDialog$Builder.a.V = xo6.M0(2131750141, null);
                alertDialog$Builder.a.X = xo6.M0(2131750142, null);
                y50.v(null, 2131747393, alertDialog$Builder, null);
                return;
            case 2:
                meb mebVar3 = (meb) this.b;
                fi7 fi7Var = (fi7) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.e;
                mebVar3.p3 = true;
                mebVar3.l2(fi7Var, null);
                mebVar3.D2(0, true, null);
                ps4 ps4Var = mebVar3.U1;
                if (ps4Var != null) {
                    ps4Var.c(true);
                }
                ygb.v(mebVar3.a, false).L();
                pgb D = ygb.v(mebVar3.a, false).D(hwc.h(mebVar3.a).e(), false);
                if (D != null) {
                    D.m(arrayList2, starGift);
                    return;
                }
                return;
            case 3:
                meb mebVar4 = (meb) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) this.e;
                if (tL_error2 != null || !(tLObject2 instanceof TLRPC.Updates)) {
                    mebVar4.j().g0(tL_error2, false);
                    return;
                }
                mebVar4.o2 = true;
                mebVar4.w3 = null;
                mebVar4.Z0(inputSavedStarGift, (TLRPC.Updates) tLObject2, new tab(mebVar4, (byte) 12));
                Utilities.d.b(new abb(mebVar4, tLObject2, b2));
                return;
            case 4:
                ldb ldbVar = (ldb) this.b;
                TL_stars.StarGift starGift2 = (TL_stars.StarGift) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                Runnable runnable = (Runnable) this.e;
                kp kpVar = ldbVar.L;
                ldbVar.m0 = false;
                if (starGift2 != null) {
                    cn.g3(runnable);
                    return;
                }
                yj9 yj9Var = ldbVar.q0;
                if (yj9Var != null) {
                    yj9Var.d();
                    cn.h3(new ccb((byte) 2), 750L);
                }
                ldbVar.U.animate().alpha(0.0f).start();
                ldbVar.W.animate().alpha(1.0f).start();
                ldbVar.K.animate().alpha(1.0f).start();
                ldbVar.V.animate().alpha(0.0f).start();
                ldbVar.T.animate().alpha(1.0f).start();
                ldbVar.Q.setText(cn.W2(xo6.G(arrayList3.size(), "GiftCraftFailedText", new Object[0])));
                kpVar.setText(xo6.M0(2131749662, null));
                kpVar.setTranslationY(cn.M(6.0f));
                ldbVar.M.setAlpha(0.0f);
                if (ldbVar.S != null) {
                    int i6 = 0;
                    while (true) {
                        w85[] w85VarArr = ldbVar.S;
                        if (i6 < w85VarArr.length) {
                            cn.F2(w85VarArr[i6]);
                            i6++;
                        } else {
                            ldbVar.S = null;
                        }
                    }
                }
                ldbVar.S = new w85[arrayList3.size()];
                int i7 = 0;
                while (i7 < arrayList3.size()) {
                    TL_stars.StarGift starGift3 = (TL_stars.StarGift) arrayList3.get(i7);
                    w85 w85Var = new w85(ldbVar.d0, ldbVar.a, ldbVar.getContext());
                    w85Var.h(starGift3, false, false, false, false, true);
                    w85Var.y.setVisibility(8);
                    w85Var.setRibbonColor(-3065286);
                    yg0 yg0Var = w85Var.H;
                    FrameLayout.LayoutParams e = mgf.e(42, 42, 17);
                    w85Var.I = e;
                    yg0Var.setLayoutParams(e);
                    int i8 = i7 + 1;
                    boolean z3 = i8 >= arrayList3.size();
                    LinearLayout linearLayout = ldbVar.R;
                    ldbVar.S[i7] = w85Var;
                    linearLayout.addView(w85Var, mgf.q(74, 74, 0.0f, 51, 0, 0, z3 ? 0 : 6, 0));
                    i7 = i8;
                }
                return;
            case 5:
                xkb xkbVar = (xkb) this.b;
                un1 un1Var = (un1) this.c;
                String str = (String) this.d;
                lz lzVar = (lz) this.e;
                llb llbVar = xkbVar.x;
                if (un1Var != null) {
                    llbVar.Y.p(str, un1Var);
                    if (!lzVar.b && (i = lzVar.a) >= 0) {
                        View m = llbVar.X.m(i);
                        if (m instanceof xkb) {
                            xkbVar.r.e = un1Var;
                            xkb xkbVar2 = (xkb) m;
                            xkbVar2.b.x0.d(false, false);
                            xkbVar2.g(false);
                        }
                    }
                }
                llbVar.j0();
                return;
            case 6:
                ykb ykbVar = (ykb) this.b;
                un1 un1Var2 = (un1) this.c;
                String str2 = (String) this.d;
                cyc cycVar = (cyc) this.e;
                ykbVar.k = false;
                ykbVar.d = un1Var2;
                ykbVar.g = str2;
                wkb wkbVar = (wkb) cycVar.run();
                if (wkbVar != null) {
                    wkbVar.e(ykbVar, true);
                    return;
                }
                return;
            case 7:
                bnb bnbVar = (bnb) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                zmb zmbVar = (zmb) this.d;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.e;
                if (!(tLObject3 instanceof TLRPC.TL_messageMediaDocument)) {
                    bnbVar.i();
                    bnbVar.n(tL_error3);
                    return;
                } else {
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) tLObject3;
                    zmbVar.e = x57.d0(tL_messageMediaDocument.document, zmbVar.c);
                    zmbVar.f = tL_messageMediaDocument;
                    bnbVar.b();
                    return;
                }
            case 8:
                bnb bnbVar2 = (bnb) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                br8 br8Var = (br8) this.d;
                ymb ymbVar = (ymb) this.e;
                bnbVar2.K = true;
                bnbVar2.L = (ymb[]) arrayList4.toArray(new ymb[0]);
                br8Var.a(ymbVar);
                return;
            case 9:
                iob iobVar = (iob) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                x57 x57Var = (x57) this.e;
                iobVar.Y1 = 0;
                if (tL_error4 != null) {
                    iobVar.dismiss();
                    e eVar = iobVar.E1;
                    if (eVar != null) {
                        xyb.v(null, 2131754378, d61.b0(eVar), null);
                        return;
                    }
                    return;
                }
                jt8 jt8Var = new jt8(iobVar, (byte) 3);
                jt8Var.addTarget(iobVar.b);
                TransitionManager.beginDelayedTransition(iobVar.c, jt8Var);
                iobVar.q1.setVisibility(0);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject4;
                iobVar.L1 = tL_messages_stickerSet;
                x57Var.N1(tL_messages_stickerSet, false);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = iobVar.L1;
                if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.documents.isEmpty()) {
                    iobVar.dismiss();
                    return;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = iobVar.L1;
                iobVar.a2 = (tL_messages_stickerSet3 == null || (stickerSet = tL_messages_stickerSet3.set) == null || stickerSet.masks) ? false : true;
                iobVar.z0();
                x57Var.t1(iobVar.L1);
                iobVar.R0();
                iobVar.P0();
                iobVar.O0();
                iobVar.m1.f();
                return;
            case 10:
                cs8 cs8Var = (cs8) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                TLMethod_messages_getAttachedStickers tLMethod_messages_getAttachedStickers = (TLMethod_messages_getAttachedStickers) this.e;
                cs8Var.Y1 = 0;
                if (tL_error5 != null || !(tLObject5 instanceof Vector)) {
                    el.c0(cs8Var.a, tL_error5, cs8Var.E1, tLMethod_messages_getAttachedStickers, new Object[0]);
                    cs8Var.dismiss();
                    return;
                }
                Vector vector = (Vector) tLObject5;
                if (vector.objects.isEmpty()) {
                    cs8Var.dismiss();
                    return;
                }
                if (vector.objects.size() == 1) {
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) vector.objects.get(0);
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                    cs8Var.O1 = tL_inputStickerSetID;
                    TLRPC.StickerSet stickerSet2 = stickerSetCovered.set;
                    tL_inputStickerSetID.id = stickerSet2.id;
                    tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                    cs8Var.H0();
                    return;
                }
                ArrayList arrayList5 = new ArrayList();
                cs8Var.P1 = arrayList5;
                arrayList5.addAll(vector.objects);
                cs8Var.l1.setLayoutParams(mgf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
                cs8Var.p1.setVisibility(8);
                cs8Var.C1[0].setVisibility(8);
                cs8Var.m1.f();
                return;
            case 11:
                ipb ipbVar = (ipb) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                kyc kycVar = (kyc) this.d;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.e;
                ipbVar.i = false;
                if (tLObject6 instanceof TL_stories.TL_storyAlbum) {
                    npb a = npb.a((TL_stories.TL_storyAlbum) tLObject6);
                    ipbVar.h.add(a);
                    ipbVar.g(true);
                    kycVar.a(a);
                    return;
                }
                if (tL_error6 == null || (T = LaunchActivity.T()) == null) {
                    c = 0;
                } else {
                    c = 0;
                    d61.b0(T).g0(tL_error6, false);
                }
                j38 f3 = j38.f(ipbVar.a);
                Object[] objArr = new Object[2];
                objArr[c] = Long.valueOf(ipbVar.b);
                objArr[1] = ipbVar;
                f3.k(j38.p3, objArr);
                return;
            case 12:
                int i9 = 5;
                int i10 = 4;
                int i11 = 3;
                int i12 = 2;
                mpb mpbVar = (mpb) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                et7 et7Var = (et7) this.d;
                ArrayList arrayList7 = (ArrayList) this.e;
                int i13 = mpbVar.f;
                StringBuilder sb = new StringBuilder("StoriesList ");
                byte b3 = mpbVar.e;
                sb.append((int) b3);
                sb.append("{");
                long j7 = mpbVar.d;
                sb.append(j7);
                sb.append("} saveCache {");
                sb.append(upb.k0(arrayList6));
                dg9.s("}", sb);
                try {
                    SQLiteDatabase sQLiteDatabase = et7Var.b;
                    SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("REPLACE INTO profile_stories VALUES(?, ?, ?, ?, ?, ?)");
                    try {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("DELETE FROM profile_stories_albums_links WHERE dialog_id = " + j7 + " AND album_id = " + i13).stepThis().dispose();
                        SQLitePreparedStatement executeFast2 = sQLiteDatabase.executeFast("REPLACE INTO profile_stories_albums_links VALUES(?, ?, ?, ?)");
                        int i14 = 0;
                        while (i14 < arrayList6.size()) {
                            try {
                                TL_stories.StoryItem storyItem = ((fi7) arrayList6.get(i14)).l;
                                if (storyItem == null) {
                                    i2 = i9;
                                    i3 = i10;
                                } else {
                                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(storyItem.getObjectSize());
                                    storyItem.serializeToStream(nativeByteBuffer);
                                    executeFast.requery();
                                    executeFast.bindLong(i5, j7);
                                    int i15 = i5;
                                    executeFast.bindInteger(i12, storyItem.id);
                                    executeFast.bindByteBuffer(i11, nativeByteBuffer);
                                    executeFast.bindInteger(i10, b3);
                                    i2 = i9;
                                    executeFast.bindInteger(i2, mpbVar.m.contains(Integer.valueOf(storyItem.id)) ? 1 : 0);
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
                                i10 = i3;
                                i9 = i2;
                                i5 = 1;
                                i11 = 3;
                                i12 = 2;
                            } catch (Throwable th) {
                                th = th;
                                sQLitePreparedStatement = executeFast2;
                                b = 1;
                                sQLitePreparedStatement2 = executeFast;
                                try {
                                    et7Var.p(th, b);
                                    cn.g3(new jpb(mpbVar, b));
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
                cn.g3(new jpb(mpbVar, b));
                return;
            case 13:
                bsb bsbVar = (bsb) this.b;
                String str3 = (String) this.c;
                int[][] iArr = (int[][]) this.d;
                kyc kycVar2 = (kyc) this.e;
                bsbVar.getClass();
                n0d n0dVar = new n0d();
                n0dVar.K = true;
                n0dVar.a0 = bsbVar.c1;
                n0dVar.h = bsbVar.k0;
                n0dVar.i = bsbVar.l0;
                n0dVar.k = bsbVar.i0;
                n0dVar.l = bsbVar.j0;
                File file = bsbVar.P0;
                n0dVar.C = file == null ? null : file.getPath();
                File file2 = bsbVar.W0;
                n0dVar.E = file2 == null ? null : file2.getPath();
                File file3 = bsbVar.X0;
                n0dVar.F = file3 == null ? null : file3.getPath();
                File file4 = bsbVar.Y0;
                n0dVar.G = file4 == null ? null : file4.getPath();
                int q = MediaController.q(n0dVar.k, n0dVar.l, n0dVar.m, true);
                float f4 = 8.0f;
                if (!bsbVar.K || str3 == null || bsbVar.v()) {
                    File file5 = bsbVar.Z0;
                    if (file5 != null) {
                        n0dVar.o = file5.getAbsolutePath();
                    } else {
                        n0dVar.o = str3;
                    }
                    n0dVar.J = true;
                    n0dVar.M = bsbVar.S;
                    if (bsbVar.v()) {
                        boolean z4 = false;
                        for (int i16 = 0; i16 < bsbVar.T.size(); i16++) {
                            bsb bsbVar2 = (bsb) bsbVar.T.get(i16);
                            if (bsbVar2.K) {
                                bsbVar2.k0 = Math.max(bsbVar2.k0, iArr[i16][1]);
                                bsbVar2.l0 = Math.max(bsbVar2.l0, iArr[i16][2]);
                                bsbVar2.h0 = Math.max(bsbVar2.h0, iArr[i16][4]);
                                z4 = true;
                            }
                        }
                        ArrayList a2 = m0d.a(bsbVar);
                        n0dVar.N = a2;
                        if (z4) {
                            int size = a2.size();
                            m0d m0dVar = null;
                            int i17 = 0;
                            long j8 = 0;
                            while (i17 < size) {
                                Object obj = a2.get(i17);
                                i17++;
                                m0d m0dVar2 = (m0d) obj;
                                if (m0dVar2.b) {
                                    f2 = f4;
                                    j2 = j8;
                                    long j9 = m0dVar2.o;
                                    if (j9 > j2) {
                                        j8 = j9;
                                        m0dVar = m0dVar2;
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
                            if (m0dVar != null) {
                                float f5 = m0dVar.o;
                                float f6 = m0dVar.k;
                                float f7 = m0dVar.j;
                                long j10 = (long) ((f6 - f7) * f5);
                                bsbVar.h0 = j10;
                                n0dVar.w = j10;
                                n0dVar.r = j10;
                                j = -(m0dVar.f + ((long) (f7 * f5)));
                                m0dVar.f = j;
                                ArrayList arrayList8 = n0dVar.N;
                                int size2 = arrayList8.size();
                                int i18 = 0;
                                while (i18 < size2) {
                                    Object obj2 = arrayList8.get(i18);
                                    i18++;
                                    m0d m0dVar3 = (m0d) obj2;
                                    if (!m0dVar3.b || m0dVar3 == m0dVar) {
                                        i4 = size2;
                                    } else {
                                        i4 = size2;
                                        m0dVar3.f += j;
                                    }
                                    size2 = i4;
                                }
                                n0dVar.a = -1L;
                                n0dVar.b = -1L;
                                n0dVar.u = true;
                                n0dVar.j = -1;
                                n0dVar.v = 1.0f;
                                n0dVar.m = -1;
                                n0dVar.n = 30;
                                n0dVar.q = (long) (((bsbVar.h0 / 1000.0f) * q) / f);
                                n0dVar.B = null;
                            }
                        } else {
                            long j11 = bsbVar.S0;
                            bsbVar.h0 = j11;
                            n0dVar.w = j11;
                            n0dVar.r = j11;
                            f = 8.0f;
                        }
                    } else {
                        f = 8.0f;
                        if (bsbVar.o0 != null) {
                            long j12 = (long) ((bsbVar.t0 - bsbVar.s0) * bsbVar.q0);
                            bsbVar.h0 = j12;
                            n0dVar.w = j12;
                            n0dVar.r = j12;
                        } else if (bsbVar.y != null) {
                            long j13 = (long) ((bsbVar.F - bsbVar.E) * bsbVar.C);
                            bsbVar.h0 = j13;
                            n0dVar.w = j13;
                            n0dVar.r = j13;
                        } else {
                            long j14 = bsbVar.S0;
                            bsbVar.h0 = j14;
                            n0dVar.w = j14;
                            n0dVar.r = j14;
                        }
                    }
                    j = 0;
                    n0dVar.a = -1L;
                    n0dVar.b = -1L;
                    n0dVar.u = true;
                    n0dVar.j = -1;
                    n0dVar.v = 1.0f;
                    n0dVar.m = -1;
                    n0dVar.n = 30;
                    n0dVar.q = (long) (((bsbVar.h0 / 1000.0f) * q) / f);
                    n0dVar.B = null;
                } else {
                    n0dVar.o = str3;
                    n0dVar.J = false;
                    n0dVar.n = Math.min(59, iArr[0][7]);
                    int B = MediaController.B(str3);
                    if (B == -1) {
                        B = iArr[0][3];
                    }
                    n0dVar.j = B;
                    if (B >= 1000000 || (arrayList = bsbVar.T0) == null || arrayList.isEmpty()) {
                        int i19 = n0dVar.j;
                        if (i19 < 500000) {
                            n0dVar.m = 2500000;
                            n0dVar.j = -1;
                        } else {
                            n0dVar.m = Utilities.j(i19, 3000000, 500000);
                        }
                    } else {
                        n0dVar.m = 2000000;
                        n0dVar.j = -1;
                    }
                    StringBuilder sb2 = new StringBuilder("story bitrate, original = ");
                    sb2.append(n0dVar.j);
                    sb2.append(" => ");
                    y50.q(n0dVar.m, sb2);
                    int i20 = iArr[0][4];
                    long j15 = i20;
                    bsbVar.h0 = j15;
                    n0dVar.w = j15 * 1000;
                    float f8 = j15;
                    long j16 = ((long) (bsbVar.Z * f8)) * 1000;
                    n0dVar.a = j16;
                    long j17 = ((long) (bsbVar.a0 * f8)) * 1000;
                    n0dVar.b = j17;
                    n0dVar.r = j17 - j16;
                    n0dVar.v = bsbVar.P;
                    n0dVar.u = bsbVar.Y;
                    n0dVar.q = (long) yz6.b(i20 / 1000.0f, q, 8.0f, r2[5]);
                    n0dVar.q = Math.max(bsbVar.L.length(), n0dVar.q);
                    n0dVar.B = bsbVar.a1;
                    File file6 = bsbVar.Q0;
                    n0dVar.D = file6 == null ? null : file6.getPath();
                    j = 0;
                }
                n0dVar.S = bsbVar.a;
                n0dVar.U = bsbVar.z0;
                n0dVar.T = bsbVar.y0;
                n0dVar.c = -1L;
                s17 s17Var2 = bsbVar.m0;
                if (s17Var2 != null) {
                    s17Var = s17Var2.clone();
                    n0dVar.I = s17Var;
                } else {
                    s17Var = new s17();
                    n0dVar.I = s17Var;
                }
                s17Var.B = new Matrix();
                n0dVar.I.B.set(bsbVar.n0);
                n0dVar.H = bsbVar.T0;
                n0dVar.Q = Integer.valueOf(bsbVar.A0);
                n0dVar.R = Integer.valueOf(bsbVar.B0);
                n0dVar.V = true;
                n0dVar.L = bsbVar.d1;
                n0dVar.b0.clear();
                if (bsbVar.v() && !bsbVar.Y) {
                    ArrayList arrayList9 = n0dVar.N;
                    int size3 = arrayList9.size();
                    int i21 = 0;
                    while (i21 < size3) {
                        Object obj3 = arrayList9.get(i21);
                        i21++;
                        m0d m0dVar4 = (m0d) obj3;
                        if (m0dVar4.b && m0dVar4.e > 0.0f && !m0dVar4.c) {
                            MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo = new MediaCodecVideoConvertor.MixedSoundInfo(m0dVar4.d);
                            mixedSoundInfo.volume = m0dVar4.e;
                            float f9 = m0dVar4.j;
                            float f10 = m0dVar4.o;
                            mixedSoundInfo.audioOffset = ((long) (f9 * f10)) * 1000;
                            mixedSoundInfo.startTime = m0dVar4.f * 1000;
                            mixedSoundInfo.duration = ((long) ((m0dVar4.k - f9) * f10)) * 1000;
                            n0dVar.b0.add(mixedSoundInfo);
                        }
                    }
                }
                File file7 = bsbVar.o0;
                if (file7 != null) {
                    MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo2 = new MediaCodecVideoConvertor.MixedSoundInfo(file7.getAbsolutePath());
                    mixedSoundInfo2.volume = bsbVar.u0;
                    float f11 = bsbVar.s0;
                    float f12 = bsbVar.q0;
                    long j18 = ((long) (f11 * f12)) * 1000;
                    mixedSoundInfo2.audioOffset = j18;
                    if (bsbVar.K) {
                        long j19 = ((long) (bsbVar.r0 - (bsbVar.Z * bsbVar.h0))) * 1000;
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
                    mixedSoundInfo2.duration = ((long) ((bsbVar.t0 - f11) * f12)) * 1000;
                    n0dVar.b0.add(mixedSoundInfo2);
                }
                String str4 = bsbVar.y;
                if (str4 != null) {
                    MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo3 = new MediaCodecVideoConvertor.MixedSoundInfo(str4);
                    mixedSoundInfo3.volume = bsbVar.G;
                    float f13 = bsbVar.E;
                    float f14 = bsbVar.C;
                    long j21 = ((long) (f13 * f14)) * 1000;
                    mixedSoundInfo3.audioOffset = j21;
                    if (bsbVar.K) {
                        long j22 = ((long) (bsbVar.D - (bsbVar.Z * bsbVar.h0))) * 1000;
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
                    mixedSoundInfo3.duration = ((long) ((bsbVar.F - f13) * f14)) * 1000;
                    n0dVar.b0.add(mixedSoundInfo3);
                }
                kycVar2.a(n0dVar);
                return;
            case 14:
                w4c w4cVar = (w4c) this.b;
                ef efVar = (ef) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.e;
                try {
                    efVar.dismiss();
                } catch (Exception e2) {
                    tk4.g(e2, true);
                }
                if (tLObject7 instanceof TLRPC.TL_boolTrue) {
                    pq7.v1(w4cVar.e).O3(0);
                    return;
                }
                if (tL_error7 == null || tL_error7.code != -1000) {
                    String M0 = xo6.M0(2131751028, null);
                    if (tL_error7 != null) {
                        StringBuilder l = y50.l(M0, "\n");
                        l.append(tL_error7.text);
                        M0 = l.toString();
                    }
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(w4cVar.getContext());
                    String M02 = xo6.M0(R.string.AppName, null);
                    ef efVar2 = alertDialog$Builder2.a;
                    efVar2.V = M02;
                    efVar2.X = M0;
                    y50.v(null, 2131747393, alertDialog$Builder2, null);
                    return;
                }
                return;
            case 15:
                TLObject tLObject8 = (TLObject) this.b;
                j8c j8cVar = (j8c) this.c;
                k8c k8cVar = (k8c) this.d;
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.e;
                l8c.A--;
                if (tLObject8 instanceof TLRPC.TL_theme) {
                    TLRPC.TL_theme tL_theme2 = (TLRPC.TL_theme) tLObject8;
                    TLRPC.ThemeSettings themeSettings = tL_theme2.settings.size() > 0 ? tL_theme2.settings.get(0) : null;
                    if (j8cVar == null || themeSettings == null) {
                        TLRPC.Document document = tL_theme2.document;
                        if (document != null && document.id != tL_theme.document.id) {
                            if (j8cVar != null) {
                                j8cVar.r = tL_theme2;
                            } else {
                                k8cVar.J = tL_theme2;
                                k8cVar.K = false;
                                k8cVar.k0 = null;
                                k8cVar.l0 = null;
                                j38.f(k8cVar.I).a(k8cVar, j38.a2);
                                j38.f(k8cVar.I).a(k8cVar, j38.b2);
                                ok4 I = ok4.I(k8cVar.I);
                                TLRPC.TL_theme tL_theme3 = k8cVar.J;
                                I.a0(tL_theme3.document, tL_theme3, 1, 1);
                            }
                        }
                    } else {
                        if (k8c.a(j8cVar, themeSettings)) {
                            z = false;
                        } else {
                            k8c.g(j8cVar, themeSettings);
                            k8c k8cVar2 = l8c.I;
                            if (k8cVar2 == k8cVar && k8cVar2.c0 == j8cVar.a) {
                                l8c.s1(false, false);
                                l8c.H(a.b, false);
                                k8c k8cVar3 = l8c.I;
                                l8c.K1(k8cVar3, l8c.J == k8cVar3, -1, null);
                            }
                            z = true;
                        }
                        TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                        j8cVar.q = (wallPaper == null || (wallPaperSettings = wallPaper.settings) == null || !wallPaperSettings.motion) ? false : true;
                        z2 = z;
                    }
                    if (l8c.A != 0) {
                        l8c.B = (int) (System.currentTimeMillis() / 1000);
                        l8c.x1(z2, false);
                        return;
                    }
                    return;
                }
                z2 = false;
                if (l8c.A != 0) {
                }
                break;
            case 16:
                ((l91) this.b).a(l8c.T0((File) this.c, (String) this.d, (String[]) this.e));
                return;
            case 17:
                a();
                return;
            case 18:
                b();
                return;
            case 19:
                hqc hqcVar = (hqc) this.b;
                fi7 fi7Var2 = (fi7) this.c;
                w41 w41Var = (w41) this.d;
                st2 st2Var = (st2) this.e;
                fi7Var2.k.originalLanguage = "und";
                hqcVar.getMessagesStorage().c2(w41Var.a, fi7Var2.k);
                hqcVar.P.remove(w41Var);
                st2Var.a("und");
                return;
            case 20:
                hqc hqcVar2 = (hqc) this.b;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.c;
                String str5 = (String) this.d;
                fqc fqcVar = (fqc) this.e;
                storyItem2.detectedLng = str5;
                hqcVar2.getMessagesController().R1().k.h(storyItem2.dialogId, storyItem2);
                hqcVar2.N.remove(fqcVar);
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
                ((VideoAds) this.b).lambda$show$14((Context) this.c, (TLRPC.TL_sponsoredMessage) this.d, (g76) this.e);
                return;
            case 27:
                VoIPPreNotificationService.lambda$acknowledge$2((TLObject) this.b, (TLRPC.TL_error) this.c, (Context) this.d, (Runnable) this.e);
                return;
            case 28:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$34((TLObject) this.c, (k5) this.d, (TLRPC.TL_error) this.e);
                return;
            default:
                ((VoIPService) this.b).lambda$startOutgoingCall$9((TLRPC.TL_error) this.c, (TLObject) this.d, (byte[]) this.e);
                return;
        }
    }
}
