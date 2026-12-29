// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class cfc extends aec {
    public long game_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messageActionGameScore";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.game_id = inputSerializedData.readInt64(z);
        this.score = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1834538890);
        outputSerializedData.writeInt64(this.game_id);
        outputSerializedData.writeInt32(this.score);
    }
}
