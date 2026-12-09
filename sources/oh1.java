// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oh1 implements glc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ oh1(int i, long j, vy0 vy0Var, iwb iwbVar, Context context, TL_payments.connectedBotStarRef connectedbotstarref) {
        this.d = i;
        this.f = connectedbotstarref;
        this.g = vy0Var;
        this.c = context;
        this.b = j;
        this.e = iwbVar;
    }

    @Override // glc
    public final void a(Object obj) {
        int i;
        SpannableStringBuilder V2;
        byte b = this.a;
        long j = this.b;
        Object obj2 = this.e;
        Object obj3 = this.c;
        Object obj4 = this.g;
        Object obj5 = this.f;
        switch (b) {
            case 0:
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj5;
                vy0 vy0Var = (vy0) obj4;
                Context context = (Context) obj3;
                iwb iwbVar = (iwb) obj2;
                TL_payments.connectedBotStarRef connectedbotstarref2 = (TL_payments.connectedBotStarRef) obj;
                int i2 = this.d;
                long j2 = this.b;
                if (connectedbotstarref2 != null) {
                    vy0Var.dismiss();
                    yh1.K0(context, i2, connectedbotstarref2, j2, iwbVar);
                    break;
                } else {
                    TLRPC.User X1 = xi7.s1(i2).X1(Long.valueOf(connectedbotstarref.bot_id));
                    if (X1 != null) {
                        xi7.s1(i2).f3(X1, 0, true, new mh1(vy0Var, context, i2, j2, iwbVar, (byte) 1));
                        break;
                    }
                }
                break;
            case 1:
                sj7 sj7Var = (sj7) obj5;
                Context context2 = (Context) obj3;
                iwb iwbVar2 = (iwb) obj2;
                m41 m41Var = (m41) obj4;
                String str = (String) obj;
                if (str != null) {
                    o08.g(j);
                    sj7Var.run();
                    b18.u(context2, this.d, iwbVar2, m41Var, str, null);
                    break;
                }
                break;
            default:
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) obj4;
                int[] iArr = (int[]) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers2 = (TLRPC.TL_messages_invitedUsers) obj;
                f8c f8cVar = ((r7c) obj5).b;
                if (tL_messages_invitedUsers2 != null) {
                    tL_messages_invitedUsers.missing_invitees.addAll(tL_messages_invitedUsers2.missing_invitees);
                }
                int i3 = iArr[0] + 1;
                iArr[0] = i3;
                if (i3 == this.d) {
                    if (!tL_messages_invitedUsers.missing_invitees.isEmpty()) {
                        TLRPC.Chat M0 = f8cVar.getMessagesController().M0(Long.valueOf(j));
                        i = ((e) f8cVar).currentAccount;
                        dk.f(i, M0, tL_messages_invitedUsers);
                        break;
                    } else {
                        m41 b0 = m41.b0(f8cVar);
                        TLRPC.Chat M02 = f8cVar.getMessagesController().M0(Long.valueOf(j));
                        b0.getClass();
                        if (arrayList.size() == 0) {
                            V2 = null;
                        } else if (arrayList.size() != 1) {
                            V2 = we2.V(M02) ? bm.V2(kh6.G(arrayList.size(), "AddedMembersToChannel", new Object[0])) : bm.V2(kh6.G(arrayList.size(), "AddedSubscribersToChannel", new Object[0]));
                        } else if (we2.V(M02)) {
                            V2 = bm.V2(kh6.a0("HasBeenAddedToChannel", null, 2131749102, "**" + bkc.k((TLRPC.User) arrayList.get(0), true) + "**"));
                        } else {
                            V2 = bm.V2(kh6.a0("HasBeenAddedToGroup", null, 2131749101, "**" + bkc.k((TLRPC.User) arrayList.get(0), true) + "**"));
                        }
                        b0.V(arrayList, V2, null, null).j();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ oh1(long j, sj7 sj7Var, Context context, int i, iwb iwbVar, m41 m41Var) {
        this.b = j;
        this.f = sj7Var;
        this.c = context;
        this.d = i;
        this.e = iwbVar;
        this.g = m41Var;
    }

    public /* synthetic */ oh1(r7c r7cVar, TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers, int[] iArr, int i, ArrayList arrayList, long j) {
        this.f = r7cVar;
        this.g = tL_messages_invitedUsers;
        this.c = iArr;
        this.d = i;
        this.e = arrayList;
        this.b = j;
    }
}
