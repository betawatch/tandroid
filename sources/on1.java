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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
                ny5 ny5Var = (ny5) this.d;
                long j = this.b;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) this.e;
                ArrayList arrayList = (ArrayList) this.f;
                d1a d1aVar = (d1a) this.h;
                ny5Var.F0 = true;
                Activity parentActivity = bw1Var.getParentActivity();
                long j2 = tL_messageEntityFormattedDate.date;
                zo1 zo1Var = new zo1((Object) bw1Var, (Object) arrayList, j, (Object) d1aVar, (byte) 0);
                en1 en1Var = new en1(d1aVar, b2);
                Pattern pattern = rj.a;
                rj.H(parentActivity, j, j2, 0, true, zo1Var, en1Var, new oj(null), null);
                break;
            case 1:
                ((ConnectionsManager) this.c).lambda$sendRequestInternal$7((RequestDelegate) this.d, (TLObject) this.e, (TLRPC.TL_error) this.f, (RequestDelegateTimestamp) this.h, this.b);
                break;
            case 2:
                e eVar = (e) this.c;
                TLObject tLObject = (TLObject) this.d;
                qg7 qg7Var = (qg7) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                zx3 zx3Var = (zx3) this.h;
                long j3 = this.b;
                if (eVar.getContext() != null) {
                    if (tLObject instanceof TL_chatlists.TL_chatlists_exportedInvites) {
                        TL_chatlists.TL_chatlists_exportedInvites tL_chatlists_exportedInvites = (TL_chatlists.TL_chatlists_exportedInvites) tLObject;
                        eVar.getMessagesController().d4(tL_chatlists_exportedInvites.chats, false);
                        eVar.getMessagesController().k4(tL_chatlists_exportedInvites.users, false);
                        new ei4(eVar, qg7Var, tL_chatlists_exportedInvites.invites).show();
                    } else if (tL_error == null || !"FILTER_ID_INVALID".equals(tL_error.text) || qg7Var.d()) {
                        wub.y(null, 2131743475, c41.b0(eVar), null);
                    } else {
                        new ei4(eVar, qg7Var, null).show();
                    }
                    if (zx3Var != null) {
                        pl.f3(zx3Var, Math.max(0L, 200 - (System.currentTimeMillis() - j3)));
                        break;
                    }
                }
                break;
            case 3:
                bs7 bs7Var = (bs7) this.c;
                ny5 ny5Var2 = (ny5) this.d;
                long j4 = this.b;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate2 = (TLRPC.TL_messageEntityFormattedDate) this.e;
                ArrayList arrayList2 = (ArrayList) this.f;
                d1a d1aVar2 = (d1a) this.h;
                ny5Var2.F0 = true;
                Activity parentActivity2 = bs7Var.a.getParentActivity();
                long j5 = tL_messageEntityFormattedDate2.date;
                zo1 zo1Var2 = new zo1((Object) bs7Var, (Object) arrayList2, j4, (Object) d1aVar2, (byte) 5);
                en1 en1Var2 = new en1(d1aVar2, b2);
                Pattern pattern2 = rj.a;
                rj.H(parentActivity2, j4, j5, 0, true, zo1Var2, en1Var2, new oj(null), null);
                break;
            case 4:
                d2b d2bVar = (d2b) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                String str = (String) this.e;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                long j6 = this.b;
                if (!(tLObject2 instanceof TLRPC.TL_payments_paymentResult)) {
                    if (tL_error2 != null && "BALANCE_TOO_LOW".equals(tL_error2.text)) {
                        if (!kh7.s1(d2bVar.a).j5()) {
                            d2bVar.b2.setLoading(false);
                            o4b.d0(d2bVar.getContext(), d2bVar.H0);
                            break;
                        } else {
                            o4b v = o4b.v(d2bVar.a, false);
                            rya ryaVar = new rya(d2bVar, j6, (byte) 5);
                            v.e = false;
                            v.n(ryaVar, false, true);
                            v.e = true;
                            break;
                        }
                    } else {
                        d2bVar.j().g0(tL_error2, false);
                        break;
                    }
                } else {
                    TLRPC.TL_payments_paymentResult tL_payments_paymentResult = (TLRPC.TL_payments_paymentResult) tLObject2;
                    kh7.s1(d2bVar.a).k4(tL_payments_paymentResult.updates.users, false);
                    kh7.s1(d2bVar.a).d4(tL_payments_paymentResult.updates.chats, false);
                    o4b.v(d2bVar.a, false).Q(false);
                    o4b.v(d2bVar.a, false).L();
                    if (!TextUtils.isEmpty(str) && (savedStarGift = d2bVar.w2) != null) {
                        savedStarGift.flags &= -65537;
                        savedStarGift.prepaid_upgrade_hash = null;
                    }
                    d2bVar.i2 = true;
                    d2bVar.m3 = null;
                    d2bVar.X0(inputSavedStarGift, tL_payments_paymentResult.updates, new zya(d2bVar, str, (byte) 4));
                    Utilities.d.b(new wza(d2bVar, tL_payments_paymentResult, b));
                    break;
                }
                break;
            case 5:
                o4b o4bVar = (o4b) this.c;
                boolean[] zArr = (boolean[]) this.d;
                long j7 = this.b;
                TLObject tLObject3 = (TLObject) this.e;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                yjc yjcVar = (yjc) this.h;
                zArr[0] = true;
                o4bVar.e(j7, tLObject3, tL_textWithEntities, yjcVar);
                break;
            case 6:
                ceb cebVar = (ceb) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                long j8 = this.b;
                View view = (View) this.e;
                aeb aebVar = (aeb) this.f;
                kh7 kh7Var = (kh7) this.h;
                if (tLObject4 != null) {
                    TL_stories.TL_stories_peerStories tL_stories_peerStories = (TL_stories.TL_stories_peerStories) tLObject4;
                    kh7.s1(cebVar.a).k4(tL_stories_peerStories.users, false);
                    kh7.s1(cebVar.a).d4(tL_stories_peerStories.chats, false);
                    TL_stories.PeerStories peerStories = tL_stories_peerStories.stories;
                    if (!peerStories.stories.isEmpty()) {
                        kh7.s1(cebVar.a).O1().c0(j8, peerStories);
                        deb.n(peerStories, new s79((Object) cebVar, (Object) view, j8, (Object) aebVar, (byte) 13));
                        z = false;
                        if (j8 > 0 && (X1 = kh7Var.X1(Long.valueOf(j8))) != null) {
                            X1.stories_unavailable = true;
                            ak7.a0(cebVar.a).o1(Collections.singletonList(X1), null, false, true);
                            kh7Var.j4(X1, false, false);
                        }
                        if (j8 < 0 && (M0 = kh7Var.M0(Long.valueOf(-j8))) != null) {
                            M0.stories_unavailable = true;
                            ak7.a0(cebVar.a).o1(null, Collections.singletonList(M0), false, true);
                            kh7Var.b4(M0, false);
                        }
                        if (!z) {
                            view.invalidate();
                            kh7.s1(cebVar.a).O1().g0(j8, false);
                            break;
                        }
                    }
                }
                z = true;
                if (j8 > 0) {
                    X1.stories_unavailable = true;
                    ak7.a0(cebVar.a).o1(Collections.singletonList(X1), null, false, true);
                    kh7Var.j4(X1, false, false);
                }
                if (j8 < 0) {
                    M0.stories_unavailable = true;
                    ak7.a0(cebVar.a).o1(null, Collections.singletonList(M0), false, true);
                    kh7Var.b4(M0, false);
                }
                if (!z) {
                }
                break;
            default:
                e6c e6cVar = (e6c) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                long j9 = this.b;
                TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) this.e;
                lm6 lm6Var = (lm6) this.f;
                l40 l40Var = (l40) this.h;
                TLRPC.TL_messages_forumTopics tL_messages_forumTopics2 = (TLRPC.TL_messages_forumTopics) tLObject5;
                e6cVar.getMessagesController().k4(tL_messages_forumTopics2.users, false);
                e6cVar.getMessagesController().d4(tL_messages_forumTopics2.chats, false);
                e6cVar.u(j9, tL_messages_forumTopics.topics, lm6Var, false, 2, -1);
                e6cVar.getMessagesStorage().E1(e6cVar.getConnectionsManager().getCurrentTime(), -j9, (List) e6cVar.a.f(j9), true);
                e6cVar.getMessagesStorage().l1(tL_messages_forumTopics.messages, false, true, false, 0, false, 0, 0L);
                if (l40Var != null) {
                    l40Var.run();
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
