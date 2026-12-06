// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class pg2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ pg2(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        int i;
        qv1 qv1Var = (qv1) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        gw1 gw1Var = qv1Var.a;
        i = ((e) gw1Var).currentAccount;
        xj.q0(vea.B(i).p0(arrayList, this.b, false, false, true, 0, 0, null, -1, 0L, gw1Var.j7(), gw1Var.y5), null, gw1Var);
    }

    private final void b() {
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
        rz1 rz1Var = (rz1) this.d;
        int i = ChatActivityEnterView.W7;
        rz1Var.run();
        n7f.c(chatActivityEnterView.R, this.b);
    }

    private final void c() {
        b32 b32Var = (b32) this.c;
        in6 I = xj.I(b32Var.getContext(), this.b, new d12(b32Var, (byte) 17), (nvb) this.d);
        b32Var.n1 = I != null ? (qy0) I.a : null;
    }

    private final void d() {
        r72 r72Var;
        t72 t72Var = (t72) this.c;
        r72 r72Var2 = (r72) this.d;
        u72 u72Var = t72Var.Q;
        if (!u72Var.K.J1 && t72Var.E == this.b && (r72Var = t72Var.G) == r72Var2) {
            u72Var.V = r72Var;
            u72Var.b0 = r72Var.a.a;
            u72Var.W = false;
            t72Var.H = 0.0f;
            t72Var.invalidate();
            ValueAnimator valueAnimator = u72Var.a0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            u72Var.a0 = ofFloat;
            ofFloat.addUpdateListener(new p72(t72Var, (byte) 1));
            u72Var.a0.setDuration(200L);
            u72Var.a0.start();
            r72 r72Var3 = u72Var.V;
            RectF e = r72Var3.e(r72Var3.c());
            RectF b = u72Var.V.b();
            u72Var.S = (((u72Var.P - e.left) / e.width()) + 0.5f) / 2.0f;
            u72Var.R = (u72Var.Q - e.top) / e.height();
            u72Var.T = b.width();
            u72Var.U = b.height();
            try {
                u72Var.performHapticFeedback(0, 2);
            } catch (Exception unused) {
            }
        }
    }

    private final void e() {
        wh2 wh2Var = (wh2) this.c;
        TLRPC.User user = (TLRPC.User) this.d;
        wh2Var.getMessagesController().d0(wh2Var.N, user);
        wh2Var.z0(this.b);
        if (wh2Var.n == null || user == null || !h41.a(wh2Var)) {
            return;
        }
        h41.D(wh2Var, user, wh2Var.n.title).j();
    }

    private final void f() {
        boolean z;
        boolean z2;
        boolean z3;
        ti3 ti3Var = (ti3) this.c;
        si3 si3Var = (si3) this.d;
        vdb vdbVar = ti3Var.s;
        ArrayList arrayList = ti3Var.y;
        xl3 xl3Var = ti3Var.f0;
        if (xl3Var == null || xl3Var.getParentActivity() == null) {
            return;
        }
        int i = si3Var.b;
        ArrayList arrayList2 = new ArrayList();
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                z = true;
                break;
            }
            long j = ((qi3) arrayList.get(i2)).c;
            if (j != uic.h(ti3Var.f).n && vdbVar.K(j)) {
                z = false;
                break;
            }
            i2++;
        }
        if (si3Var.G && (!z || arrayList.size() == 1)) {
            arrayList2.add(Long.valueOf(si3Var.F));
            z3 = false;
            z2 = true;
        } else if (si3Var.G || !vdbVar.K(si3Var.F)) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (vdbVar.J(((qi3) arrayList.get(i3)).c)) {
                    arrayList2.add(Long.valueOf(((qi3) arrayList.get(i3)).c));
                } else if (i3 <= i) {
                    i--;
                }
            }
            z2 = false;
            z3 = false;
        } else {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                long j2 = ((qi3) arrayList.get(i4)).c;
                if (!si3Var.G && vdbVar.K(j2)) {
                    arrayList2.add(Long.valueOf(j2));
                }
                if (j2 == si3Var.F) {
                    i = arrayList2.size() - 1;
                }
            }
            z2 = false;
            z3 = true;
        }
        dkb orCreateStoryViewer = xl3Var.getOrCreateStoryViewer();
        orCreateStoryViewer.s(new bu((Object) ti3Var, this.b, (byte) 13));
        Context context = ti3Var.getContext();
        deb a = deb.a(ti3Var.h);
        a.e = new x51((byte) 4, ti3Var, z2);
        a.f = ti3Var.b == 1;
        a.h = z3;
        a.n = z2;
        a.r = true;
        orCreateStoryViewer.K(context, null, arrayList2, i, null, null, a, false);
    }

    private final void g() {
        xl3 xl3Var = (xl3) this.c;
        q40 q40Var = (q40) this.d;
        if (xl3Var.H.bot_admin_rights == null) {
            q40Var.run();
        } else {
            xl3Var.getMessagesController().e5(-this.b, xl3Var.getMessagesController().X1(Long.valueOf(xl3Var.I)), xl3Var.H.bot_admin_rights, null, false, xl3Var, true, true, null, q40Var, new yv2(q40Var, (byte) 23));
        }
    }

    private final void h() {
        w15 w15Var = (w15) this.c;
        mkc mkcVar = (mkc) this.d;
        e S = LaunchActivity.S();
        if (S == null) {
            return;
        }
        w15Var.dismiss();
        if (mkcVar != null) {
            mkcVar.a(Boolean.FALSE);
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.b);
        bundle.putBoolean("open_gifts", true);
        S.presentFragment(new ProfileActivity(bundle, null));
    }

    private final void i() {
        td5 td5Var = (td5) this.c;
        TLRPC.Updates updates = (TLRPC.Updates) this.d;
        td5Var.getClass();
        TLRPC.Update update = updates.update;
        int i = 0;
        if (update instanceof TL_update.TL_updateNewMessage) {
            TLRPC.Message message = ((TL_update.TL_updateNewMessage) update).message;
            if (message != null && (message.action instanceof TLRPC.TL_messageActionConferenceCall)) {
                i = message.id;
            }
        } else if (update instanceof TL_update.TL_updateMessageID) {
            i = ((TL_update.TL_updateMessageID) update).id;
        } else if (updates.updates != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= updates.updates.size()) {
                    break;
                }
                TLRPC.Update update2 = updates.updates.get(i2);
                if (update2 instanceof TL_update.TL_updateNewMessage) {
                    TLRPC.Message message2 = ((TL_update.TL_updateNewMessage) update2).message;
                    if (message2 != null && (message2.action instanceof TLRPC.TL_messageActionConferenceCall)) {
                        i = message2.id;
                        break;
                    }
                    i2++;
                } else {
                    if (update2 instanceof TL_update.TL_updateMessageID) {
                        i = ((TL_update.TL_updateMessageID) update2).id;
                        break;
                    }
                    i2++;
                }
            }
        }
        qe2 qe2Var = td5Var.P2;
        if (qe2Var == null || i == 0) {
            return;
        }
        HashMap hashMap = qe2Var.k;
        Long valueOf = Long.valueOf(this.b);
        pe2 pe2Var = new pe2();
        pe2Var.a = i;
        pe2Var.b = true;
        pe2Var.c = System.currentTimeMillis();
        hashMap.put(valueOf, pe2Var);
        td5Var.y0(true);
    }

    private final void j() {
        ((u06) this.c).Jd(this.b, (TLRPC.Chat) this.d);
    }

    private final void k() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        Long l = (Long) this.d;
        e S = LaunchActivity.S();
        if (S != null) {
            gw1 ga = gw1.ga(l.longValue());
            S.presentFragment(ga);
            TLRPC.Chat M0 = qh7.s1(launchActivity.P).M0(Long.valueOf(-l.longValue()));
            if (M0 != null) {
                ul.f3(new k56(ga, this.b, M0, (byte) 0), 250L);
            }
        }
    }

    private final void l() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        v56 v56Var = (v56) this.d;
        String str = LaunchActivity.C1;
        ul.e3(new dx5(launchActivity, gk7.a0(launchActivity.P).i0(this.b), v56Var, (byte) 10));
    }

    private final void m() {
        lh6 lh6Var = (lh6) this.c;
        TLObject tLObject = (TLObject) this.d;
        if (lh6Var.F != null) {
            TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
            byte b = 0;
            int i = 0;
            while (i < messages_messages.messages.size()) {
                if (!(messages_messages.messages.get(i).media instanceof TLRPC.TL_messageMediaGeoLive)) {
                    messages_messages.messages.remove(i);
                    i--;
                }
                i++;
            }
            lh6Var.getMessagesStorage().o1(messages_messages.users, messages_messages.chats, true, true);
            lh6Var.getMessagesController().k4(messages_messages.users, false);
            lh6Var.getMessagesController().d4(messages_messages.chats, false);
            qm6 qm6Var = lh6Var.getLocationController().c;
            ArrayList<TLRPC.Message> arrayList = messages_messages.messages;
            long j = this.b;
            qm6Var.k(j, arrayList);
            lh6Var.getNotificationCenter().k(yt7.K4, Long.valueOf(j));
            lh6Var.k0(messages_messages.messages);
            lh6Var.getLocationController().j(lh6Var.m0);
            if (lh6Var.Q0 == null) {
                ug6 ug6Var = new ug6(lh6Var, b);
                lh6Var.Q0 = ug6Var;
                ul.f3(ug6Var, 5000L);
            }
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    @Override // java.lang.Runnable
    public final void run() {
        /*
            Method dump skipped, instructions count: 1950
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pg2.run():void");
    }

    public /* synthetic */ pg2(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
