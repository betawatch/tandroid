// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class k7c extends TLObject {
    public static final /* synthetic */ int a = 0;
    public int date;
    public long user_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "readParticipantDate";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.user_id = inputSerializedData.readInt64(z);
        this.date = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1246753138);
        outputSerializedData.writeInt64(this.user_id);
        outputSerializedData.writeInt32(this.date);
    }
}
