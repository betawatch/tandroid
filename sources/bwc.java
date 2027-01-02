// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class bwc extends TLObject {
    public static final /* synthetic */ int a = 0;
    public String additional_info;
    private int flags;
    public ylc peer;
    public byte[] random_id;
    public String sponsor_info;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "sponsoredPeer";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.random_id = inputSerializedData.readByteArray(z);
        this.peer = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.sponsor_info = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.additional_info = inputSerializedData.readString(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-963180333);
        int flag = TLObject.setFlag(this.flags, 1, this.sponsor_info != null);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.additional_info != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeByteArray(this.random_id);
        this.peer.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.sponsor_info);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.additional_info);
        }
    }
}
