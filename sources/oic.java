// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class oic extends TLObject {
    public int count;
    public ArrayList<TLRPC.ChannelParticipant> participants = new ArrayList<>();
    public ArrayList<TLRPC.User> users = new ArrayList<>();
    public ArrayList<TLRPC.Chat> chats = new ArrayList<>();
}
