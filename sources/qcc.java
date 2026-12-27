// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class qcc extends x9c {
    public long bot_id;
    public int qts;
    public long user_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateManagedBot";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.user_id = inputSerializedData.readInt64(z);
        this.bot_id = inputSerializedData.readInt64(z);
        this.qts = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1216408986);
        outputSerializedData.writeInt64(this.user_id);
        outputSerializedData.writeInt64(this.bot_id);
        outputSerializedData.writeInt32(this.qts);
    }
}
