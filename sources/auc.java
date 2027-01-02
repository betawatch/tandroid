// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class auc extends ztc {
    public byte[] hash;
    public String text;
    public kuc type;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "secureValueError";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.type = kuc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.hash = inputSerializedData.readByteArray(z);
        this.text = inputSerializedData.readString(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2036501105);
        outputSerializedData.writeInt32(this.type.constructor);
        outputSerializedData.writeByteArray(this.hash);
        outputSerializedData.writeString(this.text);
    }
}
