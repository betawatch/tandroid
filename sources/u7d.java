// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class u7d extends TLMethod {
    public boolean attached;
    private int flags;
    public long hash;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -1999405994) {
            tLObject = i != 186120336 ? null : new ymc();
        } else {
            xmc xmcVar = new xmc();
            xmcVar.packs = new ArrayList<>();
            xmcVar.stickers = new ArrayList<>();
            xmcVar.dates = new ArrayList<>();
            tLObject = xmcVar;
        }
        return (wmc) TLObject.TLdeserialize("messages.RecentStickers", tLObject, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.getRecentStickers";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1649852357);
        int flag = TLObject.setFlag(this.flags, 1, this.attached);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt64(this.hash);
    }
}
