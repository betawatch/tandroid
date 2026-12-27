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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hp1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ hp1(Object obj, Object obj2, long j, Object obj3, Object obj4, Object obj5, byte b) {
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
        TLRPC.Chat O0;
        TLRPC.User b2;
        byte b = 0;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                qx1 qx1Var = (qx1) this.c;
                w66 w66Var = (w66) this.d;
                long j = this.b;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) this.e;
                ArrayList arrayList = (ArrayList) this.f;
                jba jbaVar = (jba) this.h;
                w66Var.J0 = true;
                Activity parentActivity = qx1Var.getParentActivity();
                long j2 = tL_messageEntityFormattedDate.date;
                oq1 oq1Var = new oq1((Object) qx1Var, (Object) arrayList, j, (Object) jbaVar, (byte) 0);
                yo1 yo1Var = new yo1(jbaVar, b3);
                Pattern pattern = dl.a;
                dl.H(parentActivity, j, j2, 0, true, oq1Var, yo1Var, new al(null), null);
                break;
            case 1:
                ((ConnectionsManager) this.c).lambda$sendRequestInternal$6((RequestDelegate) this.d, (TLObject) this.e, (TLRPC.TL_error) this.f, (RequestDelegateTimestamp) this.h, this.b);
                break;
            case 2:
                e eVar = (e) this.c;
                TLObject tLObject = (TLObject) this.d;
                cp7 cp7Var = (cp7) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                ap4 ap4Var = (ap4) this.h;
                long j3 = this.b;
                if (eVar.getContext() != null) {
                    if (tLObject instanceof phc) {
                        phc phcVar = (phc) tLObject;
                        eVar.getMessagesController().j4(phcVar.chats, false);
                        eVar.getMessagesController().q4(phcVar.users, false);
                        new mn4(eVar, cp7Var, phcVar.invites).show();
                    } else if (tL_error == null || !"FILTER_ID_INVALID".equals(tL_error.text) || cp7Var.d()) {
                        uwb.v(null, 2131743328, w51.b0(eVar), null);
                    } else {
                        new mn4(eVar, cp7Var, null).show();
                    }
                    if (ap4Var != null) {
                        an.i3(ap4Var, Math.max(0L, 200 - (System.currentTimeMillis() - j3)));
                        break;
                    }
                }
                break;
            case 3:
                y08 y08Var = (y08) this.c;
                w66 w66Var2 = (w66) this.d;
                long j4 = this.b;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate2 = (TLRPC.TL_messageEntityFormattedDate) this.e;
                ArrayList arrayList2 = (ArrayList) this.f;
                jba jbaVar2 = (jba) this.h;
                w66Var2.J0 = true;
                Activity parentActivity2 = y08Var.a.getParentActivity();
                long j5 = tL_messageEntityFormattedDate2.date;
                oq1 oq1Var2 = new oq1((Object) y08Var, (Object) arrayList2, j4, (Object) jbaVar2, (byte) 5);
                yo1 yo1Var2 = new yo1(jbaVar2, b3);
                Pattern pattern2 = dl.a;
                dl.H(parentActivity2, j4, j5, 0, true, oq1Var2, yo1Var2, new al(null), null);
                break;
            case 4:
                hdb hdbVar = (hdb) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                String str = (String) this.e;
                m3c m3cVar = (m3c) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                long j6 = this.b;
                byte b4 = 4;
                if (!(tLObject2 instanceof zmc)) {
                    if (tL_error2 != null && "BALANCE_TOO_LOW".equals(tL_error2.text)) {
                        if (!wp7.w1(hdbVar.a).p5()) {
                            hdbVar.e2.setLoading(false);
                            tfb.d0(hdbVar.getContext(), hdbVar.K0);
                            break;
                        } else {
                            tfb v = tfb.v(hdbVar.a, false);
                            p9b p9bVar = new p9b(hdbVar, j6, b4);
                            v.e = false;
                            v.n(p9bVar, false, true);
                            v.e = true;
                            break;
                        }
                    } else {
                        hdbVar.j().g0(tL_error2, false);
                        break;
                    }
                } else {
                    zmc zmcVar = (zmc) tLObject2;
                    wp7.w1(hdbVar.a).q4(zmcVar.updates.users, false);
                    wp7.w1(hdbVar.a).j4(zmcVar.updates.chats, false);
                    tfb.v(hdbVar.a, false).Q(false);
                    tfb.v(hdbVar.a, false).L();
                    if (!TextUtils.isEmpty(str) && (savedStarGift = hdbVar.C2) != null) {
                        savedStarGift.flags &= -65537;
                        savedStarGift.prepaid_upgrade_hash = null;
                    }
                    hdbVar.o2 = true;
                    hdbVar.w3 = null;
                    hdbVar.Z0(m3cVar, zmcVar.updates, new gab(hdbVar, str, b4));
                    Utilities.d.b(new vab(hdbVar, zmcVar, b));
                    break;
                }
                break;
            case 5:
                tfb tfbVar = (tfb) this.c;
                boolean[] zArr = (boolean[]) this.d;
                long j7 = this.b;
                TLObject tLObject3 = (TLObject) this.e;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                xfe xfeVar = (xfe) this.h;
                zArr[0] = true;
                tfbVar.e(j7, tLObject3, tL_textWithEntities, xfeVar);
                break;
            case 6:
                dpb dpbVar = (dpb) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                long j8 = this.b;
                View view = (View) this.e;
                bpb bpbVar = (bpb) this.f;
                wp7 wp7Var = (wp7) this.h;
                if (tLObject4 != null) {
                    soc socVar = (soc) tLObject4;
                    wp7.w1(dpbVar.a).q4(socVar.users, false);
                    wp7.w1(dpbVar.a).j4(socVar.chats, false);
                    TL_stories.PeerStories peerStories = socVar.stories;
                    if (!peerStories.stories.isEmpty()) {
                        wp7.w1(dpbVar.a).S1().c0(j8, peerStories);
                        epb.n(peerStories, new oh9((Object) dpbVar, (Object) view, j8, (Object) bpbVar, (byte) 13));
                        z = false;
                        if (j8 > 0 && (b2 = wp7Var.b2(Long.valueOf(j8))) != null) {
                            b2.stories_unavailable = true;
                            ms7.b0(dpbVar.a).r1(Collections.singletonList(b2), null, false, true);
                            wp7Var.p4(b2, false, false);
                        }
                        if (j8 < 0 && (O0 = wp7Var.O0(Long.valueOf(-j8))) != null) {
                            O0.stories_unavailable = true;
                            ms7.b0(dpbVar.a).r1(null, Collections.singletonList(O0), false, true);
                            wp7Var.h4(O0, false);
                        }
                        if (!z) {
                            view.invalidate();
                            wp7.w1(dpbVar.a).S1().g0(j8, false);
                            break;
                        }
                    }
                }
                z = true;
                if (j8 > 0) {
                    b2.stories_unavailable = true;
                    ms7.b0(dpbVar.a).r1(Collections.singletonList(b2), null, false, true);
                    wp7Var.p4(b2, false, false);
                }
                if (j8 < 0) {
                    O0.stories_unavailable = true;
                    ms7.b0(dpbVar.a).r1(null, Collections.singletonList(O0), false, true);
                    wp7Var.h4(O0, false);
                }
                if (!z) {
                }
                break;
            default:
                h1e h1eVar = (h1e) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                long j9 = this.b;
                TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) this.e;
                dv6 dv6Var = (dv6) this.f;
                e60 e60Var = (e60) this.h;
                TLRPC.TL_messages_forumTopics tL_messages_forumTopics2 = (TLRPC.TL_messages_forumTopics) tLObject5;
                h1eVar.getMessagesController().q4(tL_messages_forumTopics2.users, false);
                h1eVar.getMessagesController().j4(tL_messages_forumTopics2.chats, false);
                h1eVar.v(j9, tL_messages_forumTopics.topics, dv6Var, false, 2, -1);
                h1eVar.getMessagesStorage().H1(h1eVar.getConnectionsManager().getCurrentTime(), -j9, (List) h1eVar.a.f(j9), true);
                h1eVar.getMessagesStorage().o1(tL_messages_forumTopics.messages, false, true, false, 0, false, 0, 0L);
                if (e60Var != null) {
                    e60Var.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ hp1(Object obj, Object obj2, Object obj3, TLObject tLObject, Object obj4, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = tLObject;
        this.h = obj4;
        this.b = j;
    }
}
