// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class orb extends lrb {
    public String emoticon;
    public boolean has_my_invites;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "dialogFilterChatlist";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.has_my_invites = TLObject.hasFlag(readInt32, 67108864);
        this.title_noanimate = TLObject.hasFlag(this.flags, TLObject.FLAG_28);
        this.id = inputSerializedData.readInt32(z);
        this.title = h1d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 33554432)) {
            this.emoticon = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_27)) {
            this.color = inputSerializedData.readInt32(z);
        }
        byte b = 9;
        this.pinned_peers = Vector.deserialize(inputSerializedData, new ffb(b), z);
        this.include_peers = Vector.deserialize(inputSerializedData, new ffb(b), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1772913705);
        int flag = TLObject.setFlag(this.flags, 67108864, this.has_my_invites);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, TLObject.FLAG_28, this.title_noanimate);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 33554432, this.emoticon != null);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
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
