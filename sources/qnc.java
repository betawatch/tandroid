// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class qnc extends TLObject {
    public byte[] hash;
    public rnc type;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "secureValueHash";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.type = rnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.hash = inputSerializedData.readByteArray(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-316748368);
        this.type.serializeToStream(outputSerializedData);
        outputSerializedData.writeByteArray(this.hash);
    }
}
