// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_messages_getEmojiGroups;
import org.telegram.tlgen.TLMethod_messages_getEmojiProfilePhotoGroups;
import org.telegram.tlgen.TLMethod_messages_getEmojiStatusGroups;
import org.telegram.tlgen.TLMethod_messages_getEmojiStickerGroups;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class gmb extends fa1 {
    @Override // fa1
    public final void e(int i, Object obj, dyc dycVar) {
        et7.a0(i).a.b(new s89(i, obj, dycVar, (byte) 19));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fa1
    public final void f(int i, Object obj, long j, ea1 ea1Var) {
        TLMethod_messages_getEmojiGroups tLMethod_messages_getEmojiGroups;
        Integer num = (Integer) obj;
        byte b = 2;
        if (num.intValue() == 1) {
            TLMethod_messages_getEmojiStatusGroups tLMethod_messages_getEmojiStatusGroups = new TLMethod_messages_getEmojiStatusGroups();
            tLMethod_messages_getEmojiStatusGroups.hash = (int) j;
            tLMethod_messages_getEmojiGroups = tLMethod_messages_getEmojiStatusGroups;
        } else if (num.intValue() == 2) {
            TLMethod_messages_getEmojiProfilePhotoGroups tLMethod_messages_getEmojiProfilePhotoGroups = new TLMethod_messages_getEmojiProfilePhotoGroups();
            tLMethod_messages_getEmojiProfilePhotoGroups.hash = (int) j;
            tLMethod_messages_getEmojiGroups = tLMethod_messages_getEmojiProfilePhotoGroups;
        } else if (num.intValue() == 3) {
            TLMethod_messages_getEmojiStickerGroups tLMethod_messages_getEmojiStickerGroups = new TLMethod_messages_getEmojiStickerGroups();
            tLMethod_messages_getEmojiStickerGroups.hash = (int) j;
            tLMethod_messages_getEmojiGroups = tLMethod_messages_getEmojiStickerGroups;
        } else {
            TLMethod_messages_getEmojiGroups tLMethod_messages_getEmojiGroups2 = new TLMethod_messages_getEmojiGroups();
            tLMethod_messages_getEmojiGroups2.hash = (int) j;
            tLMethod_messages_getEmojiGroups = tLMethod_messages_getEmojiGroups2;
        }
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_getEmojiGroups, new lp7(ea1Var, b));
    }

    @Override // fa1
    public final void g(int i, Object obj, Object obj2) {
        et7.a0(i).a.b(new s89(i, obj2, obj, (byte) 20));
    }
}
