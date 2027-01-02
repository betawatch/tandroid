// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class frb extends erb {
    public byte[] random_bytes;

    @Override // erb, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.random_id = inputSerializedData.readInt64(z);
        this.random_bytes = inputSerializedData.readByteArray(z);
        this.action = ypb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // erb, org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1438109059);
        outputSerializedData.writeInt64(this.random_id);
        outputSerializedData.writeByteArray(this.random_bytes);
        this.action.serializeToStream(outputSerializedData);
    }
}
