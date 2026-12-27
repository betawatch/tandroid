// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class s7c extends TLObject {
    public static final /* synthetic */ int a = 0;
    public int count;
    public int date;
    public int max_msg_id;
    public int min_msg_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "searchResultsCalendarPeriod";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.date = inputSerializedData.readInt32(z);
        this.min_msg_id = inputSerializedData.readInt32(z);
        this.max_msg_id = inputSerializedData.readInt32(z);
        this.count = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-911191137);
        outputSerializedData.writeInt32(this.date);
        outputSerializedData.writeInt32(this.min_msg_id);
        outputSerializedData.writeInt32(this.max_msg_id);
        outputSerializedData.writeInt32(this.count);
    }
}
