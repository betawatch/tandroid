// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class l2d extends e2d {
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
