// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class ogc extends a9c {
    public static final int constructor = 2055212554;

    @Override // org.telegram.tgnet.TLObject
    public String getName() {
        return "messageService";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.out = TLObject.hasFlag(readInt32, 2);
        this.mentioned = TLObject.hasFlag(this.flags, 16);
        this.media_unread = TLObject.hasFlag(this.flags, 32);
        this.reactions_are_possible = TLObject.hasFlag(this.flags, 512);
        this.silent = TLObject.hasFlag(this.flags, TLObject.FLAG_13);
        this.post = TLObject.hasFlag(this.flags, TLObject.FLAG_14);
        this.legacy = TLObject.hasFlag(this.flags, TLObject.FLAG_19);
        this.id = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 256)) {
            this.from_id = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.peer_id = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_28)) {
            this.saved_peer_id = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.reply_to = agc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.date = inputSerializedData.readInt32(z);
        this.action = b9c.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_20)) {
            this.reactions = sfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 33554432)) {
            this.ttl_period = inputSerializedData.readInt32(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(constructor);
        int flag = TLObject.setFlag(this.flags, 2, this.out);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 16, this.mentioned);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 32, this.media_unread);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 512, this.reactions_are_possible);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, TLObject.FLAG_13, this.silent);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, TLObject.FLAG_14, this.post);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, TLObject.FLAG_19, this.legacy);
        this.flags = flag7;
        int flag8 = TLObject.setFlag(flag7, TLObject.FLAG_28, this.saved_peer_id != null);
        this.flags = flag8;
        int flag9 = TLObject.setFlag(flag8, 8, this.reply_to != null);
        this.flags = flag9;
        outputSerializedData.writeInt32(flag9);
        outputSerializedData.writeInt32(this.id);
        if (TLObject.hasFlag(this.flags, 256)) {
            this.from_id.serializeToStream(outputSerializedData);
        }
        this.peer_id.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_28)) {
            this.saved_peer_id.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.reply_to.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeInt32(this.date);
        this.action.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_20)) {
            this.reactions.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 33554432)) {
            outputSerializedData.writeInt32(this.ttl_period);
        }
    }
}
