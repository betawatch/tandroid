// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class f2c extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ u2c b;

    public f2c(u2c u2cVar, Context context) {
        this.b = u2cVar;
        this.a = context;
    }

    @Override // d6
    public final void b(int i) {
        int i2;
        TLRPC.ChatParticipants chatParticipants;
        s1c s1cVar;
        int i3;
        boolean z;
        r2c r2cVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        u2c u2cVar = this.b;
        s1c s1cVar2 = u2cVar.s;
        ArrayList arrayList = u2cVar.b;
        HashSet hashSet = u2cVar.b0;
        long j = u2cVar.a;
        if (i == -1) {
            if (hashSet.size() <= 0) {
                u2cVar.finishFragment();
                return;
            }
            u2cVar.D0();
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = null;
        int i4 = 0;
        switch (i) {
            case 1:
                s1c s1cVar3 = u2cVar.getMessagesController().h4;
                s1cVar3.getClass();
                TLRPC.TL_channels_toggleViewForumAsMessages tL_channels_toggleViewForumAsMessages = new TLRPC.TL_channels_toggleViewForumAsMessages();
                tL_channels_toggleViewForumAsMessages.channel_id = s1cVar3.getMessagesController().i1(j);
                tL_channels_toggleViewForumAsMessages.enabled = true;
                s1cVar3.getConnectionsManager().sendRequest(tL_channels_toggleViewForumAsMessages, new qs9(s1cVar3, (byte) 15));
                u2cVar.J = true;
                zv1 zv1Var = new zv1(ow6.k(j, "chat_id"));
                zv1Var.Ha = true;
                u2cVar.presentFragment(zv1Var);
                break;
            case 2:
                TLRPC.ChatFull O0 = u2cVar.getMessagesController().O0(j);
                TLRPC.ChatFull chatFull = u2cVar.K;
                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                    O0.participants = chatParticipants;
                }
                if (O0 != null) {
                    zj6 zj6Var = new zj6();
                    if (O0.participants != null) {
                        while (i4 < O0.participants.participants.size()) {
                            zj6Var.k(O0.participants.participants.get(i4).user_id, null);
                            i4++;
                        }
                    }
                    long j2 = O0.id;
                    i2 = ((e) u2cVar).currentAccount;
                    d2c d2cVar = new d2c(this, this.a, i2, zj6Var, O0.id, u2cVar, j2);
                    d2cVar.f2 = new h12((Object) this, j2, (byte) 12);
                    d2cVar.show();
                    break;
                }
                break;
            case 3:
                y0c f0 = y0c.f0(j, 0L);
                u2cVar.presentFragment(f0);
                hm.d3(new t0c(f0, (byte) 1), 200L);
                break;
            case 4:
            case 5:
                if (hashSet.size() > 0) {
                    u2cVar.D0 = true;
                    u2cVar.O0 = true;
                    s1c s1cVar4 = u2cVar.s;
                    long j3 = u2cVar.a;
                    int intValue = ((Integer) hashSet.iterator().next()).intValue();
                    if (i == 4) {
                        s1cVar = s1cVar4;
                        i3 = intValue;
                        z = true;
                    } else {
                        s1cVar = s1cVar4;
                        i3 = intValue;
                        z = false;
                    }
                    s1cVar.t(j3, i3, z, u2cVar);
                }
                u2cVar.D0();
                break;
            case 6:
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    u2cVar.getNotificationsController().G(-j, ((Integer) it.next()).intValue(), u2cVar.C0);
                }
                u2cVar.D0();
                break;
            case 7:
                u2cVar.E0(hashSet, new l0c(this, (byte) 3));
                break;
            case 8:
                ArrayList arrayList2 = new ArrayList(hashSet);
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    TLRPC.TL_forumTopic f = s1cVar2.f(j, ((Integer) arrayList2.get(i5)).intValue());
                    if (f != null) {
                        u2cVar.getMessagesController().x3(-j, f.id);
                        ye7 messagesController = u2cVar.getMessagesController();
                        long j4 = -j;
                        int i6 = f.top_message;
                        TLRPC.Message message = f.topMessage;
                        messagesController.s3(j4, i6, 0, message != null ? message.date : 0, false, f.id, 0, true, 0);
                        u2cVar.getMessagesStorage().f2(f.top_message, 0, u2cVar.a, f.id);
                    }
                }
                u2cVar.D0();
                break;
            case 9:
            case 10:
                u2cVar.O0 = true;
                ArrayList arrayList3 = new ArrayList(hashSet);
                for (int i7 = 0; i7 < arrayList3.size(); i7++) {
                    s1cVar2.z(((Integer) arrayList3.get(i7)).intValue(), j, i == 9);
                }
                u2cVar.D0();
                break;
            case 11:
                TLRPC.Chat N0 = u2cVar.getMessagesController().N0(Long.valueOf(j));
                jk.r(u2cVar, false, N0, null, false, true, false, false, new sz9(this, N0, (byte) 14));
                break;
            case 12:
            case 13:
                int i8 = 0;
                while (true) {
                    if (i8 < u2cVar.O.getChildCount()) {
                        View childAt = u2cVar.O.getChildAt(i8);
                        if ((childAt instanceof r2c) && (tL_forumTopic = (r2cVar = (r2c) childAt).O) != null && tL_forumTopic.id == 1) {
                            tL_forumTopic2 = tL_forumTopic;
                        } else {
                            i8++;
                        }
                    } else {
                        r2cVar = null;
                    }
                }
                if (tL_forumTopic2 == null) {
                    while (true) {
                        if (i4 < arrayList.size()) {
                            if (arrayList.get(i4) == null || ((m2c) arrayList.get(i4)).c == null || ((m2c) arrayList.get(i4)).c.id != 1) {
                                i4++;
                            } else {
                                tL_forumTopic2 = ((m2c) arrayList.get(i4)).c;
                            }
                        }
                    }
                }
                if (tL_forumTopic2 != null) {
                    if (u2cVar.y <= 0) {
                        u2cVar.F = true;
                        u2cVar.E = (byte) 2;
                    }
                    u2cVar.getMessagesController().h4.A(1, j, tL_forumTopic2.hidden);
                    if (r2cVar != null) {
                        u2cVar.d1 = r2cVar;
                    }
                    g2c g2cVar = u2cVar.O;
                    boolean z2 = !tL_forumTopic2.hidden;
                    int i9 = s2c.o3;
                    g2cVar.D1(z2, r2cVar);
                    u2cVar.Z0(true, true);
                    if (r2cVar != null) {
                        r2cVar.setTopicIcon(r2cVar.d5);
                    }
                }
                u2cVar.D0();
                break;
            case 14:
                if (de2.N(u2cVar.getMessagesController().N0(Long.valueOf(j)))) {
                    lp0 lp0Var = new lp0(-j);
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = u2cVar.Y;
                    lp0Var.U = tL_premium_boostsStatus;
                    if (tL_premium_boostsStatus != null) {
                        lp0Var.getMessagesController().H0().b(lp0Var.S, lp0Var.U, new cp0(lp0Var, (byte) 0));
                    }
                    u2cVar.presentFragment(lp0Var);
                    break;
                } else {
                    u2cVar.getNotificationCenter().k(op7.o3, Long.valueOf(-j));
                    break;
                }
            case 15:
                he9.G0(-j, u2cVar);
                break;
        }
    }
}
