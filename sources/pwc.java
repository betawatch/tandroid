// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class pwc extends rvc {
    public long chat_id;
    public int date;
    public long inviter_id;
    public long user_id;
    public int version;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateChatParticipantAdd";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.chat_id = inputSerializedData.readInt64(z);
        this.user_id = inputSerializedData.readInt64(z);
        this.inviter_id = inputSerializedData.readInt64(z);
        this.date = inputSerializedData.readInt32(z);
        this.version = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1037718609);
        outputSerializedData.writeInt64(this.chat_id);
        outputSerializedData.writeInt64(this.user_id);
        outputSerializedData.writeInt64(this.inviter_id);
        outputSerializedData.writeInt32(this.date);
        outputSerializedData.writeInt32(this.version);
    }
}
