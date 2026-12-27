// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class nsc extends TLMethod {
    private int flags;
    public boolean high;
    public boolean low;
    public TLRPC.TL_autoDownloadSettings settings;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "account.saveAutoDownloadSettings";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1995661875);
        int flag = TLObject.setFlag(this.flags, 1, this.low);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.high);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.settings.serializeToStream(outputSerializedData);
    }
}
