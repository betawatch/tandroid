// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pj3 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ as7 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ Object g;

    public /* synthetic */ pj3(sl3 sl3Var, qd qdVar, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer) {
        this.c = sl3Var;
        this.d = qdVar;
        this.e = user;
        this.f = chat;
        this.b = j;
        this.g = tL_messages_checkHistoryImportPeer;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.g;
        TLObject tLObject2 = this.f;
        Object obj2 = this.d;
        Object obj3 = this.e;
        as7 as7Var = this.c;
        switch (b) {
            case 0:
                pl.e3(new dj3((sl3) as7Var, (qd) obj2, tLObject, (TLRPC.User) obj3, (TLRPC.Chat) tLObject2, this.b, tL_error, (TLRPC.TL_messages_checkHistoryImportPeer) obj));
                break;
            case 1:
                ah7 ah7Var = (ah7) as7Var;
                Runnable runnable = (Runnable) obj2;
                e eVar = (e) obj3;
                TLRPC.TL_messages_editChatAdmin tL_messages_editChatAdmin = (TLRPC.TL_messages_editChatAdmin) tLObject2;
                mg7 mg7Var = (mg7) obj;
                if (tL_error != null) {
                    pl.e3(new dd7(ah7Var, tL_error, eVar, tL_messages_editChatAdmin, (byte) 3));
                    if (mg7Var != null) {
                        pl.e3(new te7(mg7Var, tL_error, (byte) 1));
                        break;
                    }
                } else {
                    pl.f3(new re7(ah7Var, this.b, runnable, (byte) 1), 1000L);
                    break;
                }
                break;
            default:
                q0b q0bVar = (q0b) as7Var;
                q0bVar.getClass();
                pl.e3(new dj3(q0bVar, (k11) obj3, (qd) obj2, tLObject, (TL_stars.TL_starGiftUnique) tLObject2, tL_error, this.b, (CharSequence) obj));
                break;
        }
    }

    public /* synthetic */ pj3(ah7 ah7Var, long j, Runnable runnable, e eVar, TLRPC.TL_messages_editChatAdmin tL_messages_editChatAdmin, mg7 mg7Var) {
        this.c = ah7Var;
        this.b = j;
        this.d = runnable;
        this.e = eVar;
        this.f = tL_messages_editChatAdmin;
        this.g = mg7Var;
    }

    public /* synthetic */ pj3(q0b q0bVar, k11 k11Var, qd qdVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, CharSequence charSequence) {
        this.c = q0bVar;
        this.e = k11Var;
        this.d = qdVar;
        this.f = tL_starGiftUnique;
        this.b = j;
        this.g = charSequence;
    }
}
