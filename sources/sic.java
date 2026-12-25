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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class sic extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ gjc b;

    public sic(gjc gjcVar, Context context) {
        this.b = gjcVar;
        this.a = context;
    }

    @Override // d6
    public final void b(int i) {
        int i2;
        TLRPC.ChatParticipants chatParticipants;
        gic gicVar;
        int i3;
        boolean z;
        djc djcVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        gjc gjcVar = this.b;
        gic gicVar2 = gjcVar.s;
        ArrayList arrayList = gjcVar.b;
        HashSet hashSet = gjcVar.e0;
        long j = gjcVar.a;
        if (i == -1) {
            if (hashSet.size() <= 0) {
                gjcVar.finishFragment();
                return;
            }
            gjcVar.L0();
        }
        byte b = 14;
        TLRPC.TL_forumTopic tL_forumTopic2 = null;
        int i4 = 0;
        switch (i) {
            case 1:
                gic gicVar3 = gjcVar.getMessagesController().m4;
                gicVar3.getClass();
                TLMethod_channels_toggleViewForumAsMessages tLMethod_channels_toggleViewForumAsMessages = new TLMethod_channels_toggleViewForumAsMessages();
                tLMethod_channels_toggleViewForumAsMessages.channel = gicVar3.getMessagesController().j1(j);
                tLMethod_channels_toggleViewForumAsMessages.enabled = true;
                gicVar3.getConnectionsManager().sendRequest(tLMethod_channels_toggleViewForumAsMessages, new aja(gicVar3, (byte) 14));
                gjcVar.M = true;
                wx1 wx1Var = new wx1(jz6.j(j, "chat_id"));
                wx1Var.Ra = true;
                gjcVar.presentFragment(wx1Var);
                break;
            case 2:
                TLRPC.ChatFull P0 = gjcVar.getMessagesController().P0(j);
                TLRPC.ChatFull chatFull = gjcVar.N;
                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                    P0.participants = chatParticipants;
                }
                if (P0 != null) {
                    jv6 jv6Var = new jv6();
                    if (P0.participants != null) {
                        while (i4 < P0.participants.participants.size()) {
                            jv6Var.k(P0.participants.participants.get(i4).user_id, null);
                            i4++;
                        }
                    }
                    long j2 = P0.id;
                    i2 = ((e) gjcVar).currentAccount;
                    qic qicVar = new qic(this, this.a, i2, jv6Var, P0.id, gjcVar, j2);
                    qicVar.e2 = new j32(this, j2, b);
                    qicVar.show();
                    break;
                }
                break;
            case 3:
                mhc m0 = mhc.m0(j, 0L);
                gjcVar.presentFragment(m0);
                cn.h3(new hhc(m0, (byte) 1), 200L);
                break;
            case 4:
            case 5:
                if (hashSet.size() > 0) {
                    gjcVar.G0 = true;
                    gjcVar.R0 = true;
                    gic gicVar4 = gjcVar.s;
                    long j3 = gjcVar.a;
                    int intValue = ((Integer) hashSet.iterator().next()).intValue();
                    if (i == 4) {
                        gicVar = gicVar4;
                        i3 = intValue;
                        z = true;
                    } else {
                        gicVar = gicVar4;
                        i3 = intValue;
                        z = false;
                    }
                    gicVar.u(j3, i3, z, gjcVar);
                }
                gjcVar.L0();
                break;
            case 6:
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    gjcVar.getNotificationsController().G(-j, ((Integer) it.next()).intValue(), gjcVar.F0);
                }
                gjcVar.L0();
                break;
            case 7:
                gjcVar.M0(hashSet, new tsb(this, (byte) 28));
                break;
            case 8:
                ArrayList arrayList2 = new ArrayList(hashSet);
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    TLRPC.TL_forumTopic g = gicVar2.g(j, ((Integer) arrayList2.get(i5)).intValue());
                    if (g != null) {
                        gjcVar.getMessagesController().B3(-j, g.id);
                        cq7 messagesController = gjcVar.getMessagesController();
                        long j4 = -j;
                        int i6 = g.top_message;
                        TLRPC.Message message = g.topMessage;
                        messagesController.w3(j4, i6, 0, message != null ? message.date : 0, false, g.id, 0, true, 0);
                        gjcVar.getMessagesStorage().j2(g.top_message, 0, gjcVar.a, g.id);
                    }
                }
                gjcVar.L0();
                break;
            case 9:
            case 10:
                gjcVar.R0 = true;
                ArrayList arrayList3 = new ArrayList(hashSet);
                for (int i7 = 0; i7 < arrayList3.size(); i7++) {
                    gicVar2.A(((Integer) arrayList3.get(i7)).intValue(), j, i == 9);
                }
                gjcVar.L0();
                break;
            case 11:
                TLRPC.Chat O0 = gjcVar.getMessagesController().O0(Long.valueOf(j));
                el.r(gjcVar, false, O0, null, false, true, false, false, new l8a(this, O0, (byte) 18));
                break;
            case 12:
            case 13:
                int i8 = 0;
                while (true) {
                    if (i8 < gjcVar.R.getChildCount()) {
                        View childAt = gjcVar.R.getChildAt(i8);
                        if ((childAt instanceof djc) && (tL_forumTopic = (djcVar = (djc) childAt).Q) != null && tL_forumTopic.id == 1) {
                            tL_forumTopic2 = tL_forumTopic;
                        } else {
                            i8++;
                        }
                    } else {
                        djcVar = null;
                    }
                }
                if (tL_forumTopic2 == null) {
                    while (true) {
                        if (i4 < arrayList.size()) {
                            if (arrayList.get(i4) == null || ((zic) arrayList.get(i4)).c == null || ((zic) arrayList.get(i4)).c.id != 1) {
                                i4++;
                            } else {
                                tL_forumTopic2 = ((zic) arrayList.get(i4)).c;
                            }
                        }
                    }
                }
                if (tL_forumTopic2 != null) {
                    if (gjcVar.y <= 0) {
                        gjcVar.I = true;
                        gjcVar.H = (byte) 2;
                    }
                    gjcVar.getMessagesController().m4.B(1, j, tL_forumTopic2.hidden);
                    if (djcVar != null) {
                        gjcVar.g1 = djcVar;
                    }
                    tic ticVar = gjcVar.R;
                    boolean z2 = !tL_forumTopic2.hidden;
                    int i9 = ejc.r3;
                    ticVar.K1(z2, djcVar);
                    gjcVar.h1(true, true);
                    if (djcVar != null) {
                        djcVar.setTopicIcon(djcVar.f5);
                    }
                }
                gjcVar.L0();
                break;
            case 14:
                if (fh2.N(gjcVar.getMessagesController().O0(Long.valueOf(j)))) {
                    jr0 jr0Var = new jr0(-j);
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = gjcVar.b0;
                    jr0Var.X = tL_premium_boostsStatus;
                    if (tL_premium_boostsStatus != null) {
                        jr0Var.getMessagesController().I0().b(jr0Var.V, jr0Var.X, new ar0(jr0Var, (byte) 0));
                    }
                    gjcVar.presentFragment(jr0Var);
                    break;
                } else {
                    gjcVar.getNotificationCenter().k(v28.t3, Long.valueOf(-j));
                    break;
                }
            case 15:
                gs9.B0(-j, gjcVar);
                break;
        }
    }
}
