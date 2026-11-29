// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.r;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class op9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ op9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int indexOf;
        int K;
        TLRPC.Message message;
        byte b = 5;
        byte b2 = 2;
        byte b3 = 0;
        r14 = false;
        boolean z = false;
        int i2 = 0;
        int i3 = 0;
        switch (this.a) {
            case 0:
                qp9 qp9Var = (qp9) this.b;
                TLRPC.Document document = (TLRPC.Document) this.c;
                ad4.G(qp9Var.c).X(document, document, 0, 0);
                return;
            case 1:
                rp9 rp9Var = (rp9) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                int i4 = rp9Var.a;
                if (tL_error.text.equals("RINGTONE_DURATION_TOO_LONG")) {
                    op7.e().k(op7.S4, 4, nd6.a0("TooLongError", null, 2131743663, new Object[0]), nd6.a0("ErrorRingtoneDurationTooLong", null, 2131751037, Integer.valueOf(ye7.t1(i4).m4.a1.f())));
                    return;
                } else if (tL_error.text.equals("RINGTONE_SIZE_TOO_BIG")) {
                    op7.e().k(op7.S4, 4, nd6.a0("TooLargeError", null, 2131743664, new Object[0]), nd6.a0("ErrorRingtoneSizeTooBig", null, 2131751035, Integer.valueOf(ye7.t1(i4).m4.Z0.f() / 1024)));
                    return;
                } else {
                    op7.e().k(op7.S4, 4, nd6.a0("InvalidFormatError", null, 2131748903, new Object[0]), nd6.M0(2131751036, null));
                    return;
                }
            case 2:
                ((iq9) this.b).Y((ur9) this.c);
                return;
            case 3:
                iq9 iq9Var = (iq9) this.b;
                HandlerThread handlerThread = (HandlerThread) this.c;
                iq9Var.f();
                lq9 lq9Var = iq9Var.w;
                if (lq9Var != null) {
                    long p = lq9Var.p();
                    rq9 rq9Var = iq9Var.v;
                    if (rq9Var != null && p != Long.MAX_VALUE) {
                        rq9Var.q = Math.max(0L, p) * 1000;
                        Handler handler = rq9Var.u;
                        if (handler != null) {
                            handler.removeCallbacks(rq9Var.y0);
                        }
                    }
                }
                iq9Var.j();
                lq9 lq9Var2 = iq9Var.w;
                if (lq9Var2 != null) {
                    lq9Var2.u();
                    iq9Var.w = null;
                }
                if (iq9Var.w0 <= 0) {
                    handlerThread.quitSafely();
                    return;
                }
                iq9Var.j.b("release waits for camera open results: pending=" + iq9Var.w0);
                iq9Var.x0 = handlerThread;
                return;
            case 4:
                rq9 rq9Var2 = (rq9) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                rq9Var2.getClass();
                try {
                    try {
                        rq9Var2.f();
                        rq9Var2.r0 = true;
                    } catch (RuntimeException e) {
                        rq9Var2.x0 = e;
                        rq9Var2.i();
                    }
                    return;
                } finally {
                    countDownLatch.countDown();
                }
            case 5:
                zc1 zc1Var = (zc1) this.b;
                hs9 hs9Var = (hs9) this.c;
                hr9 hr9Var = zc1Var.a;
                if (hs9Var.getWidth() <= 0) {
                    hr9Var.animate().scaleX(0.0f).scaleY(1.0f).withEndAction(new j89(zc1Var, (byte) 18)).start();
                    return;
                }
                float width = hs9Var.getWidth() / hr9Var.getWidth();
                ValueAnimator valueAnimator = zc1Var.x;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                zc1Var.x = ValueAnimator.ofFloat(0.0f, 1.0f);
                zc1Var.x.addUpdateListener(new an(zc1Var, hr9Var.getScaleX(), width, ((hs9Var.getWidth() / 2.0f) + hs9Var.getX()) - ((hr9Var.getWidth() / 2.0f) + hr9Var.getX()), ((hs9Var.getHeight() / 2.0f) + hs9Var.getY()) - ((hr9Var.getHeight() / 2.0f) + hr9Var.getY()), (byte) 4));
                zc1Var.x.addListener(new gg8((Object) zc1Var, (Object) hs9Var, (byte) 12));
                zc1Var.x.setDuration(320L);
                zc1Var.x.setInterpolator(r53.h);
                zc1Var.w = hs9Var;
                zc1Var.x.start();
                return;
            case 6:
                et8 et8Var = (et8) this.b;
                ur9 ur9Var = (ur9) this.c;
                bs9 bs9Var = (bs9) et8Var.b;
                bs9Var.S++;
                bs9Var.z = true;
                bs9Var.m.b("camera switch started: target=" + ur9Var);
                r rVar = (r) bs9Var.d.b;
                FrameLayout frameLayout = rVar.y;
                rVar.v0++;
                ValueAnimator valueAnimator2 = rVar.e0;
                if (valueAnimator2 != null) {
                    valueAnimator2.removeAllListeners();
                    rVar.e0.cancel();
                    rVar.e0 = null;
                }
                rVar.q0 = true;
                rVar.r0 = false;
                rVar.s0 = false;
                rVar.t0 = false;
                rVar.u0 = SystemClock.elapsedRealtime();
                os5 os5Var = rVar.F;
                rVar.t(false);
                Bitmap bitmap = rVar.w0;
                if (bitmap != null) {
                    os5Var.setImageBitmap(bitmap);
                    rVar.p0 = true;
                    os5Var.animate().cancel();
                    os5Var.setAlpha(1.0f);
                }
                frameLayout.animate().cancel();
                frameLayout.setRotationY(0.0f);
                frameLayout.setCameraDistance(frameLayout.getMeasuredHeight() * 8.0f);
                int i5 = rVar.v0;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                rVar.e0 = ofFloat;
                ofFloat.setDuration(580L);
                rVar.e0.setInterpolator(r53.h);
                rVar.e0.addUpdateListener(new cy0(rVar, i5, b2));
                rVar.e0.addListener(new eo(rVar, i5, b));
                rVar.e0.start();
                fd4.b("RoundVideo camera flip started: facing=" + ur9Var + ", minimumDurationMs=580");
                rVar.z();
                bs9Var.o();
                return;
            case 7:
                vs9 vs9Var = (vs9) this.b;
                NativeInstance nativeInstance = (NativeInstance) this.c;
                if (vs9Var.w || vs9Var.P != nativeInstance) {
                    return;
                }
                fd4.b("[LivePlayer] broadcast asks to rejoin");
                vs9Var.Z = true;
                vs9Var.P.resetGroupInstance(true, false);
                return;
            case 8:
                vs9 vs9Var2 = (vs9) this.b;
                vs9Var2.a0 = (String) this.c;
                vs9Var2.N();
                return;
            case 9:
                us9 us9Var = (us9) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                vs9 vs9Var3 = us9Var.a;
                if (vs9Var3.w) {
                    return;
                }
                if (arrayList.isEmpty()) {
                    vs9Var3.C(true);
                    return;
                }
                if (vs9Var3.y == null) {
                    TLRPC.TL_groupCallParticipant tL_groupCallParticipant = new TLRPC.TL_groupCallParticipant();
                    vs9Var3.y = tL_groupCallParticipant;
                    tL_groupCallParticipant.peer = ye7.t1(vs9Var3.e).z1(vs9Var3.b);
                    vs9Var3.y.video = new TLRPC.TL_groupCallParticipantVideo();
                    TLRPC.TL_groupCallParticipantVideoSourceGroup tL_groupCallParticipantVideoSourceGroup = new TLRPC.TL_groupCallParticipantVideoSourceGroup();
                    tL_groupCallParticipantVideoSourceGroup.semantics = "SIM";
                    int size = arrayList.size();
                    while (b3 < size) {
                        tL_groupCallParticipantVideoSourceGroup.sources.add(Integer.valueOf(((TL_phone.TL_groupCallStreamChannel) arrayList.get(b3)).channel));
                        b3++;
                    }
                    vs9Var3.y.video.source_groups.add(tL_groupCallParticipantVideoSourceGroup);
                    TLRPC.GroupCallParticipant groupCallParticipant = vs9Var3.y;
                    groupCallParticipant.video.endpoint = "unified";
                    groupCallParticipant.videoEndpoint = "unified";
                    return;
                }
                return;
            case 10:
                ct9 ct9Var = (ct9) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                if (ct9Var.w || !ct9Var.P) {
                    return;
                }
                fd4.b("[LivePlayer] rejoin failed: " + tL_error2.text);
                ct9Var.K();
                return;
            case 11:
                at9 at9Var = (at9) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                ct9 ct9Var2 = at9Var.a;
                if (ct9Var2.w) {
                    return;
                }
                if (arrayList2.isEmpty()) {
                    ct9Var2.C(true);
                    return;
                }
                ct9Var2.C(false);
                if (ct9Var2.y == null) {
                    TLRPC.TL_groupCallParticipant tL_groupCallParticipant2 = new TLRPC.TL_groupCallParticipant();
                    ct9Var2.y = tL_groupCallParticipant2;
                    tL_groupCallParticipant2.peer = ye7.t1(ct9Var2.e).z1(ct9Var2.b);
                    ct9Var2.y.video = new TLRPC.TL_groupCallParticipantVideo();
                    TLRPC.TL_groupCallParticipantVideoSourceGroup tL_groupCallParticipantVideoSourceGroup2 = new TLRPC.TL_groupCallParticipantVideoSourceGroup();
                    tL_groupCallParticipantVideoSourceGroup2.semantics = "SIM";
                    int size2 = arrayList2.size();
                    while (i3 < size2) {
                        Object obj = arrayList2.get(i3);
                        i3++;
                        tL_groupCallParticipantVideoSourceGroup2.sources.add(Integer.valueOf(((TL_phone.TL_groupCallStreamChannel) obj).channel));
                    }
                    ct9Var2.y.video.source_groups.add(tL_groupCallParticipantVideoSourceGroup2);
                    TLRPC.GroupCallParticipant groupCallParticipant2 = ct9Var2.y;
                    groupCallParticipant2.video.endpoint = "unified";
                    groupCallParticipant2.videoEndpoint = "unified";
                    return;
                }
                return;
            case 12:
                gw9 gw9Var = (gw9) this.b;
                try {
                    SQLitePreparedStatement executeFast = ((nh7) this.c).b.executeFast("DELETE FROM saved_dialogs WHERE forumChatId = ?");
                    executeFast.requery();
                    executeFast.bindLong(1, 0L);
                    executeFast.step();
                    executeFast.dispose();
                } catch (Exception e2) {
                    fd4.g(e2, true);
                }
                hm.c3(new ew9(gw9Var, b3));
                return;
            case 13:
                dy9 dy9Var = (dy9) this.b;
                String str = (String) this.c;
                dy9Var.J = str;
                if (dy9Var.r) {
                    dy9Var.f.g(str, true, false, dy9Var.s, dy9Var.w, dy9Var.y, dy9Var.x, -1, 1);
                }
                int i6 = aec.t0;
                ArrayList arrayList3 = new ArrayList(rw2.r(i6).f0);
                dy9Var.E = true;
                int i7 = dy9Var.G;
                dy9Var.G = i7 + 1;
                dy9Var.F = i7;
                dy9Var.f();
                Utilities.g.c(new h01((Object) dy9Var, (Object) str, i7, (Object) arrayList3, i6, (byte) 8));
                return;
            case 14:
                ky9 ky9Var = (ky9) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                int i8 = ky9Var.m;
                try {
                    nh7.a0(i8).b.beginTransaction();
                    SQLitePreparedStatement executeFast2 = nh7.a0(i8).b.executeFast("REPLACE INTO hashtag_recent_v2 VALUES(?, ?)");
                    while (true) {
                        if (i2 < arrayList4.size() && i2 != 100) {
                            iy9 iy9Var = (iy9) arrayList4.get(i2);
                            executeFast2.requery();
                            executeFast2.bindString(1, iy9Var.a);
                            executeFast2.bindInteger(2, iy9Var.b);
                            executeFast2.step();
                            i2++;
                        }
                    }
                    executeFast2.dispose();
                    if (arrayList4.size() > 100) {
                        SQLitePreparedStatement executeFast3 = nh7.a0(i8).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE id = ?");
                        for (i = 100; i < arrayList4.size(); i++) {
                            executeFast3.requery();
                            executeFast3.bindString(1, ((iy9) arrayList4.get(i)).a);
                            executeFast3.step();
                        }
                        executeFast3.dispose();
                    }
                    nh7.a0(i8).b.commitTransaction();
                    return;
                } catch (Exception e3) {
                    fd4.g(e3, true);
                    return;
                }
            case 15:
                a0a a0aVar = (a0a) this.b;
                TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) this.c;
                ArrayList arrayList5 = a0aVar.L;
                if (arrayList5.isEmpty() || (indexOf = arrayList5.indexOf(tL_sponsoredPeer)) < 0 || (K = a0aVar.K()) >= a0aVar.b()) {
                    return;
                }
                arrayList5.remove(indexOf);
                a0aVar.s(K + 1 + indexOf);
                int size3 = a0aVar.k0.e.size();
                int size4 = arrayList5.size();
                if (a0aVar.H0) {
                    size3 = Math.min(3, size3);
                }
                if (size4 + size3 <= 0) {
                    a0aVar.s(K);
                    return;
                }
                return;
            case 16:
                a0a a0aVar2 = (a0a) this.b;
                bl3 bl3Var = (bl3) this.c;
                a0aVar2.S();
                d41.b0(bl3Var).c(nd6.M0(2131754481, null)).j();
                return;
            case 17:
                p0a p0aVar = (p0a) this.b;
                TLRPC.Message message2 = (TLRPC.Message) this.c;
                message2.send_state = 2;
                p0aVar.getNotificationCenter().k(23, Integer.valueOf(message2.id));
                p0aVar.getSendMessagesHelper().c0(message2.id);
                p0aVar.getSendMessagesHelper().h0(message2.id, false);
                return;
            case 18:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
                pf8 pf8Var = (pf8) this.c;
                secretMediaViewer.L = false;
                pf8Var.a.v0(false, true);
                return;
            case 19:
                ((SecretMediaViewer) ((do4) this.b).c).i((File) this.c);
                return;
            case 20:
                ((l1a) this.b).sendAccessibilityEvent((View) this.c, 4);
                return;
            case 21:
                g4a g4aVar = (g4a) this.b;
                e eVar = (e) this.c;
                g4aVar.v(null, false, false);
                eVar.presentFragment(new StickersActivity(5, g4aVar.M0));
                v3a v3aVar = g4aVar.V1;
                if (v3aVar != null) {
                    v3aVar.run();
                    return;
                }
                return;
            case 22:
                k4a k4aVar = (k4a) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList6 = k4aVar.X1;
                k4aVar.p2 = false;
                k4aVar.o2 = false;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    ye7.t1(k4aVar.a).k4(messages_messages.users, false);
                    ye7.t1(k4aVar.a).d4(messages_messages.chats, false);
                    ArrayList<TLRPC.Message> arrayList7 = messages_messages.messages;
                    int size5 = arrayList7.size();
                    int i9 = 0;
                    while (i9 < size5) {
                        TLRPC.Message message3 = arrayList7.get(i9);
                        i9++;
                        arrayList6.add(new s67(k4aVar.a, message3, false, true));
                    }
                    if ((messages_messages instanceof TLRPC.TL_messages_messagesSlice) && arrayList6.size() < messages_messages.count) {
                        z = true;
                    }
                    k4aVar.n2 = z;
                    k4aVar.m2 = messages_messages.next_rate;
                } else {
                    k4aVar.n2 = false;
                    k4aVar.m2 = 0;
                }
                k4aVar.j2.O(true);
                return;
            case 23:
                k4a k4aVar2 = (k4a) this.b;
                ArrayList arrayList8 = (ArrayList) this.c;
                k4aVar2.E2 = false;
                k4aVar2.W1.addAll(arrayList8);
                k4aVar2.j2.O(true);
                return;
            case 24:
                e6a e6aVar = (e6a) this.b;
                String str2 = (String) this.c;
                e6aVar.f = null;
                r6a r6aVar = e6aVar.h;
                r6aVar.R = false;
                r6aVar.P.c = str2.toLowerCase();
                r6aVar.e();
                return;
            case 25:
                jaa jaaVar = (jaa) this.b;
                TLRPC.TL_updateShortSentMessage tL_updateShortSentMessage = (TLRPC.TL_updateShortSentMessage) this.c;
                jaaVar.getMessagesController().X3(tL_updateShortSentMessage.pts, tL_updateShortSentMessage.date, tL_updateShortSentMessage.pts_count);
                return;
            case 26:
                jaa jaaVar2 = (jaa) this.b;
                s67 s67Var = (s67) this.c;
                if (s67Var == null || (message = s67Var.k) == null) {
                    return;
                }
                message.reqId = 0;
                if (message.send_state == 3) {
                    message.send_state = 0;
                    jaaVar2.getNotificationCenter().k(50, Long.valueOf(s67.B0(s67Var.k)), te4.t(s67Var));
                    return;
                }
                return;
            case 27:
                y9a y9aVar = (y9a) this.b;
                String str3 = (String) this.c;
                aaa aaaVar = y9aVar.b;
                HashSet hashSet = aaaVar.c;
                hashSet.remove(str3);
                jaa jaaVar3 = aaaVar.q;
                jaaVar3.getNotificationCenter().k(op7.v1, Long.valueOf(aaaVar.j));
                if (hashSet.isEmpty()) {
                    TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport = new TLRPC.TL_messages_startHistoryImport();
                    tL_messages_startHistoryImport.peer = aaaVar.g;
                    tL_messages_startHistoryImport.import_id = aaaVar.k;
                    jaaVar3.getConnectionsManager().sendRequest(tL_messages_startHistoryImport, new z9a(aaaVar, tL_messages_startHistoryImport));
                    return;
                }
                return;
            case 28:
                eaa eaaVar = (eaa) this.b;
                String str4 = (String) this.c;
                HashMap hashMap = eaaVar.a;
                hashMap.remove(str4);
                eaaVar.o.getNotificationCenter().k(op7.w1, eaaVar.e);
                if (hashMap.isEmpty()) {
                    eaaVar.b();
                    return;
                }
                return;
            default:
                uaa uaaVar = (uaa) this.b;
                zv1 zv1Var = (zv1) this.c;
                if (zv1Var != null) {
                    zv1Var.presentFragment(new PremiumPreviewFragment(0, "select_sender"));
                    uaaVar.dismiss();
                    return;
                }
                return;
        }
    }
}
