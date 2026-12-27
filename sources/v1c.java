// default package

import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class v1c extends s1c {
    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "businessAwayMessageScheduleOutsideWorkHours";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1007487743);
    }
}
