// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ctc extends TLMethod {
    public long hash;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        xhc xhcVar;
        if (i != -842824308) {
            xhcVar = i != 471437699 ? null : new zhc();
        } else {
            yhc yhcVar = new yhc();
            yhcVar.wallpapers = new ArrayList<>();
            xhcVar = yhcVar;
        }
        return (xhc) TLObject.TLdeserialize("account.WallPapers", xhcVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "account.getWallPapers";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(127302966);
        outputSerializedData.writeInt64(this.hash);
    }
}
