// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class jcd extends hcd {
    public long channel_id;
    private int flags;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "walletTransactionPeerChannel";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.channel_id = inputSerializedData.readInt64(z);
        this.address = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.domain = inputSerializedData.readString(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1424428081);
        int flag = TLObject.setFlag(this.flags, 1, this.domain != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt64(this.channel_id);
        outputSerializedData.writeString(this.address);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.domain);
        }
    }
}
