// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class iec extends fec {
    public String emoticon;
    public smd game_outcome;
    public int value;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messageMediaDice";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.value = inputSerializedData.readInt32(z);
        this.emoticon = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.game_outcome = (smd) TLObject.TLdeserialize("messages.emojiGameOutcome", -634726841 != readInt32 ? null : new smd(), inputSerializedData, readInt32, z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(147581959);
        int flag = TLObject.setFlag(this.flags, 1, this.game_outcome != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt32(this.value);
        outputSerializedData.writeString(this.emoticon);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.game_outcome.serializeToStream(outputSerializedData);
        }
    }
}
