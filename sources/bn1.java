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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ bn1(Object obj, Object obj2, long j, Object obj3, Object obj4, Object obj5, byte b) {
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
                ov1 ov1Var = (ov1) this.c;
                ix5 ix5Var = (ix5) this.d;
                long j = this.b;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) this.e;
                ArrayList arrayList = (ArrayList) this.f;
                fz9 fz9Var = (fz9) this.h;
                ix5Var.y0 = true;
                Activity parentActivity = ov1Var.getParentActivity();
                long j2 = tL_messageEntityFormattedDate.date;
                xn1 xn1Var = new xn1((Object) ov1Var, (Object) arrayList, j, (Object) fz9Var, (byte) 0);
                rm1 rm1Var = new rm1(fz9Var, b2);
                Pattern pattern = ij.a;
                ij.H(parentActivity, j, j2, 0, true, xn1Var, rm1Var, new fj(null), null);
                break;
            case 1:
                ((ConnectionsManager) this.c).lambda$sendRequestInternal$7((RequestDelegate) this.d, (TLObject) this.e, (TLRPC.TL_error) this.f, (RequestDelegateTimestamp) this.h, this.b);
                break;
            case 2:
                e eVar = (e) this.c;
                TLObject tLObject = (TLObject) this.d;
                lf7 lf7Var = (lf7) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                px3 px3Var = (px3) this.h;
                long j3 = this.b;
                if (eVar.getContext() != null) {
                    if (tLObject instanceof TL_chatlists.TL_chatlists_exportedInvites) {
                        TL_chatlists.TL_chatlists_exportedInvites tL_chatlists_exportedInvites = (TL_chatlists.TL_chatlists_exportedInvites) tLObject;
                        eVar.getMessagesController().c4(tL_chatlists_exportedInvites.chats, false);
                        eVar.getMessagesController().j4(tL_chatlists_exportedInvites.users, false);
                        new yg4(eVar, lf7Var, tL_chatlists_exportedInvites.invites).show();
                    } else if (tL_error == null || !"FILTER_ID_INVALID".equals(tL_error.text) || lf7Var.d()) {
                        nsb.y(null, 2131743526, p31.b0(eVar), null);
                    } else {
                        new yg4(eVar, lf7Var, null).show();
                    }
                    if (px3Var != null) {
                        gl.e3(px3Var, Math.max(0L, 200 - (System.currentTimeMillis() - j3)));
                        break;
                    }
                }
                break;
            case 3:
                pq7 pq7Var = (pq7) this.c;
                ix5 ix5Var2 = (ix5) this.d;
                long j4 = this.b;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate2 = (TLRPC.TL_messageEntityFormattedDate) this.e;
                ArrayList arrayList2 = (ArrayList) this.f;
                fz9 fz9Var2 = (fz9) this.h;
                ix5Var2.y0 = true;
                Activity parentActivity2 = pq7Var.a.getParentActivity();
                long j5 = tL_messageEntityFormattedDate2.date;
                xn1 xn1Var2 = new xn1((Object) pq7Var, (Object) arrayList2, j4, (Object) fz9Var2, (byte) 5);
                rm1 rm1Var2 = new rm1(fz9Var2, b2);
                Pattern pattern2 = ij.a;
                ij.H(parentActivity2, j4, j5, 0, true, xn1Var2, rm1Var2, new fj(null), null);
                break;
            case 4:
                wza wzaVar = (wza) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                String str = (String) this.e;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                long j6 = this.b;
                if (!(tLObject2 instanceof TLRPC.TL_payments_paymentResult)) {
                    if (tL_error2 != null && "BALANCE_TOO_LOW".equals(tL_error2.text)) {
                        if (!fg7.s1(wzaVar.a).i5()) {
                            wzaVar.b2.setLoading(false);
                            i2b.d0(wzaVar.getContext(), wzaVar.H0);
                            break;
                        } else {
                            i2b v = i2b.v(wzaVar.a, false);
                            jwa jwaVar = new jwa(wzaVar, j6, (byte) 5);
                            v.e = false;
                            v.n(jwaVar, false, true);
                            v.e = true;
                            break;
                        }
                    } else {
                        wzaVar.j().g0(tL_error2, false);
                        break;
                    }
                } else {
                    TLRPC.TL_payments_paymentResult tL_payments_paymentResult = (TLRPC.TL_payments_paymentResult) tLObject2;
                    fg7.s1(wzaVar.a).j4(tL_payments_paymentResult.updates.users, false);
                    fg7.s1(wzaVar.a).c4(tL_payments_paymentResult.updates.chats, false);
                    i2b.v(wzaVar.a, false).Q(false);
                    i2b.v(wzaVar.a, false).L();
                    if (!TextUtils.isEmpty(str) && (savedStarGift = wzaVar.w2) != null) {
                        savedStarGift.flags &= -65537;
                        savedStarGift.prepaid_upgrade_hash = null;
                    }
                    wzaVar.i2 = true;
                    wzaVar.m3 = null;
                    wzaVar.X0(inputSavedStarGift, tL_payments_paymentResult.updates, new rwa(wzaVar, str, (byte) 4));
                    Utilities.d.c(new oxa(wzaVar, tL_payments_paymentResult, b));
                    break;
                }
                break;
            case 5:
                i2b i2bVar = (i2b) this.c;
                boolean[] zArr = (boolean[]) this.d;
                long j7 = this.b;
                TLObject tLObject3 = (TLObject) this.e;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                lhc lhcVar = (lhc) this.h;
                zArr[0] = true;
                i2bVar.e(j7, tLObject3, tL_textWithEntities, lhcVar);
                break;
            case 6:
                sbb sbbVar = (sbb) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                long j8 = this.b;
                View view = (View) this.e;
                qbb qbbVar = (qbb) this.f;
                fg7 fg7Var = (fg7) this.h;
                if (tLObject4 != null) {
                    TL_stories.TL_stories_peerStories tL_stories_peerStories = (TL_stories.TL_stories_peerStories) tLObject4;
                    fg7.s1(sbbVar.a).j4(tL_stories_peerStories.users, false);
                    fg7.s1(sbbVar.a).c4(tL_stories_peerStories.chats, false);
                    TL_stories.PeerStories peerStories = tL_stories_peerStories.stories;
                    if (!peerStories.stories.isEmpty()) {
                        fg7.s1(sbbVar.a).O1().c0(j8, peerStories);
                        tbb.n(peerStories, new p59((Object) sbbVar, (Object) view, j8, (Object) qbbVar, (byte) 13));
                        z = false;
                        if (j8 > 0 && (X1 = fg7Var.X1(Long.valueOf(j8))) != null) {
                            X1.stories_unavailable = true;
                            vi7.a0(sbbVar.a).n1(Collections.singletonList(X1), null, false, true);
                            fg7Var.i4(X1, false, false);
                        }
                        if (j8 < 0 && (M0 = fg7Var.M0(Long.valueOf(-j8))) != null) {
                            M0.stories_unavailable = true;
                            vi7.a0(sbbVar.a).n1(null, Collections.singletonList(M0), false, true);
                            fg7Var.a4(M0, false);
                        }
                        if (!z) {
                            view.invalidate();
                            fg7.s1(sbbVar.a).O1().g0(j8, false);
                            break;
                        }
                    }
                }
                z = true;
                if (j8 > 0) {
                    X1.stories_unavailable = true;
                    vi7.a0(sbbVar.a).n1(Collections.singletonList(X1), null, false, true);
                    fg7Var.i4(X1, false, false);
                }
                if (j8 < 0) {
                    M0.stories_unavailable = true;
                    vi7.a0(sbbVar.a).n1(null, Collections.singletonList(M0), false, true);
                    fg7Var.a4(M0, false);
                }
                if (!z) {
                }
                break;
            default:
                v3c v3cVar = (v3c) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                long j9 = this.b;
                TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) this.e;
                gl6 gl6Var = (gl6) this.f;
                x30 x30Var = (x30) this.h;
                TLRPC.TL_messages_forumTopics tL_messages_forumTopics2 = (TLRPC.TL_messages_forumTopics) tLObject5;
                v3cVar.getMessagesController().j4(tL_messages_forumTopics2.users, false);
                v3cVar.getMessagesController().c4(tL_messages_forumTopics2.chats, false);
                v3cVar.u(j9, tL_messages_forumTopics.topics, gl6Var, false, 2, -1);
                v3cVar.getMessagesStorage().D1(v3cVar.getConnectionsManager().getCurrentTime(), -j9, (List) v3cVar.a.f(j9), true);
                v3cVar.getMessagesStorage().k1(tL_messages_forumTopics.messages, false, true, false, 0, false, 0, 0L);
                if (x30Var != null) {
                    x30Var.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ bn1(Object obj, Object obj2, Object obj3, TLObject tLObject, Object obj4, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = tLObject;
        this.h = obj4;
        this.b = j;
    }
}
