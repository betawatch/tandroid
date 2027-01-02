// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class iqb extends ypb {
    public int end_seq_no;
    public int start_seq_no;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "decryptedMessageActionResend";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.start_seq_no = inputSerializedData.readInt32(z);
        this.end_seq_no = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1360072880);
        outputSerializedData.writeInt32(this.start_seq_no);
        outputSerializedData.writeInt32(this.end_seq_no);
    }
}
