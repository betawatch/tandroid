// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.RequestDelegateTimestamp;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class un1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ un1(Object obj, Object obj2, long j, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
        this.f = obj4;
        this.h = obj5;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0111  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TL_stars.SavedStarGift savedStarGift;
        boolean z;
        TLRPC.Chat M0;
        TLRPC.User X1;
        byte b = 0;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                gw1 gw1Var = (gw1) this.c;
                sy5 sy5Var = (sy5) this.d;
                long j = this.b;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) this.e;
                ArrayList arrayList = (ArrayList) this.f;
                o1a o1aVar = (o1a) this.h;
                sy5Var.G0 = true;
                Activity parentActivity = gw1Var.getParentActivity();
                long j2 = tL_messageEntityFormattedDate.date;
                fp1 fp1Var = new fp1((Object) gw1Var, (Object) arrayList, j, (Object) o1aVar, (byte) 0);
                kn1 kn1Var = new kn1(o1aVar, b2);
                Pattern pattern = xj.a;
                xj.H(parentActivity, j, j2, 0, true, fp1Var, kn1Var, new uj(null), null);
                break;
            case 1:
                ((ConnectionsManager) this.c).lambda$sendRequestInternal$7((RequestDelegate) this.d, (TLObject) this.e, (TLRPC.TL_error) this.f, (RequestDelegateTimestamp) this.h, this.b);
                break;
            case 2:
                e eVar = (e) this.c;
                TLObject tLObject = (TLObject) this.d;
                wg7 wg7Var = (wg7) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                dy3 dy3Var = (dy3) this.h;
                long j3 = this.b;
                if (eVar.getContext() != null) {
                    if (tLObject instanceof TL_chatlists.TL_chatlists_exportedInvites) {
                        TL_chatlists.TL_chatlists_exportedInvites tL_chatlists_exportedInvites = (TL_chatlists.TL_chatlists_exportedInvites) tLObject;
                        eVar.getMessagesController().d4(tL_chatlists_exportedInvites.chats, false);
                        eVar.getMessagesController().k4(tL_chatlists_exportedInvites.users, false);
                        new ii4(eVar, wg7Var, tL_chatlists_exportedInvites.invites).show();
                    } else if (tL_error == null || !"FILTER_ID_INVALID".equals(tL_error.text) || wg7Var.d()) {
                        pvb.x(null, 2131743476, h41.b0(eVar), null);
                    } else {
                        new ii4(eVar, wg7Var, null).show();
                    }
                    if (dy3Var != null) {
                        ul.f3(dy3Var, Math.max(0L, 200 - (System.currentTimeMillis() - j3)));
                        break;
                    }
                }
                break;
            case 3:
                hs7 hs7Var = (hs7) this.c;
                sy5 sy5Var2 = (sy5) this.d;
                long j4 = this.b;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate2 = (TLRPC.TL_messageEntityFormattedDate) this.e;
                ArrayList arrayList2 = (ArrayList) this.f;
                o1a o1aVar2 = (o1a) this.h;
                sy5Var2.G0 = true;
                Activity parentActivity2 = hs7Var.a.getParentActivity();
                long j5 = tL_messageEntityFormattedDate2.date;
                fp1 fp1Var2 = new fp1((Object) hs7Var, (Object) arrayList2, j4, (Object) o1aVar2, (byte) 5);
                kn1 kn1Var2 = new kn1(o1aVar2, b2);
                Pattern pattern2 = xj.a;
                xj.H(parentActivity2, j4, j5, 0, true, fp1Var2, kn1Var2, new uj(null), null);
                break;
            case 4:
                m2b m2bVar = (m2b) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                String str = (String) this.e;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                long j6 = this.b;
                if (!(tLObject2 instanceof TLRPC.TL_payments_paymentResult)) {
                    if (tL_error2 != null && "BALANCE_TOO_LOW".equals(tL_error2.text)) {
                        if (!qh7.s1(m2bVar.a).j5()) {
                            m2bVar.b2.setLoading(false);
                            x4b.d0(m2bVar.getContext(), m2bVar.H0);
                            break;
                        } else {
                            x4b v = x4b.v(m2bVar.a, false);
                            aza azaVar = new aza(m2bVar, j6, (byte) 5);
                            v.e = false;
                            v.n(azaVar, false, true);
                            v.e = true;
                            break;
                        }
                    } else {
                        m2bVar.j().g0(tL_error2, false);
                        break;
                    }
                } else {
                    TLRPC.TL_payments_paymentResult tL_payments_paymentResult = (TLRPC.TL_payments_paymentResult) tLObject2;
                    qh7.s1(m2bVar.a).k4(tL_payments_paymentResult.updates.users, false);
                    qh7.s1(m2bVar.a).d4(tL_payments_paymentResult.updates.chats, false);
                    x4b.v(m2bVar.a, false).Q(false);
                    x4b.v(m2bVar.a, false).L();
                    if (!TextUtils.isEmpty(str) && (savedStarGift = m2bVar.w2) != null) {
                        savedStarGift.flags &= -65537;
                        savedStarGift.prepaid_upgrade_hash = null;
                    }
                    m2bVar.i2 = true;
                    m2bVar.m3 = null;
                    m2bVar.X0(inputSavedStarGift, tL_payments_paymentResult.updates, new iza(m2bVar, str, (byte) 4));
                    Utilities.d.b(new f0b(m2bVar, tL_payments_paymentResult, b));
                    break;
                }
                break;
            case 5:
                x4b x4bVar = (x4b) this.c;
                boolean[] zArr = (boolean[]) this.d;
                long j7 = this.b;
                TLObject tLObject3 = (TLObject) this.e;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                fkc fkcVar = (fkc) this.h;
                zArr[0] = true;
                x4bVar.e(j7, tLObject3, tL_textWithEntities, fkcVar);
                break;
            case 6:
                leb lebVar = (leb) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                long j8 = this.b;
                View view = (View) this.e;
                jeb jebVar = (jeb) this.f;
                qh7 qh7Var = (qh7) this.h;
                if (tLObject4 != null) {
                    TL_stories.TL_stories_peerStories tL_stories_peerStories = (TL_stories.TL_stories_peerStories) tLObject4;
                    qh7.s1(lebVar.a).k4(tL_stories_peerStories.users, false);
                    qh7.s1(lebVar.a).d4(tL_stories_peerStories.chats, false);
                    TL_stories.PeerStories peerStories = tL_stories_peerStories.stories;
                    if (!peerStories.stories.isEmpty()) {
                        qh7.s1(lebVar.a).O1().c0(j8, peerStories);
                        meb.n(peerStories, new b89((Object) lebVar, (Object) view, j8, (Object) jebVar, (byte) 13));
                        z = false;
                        if (j8 > 0 && (X1 = qh7Var.X1(Long.valueOf(j8))) != null) {
                            X1.stories_unavailable = true;
                            gk7.a0(lebVar.a).o1(Collections.singletonList(X1), null, false, true);
                            qh7Var.j4(X1, false, false);
                        }
                        if (j8 < 0 && (M0 = qh7Var.M0(Long.valueOf(-j8))) != null) {
                            M0.stories_unavailable = true;
                            gk7.a0(lebVar.a).o1(null, Collections.singletonList(M0), false, true);
                            qh7Var.b4(M0, false);
                        }
                        if (!z) {
                            view.invalidate();
                            qh7.s1(lebVar.a).O1().g0(j8, false);
                            break;
                        }
                    }
                }
                z = true;
                if (j8 > 0) {
                    X1.stories_unavailable = true;
                    gk7.a0(lebVar.a).o1(Collections.singletonList(X1), null, false, true);
                    qh7Var.j4(X1, false, false);
                }
                if (j8 < 0) {
                    M0.stories_unavailable = true;
                    gk7.a0(lebVar.a).o1(null, Collections.singletonList(M0), false, true);
                    qh7Var.b4(M0, false);
                }
                if (!z) {
                }
                break;
            default:
                l6c l6cVar = (l6c) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                long j9 = this.b;
                TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) this.e;
                qm6 qm6Var = (qm6) this.f;
                q40 q40Var = (q40) this.h;
                TLRPC.TL_messages_forumTopics tL_messages_forumTopics2 = (TLRPC.TL_messages_forumTopics) tLObject5;
                l6cVar.getMessagesController().k4(tL_messages_forumTopics2.users, false);
                l6cVar.getMessagesController().d4(tL_messages_forumTopics2.chats, false);
                l6cVar.u(j9, tL_messages_forumTopics.topics, qm6Var, false, 2, -1);
                l6cVar.getMessagesStorage().E1(l6cVar.getConnectionsManager().getCurrentTime(), -j9, (List) l6cVar.a.f(j9), true);
                l6cVar.getMessagesStorage().l1(tL_messages_forumTopics.messages, false, true, false, 0, false, 0, 0L);
                if (q40Var != null) {
                    q40Var.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ un1(Object obj, Object obj2, Object obj3, TLObject tLObject, Object obj4, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = tLObject;
        this.h = obj4;
        this.b = j;
    }
}
