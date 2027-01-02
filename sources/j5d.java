// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class j5d extends e2d {
    public uub message;
    public int qts;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateNewEncryptedMessage";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.message = uub.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.qts = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(314359194);
        this.message.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.qts);
    }
}
