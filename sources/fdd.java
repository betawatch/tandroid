// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class fdd extends edd {
    public ArrayList<Integer> dates;
    public long hash;
    public ArrayList<qrc> packs;
    public ArrayList<TLRPC.Document> stickers;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.recentStickers";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash = inputSerializedData.readInt64(z);
        this.packs = Vector.deserialize(inputSerializedData, new wbe((byte) 24), z);
        this.stickers = Vector.deserialize(inputSerializedData, new wbe((byte) 11), z);
        this.dates = Vector.deserializeInt(inputSerializedData, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1999405994);
        outputSerializedData.writeInt64(this.hash);
        Vector.serialize(outputSerializedData, this.packs);
        Vector.serialize(outputSerializedData, this.stickers);
        Vector.serializeInt(outputSerializedData, this.dates);
    }
}
