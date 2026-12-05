// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eh1 implements fkc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ eh1(int i, long j, ly0 ly0Var, hvb hvbVar, Context context, TL_payments.connectedBotStarRef connectedbotstarref) {
        this.d = i;
        this.f = connectedbotstarref;
        this.g = ly0Var;
        this.c = context;
        this.b = j;
        this.e = hvbVar;
    }

    @Override // fkc
    public final void a(Object obj) {
        int i;
        SpannableStringBuilder U2;
        byte b = this.a;
        long j = this.b;
        Object obj2 = this.e;
        Object obj3 = this.c;
        Object obj4 = this.g;
        Object obj5 = this.f;
        switch (b) {
            case 0:
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj5;
                ly0 ly0Var = (ly0) obj4;
                Context context = (Context) obj3;
                hvb hvbVar = (hvb) obj2;
                TL_payments.connectedBotStarRef connectedbotstarref2 = (TL_payments.connectedBotStarRef) obj;
                int i2 = this.d;
                long j2 = this.b;
                if (connectedbotstarref2 != null) {
                    ly0Var.dismiss();
                    oh1.K0(context, i2, connectedbotstarref2, j2, hvbVar);
                    break;
                } else {
                    TLRPC.User X1 = kh7.s1(i2).X1(Long.valueOf(connectedbotstarref.bot_id));
                    if (X1 != null) {
                        kh7.s1(i2).f3(X1, 0, true, new ch1(ly0Var, context, i2, j2, hvbVar, (byte) 1));
                        break;
                    }
                }
                break;
            case 1:
                wh7 wh7Var = (wh7) obj5;
                Context context2 = (Context) obj3;
                hvb hvbVar2 = (hvb) obj2;
                c41 c41Var = (c41) obj4;
                String str = (String) obj;
                if (str != null) {
                    cz7.g(j);
                    wh7Var.run();
                    pz7.u(context2, this.d, hvbVar2, c41Var, str, null);
                    break;
                }
                break;
            default:
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) obj4;
                int[] iArr = (int[]) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers2 = (TLRPC.TL_messages_invitedUsers) obj;
                f7c f7cVar = ((q6c) obj5).b;
                if (tL_messages_invitedUsers2 != null) {
                    tL_messages_invitedUsers.missing_invitees.addAll(tL_messages_invitedUsers2.missing_invitees);
                }
                int i3 = iArr[0] + 1;
                iArr[0] = i3;
                if (i3 == this.d) {
                    if (!tL_messages_invitedUsers.missing_invitees.isEmpty()) {
                        TLRPC.Chat M0 = f7cVar.getMessagesController().M0(Long.valueOf(j));
                        i = ((e) f7cVar).currentAccount;
                        rj.f(i, M0, tL_messages_invitedUsers);
                        break;
                    } else {
                        c41 b0 = c41.b0(f7cVar);
                        TLRPC.Chat M02 = f7cVar.getMessagesController().M0(Long.valueOf(j));
                        b0.getClass();
                        if (arrayList.size() == 0) {
                            U2 = null;
                        } else if (arrayList.size() != 1) {
                            U2 = ne2.V(M02) ? pl.U2(ag6.G(arrayList.size(), "AddedMembersToChannel", new Object[0])) : pl.U2(ag6.G(arrayList.size(), "AddedSubscribersToChannel", new Object[0]));
                        } else if (ne2.V(M02)) {
                            U2 = pl.U2(ag6.a0("HasBeenAddedToChannel", null, 2131749110, "**" + bjc.k((TLRPC.User) arrayList.get(0), true) + "**"));
                        } else {
                            U2 = pl.U2(ag6.a0("HasBeenAddedToGroup", null, 2131749109, "**" + bjc.k((TLRPC.User) arrayList.get(0), true) + "**"));
                        }
                        b0.V(arrayList, U2, null, null).j();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ eh1(long j, wh7 wh7Var, Context context, int i, hvb hvbVar, c41 c41Var) {
        this.b = j;
        this.f = wh7Var;
        this.c = context;
        this.d = i;
        this.e = hvbVar;
        this.g = c41Var;
    }

    public /* synthetic */ eh1(q6c q6cVar, TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers, int[] iArr, int i, ArrayList arrayList, long j) {
        this.f = q6cVar;
        this.g = tL_messages_invitedUsers;
        this.c = iArr;
        this.d = i;
        this.e = arrayList;
        this.b = j;
    }
}
