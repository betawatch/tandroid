// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class lnb extends hnb {
    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "chatInvitePeek";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.chat = jlb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.expires = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1634294960);
        this.chat.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.expires);
    }
}
