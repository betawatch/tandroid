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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ rn1(Object obj, Object obj2, long j, Object obj3, Object obj4, Object obj5, byte b) {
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
        TLRPC.User Z1;
        byte b = 0;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                zv1 zv1Var = (zv1) this.c;
                g16 g16Var = (g16) this.d;
                long j = this.b;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) this.e;
                ArrayList arrayList = (ArrayList) this.f;
                g5a g5aVar = (g5a) this.h;
                g16Var.G0 = true;
                Activity parentActivity = zv1Var.getParentActivity();
                long j2 = tL_messageEntityFormattedDate.date;
                cp1 cp1Var = new cp1((Object) zv1Var, (Object) arrayList, j, (Object) g5aVar, (byte) 0);
                in1 in1Var = new in1(g5aVar, b2);
                Pattern pattern = dk.a;
                dk.H(parentActivity, j, j2, 0, true, cp1Var, in1Var, new ak(null), null);
                break;
            case 1:
                ((ConnectionsManager) this.c).lambda$sendRequestInternal$7((RequestDelegate) this.d, (TLObject) this.e, (TLRPC.TL_error) this.f, (RequestDelegateTimestamp) this.h, this.b);
                break;
            case 2:
                e eVar = (e) this.c;
                TLObject tLObject = (TLObject) this.d;
                vj7 vj7Var = (vj7) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                nz3 nz3Var = (nz3) this.h;
                long j3 = this.b;
                if (eVar.getContext() != null) {
                    if (tLObject instanceof TL_chatlists.TL_chatlists_exportedInvites) {
                        TL_chatlists.TL_chatlists_exportedInvites tL_chatlists_exportedInvites = (TL_chatlists.TL_chatlists_exportedInvites) tLObject;
                        eVar.getMessagesController().f4(tL_chatlists_exportedInvites.chats, false);
                        eVar.getMessagesController().m4(tL_chatlists_exportedInvites.users, false);
                        new yi4(eVar, vj7Var, tL_chatlists_exportedInvites.invites).show();
                    } else if (tL_error == null || !"FILTER_ID_INVALID".equals(tL_error.text) || vj7Var.d()) {
                        m0c.x(null, 2131743356, j41.b0(eVar), null);
                    } else {
                        new yi4(eVar, vj7Var, null).show();
                    }
                    if (nz3Var != null) {
                        bm.h3(nz3Var, Math.max(0L, 200 - (System.currentTimeMillis() - j3)));
                        break;
                    }
                }
                break;
            case 3:
                hv7 hv7Var = (hv7) this.c;
                g16 g16Var2 = (g16) this.d;
                long j4 = this.b;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate2 = (TLRPC.TL_messageEntityFormattedDate) this.e;
                ArrayList arrayList2 = (ArrayList) this.f;
                g5a g5aVar2 = (g5a) this.h;
                g16Var2.G0 = true;
                Activity parentActivity2 = hv7Var.a.getParentActivity();
                long j5 = tL_messageEntityFormattedDate2.date;
                cp1 cp1Var2 = new cp1((Object) hv7Var, (Object) arrayList2, j4, (Object) g5aVar2, (byte) 5);
                in1 in1Var2 = new in1(g5aVar2, b2);
                Pattern pattern2 = dk.a;
                dk.H(parentActivity2, j4, j5, 0, true, cp1Var2, in1Var2, new ak(null), null);
                break;
            case 4:
                o6b o6bVar = (o6b) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                String str = (String) this.e;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                long j6 = this.b;
                byte b3 = 4;
                if (!(tLObject2 instanceof TLRPC.TL_payments_paymentResult)) {
                    if (tL_error2 != null && "BALANCE_TOO_LOW".equals(tL_error2.text)) {
                        if (!pk7.u1(o6bVar.a).l5()) {
                            o6bVar.b2.setLoading(false);
                            a9b.d0(o6bVar.getContext(), o6bVar.H0);
                            break;
                        } else {
                            a9b v = a9b.v(o6bVar.a, false);
                            a3b a3bVar = new a3b(o6bVar, j6, b3);
                            v.e = false;
                            v.n(a3bVar, false, true);
                            v.e = true;
                            break;
                        }
                    } else {
                        o6bVar.j().g0(tL_error2, false);
                        break;
                    }
                } else {
                    TLRPC.TL_payments_paymentResult tL_payments_paymentResult = (TLRPC.TL_payments_paymentResult) tLObject2;
                    pk7.u1(o6bVar.a).m4(tL_payments_paymentResult.updates.users, false);
                    pk7.u1(o6bVar.a).f4(tL_payments_paymentResult.updates.chats, false);
                    a9b.v(o6bVar.a, false).Q(false);
                    a9b.v(o6bVar.a, false).L();
                    if (!TextUtils.isEmpty(str) && (savedStarGift = o6bVar.z2) != null) {
                        savedStarGift.flags &= -65537;
                        savedStarGift.prepaid_upgrade_hash = null;
                    }
                    o6bVar.l2 = true;
                    o6bVar.t3 = null;
                    o6bVar.Z0(inputSavedStarGift, tL_payments_paymentResult.updates, new r3b(o6bVar, str, b3));
                    Utilities.d.b(new f4b(o6bVar, tL_payments_paymentResult, b));
                    break;
                }
                break;
            case 5:
                a9b a9bVar = (a9b) this.c;
                boolean[] zArr = (boolean[]) this.d;
                long j7 = this.b;
                TLObject tLObject3 = (TLObject) this.e;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                vpc vpcVar = (vpc) this.h;
                zArr[0] = true;
                a9bVar.e(j7, tLObject3, tL_textWithEntities, vpcVar);
                break;
            case 6:
                nib nibVar = (nib) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                long j8 = this.b;
                View view = (View) this.e;
                lib libVar = (lib) this.f;
                pk7 pk7Var = (pk7) this.h;
                if (tLObject4 != null) {
                    TL_stories.TL_stories_peerStories tL_stories_peerStories = (TL_stories.TL_stories_peerStories) tLObject4;
                    pk7.u1(nibVar.a).m4(tL_stories_peerStories.users, false);
                    pk7.u1(nibVar.a).f4(tL_stories_peerStories.chats, false);
                    TL_stories.PeerStories peerStories = tL_stories_peerStories.stories;
                    if (!peerStories.stories.isEmpty()) {
                        pk7.u1(nibVar.a).Q1().c0(j8, peerStories);
                        oib.n(peerStories, new zb9((Object) nibVar, (Object) view, j8, (Object) libVar, (byte) 13));
                        z = false;
                        if (j8 > 0 && (Z1 = pk7Var.Z1(Long.valueOf(j8))) != null) {
                            Z1.stories_unavailable = true;
                            en7.a0(nibVar.a).q1(Collections.singletonList(Z1), null, false, true);
                            pk7Var.l4(Z1, false, false);
                        }
                        if (j8 < 0 && (M0 = pk7Var.M0(Long.valueOf(-j8))) != null) {
                            M0.stories_unavailable = true;
                            en7.a0(nibVar.a).q1(null, Collections.singletonList(M0), false, true);
                            pk7Var.d4(M0, false);
                        }
                        if (!z) {
                            view.invalidate();
                            pk7.u1(nibVar.a).Q1().g0(j8, false);
                            break;
                        }
                    }
                }
                z = true;
                if (j8 > 0) {
                    Z1.stories_unavailable = true;
                    en7.a0(nibVar.a).q1(Collections.singletonList(Z1), null, false, true);
                    pk7Var.l4(Z1, false, false);
                }
                if (j8 < 0) {
                    M0.stories_unavailable = true;
                    en7.a0(nibVar.a).q1(null, Collections.singletonList(M0), false, true);
                    pk7Var.d4(M0, false);
                }
                if (!z) {
                }
                break;
            default:
                sbc sbcVar = (sbc) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                long j9 = this.b;
                TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) this.e;
                kp6 kp6Var = (kp6) this.f;
                w40 w40Var = (w40) this.h;
                TLRPC.TL_messages_forumTopics tL_messages_forumTopics2 = (TLRPC.TL_messages_forumTopics) tLObject5;
                sbcVar.getMessagesController().m4(tL_messages_forumTopics2.users, false);
                sbcVar.getMessagesController().f4(tL_messages_forumTopics2.chats, false);
                sbcVar.v(j9, tL_messages_forumTopics.topics, kp6Var, false, 2, -1);
                sbcVar.getMessagesStorage().G1(sbcVar.getConnectionsManager().getCurrentTime(), -j9, (List) sbcVar.a.f(j9), true);
                sbcVar.getMessagesStorage().n1(tL_messages_forumTopics.messages, false, true, false, 0, false, 0, 0L);
                if (w40Var != null) {
                    w40Var.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ rn1(Object obj, Object obj2, Object obj3, TLObject tLObject, Object obj4, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = tLObject;
        this.h = obj4;
        this.b = j;
    }
}
