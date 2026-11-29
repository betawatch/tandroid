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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ nn1(Object obj, Object obj2, long j, Object obj3, Object obj4, Object obj5, byte b) {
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
        TLRPC.Chat N0;
        TLRPC.User Y1;
        byte b = 1;
        byte b2 = 0;
        switch (this.a) {
            case 0:
                zv1 zv1Var = (zv1) this.c;
                bw5 bw5Var = (bw5) this.d;
                long j = this.b;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) this.e;
                ArrayList arrayList = (ArrayList) this.f;
                ex9 ex9Var = (ex9) this.h;
                bw5Var.t0 = true;
                Activity parentActivity = zv1Var.getParentActivity();
                long j2 = tL_messageEntityFormattedDate.date;
                jo1 jo1Var = new jo1((Object) zv1Var, (Object) arrayList, j, (Object) ex9Var, (byte) 0);
                dn1 dn1Var = new dn1(ex9Var, b);
                Pattern pattern = jk.a;
                jk.H(parentActivity, j, j2, 0, true, jo1Var, dn1Var, new gk(null), null);
                break;
            case 1:
                ((ConnectionsManager) this.c).lambda$sendRequestInternal$7((RequestDelegate) this.d, (TLObject) this.e, (TLRPC.TL_error) this.f, (RequestDelegateTimestamp) this.h, this.b);
                break;
            case 2:
                e eVar = (e) this.c;
                TLObject tLObject = (TLObject) this.d;
                ee7 ee7Var = (ee7) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                zw3 zw3Var = (zw3) this.h;
                long j3 = this.b;
                if (eVar.getContext() != null) {
                    if (tLObject instanceof TL_chatlists.TL_chatlists_exportedInvites) {
                        TL_chatlists.TL_chatlists_exportedInvites tL_chatlists_exportedInvites = (TL_chatlists.TL_chatlists_exportedInvites) tLObject;
                        eVar.getMessagesController().d4(tL_chatlists_exportedInvites.chats, false);
                        eVar.getMessagesController().k4(tL_chatlists_exportedInvites.users, false);
                        new eg4(eVar, ee7Var, tL_chatlists_exportedInvites.invites).show();
                    } else if (tL_error == null || !"FILTER_ID_INVALID".equals(tL_error.text) || ee7Var.d()) {
                        yqb.x(null, 2131743502, d41.b0(eVar), null);
                    } else {
                        new eg4(eVar, ee7Var, null).show();
                    }
                    if (zw3Var != null) {
                        hm.d3(zw3Var, Math.max(0L, 200 - (System.currentTimeMillis() - j3)));
                        break;
                    }
                }
                break;
            case 3:
                sxa sxaVar = (sxa) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                String str = (String) this.e;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                long j4 = this.b;
                if (!(tLObject2 instanceof TLRPC.TL_payments_paymentResult)) {
                    if (tL_error2 != null && "BALANCE_TOO_LOW".equals(tL_error2.text)) {
                        if (!ye7.t1(sxaVar.a).j5()) {
                            sxaVar.f2.setLoading(false);
                            e0b.d0(sxaVar.getContext(), sxaVar.J0);
                            break;
                        } else {
                            e0b v = e0b.v(sxaVar.a, false);
                            gua guaVar = new gua(sxaVar, j4, (byte) 5);
                            v.e = false;
                            v.n(guaVar, false, true);
                            v.e = true;
                            break;
                        }
                    } else {
                        sxaVar.j().g0(tL_error2, false);
                        break;
                    }
                } else {
                    TLRPC.TL_payments_paymentResult tL_payments_paymentResult = (TLRPC.TL_payments_paymentResult) tLObject2;
                    ye7.t1(sxaVar.a).k4(tL_payments_paymentResult.updates.users, false);
                    ye7.t1(sxaVar.a).d4(tL_payments_paymentResult.updates.chats, false);
                    e0b.v(sxaVar.a, false).Q(false);
                    e0b.v(sxaVar.a, false).L();
                    if (!TextUtils.isEmpty(str) && (savedStarGift = sxaVar.A2) != null) {
                        savedStarGift.flags &= -65537;
                        savedStarGift.prepaid_upgrade_hash = null;
                    }
                    sxaVar.m2 = true;
                    sxaVar.q3 = null;
                    sxaVar.d1(inputSavedStarGift, tL_payments_paymentResult.updates, new oua(sxaVar, str, (byte) 4));
                    Utilities.d.c(new kva(sxaVar, tL_payments_paymentResult, b2));
                    break;
                }
                break;
            case 4:
                e0b e0bVar = (e0b) this.c;
                boolean[] zArr = (boolean[]) this.d;
                long j5 = this.b;
                TLObject tLObject3 = (TLObject) this.e;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                kfc kfcVar = (kfc) this.h;
                zArr[0] = true;
                e0bVar.e(j5, tLObject3, tL_textWithEntities, kfcVar);
                break;
            case 5:
                p9b p9bVar = (p9b) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                long j6 = this.b;
                View view = (View) this.e;
                n9b n9bVar = (n9b) this.f;
                ye7 ye7Var = (ye7) this.h;
                if (tLObject4 != null) {
                    TL_stories.TL_stories_peerStories tL_stories_peerStories = (TL_stories.TL_stories_peerStories) tLObject4;
                    ye7.t1(p9bVar.a).k4(tL_stories_peerStories.users, false);
                    ye7.t1(p9bVar.a).d4(tL_stories_peerStories.chats, false);
                    TL_stories.PeerStories peerStories = tL_stories_peerStories.stories;
                    if (!peerStories.stories.isEmpty()) {
                        ye7.t1(p9bVar.a).P1().c0(j6, peerStories);
                        q9b.n(peerStories, new o39((Object) p9bVar, (Object) view, j6, (Object) n9bVar, (byte) 13));
                        z = false;
                        if (j6 > 0 && (Y1 = ye7Var.Y1(Long.valueOf(j6))) != null) {
                            Y1.stories_unavailable = true;
                            nh7.a0(p9bVar.a).n1(Collections.singletonList(Y1), null, false, true);
                            ye7Var.j4(Y1, false, false);
                        }
                        if (j6 < 0 && (N0 = ye7Var.N0(Long.valueOf(-j6))) != null) {
                            N0.stories_unavailable = true;
                            nh7.a0(p9bVar.a).n1(null, Collections.singletonList(N0), false, true);
                            ye7Var.b4(N0, false);
                        }
                        if (!z) {
                            view.invalidate();
                            ye7.t1(p9bVar.a).P1().g0(j6, false);
                            break;
                        }
                    }
                }
                z = true;
                if (j6 > 0) {
                    Y1.stories_unavailable = true;
                    nh7.a0(p9bVar.a).n1(Collections.singletonList(Y1), null, false, true);
                    ye7Var.j4(Y1, false, false);
                }
                if (j6 < 0) {
                    N0.stories_unavailable = true;
                    nh7.a0(p9bVar.a).n1(null, Collections.singletonList(N0), false, true);
                    ye7Var.b4(N0, false);
                }
                if (!z) {
                }
                break;
            default:
                s1c s1cVar = (s1c) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                long j7 = this.b;
                TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) this.e;
                zj6 zj6Var = (zj6) this.f;
                n40 n40Var = (n40) this.h;
                TLRPC.TL_messages_forumTopics tL_messages_forumTopics2 = (TLRPC.TL_messages_forumTopics) tLObject5;
                s1cVar.getMessagesController().k4(tL_messages_forumTopics2.users, false);
                s1cVar.getMessagesController().d4(tL_messages_forumTopics2.chats, false);
                s1cVar.u(j7, tL_messages_forumTopics.topics, zj6Var, false, 2, -1);
                s1cVar.getMessagesStorage().D1(s1cVar.getConnectionsManager().getCurrentTime(), -j7, (List) s1cVar.a.f(j7), true);
                s1cVar.getMessagesStorage().k1(tL_messages_forumTopics.messages, false, true, false, 0, false, 0, 0L);
                if (n40Var != null) {
                    n40Var.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ nn1(Object obj, Object obj2, Object obj3, TLObject tLObject, Object obj4, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = tLObject;
        this.h = obj4;
        this.b = j;
    }
}
