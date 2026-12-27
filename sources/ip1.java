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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ip1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ ip1(Object obj, Object obj2, long j, Object obj3, Object obj4, Object obj5, byte b) {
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
        TLRPC.Chat O0;
        TLRPC.User b2;
        byte b = 0;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                rx1 rx1Var = (rx1) this.c;
                y66 y66Var = (y66) this.d;
                long j = this.b;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) this.e;
                ArrayList arrayList = (ArrayList) this.f;
                ica icaVar = (ica) this.h;
                y66Var.J0 = true;
                Activity parentActivity = rx1Var.getParentActivity();
                long j2 = tL_messageEntityFormattedDate.date;
                pq1 pq1Var = new pq1((Object) rx1Var, (Object) arrayList, j, (Object) icaVar, (byte) 0);
                zo1 zo1Var = new zo1(icaVar, b3);
                Pattern pattern = dl.a;
                dl.H(parentActivity, j, j2, 0, true, pq1Var, zo1Var, new al(null), null);
                break;
            case 1:
                ((ConnectionsManager) this.c).lambda$sendRequestInternal$6((RequestDelegate) this.d, (TLObject) this.e, (TLRPC.TL_error) this.f, (RequestDelegateTimestamp) this.h, this.b);
                break;
            case 2:
                e eVar = (e) this.c;
                TLObject tLObject = (TLObject) this.d;
                qp7 qp7Var = (qp7) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                bp4 bp4Var = (bp4) this.h;
                long j3 = this.b;
                if (eVar.getContext() != null) {
                    if (tLObject instanceof xic) {
                        xic xicVar = (xic) tLObject;
                        eVar.getMessagesController().j4(xicVar.chats, false);
                        eVar.getMessagesController().q4(xicVar.users, false);
                        new nn4(eVar, qp7Var, xicVar.invites).show();
                    } else if (tL_error == null || !"FILTER_ID_INVALID".equals(tL_error.text) || qp7Var.d()) {
                        ayb.v(null, 2131743328, x51.b0(eVar), null);
                    } else {
                        new nn4(eVar, qp7Var, null).show();
                    }
                    if (bp4Var != null) {
                        an.i3(bp4Var, Math.max(0L, 200 - (System.currentTimeMillis() - j3)));
                        break;
                    }
                }
                break;
            case 3:
                m18 m18Var = (m18) this.c;
                y66 y66Var2 = (y66) this.d;
                long j4 = this.b;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate2 = (TLRPC.TL_messageEntityFormattedDate) this.e;
                ArrayList arrayList2 = (ArrayList) this.f;
                ica icaVar2 = (ica) this.h;
                y66Var2.J0 = true;
                Activity parentActivity2 = m18Var.a.getParentActivity();
                long j5 = tL_messageEntityFormattedDate2.date;
                pq1 pq1Var2 = new pq1((Object) m18Var, (Object) arrayList2, j4, (Object) icaVar2, (byte) 5);
                zo1 zo1Var2 = new zo1(icaVar2, b3);
                Pattern pattern2 = dl.a;
                dl.H(parentActivity2, j4, j5, 0, true, pq1Var2, zo1Var2, new al(null), null);
                break;
            case 4:
                geb gebVar = (geb) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                String str = (String) this.e;
                t4c t4cVar = (t4c) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                long j6 = this.b;
                byte b4 = 4;
                if (!(tLObject2 instanceof hoc)) {
                    if (tL_error2 != null && "BALANCE_TOO_LOW".equals(tL_error2.text)) {
                        if (!kq7.w1(gebVar.a).p5()) {
                            gebVar.e2.setLoading(false);
                            sgb.d0(gebVar.getContext(), gebVar.K0);
                            break;
                        } else {
                            sgb v = sgb.v(gebVar.a, false);
                            oab oabVar = new oab(gebVar, j6, b4);
                            v.e = false;
                            v.n(oabVar, false, true);
                            v.e = true;
                            break;
                        }
                    } else {
                        gebVar.j().g0(tL_error2, false);
                        break;
                    }
                } else {
                    hoc hocVar = (hoc) tLObject2;
                    kq7.w1(gebVar.a).q4(hocVar.updates.users, false);
                    kq7.w1(gebVar.a).j4(hocVar.updates.chats, false);
                    sgb.v(gebVar.a, false).Q(false);
                    sgb.v(gebVar.a, false).L();
                    if (!TextUtils.isEmpty(str) && (savedStarGift = gebVar.C2) != null) {
                        savedStarGift.flags &= -65537;
                        savedStarGift.prepaid_upgrade_hash = null;
                    }
                    gebVar.o2 = true;
                    gebVar.w3 = null;
                    gebVar.Z0(t4cVar, hocVar.updates, new fbb(gebVar, str, b4));
                    Utilities.d.b(new ubb(gebVar, hocVar, b));
                    break;
                }
                break;
            case 5:
                sgb sgbVar = (sgb) this.c;
                boolean[] zArr = (boolean[]) this.d;
                long j7 = this.b;
                TLObject tLObject3 = (TLObject) this.e;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                jhe jheVar = (jhe) this.h;
                zArr[0] = true;
                sgbVar.e(j7, tLObject3, tL_textWithEntities, jheVar);
                break;
            case 6:
                cqb cqbVar = (cqb) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                long j8 = this.b;
                View view = (View) this.e;
                aqb aqbVar = (aqb) this.f;
                kq7 kq7Var = (kq7) this.h;
                if (tLObject4 != null) {
                    aqc aqcVar = (aqc) tLObject4;
                    kq7.w1(cqbVar.a).q4(aqcVar.users, false);
                    kq7.w1(cqbVar.a).j4(aqcVar.chats, false);
                    TL_stories.PeerStories peerStories = aqcVar.stories;
                    if (!peerStories.stories.isEmpty()) {
                        kq7.w1(cqbVar.a).S1().c0(j8, peerStories);
                        dqb.n(peerStories, new ni9((Object) cqbVar, (Object) view, j8, (Object) aqbVar, (byte) 13));
                        z = false;
                        if (j8 > 0 && (b2 = kq7Var.b2(Long.valueOf(j8))) != null) {
                            b2.stories_unavailable = true;
                            at7.b0(cqbVar.a).r1(Collections.singletonList(b2), null, false, true);
                            kq7Var.p4(b2, false, false);
                        }
                        if (j8 < 0 && (O0 = kq7Var.O0(Long.valueOf(-j8))) != null) {
                            O0.stories_unavailable = true;
                            at7.b0(cqbVar.a).r1(null, Collections.singletonList(O0), false, true);
                            kq7Var.h4(O0, false);
                        }
                        if (!z) {
                            view.invalidate();
                            kq7.w1(cqbVar.a).S1().g0(j8, false);
                            break;
                        }
                    }
                }
                z = true;
                if (j8 > 0) {
                    b2.stories_unavailable = true;
                    at7.b0(cqbVar.a).r1(Collections.singletonList(b2), null, false, true);
                    kq7Var.p4(b2, false, false);
                }
                if (j8 < 0) {
                    O0.stories_unavailable = true;
                    at7.b0(cqbVar.a).r1(null, Collections.singletonList(O0), false, true);
                    kq7Var.h4(O0, false);
                }
                if (!z) {
                }
                break;
            default:
                u2e u2eVar = (u2e) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                long j9 = this.b;
                TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) this.e;
                fv6 fv6Var = (fv6) this.f;
                e60 e60Var = (e60) this.h;
                TLRPC.TL_messages_forumTopics tL_messages_forumTopics2 = (TLRPC.TL_messages_forumTopics) tLObject5;
                u2eVar.getMessagesController().q4(tL_messages_forumTopics2.users, false);
                u2eVar.getMessagesController().j4(tL_messages_forumTopics2.chats, false);
                u2eVar.v(j9, tL_messages_forumTopics.topics, fv6Var, false, 2, -1);
                u2eVar.getMessagesStorage().H1(u2eVar.getConnectionsManager().getCurrentTime(), -j9, (List) u2eVar.a.f(j9), true);
                u2eVar.getMessagesStorage().o1(tL_messages_forumTopics.messages, false, true, false, 0, false, 0, 0L);
                if (e60Var != null) {
                    e60Var.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ip1(Object obj, Object obj2, Object obj3, TLObject tLObject, Object obj4, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = tLObject;
        this.h = obj4;
        this.b = j;
    }
}
