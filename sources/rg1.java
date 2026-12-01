// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rg1 implements shc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ rg1(int i, long j, yx0 yx0Var, ysb ysbVar, Context context, TL_payments.connectedBotStarRef connectedbotstarref) {
        this.d = i;
        this.f = connectedbotstarref;
        this.g = yx0Var;
        this.c = context;
        this.b = j;
        this.e = ysbVar;
    }

    @Override // shc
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
                ysb ysbVar = (ysb) obj2;
                TL_payments.connectedBotStarRef connectedbotstarref2 = (TL_payments.connectedBotStarRef) obj;
                int i2 = this.d;
                long j2 = this.b;
                if (connectedbotstarref2 != null) {
                    yx0Var.dismiss();
                    bh1.J0(context, i2, connectedbotstarref2, j2, ysbVar);
                    break;
                } else {
                    TLRPC.User X1 = fg7.s1(i2).X1(Long.valueOf(connectedbotstarref.bot_id));
                    if (X1 != null) {
                        fg7.s1(i2).f3(X1, 0, true, new pg1(yx0Var, context, i2, j2, ysbVar, (byte) 1));
                        break;
                    }
                }
                break;
            case 1:
                zg7 zg7Var = (zg7) obj5;
                Context context2 = (Context) obj3;
                ysb ysbVar2 = (ysb) obj2;
                p31 p31Var = (p31) obj4;
                String str = (String) obj;
                if (str != null) {
                    cx7.g(j);
                    zg7Var.run();
                    px7.t(context2, this.d, ysbVar2, p31Var, str, null);
                    break;
                }
                break;
            default:
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) obj4;
                int[] iArr = (int[]) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers2 = (TLRPC.TL_messages_invitedUsers) obj;
                w4c w4cVar = ((h4c) obj5).b;
                if (tL_messages_invitedUsers2 != null) {
                    tL_messages_invitedUsers.missing_invitees.addAll(tL_messages_invitedUsers2.missing_invitees);
                }
                int i3 = iArr[0] + 1;
                iArr[0] = i3;
                if (i3 == this.d) {
                    if (!tL_messages_invitedUsers.missing_invitees.isEmpty()) {
                        TLRPC.Chat M0 = w4cVar.getMessagesController().M0(Long.valueOf(j));
                        i = ((e) w4cVar).currentAccount;
                        ij.f(i, M0, tL_messages_invitedUsers);
                        break;
                    } else {
                        p31 b0 = p31.b0(w4cVar);
                        TLRPC.Chat M02 = w4cVar.getMessagesController().M0(Long.valueOf(j));
                        b0.getClass();
                        if (arrayList.size() == 0) {
                            T2 = null;
                        } else if (arrayList.size() != 1) {
                            T2 = ae2.V(M02) ? gl.T2(ve6.G(arrayList.size(), "AddedMembersToChannel", new Object[0])) : gl.T2(ve6.G(arrayList.size(), "AddedSubscribersToChannel", new Object[0]));
                        } else if (ae2.V(M02)) {
                            T2 = gl.T2(ve6.a0("HasBeenAddedToChannel", null, 2131749110, "**" + ogc.k((TLRPC.User) arrayList.get(0), true) + "**"));
                        } else {
                            T2 = gl.T2(ve6.a0("HasBeenAddedToGroup", null, 2131749109, "**" + ogc.k((TLRPC.User) arrayList.get(0), true) + "**"));
                        }
                        b0.V(arrayList, T2, null, null).j();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ rg1(long j, zg7 zg7Var, Context context, int i, ysb ysbVar, p31 p31Var) {
        this.b = j;
        this.f = zg7Var;
        this.c = context;
        this.d = i;
        this.e = ysbVar;
        this.g = p31Var;
    }

    public /* synthetic */ rg1(h4c h4cVar, TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers, int[] iArr, int i, ArrayList arrayList, long j) {
        this.f = h4cVar;
        this.g = tL_messages_invitedUsers;
        this.c = iArr;
        this.d = i;
        this.e = arrayList;
        this.b = j;
    }
}
