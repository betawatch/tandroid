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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ef2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ef2(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        int i;
        mu1 mu1Var = (mu1) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        cv1 cv1Var = mu1Var.a;
        i = ((e) cv1Var).currentAccount;
        jj.q0(kba.B(i).p0(arrayList, this.b, false, false, true, 0, 0, null, -1, 0L, cv1Var.i7(), cv1Var.y5), null, cv1Var);
    }

    private final void b() {
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
        ny1 ny1Var = (ny1) this.d;
        int i = ChatActivityEnterView.X7;
        ny1Var.run();
        o3f.c(chatActivityEnterView.R, this.b);
    }

    private final void c() {
        s12 s12Var = (s12) this.c;
        trb trbVar = (trb) this.d;
        jj.J(s12Var.getContext(), this.b, new a02(s12Var, (byte) 15), trbVar);
    }

    private final void d() {
        g62 g62Var;
        i62 i62Var = (i62) this.c;
        g62 g62Var2 = (g62) this.d;
        j62 j62Var = i62Var.Q;
        if (!j62Var.r.J1 && i62Var.E == this.b && (g62Var = i62Var.G) == g62Var2) {
            j62Var.K = g62Var;
            j62Var.N = g62Var.a.a;
            j62Var.L = false;
            i62Var.H = 0.0f;
            i62Var.invalidate();
            ValueAnimator valueAnimator = j62Var.M;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            j62Var.M = ofFloat;
            ofFloat.addUpdateListener(new e62(i62Var, (byte) 1));
            j62Var.M.setDuration(200L);
            j62Var.M.start();
            g62 g62Var3 = j62Var.K;
            RectF e = g62Var3.e(g62Var3.c());
            RectF b = j62Var.K.b();
            j62Var.H = (((j62Var.E - e.left) / e.width()) + 0.5f) / 2.0f;
            j62Var.G = (j62Var.F - e.top) / e.height();
            j62Var.I = b.width();
            j62Var.J = b.height();
            try {
                j62Var.performHapticFeedback(0, 2);
            } catch (Exception unused) {
            }
        }
    }

    private final void e() {
        lg2 lg2Var = (lg2) this.c;
        TLRPC.User user = (TLRPC.User) this.d;
        lg2Var.getMessagesController().d0(lg2Var.N, user);
        lg2Var.y0(this.b);
        if (lg2Var.n == null || user == null || !e31.a(lg2Var)) {
            return;
        }
        e31.D(lg2Var, user, lg2Var.n.title).j();
    }

    private final void f() {
        boolean z;
        boolean z2;
        boolean z3;
        bh3 bh3Var = (bh3) this.c;
        ah3 ah3Var = (ah3) this.d;
        z9b z9bVar = bh3Var.s;
        ArrayList arrayList = bh3Var.y;
        gk3 gk3Var = bh3Var.f0;
        if (gk3Var == null || gk3Var.getParentActivity() == null) {
            return;
        }
        int i = ah3Var.b;
        ArrayList arrayList2 = new ArrayList();
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                z = true;
                break;
            }
            long j = ((yg3) arrayList.get(i2)).c;
            if (j != wec.h(bh3Var.f).n && z9bVar.K(j)) {
                z = false;
                break;
            }
            i2++;
        }
        if (ah3Var.G && (!z || arrayList.size() == 1)) {
            arrayList2.add(Long.valueOf(ah3Var.F));
            z3 = false;
            z2 = true;
        } else if (ah3Var.G || !z9bVar.K(ah3Var.F)) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (z9bVar.J(((yg3) arrayList.get(i3)).c)) {
                    arrayList2.add(Long.valueOf(((yg3) arrayList.get(i3)).c));
                } else if (i3 <= i) {
                    i--;
                }
            }
            z2 = false;
            z3 = false;
        } else {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                long j2 = ((yg3) arrayList.get(i4)).c;
                if (!ah3Var.G && z9bVar.K(j2)) {
                    arrayList2.add(Long.valueOf(j2));
                }
                if (j2 == ah3Var.F) {
                    i = arrayList2.size() - 1;
                }
            }
            z2 = false;
            z3 = true;
        }
        jgb orCreateStoryViewer = gk3Var.getOrCreateStoryViewer();
        orCreateStoryViewer.u(new jt((Object) bh3Var, this.b, (byte) 13));
        Context context = bh3Var.getContext();
        hab a = hab.a(bh3Var.h);
        a.e = new u41((byte) 4, bh3Var, z2);
        a.f = bh3Var.b == 1;
        a.h = z3;
        a.n = z2;
        a.r = true;
        orCreateStoryViewer.K(context, null, arrayList2, i, null, null, a, false);
    }

    private final void g() {
        gk3 gk3Var = (gk3) this.c;
        n30 n30Var = (n30) this.d;
        if (gk3Var.H.bot_admin_rights == null) {
            n30Var.run();
        } else {
            gk3Var.getMessagesController().d5(-this.b, gk3Var.getMessagesController().X1(Long.valueOf(gk3Var.I)), gk3Var.H.bot_admin_rights, null, false, gk3Var, true, true, null, n30Var, new hu2(n30Var, (byte) 23));
        }
    }

    private final void h() {
        qz4 qz4Var = (qz4) this.c;
        ngc ngcVar = (ngc) this.d;
        e S = LaunchActivity.S();
        if (S == null) {
            return;
        }
        qz4Var.dismiss();
        if (ngcVar != null) {
            ngcVar.a(Boolean.FALSE);
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.b);
        bundle.putBoolean("open_gifts", true);
        S.presentFragment(new ProfileActivity(bundle, null));
    }

    private final void i() {
        lb5 lb5Var = (lb5) this.c;
        TLRPC.Updates updates = (TLRPC.Updates) this.d;
        lb5Var.getClass();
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
        ed2 ed2Var = lb5Var.T2;
        if (ed2Var == null || i == 0) {
            return;
        }
        HashMap hashMap = ed2Var.k;
        Long valueOf = Long.valueOf(this.b);
        dd2 dd2Var = new dd2();
        dd2Var.a = i;
        dd2Var.b = true;
        dd2Var.c = System.currentTimeMillis();
        hashMap.put(valueOf, dd2Var);
        lb5Var.E0(true);
    }

    private final void j() {
        ((my5) this.c).Gd(this.b, (TLRPC.Chat) this.d);
    }

    private final void k() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        Long l = (Long) this.d;
        e S = LaunchActivity.S();
        if (S != null) {
            cv1 fa = cv1.fa(l.longValue());
            S.presentFragment(fa);
            TLRPC.Chat M0 = ef7.s1(launchActivity.P).M0(Long.valueOf(-l.longValue()));
            if (M0 != null) {
                hl.e3(new d36(fa, this.b, M0, (byte) 0), 250L);
            }
        }
    }

    private final void l() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        o36 o36Var = (o36) this.d;
        String str = LaunchActivity.C1;
        hl.d3(new ou5((Object) launchActivity, (Object) uh7.a0(launchActivity.P).i0(this.b), (Object) o36Var, (byte) 10));
    }

    private final void m() {
        df6 df6Var = (df6) this.c;
        TLObject tLObject = (TLObject) this.d;
        if (df6Var.F != null) {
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
            df6Var.getMessagesStorage().n1(messages_messages.users, messages_messages.chats, true, true);
            df6Var.getMessagesController().j4(messages_messages.users, false);
            df6Var.getMessagesController().c4(messages_messages.chats, false);
            ik6 ik6Var = df6Var.getLocationController().c;
            ArrayList<TLRPC.Message> arrayList = messages_messages.messages;
            long j = this.b;
            ik6Var.k(j, arrayList);
            df6Var.getNotificationCenter().k(lq7.I4, Long.valueOf(j));
            df6Var.j0(messages_messages.messages);
            df6Var.getLocationController().j(df6Var.m0);
            if (df6Var.Q0 == null) {
                me6 me6Var = new me6(df6Var, b);
                df6Var.Q0 = me6Var;
                hl.e3(me6Var, 5000L);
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
        throw new UnsupportedOperationException("Method not decompiled: ef2.run():void");
    }

    public /* synthetic */ ef2(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
