// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class e0d extends TLMethod {
    public a4c chatlist;
    public int flags;
    public ArrayList<TLRPC.InputPeer> peers = new ArrayList<>();
    public boolean revoked;
    public String slug;
    public String title;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_chatlists.TL_exportedChatlistInvite.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "chatlists.editExportedInvite";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1698543165);
        int flag = TLObject.setFlag(this.flags, 2, this.title != null);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 1, this.revoked);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.chatlist.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.slug);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.title);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            Vector.serialize(outputSerializedData, this.peers);
        }
    }
}
