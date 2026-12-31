// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class o4d extends a2d {
    public long chat_instance;
    public String chat_type;
    public byte[] data;
    private int flags;
    public uzb inline_message_id;
    public long query_id;
    public pdd query_type;
    public long user_id;
    public oud wallet_card;
    public long widget_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateInlineBotWidgetQuery";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.query_id = inputSerializedData.readInt64(z);
        this.query_type = pdd.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.user_id = inputSerializedData.readInt64(z);
        int readInt32 = inputSerializedData.readInt32(z);
        this.inline_message_id = (uzb) TLObject.TLdeserialize("InputBotInlineMessageID", readInt32 != -1995686519 ? null : new vzb(), inputSerializedData, readInt32, z);
        this.chat_instance = inputSerializedData.readInt64(z);
        this.chat_type = inputSerializedData.readString(z);
        this.data = inputSerializedData.readByteArray(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.widget_id = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.wallet_card = oud.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1510965752);
        int flag = TLObject.setFlag(this.flags, 2, this.wallet_card != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt64(this.query_id);
        this.query_type.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.user_id);
        this.inline_message_id.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.chat_instance);
        outputSerializedData.writeString(this.chat_type);
        outputSerializedData.writeByteArray(this.data);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt64(this.widget_id);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.wallet_card.serializeToStream(outputSerializedData);
        }
    }
}
