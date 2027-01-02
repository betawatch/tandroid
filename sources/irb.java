// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class irb extends drb {
    public byte[] random_bytes;

    @Override // drb, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.random_id = inputSerializedData.readInt64(z);
        this.random_bytes = inputSerializedData.readByteArray(z);
        this.message = inputSerializedData.readString(z);
        this.media = nqb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        boolean z2 = i21.a;
        dj0.B(this.message, this.entities);
    }

    @Override // drb, org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(528568095);
        outputSerializedData.writeInt64(this.random_id);
        outputSerializedData.writeByteArray(this.random_bytes);
        outputSerializedData.writeString(this.message);
        this.media.serializeToStream(outputSerializedData);
    }
}
