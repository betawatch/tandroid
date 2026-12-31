// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class pfc extends mfc {
    public String emoticon;
    public nmd game_outcome;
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
            this.game_outcome = (nmd) TLObject.TLdeserialize("messages.emojiGameOutcome", -634726841 != readInt32 ? null : new nmd(), inputSerializedData, readInt32, z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(147581959);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeInt32(this.value);
        outputSerializedData.writeString(this.emoticon);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.game_outcome.serializeToStream(outputSerializedData);
        }
    }
}
