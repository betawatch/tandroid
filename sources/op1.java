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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class op1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ op1(Object obj, Object obj2, long j, Object obj3, Object obj4, Object obj5, byte b) {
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
        TLRPC.User a2;
        byte b = 0;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                yx1 yx1Var = (yx1) this.c;
                g76 g76Var = (g76) this.d;
                long j = this.b;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) this.e;
                ArrayList arrayList = (ArrayList) this.f;
                qca qcaVar = (qca) this.h;
                g76Var.G0 = true;
                Activity parentActivity = yx1Var.getParentActivity();
                long j2 = tL_messageEntityFormattedDate.date;
                vq1 vq1Var = new vq1((Object) yx1Var, (Object) arrayList, j, (Object) qcaVar, (byte) 0);
                fp1 fp1Var = new fp1(qcaVar, b2);
                Pattern pattern = el.a;
                el.H(parentActivity, j, j2, 0, true, vq1Var, fp1Var, new bl(null), null);
                break;
            case 1:
                ((ConnectionsManager) this.c).lambda$sendRequestInternal$7((RequestDelegate) this.d, (TLObject) this.e, (TLRPC.TL_error) this.f, (RequestDelegateTimestamp) this.h, this.b);
                break;
            case 2:
                e eVar = (e) this.c;
                TLObject tLObject = (TLObject) this.d;
                vp7 vp7Var = (vp7) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                dp4 dp4Var = (dp4) this.h;
                long j3 = this.b;
                if (eVar.getContext() != null) {
                    if (tLObject instanceof TL_chatlists.TL_chatlists_exportedInvites) {
                        TL_chatlists.TL_chatlists_exportedInvites tL_chatlists_exportedInvites = (TL_chatlists.TL_chatlists_exportedInvites) tLObject;
                        eVar.getMessagesController().h4(tL_chatlists_exportedInvites.chats, false);
                        eVar.getMessagesController().o4(tL_chatlists_exportedInvites.users, false);
                        new un4(eVar, vp7Var, tL_chatlists_exportedInvites.invites).show();
                    } else if (tL_error == null || !"FILTER_ID_INVALID".equals(tL_error.text) || vp7Var.d()) {
                        xyb.v(null, 2131743325, d61.b0(eVar), null);
                    } else {
                        new un4(eVar, vp7Var, null).show();
                    }
                    if (dp4Var != null) {
                        cn.h3(dp4Var, Math.max(0L, 200 - (System.currentTimeMillis() - j3)));
                        break;
                    }
                }
                break;
            case 3:
                r18 r18Var = (r18) this.c;
                g76 g76Var2 = (g76) this.d;
                long j4 = this.b;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate2 = (TLRPC.TL_messageEntityFormattedDate) this.e;
                ArrayList arrayList2 = (ArrayList) this.f;
                qca qcaVar2 = (qca) this.h;
                g76Var2.G0 = true;
                Activity parentActivity2 = r18Var.a.getParentActivity();
                long j5 = tL_messageEntityFormattedDate2.date;
                vq1 vq1Var2 = new vq1((Object) r18Var, (Object) arrayList2, j4, (Object) qcaVar2, (byte) 5);
                fp1 fp1Var2 = new fp1(qcaVar2, b2);
                Pattern pattern2 = el.a;
                el.H(parentActivity2, j4, j5, 0, true, vq1Var2, fp1Var2, new bl(null), null);
                break;
            case 4:
                meb mebVar = (meb) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                String str = (String) this.e;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                long j6 = this.b;
                byte b3 = 4;
                if (!(tLObject2 instanceof TLRPC.TL_payments_paymentResult)) {
                    if (tL_error2 != null && "BALANCE_TOO_LOW".equals(tL_error2.text)) {
                        if (!pq7.v1(mebVar.a).n5()) {
                            mebVar.e2.setLoading(false);
                            ygb.d0(mebVar.getContext(), mebVar.K0);
                            break;
                        } else {
                            ygb v = ygb.v(mebVar.a, false);
                            vab vabVar = new vab(mebVar, j6, b3);
                            v.e = false;
                            v.n(vabVar, false, true);
                            v.e = true;
                            break;
                        }
                    } else {
                        mebVar.j().g0(tL_error2, false);
                        break;
                    }
                } else {
                    TLRPC.TL_payments_paymentResult tL_payments_paymentResult = (TLRPC.TL_payments_paymentResult) tLObject2;
                    pq7.v1(mebVar.a).o4(tL_payments_paymentResult.updates.users, false);
                    pq7.v1(mebVar.a).h4(tL_payments_paymentResult.updates.chats, false);
                    ygb.v(mebVar.a, false).Q(false);
                    ygb.v(mebVar.a, false).L();
                    if (!TextUtils.isEmpty(str) && (savedStarGift = mebVar.C2) != null) {
                        savedStarGift.flags &= -65537;
                        savedStarGift.prepaid_upgrade_hash = null;
                    }
                    mebVar.o2 = true;
                    mebVar.w3 = null;
                    mebVar.Z0(inputSavedStarGift, tL_payments_paymentResult.updates, new obb(mebVar, str, b3));
                    Utilities.d.b(new bcb(mebVar, tL_payments_paymentResult, b));
                    break;
                }
                break;
            case 5:
                ygb ygbVar = (ygb) this.c;
                boolean[] zArr = (boolean[]) this.d;
                long j7 = this.b;
                TLObject tLObject3 = (TLObject) this.e;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                dyc dycVar = (dyc) this.h;
                zArr[0] = true;
                ygbVar.e(j7, tLObject3, tL_textWithEntities, dycVar);
                break;
            case 6:
                jqb jqbVar = (jqb) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                long j8 = this.b;
                View view = (View) this.e;
                hqb hqbVar = (hqb) this.f;
                pq7 pq7Var = (pq7) this.h;
                if (tLObject4 != null) {
                    TL_stories.TL_stories_peerStories tL_stories_peerStories = (TL_stories.TL_stories_peerStories) tLObject4;
                    pq7.v1(jqbVar.a).o4(tL_stories_peerStories.users, false);
                    pq7.v1(jqbVar.a).h4(tL_stories_peerStories.chats, false);
                    TL_stories.PeerStories peerStories = tL_stories_peerStories.stories;
                    if (!peerStories.stories.isEmpty()) {
                        pq7.v1(jqbVar.a).R1().c0(j8, peerStories);
                        kqb.n(peerStories, new ti9((Object) jqbVar, (Object) view, j8, (Object) hqbVar, (byte) 13));
                        z = false;
                        if (j8 > 0 && (a2 = pq7Var.a2(Long.valueOf(j8))) != null) {
                            a2.stories_unavailable = true;
                            et7.a0(jqbVar.a).q1(Collections.singletonList(a2), null, false, true);
                            pq7Var.n4(a2, false, false);
                        }
                        if (j8 < 0 && (N0 = pq7Var.N0(Long.valueOf(-j8))) != null) {
                            N0.stories_unavailable = true;
                            et7.a0(jqbVar.a).q1(null, Collections.singletonList(N0), false, true);
                            pq7Var.f4(N0, false);
                        }
                        if (!z) {
                            view.invalidate();
                            pq7.v1(jqbVar.a).R1().g0(j8, false);
                            break;
                        }
                    }
                }
                z = true;
                if (j8 > 0) {
                    a2.stories_unavailable = true;
                    et7.a0(jqbVar.a).q1(Collections.singletonList(a2), null, false, true);
                    pq7Var.n4(a2, false, false);
                }
                if (j8 < 0) {
                    N0.stories_unavailable = true;
                    et7.a0(jqbVar.a).q1(null, Collections.singletonList(N0), false, true);
                    pq7Var.f4(N0, false);
                }
                if (!z) {
                }
                break;
            default:
                qjc qjcVar = (qjc) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                long j9 = this.b;
                TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) this.e;
                mv6 mv6Var = (mv6) this.f;
                g60 g60Var = (g60) this.h;
                TLRPC.TL_messages_forumTopics tL_messages_forumTopics2 = (TLRPC.TL_messages_forumTopics) tLObject5;
                qjcVar.getMessagesController().o4(tL_messages_forumTopics2.users, false);
                qjcVar.getMessagesController().h4(tL_messages_forumTopics2.chats, false);
                qjcVar.v(j9, tL_messages_forumTopics.topics, mv6Var, false, 2, -1);
                qjcVar.getMessagesStorage().G1(qjcVar.getConnectionsManager().getCurrentTime(), -j9, (List) qjcVar.a.f(j9), true);
                qjcVar.getMessagesStorage().n1(tL_messages_forumTopics.messages, false, true, false, 0, false, 0, 0L);
                if (g60Var != null) {
                    g60Var.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ op1(Object obj, Object obj2, Object obj3, TLObject tLObject, Object obj4, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = tLObject;
        this.h = obj4;
        this.b = j;
    }
}
