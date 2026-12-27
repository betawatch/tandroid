// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class n5d extends TLMethod {
    public int hash;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        ykc ykcVar;
        if (i == -1626924713) {
            ykcVar = new ykc();
        } else if (i != 1989032621) {
            ykcVar = null;
        } else {
            xkc xkcVar = new xkc();
            xkcVar.reactions = new ArrayList<>();
            ykcVar = xkcVar;
        }
        return (wkc) TLObject.TLdeserialize("messages.AvailableReactions", ykcVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.getAvailableReactions";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(417243308);
        outputSerializedData.writeInt32(this.hash);
    }
}
