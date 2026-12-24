// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_channels_toggleViewForumAsMessages;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ecc extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ scc b;

    public ecc(scc sccVar, Context context) {
        this.b = sccVar;
        this.a = context;
    }

    @Override // d6
    public final void b(int i) {
        int i2;
        TLRPC.ChatParticipants chatParticipants;
        sbc sbcVar;
        int i3;
        boolean z;
        pcc pccVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        scc sccVar = this.b;
        sbc sbcVar2 = sccVar.s;
        ArrayList arrayList = sccVar.b;
        HashSet hashSet = sccVar.b0;
        long j = sccVar.a;
        if (i == -1) {
            if (hashSet.size() <= 0) {
                sccVar.finishFragment();
                return;
            }
            sccVar.E0();
        }
        byte b = 14;
        TLRPC.TL_forumTopic tL_forumTopic2 = null;
        int i4 = 0;
        switch (i) {
            case 1:
                sbc sbcVar3 = sccVar.getMessagesController().j4;
                sbcVar3.getClass();
                TLMethod_channels_toggleViewForumAsMessages tLMethod_channels_toggleViewForumAsMessages = new TLMethod_channels_toggleViewForumAsMessages();
                tLMethod_channels_toggleViewForumAsMessages.channel = sbcVar3.getMessagesController().h1(j);
                tLMethod_channels_toggleViewForumAsMessages.enabled = true;
                sbcVar3.getConnectionsManager().sendRequest(tLMethod_channels_toggleViewForumAsMessages, new mca(sbcVar3, (byte) 14));
                sccVar.J = true;
                zv1 zv1Var = new zv1(j47.k(j, "chat_id"));
                zv1Var.Na = true;
                sccVar.presentFragment(zv1Var);
                break;
            case 2:
                TLRPC.ChatFull N0 = sccVar.getMessagesController().N0(j);
                TLRPC.ChatFull chatFull = sccVar.K;
                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                    N0.participants = chatParticipants;
                }
                if (N0 != null) {
                    kp6 kp6Var = new kp6();
                    if (N0.participants != null) {
                        while (i4 < N0.participants.participants.size()) {
                            kp6Var.k(N0.participants.participants.get(i4).user_id, null);
                            i4++;
                        }
                    }
                    long j2 = N0.id;
                    i2 = ((e) sccVar).currentAccount;
                    ccc cccVar = new ccc(this, this.a, i2, kp6Var, N0.id, sccVar, j2);
                    cccVar.b2 = new f12(this, j2, b);
                    cccVar.show();
                    break;
                }
                break;
            case 3:
                yac f0 = yac.f0(j, 0L);
                sccVar.presentFragment(f0);
                bm.h3(new tac(f0, (byte) 1), 200L);
                break;
            case 4:
            case 5:
                if (hashSet.size() > 0) {
                    sccVar.D0 = true;
                    sccVar.O0 = true;
                    sbc sbcVar4 = sccVar.s;
                    long j3 = sccVar.a;
                    int intValue = ((Integer) hashSet.iterator().next()).intValue();
                    if (i == 4) {
                        sbcVar = sbcVar4;
                        i3 = intValue;
                        z = true;
                    } else {
                        sbcVar = sbcVar4;
                        i3 = intValue;
                        z = false;
                    }
                    sbcVar.u(j3, i3, z, sccVar);
                }
                sccVar.E0();
                break;
            case 6:
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    sccVar.getNotificationsController().G(-j, ((Integer) it.next()).intValue(), sccVar.C0);
                }
                sccVar.E0();
                break;
            case 7:
                sccVar.F0(hashSet, new eyb(this, (byte) 15));
                break;
            case 8:
                ArrayList arrayList2 = new ArrayList(hashSet);
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    TLRPC.TL_forumTopic g = sbcVar2.g(j, ((Integer) arrayList2.get(i5)).intValue());
                    if (g != null) {
                        sccVar.getMessagesController().y3(-j, g.id);
                        pk7 messagesController = sccVar.getMessagesController();
                        long j4 = -j;
                        int i6 = g.top_message;
                        TLRPC.Message message = g.topMessage;
                        messagesController.t3(j4, i6, 0, message != null ? message.date : 0, false, g.id, 0, true, 0);
                        sccVar.getMessagesStorage().j2(g.top_message, 0, sccVar.a, g.id);
                    }
                }
                sccVar.E0();
                break;
            case 9:
            case 10:
                sccVar.O0 = true;
                ArrayList arrayList3 = new ArrayList(hashSet);
                for (int i7 = 0; i7 < arrayList3.size(); i7++) {
                    sbcVar2.A(((Integer) arrayList3.get(i7)).intValue(), j, i == 9);
                }
                sccVar.E0();
                break;
            case 11:
                TLRPC.Chat M0 = sccVar.getMessagesController().M0(Long.valueOf(j));
                dk.r(sccVar, false, M0, null, false, true, false, false, new n2a(this, M0, (byte) 17));
                break;
            case 12:
            case 13:
                int i8 = 0;
                while (true) {
                    if (i8 < sccVar.O.getChildCount()) {
                        View childAt = sccVar.O.getChildAt(i8);
                        if ((childAt instanceof pcc) && (tL_forumTopic = (pccVar = (pcc) childAt).N) != null && tL_forumTopic.id == 1) {
                            tL_forumTopic2 = tL_forumTopic;
                        } else {
                            i8++;
                        }
                    } else {
                        pccVar = null;
                    }
                }
                if (tL_forumTopic2 == null) {
                    while (true) {
                        if (i4 < arrayList.size()) {
                            if (arrayList.get(i4) == null || ((lcc) arrayList.get(i4)).c == null || ((lcc) arrayList.get(i4)).c.id != 1) {
                                i4++;
                            } else {
                                tL_forumTopic2 = ((lcc) arrayList.get(i4)).c;
                            }
                        }
                    }
                }
                if (tL_forumTopic2 != null) {
                    if (sccVar.y <= 0) {
                        sccVar.F = true;
                        sccVar.E = (byte) 2;
                    }
                    sccVar.getMessagesController().j4.B(1, j, tL_forumTopic2.hidden);
                    if (pccVar != null) {
                        sccVar.d1 = pccVar;
                    }
                    fcc fccVar = sccVar.O;
                    boolean z2 = !tL_forumTopic2.hidden;
                    int i9 = qcc.o3;
                    fccVar.J1(z2, pccVar);
                    sccVar.a1(true, true);
                    if (pccVar != null) {
                        pccVar.setTopicIcon(pccVar.c5);
                    }
                }
                sccVar.E0();
                break;
            case 14:
                if (bf2.N(sccVar.getMessagesController().M0(Long.valueOf(j)))) {
                    sp0 sp0Var = new sp0(-j);
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = sccVar.Y;
                    sp0Var.U = tL_premium_boostsStatus;
                    if (tL_premium_boostsStatus != null) {
                        sp0Var.getMessagesController().G0().b(sp0Var.S, sp0Var.U, new jp0(sp0Var, (byte) 0));
                    }
                    sccVar.presentFragment(sp0Var);
                    break;
                } else {
                    sccVar.getNotificationCenter().k(xw7.t3, Long.valueOf(-j));
                    break;
                }
            case 15:
                mm9.B0(-j, sccVar);
                break;
        }
    }
}
