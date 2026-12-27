// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class eqc extends TLObject {
    public int date;
    public TLRPC.TL_updates_state intermediate_state;
    public int pts;
    public int seq;
    public TLRPC.TL_updates_state state;
    public ArrayList<TLRPC.ForumTopic> topics;
    public ArrayList<TLRPC.Message> new_messages = new ArrayList<>();
    public ArrayList<TLRPC.EncryptedMessage> new_encrypted_messages = new ArrayList<>();
    public ArrayList<x9c> other_updates = new ArrayList<>();
    public ArrayList<TLRPC.Chat> chats = new ArrayList<>();
    public ArrayList<TLRPC.User> users = new ArrayList<>();
}
