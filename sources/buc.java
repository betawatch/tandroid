// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class buc extends ztc {
    public byte[] data_hash;
    public String field;
    public String text;
    public kuc type;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "secureValueErrorData";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.type = kuc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.data_hash = inputSerializedData.readByteArray(z);
        this.field = inputSerializedData.readString(z);
        this.text = inputSerializedData.readString(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-391902247);
        outputSerializedData.writeInt32(this.type.constructor);
        outputSerializedData.writeByteArray(this.data_hash);
        outputSerializedData.writeString(this.field);
        outputSerializedData.writeString(this.text);
    }
}
