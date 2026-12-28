// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class rud extends TLMethod {
    public z2c collectible;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        j8d j8dVar;
        if (1651093407 != i) {
            j8dVar = null;
        } else {
            j8dVar = new j8d();
            j8dVar.chats = new ArrayList<>();
            j8dVar.users = new ArrayList<>();
        }
        return (j8d) TLObject.TLdeserialize("fragment.collectibleInfo", j8dVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "fragment.getCollectibleInfo";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1105295942);
        this.collectible.serializeToStream(outputSerializedData);
    }
}
