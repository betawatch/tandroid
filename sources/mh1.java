// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class mh1 implements xkc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ mh1(int i, long j, vy0 vy0Var, ewb ewbVar, Context context, TL_payments.connectedBotStarRef connectedbotstarref) {
        this.d = i;
        this.f = connectedbotstarref;
        this.g = vy0Var;
        this.c = context;
        this.b = j;
        this.e = ewbVar;
    }

    @Override // xkc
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
                ewb ewbVar = (ewb) obj2;
                TL_payments.connectedBotStarRef connectedbotstarref2 = (TL_payments.connectedBotStarRef) obj;
                int i2 = this.d;
                long j2 = this.b;
                if (connectedbotstarref2 != null) {
                    vy0Var.dismiss();
                    wh1.L0(context, i2, connectedbotstarref2, j2, ewbVar);
                    break;
                } else {
                    TLRPC.User X1 = li7.s1(i2).X1(Long.valueOf(connectedbotstarref.bot_id));
                    if (X1 != null) {
                        li7.s1(i2).f3(X1, 0, true, new kh1(vy0Var, context, i2, j2, ewbVar, (byte) 1));
                        break;
                    }
                }
                break;
            case 1:
                fi7 fi7Var = (fi7) obj5;
                Context context2 = (Context) obj3;
                ewb ewbVar2 = (ewb) obj2;
                m41 m41Var = (m41) obj4;
                String str = (String) obj;
                if (str != null) {
                    b08.g(j);
                    fi7Var.run();
                    q08.v(context2, this.d, ewbVar2, m41Var, str, null);
                    break;
                }
                break;
            default:
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) obj4;
                int[] iArr = (int[]) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers2 = (TLRPC.TL_messages_invitedUsers) obj;
                z7c z7cVar = ((l7c) obj5).b;
                if (tL_messages_invitedUsers2 != null) {
                    tL_messages_invitedUsers.missing_invitees.addAll(tL_messages_invitedUsers2.missing_invitees);
                }
                int i3 = iArr[0] + 1;
                iArr[0] = i3;
                if (i3 == this.d) {
                    if (!tL_messages_invitedUsers.missing_invitees.isEmpty()) {
                        TLRPC.Chat M0 = z7cVar.getMessagesController().M0(Long.valueOf(j));
                        i = ((e) z7cVar).currentAccount;
                        ck.f(i, M0, tL_messages_invitedUsers);
                        break;
                    } else {
                        m41 b0 = m41.b0(z7cVar);
                        TLRPC.Chat M02 = z7cVar.getMessagesController().M0(Long.valueOf(j));
                        b0.getClass();
                        if (arrayList.size() == 0) {
                            V2 = null;
                        } else if (arrayList.size() != 1) {
                            V2 = ve2.V(M02) ? am.V2(jh6.G(arrayList.size(), "AddedMembersToChannel", new Object[0])) : am.V2(jh6.G(arrayList.size(), "AddedSubscribersToChannel", new Object[0]));
                        } else if (ve2.V(M02)) {
                            V2 = am.V2(jh6.a0("HasBeenAddedToChannel", null, 2131749094, "**" + rjc.k((TLRPC.User) arrayList.get(0), true) + "**"));
                        } else {
                            V2 = am.V2(jh6.a0("HasBeenAddedToGroup", null, 2131749093, "**" + rjc.k((TLRPC.User) arrayList.get(0), true) + "**"));
                        }
                        b0.V(arrayList, V2, null, null).j();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ mh1(long j, fi7 fi7Var, Context context, int i, ewb ewbVar, m41 m41Var) {
        this.b = j;
        this.f = fi7Var;
        this.c = context;
        this.d = i;
        this.e = ewbVar;
        this.g = m41Var;
    }

    public /* synthetic */ mh1(l7c l7cVar, TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers, int[] iArr, int i, ArrayList arrayList, long j) {
        this.f = l7cVar;
        this.g = tL_messages_invitedUsers;
        this.c = iArr;
        this.d = i;
        this.e = arrayList;
        this.b = j;
    }
}
