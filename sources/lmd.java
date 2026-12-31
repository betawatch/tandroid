// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class lmd extends kmd {
    public int current_streak;
    private int flags;
    public String game_hash;
    public ArrayList<Integer> params;
    public int plays_left;
    public long prev_stake;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.emojiGameDiceInfo";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.game_hash = inputSerializedData.readString(z);
        this.prev_stake = inputSerializedData.readInt64(z);
        this.current_streak = inputSerializedData.readInt32(z);
        this.params = Vector.deserializeInt(inputSerializedData, z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.plays_left = inputSerializedData.readInt32(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1155883043);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeString(this.game_hash);
        outputSerializedData.writeInt64(this.prev_stake);
        outputSerializedData.writeInt32(this.current_streak);
        Vector.serializeInt(outputSerializedData, this.params);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.plays_left);
        }
    }
}
