// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class kuc extends TLMethod {
    public long hash;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        wgc wgcVar;
        if (i != -2027776014) {
            wgcVar = i != 1140283053 ? null : new ygc();
        } else {
            xgc xgcVar = new xgc();
            xgcVar.providers = new ArrayList<>();
            wgcVar = xgcVar;
        }
        return (wgc) TLObject.TLdeserialize("agent.Providers", wgcVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "agent.getProviders";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-837913581);
        outputSerializedData.writeInt64(this.hash);
    }
}
