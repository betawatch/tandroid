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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pm1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ pm1(Object obj, Object obj2, long j, Object obj3, Object obj4, Object obj5, byte b) {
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
                cv1 cv1Var = (cv1) this.c;
                jw5 jw5Var = (jw5) this.d;
                long j = this.b;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) this.e;
                ArrayList arrayList = (ArrayList) this.f;
                dy9 dy9Var = (dy9) this.h;
                jw5Var.y0 = true;
                Activity parentActivity = cv1Var.getParentActivity();
                long j2 = tL_messageEntityFormattedDate.date;
                ln1 ln1Var = new ln1((Object) cv1Var, (Object) arrayList, j, (Object) dy9Var, (byte) 0);
                fm1 fm1Var = new fm1(dy9Var, b2);
                Pattern pattern = jj.a;
                jj.H(parentActivity, j, j2, 0, true, ln1Var, fm1Var, new gj(null), null);
                break;
            case 1:
                ((ConnectionsManager) this.c).lambda$sendRequestInternal$7((RequestDelegate) this.d, (TLObject) this.e, (TLRPC.TL_error) this.f, (RequestDelegateTimestamp) this.h, this.b);
                break;
            case 2:
                e eVar = (e) this.c;
                TLObject tLObject = (TLObject) this.d;
                ke7 ke7Var = (ke7) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                xw3 xw3Var = (xw3) this.h;
                long j3 = this.b;
                if (eVar.getContext() != null) {
                    if (tLObject instanceof TL_chatlists.TL_chatlists_exportedInvites) {
                        TL_chatlists.TL_chatlists_exportedInvites tL_chatlists_exportedInvites = (TL_chatlists.TL_chatlists_exportedInvites) tLObject;
                        eVar.getMessagesController().c4(tL_chatlists_exportedInvites.chats, false);
                        eVar.getMessagesController().j4(tL_chatlists_exportedInvites.users, false);
                        new dg4(eVar, ke7Var, tL_chatlists_exportedInvites.invites).show();
                    } else if (tL_error == null || !"FILTER_ID_INVALID".equals(tL_error.text) || ke7Var.d()) {
                        irb.y(null, 2131743526, e31.b0(eVar), null);
                    } else {
                        new dg4(eVar, ke7Var, null).show();
                    }
                    if (xw3Var != null) {
                        hl.e3(xw3Var, Math.max(0L, 200 - (System.currentTimeMillis() - j3)));
                        break;
                    }
                }
                break;
            case 3:
                np7 np7Var = (np7) this.c;
                jw5 jw5Var2 = (jw5) this.d;
                long j4 = this.b;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate2 = (TLRPC.TL_messageEntityFormattedDate) this.e;
                ArrayList arrayList2 = (ArrayList) this.f;
                dy9 dy9Var2 = (dy9) this.h;
                jw5Var2.y0 = true;
                Activity parentActivity2 = np7Var.a.getParentActivity();
                long j5 = tL_messageEntityFormattedDate2.date;
                ln1 ln1Var2 = new ln1((Object) np7Var, (Object) arrayList2, j4, (Object) dy9Var2, (byte) 5);
                fm1 fm1Var2 = new fm1(dy9Var2, b2);
                Pattern pattern2 = jj.a;
                jj.H(parentActivity2, j4, j5, 0, true, ln1Var2, fm1Var2, new gj(null), null);
                break;
            case 4:
                sya syaVar = (sya) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                String str = (String) this.e;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                long j6 = this.b;
                if (!(tLObject2 instanceof TLRPC.TL_payments_paymentResult)) {
                    if (tL_error2 != null && "BALANCE_TOO_LOW".equals(tL_error2.text)) {
                        if (!ef7.s1(syaVar.a).i5()) {
                            syaVar.f2.setLoading(false);
                            e1b.d0(syaVar.getContext(), syaVar.J0);
                            break;
                        } else {
                            e1b v = e1b.v(syaVar.a, false);
                            fva fvaVar = new fva(syaVar, j6, (byte) 5);
                            v.e = false;
                            v.n(fvaVar, false, true);
                            v.e = true;
                            break;
                        }
                    } else {
                        syaVar.j().g0(tL_error2, false);
                        break;
                    }
                } else {
                    TLRPC.TL_payments_paymentResult tL_payments_paymentResult = (TLRPC.TL_payments_paymentResult) tLObject2;
                    ef7.s1(syaVar.a).j4(tL_payments_paymentResult.updates.users, false);
                    ef7.s1(syaVar.a).c4(tL_payments_paymentResult.updates.chats, false);
                    e1b.v(syaVar.a, false).Q(false);
                    e1b.v(syaVar.a, false).L();
                    if (!TextUtils.isEmpty(str) && (savedStarGift = syaVar.A2) != null) {
                        savedStarGift.flags &= -65537;
                        savedStarGift.prepaid_upgrade_hash = null;
                    }
                    syaVar.m2 = true;
                    syaVar.q3 = null;
                    syaVar.d1(inputSavedStarGift, tL_payments_paymentResult.updates, new nva(syaVar, str, (byte) 4));
                    Utilities.d.c(new kwa(syaVar, tL_payments_paymentResult, b));
                    break;
                }
                break;
            case 5:
                e1b e1bVar = (e1b) this.c;
                boolean[] zArr = (boolean[]) this.d;
                long j7 = this.b;
                TLObject tLObject3 = (TLObject) this.e;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                ggc ggcVar = (ggc) this.h;
                zArr[0] = true;
                e1bVar.e(j7, tLObject3, tL_textWithEntities, ggcVar);
                break;
            case 6:
                oab oabVar = (oab) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                long j8 = this.b;
                View view = (View) this.e;
                mab mabVar = (mab) this.f;
                ef7 ef7Var = (ef7) this.h;
                if (tLObject4 != null) {
                    TL_stories.TL_stories_peerStories tL_stories_peerStories = (TL_stories.TL_stories_peerStories) tLObject4;
                    ef7.s1(oabVar.a).j4(tL_stories_peerStories.users, false);
                    ef7.s1(oabVar.a).c4(tL_stories_peerStories.chats, false);
                    TL_stories.PeerStories peerStories = tL_stories_peerStories.stories;
                    if (!peerStories.stories.isEmpty()) {
                        ef7.s1(oabVar.a).O1().c0(j8, peerStories);
                        pab.n(peerStories, new n49((Object) oabVar, (Object) view, j8, (Object) mabVar, (byte) 13));
                        z = false;
                        if (j8 > 0 && (X1 = ef7Var.X1(Long.valueOf(j8))) != null) {
                            X1.stories_unavailable = true;
                            uh7.a0(oabVar.a).n1(Collections.singletonList(X1), null, false, true);
                            ef7Var.i4(X1, false, false);
                        }
                        if (j8 < 0 && (M0 = ef7Var.M0(Long.valueOf(-j8))) != null) {
                            M0.stories_unavailable = true;
                            uh7.a0(oabVar.a).n1(null, Collections.singletonList(M0), false, true);
                            ef7Var.a4(M0, false);
                        }
                        if (!z) {
                            view.invalidate();
                            ef7.s1(oabVar.a).O1().g0(j8, false);
                            break;
                        }
                    }
                }
                z = true;
                if (j8 > 0) {
                    X1.stories_unavailable = true;
                    uh7.a0(oabVar.a).n1(Collections.singletonList(X1), null, false, true);
                    ef7Var.i4(X1, false, false);
                }
                if (j8 < 0) {
                    M0.stories_unavailable = true;
                    uh7.a0(oabVar.a).n1(null, Collections.singletonList(M0), false, true);
                    ef7Var.a4(M0, false);
                }
                if (!z) {
                }
                break;
            default:
                p2c p2cVar = (p2c) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                long j9 = this.b;
                TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) this.e;
                ik6 ik6Var = (ik6) this.f;
                n30 n30Var = (n30) this.h;
                TLRPC.TL_messages_forumTopics tL_messages_forumTopics2 = (TLRPC.TL_messages_forumTopics) tLObject5;
                p2cVar.getMessagesController().j4(tL_messages_forumTopics2.users, false);
                p2cVar.getMessagesController().c4(tL_messages_forumTopics2.chats, false);
                p2cVar.u(j9, tL_messages_forumTopics.topics, ik6Var, false, 2, -1);
                p2cVar.getMessagesStorage().D1(p2cVar.getConnectionsManager().getCurrentTime(), -j9, (List) p2cVar.a.f(j9), true);
                p2cVar.getMessagesStorage().k1(tL_messages_forumTopics.messages, false, true, false, 0, false, 0, 0L);
                if (n30Var != null) {
                    n30Var.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ pm1(Object obj, Object obj2, Object obj3, TLObject tLObject, Object obj4, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = tLObject;
        this.h = obj4;
        this.b = j;
    }
}
