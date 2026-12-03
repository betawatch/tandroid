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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class on1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ on1(Object obj, Object obj2, long j, Object obj3, Object obj4, Object obj5, byte b) {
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
                bw1 bw1Var = (bw1) this.c;
                cy5 cy5Var = (cy5) this.d;
                long j = this.b;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) this.e;
                ArrayList arrayList = (ArrayList) this.f;
                wz9 wz9Var = (wz9) this.h;
                cy5Var.y0 = true;
                Activity parentActivity = bw1Var.getParentActivity();
                long j2 = tL_messageEntityFormattedDate.date;
                ko1 ko1Var = new ko1((Object) bw1Var, (Object) arrayList, j, (Object) wz9Var, (byte) 0);
                en1 en1Var = new en1(wz9Var, b2);
                Pattern pattern = qj.a;
                qj.H(parentActivity, j, j2, 0, true, ko1Var, en1Var, new nj(null), null);
                break;
            case 1:
                ((ConnectionsManager) this.c).lambda$sendRequestInternal$7((RequestDelegate) this.d, (TLObject) this.e, (TLRPC.TL_error) this.f, (RequestDelegateTimestamp) this.h, this.b);
                break;
            case 2:
                e eVar = (e) this.c;
                TLObject tLObject = (TLObject) this.d;
                fg7 fg7Var = (fg7) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                xx3 xx3Var = (xx3) this.h;
                long j3 = this.b;
                if (eVar.getContext() != null) {
                    if (tLObject instanceof TL_chatlists.TL_chatlists_exportedInvites) {
                        TL_chatlists.TL_chatlists_exportedInvites tL_chatlists_exportedInvites = (TL_chatlists.TL_chatlists_exportedInvites) tLObject;
                        eVar.getMessagesController().b4(tL_chatlists_exportedInvites.chats, false);
                        eVar.getMessagesController().i4(tL_chatlists_exportedInvites.users, false);
                        new th4(eVar, fg7Var, tL_chatlists_exportedInvites.invites).show();
                    } else if (tL_error == null || !"FILTER_ID_INVALID".equals(tL_error.text) || fg7Var.d()) {
                        utb.x(null, 2131743520, b41.b0(eVar), null);
                    } else {
                        new th4(eVar, fg7Var, null).show();
                    }
                    if (xx3Var != null) {
                        ol.e3(xx3Var, Math.max(0L, 200 - (System.currentTimeMillis() - j3)));
                        break;
                    }
                }
                break;
            case 3:
                gr7 gr7Var = (gr7) this.c;
                cy5 cy5Var2 = (cy5) this.d;
                long j4 = this.b;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate2 = (TLRPC.TL_messageEntityFormattedDate) this.e;
                ArrayList arrayList2 = (ArrayList) this.f;
                wz9 wz9Var2 = (wz9) this.h;
                cy5Var2.y0 = true;
                Activity parentActivity2 = gr7Var.a.getParentActivity();
                long j5 = tL_messageEntityFormattedDate2.date;
                ko1 ko1Var2 = new ko1((Object) gr7Var, (Object) arrayList2, j4, (Object) wz9Var2, (byte) 5);
                en1 en1Var2 = new en1(wz9Var2, b2);
                Pattern pattern2 = qj.a;
                qj.H(parentActivity2, j4, j5, 0, true, ko1Var2, en1Var2, new nj(null), null);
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
                        if (!zg7.s1(q0bVar.a).h5()) {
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
                    zg7.s1(q0bVar.a).i4(tL_payments_paymentResult.updates.users, false);
                    zg7.s1(q0bVar.a).b4(tL_payments_paymentResult.updates.chats, false);
                    c3b.v(q0bVar.a, false).Q(false);
                    c3b.v(q0bVar.a, false).L();
                    if (!TextUtils.isEmpty(str) && (savedStarGift = q0bVar.w2) != null) {
                        savedStarGift.flags &= -65537;
                        savedStarGift.prepaid_upgrade_hash = null;
                    }
                    q0bVar.i2 = true;
                    q0bVar.m3 = null;
                    q0bVar.X0(inputSavedStarGift, tL_payments_paymentResult.updates, new lxa(q0bVar, str, (byte) 4));
                    Utilities.d.c(new iya(q0bVar, tL_payments_paymentResult, b));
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
                mcb mcbVar = (mcb) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                long j8 = this.b;
                View view = (View) this.e;
                kcb kcbVar = (kcb) this.f;
                zg7 zg7Var = (zg7) this.h;
                if (tLObject4 != null) {
                    TL_stories.TL_stories_peerStories tL_stories_peerStories = (TL_stories.TL_stories_peerStories) tLObject4;
                    zg7.s1(mcbVar.a).i4(tL_stories_peerStories.users, false);
                    zg7.s1(mcbVar.a).b4(tL_stories_peerStories.chats, false);
                    TL_stories.PeerStories peerStories = tL_stories_peerStories.stories;
                    if (!peerStories.stories.isEmpty()) {
                        zg7.s1(mcbVar.a).O1().c0(j8, peerStories);
                        ncb.n(peerStories, new j69((Object) mcbVar, (Object) view, j8, (Object) kcbVar, (byte) 13));
                        z = false;
                        if (j8 > 0 && (X1 = zg7Var.X1(Long.valueOf(j8))) != null) {
                            X1.stories_unavailable = true;
                            pj7.a0(mcbVar.a).n1(Collections.singletonList(X1), null, false, true);
                            zg7Var.h4(X1, false, false);
                        }
                        if (j8 < 0 && (M0 = zg7Var.M0(Long.valueOf(-j8))) != null) {
                            M0.stories_unavailable = true;
                            pj7.a0(mcbVar.a).n1(null, Collections.singletonList(M0), false, true);
                            zg7Var.Z3(M0, false);
                        }
                        if (!z) {
                            view.invalidate();
                            zg7.s1(mcbVar.a).O1().g0(j8, false);
                            break;
                        }
                    }
                }
                z = true;
                if (j8 > 0) {
                    X1.stories_unavailable = true;
                    pj7.a0(mcbVar.a).n1(Collections.singletonList(X1), null, false, true);
                    zg7Var.h4(X1, false, false);
                }
                if (j8 < 0) {
                    M0.stories_unavailable = true;
                    pj7.a0(mcbVar.a).n1(null, Collections.singletonList(M0), false, true);
                    zg7Var.Z3(M0, false);
                }
                if (!z) {
                }
                break;
            default:
                q4c q4cVar = (q4c) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                long j9 = this.b;
                TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) this.e;
                am6 am6Var = (am6) this.f;
                k40 k40Var = (k40) this.h;
                TLRPC.TL_messages_forumTopics tL_messages_forumTopics2 = (TLRPC.TL_messages_forumTopics) tLObject5;
                q4cVar.getMessagesController().i4(tL_messages_forumTopics2.users, false);
                q4cVar.getMessagesController().b4(tL_messages_forumTopics2.chats, false);
                q4cVar.u(j9, tL_messages_forumTopics.topics, am6Var, false, 2, -1);
                q4cVar.getMessagesStorage().D1(q4cVar.getConnectionsManager().getCurrentTime(), -j9, (List) q4cVar.a.f(j9), true);
                q4cVar.getMessagesStorage().k1(tL_messages_forumTopics.messages, false, true, false, 0, false, 0, 0L);
                if (k40Var != null) {
                    k40Var.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ on1(Object obj, Object obj2, Object obj3, TLObject tLObject, Object obj4, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = tLObject;
        this.h = obj4;
        this.b = j;
    }
}
