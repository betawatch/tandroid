// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class mib extends jib {
    public int button_id;
    private int flags;
    public int max_quantity;
    public erc peer_type;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "buttonTypeRequestPeer";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.button_id = inputSerializedData.readInt32(z);
        this.peer_type = erc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.max_quantity = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1331208759);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeInt32(this.button_id);
        this.peer_type.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.max_quantity);
    }
}
