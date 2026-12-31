// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class qbe extends TLMethod {
    public boolean attached;
    private int flags;
    public long hash;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -1999405994) {
            tLObject = i != 186120336 ? null : new jod();
        } else {
            iod iodVar = new iod();
            iodVar.packs = new ArrayList<>();
            iodVar.stickers = new ArrayList<>();
            iodVar.dates = new ArrayList<>();
            tLObject = iodVar;
        }
        return (hod) TLObject.TLdeserialize("messages.RecentStickers", tLObject, inputSerializedData, i, z);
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
