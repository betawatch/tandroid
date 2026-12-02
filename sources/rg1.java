// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rg1 implements vhc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ rg1(int i, long j, yx0 yx0Var, atb atbVar, Context context, TL_payments.connectedBotStarRef connectedbotstarref) {
        this.d = i;
        this.f = connectedbotstarref;
        this.g = yx0Var;
        this.c = context;
        this.b = j;
        this.e = atbVar;
    }

    @Override // vhc
    public final void a(Object obj) {
        int i;
        SpannableStringBuilder T2;
        byte b = this.a;
        long j = this.b;
        Object obj2 = this.e;
        Object obj3 = this.c;
        Object obj4 = this.g;
        Object obj5 = this.f;
        switch (b) {
            case 0:
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj5;
                yx0 yx0Var = (yx0) obj4;
                Context context = (Context) obj3;
                atb atbVar = (atb) obj2;
                TL_payments.connectedBotStarRef connectedbotstarref2 = (TL_payments.connectedBotStarRef) obj;
                int i2 = this.d;
                long j2 = this.b;
                if (connectedbotstarref2 != null) {
                    yx0Var.dismiss();
                    bh1.K0(context, i2, connectedbotstarref2, j2, atbVar);
                    break;
                } else {
                    TLRPC.User X1 = fg7.s1(i2).X1(Long.valueOf(connectedbotstarref.bot_id));
                    if (X1 != null) {
                        fg7.s1(i2).f3(X1, 0, true, new pg1(yx0Var, context, i2, j2, atbVar, (byte) 1));
                        break;
                    }
                }
                break;
            case 1:
                ah7 ah7Var = (ah7) obj5;
                Context context2 = (Context) obj3;
                atb atbVar2 = (atb) obj2;
                p31 p31Var = (p31) obj4;
                String str = (String) obj;
                if (str != null) {
                    dx7.g(j);
                    ah7Var.run();
                    qx7.t(context2, this.d, atbVar2, p31Var, str, null);
                    break;
                }
                break;
            default:
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) obj4;
                int[] iArr = (int[]) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers2 = (TLRPC.TL_messages_invitedUsers) obj;
                y4c y4cVar = ((j4c) obj5).b;
                if (tL_messages_invitedUsers2 != null) {
                    tL_messages_invitedUsers.missing_invitees.addAll(tL_messages_invitedUsers2.missing_invitees);
                }
                int i3 = iArr[0] + 1;
                iArr[0] = i3;
                if (i3 == this.d) {
                    if (!tL_messages_invitedUsers.missing_invitees.isEmpty()) {
                        TLRPC.Chat M0 = y4cVar.getMessagesController().M0(Long.valueOf(j));
                        i = ((e) y4cVar).currentAccount;
                        ij.f(i, M0, tL_messages_invitedUsers);
                        break;
                    } else {
                        p31 b0 = p31.b0(y4cVar);
                        TLRPC.Chat M02 = y4cVar.getMessagesController().M0(Long.valueOf(j));
                        b0.getClass();
                        if (arrayList.size() == 0) {
                            T2 = null;
                        } else if (arrayList.size() != 1) {
                            T2 = ae2.V(M02) ? gl.T2(ue6.G(arrayList.size(), "AddedMembersToChannel", new Object[0])) : gl.T2(ue6.G(arrayList.size(), "AddedSubscribersToChannel", new Object[0]));
                        } else if (ae2.V(M02)) {
                            T2 = gl.T2(ue6.a0("HasBeenAddedToChannel", null, 2131749110, "**" + rgc.k((TLRPC.User) arrayList.get(0), true) + "**"));
                        } else {
                            T2 = gl.T2(ue6.a0("HasBeenAddedToGroup", null, 2131749109, "**" + rgc.k((TLRPC.User) arrayList.get(0), true) + "**"));
                        }
                        b0.V(arrayList, T2, null, null).j();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ rg1(long j, ah7 ah7Var, Context context, int i, atb atbVar, p31 p31Var) {
        this.b = j;
        this.f = ah7Var;
        this.c = context;
        this.d = i;
        this.e = atbVar;
        this.g = p31Var;
    }

    public /* synthetic */ rg1(j4c j4cVar, TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers, int[] iArr, int i, ArrayList arrayList, long j) {
        this.f = j4cVar;
        this.g = tL_messages_invitedUsers;
        this.c = iArr;
        this.d = i;
        this.e = arrayList;
        this.b = j;
    }
}
