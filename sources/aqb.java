// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class aqb extends ypb {
    public byte[] g_b;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "decryptedMessageActionAcceptKey";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.exchange_id = inputSerializedData.readInt64(z);
        this.g_b = inputSerializedData.readByteArray(z);
        this.key_fingerprint = inputSerializedData.readInt64(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1877046107);
        outputSerializedData.writeInt64(this.exchange_id);
        outputSerializedData.writeByteArray(this.g_b);
        outputSerializedData.writeInt64(this.key_fingerprint);
    }
}
