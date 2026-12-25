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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class mp1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ mp1(Object obj, Object obj2, long j, Object obj3, Object obj4, Object obj5, byte b) {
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
                wx1 wx1Var = (wx1) this.c;
                d76 d76Var = (d76) this.d;
                long j = this.b;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) this.e;
                ArrayList arrayList = (ArrayList) this.f;
                qba qbaVar = (qba) this.h;
                d76Var.J0 = true;
                Activity parentActivity = wx1Var.getParentActivity();
                long j2 = tL_messageEntityFormattedDate.date;
                tq1 tq1Var = new tq1((Object) wx1Var, (Object) arrayList, j, (Object) qbaVar, (byte) 0);
                dp1 dp1Var = new dp1(qbaVar, b3);
                Pattern pattern = el.a;
                el.H(parentActivity, j, j2, 0, true, tq1Var, dp1Var, new bl(null), null);
                break;
            case 1:
                ((ConnectionsManager) this.c).lambda$sendRequestInternal$7((RequestDelegate) this.d, (TLObject) this.e, (TLRPC.TL_error) this.f, (RequestDelegateTimestamp) this.h, this.b);
                break;
            case 2:
                e eVar = (e) this.c;
                TLObject tLObject = (TLObject) this.d;
                ip7 ip7Var = (ip7) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                yo4 yo4Var = (yo4) this.h;
                long j3 = this.b;
                if (eVar.getContext() != null) {
                    if (tLObject instanceof TL_chatlists.TL_chatlists_exportedInvites) {
                        TL_chatlists.TL_chatlists_exportedInvites tL_chatlists_exportedInvites = (TL_chatlists.TL_chatlists_exportedInvites) tLObject;
                        eVar.getMessagesController().i4(tL_chatlists_exportedInvites.chats, false);
                        eVar.getMessagesController().p4(tL_chatlists_exportedInvites.users, false);
                        new sn4(eVar, ip7Var, tL_chatlists_exportedInvites.invites).show();
                    } else if (tL_error == null || !"FILTER_ID_INVALID".equals(tL_error.text) || ip7Var.d()) {
                        bxb.v(null, 2131743328, b61.b0(eVar), null);
                    } else {
                        new sn4(eVar, ip7Var, null).show();
                    }
                    if (yo4Var != null) {
                        cn.h3(yo4Var, Math.max(0L, 200 - (System.currentTimeMillis() - j3)));
                        break;
                    }
                }
                break;
            case 3:
                d18 d18Var = (d18) this.c;
                d76 d76Var2 = (d76) this.d;
                long j4 = this.b;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate2 = (TLRPC.TL_messageEntityFormattedDate) this.e;
                ArrayList arrayList2 = (ArrayList) this.f;
                qba qbaVar2 = (qba) this.h;
                d76Var2.J0 = true;
                Activity parentActivity2 = d18Var.a.getParentActivity();
                long j5 = tL_messageEntityFormattedDate2.date;
                tq1 tq1Var2 = new tq1((Object) d18Var, (Object) arrayList2, j4, (Object) qbaVar2, (byte) 5);
                dp1 dp1Var2 = new dp1(qbaVar2, b3);
                Pattern pattern2 = el.a;
                el.H(parentActivity2, j4, j5, 0, true, tq1Var2, dp1Var2, new bl(null), null);
                break;
            case 4:
                ndb ndbVar = (ndb) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                String str = (String) this.e;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                long j6 = this.b;
                byte b4 = 4;
                if (!(tLObject2 instanceof TLRPC.TL_payments_paymentResult)) {
                    if (tL_error2 != null && "BALANCE_TOO_LOW".equals(tL_error2.text)) {
                        if (!cq7.w1(ndbVar.a).o5()) {
                            ndbVar.e2.setLoading(false);
                            zfb.d0(ndbVar.getContext(), ndbVar.K0);
                            break;
                        } else {
                            zfb v = zfb.v(ndbVar.a, false);
                            w9b w9bVar = new w9b(ndbVar, j6, b4);
                            v.e = false;
                            v.n(w9bVar, false, true);
                            v.e = true;
                            break;
                        }
                    } else {
                        ndbVar.j().g0(tL_error2, false);
                        break;
                    }
                } else {
                    TLRPC.TL_payments_paymentResult tL_payments_paymentResult = (TLRPC.TL_payments_paymentResult) tLObject2;
                    cq7.w1(ndbVar.a).p4(tL_payments_paymentResult.updates.users, false);
                    cq7.w1(ndbVar.a).i4(tL_payments_paymentResult.updates.chats, false);
                    zfb.v(ndbVar.a, false).Q(false);
                    zfb.v(ndbVar.a, false).L();
                    if (!TextUtils.isEmpty(str) && (savedStarGift = ndbVar.C2) != null) {
                        savedStarGift.flags &= -65537;
                        savedStarGift.prepaid_upgrade_hash = null;
                    }
                    ndbVar.o2 = true;
                    ndbVar.w3 = null;
                    ndbVar.Z0(inputSavedStarGift, tL_payments_paymentResult.updates, new pab(ndbVar, str, b4));
                    Utilities.d.b(new dbb(ndbVar, tL_payments_paymentResult, b));
                    break;
                }
                break;
            case 5:
                zfb zfbVar = (zfb) this.c;
                boolean[] zArr = (boolean[]) this.d;
                long j7 = this.b;
                TLObject tLObject3 = (TLObject) this.e;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                vwc vwcVar = (vwc) this.h;
                zArr[0] = true;
                zfbVar.e(j7, tLObject3, tL_textWithEntities, vwcVar);
                break;
            case 6:
                kpb kpbVar = (kpb) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                long j8 = this.b;
                View view = (View) this.e;
                ipb ipbVar = (ipb) this.f;
                cq7 cq7Var = (cq7) this.h;
                if (tLObject4 != null) {
                    TL_stories.TL_stories_peerStories tL_stories_peerStories = (TL_stories.TL_stories_peerStories) tLObject4;
                    cq7.w1(kpbVar.a).p4(tL_stories_peerStories.users, false);
                    cq7.w1(kpbVar.a).i4(tL_stories_peerStories.chats, false);
                    TL_stories.PeerStories peerStories = tL_stories_peerStories.stories;
                    if (!peerStories.stories.isEmpty()) {
                        cq7.w1(kpbVar.a).S1().c0(j8, peerStories);
                        lpb.n(peerStories, new th9((Object) kpbVar, (Object) view, j8, (Object) ipbVar, (byte) 13));
                        z = false;
                        if (j8 > 0 && (b2 = cq7Var.b2(Long.valueOf(j8))) != null) {
                            b2.stories_unavailable = true;
                            qs7.a0(kpbVar.a).q1(Collections.singletonList(b2), null, false, true);
                            cq7Var.o4(b2, false, false);
                        }
                        if (j8 < 0 && (O0 = cq7Var.O0(Long.valueOf(-j8))) != null) {
                            O0.stories_unavailable = true;
                            qs7.a0(kpbVar.a).q1(null, Collections.singletonList(O0), false, true);
                            cq7Var.g4(O0, false);
                        }
                        if (!z) {
                            view.invalidate();
                            cq7.w1(kpbVar.a).S1().g0(j8, false);
                            break;
                        }
                    }
                }
                z = true;
                if (j8 > 0) {
                    b2.stories_unavailable = true;
                    qs7.a0(kpbVar.a).q1(Collections.singletonList(b2), null, false, true);
                    cq7Var.o4(b2, false, false);
                }
                if (j8 < 0) {
                    O0.stories_unavailable = true;
                    qs7.a0(kpbVar.a).q1(null, Collections.singletonList(O0), false, true);
                    cq7Var.g4(O0, false);
                }
                if (!z) {
                }
                break;
            default:
                gic gicVar = (gic) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                long j9 = this.b;
                TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) this.e;
                jv6 jv6Var = (jv6) this.f;
                g60 g60Var = (g60) this.h;
                TLRPC.TL_messages_forumTopics tL_messages_forumTopics2 = (TLRPC.TL_messages_forumTopics) tLObject5;
                gicVar.getMessagesController().p4(tL_messages_forumTopics2.users, false);
                gicVar.getMessagesController().i4(tL_messages_forumTopics2.chats, false);
                gicVar.v(j9, tL_messages_forumTopics.topics, jv6Var, false, 2, -1);
                gicVar.getMessagesStorage().G1(gicVar.getConnectionsManager().getCurrentTime(), -j9, (List) gicVar.a.f(j9), true);
                gicVar.getMessagesStorage().n1(tL_messages_forumTopics.messages, false, true, false, 0, false, 0, 0L);
                if (g60Var != null) {
                    g60Var.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ mp1(Object obj, Object obj2, Object obj3, TLObject tLObject, Object obj4, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = tLObject;
        this.h = obj4;
        this.b = j;
    }
}
