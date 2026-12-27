// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class pad extends TLMethod {
    public boolean archive;
    private int flags;
    public ArrayList<TLRPC.InputStickerSet> stickersets;
    public boolean unarchive;
    public boolean uninstall;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.toggleStickerSets";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1257951254);
        int flag = TLObject.setFlag(this.flags, 1, this.uninstall);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.archive);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.unarchive);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        Vector.serialize(outputSerializedData, this.stickersets);
    }
}
