// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class mxb extends TLObject {
    public static final /* synthetic */ int a = 0;
    public boolean can_view_history;
    public int flags;
    public cic peer;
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
        this.peer = cic.a(inputSerializedData, inputSerializedData.readInt32(z), z);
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
