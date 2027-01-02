// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qib extends jib {
    public int button_id;
    private int flags;
    public int max_quantity;
    public boolean name_requested;
    public erc peer_type;
    public boolean photo_requested;
    public boolean username_requested;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputButtonTypeRequestPeer";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.name_requested = TLObject.hasFlag(readInt32, 1);
        this.username_requested = TLObject.hasFlag(this.flags, 2);
        this.photo_requested = TLObject.hasFlag(this.flags, 4);
        this.button_id = inputSerializedData.readInt32(z);
        this.peer_type = erc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.max_quantity = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1071802622);
        int flag = TLObject.setFlag(this.flags, 1, this.name_requested);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.username_requested);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.photo_requested);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        outputSerializedData.writeInt32(this.button_id);
        this.peer_type.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.max_quantity);
    }
}
