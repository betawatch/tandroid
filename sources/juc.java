// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class juc extends TLObject {
    public byte[] hash;
    public kuc type;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "secureValueHash";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.type = kuc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.hash = inputSerializedData.readByteArray(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-316748368);
        outputSerializedData.writeInt32(this.type.constructor);
        outputSerializedData.writeByteArray(this.hash);
    }
}
