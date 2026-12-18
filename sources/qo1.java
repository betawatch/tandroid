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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class qo1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ qo1(Object obj, Object obj2, long j, Object obj3, Object obj4, Object obj5, byte b) {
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
                zw1 zw1Var = (zw1) this.c;
                y56 y56Var = (y56) this.d;
                long j = this.b;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) this.e;
                ArrayList arrayList = (ArrayList) this.f;
                cba cbaVar = (cba) this.h;
                y56Var.G0 = true;
                Activity parentActivity = zw1Var.getParentActivity();
                long j2 = tL_messageEntityFormattedDate.date;
                yp1 yp1Var = new yp1((Object) zw1Var, (Object) arrayList, j, (Object) cbaVar, (byte) 0);
                go1 go1Var = new go1(cbaVar, b2);
                Pattern pattern = ek.a;
                ek.H(parentActivity, j, j2, 0, true, yp1Var, go1Var, new bk(null), null);
                break;
            case 1:
                ((ConnectionsManager) this.c).lambda$sendRequestInternal$7((RequestDelegate) this.d, (TLObject) this.e, (TLRPC.TL_error) this.f, (RequestDelegateTimestamp) this.h, this.b);
                break;
            case 2:
                e eVar = (e) this.c;
                TLObject tLObject = (TLObject) this.d;
                ko7 ko7Var = (ko7) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                b24 b24Var = (b24) this.h;
                long j3 = this.b;
                if (eVar.getContext() != null) {
                    if (tLObject instanceof TL_chatlists.TL_chatlists_exportedInvites) {
                        TL_chatlists.TL_chatlists_exportedInvites tL_chatlists_exportedInvites = (TL_chatlists.TL_chatlists_exportedInvites) tLObject;
                        eVar.getMessagesController().d4(tL_chatlists_exportedInvites.chats, false);
                        eVar.getMessagesController().k4(tL_chatlists_exportedInvites.users, false);
                        new pm4(eVar, ko7Var, tL_chatlists_exportedInvites.invites).show();
                    } else if (tL_error == null || !"FILTER_ID_INVALID".equals(tL_error.text) || ko7Var.d()) {
                        cyb.v(null, 2131743401, d51.b0(eVar), null);
                    } else {
                        new pm4(eVar, ko7Var, null).show();
                    }
                    if (b24Var != null) {
                        cm.g3(b24Var, Math.max(0L, 200 - (System.currentTimeMillis() - j3)));
                        break;
                    }
                }
                break;
            case 3:
                e08 e08Var = (e08) this.c;
                y56 y56Var2 = (y56) this.d;
                long j4 = this.b;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate2 = (TLRPC.TL_messageEntityFormattedDate) this.e;
                ArrayList arrayList2 = (ArrayList) this.f;
                cba cbaVar2 = (cba) this.h;
                y56Var2.G0 = true;
                Activity parentActivity2 = e08Var.a.getParentActivity();
                long j5 = tL_messageEntityFormattedDate2.date;
                yp1 yp1Var2 = new yp1((Object) e08Var, (Object) arrayList2, j4, (Object) cbaVar2, (byte) 5);
                go1 go1Var2 = new go1(cbaVar2, b2);
                Pattern pattern2 = ek.a;
                ek.H(parentActivity2, j4, j5, 0, true, yp1Var2, go1Var2, new bk(null), null);
                break;
            case 4:
                pcb pcbVar = (pcb) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                String str = (String) this.e;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                long j6 = this.b;
                if (!(tLObject2 instanceof TLRPC.TL_payments_paymentResult)) {
                    if (tL_error2 != null && "BALANCE_TOO_LOW".equals(tL_error2.text)) {
                        if (!ep7.s1(pcbVar.a).j5()) {
                            pcbVar.e2.setLoading(false);
                            afb.d0(pcbVar.getContext(), pcbVar.K0);
                            break;
                        } else {
                            afb v = afb.v(pcbVar.a, false);
                            y8b y8bVar = new y8b(pcbVar, j6, (byte) 7);
                            v.e = false;
                            v.n(y8bVar, false, true);
                            v.e = true;
                            break;
                        }
                    } else {
                        pcbVar.j().g0(tL_error2, false);
                        break;
                    }
                } else {
                    TLRPC.TL_payments_paymentResult tL_payments_paymentResult = (TLRPC.TL_payments_paymentResult) tLObject2;
                    ep7.s1(pcbVar.a).k4(tL_payments_paymentResult.updates.users, false);
                    ep7.s1(pcbVar.a).d4(tL_payments_paymentResult.updates.chats, false);
                    afb.v(pcbVar.a, false).Q(false);
                    afb.v(pcbVar.a, false).L();
                    if (!TextUtils.isEmpty(str) && (savedStarGift = pcbVar.C2) != null) {
                        savedStarGift.flags &= -65537;
                        savedStarGift.prepaid_upgrade_hash = null;
                    }
                    pcbVar.o2 = true;
                    pcbVar.u3 = null;
                    pcbVar.X0(inputSavedStarGift, tL_payments_paymentResult.updates, new f9b(pcbVar, str, (byte) 4));
                    Utilities.d.b(new dab(pcbVar, tL_payments_paymentResult, b));
                    break;
                }
                break;
            case 5:
                afb afbVar = (afb) this.c;
                boolean[] zArr = (boolean[]) this.d;
                long j7 = this.b;
                TLObject tLObject3 = (TLObject) this.e;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                rvc rvcVar = (rvc) this.h;
                zArr[0] = true;
                afbVar.e(j7, tLObject3, tL_textWithEntities, rvcVar);
                break;
            case 6:
                lob lobVar = (lob) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                long j8 = this.b;
                View view = (View) this.e;
                job jobVar = (job) this.f;
                ep7 ep7Var = (ep7) this.h;
                if (tLObject4 != null) {
                    TL_stories.TL_stories_peerStories tL_stories_peerStories = (TL_stories.TL_stories_peerStories) tLObject4;
                    ep7.s1(lobVar.a).k4(tL_stories_peerStories.users, false);
                    ep7.s1(lobVar.a).d4(tL_stories_peerStories.chats, false);
                    TL_stories.PeerStories peerStories = tL_stories_peerStories.stories;
                    if (!peerStories.stories.isEmpty()) {
                        ep7.s1(lobVar.a).O1().c0(j8, peerStories);
                        mob.n(peerStories, new zg9((Object) lobVar, (Object) view, j8, (Object) jobVar, (byte) 13));
                        z = false;
                        if (j8 > 0 && (X1 = ep7Var.X1(Long.valueOf(j8))) != null) {
                            X1.stories_unavailable = true;
                            sr7.a0(lobVar.a).q1(Collections.singletonList(X1), null, false, true);
                            ep7Var.j4(X1, false, false);
                        }
                        if (j8 < 0 && (M0 = ep7Var.M0(Long.valueOf(-j8))) != null) {
                            M0.stories_unavailable = true;
                            sr7.a0(lobVar.a).q1(null, Collections.singletonList(M0), false, true);
                            ep7Var.b4(M0, false);
                        }
                        if (!z) {
                            view.invalidate();
                            ep7.s1(lobVar.a).O1().g0(j8, false);
                            break;
                        }
                    }
                }
                z = true;
                if (j8 > 0) {
                    X1.stories_unavailable = true;
                    sr7.a0(lobVar.a).q1(Collections.singletonList(X1), null, false, true);
                    ep7Var.j4(X1, false, false);
                }
                if (j8 < 0) {
                    M0.stories_unavailable = true;
                    sr7.a0(lobVar.a).q1(null, Collections.singletonList(M0), false, true);
                    ep7Var.b4(M0, false);
                }
                if (!z) {
                }
                break;
            default:
                khc khcVar = (khc) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                long j9 = this.b;
                TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) this.e;
                cu6 cu6Var = (cu6) this.f;
                g50 g50Var = (g50) this.h;
                TLRPC.TL_messages_forumTopics tL_messages_forumTopics2 = (TLRPC.TL_messages_forumTopics) tLObject5;
                khcVar.getMessagesController().k4(tL_messages_forumTopics2.users, false);
                khcVar.getMessagesController().d4(tL_messages_forumTopics2.chats, false);
                khcVar.u(j9, tL_messages_forumTopics.topics, cu6Var, false, 2, -1);
                khcVar.getMessagesStorage().G1(khcVar.getConnectionsManager().getCurrentTime(), -j9, (List) khcVar.a.f(j9), true);
                khcVar.getMessagesStorage().n1(tL_messages_forumTopics.messages, false, true, false, 0, false, 0, 0L);
                if (g50Var != null) {
                    g50Var.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ qo1(Object obj, Object obj2, Object obj3, TLObject tLObject, Object obj4, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = tLObject;
        this.h = obj4;
        this.b = j;
    }
}
