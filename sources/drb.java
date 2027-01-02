// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class drb extends xpb {
    public ArrayList<wcc> entities = new ArrayList<>();
    public int flags;
    public long grouped_id;
    public String message;
    public long reply_to_random_id;
    public int ttl;
    public String via_bot_name;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "decryptedMessage";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.silent = TLObject.hasFlag(readInt32, 32);
        this.random_id = inputSerializedData.readInt64(z);
        this.ttl = inputSerializedData.readInt32(z);
        this.message = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 512)) {
            this.media = nqb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            this.entities = Vector.deserialize(inputSerializedData, new m07((byte) 28), z);
        }
        if (TLObject.hasFlag(this.flags, 2048)) {
            this.via_bot_name = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.reply_to_random_id = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 131072)) {
            this.grouped_id = inputSerializedData.readInt64(z);
        }
        boolean z2 = i21.a;
        dj0.B(this.message, this.entities);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1848883596);
        int flag = TLObject.setFlag(this.flags, 32, this.silent);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2048, this.via_bot_name != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeInt64(this.random_id);
        outputSerializedData.writeInt32(this.ttl);
        outputSerializedData.writeString(this.message);
        if (TLObject.hasFlag(this.flags, 512)) {
            this.media.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            Vector.serialize(outputSerializedData, this.entities);
        }
        if (TLObject.hasFlag(this.flags, 2048)) {
            outputSerializedData.writeString(this.via_bot_name);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeInt64(this.reply_to_random_id);
        }
        if (TLObject.hasFlag(this.flags, 131072)) {
            outputSerializedData.writeInt64(this.grouped_id);
        }
    }
}
