// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class h3c extends TLObject {
    public int date;
    public int id;
    public TLRPC.Peer peer;

    public static h3c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (h3c) TLObject.TLdeserialize("feedPosition", 1348066419 != i ? null : new h3c(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "feedPosition";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.date = inputSerializedData.readInt32(z);
        this.peer = TLRPC.Peer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.id = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1348066419);
        outputSerializedData.writeInt32(this.date);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.id);
    }
}
