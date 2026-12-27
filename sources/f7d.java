// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class f7d extends TLMethod {
    public int limit;
    public long offset_id;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        nmc nmcVar;
        if (-83926371 != i) {
            nmcVar = null;
        } else {
            nmcVar = new nmc();
            nmcVar.sets = new ArrayList<>();
        }
        return (nmc) TLObject.TLdeserialize("messages.myStickers", nmcVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.getMyStickers";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-793386500);
        outputSerializedData.writeInt64(this.offset_id);
        outputSerializedData.writeInt32(this.limit);
    }
}
