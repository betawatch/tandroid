// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class jcc extends x9c {
    public TLRPC.InputGroupCall call;
    public k3c message;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateGroupCallMessage";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.call = TLRPC.InputGroupCall.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        int readInt32 = inputSerializedData.readInt32(z);
        this.message = (k3c) TLObject.TLdeserialize(TLRPC.TL_groupCallMessage.constructorName, 445316222 != readInt32 ? null : new k3c(), inputSerializedData, readInt32, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-667783411);
        this.call.serializeToStream(outputSerializedData);
        this.message.serializeToStream(outputSerializedData);
    }
}
