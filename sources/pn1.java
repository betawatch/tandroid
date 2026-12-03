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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ pn1(Object obj, Object obj2, long j, Object obj3, Object obj4, Object obj5, byte b) {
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
                cw1 cw1Var = (cw1) this.c;
                dy5 dy5Var = (dy5) this.d;
                long j = this.b;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) this.e;
                ArrayList arrayList = (ArrayList) this.f;
                wz9 wz9Var = (wz9) this.h;
                dy5Var.y0 = true;
                Activity parentActivity = cw1Var.getParentActivity();
                long j2 = tL_messageEntityFormattedDate.date;
                qo1 qo1Var = new qo1((Object) cw1Var, (Object) arrayList, j, (Object) wz9Var, (byte) 0);
                fn1 fn1Var = new fn1(wz9Var, b2);
                Pattern pattern = rj.a;
                rj.H(parentActivity, j, j2, 0, true, qo1Var, fn1Var, new oj(null), null);
                break;
            case 1:
                ((ConnectionsManager) this.c).lambda$sendRequestInternal$7((RequestDelegate) this.d, (TLObject) this.e, (TLRPC.TL_error) this.f, (RequestDelegateTimestamp) this.h, this.b);
                break;
            case 2:
                e eVar = (e) this.c;
                TLObject tLObject = (TLObject) this.d;
                gg7 gg7Var = (gg7) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                yx3 yx3Var = (yx3) this.h;
                long j3 = this.b;
                if (eVar.getContext() != null) {
                    if (tLObject instanceof TL_chatlists.TL_chatlists_exportedInvites) {
                        TL_chatlists.TL_chatlists_exportedInvites tL_chatlists_exportedInvites = (TL_chatlists.TL_chatlists_exportedInvites) tLObject;
                        eVar.getMessagesController().d4(tL_chatlists_exportedInvites.chats, false);
                        eVar.getMessagesController().k4(tL_chatlists_exportedInvites.users, false);
                        new th4(eVar, gg7Var, tL_chatlists_exportedInvites.invites).show();
                    } else if (tL_error == null || !"FILTER_ID_INVALID".equals(tL_error.text) || gg7Var.d()) {
                        zzb.x(null, 2131743517, c41.b0(eVar), null);
                    } else {
                        new th4(eVar, gg7Var, null).show();
                    }
                    if (yx3Var != null) {
                        pl.f3(yx3Var, Math.max(0L, 200 - (System.currentTimeMillis() - j3)));
                        break;
                    }
                }
                break;
            case 3:
                gr7 gr7Var = (gr7) this.c;
                dy5 dy5Var2 = (dy5) this.d;
                long j4 = this.b;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate2 = (TLRPC.TL_messageEntityFormattedDate) this.e;
                ArrayList arrayList2 = (ArrayList) this.f;
                wz9 wz9Var2 = (wz9) this.h;
                dy5Var2.y0 = true;
                Activity parentActivity2 = gr7Var.a.getParentActivity();
                long j5 = tL_messageEntityFormattedDate2.date;
                qo1 qo1Var2 = new qo1((Object) gr7Var, (Object) arrayList2, j4, (Object) wz9Var2, (byte) 5);
                fn1 fn1Var2 = new fn1(wz9Var2, b2);
                Pattern pattern2 = rj.a;
                rj.H(parentActivity2, j4, j5, 0, true, qo1Var2, fn1Var2, new oj(null), null);
                break;
            case 4:
                q0b q0bVar = (q0b) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                String str = (String) this.e;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                long j6 = this.b;
                if (!(tLObject2 instanceof TLRPC.TL_payments_paymentResult)) {
                    if (tL_error2 != null && "BALANCE_TOO_LOW".equals(tL_error2.text)) {
                        if (!ah7.s1(q0bVar.a).j5()) {
                            q0bVar.b2.setLoading(false);
                            c3b.d0(q0bVar.getContext(), q0bVar.H0);
                            break;
                        } else {
                            c3b v = c3b.v(q0bVar.a, false);
                            dxa dxaVar = new dxa(q0bVar, j6, (byte) 5);
                            v.e = false;
                            v.n(dxaVar, false, true);
                            v.e = true;
                            break;
                        }
                    } else {
                        q0bVar.j().g0(tL_error2, false);
                        break;
                    }
                } else {
                    TLRPC.TL_payments_paymentResult tL_payments_paymentResult = (TLRPC.TL_payments_paymentResult) tLObject2;
                    ah7.s1(q0bVar.a).k4(tL_payments_paymentResult.updates.users, false);
                    ah7.s1(q0bVar.a).d4(tL_payments_paymentResult.updates.chats, false);
                    c3b.v(q0bVar.a, false).Q(false);
                    c3b.v(q0bVar.a, false).L();
                    if (!TextUtils.isEmpty(str) && (savedStarGift = q0bVar.w2) != null) {
                        savedStarGift.flags &= -65537;
                        savedStarGift.prepaid_upgrade_hash = null;
                    }
                    q0bVar.i2 = true;
                    q0bVar.m3 = null;
                    q0bVar.X0(inputSavedStarGift, tL_payments_paymentResult.updates, new lxa(q0bVar, str, (byte) 4));
                    Utilities.d.b(new iya(q0bVar, tL_payments_paymentResult, b));
                    break;
                }
                break;
            case 5:
                c3b c3bVar = (c3b) this.c;
                boolean[] zArr = (boolean[]) this.d;
                long j7 = this.b;
                TLObject tLObject3 = (TLObject) this.e;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                jic jicVar = (jic) this.h;
                zArr[0] = true;
                c3bVar.e(j7, tLObject3, tL_textWithEntities, jicVar);
                break;
            case 6:
                ncb ncbVar = (ncb) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                long j8 = this.b;
                View view = (View) this.e;
                lcb lcbVar = (lcb) this.f;
                ah7 ah7Var = (ah7) this.h;
                if (tLObject4 != null) {
                    TL_stories.TL_stories_peerStories tL_stories_peerStories = (TL_stories.TL_stories_peerStories) tLObject4;
                    ah7.s1(ncbVar.a).k4(tL_stories_peerStories.users, false);
                    ah7.s1(ncbVar.a).d4(tL_stories_peerStories.chats, false);
                    TL_stories.PeerStories peerStories = tL_stories_peerStories.stories;
                    if (!peerStories.stories.isEmpty()) {
                        ah7.s1(ncbVar.a).O1().c0(j8, peerStories);
                        ocb.n(peerStories, new j69((Object) ncbVar, (Object) view, j8, (Object) lcbVar, (byte) 13));
                        z = false;
                        if (j8 > 0 && (X1 = ah7Var.X1(Long.valueOf(j8))) != null) {
                            X1.stories_unavailable = true;
                            pj7.a0(ncbVar.a).o1(Collections.singletonList(X1), null, false, true);
                            ah7Var.j4(X1, false, false);
                        }
                        if (j8 < 0 && (M0 = ah7Var.M0(Long.valueOf(-j8))) != null) {
                            M0.stories_unavailable = true;
                            pj7.a0(ncbVar.a).o1(null, Collections.singletonList(M0), false, true);
                            ah7Var.b4(M0, false);
                        }
                        if (!z) {
                            view.invalidate();
                            ah7.s1(ncbVar.a).O1().g0(j8, false);
                            break;
                        }
                    }
                }
                z = true;
                if (j8 > 0) {
                    X1.stories_unavailable = true;
                    pj7.a0(ncbVar.a).o1(Collections.singletonList(X1), null, false, true);
                    ah7Var.j4(X1, false, false);
                }
                if (j8 < 0) {
                    M0.stories_unavailable = true;
                    pj7.a0(ncbVar.a).o1(null, Collections.singletonList(M0), false, true);
                    ah7Var.b4(M0, false);
                }
                if (!z) {
                }
                break;
            default:
                q4c q4cVar = (q4c) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                long j9 = this.b;
                TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) this.e;
                bm6 bm6Var = (bm6) this.f;
                l40 l40Var = (l40) this.h;
                TLRPC.TL_messages_forumTopics tL_messages_forumTopics2 = (TLRPC.TL_messages_forumTopics) tLObject5;
                q4cVar.getMessagesController().k4(tL_messages_forumTopics2.users, false);
                q4cVar.getMessagesController().d4(tL_messages_forumTopics2.chats, false);
                q4cVar.u(j9, tL_messages_forumTopics.topics, bm6Var, false, 2, -1);
                q4cVar.getMessagesStorage().E1(q4cVar.getConnectionsManager().getCurrentTime(), -j9, (List) q4cVar.a.f(j9), true);
                q4cVar.getMessagesStorage().l1(tL_messages_forumTopics.messages, false, true, false, 0, false, 0, 0L);
                if (l40Var != null) {
                    l40Var.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ pn1(Object obj, Object obj2, Object obj3, TLObject tLObject, Object obj4, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = tLObject;
        this.h = obj4;
        this.b = j;
    }
}
