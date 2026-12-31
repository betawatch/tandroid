// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class b4d extends a2d {
    public int chat_id;
    public int date;
    public int max_date;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateEncryptedMessagesRead";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.chat_id = inputSerializedData.readInt32(z);
        this.max_date = inputSerializedData.readInt32(z);
        this.date = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(956179895);
        outputSerializedData.writeInt32(this.chat_id);
        outputSerializedData.writeInt32(this.max_date);
        outputSerializedData.writeInt32(this.date);
    }
}
