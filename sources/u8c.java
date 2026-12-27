// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.tl.TL_bots;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class u8c extends p8c {
    public long bot_id;
    public TL_bots.BotMenuButton button;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateBotMenuButton";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.bot_id = inputSerializedData.readInt64(z);
        this.button = TL_bots.BotMenuButton.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(347625491);
        outputSerializedData.writeInt64(this.bot_id);
        this.button.serializeToStream(outputSerializedData);
    }
}
