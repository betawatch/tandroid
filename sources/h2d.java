// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class h2d extends a2d {
    public long bot_id;
    public String chat_data;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateBotProfileWidgetData";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.bot_id = inputSerializedData.readInt64(z);
        this.chat_data = inputSerializedData.readString(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-389670232);
        outputSerializedData.writeInt64(this.bot_id);
        outputSerializedData.writeString(this.chat_data);
    }
}
