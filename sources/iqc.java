// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class iqc extends TLObject {
    public byte[] hash;
    public jqc type;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "secureValueHash";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.type = jqc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.hash = inputSerializedData.readByteArray(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-316748368);
        this.type.serializeToStream(outputSerializedData);
        outputSerializedData.writeByteArray(this.hash);
    }
}
