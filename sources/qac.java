// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class qac extends p8c {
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
