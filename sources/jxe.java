// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class jxe extends c6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ xxe b;

    public jxe(xxe xxeVar, Context context) {
        this.b = xxeVar;
        this.a = context;
    }

    @Override // c6
    public final void b(int i) {
        int i2;
        tyb tybVar;
        wwe wweVar;
        int i3;
        boolean z;
        uxe uxeVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        xxe xxeVar = this.b;
        wwe wweVar2 = xxeVar.s;
        ArrayList arrayList = xxeVar.b;
        HashSet hashSet = xxeVar.e0;
        long j = xxeVar.a;
        if (i == -1) {
            if (hashSet.size() <= 0) {
                xxeVar.finishFragment();
                return;
            }
            xxeVar.L0();
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = null;
        int i4 = 0;
        switch (i) {
            case 1:
                wwe wweVar3 = xxeVar.getMessagesController().m4;
                wweVar3.getClass();
                vud vudVar = new vud();
                vudVar.channel = wweVar3.getMessagesController().j1(j);
                vudVar.enabled = true;
                wweVar3.getConnectionsManager().sendRequest(vudVar, new dra(wweVar3, (byte) 13));
                xxeVar.M = true;
                yv1 yv1Var = new yv1(zt6.k(j, "chat_id"));
                yv1Var.Sa = true;
                xxeVar.presentFragment(yv1Var);
                break;
            case 2:
                dxb P0 = xxeVar.getMessagesController().P0(j);
                dxb dxbVar = xxeVar.N;
                if (dxbVar != null && (tybVar = dxbVar.participants) != null) {
                    P0.participants = tybVar;
                }
                if (P0 != null) {
                    sp6 sp6Var = new sp6();
                    if (P0.participants != null) {
                        while (i4 < P0.participants.participants.size()) {
                            sp6Var.k(P0.participants.participants.get(i4).user_id, null);
                            i4++;
                        }
                    }
                    long j2 = P0.id;
                    i2 = ((e) xxeVar).currentAccount;
                    hxe hxeVar = new hxe(this, this.a, i2, sp6Var, P0.id, xxeVar, j2);
                    hxeVar.e2 = new k12((Object) this, j2, (byte) 15);
                    hxeVar.show();
                    break;
                }
                break;
            case 3:
                cwe n0 = cwe.n0(j, 0L);
                xxeVar.presentFragment(n0);
                nm.i3(new wve(n0, (byte) 1), 200L);
                break;
            case 4:
            case 5:
                if (hashSet.size() > 0) {
                    xxeVar.G0 = true;
                    xxeVar.R0 = true;
                    wwe wweVar4 = xxeVar.s;
                    long j3 = xxeVar.a;
                    int intValue = ((Integer) hashSet.iterator().next()).intValue();
                    if (i == 4) {
                        wweVar = wweVar4;
                        i3 = intValue;
                        z = true;
                    } else {
                        wweVar = wweVar4;
                        i3 = intValue;
                        z = false;
                    }
                    wweVar.u(j3, i3, z, xxeVar);
                }
                xxeVar.L0();
                break;
            case 6:
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    xxeVar.getNotificationsController().G(-j, ((Integer) it.next()).intValue(), xxeVar.F0);
                }
                xxeVar.L0();
                break;
            case 7:
                xxeVar.M0(hashSet, new axe(this, (byte) 1));
                break;
            case 8:
                ArrayList arrayList2 = new ArrayList(hashSet);
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    TLRPC.TL_forumTopic g = wweVar2.g(j, ((Integer) arrayList2.get(i5)).intValue());
                    if (g != null) {
                        xxeVar.getMessagesController().z3(-j, g.id);
                        mk7 messagesController = xxeVar.getMessagesController();
                        long j4 = -j;
                        int i6 = g.top_message;
                        TLRPC.Message message = g.topMessage;
                        messagesController.u3(j4, i6, 0, message != null ? message.date : 0, false, g.id, 0, true, 0);
                        xxeVar.getMessagesStorage().l2(g.top_message, 0, xxeVar.a, g.id);
                    }
                }
                xxeVar.L0();
                break;
            case 9:
            case 10:
                xxeVar.R0 = true;
                ArrayList arrayList3 = new ArrayList(hashSet);
                for (int i7 = 0; i7 < arrayList3.size(); i7++) {
                    wweVar2.A(((Integer) arrayList3.get(i7)).intValue(), j, i == 9);
                }
                xxeVar.L0();
                break;
            case 11:
                bxb O0 = xxeVar.getMessagesController().O0(Long.valueOf(j));
                qk.r(xxeVar, false, O0, null, false, true, false, false, new hv9(this, O0, (byte) 20));
                break;
            case 12:
            case 13:
                int i8 = 0;
                while (true) {
                    if (i8 < xxeVar.R.getChildCount()) {
                        View childAt = xxeVar.R.getChildAt(i8);
                        if ((childAt instanceof uxe) && (tL_forumTopic = (uxeVar = (uxe) childAt).Q) != null && tL_forumTopic.id == 1) {
                            tL_forumTopic2 = tL_forumTopic;
                        } else {
                            i8++;
                        }
                    } else {
                        uxeVar = null;
                    }
                }
                if (tL_forumTopic2 == null) {
                    while (true) {
                        if (i4 < arrayList.size()) {
                            if (arrayList.get(i4) == null || ((qxe) arrayList.get(i4)).c == null || ((qxe) arrayList.get(i4)).c.id != 1) {
                                i4++;
                            } else {
                                tL_forumTopic2 = ((qxe) arrayList.get(i4)).c;
                            }
                        }
                    }
                }
                if (tL_forumTopic2 != null) {
                    if (xxeVar.y <= 0) {
                        xxeVar.I = true;
                        xxeVar.H = (byte) 2;
                    }
                    xxeVar.getMessagesController().m4.B(1, j, tL_forumTopic2.hidden);
                    if (uxeVar != null) {
                        xxeVar.g1 = uxeVar;
                    }
                    kxe kxeVar = xxeVar.R;
                    boolean z2 = !tL_forumTopic2.hidden;
                    int i9 = vxe.r3;
                    kxeVar.K1(z2, uxeVar);
                    xxeVar.h1(true, true);
                    if (uxeVar != null) {
                        uxeVar.setTopicIcon(uxeVar.g5);
                    }
                }
                xxeVar.L0();
                break;
            case 14:
                if (qe2.N(xxeVar.getMessagesController().O0(Long.valueOf(j)))) {
                    hq0 hq0Var = new hq0(-j);
                    ujd ujdVar = xxeVar.b0;
                    hq0Var.X = ujdVar;
                    if (ujdVar != null) {
                        hq0Var.getMessagesController().I0().b(hq0Var.V, hq0Var.X, new aq0(hq0Var, (byte) 0));
                    }
                    xxeVar.presentFragment(hq0Var);
                    break;
                } else {
                    xxeVar.getNotificationCenter().k(ex7.t3, Long.valueOf(-j));
                    break;
                }
            case 15:
                ml9.B0(-j, xxeVar);
                break;
        }
    }
}
