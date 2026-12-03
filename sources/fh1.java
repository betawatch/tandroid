// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fh1 implements qic {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ fh1(int i, long j, ly0 ly0Var, stb stbVar, Context context, TL_payments.connectedBotStarRef connectedbotstarref) {
        this.d = i;
        this.f = connectedbotstarref;
        this.g = ly0Var;
        this.c = context;
        this.b = j;
        this.e = stbVar;
    }

    @Override // qic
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
                stb stbVar = (stb) obj2;
                TL_payments.connectedBotStarRef connectedbotstarref2 = (TL_payments.connectedBotStarRef) obj;
                int i2 = this.d;
                long j2 = this.b;
                if (connectedbotstarref2 != null) {
                    ly0Var.dismiss();
                    ph1.K0(context, i2, connectedbotstarref2, j2, stbVar);
                    break;
                } else {
                    TLRPC.User X1 = ah7.s1(i2).X1(Long.valueOf(connectedbotstarref.bot_id));
                    if (X1 != null) {
                        ah7.s1(i2).f3(X1, 0, true, new dh1(ly0Var, context, i2, j2, stbVar, (byte) 1));
                        break;
                    }
                }
                break;
            case 1:
                vh7 vh7Var = (vh7) obj5;
                Context context2 = (Context) obj3;
                stb stbVar2 = (stb) obj2;
                c41 c41Var = (c41) obj4;
                String str = (String) obj;
                if (str != null) {
                    tx7.g(j);
                    vh7Var.run();
                    gy7.t(context2, this.d, stbVar2, c41Var, str, null);
                    break;
                }
                break;
            default:
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) obj4;
                int[] iArr = (int[]) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers2 = (TLRPC.TL_messages_invitedUsers) obj;
                r5c r5cVar = ((c5c) obj5).b;
                if (tL_messages_invitedUsers2 != null) {
                    tL_messages_invitedUsers.missing_invitees.addAll(tL_messages_invitedUsers2.missing_invitees);
                }
                int i3 = iArr[0] + 1;
                iArr[0] = i3;
                if (i3 == this.d) {
                    if (!tL_messages_invitedUsers.missing_invitees.isEmpty()) {
                        TLRPC.Chat M0 = r5cVar.getMessagesController().M0(Long.valueOf(j));
                        i = ((e) r5cVar).currentAccount;
                        rj.f(i, M0, tL_messages_invitedUsers);
                        break;
                    } else {
                        c41 b0 = c41.b0(r5cVar);
                        TLRPC.Chat M02 = r5cVar.getMessagesController().M0(Long.valueOf(j));
                        b0.getClass();
                        if (arrayList.size() == 0) {
                            U2 = null;
                        } else if (arrayList.size() != 1) {
                            U2 = oe2.V(M02) ? pl.U2(qf6.G(arrayList.size(), "AddedMembersToChannel", new Object[0])) : pl.U2(qf6.G(arrayList.size(), "AddedSubscribersToChannel", new Object[0]));
                        } else if (oe2.V(M02)) {
                            U2 = pl.U2(qf6.a0("HasBeenAddedToChannel", null, 2131749110, "**" + mhc.k((TLRPC.User) arrayList.get(0), true) + "**"));
                        } else {
                            U2 = pl.U2(qf6.a0("HasBeenAddedToGroup", null, 2131749109, "**" + mhc.k((TLRPC.User) arrayList.get(0), true) + "**"));
                        }
                        b0.V(arrayList, U2, null, null).j();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ fh1(long j, vh7 vh7Var, Context context, int i, stb stbVar, c41 c41Var) {
        this.b = j;
        this.f = vh7Var;
        this.c = context;
        this.d = i;
        this.e = stbVar;
        this.g = c41Var;
    }

    public /* synthetic */ fh1(c5c c5cVar, TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers, int[] iArr, int i, ArrayList arrayList, long j) {
        this.f = c5cVar;
        this.g = tL_messages_invitedUsers;
        this.c = iArr;
        this.d = i;
        this.e = arrayList;
        this.b = j;
    }
}
