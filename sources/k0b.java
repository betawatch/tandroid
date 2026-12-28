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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class k0b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ k0b(m6f m6fVar, String str, TLRPC.TL_error tL_error, TLObject tLObject) {
        this.a = (byte) 24;
        this.b = m6fVar;
        this.e = str;
        this.c = tL_error;
        this.d = tLObject;
    }

    private final void a() {
        int i;
        vse vseVar = (vse) this.b;
        TLObject tLObject = (TLObject) this.d;
        String str = (String) this.e;
        ze zeVar = (ze) this.c;
        zse zseVar = vseVar.a;
        if (tLObject != null) {
            ezc ezcVar = (ezc) tLObject;
            for (int i2 = 0; i2 < ezcVar.updates.size(); i2++) {
                if (ezcVar.updates.get(i2) instanceof uvc) {
                    uvc uvcVar = (uvc) ezcVar.updates.get(i2);
                    yec yecVar = new yec();
                    yecVar.title = str;
                    TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                    tL_messageService.action = yecVar;
                    tL_messageService.peer_id = zseVar.getMessagesController().C1(zseVar.a);
                    tL_messageService.dialog_id = zseVar.a;
                    tL_messageService.id = uvcVar.id;
                    tL_messageService.date = (int) (System.currentTimeMillis() / 1000);
                    ArrayList arrayList = new ArrayList();
                    i = ((e) zseVar).currentAccount;
                    arrayList.add(new xa7(i, tL_messageService, false, false));
                    tub O0 = zseVar.getMessagesController().O0(Long.valueOf(-zseVar.a));
                    TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                    tL_forumTopic.id = uvcVar.id;
                    long j = zseVar.b;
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
                    tL_forumTopic.from_id = zseVar.getMessagesController().C1(zseVar.getUserConfig().n);
                    tL_forumTopic.notify_settings = new iic();
                    tL_forumTopic.icon_color = zseVar.I;
                    yv1 yv1Var = zseVar.H;
                    if (yv1Var != null) {
                        yv1Var.rb();
                        yv1Var.vb();
                        yv1Var.cc(arrayList, O0, tL_messageService.id, 1, 1, tL_forumTopic);
                        yv1Var.c = true;
                        yv1Var.X6();
                        yv1Var.Pd(true);
                        yv1Var.t1.n(true);
                        yv1Var.Vd();
                        yv1Var.k2.setCurrentTopic(yv1Var.b());
                        yv1Var.Sd(true);
                        yv1Var.fd(true);
                        yv1Var.M7(true);
                        yv1Var.N4(true, true);
                        yv1Var.kb();
                        zseVar.getMessagesController().m4.r(zseVar.a, tL_forumTopic, true);
                        zseVar.finishFragment();
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", -zseVar.a);
                        bundle.putInt("message_id", 1);
                        bundle.putInt("unread_count", 0);
                        bundle.putBoolean("historyPreloaded", false);
                        yv1 yv1Var2 = new yv1(bundle);
                        yv1Var2.cc(arrayList, O0, tL_messageService.id, 1, 1, tL_forumTopic);
                        yv1Var2.c = true;
                        zseVar.getMessagesController().m4.r(zseVar.a, tL_forumTopic, true);
                        zseVar.presentFragment(yv1Var2);
                    }
                }
            }
        }
        zeVar.dismiss();
    }

    private final void b() {
        i0f i0fVar = (i0f) this.b;
        xa7 xa7Var = (xa7) this.d;
        o31 o31Var = (o31) this.e;
        vq2 vq2Var = (vq2) this.c;
        xa7Var.k.originalLanguage = "und";
        i0fVar.getMessagesStorage().d2(o31Var.a, xa7Var.k);
        i0fVar.Q.remove(o31Var);
        vq2Var.a("und");
    }

    private final void c() {
        i0f i0fVar = (i0f) this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
        String str = (String) this.e;
        g0f g0fVar = (g0f) this.c;
        storyItem.detectedLng = str;
        i0fVar.getMessagesController().S1().k.h(storyItem.dialogId, storyItem);
        i0fVar.O.remove(g0fVar);
    }

    private final void d() {
        q2f q2fVar = (q2f) this.b;
        TLObject tLObject = (TLObject) this.d;
        String str = (String) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        if (emb.d(hqb.b, tLObject)) {
            q2fVar.l0(new joe((Object) q2fVar, (Object) str, (byte) 17));
            return;
        }
        if (tL_error == null || tL_error.text.startsWith("CODE_INVALID")) {
            q2fVar.G0();
        } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
            q2fVar.O0(ki6.M0(2131743380, null), tL_error.text);
        } else {
            int intValue = Utilities.A(tL_error.text).intValue();
            q2fVar.O0(ki6.M0(2131743380, null), ki6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? ki6.G(intValue, "Seconds", new Object[0]) : ki6.G(intValue / 60, "Minutes", new Object[0])));
        }
    }

    private final void e() {
        w3f w3fVar = (w3f) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        HashSet hashSet = (HashSet) this.e;
        ArrayList arrayList2 = (ArrayList) this.c;
        int i = w3fVar.a;
        gj7.w1(i).q4(arrayList, true);
        ArrayList arrayList3 = w3fVar.b;
        boolean isEmpty = arrayList3.isEmpty();
        int i2 = 0;
        while (i2 < arrayList3.size()) {
            v3f v3fVar = (v3f) arrayList3.get(i2);
            if (v3fVar == null || v3fVar.a() <= 0 || hashSet.contains(Long.valueOf(v3fVar.b))) {
                arrayList3.remove(i2);
                i2--;
            }
            i2++;
        }
        arrayList3.addAll(arrayList2);
        boolean isEmpty2 = arrayList3.isEmpty();
        w3fVar.c = true;
        w3fVar.d = false;
        if (isEmpty != isEmpty2) {
            yv7.f(i).k(yv7.g3, new Object[0]);
        }
        w3fVar.e();
        if (w3fVar.e) {
            w3fVar.e = false;
            w3fVar.d();
        }
    }

    private final void f() {
        String e;
        BufferedWriter bufferedWriter;
        ai4 ai4Var = (ai4) this.b;
        String str = (String) this.d;
        Map map = (Map) this.e;
        List list = (List) this.c;
        fm7 fm7Var = (fm7) ai4Var.b;
        AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) ai4Var.h;
        if (((String) atomicMarkableReference.getReference()) != null) {
            fm7Var.i(str, (String) atomicMarkableReference.getReference());
        }
        if (!map.isEmpty()) {
            fm7Var.h(str, map, false);
        }
        if (list.isEmpty()) {
            return;
        }
        File b = fm7Var.a.b(str, "rollouts-state");
        if (list.isEmpty()) {
            fm7.g(b, "Rollout state is empty for session: " + str);
            return;
        }
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                e = fm7.e(list);
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(b), fm7.b));
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e2) {
            e = e2;
        }
        try {
            bufferedWriter.write(e);
            bufferedWriter.flush();
            ep2.b(bufferedWriter, "Failed to close rollouts state file.");
        } catch (Exception e3) {
            e = e3;
            bufferedWriter2 = bufferedWriter;
            Log.w("FirebaseCrashlytics", "Error serializing rollouts state.", e);
            fm7.f(b);
            ep2.b(bufferedWriter2, "Failed to close rollouts state file.");
        } catch (Throwable th2) {
            th = th2;
            bufferedWriter2 = bufferedWriter;
            ep2.b(bufferedWriter2, "Failed to close rollouts state file.");
            throw th;
        }
    }

    private final void g() {
        e R;
        m6f m6fVar = (m6f) this.b;
        String str = (String) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        int i = m6fVar.a;
        ArrayList arrayList = (ArrayList) m6fVar.c.remove(str);
        if (arrayList != null) {
            int i2 = 0;
            if (tL_error == null) {
                l7d l7dVar = (l7d) tLObject;
                gj7.w1(i).q4(l7dVar.users, false);
                gj7.w1(i).j4(l7dVar.chats, false);
                xl7.b0(i).r1(l7dVar.users, l7dVar.chats, false, true);
                long G1 = xa7.G1(l7dVar.peer);
                m6fVar.b.put(str, new l6f(G1));
                while (i2 < arrayList.size()) {
                    ((d8f) arrayList.get(i2)).a(Long.valueOf(G1));
                    i2++;
                }
                return;
            }
            String str2 = tL_error.text;
            if (str2 != null && "STARREF_EXPIRED".equals(str2)) {
                while (i2 < arrayList.size()) {
                    ((d8f) arrayList.get(i2)).a(Long.MAX_VALUE);
                    i2++;
                }
                return;
            }
            while (i2 < arrayList.size()) {
                ((d8f) arrayList.get(i2)).a(null);
                i2++;
            }
            String str3 = tL_error.text;
            if (str3 == null || !str3.contains("FLOOD_WAIT") || (R = LaunchActivity.R()) == null) {
                return;
            }
            emb.w(null, 2131750605, u41.b0(R), null);
        }
    }

    private final void h() {
        d7f d7fVar = (d7f) this.b;
        ze zeVar = (ze) this.e;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        if (d7fVar.p) {
            d7fVar.p = false;
            zeVar.dismiss();
            if (!(tLObject instanceof i8d)) {
                f7f.j(d7fVar.o, tL_error != null ? tL_error.text : null);
                return;
            }
            i8d i8dVar = (i8d) tLObject;
            f7f.b(d7fVar, null, ki6.M0(2131750404, null), ki6.a0(null, null, 2131750405, "@" + d7fVar.d, ki6.a0(null, null, 2131749483, c.u(i8dVar.amount, false))), new joe((Object) d7fVar, (Object) i8dVar, (byte) 28));
        }
    }

    private final void i() {
        ((VideoAds) this.b).lambda$show$14((Context) this.d, (bpc) this.e, (g16) this.c);
    }

    private final void j() {
        VoIPPreNotificationService.lambda$acknowledge$2((TLObject) this.d, (TLRPC.TL_error) this.c, (Context) this.b, (Runnable) this.e);
    }

    private final void k() {
        ((VoIPService) this.b).lambda$startConferenceGroupCall$34((TLObject) this.d, (j5) this.e, (TLRPC.TL_error) this.c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0730 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0735 A[DONT_GENERATE] */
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
        nu6 nu6Var;
        long j2;
        long j3;
        long j4;
        long j5;
        ArrayList arrayList;
        boolean z;
        t1d t1dVar;
        switch (this.a) {
            case 0:
                c3b c3bVar = (c3b) this.b;
                TLObject tLObject = (TLObject) this.d;
                xna xnaVar = (xna) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (!(tLObject instanceof pad)) {
                    n41 Z = c3bVar.i().Z(tL_error);
                    Z.u = true;
                    Z.j();
                    return;
                }
                pad padVar = (pad) tLObject;
                gj7.w1(c3bVar.a).q4(padVar.users, false);
                gj7.w1(c3bVar.a).j4(padVar.chats, false);
                gj7.w1(c3bVar.a).i4(padVar.full_chat);
                if (padVar.full_chat.stargifts_available) {
                    xnaVar.run();
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, c3bVar.K0, c3bVar.getContext());
                alertDialog$Builder.a.V = ki6.M0(2131750140, null);
                alertDialog$Builder.a.X = ki6.M0(2131750141, null);
                h50.v(null, 2131747396, alertDialog$Builder, null);
                return;
            case 1:
                c3b c3bVar2 = (c3b) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                f7c f7cVar = (f7c) this.e;
                if (tL_error2 != null || !(tLObject2 instanceof ezc)) {
                    c3bVar2.i().g0(tL_error2, false);
                    return;
                }
                c3bVar2.o2 = true;
                c3bVar2.w3 = null;
                c3bVar2.Z0(f7cVar, (ezc) tLObject2, new lza(c3bVar2, (byte) 13));
                Utilities.d.b(new r0b((Object) c3bVar2, (Object) tLObject2, (byte) 2));
                return;
            case 2:
                c3b c3bVar3 = (c3b) this.b;
                xa7 xa7Var = (xa7) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.c;
                c3bVar3.p3 = true;
                c3bVar3.l2(xa7Var, null);
                c3bVar3.D2(0, true, null);
                lo4 lo4Var = c3bVar3.U1;
                if (lo4Var != null) {
                    lo4Var.c(true);
                }
                o5b.v(c3bVar3.a, false).L();
                f5b D = o5b.v(c3bVar3.a, false).D(b6f.h(c3bVar3.a).e(), false);
                if (D != null) {
                    D.m(arrayList2, starGift);
                    return;
                }
                return;
            case 3:
                b2b b2bVar = (b2b) this.b;
                TL_stars.StarGift starGift2 = (TL_stars.StarGift) this.d;
                ArrayList arrayList3 = (ArrayList) this.e;
                Runnable runnable = (Runnable) this.c;
                vo voVar = b2bVar.L;
                b2bVar.m0 = false;
                if (starGift2 != null) {
                    nm.h3(runnable);
                    return;
                }
                sa9 sa9Var = b2bVar.q0;
                if (sa9Var != null) {
                    sa9Var.d();
                    nm.i3(new u0b((byte) 1), 750L);
                }
                b2bVar.U.animate().alpha(0.0f).start();
                b2bVar.W.animate().alpha(1.0f).start();
                b2bVar.K.animate().alpha(1.0f).start();
                b2bVar.V.animate().alpha(0.0f).start();
                b2bVar.T.animate().alpha(1.0f).start();
                b2bVar.Q.setText(nm.X2(ki6.G(arrayList3.size(), "GiftCraftFailedText", new Object[0])));
                voVar.setText(ki6.M0(2131749661, null));
                voVar.setTranslationY(nm.M(6.0f));
                b2bVar.M.setAlpha(0.0f);
                if (b2bVar.S != null) {
                    int i4 = 0;
                    while (true) {
                        p45[] p45VarArr = b2bVar.S;
                        if (i4 < p45VarArr.length) {
                            nm.F2(p45VarArr[i4]);
                            i4++;
                        } else {
                            b2bVar.S = null;
                        }
                    }
                }
                b2bVar.S = new p45[arrayList3.size()];
                int i5 = 0;
                while (i5 < arrayList3.size()) {
                    TL_stars.StarGift starGift3 = (TL_stars.StarGift) arrayList3.get(i5);
                    p45 p45Var = new p45(b2bVar.d0, b2bVar.a, b2bVar.getContext());
                    p45Var.h(starGift3, false, false, false, false, true);
                    p45Var.y.setVisibility(8);
                    p45Var.setRibbonColor(-3065286);
                    cg0 cg0Var = p45Var.H;
                    FrameLayout.LayoutParams e = nqh.e(42, 42, 17);
                    p45Var.I = e;
                    cg0Var.setLayoutParams(e);
                    int i6 = i5 + 1;
                    boolean z2 = i6 >= arrayList3.size();
                    LinearLayout linearLayout = b2bVar.R;
                    b2bVar.S[i5] = p45Var;
                    linearLayout.addView(p45Var, nqh.q(74, 74, 0.0f, 51, 0, 0, z2 ? 0 : 6, 0));
                    i5 = i6;
                }
                return;
            case 4:
                l9b l9bVar = (l9b) this.b;
                dm1 dm1Var = (dm1) this.d;
                String str = (String) this.e;
                uy uyVar = (uy) this.c;
                z9b z9bVar = l9bVar.x;
                if (dm1Var != null) {
                    z9bVar.Y.p(str, dm1Var);
                    if (!uyVar.b && (i = uyVar.a) >= 0) {
                        View m = z9bVar.X.m(i);
                        if (m instanceof l9b) {
                            l9bVar.r.e = dm1Var;
                            l9b l9bVar2 = (l9b) m;
                            l9bVar2.b.x0.d(false, false);
                            l9bVar2.g(false);
                        }
                    }
                }
                z9bVar.k0();
                return;
            case 5:
                m9b m9bVar = (m9b) this.b;
                dm1 dm1Var2 = (dm1) this.d;
                String str2 = (String) this.e;
                v7f v7fVar = (v7f) this.c;
                m9bVar.k = false;
                m9bVar.d = dm1Var2;
                m9bVar.g = str2;
                k9b k9bVar = (k9b) v7fVar.run();
                if (k9bVar != null) {
                    k9bVar.e(m9bVar, true);
                    return;
                }
                return;
            case 6:
                mbb mbbVar = (mbb) this.b;
                TLObject tLObject3 = (TLObject) this.d;
                kbb kbbVar = (kbb) this.e;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                if (!(tLObject3 instanceof TLRPC.TL_messageMediaDocument)) {
                    mbbVar.i();
                    mbbVar.n(tL_error3);
                    return;
                } else {
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) tLObject3;
                    kbbVar.e = sy6.d0(tL_messageMediaDocument.document, kbbVar.c);
                    kbbVar.f = tL_messageMediaDocument;
                    mbbVar.b();
                    return;
                }
            case 7:
                mbb mbbVar2 = (mbb) this.b;
                ArrayList arrayList4 = (ArrayList) this.d;
                ni8 ni8Var = (ni8) this.e;
                jbb jbbVar = (jbb) this.c;
                mbbVar2.K = true;
                mbbVar2.L = (jbb[]) arrayList4.toArray(new jbb[0]);
                ni8Var.a(jbbVar);
                return;
            case 8:
                tcb tcbVar = (tcb) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                sy6 sy6Var = (sy6) this.e;
                tcbVar.Y1 = 0;
                if (tL_error4 != null) {
                    tcbVar.dismiss();
                    e eVar = tcbVar.E1;
                    if (eVar != null) {
                        emb.w(null, 2131754378, u41.b0(eVar), null);
                        return;
                    }
                    return;
                }
                vk8 vk8Var = new vk8(tcbVar, (byte) 3);
                vk8Var.addTarget(tcbVar.b);
                TransitionManager.beginDelayedTransition(tcbVar.c, vk8Var);
                tcbVar.q1.setVisibility(0);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject4;
                tcbVar.L1 = tL_messages_stickerSet;
                sy6Var.N1(tL_messages_stickerSet, false);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tcbVar.L1;
                if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.documents.isEmpty()) {
                    tcbVar.dismiss();
                    return;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = tcbVar.L1;
                tcbVar.a2 = (tL_messages_stickerSet3 == null || (stickerSet = tL_messages_stickerSet3.set) == null || stickerSet.masks) ? false : true;
                tcbVar.z0();
                sy6Var.t1(tcbVar.L1);
                tcbVar.R0();
                tcbVar.P0();
                tcbVar.O0();
                tcbVar.m1.f();
                return;
            case 9:
                oj8 oj8Var = (oj8) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                mxd mxdVar = (mxd) this.e;
                oj8Var.Y1 = 0;
                if (tL_error5 != null || !(tLObject5 instanceof Vector)) {
                    qk.c0(oj8Var.a, tL_error5, oj8Var.E1, mxdVar, new Object[0]);
                    oj8Var.dismiss();
                    return;
                }
                Vector vector = (Vector) tLObject5;
                if (vector.objects.isEmpty()) {
                    oj8Var.dismiss();
                    return;
                }
                if (vector.objects.size() == 1) {
                    rrc rrcVar = (rrc) vector.objects.get(0);
                    f8c f8cVar = new f8c();
                    oj8Var.O1 = f8cVar;
                    TLRPC.StickerSet stickerSet2 = rrcVar.set;
                    f8cVar.id = stickerSet2.id;
                    f8cVar.access_hash = stickerSet2.access_hash;
                    oj8Var.H0();
                    return;
                }
                ArrayList arrayList5 = new ArrayList();
                oj8Var.P1 = arrayList5;
                arrayList5.addAll(vector.objects);
                oj8Var.l1.setLayoutParams(nqh.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
                oj8Var.p1.setVisibility(8);
                oj8Var.C1[0].setVisibility(8);
                oj8Var.m1.f();
                return;
            case 10:
                sdb sdbVar = (sdb) this.b;
                TLObject tLObject6 = (TLObject) this.d;
                d8f d8fVar = (d8f) this.e;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.c;
                sdbVar.i = false;
                if (tLObject6 instanceof xrc) {
                    xdb a = xdb.a((xrc) tLObject6);
                    sdbVar.h.add(a);
                    sdbVar.g(true);
                    d8fVar.a(a);
                    return;
                }
                if (tL_error6 == null || (T = LaunchActivity.T()) == null) {
                    c = 0;
                } else {
                    c = 0;
                    u41.b0(T).g0(tL_error6, false);
                }
                yv7 f3 = yv7.f(sdbVar.a);
                Object[] objArr = new Object[2];
                objArr[c] = Long.valueOf(sdbVar.b);
                objArr[1] = sdbVar;
                f3.k(yv7.p3, objArr);
                return;
            case 11:
                int i7 = 2;
                int i8 = 5;
                int i9 = 3;
                int i10 = 4;
                wdb wdbVar = (wdb) this.b;
                ArrayList arrayList6 = (ArrayList) this.d;
                xl7 xl7Var = (xl7) this.e;
                ArrayList arrayList7 = (ArrayList) this.c;
                int i11 = wdbVar.f;
                StringBuilder sb = new StringBuilder("StoriesList ");
                byte b2 = wdbVar.e;
                sb.append((int) b2);
                sb.append("{");
                long j6 = wdbVar.d;
                sb.append(j6);
                sb.append("} saveCache {");
                sb.append(deb.k0(arrayList6));
                g59.r("}", sb);
                try {
                    SQLiteDatabase sQLiteDatabase = xl7Var.b;
                    SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("REPLACE INTO profile_stories VALUES(?, ?, ?, ?, ?, ?)");
                    try {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("DELETE FROM profile_stories_albums_links WHERE dialog_id = " + j6 + " AND album_id = " + i11).stepThis().dispose();
                        SQLitePreparedStatement executeFast2 = sQLiteDatabase.executeFast("REPLACE INTO profile_stories_albums_links VALUES(?, ?, ?, ?)");
                        int i12 = 0;
                        while (i12 < arrayList6.size()) {
                            try {
                                TL_stories.StoryItem storyItem = ((xa7) arrayList6.get(i12)).l;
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
                                    executeFast.bindInteger(i8, wdbVar.m.contains(Integer.valueOf(storyItem.id)) ? 1 : 0);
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
                                    xl7Var.p(th, b);
                                    nm.h3(new tdb(wdbVar, b));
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
                        xl7Var.p(th, b);
                        nm.h3(new tdb(wdbVar, b));
                        return;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    sQLitePreparedStatement = null;
                    sQLitePreparedStatement2 = null;
                }
                nm.h3(new tdb(wdbVar, b));
                return;
            case 12:
                kgb kgbVar = (kgb) this.b;
                String str3 = (String) this.d;
                int[][] iArr = (int[][]) this.e;
                d8f d8fVar2 = (d8f) this.c;
                kgbVar.getClass();
                daf dafVar = new daf();
                dafVar.K = true;
                dafVar.a0 = kgbVar.c1;
                dafVar.h = kgbVar.k0;
                dafVar.i = kgbVar.l0;
                dafVar.k = kgbVar.i0;
                dafVar.l = kgbVar.j0;
                File file = kgbVar.P0;
                dafVar.C = file == null ? null : file.getPath();
                File file2 = kgbVar.W0;
                dafVar.E = file2 == null ? null : file2.getPath();
                File file3 = kgbVar.X0;
                dafVar.F = file3 == null ? null : file3.getPath();
                File file4 = kgbVar.Y0;
                dafVar.G = file4 == null ? null : file4.getPath();
                int q = MediaController.q(dafVar.k, dafVar.l, dafVar.m, true);
                float f4 = 8.0f;
                if (!kgbVar.K || str3 == null || kgbVar.v()) {
                    i3 = 0;
                    File file5 = kgbVar.Z0;
                    if (file5 != null) {
                        dafVar.o = file5.getAbsolutePath();
                    } else {
                        dafVar.o = str3;
                    }
                    dafVar.J = true;
                    dafVar.M = kgbVar.S;
                    if (kgbVar.v()) {
                        int i13 = 0;
                        boolean z3 = false;
                        while (i13 < kgbVar.T.size()) {
                            kgb kgbVar2 = (kgb) kgbVar.T.get(i13);
                            if (kgbVar2.K) {
                                kgbVar2.k0 = Math.max(kgbVar2.k0, iArr[i13][1]);
                                kgbVar2.l0 = Math.max(kgbVar2.l0, iArr[i13][2]);
                                f2 = f4;
                                kgbVar2.h0 = Math.max(kgbVar2.h0, iArr[i13][4]);
                                z3 = true;
                            } else {
                                f2 = f4;
                            }
                            i13++;
                            f4 = f2;
                            z3 = z3;
                        }
                        f = f4;
                        ArrayList a2 = caf.a(kgbVar);
                        dafVar.N = a2;
                        if (z3) {
                            int size = a2.size();
                            int i14 = 0;
                            caf cafVar = null;
                            long j7 = 0;
                            while (i14 < size) {
                                Object obj = a2.get(i14);
                                i14++;
                                caf cafVar2 = (caf) obj;
                                long j8 = j7;
                                if (cafVar2.b) {
                                    long j9 = cafVar2.o;
                                    if (j9 > j8) {
                                        j7 = j9;
                                        cafVar = cafVar2;
                                    }
                                }
                                j7 = j8;
                            }
                            if (cafVar != null) {
                                float f5 = cafVar.o;
                                float f6 = cafVar.k;
                                float f7 = cafVar.j;
                                long j10 = (long) ((f6 - f7) * f5);
                                kgbVar.h0 = j10;
                                dafVar.w = j10;
                                dafVar.r = j10;
                                j = -(cafVar.f + ((long) (f7 * f5)));
                                cafVar.f = j;
                                ArrayList arrayList8 = dafVar.N;
                                int size2 = arrayList8.size();
                                int i15 = 0;
                                while (i15 < size2) {
                                    Object obj2 = arrayList8.get(i15);
                                    i15++;
                                    caf cafVar3 = (caf) obj2;
                                    if (cafVar3.b && cafVar3 != cafVar) {
                                        cafVar3.f += j;
                                    }
                                }
                                dafVar.a = -1L;
                                dafVar.b = -1L;
                                dafVar.u = true;
                                dafVar.j = -1;
                                dafVar.v = 1.0f;
                                dafVar.m = -1;
                                dafVar.n = 30;
                                dafVar.q = (long) (((kgbVar.h0 / 1000.0f) * q) / f);
                                dafVar.B = null;
                            }
                        } else {
                            long j11 = kgbVar.S0;
                            kgbVar.h0 = j11;
                            dafVar.w = j11;
                            dafVar.r = j11;
                        }
                    } else {
                        f = 8.0f;
                        if (kgbVar.o0 != null) {
                            long j12 = (long) ((kgbVar.t0 - kgbVar.s0) * kgbVar.q0);
                            kgbVar.h0 = j12;
                            dafVar.w = j12;
                            dafVar.r = j12;
                        } else if (kgbVar.y != null) {
                            long j13 = (long) ((kgbVar.F - kgbVar.E) * kgbVar.C);
                            kgbVar.h0 = j13;
                            dafVar.w = j13;
                            dafVar.r = j13;
                        } else {
                            long j14 = kgbVar.S0;
                            kgbVar.h0 = j14;
                            dafVar.w = j14;
                            dafVar.r = j14;
                        }
                    }
                    j = 0;
                    dafVar.a = -1L;
                    dafVar.b = -1L;
                    dafVar.u = true;
                    dafVar.j = -1;
                    dafVar.v = 1.0f;
                    dafVar.m = -1;
                    dafVar.n = 30;
                    dafVar.q = (long) (((kgbVar.h0 / 1000.0f) * q) / f);
                    dafVar.B = null;
                } else {
                    dafVar.o = str3;
                    dafVar.J = false;
                    i3 = 0;
                    dafVar.n = Math.min(59, iArr[0][7]);
                    int B = MediaController.B(str3);
                    if (B == -1) {
                        B = iArr[0][3];
                    }
                    dafVar.j = B;
                    if (B >= 1000000 || (arrayList = kgbVar.T0) == null || arrayList.isEmpty()) {
                        int i16 = dafVar.j;
                        if (i16 < 500000) {
                            dafVar.m = 2500000;
                            dafVar.j = -1;
                        } else {
                            dafVar.m = Utilities.j(i16, 3000000, 500000);
                        }
                    } else {
                        dafVar.m = 2000000;
                        dafVar.j = -1;
                    }
                    StringBuilder sb2 = new StringBuilder("story bitrate, original = ");
                    sb2.append(dafVar.j);
                    sb2.append(" => ");
                    h50.q(dafVar.m, sb2);
                    int i17 = iArr[0][4];
                    long j15 = i17;
                    kgbVar.h0 = j15;
                    dafVar.w = j15 * 1000;
                    float f8 = j15;
                    long j16 = ((long) (kgbVar.Z * f8)) * 1000;
                    dafVar.a = j16;
                    long j17 = ((long) (kgbVar.a0 * f8)) * 1000;
                    dafVar.b = j17;
                    dafVar.r = j17 - j16;
                    dafVar.v = kgbVar.P;
                    dafVar.u = kgbVar.Y;
                    dafVar.q = (long) ss6.d(i17 / 1000.0f, q, 8.0f, r2[5]);
                    dafVar.q = Math.max(kgbVar.L.length(), dafVar.q);
                    dafVar.B = kgbVar.a1;
                    File file6 = kgbVar.Q0;
                    dafVar.D = file6 == null ? null : file6.getPath();
                    j = 0;
                }
                dafVar.S = kgbVar.a;
                dafVar.U = kgbVar.z0;
                dafVar.T = kgbVar.y0;
                dafVar.c = -1L;
                nu6 nu6Var2 = kgbVar.m0;
                if (nu6Var2 != null) {
                    nu6Var = nu6Var2.clone();
                    dafVar.I = nu6Var;
                } else {
                    nu6Var = new nu6();
                    dafVar.I = nu6Var;
                }
                nu6Var.B = new Matrix();
                dafVar.I.B.set(kgbVar.n0);
                dafVar.H = kgbVar.T0;
                dafVar.Q = Integer.valueOf(kgbVar.A0);
                dafVar.R = Integer.valueOf(kgbVar.B0);
                dafVar.V = true;
                dafVar.L = kgbVar.d1;
                dafVar.b0.clear();
                if (kgbVar.v() && !kgbVar.Y) {
                    ArrayList arrayList9 = dafVar.N;
                    int size3 = arrayList9.size();
                    int i18 = i3;
                    while (i18 < size3) {
                        Object obj3 = arrayList9.get(i18);
                        i18++;
                        caf cafVar4 = (caf) obj3;
                        if (cafVar4.b && cafVar4.e > 0.0f && !cafVar4.c) {
                            MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo = new MediaCodecVideoConvertor.MixedSoundInfo(cafVar4.d);
                            mixedSoundInfo.volume = cafVar4.e;
                            float f9 = cafVar4.j;
                            float f10 = cafVar4.o;
                            mixedSoundInfo.audioOffset = ((long) (f9 * f10)) * 1000;
                            mixedSoundInfo.startTime = cafVar4.f * 1000;
                            mixedSoundInfo.duration = ((long) ((cafVar4.k - f9) * f10)) * 1000;
                            dafVar.b0.add(mixedSoundInfo);
                        }
                    }
                }
                File file7 = kgbVar.o0;
                if (file7 != null) {
                    MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo2 = new MediaCodecVideoConvertor.MixedSoundInfo(file7.getAbsolutePath());
                    mixedSoundInfo2.volume = kgbVar.u0;
                    float f11 = kgbVar.s0;
                    float f12 = kgbVar.q0;
                    long j18 = ((long) (f11 * f12)) * 1000;
                    mixedSoundInfo2.audioOffset = j18;
                    if (kgbVar.K) {
                        long j19 = ((long) (kgbVar.r0 - (kgbVar.Z * kgbVar.h0))) * 1000;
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
                    mixedSoundInfo2.duration = ((long) ((kgbVar.t0 - f11) * f12)) * 1000;
                    dafVar.b0.add(mixedSoundInfo2);
                }
                String str4 = kgbVar.y;
                if (str4 != null) {
                    MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo3 = new MediaCodecVideoConvertor.MixedSoundInfo(str4);
                    mixedSoundInfo3.volume = kgbVar.G;
                    float f13 = kgbVar.E;
                    float f14 = kgbVar.C;
                    long j21 = ((long) (f13 * f14)) * 1000;
                    mixedSoundInfo3.audioOffset = j21;
                    if (kgbVar.K) {
                        long j22 = ((long) (kgbVar.D - (kgbVar.Z * kgbVar.h0))) * 1000;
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
                    mixedSoundInfo3.duration = ((long) ((kgbVar.F - f13) * f14)) * 1000;
                    dafVar.b0.add(mixedSoundInfo3);
                }
                d8fVar2.a(dafVar);
                return;
            case 13:
                nfe nfeVar = (nfe) this.b;
                ze zeVar = (ze) this.e;
                TLObject tLObject7 = (TLObject) this.d;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.c;
                try {
                    zeVar.dismiss();
                } catch (Exception e2) {
                    tg4.g(e2, true);
                }
                if (emb.d(hqb.b, tLObject7)) {
                    gj7.w1(nfeVar.e).Q3(0);
                    return;
                }
                if (tL_error7 == null || tL_error7.code != -1000) {
                    String M0 = ki6.M0(2131751028, null);
                    if (tL_error7 != null) {
                        StringBuilder l = h50.l(M0, "\n");
                        l.append(tL_error7.text);
                        M0 = l.toString();
                    }
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(nfeVar.getContext());
                    String M02 = ki6.M0(R.string.AppName, null);
                    ze zeVar2 = alertDialog$Builder2.a;
                    zeVar2.V = M02;
                    zeVar2.X = M0;
                    h50.v(null, 2131747396, alertDialog$Builder2, null);
                    return;
                }
                return;
            case 14:
                TLObject tLObject8 = (TLObject) this.d;
                yie yieVar = (yie) this.b;
                zie zieVar = (zie) this.e;
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.c;
                aje.A--;
                if (tLObject8 instanceof TLRPC.TL_theme) {
                    TLRPC.TL_theme tL_theme2 = (TLRPC.TL_theme) tLObject8;
                    hsc hscVar = tL_theme2.settings.size() > 0 ? tL_theme2.settings.get(0) : null;
                    if (yieVar == null || hscVar == null) {
                        TLRPC.Document document = tL_theme2.document;
                        if (document != null && document.id != tL_theme.document.id) {
                            if (yieVar != null) {
                                yieVar.r = tL_theme2;
                            } else {
                                zieVar.J = tL_theme2;
                                zieVar.K = false;
                                zieVar.k0 = null;
                                zieVar.l0 = null;
                                yv7.f(zieVar.I).a(zieVar, yv7.a2);
                                yv7.f(zieVar.I).a(zieVar, yv7.b2);
                                og4 I = og4.I(zieVar.I);
                                TLRPC.TL_theme tL_theme3 = zieVar.J;
                                I.a0(tL_theme3.document, tL_theme3, 1, 1);
                            }
                        }
                    } else {
                        if (zie.a(yieVar, hscVar)) {
                            z = false;
                        } else {
                            zie.g(yieVar, hscVar);
                            zie zieVar2 = aje.I;
                            if (zieVar2 == zieVar && zieVar2.c0 == yieVar.a) {
                                aje.s1(false, false);
                                aje.H(a.b, false);
                                zie zieVar3 = aje.I;
                                aje.K1(zieVar3, aje.J == zieVar3, -1, null);
                            }
                            z = true;
                        }
                        s1d s1dVar = hscVar.wallpaper;
                        yieVar.q = (s1dVar == null || (t1dVar = s1dVar.settings) == null || !t1dVar.motion) ? false : true;
                        r9 = z;
                    }
                    if (aje.A != 0) {
                        aje.B = (int) (System.currentTimeMillis() / 1000);
                        aje.x1(r9, false);
                        return;
                    }
                    return;
                }
                r9 = false;
                if (aje.A != 0) {
                }
                break;
            case 15:
                ((a81) this.b).a(aje.T0((File) this.d, (String) this.e, (String[]) this.c));
                return;
            case 16:
                a();
                return;
            case 17:
                yye yyeVar = (yye) this.b;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.c;
                TLObject tLObject9 = (TLObject) this.d;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.e;
                am8 am8Var = yyeVar.x1;
                xye xyeVar = yyeVar.G1;
                yyeVar.k1 = null;
                if (tL_error8 != null && "TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error8.text)) {
                    yyeVar.Q0();
                    return;
                }
                if (tLObject9 instanceof ied) {
                    ied iedVar = (ied) tLObject9;
                    if (!iedVar.result.isEmpty() && iedVar.result.get(0) != null && iedVar.result.get(0).text != null) {
                        yyeVar.N1 = false;
                        TLRPC.TL_textWithEntities I0 = yye.I0(tL_textWithEntities, iedVar.result.get(0));
                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(I0.text);
                        xa7.b(valueOf, I0.entities, false, true, false, false, 0);
                        yyeVar.y1.setText(yyeVar.J0(valueOf));
                        xyeVar.D(am8Var);
                        return;
                    }
                }
                if (yyeVar.N1) {
                    yyeVar.dismiss();
                    yv7.e().k(yv7.Y4, 1, ki6.M0(2131743395, null));
                    return;
                }
                emb.w(null, 2131743395, new u41((FrameLayout) yyeVar.b, yyeVar.K0), null);
                uye uyeVar = yyeVar.v1.e;
                String str5 = yyeVar.u1;
                yyeVar.t1 = str5;
                uyeVar.setText(yye.G0(str5, null, null));
                xyeVar.D(am8Var);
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

    public /* synthetic */ k0b(uv7 uv7Var, TLRPC.TL_error tL_error, TLObject tLObject, Object obj, byte b) {
        this.a = b;
        this.b = uv7Var;
        this.c = tL_error;
        this.d = tLObject;
        this.e = obj;
    }

    public /* synthetic */ k0b(Context context, Runnable runnable, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 27;
        this.d = tLObject;
        this.c = tL_error;
        this.b = context;
        this.e = runnable;
    }

    public /* synthetic */ k0b(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = obj4;
    }

    public /* synthetic */ k0b(Object obj, Object obj2, TLObject tLObject, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.d = tLObject;
        this.c = obj3;
    }

    public /* synthetic */ k0b(TLObject tLObject, yie yieVar, zie zieVar, TLRPC.TL_theme tL_theme) {
        this.a = (byte) 14;
        this.d = tLObject;
        this.b = yieVar;
        this.e = zieVar;
        this.c = tL_theme;
    }
}
