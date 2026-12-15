// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lk3 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ ov7 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ Object g;

    public /* synthetic */ lk3(om3 om3Var, de deVar, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer) {
        this.c = om3Var;
        this.d = deVar;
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
        ov7 ov7Var = this.c;
        switch (b) {
            case 0:
                bm.f3(new ak3((om3) ov7Var, (de) obj2, tLObject, (TLRPC.User) obj3, (TLRPC.Chat) tLObject2, this.b, tL_error, (TLRPC.TL_messages_checkHistoryImportPeer) obj));
                break;
            case 1:
                mj7 mj7Var = (mj7) ov7Var;
                Runnable runnable = (Runnable) obj2;
                e eVar = (e) obj3;
                TLRPC.TL_messages_editChatAdmin tL_messages_editChatAdmin = (TLRPC.TL_messages_editChatAdmin) tLObject2;
                xi7 xi7Var = (xi7) obj;
                if (tL_error != null) {
                    bm.f3(new cg7(mj7Var, tL_error, eVar, tL_messages_editChatAdmin, (byte) 3));
                    if (xi7Var != null) {
                        bm.f3(new eh7(xi7Var, tL_error, (byte) 0));
                        break;
                    }
                } else {
                    bm.g3(new dh7(mj7Var, this.b, runnable, (byte) 0), 1000L);
                    break;
                }
                break;
            default:
                t4b t4bVar = (t4b) ov7Var;
                t4bVar.getClass();
                bm.f3(new ak3(t4bVar, (u11) obj3, (de) obj2, tLObject, (TL_stars.TL_starGiftUnique) tLObject2, tL_error, this.b, (CharSequence) obj));
                break;
        }
    }

    public /* synthetic */ lk3(mj7 mj7Var, long j, Runnable runnable, e eVar, TLRPC.TL_messages_editChatAdmin tL_messages_editChatAdmin, xi7 xi7Var) {
        this.c = mj7Var;
        this.b = j;
        this.d = runnable;
        this.e = eVar;
        this.f = tL_messages_editChatAdmin;
        this.g = xi7Var;
    }

    public /* synthetic */ lk3(t4b t4bVar, u11 u11Var, de deVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, CharSequence charSequence) {
        this.c = t4bVar;
        this.e = u11Var;
        this.d = deVar;
        this.f = tL_starGiftUnique;
        this.b = j;
        this.g = charSequence;
    }
}
