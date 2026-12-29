// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class uzb extends TLObject {
    public static final /* synthetic */ int a = 0;
    public boolean can_view_history;
    public int flags;
    public ukc peer;
    public boolean visible;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "communityPeer";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.can_view_history = TLObject.hasFlag(readInt32, 4);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.visible = inputSerializedData.readBool(z);
        }
        this.peer = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1981030077);
        int flag = TLObject.setFlag(this.flags, 4, this.can_view_history);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeBool(this.visible);
        }
        this.peer.serializeToStream(outputSerializedData);
    }
}
