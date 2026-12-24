// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_messages_checkHistoryImportPeer;
import org.telegram.tlgen.TLMethod_messages_editChatAdmin;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class do3 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ f38 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ Object g;

    public /* synthetic */ do3(gq3 gq3Var, ef efVar, TLRPC.User user, TLRPC.Chat chat, long j, TLMethod_messages_checkHistoryImportPeer tLMethod_messages_checkHistoryImportPeer) {
        this.c = gq3Var;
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
        f38 f38Var = this.c;
        switch (b) {
            case 0:
                cn.g3(new pn3((gq3) f38Var, (ef) obj2, tLObject, (TLRPC.User) obj3, (TLRPC.Chat) tLObject2, this.b, tL_error, (TLMethod_messages_checkHistoryImportPeer) obj));
                break;
            case 1:
                pq7 pq7Var = (pq7) f38Var;
                Runnable runnable = (Runnable) obj2;
                e eVar = (e) obj3;
                TLMethod_messages_editChatAdmin tLMethod_messages_editChatAdmin = (TLMethod_messages_editChatAdmin) tLObject2;
                bq7 bq7Var = (bq7) obj;
                if (tL_error != null) {
                    cn.g3(new om7(pq7Var, tL_error, eVar, tLMethod_messages_editChatAdmin, (byte) 3));
                    if (bq7Var != null) {
                        cn.g3(new eo7(bq7Var, tL_error, (byte) 0));
                        break;
                    }
                } else {
                    cn.h3(new do7(pq7Var, this.b, runnable, (byte) 0), 1000L);
                    break;
                }
                break;
            default:
                meb mebVar = (meb) f38Var;
                mebVar.getClass();
                cn.g3(new pn3(mebVar, (l31) obj3, (ef) obj2, tLObject, (TL_stars.TL_starGiftUnique) tLObject2, tL_error, this.b, (CharSequence) obj));
                break;
        }
    }

    public /* synthetic */ do3(pq7 pq7Var, long j, Runnable runnable, e eVar, TLMethod_messages_editChatAdmin tLMethod_messages_editChatAdmin, bq7 bq7Var) {
        this.c = pq7Var;
        this.b = j;
        this.d = runnable;
        this.e = eVar;
        this.f = tLMethod_messages_editChatAdmin;
        this.g = bq7Var;
    }

    public /* synthetic */ do3(meb mebVar, l31 l31Var, ef efVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, CharSequence charSequence) {
        this.c = mebVar;
        this.e = l31Var;
        this.d = efVar;
        this.f = tL_starGiftUnique;
        this.b = j;
        this.g = charSequence;
    }
}
