// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_messages_checkHistoryImportPeer;
import org.telegram.tlgen.TLMethod_messages_editChatAdmin;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class bo3 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ r28 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ Object g;

    public /* synthetic */ bo3(eq3 eq3Var, ef efVar, TLRPC.User user, TLRPC.Chat chat, long j, TLMethod_messages_checkHistoryImportPeer tLMethod_messages_checkHistoryImportPeer) {
        this.c = eq3Var;
        this.d = efVar;
        this.e = user;
        this.f = chat;
        this.b = j;
        this.g = tLMethod_messages_checkHistoryImportPeer;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.g;
        TLObject tLObject2 = this.f;
        Object obj2 = this.d;
        Object obj3 = this.e;
        r28 r28Var = this.c;
        switch (b) {
            case 0:
                cn.g3(new nn3((eq3) r28Var, (ef) obj2, tLObject, (TLRPC.User) obj3, (TLRPC.Chat) tLObject2, this.b, tL_error, (TLMethod_messages_checkHistoryImportPeer) obj));
                break;
            case 1:
                cq7 cq7Var = (cq7) r28Var;
                Runnable runnable = (Runnable) obj2;
                e eVar = (e) obj3;
                TLMethod_messages_editChatAdmin tLMethod_messages_editChatAdmin = (TLMethod_messages_editChatAdmin) tLObject2;
                op7 op7Var = (op7) obj;
                if (tL_error != null) {
                    cn.g3(new xl7(cq7Var, tL_error, eVar, tLMethod_messages_editChatAdmin, (byte) 3));
                    if (op7Var != null) {
                        cn.g3(new qn7(op7Var, tL_error, (byte) 0));
                        break;
                    }
                } else {
                    cn.h3(new pn7(cq7Var, this.b, runnable, (byte) 0), 1000L);
                    break;
                }
                break;
            default:
                ndb ndbVar = (ndb) r28Var;
                ndbVar.getClass();
                cn.g3(new nn3(ndbVar, (j31) obj3, (ef) obj2, tLObject, (TL_stars.TL_starGiftUnique) tLObject2, tL_error, this.b, (CharSequence) obj));
                break;
        }
    }

    public /* synthetic */ bo3(cq7 cq7Var, long j, Runnable runnable, e eVar, TLMethod_messages_editChatAdmin tLMethod_messages_editChatAdmin, op7 op7Var) {
        this.c = cq7Var;
        this.b = j;
        this.d = runnable;
        this.e = eVar;
        this.f = tLMethod_messages_editChatAdmin;
        this.g = op7Var;
    }

    public /* synthetic */ bo3(ndb ndbVar, j31 j31Var, ef efVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, CharSequence charSequence) {
        this.c = ndbVar;
        this.e = j31Var;
        this.d = efVar;
        this.f = tL_starGiftUnique;
        this.b = j;
        this.g = charSequence;
    }
}
