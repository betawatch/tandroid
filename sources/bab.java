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
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_messages_getAttachedStickers;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class bab implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ bab(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    private final void a() {
        int i;
        ihc ihcVar = (ihc) this.b;
        TLObject tLObject = (TLObject) this.c;
        String str = (String) this.d;
        ef efVar = (ef) this.e;
        mhc mhcVar = ihcVar.a;
        if (tLObject != null) {
            TLRPC.Updates updates = (TLRPC.Updates) tLObject;
            for (int i2 = 0; i2 < updates.updates.size(); i2++) {
                if (updates.updates.get(i2) instanceof TL_update.TL_updateMessageID) {
                    TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) updates.updates.get(i2);
                    TLRPC.TL_messageActionTopicCreate tL_messageActionTopicCreate = new TLRPC.TL_messageActionTopicCreate();
                    tL_messageActionTopicCreate.title = str;
                    TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                    tL_messageService.action = tL_messageActionTopicCreate;
                    tL_messageService.peer_id = mhcVar.getMessagesController().C1(mhcVar.a);
                    tL_messageService.dialog_id = mhcVar.a;
                    tL_messageService.id = tL_updateMessageID.id;
                    tL_messageService.date = (int) (System.currentTimeMillis() / 1000);
                    ArrayList arrayList = new ArrayList();
                    i = ((e) mhcVar).currentAccount;
                    arrayList.add(new qh7(i, tL_messageService, false, false));
                    TLRPC.Chat O0 = mhcVar.getMessagesController().O0(Long.valueOf(-mhcVar.a));
                    TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                    tL_forumTopic.id = tL_updateMessageID.id;
                    long j = mhcVar.b;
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
                    tL_forumTopic.from_id = mhcVar.getMessagesController().C1(mhcVar.getUserConfig().n);
                    tL_forumTopic.notify_settings = new TLRPC.TL_peerNotifySettings();
                    tL_forumTopic.icon_color = mhcVar.I;
                    wx1 wx1Var = mhcVar.H;
                    if (wx1Var != null) {
                        wx1Var.ob();
                        wx1Var.sb();
                        wx1Var.Zb(arrayList, O0, tL_messageService.id, 1, 1, tL_forumTopic);
                        wx1Var.c = true;
                        wx1Var.U6();
                        wx1Var.Ld(true);
                        wx1Var.t1.n(true);
                        wx1Var.Rd();
                        wx1Var.k2.setCurrentTopic(wx1Var.c());
                        wx1Var.Od(true);
                        wx1Var.cd(true);
                        wx1Var.J7(true);
                        wx1Var.N4(true, true);
                        wx1Var.hb();
                        mhcVar.getMessagesController().m4.r(mhcVar.a, tL_forumTopic, true);
                        mhcVar.finishFragment();
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", -mhcVar.a);
                        bundle.putInt("message_id", 1);
                        bundle.putInt("unread_count", 0);
                        bundle.putBoolean("historyPreloaded", false);
                        wx1 wx1Var2 = new wx1(bundle);
                        wx1Var2.Zb(arrayList, O0, tL_messageService.id, 1, 1, tL_forumTopic);
                        wx1Var2.c = true;
                        mhcVar.getMessagesController().m4.r(mhcVar.a, tL_forumTopic, true);
                        mhcVar.presentFragment(wx1Var2);
                    }
                }
            }
        }
        efVar.dismiss();
    }

    private final void b() {
        onc oncVar = (onc) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.e;
        ymc ymcVar = oncVar.x1;
        nnc nncVar = oncVar.G1;
        oncVar.k1 = null;
        if (tL_error != null && "TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error.text)) {
            oncVar.Q0();
            return;
        }
        if (tLObject instanceof TLRPC.TL_messages_translateResult) {
            TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) tLObject;
            if (!tL_messages_translateResult.result.isEmpty() && tL_messages_translateResult.result.get(0) != null && tL_messages_translateResult.result.get(0).text != null) {
                oncVar.N1 = false;
                TLRPC.TL_textWithEntities I0 = onc.I0(tL_textWithEntities, tL_messages_translateResult.result.get(0));
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(I0.text);
                qh7.b(valueOf, I0.entities, false, true, false, false, 0);
                oncVar.y1.setText(oncVar.J0(valueOf));
                nncVar.D(ymcVar);
                return;
            }
        }
        if (oncVar.N1) {
            oncVar.dismiss();
            v28.e().k(v28.Y4, 1, uo6.M0(2131743395, null));
            return;
        }
        bxb.v(null, 2131743395, new b61((FrameLayout) oncVar.b, oncVar.K0), null);
        jnc jncVar = oncVar.v1.e;
        String str = oncVar.u1;
        oncVar.t1 = str;
        jncVar.setText(onc.G0(str, null, null));
        nncVar.D(ymcVar);
    }

    private final void c() {
        lrc lrcVar = (lrc) this.b;
        TLObject tLObject = (TLObject) this.c;
        String str = (String) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            lrcVar.k0(new wbc((Object) lrcVar, (Object) str, (byte) 18));
            return;
        }
        if (tL_error == null || tL_error.text.startsWith("CODE_INVALID")) {
            lrcVar.G0();
        } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
            lrcVar.O0(uo6.M0(2131743380, null), tL_error.text);
        } else {
            int intValue = Utilities.z(tL_error.text).intValue();
            lrcVar.O0(uo6.M0(2131743380, null), uo6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? uo6.G(intValue, "Seconds", new Object[0]) : uo6.G(intValue / 60, "Minutes", new Object[0])));
        }
    }

    private final void d() {
        rsc rscVar = (rsc) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        int i = rscVar.a;
        cq7.w1(i).p4(arrayList, true);
        ArrayList arrayList3 = rscVar.b;
        boolean isEmpty = arrayList3.isEmpty();
        int i2 = 0;
        while (i2 < arrayList3.size()) {
            qsc qscVar = (qsc) arrayList3.get(i2);
            if (qscVar == null || qscVar.a() <= 0 || hashSet.contains(Long.valueOf(qscVar.b))) {
                arrayList3.remove(i2);
                i2--;
            }
            i2++;
        }
        arrayList3.addAll(arrayList2);
        boolean isEmpty2 = arrayList3.isEmpty();
        rscVar.c = true;
        rscVar.d = false;
        if (isEmpty != isEmpty2) {
            v28.f(i).k(v28.g3, new Object[0]);
        }
        rscVar.e();
        if (rscVar.e) {
            rscVar.e = false;
            rscVar.d();
        }
    }

    private final void e() {
        String e;
        BufferedWriter bufferedWriter;
        yl4 yl4Var = (yl4) this.b;
        String str = (String) this.c;
        Map map = (Map) this.d;
        List list = (List) this.e;
        ys7 ys7Var = (ys7) yl4Var.b;
        AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) yl4Var.h;
        if (((String) atomicMarkableReference.getReference()) != null) {
            ys7Var.i(str, (String) atomicMarkableReference.getReference());
        }
        if (!map.isEmpty()) {
            ys7Var.h(str, map, false);
        }
        if (list.isEmpty()) {
            return;
        }
        File b = ys7Var.a.b(str, "rollouts-state");
        if (list.isEmpty()) {
            ys7.g(b, "Rollout state is empty for session: " + str);
            return;
        }
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                e = ys7.e(list);
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(b), ys7.b));
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e2) {
            e = e2;
        }
        try {
            bufferedWriter.write(e);
            bufferedWriter.flush();
            zr2.b(bufferedWriter, "Failed to close rollouts state file.");
        } catch (Exception e3) {
            e = e3;
            bufferedWriter2 = bufferedWriter;
            Log.w("FirebaseCrashlytics", "Error serializing rollouts state.", e);
            ys7.f(b);
            zr2.b(bufferedWriter2, "Failed to close rollouts state file.");
        } catch (Throwable th2) {
            th = th2;
            bufferedWriter2 = bufferedWriter;
            zr2.b(bufferedWriter2, "Failed to close rollouts state file.");
            throw th;
        }
    }

    private final void f() {
        e R;
        kvc kvcVar = (kvc) this.b;
        String str = (String) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        TLObject tLObject = (TLObject) this.e;
        int i = kvcVar.a;
        ArrayList arrayList = (ArrayList) kvcVar.c.remove(str);
        if (arrayList != null) {
            int i2 = 0;
            if (tL_error == null) {
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                cq7.w1(i).p4(tL_contacts_resolvedPeer.users, false);
                cq7.w1(i).i4(tL_contacts_resolvedPeer.chats, false);
                qs7.a0(i).q1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
                long F1 = qh7.F1(tL_contacts_resolvedPeer.peer);
                kvcVar.b.put(str, new jvc(F1));
                while (i2 < arrayList.size()) {
                    ((cxc) arrayList.get(i2)).a(Long.valueOf(F1));
                    i2++;
                }
                return;
            }
            String str2 = tL_error.text;
            if (str2 != null && "STARREF_EXPIRED".equals(str2)) {
                while (i2 < arrayList.size()) {
                    ((cxc) arrayList.get(i2)).a(Long.MAX_VALUE);
                    i2++;
                }
                return;
            }
            while (i2 < arrayList.size()) {
                ((cxc) arrayList.get(i2)).a(null);
                i2++;
            }
            String str3 = tL_error.text;
            if (str3 == null || !str3.contains("FLOOD_WAIT") || (R = LaunchActivity.R()) == null) {
                return;
            }
            bxb.v(null, 2131750605, b61.b0(R), null);
        }
    }

    private final void g() {
        dwc dwcVar = (dwc) this.b;
        ef efVar = (ef) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        if (dwcVar.p) {
            dwcVar.p = false;
            efVar.dismiss();
            if (!(tLObject instanceof TL_fragment.TL_assignUsernameResultWallet)) {
                fwc.j(dwcVar.o, tL_error != null ? tL_error.text : null);
                return;
            }
            TL_fragment.TL_assignUsernameResultWallet tL_assignUsernameResultWallet = (TL_fragment.TL_assignUsernameResultWallet) tLObject;
            fwc.b(dwcVar, null, uo6.M0(2131750404, null), uo6.a0(null, null, 2131750405, "@" + dwcVar.d, uo6.a0(null, null, 2131749483, c.u(tL_assignUsernameResultWallet.amount, false))), new wbc((Object) dwcVar, (Object) tL_assignUsernameResultWallet, (byte) 29));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:270:0x06dd A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:272:0x06e2 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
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
        d17 d17Var;
        long j2;
        long j3;
        long j4;
        long j5;
        ArrayList arrayList;
        boolean z;
        TLRPC.WallPaperSettings wallPaperSettings;
        switch (this.a) {
            case 0:
                ndb ndbVar = (ndb) this.b;
                boolean[] zArr = (boolean[]) this.c;
                TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) this.d;
                z71[] z71VarArr = (z71[]) this.e;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                TL_stars.StarGift q1 = ndbVar.q1();
                k55.c(ndbVar.a).j(q1.gift_id, new cx0(ndbVar, q1, starGiftAttribute, z71VarArr, zArr, (byte) 8));
                return;
            case 1:
                ndb ndbVar2 = (ndb) this.b;
                TLObject tLObject = (TLObject) this.c;
                pxa pxaVar = (pxa) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                if (!(tLObject instanceof TLRPC.TL_messages_chatFull)) {
                    u51 Z = ndbVar2.j().Z(tL_error);
                    Z.u = true;
                    Z.j();
                    return;
                }
                TLRPC.TL_messages_chatFull tL_messages_chatFull = (TLRPC.TL_messages_chatFull) tLObject;
                cq7.w1(ndbVar2.a).p4(tL_messages_chatFull.users, false);
                cq7.w1(ndbVar2.a).i4(tL_messages_chatFull.chats, false);
                cq7.w1(ndbVar2.a).h4(tL_messages_chatFull.full_chat);
                if (tL_messages_chatFull.full_chat.stargifts_available) {
                    pxaVar.run();
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ndbVar2.K0, ndbVar2.getContext());
                alertDialog$Builder.a.V = uo6.M0(2131750140, null);
                alertDialog$Builder.a.X = uo6.M0(2131750141, null);
                y50.v(null, 2131747396, alertDialog$Builder, null);
                return;
            case 2:
                ndb ndbVar3 = (ndb) this.b;
                qh7 qh7Var = (qh7) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.e;
                ndbVar3.p3 = true;
                ndbVar3.l2(qh7Var, null);
                ndbVar3.D2(0, true, null);
                ns4 ns4Var = ndbVar3.U1;
                if (ns4Var != null) {
                    ns4Var.c(true);
                }
                zfb.v(ndbVar3.a, false).L();
                qfb D = zfb.v(ndbVar3.a, false).D(yuc.h(ndbVar3.a).e(), false);
                if (D != null) {
                    D.m(arrayList2, starGift);
                    return;
                }
                return;
            case 3:
                ndb ndbVar4 = (ndb) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) this.e;
                if (tL_error2 != null || !(tLObject2 instanceof TLRPC.Updates)) {
                    ndbVar4.j().g0(tL_error2, false);
                    return;
                }
                ndbVar4.o2 = true;
                ndbVar4.w3 = null;
                ndbVar4.Z0(inputSavedStarGift, (TLRPC.Updates) tLObject2, new u9b(ndbVar4, (byte) 12));
                Utilities.d.b(new xab((Object) ndbVar4, (Object) tLObject2, (byte) 3));
                return;
            case 4:
                mcb mcbVar = (mcb) this.b;
                TL_stars.StarGift starGift2 = (TL_stars.StarGift) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                Runnable runnable = (Runnable) this.e;
                kp kpVar = mcbVar.L;
                mcbVar.m0 = false;
                if (starGift2 != null) {
                    cn.g3(runnable);
                    return;
                }
                yi9 yi9Var = mcbVar.q0;
                if (yi9Var != null) {
                    yi9Var.d();
                    cn.h3(new ebb((byte) 2), 750L);
                }
                mcbVar.U.animate().alpha(0.0f).start();
                mcbVar.W.animate().alpha(1.0f).start();
                mcbVar.K.animate().alpha(1.0f).start();
                mcbVar.V.animate().alpha(0.0f).start();
                mcbVar.T.animate().alpha(1.0f).start();
                mcbVar.Q.setText(cn.W2(uo6.G(arrayList3.size(), "GiftCraftFailedText", new Object[0])));
                kpVar.setText(uo6.M0(2131749661, null));
                kpVar.setTranslationY(cn.M(6.0f));
                mcbVar.M.setAlpha(0.0f);
                if (mcbVar.S != null) {
                    int i4 = 0;
                    while (true) {
                        u85[] u85VarArr = mcbVar.S;
                        if (i4 < u85VarArr.length) {
                            cn.F2(u85VarArr[i4]);
                            i4++;
                        } else {
                            mcbVar.S = null;
                        }
                    }
                }
                mcbVar.S = new u85[arrayList3.size()];
                int i5 = 0;
                while (i5 < arrayList3.size()) {
                    TL_stars.StarGift starGift3 = (TL_stars.StarGift) arrayList3.get(i5);
                    u85 u85Var = new u85(mcbVar.d0, mcbVar.a, mcbVar.getContext());
                    u85Var.h(starGift3, false, false, false, false, true);
                    u85Var.y.setVisibility(8);
                    u85Var.setRibbonColor(-3065286);
                    yg0 yg0Var = u85Var.H;
                    FrameLayout.LayoutParams e = eff.e(42, 42, 17);
                    u85Var.I = e;
                    yg0Var.setLayoutParams(e);
                    int i6 = i5 + 1;
                    boolean z2 = i6 >= arrayList3.size();
                    LinearLayout linearLayout = mcbVar.R;
                    mcbVar.S[i5] = u85Var;
                    linearLayout.addView(u85Var, eff.q(74, 74, 0.0f, 51, 0, 0, z2 ? 0 : 6, 0));
                    i5 = i6;
                }
                return;
            case 5:
                yjb yjbVar = (yjb) this.b;
                sn1 sn1Var = (sn1) this.c;
                String str = (String) this.d;
                lz lzVar = (lz) this.e;
                mkb mkbVar = yjbVar.x;
                if (sn1Var != null) {
                    mkbVar.Y.p(str, sn1Var);
                    if (!lzVar.b && (i = lzVar.a) >= 0) {
                        View m = mkbVar.X.m(i);
                        if (m instanceof yjb) {
                            yjbVar.r.e = sn1Var;
                            yjb yjbVar2 = (yjb) m;
                            yjbVar2.b.x0.d(false, false);
                            yjbVar2.g(false);
                        }
                    }
                }
                mkbVar.j0();
                return;
            case 6:
                zjb zjbVar = (zjb) this.b;
                sn1 sn1Var2 = (sn1) this.c;
                String str2 = (String) this.d;
                uwc uwcVar = (uwc) this.e;
                zjbVar.k = false;
                zjbVar.d = sn1Var2;
                zjbVar.g = str2;
                xjb xjbVar = (xjb) uwcVar.run();
                if (xjbVar != null) {
                    xjbVar.e(zjbVar, true);
                    return;
                }
                return;
            case 7:
                cmb cmbVar = (cmb) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                amb ambVar = (amb) this.d;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.e;
                if (!(tLObject3 instanceof TLRPC.TL_messageMediaDocument)) {
                    cmbVar.i();
                    cmbVar.n(tL_error3);
                    return;
                } else {
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) tLObject3;
                    ambVar.e = i57.d0(tL_messageMediaDocument.document, ambVar.c);
                    ambVar.f = tL_messageMediaDocument;
                    cmbVar.b();
                    return;
                }
            case 8:
                cmb cmbVar2 = (cmb) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                bq8 bq8Var = (bq8) this.d;
                zlb zlbVar = (zlb) this.e;
                cmbVar2.K = true;
                cmbVar2.L = (zlb[]) arrayList4.toArray(new zlb[0]);
                bq8Var.a(zlbVar);
                return;
            case 9:
                jnb jnbVar = (jnb) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                i57 i57Var = (i57) this.e;
                jnbVar.Y1 = 0;
                if (tL_error4 != null) {
                    jnbVar.dismiss();
                    e eVar = jnbVar.E1;
                    if (eVar != null) {
                        bxb.v(null, 2131754378, b61.b0(eVar), null);
                        return;
                    }
                    return;
                }
                js8 js8Var = new js8(jnbVar, (byte) 3);
                js8Var.addTarget(jnbVar.b);
                TransitionManager.beginDelayedTransition(jnbVar.c, js8Var);
                jnbVar.q1.setVisibility(0);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject4;
                jnbVar.L1 = tL_messages_stickerSet;
                i57Var.N1(tL_messages_stickerSet, false);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = jnbVar.L1;
                if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.documents.isEmpty()) {
                    jnbVar.dismiss();
                    return;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = jnbVar.L1;
                jnbVar.a2 = (tL_messages_stickerSet3 == null || (stickerSet = tL_messages_stickerSet3.set) == null || stickerSet.masks) ? false : true;
                jnbVar.z0();
                i57Var.t1(jnbVar.L1);
                jnbVar.R0();
                jnbVar.P0();
                jnbVar.O0();
                jnbVar.m1.f();
                return;
            case 10:
                cr8 cr8Var = (cr8) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                TLMethod_messages_getAttachedStickers tLMethod_messages_getAttachedStickers = (TLMethod_messages_getAttachedStickers) this.e;
                cr8Var.Y1 = 0;
                if (tL_error5 != null || !(tLObject5 instanceof Vector)) {
                    el.c0(cr8Var.a, tL_error5, cr8Var.E1, tLMethod_messages_getAttachedStickers, new Object[0]);
                    cr8Var.dismiss();
                    return;
                }
                Vector vector = (Vector) tLObject5;
                if (vector.objects.isEmpty()) {
                    cr8Var.dismiss();
                    return;
                }
                if (vector.objects.size() == 1) {
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) vector.objects.get(0);
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                    cr8Var.O1 = tL_inputStickerSetID;
                    TLRPC.StickerSet stickerSet2 = stickerSetCovered.set;
                    tL_inputStickerSetID.id = stickerSet2.id;
                    tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                    cr8Var.H0();
                    return;
                }
                ArrayList arrayList5 = new ArrayList();
                cr8Var.P1 = arrayList5;
                arrayList5.addAll(vector.objects);
                cr8Var.l1.setLayoutParams(eff.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
                cr8Var.p1.setVisibility(8);
                cr8Var.C1[0].setVisibility(8);
                cr8Var.m1.f();
                return;
            case 11:
                job jobVar = (job) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                cxc cxcVar = (cxc) this.d;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.e;
                jobVar.i = false;
                if (tLObject6 instanceof TL_stories.TL_storyAlbum) {
                    oob a = oob.a((TL_stories.TL_storyAlbum) tLObject6);
                    jobVar.h.add(a);
                    jobVar.g(true);
                    cxcVar.a(a);
                    return;
                }
                if (tL_error6 == null || (T = LaunchActivity.T()) == null) {
                    c = 0;
                } else {
                    c = 0;
                    b61.b0(T).g0(tL_error6, false);
                }
                v28 f3 = v28.f(jobVar.a);
                Object[] objArr = new Object[2];
                objArr[c] = Long.valueOf(jobVar.b);
                objArr[1] = jobVar;
                f3.k(v28.p3, objArr);
                return;
            case 12:
                int i7 = 5;
                int i8 = 2;
                int i9 = 3;
                int i10 = 4;
                nob nobVar = (nob) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                qs7 qs7Var = (qs7) this.d;
                ArrayList arrayList7 = (ArrayList) this.e;
                int i11 = nobVar.f;
                StringBuilder sb = new StringBuilder("StoriesList ");
                byte b2 = nobVar.e;
                sb.append((int) b2);
                sb.append("{");
                long j6 = nobVar.d;
                sb.append(j6);
                sb.append("} saveCache {");
                sb.append(uob.k0(arrayList6));
                hd9.r("}", sb);
                try {
                    SQLiteDatabase sQLiteDatabase = qs7Var.b;
                    SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("REPLACE INTO profile_stories VALUES(?, ?, ?, ?, ?, ?)");
                    try {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("DELETE FROM profile_stories_albums_links WHERE dialog_id = " + j6 + " AND album_id = " + i11).stepThis().dispose();
                        SQLitePreparedStatement executeFast2 = sQLiteDatabase.executeFast("REPLACE INTO profile_stories_albums_links VALUES(?, ?, ?, ?)");
                        int i12 = 0;
                        while (i12 < arrayList6.size()) {
                            try {
                                TL_stories.StoryItem storyItem = ((qh7) arrayList6.get(i12)).l;
                                if (storyItem == null) {
                                    i2 = i10;
                                } else {
                                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(storyItem.getObjectSize());
                                    storyItem.serializeToStream(nativeByteBuffer);
                                    executeFast.requery();
                                    executeFast.bindLong(1, j6);
                                    executeFast.bindInteger(i8, storyItem.id);
                                    executeFast.bindByteBuffer(i9, nativeByteBuffer);
                                    executeFast.bindInteger(i10, b2);
                                    executeFast.bindInteger(i7, nobVar.m.contains(Integer.valueOf(storyItem.id)) ? 1 : 0);
                                    executeFast.bindInteger(6, arrayList7.indexOf(Integer.valueOf(storyItem.id)) + 1);
                                    executeFast.step();
                                    nativeByteBuffer.reuse();
                                    executeFast2.requery();
                                    executeFast2.bindLong(1, j6);
                                    i7 = 5;
                                    executeFast2.bindInteger(2, i11);
                                    executeFast2.bindInteger(3, storyItem.id);
                                    i2 = 4;
                                    executeFast2.bindInteger(4, i12);
                                    executeFast2.step();
                                }
                                i12++;
                                i10 = i2;
                                i8 = 2;
                                i9 = 3;
                            } catch (Throwable th) {
                                th = th;
                                sQLitePreparedStatement = executeFast2;
                                b = 1;
                                sQLitePreparedStatement2 = executeFast;
                                try {
                                    qs7Var.p(th, b);
                                    cn.g3(new kob(nobVar, b));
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
                        qs7Var.p(th, b);
                        cn.g3(new kob(nobVar, b));
                        return;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    sQLitePreparedStatement = null;
                    sQLitePreparedStatement2 = null;
                }
                cn.g3(new kob(nobVar, b));
                return;
            case 13:
                crb crbVar = (crb) this.b;
                String str3 = (String) this.c;
                int[][] iArr = (int[][]) this.d;
                cxc cxcVar2 = (cxc) this.e;
                crbVar.getClass();
                bzc bzcVar = new bzc();
                bzcVar.K = true;
                bzcVar.a0 = crbVar.c1;
                bzcVar.h = crbVar.k0;
                bzcVar.i = crbVar.l0;
                bzcVar.k = crbVar.i0;
                bzcVar.l = crbVar.j0;
                File file = crbVar.P0;
                bzcVar.C = file == null ? null : file.getPath();
                File file2 = crbVar.W0;
                bzcVar.E = file2 == null ? null : file2.getPath();
                File file3 = crbVar.X0;
                bzcVar.F = file3 == null ? null : file3.getPath();
                File file4 = crbVar.Y0;
                bzcVar.G = file4 == null ? null : file4.getPath();
                int q = MediaController.q(bzcVar.k, bzcVar.l, bzcVar.m, true);
                float f4 = 8.0f;
                if (!crbVar.K || str3 == null || crbVar.v()) {
                    i3 = 0;
                    File file5 = crbVar.Z0;
                    if (file5 != null) {
                        bzcVar.o = file5.getAbsolutePath();
                    } else {
                        bzcVar.o = str3;
                    }
                    bzcVar.J = true;
                    bzcVar.M = crbVar.S;
                    if (crbVar.v()) {
                        int i13 = 0;
                        boolean z3 = false;
                        while (i13 < crbVar.T.size()) {
                            crb crbVar2 = (crb) crbVar.T.get(i13);
                            if (crbVar2.K) {
                                crbVar2.k0 = Math.max(crbVar2.k0, iArr[i13][1]);
                                crbVar2.l0 = Math.max(crbVar2.l0, iArr[i13][2]);
                                f2 = f4;
                                crbVar2.h0 = Math.max(crbVar2.h0, iArr[i13][4]);
                                z3 = true;
                            } else {
                                f2 = f4;
                            }
                            i13++;
                            f4 = f2;
                            z3 = z3;
                        }
                        f = f4;
                        ArrayList a2 = azc.a(crbVar);
                        bzcVar.N = a2;
                        if (z3) {
                            int size = a2.size();
                            int i14 = 0;
                            azc azcVar = null;
                            long j7 = 0;
                            while (i14 < size) {
                                Object obj = a2.get(i14);
                                i14++;
                                azc azcVar2 = (azc) obj;
                                long j8 = j7;
                                if (azcVar2.b) {
                                    long j9 = azcVar2.o;
                                    if (j9 > j8) {
                                        j7 = j9;
                                        azcVar = azcVar2;
                                    }
                                }
                                j7 = j8;
                            }
                            if (azcVar != null) {
                                float f5 = azcVar.o;
                                float f6 = azcVar.k;
                                float f7 = azcVar.j;
                                long j10 = (long) ((f6 - f7) * f5);
                                crbVar.h0 = j10;
                                bzcVar.w = j10;
                                bzcVar.r = j10;
                                j = -(azcVar.f + ((long) (f7 * f5)));
                                azcVar.f = j;
                                ArrayList arrayList8 = bzcVar.N;
                                int size2 = arrayList8.size();
                                int i15 = 0;
                                while (i15 < size2) {
                                    Object obj2 = arrayList8.get(i15);
                                    i15++;
                                    azc azcVar3 = (azc) obj2;
                                    if (azcVar3.b && azcVar3 != azcVar) {
                                        azcVar3.f += j;
                                    }
                                }
                                bzcVar.a = -1L;
                                bzcVar.b = -1L;
                                bzcVar.u = true;
                                bzcVar.j = -1;
                                bzcVar.v = 1.0f;
                                bzcVar.m = -1;
                                bzcVar.n = 30;
                                bzcVar.q = (long) (((crbVar.h0 / 1000.0f) * q) / f);
                                bzcVar.B = null;
                            }
                        } else {
                            long j11 = crbVar.S0;
                            crbVar.h0 = j11;
                            bzcVar.w = j11;
                            bzcVar.r = j11;
                        }
                    } else {
                        f = 8.0f;
                        if (crbVar.o0 != null) {
                            long j12 = (long) ((crbVar.t0 - crbVar.s0) * crbVar.q0);
                            crbVar.h0 = j12;
                            bzcVar.w = j12;
                            bzcVar.r = j12;
                        } else if (crbVar.y != null) {
                            long j13 = (long) ((crbVar.F - crbVar.E) * crbVar.C);
                            crbVar.h0 = j13;
                            bzcVar.w = j13;
                            bzcVar.r = j13;
                        } else {
                            long j14 = crbVar.S0;
                            crbVar.h0 = j14;
                            bzcVar.w = j14;
                            bzcVar.r = j14;
                        }
                    }
                    j = 0;
                    bzcVar.a = -1L;
                    bzcVar.b = -1L;
                    bzcVar.u = true;
                    bzcVar.j = -1;
                    bzcVar.v = 1.0f;
                    bzcVar.m = -1;
                    bzcVar.n = 30;
                    bzcVar.q = (long) (((crbVar.h0 / 1000.0f) * q) / f);
                    bzcVar.B = null;
                } else {
                    bzcVar.o = str3;
                    bzcVar.J = false;
                    i3 = 0;
                    bzcVar.n = Math.min(59, iArr[0][7]);
                    int B = MediaController.B(str3);
                    if (B == -1) {
                        B = iArr[0][3];
                    }
                    bzcVar.j = B;
                    if (B >= 1000000 || (arrayList = crbVar.T0) == null || arrayList.isEmpty()) {
                        int i16 = bzcVar.j;
                        if (i16 < 500000) {
                            bzcVar.m = 2500000;
                            bzcVar.j = -1;
                        } else {
                            bzcVar.m = Utilities.j(i16, 3000000, 500000);
                        }
                    } else {
                        bzcVar.m = 2000000;
                        bzcVar.j = -1;
                    }
                    StringBuilder sb2 = new StringBuilder("story bitrate, original = ");
                    sb2.append(bzcVar.j);
                    sb2.append(" => ");
                    y50.q(bzcVar.m, sb2);
                    int i17 = iArr[0][4];
                    long j15 = i17;
                    crbVar.h0 = j15;
                    bzcVar.w = j15 * 1000;
                    float f8 = j15;
                    long j16 = ((long) (crbVar.Z * f8)) * 1000;
                    bzcVar.a = j16;
                    long j17 = ((long) (crbVar.a0 * f8)) * 1000;
                    bzcVar.b = j17;
                    bzcVar.r = j17 - j16;
                    bzcVar.v = crbVar.P;
                    bzcVar.u = crbVar.Y;
                    bzcVar.q = (long) jz6.c(i17 / 1000.0f, q, 8.0f, r2[5]);
                    bzcVar.q = Math.max(crbVar.L.length(), bzcVar.q);
                    bzcVar.B = crbVar.a1;
                    File file6 = crbVar.Q0;
                    bzcVar.D = file6 == null ? null : file6.getPath();
                    j = 0;
                }
                bzcVar.S = crbVar.a;
                bzcVar.U = crbVar.z0;
                bzcVar.T = crbVar.y0;
                bzcVar.c = -1L;
                d17 d17Var2 = crbVar.m0;
                if (d17Var2 != null) {
                    d17Var = d17Var2.clone();
                    bzcVar.I = d17Var;
                } else {
                    d17Var = new d17();
                    bzcVar.I = d17Var;
                }
                d17Var.B = new Matrix();
                bzcVar.I.B.set(crbVar.n0);
                bzcVar.H = crbVar.T0;
                bzcVar.Q = Integer.valueOf(crbVar.A0);
                bzcVar.R = Integer.valueOf(crbVar.B0);
                bzcVar.V = true;
                bzcVar.L = crbVar.d1;
                bzcVar.b0.clear();
                if (crbVar.v() && !crbVar.Y) {
                    ArrayList arrayList9 = bzcVar.N;
                    int size3 = arrayList9.size();
                    int i18 = i3;
                    while (i18 < size3) {
                        Object obj3 = arrayList9.get(i18);
                        i18++;
                        azc azcVar4 = (azc) obj3;
                        if (azcVar4.b && azcVar4.e > 0.0f && !azcVar4.c) {
                            MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo = new MediaCodecVideoConvertor.MixedSoundInfo(azcVar4.d);
                            mixedSoundInfo.volume = azcVar4.e;
                            float f9 = azcVar4.j;
                            float f10 = azcVar4.o;
                            mixedSoundInfo.audioOffset = ((long) (f9 * f10)) * 1000;
                            mixedSoundInfo.startTime = azcVar4.f * 1000;
                            mixedSoundInfo.duration = ((long) ((azcVar4.k - f9) * f10)) * 1000;
                            bzcVar.b0.add(mixedSoundInfo);
                        }
                    }
                }
                File file7 = crbVar.o0;
                if (file7 != null) {
                    MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo2 = new MediaCodecVideoConvertor.MixedSoundInfo(file7.getAbsolutePath());
                    mixedSoundInfo2.volume = crbVar.u0;
                    float f11 = crbVar.s0;
                    float f12 = crbVar.q0;
                    long j18 = ((long) (f11 * f12)) * 1000;
                    mixedSoundInfo2.audioOffset = j18;
                    if (crbVar.K) {
                        long j19 = ((long) (crbVar.r0 - (crbVar.Z * crbVar.h0))) * 1000;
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
                    mixedSoundInfo2.duration = ((long) ((crbVar.t0 - f11) * f12)) * 1000;
                    bzcVar.b0.add(mixedSoundInfo2);
                }
                String str4 = crbVar.y;
                if (str4 != null) {
                    MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo3 = new MediaCodecVideoConvertor.MixedSoundInfo(str4);
                    mixedSoundInfo3.volume = crbVar.G;
                    float f13 = crbVar.E;
                    float f14 = crbVar.C;
                    long j21 = ((long) (f13 * f14)) * 1000;
                    mixedSoundInfo3.audioOffset = j21;
                    if (crbVar.K) {
                        long j22 = ((long) (crbVar.D - (crbVar.Z * crbVar.h0))) * 1000;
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
                    mixedSoundInfo3.duration = ((long) ((crbVar.F - f13) * f14)) * 1000;
                    bzcVar.b0.add(mixedSoundInfo3);
                }
                cxcVar2.a(bzcVar);
                return;
            case 14:
                q3c q3cVar = (q3c) this.b;
                ef efVar = (ef) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.e;
                try {
                    efVar.dismiss();
                } catch (Exception e2) {
                    rk4.g(e2, true);
                }
                if (tLObject7 instanceof TLRPC.TL_boolTrue) {
                    cq7.w1(q3cVar.e).P3(0);
                    return;
                }
                if (tL_error7 == null || tL_error7.code != -1000) {
                    String M0 = uo6.M0(2131751028, null);
                    if (tL_error7 != null) {
                        StringBuilder l = y50.l(M0, "\n");
                        l.append(tL_error7.text);
                        M0 = l.toString();
                    }
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(q3cVar.getContext());
                    String M02 = uo6.M0(R.string.AppName, null);
                    ef efVar2 = alertDialog$Builder2.a;
                    efVar2.V = M02;
                    efVar2.X = M0;
                    y50.v(null, 2131747396, alertDialog$Builder2, null);
                    return;
                }
                return;
            case 15:
                TLObject tLObject8 = (TLObject) this.b;
                b7c b7cVar = (b7c) this.c;
                c7c c7cVar = (c7c) this.d;
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.e;
                d7c.A--;
                if (tLObject8 instanceof TLRPC.TL_theme) {
                    TLRPC.TL_theme tL_theme2 = (TLRPC.TL_theme) tLObject8;
                    TLRPC.ThemeSettings themeSettings = tL_theme2.settings.size() > 0 ? tL_theme2.settings.get(0) : null;
                    if (b7cVar == null || themeSettings == null) {
                        TLRPC.Document document = tL_theme2.document;
                        if (document != null && document.id != tL_theme.document.id) {
                            if (b7cVar != null) {
                                b7cVar.r = tL_theme2;
                            } else {
                                c7cVar.J = tL_theme2;
                                c7cVar.K = false;
                                c7cVar.k0 = null;
                                c7cVar.l0 = null;
                                v28.f(c7cVar.I).a(c7cVar, v28.a2);
                                v28.f(c7cVar.I).a(c7cVar, v28.b2);
                                mk4 I = mk4.I(c7cVar.I);
                                TLRPC.TL_theme tL_theme3 = c7cVar.J;
                                I.a0(tL_theme3.document, tL_theme3, 1, 1);
                            }
                        }
                    } else {
                        if (c7c.a(b7cVar, themeSettings)) {
                            z = false;
                        } else {
                            c7c.g(b7cVar, themeSettings);
                            c7c c7cVar2 = d7c.I;
                            if (c7cVar2 == c7cVar && c7cVar2.c0 == b7cVar.a) {
                                d7c.s1(false, false);
                                d7c.H(a.b, false);
                                c7c c7cVar3 = d7c.I;
                                d7c.K1(c7cVar3, d7c.J == c7cVar3, -1, null);
                            }
                            z = true;
                        }
                        TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                        b7cVar.q = (wallPaper == null || (wallPaperSettings = wallPaper.settings) == null || !wallPaperSettings.motion) ? false : true;
                        r9 = z;
                    }
                    if (d7c.A != 0) {
                        d7c.B = (int) (System.currentTimeMillis() / 1000);
                        d7c.x1(r9, false);
                        return;
                    }
                    return;
                }
                r9 = false;
                if (d7c.A != 0) {
                }
                break;
            case 16:
                ((j91) this.b).a(d7c.T0((File) this.c, (String) this.d, (String[]) this.e));
                return;
            case 17:
                a();
                return;
            case 18:
                b();
                return;
            case 19:
                yoc yocVar = (yoc) this.b;
                qh7 qh7Var2 = (qh7) this.c;
                u41 u41Var = (u41) this.d;
                qt2 qt2Var = (qt2) this.e;
                qh7Var2.k.originalLanguage = "und";
                yocVar.getMessagesStorage().c2(u41Var.a, qh7Var2.k);
                yocVar.P.remove(u41Var);
                qt2Var.a("und");
                return;
            case 20:
                yoc yocVar2 = (yoc) this.b;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.c;
                String str5 = (String) this.d;
                woc wocVar = (woc) this.e;
                storyItem2.detectedLng = str5;
                yocVar2.getMessagesController().S1().k.h(storyItem2.dialogId, storyItem2);
                yocVar2.N.remove(wocVar);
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
                ((VideoAds) this.b).lambda$show$14((Context) this.c, (TLRPC.TL_sponsoredMessage) this.d, (d76) this.e);
                return;
            case 28:
                VoIPPreNotificationService.lambda$acknowledge$2((TLObject) this.b, (TLRPC.TL_error) this.c, (Context) this.d, (Runnable) this.e);
                return;
            default:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$34((TLObject) this.c, (k5) this.d, (TLRPC.TL_error) this.e);
                return;
        }
    }
}
