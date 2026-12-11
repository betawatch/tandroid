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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class sg2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ sg2(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        int i;
        rv1 rv1Var = (rv1) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        hw1 hw1Var = rv1Var.a;
        i = ((e) hw1Var).currentAccount;
        ck.q0(ifa.B(i).p0(arrayList, this.b, false, false, true, 0, 0, null, -1, 0L, hw1Var.k7(), hw1Var.y5), null, hw1Var);
    }

    private final void b() {
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
        rz1 rz1Var = (rz1) this.d;
        int i = ChatActivityEnterView.W7;
        rz1Var.run();
        a8f.c(chatActivityEnterView.R, this.b);
    }

    private final void c() {
        b32 b32Var = (b32) this.c;
        xhd I = ck.I(b32Var.getContext(), this.b, new e12(b32Var, (byte) 17), (ewb) this.d);
        b32Var.n1 = I != null ? (vy0) I.a : null;
    }

    private final void d() {
        s72 s72Var;
        u72 u72Var = (u72) this.c;
        s72 s72Var2 = (s72) this.d;
        v72 v72Var = u72Var.Q;
        if (!v72Var.K.J1 && u72Var.E == this.b && (s72Var = u72Var.G) == s72Var2) {
            v72Var.V = s72Var;
            v72Var.b0 = s72Var.a.a;
            v72Var.W = false;
            u72Var.H = 0.0f;
            u72Var.invalidate();
            ValueAnimator valueAnimator = v72Var.a0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            v72Var.a0 = ofFloat;
            ofFloat.addUpdateListener(new q72(u72Var, (byte) 1));
            v72Var.a0.setDuration(200L);
            v72Var.a0.start();
            s72 s72Var3 = v72Var.V;
            RectF e = s72Var3.e(s72Var3.c());
            RectF b = v72Var.V.b();
            v72Var.S = (((v72Var.P - e.left) / e.width()) + 0.5f) / 2.0f;
            v72Var.R = (v72Var.Q - e.top) / e.height();
            v72Var.T = b.width();
            v72Var.U = b.height();
            try {
                v72Var.performHapticFeedback(0, 2);
            } catch (Exception unused) {
            }
        }
    }

    private final void e() {
        zh2 zh2Var = (zh2) this.c;
        TLRPC.User user = (TLRPC.User) this.d;
        zh2Var.getMessagesController().d0(zh2Var.N, user);
        zh2Var.A0(this.b);
        if (zh2Var.n == null || user == null || !m41.a(zh2Var)) {
            return;
        }
        m41.D(zh2Var, user, zh2Var.n.title).j();
    }

    private final void f() {
        boolean z;
        boolean z2;
        boolean z3;
        yi3 yi3Var = (yi3) this.c;
        xi3 xi3Var = (xi3) this.d;
        meb mebVar = yi3Var.s;
        ArrayList arrayList = yi3Var.y;
        am3 am3Var = yi3Var.f0;
        if (am3Var == null || am3Var.getParentActivity() == null) {
            return;
        }
        int i = xi3Var.b;
        ArrayList arrayList2 = new ArrayList();
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                z = true;
                break;
            }
            long j = ((vi3) arrayList.get(i2)).c;
            if (j != djc.h(yi3Var.f).n && mebVar.K(j)) {
                z = false;
                break;
            }
            i2++;
        }
        if (xi3Var.G && (!z || arrayList.size() == 1)) {
            arrayList2.add(Long.valueOf(xi3Var.F));
            z3 = false;
            z2 = true;
        } else if (xi3Var.G || !mebVar.K(xi3Var.F)) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (mebVar.J(((vi3) arrayList.get(i3)).c)) {
                    arrayList2.add(Long.valueOf(((vi3) arrayList.get(i3)).c));
                } else if (i3 <= i) {
                    i--;
                }
            }
            z2 = false;
            z3 = false;
        } else {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                long j2 = ((vi3) arrayList.get(i4)).c;
                if (!xi3Var.G && mebVar.K(j2)) {
                    arrayList2.add(Long.valueOf(j2));
                }
                if (j2 == xi3Var.F) {
                    i = arrayList2.size() - 1;
                }
            }
            z2 = false;
            z3 = true;
        }
        ukb orCreateStoryViewer = am3Var.getOrCreateStoryViewer();
        orCreateStoryViewer.s(new gu((Object) yi3Var, this.b, (byte) 13));
        Context context = yi3Var.getContext();
        ueb a = ueb.a(yi3Var.h);
        a.e = new c61((byte) 4, yi3Var, z2);
        a.f = yi3Var.b == 1;
        a.h = z3;
        a.n = z2;
        a.r = true;
        orCreateStoryViewer.K(context, null, arrayList2, i, null, null, a, false);
    }

    private final void g() {
        am3 am3Var = (am3) this.c;
        v40 v40Var = (v40) this.d;
        if (am3Var.H.bot_admin_rights == null) {
            v40Var.run();
        } else {
            am3Var.getMessagesController().e5(-this.b, am3Var.getMessagesController().X1(Long.valueOf(am3Var.I)), am3Var.H.bot_admin_rights, null, false, am3Var, true, true, null, v40Var, new lv2(v40Var, (byte) 24));
        }
    }

    private final void h() {
        a35 a35Var = (a35) this.c;
        xkc xkcVar = (xkc) this.d;
        e S = LaunchActivity.S();
        if (S == null) {
            return;
        }
        a35Var.dismiss();
        if (xkcVar != null) {
            xkcVar.a(Boolean.FALSE);
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.b);
        bundle.putBoolean("open_gifts", true);
        S.presentFragment(new ProfileActivity(bundle, null));
    }

    private final void i() {
        xe5 xe5Var = (xe5) this.c;
        TLRPC.Updates updates = (TLRPC.Updates) this.d;
        xe5Var.getClass();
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
        te2 te2Var = xe5Var.P2;
        if (te2Var == null || i == 0) {
            return;
        }
        HashMap hashMap = te2Var.k;
        Long valueOf = Long.valueOf(this.b);
        se2 se2Var = new se2();
        se2Var.a = i;
        se2Var.b = true;
        se2Var.c = System.currentTimeMillis();
        hashMap.put(valueOf, se2Var);
        xe5Var.y0(true);
    }

    private final void j() {
        ((w16) this.c).Kd(this.b, (TLRPC.Chat) this.d);
    }

    private final void k() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        Long l = (Long) this.d;
        e S = LaunchActivity.S();
        if (S != null) {
            hw1 ha = hw1.ha(l.longValue());
            S.presentFragment(ha);
            TLRPC.Chat M0 = li7.s1(launchActivity.P).M0(Long.valueOf(-l.longValue()));
            if (M0 != null) {
                am.g3(new k66(ha, this.b, M0, (byte) 0), 250L);
            }
        }
    }

    private final void l() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        x66 x66Var = (x66) this.d;
        String str = LaunchActivity.D1;
        am.f3(new ty5(launchActivity, zk7.a0(launchActivity.P).i0(this.b), x66Var, (byte) 5));
    }

    private final void m() {
        pi6 pi6Var = (pi6) this.c;
        TLObject tLObject = (TLObject) this.d;
        if (pi6Var.F != null) {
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
            pi6Var.getMessagesStorage().o1(messages_messages.users, messages_messages.chats, true, true);
            pi6Var.getMessagesController().k4(messages_messages.users, false);
            pi6Var.getMessagesController().d4(messages_messages.chats, false);
            vn6 vn6Var = pi6Var.getLocationController().c;
            ArrayList<TLRPC.Message> arrayList = messages_messages.messages;
            long j = this.b;
            vn6Var.k(j, arrayList);
            pi6Var.getNotificationCenter().k(ru7.K4, Long.valueOf(j));
            pi6Var.l0(messages_messages.messages);
            pi6Var.getLocationController().j(pi6Var.m0);
            if (pi6Var.Q0 == null) {
                yh6 yh6Var = new yh6(pi6Var, b);
                pi6Var.Q0 = yh6Var;
                am.g3(yh6Var, 5000L);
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
        throw new UnsupportedOperationException("Method not decompiled: sg2.run():void");
    }

    public /* synthetic */ sg2(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
