// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class uhd extends thd {
    public String emoticon;
    public int flags;
    public boolean title_noanimate;
    public h1d title = new h1d();
    public ArrayList<ylc> peers = new ArrayList<>();
    public ArrayList<jlb> chats = new ArrayList<>();
    public ArrayList<w8d> users = new ArrayList<>();

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "chatlists.chatlistInvite";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.title_noanimate = TLObject.hasFlag(readInt32, 2);
        this.title = h1d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.emoticon = inputSerializedData.readString(z);
        }
        this.peers = Vector.deserialize(inputSerializedData, new m07((byte) 26), z);
        this.chats = Vector.deserialize(inputSerializedData, new j0d((byte) 8), z);
        this.users = Vector.deserialize(inputSerializedData, new fce((byte) 20), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-250687953);
        int flag = TLObject.setFlag(this.flags, 2, this.title_noanimate);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 1, this.emoticon != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.title.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.emoticon);
        }
        Vector.serialize(outputSerializedData, this.peers);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
