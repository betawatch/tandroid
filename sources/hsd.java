// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class hsd extends TLMethod {
    public v2c chatlist;
    public int flags;
    public ArrayList<p5c> peers = new ArrayList<>();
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
