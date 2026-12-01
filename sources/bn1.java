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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
                hx5 hx5Var = (hx5) this.d;
                long j = this.b;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) this.e;
                ArrayList arrayList = (ArrayList) this.f;
                gz9 gz9Var = (gz9) this.h;
                hx5Var.y0 = true;
                Activity parentActivity = ov1Var.getParentActivity();
                long j2 = tL_messageEntityFormattedDate.date;
                xn1 xn1Var = new xn1((Object) ov1Var, (Object) arrayList, j, (Object) gz9Var, (byte) 0);
                rm1 rm1Var = new rm1(gz9Var, b2);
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
                zw3 zw3Var = (zw3) this.h;
                long j3 = this.b;
                if (eVar.getContext() != null) {
                    if (tLObject instanceof TL_chatlists.TL_chatlists_exportedInvites) {
                        TL_chatlists.TL_chatlists_exportedInvites tL_chatlists_exportedInvites = (TL_chatlists.TL_chatlists_exportedInvites) tLObject;
                        eVar.getMessagesController().c4(tL_chatlists_exportedInvites.chats, false);
                        eVar.getMessagesController().j4(tL_chatlists_exportedInvites.users, false);
                        new xg4(eVar, lf7Var, tL_chatlists_exportedInvites.invites).show();
                    } else if (tL_error == null || !"FILTER_ID_INVALID".equals(tL_error.text) || lf7Var.d()) {
                        psb.y(null, 2131743524, p31.b0(eVar), null);
                    } else {
                        new xg4(eVar, lf7Var, null).show();
                    }
                    if (zw3Var != null) {
                        gl.e3(zw3Var, Math.max(0L, 200 - (System.currentTimeMillis() - j3)));
                        break;
                    }
                }
                break;
            case 3:
                qq7 qq7Var = (qq7) this.c;
                hx5 hx5Var2 = (hx5) this.d;
                long j4 = this.b;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate2 = (TLRPC.TL_messageEntityFormattedDate) this.e;
                ArrayList arrayList2 = (ArrayList) this.f;
                gz9 gz9Var2 = (gz9) this.h;
                hx5Var2.y0 = true;
                Activity parentActivity2 = qq7Var.a.getParentActivity();
                long j5 = tL_messageEntityFormattedDate2.date;
                xn1 xn1Var2 = new xn1((Object) qq7Var, (Object) arrayList2, j4, (Object) gz9Var2, (byte) 5);
                rm1 rm1Var2 = new rm1(gz9Var2, b2);
                Pattern pattern2 = ij.a;
                ij.H(parentActivity2, j4, j5, 0, true, xn1Var2, rm1Var2, new fj(null), null);
                break;
            case 4:
                xza xzaVar = (xza) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                String str = (String) this.e;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                long j6 = this.b;
                if (!(tLObject2 instanceof TLRPC.TL_payments_paymentResult)) {
                    if (tL_error2 != null && "BALANCE_TOO_LOW".equals(tL_error2.text)) {
                        if (!fg7.s1(xzaVar.a).i5()) {
                            xzaVar.b2.setLoading(false);
                            j2b.d0(xzaVar.getContext(), xzaVar.H0);
                            break;
                        } else {
                            j2b v = j2b.v(xzaVar.a, false);
                            kwa kwaVar = new kwa(xzaVar, j6, (byte) 5);
                            v.e = false;
                            v.n(kwaVar, false, true);
                            v.e = true;
                            break;
                        }
                    } else {
                        xzaVar.j().g0(tL_error2, false);
                        break;
                    }
                } else {
                    TLRPC.TL_payments_paymentResult tL_payments_paymentResult = (TLRPC.TL_payments_paymentResult) tLObject2;
                    fg7.s1(xzaVar.a).j4(tL_payments_paymentResult.updates.users, false);
                    fg7.s1(xzaVar.a).c4(tL_payments_paymentResult.updates.chats, false);
                    j2b.v(xzaVar.a, false).Q(false);
                    j2b.v(xzaVar.a, false).L();
                    if (!TextUtils.isEmpty(str) && (savedStarGift = xzaVar.w2) != null) {
                        savedStarGift.flags &= -65537;
                        savedStarGift.prepaid_upgrade_hash = null;
                    }
                    xzaVar.i2 = true;
                    xzaVar.m3 = null;
                    xzaVar.X0(inputSavedStarGift, tL_payments_paymentResult.updates, new swa(xzaVar, str, (byte) 4));
                    Utilities.d.c(new pxa(xzaVar, tL_payments_paymentResult, b));
                    break;
                }
                break;
            case 5:
                j2b j2bVar = (j2b) this.c;
                boolean[] zArr = (boolean[]) this.d;
                long j7 = this.b;
                TLObject tLObject3 = (TLObject) this.e;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                ohc ohcVar = (ohc) this.h;
                zArr[0] = true;
                j2bVar.e(j7, tLObject3, tL_textWithEntities, ohcVar);
                break;
            case 6:
                ubb ubbVar = (ubb) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                long j8 = this.b;
                View view = (View) this.e;
                sbb sbbVar = (sbb) this.f;
                fg7 fg7Var = (fg7) this.h;
                if (tLObject4 != null) {
                    TL_stories.TL_stories_peerStories tL_stories_peerStories = (TL_stories.TL_stories_peerStories) tLObject4;
                    fg7.s1(ubbVar.a).j4(tL_stories_peerStories.users, false);
                    fg7.s1(ubbVar.a).c4(tL_stories_peerStories.chats, false);
                    TL_stories.PeerStories peerStories = tL_stories_peerStories.stories;
                    if (!peerStories.stories.isEmpty()) {
                        fg7.s1(ubbVar.a).O1().c0(j8, peerStories);
                        vbb.n(peerStories, new r59((Object) ubbVar, (Object) view, j8, (Object) sbbVar, (byte) 13));
                        z = false;
                        if (j8 > 0 && (X1 = fg7Var.X1(Long.valueOf(j8))) != null) {
                            X1.stories_unavailable = true;
                            vi7.a0(ubbVar.a).n1(Collections.singletonList(X1), null, false, true);
                            fg7Var.i4(X1, false, false);
                        }
                        if (j8 < 0 && (M0 = fg7Var.M0(Long.valueOf(-j8))) != null) {
                            M0.stories_unavailable = true;
                            vi7.a0(ubbVar.a).n1(null, Collections.singletonList(M0), false, true);
                            fg7Var.a4(M0, false);
                        }
                        if (!z) {
                            view.invalidate();
                            fg7.s1(ubbVar.a).O1().g0(j8, false);
                            break;
                        }
                    }
                }
                z = true;
                if (j8 > 0) {
                    X1.stories_unavailable = true;
                    vi7.a0(ubbVar.a).n1(Collections.singletonList(X1), null, false, true);
                    fg7Var.i4(X1, false, false);
                }
                if (j8 < 0) {
                    M0.stories_unavailable = true;
                    vi7.a0(ubbVar.a).n1(null, Collections.singletonList(M0), false, true);
                    fg7Var.a4(M0, false);
                }
                if (!z) {
                }
                break;
            default:
                x3c x3cVar = (x3c) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                long j9 = this.b;
                TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) this.e;
                fl6 fl6Var = (fl6) this.f;
                x30 x30Var = (x30) this.h;
                TLRPC.TL_messages_forumTopics tL_messages_forumTopics2 = (TLRPC.TL_messages_forumTopics) tLObject5;
                x3cVar.getMessagesController().j4(tL_messages_forumTopics2.users, false);
                x3cVar.getMessagesController().c4(tL_messages_forumTopics2.chats, false);
                x3cVar.u(j9, tL_messages_forumTopics.topics, fl6Var, false, 2, -1);
                x3cVar.getMessagesStorage().D1(x3cVar.getConnectionsManager().getCurrentTime(), -j9, (List) x3cVar.a.f(j9), true);
                x3cVar.getMessagesStorage().k1(tL_messages_forumTopics.messages, false, true, false, 0, false, 0, 0L);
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
