// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class ghc extends TLObject {
    public int count;
    public ArrayList<TLRPC.ChannelParticipant> participants = new ArrayList<>();
    public ArrayList<TLRPC.User> users = new ArrayList<>();
    public ArrayList<TLRPC.Chat> chats = new ArrayList<>();
}
