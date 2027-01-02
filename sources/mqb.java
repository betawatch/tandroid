// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class mqb extends TLObject {
    public int in_seq_no;
    public int layer;
    public xpb message;
    public int out_seq_no;
    public byte[] random_bytes;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "decryptedMessageLayer";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject drbVar;
        this.random_bytes = inputSerializedData.readByteArray(z);
        this.layer = inputSerializedData.readInt32(z);
        this.in_seq_no = inputSerializedData.readInt32(z);
        this.out_seq_no = inputSerializedData.readInt32(z);
        int readInt32 = inputSerializedData.readInt32(z);
        switch (readInt32) {
            case -1848883596:
                drbVar = new drb();
                break;
            case -1438109059:
                drbVar = new frb();
                break;
            case 528568095:
                drbVar = new irb();
                break;
            case 541931640:
                drbVar = new grb();
                break;
            case 917541342:
                drbVar = new hrb();
                break;
            case 1930838368:
                drbVar = new erb();
                break;
            default:
                drbVar = null;
                break;
        }
        this.message = (xpb) TLObject.TLdeserialize("DecryptedMessage", drbVar, inputSerializedData, readInt32, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(467867529);
        outputSerializedData.writeByteArray(this.random_bytes);
        outputSerializedData.writeInt32(this.layer);
        outputSerializedData.writeInt32(this.in_seq_no);
        outputSerializedData.writeInt32(this.out_seq_no);
        this.message.serializeToStream(outputSerializedData);
    }
}
