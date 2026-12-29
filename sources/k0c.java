// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class k0c extends h0c {
    public static final int constructor = -1772913705;
    public String emoticon;

    @Override // org.telegram.tgnet.TLObject
    public String getName() {
        return "dialogFilterChatlist";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.has_my_invites = TLObject.hasFlag(readInt32, 67108864);
        this.title_noanimate = TLObject.hasFlag(this.flags, TLObject.FLAG_28);
        this.id = inputSerializedData.readInt32(z);
        this.title = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 33554432)) {
            this.emoticon = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_27)) {
            this.color = inputSerializedData.readInt32(z);
        }
        byte b = 8;
        this.pinned_peers = Vector.deserialize(inputSerializedData, new nfe(b), z);
        this.include_peers = Vector.deserialize(inputSerializedData, new nfe(b), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(constructor);
        int flag = TLObject.setFlag(this.flags, 67108864, this.has_my_invites);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, TLObject.FLAG_28, this.title_noanimate);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeInt32(this.id);
        this.title.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 33554432)) {
            outputSerializedData.writeString(this.emoticon);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_27)) {
            outputSerializedData.writeInt32(this.color);
        }
        Vector.serialize(outputSerializedData, this.pinned_peers);
        Vector.serialize(outputSerializedData, this.include_peers);
    }
}
