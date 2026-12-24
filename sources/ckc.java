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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ckc extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ qkc b;

    public ckc(qkc qkcVar, Context context) {
        this.b = qkcVar;
        this.a = context;
    }

    @Override // d6
    public final void b(int i) {
        int i2;
        TLRPC.ChatParticipants chatParticipants;
        qjc qjcVar;
        int i3;
        boolean z;
        nkc nkcVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        qkc qkcVar = this.b;
        qjc qjcVar2 = qkcVar.s;
        ArrayList arrayList = qkcVar.b;
        HashSet hashSet = qkcVar.e0;
        long j = qkcVar.a;
        if (i == -1) {
            if (hashSet.size() <= 0) {
                qkcVar.finishFragment();
                return;
            }
            qkcVar.L0();
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = null;
        int i4 = 0;
        switch (i) {
            case 1:
                qjc qjcVar3 = qkcVar.getMessagesController().m4;
                qjcVar3.getClass();
                TLMethod_channels_toggleViewForumAsMessages tLMethod_channels_toggleViewForumAsMessages = new TLMethod_channels_toggleViewForumAsMessages();
                tLMethod_channels_toggleViewForumAsMessages.channel = qjcVar3.getMessagesController().i1(j);
                tLMethod_channels_toggleViewForumAsMessages.enabled = true;
                qjcVar3.getConnectionsManager().sendRequest(tLMethod_channels_toggleViewForumAsMessages, new aka(qjcVar3, (byte) 14));
                qkcVar.M = true;
                yx1 yx1Var = new yx1(yz6.i(j, "chat_id"));
                yx1Var.Ra = true;
                qkcVar.presentFragment(yx1Var);
                break;
            case 2:
                TLRPC.ChatFull O0 = qkcVar.getMessagesController().O0(j);
                TLRPC.ChatFull chatFull = qkcVar.N;
                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                    O0.participants = chatParticipants;
                }
                if (O0 != null) {
                    mv6 mv6Var = new mv6();
                    if (O0.participants != null) {
                        while (i4 < O0.participants.participants.size()) {
                            mv6Var.k(O0.participants.participants.get(i4).user_id, null);
                            i4++;
                        }
                    }
                    long j2 = O0.id;
                    i2 = ((e) qkcVar).currentAccount;
                    akc akcVar = new akc(this, this.a, i2, mv6Var, O0.id, qkcVar, j2);
                    akcVar.e2 = new l32((Object) this, j2, (byte) 15);
                    akcVar.show();
                    break;
                }
                break;
            case 3:
                wic m0 = wic.m0(j, 0L);
                qkcVar.presentFragment(m0);
                cn.h3(new ric(m0, (byte) 1), 200L);
                break;
            case 4:
            case 5:
                if (hashSet.size() > 0) {
                    qkcVar.G0 = true;
                    qkcVar.R0 = true;
                    qjc qjcVar4 = qkcVar.s;
                    long j3 = qkcVar.a;
                    int intValue = ((Integer) hashSet.iterator().next()).intValue();
                    if (i == 4) {
                        qjcVar = qjcVar4;
                        i3 = intValue;
                        z = true;
                    } else {
                        qjcVar = qjcVar4;
                        i3 = intValue;
                        z = false;
                    }
                    qjcVar.u(j3, i3, z, qkcVar);
                }
                qkcVar.L0();
                break;
            case 6:
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    qkcVar.getNotificationsController().G(-j, ((Integer) it.next()).intValue(), qkcVar.F0);
                }
                qkcVar.L0();
                break;
            case 7:
                qkcVar.M0(hashSet, new vub(this, (byte) 26));
                break;
            case 8:
                ArrayList arrayList2 = new ArrayList(hashSet);
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    TLRPC.TL_forumTopic g = qjcVar2.g(j, ((Integer) arrayList2.get(i5)).intValue());
                    if (g != null) {
                        qkcVar.getMessagesController().A3(-j, g.id);
                        pq7 messagesController = qkcVar.getMessagesController();
                        long j4 = -j;
                        int i6 = g.top_message;
                        TLRPC.Message message = g.topMessage;
                        messagesController.v3(j4, i6, 0, message != null ? message.date : 0, false, g.id, 0, true, 0);
                        qkcVar.getMessagesStorage().j2(g.top_message, 0, qkcVar.a, g.id);
                    }
                }
                qkcVar.L0();
                break;
            case 9:
            case 10:
                qkcVar.R0 = true;
                ArrayList arrayList3 = new ArrayList(hashSet);
                for (int i7 = 0; i7 < arrayList3.size(); i7++) {
                    qjcVar2.A(((Integer) arrayList3.get(i7)).intValue(), j, i == 9);
                }
                qkcVar.L0();
                break;
            case 11:
                TLRPC.Chat N0 = qkcVar.getMessagesController().N0(Long.valueOf(j));
                el.r(qkcVar, false, N0, null, false, true, false, false, new l9a(this, N0, (byte) 18));
                break;
            case 12:
            case 13:
                int i8 = 0;
                while (true) {
                    if (i8 < qkcVar.R.getChildCount()) {
                        View childAt = qkcVar.R.getChildAt(i8);
                        if ((childAt instanceof nkc) && (tL_forumTopic = (nkcVar = (nkc) childAt).Q) != null && tL_forumTopic.id == 1) {
                            tL_forumTopic2 = tL_forumTopic;
                        } else {
                            i8++;
                        }
                    } else {
                        nkcVar = null;
                    }
                }
                if (tL_forumTopic2 == null) {
                    while (true) {
                        if (i4 < arrayList.size()) {
                            if (arrayList.get(i4) == null || ((jkc) arrayList.get(i4)).c == null || ((jkc) arrayList.get(i4)).c.id != 1) {
                                i4++;
                            } else {
                                tL_forumTopic2 = ((jkc) arrayList.get(i4)).c;
                            }
                        }
                    }
                }
                if (tL_forumTopic2 != null) {
                    if (qkcVar.y <= 0) {
                        qkcVar.I = true;
                        qkcVar.H = (byte) 2;
                    }
                    qkcVar.getMessagesController().m4.B(1, j, tL_forumTopic2.hidden);
                    if (nkcVar != null) {
                        qkcVar.g1 = nkcVar;
                    }
                    dkc dkcVar = qkcVar.R;
                    boolean z2 = !tL_forumTopic2.hidden;
                    int i9 = okc.r3;
                    dkcVar.J1(z2, nkcVar);
                    qkcVar.h1(true, true);
                    if (nkcVar != null) {
                        nkcVar.setTopicIcon(nkcVar.f5);
                    }
                }
                qkcVar.L0();
                break;
            case 14:
                if (hh2.N(qkcVar.getMessagesController().N0(Long.valueOf(j)))) {
                    kr0 kr0Var = new kr0(-j);
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = qkcVar.b0;
                    kr0Var.X = tL_premium_boostsStatus;
                    if (tL_premium_boostsStatus != null) {
                        kr0Var.getMessagesController().H0().b(kr0Var.V, kr0Var.X, new br0(kr0Var, (byte) 0));
                    }
                    qkcVar.presentFragment(kr0Var);
                    break;
                } else {
                    qkcVar.getNotificationCenter().k(j38.t3, Long.valueOf(-j));
                    break;
                }
            case 15:
                gt9.B0(-j, qkcVar);
                break;
        }
    }
}
