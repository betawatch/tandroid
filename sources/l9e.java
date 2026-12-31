// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class l9e extends TLMethod {
    public int hash;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        hld hldVar;
        if (i == -1626924713) {
            hldVar = new hld();
        } else if (i != 1989032621) {
            hldVar = null;
        } else {
            gld gldVar = new gld();
            gldVar.reactions = new ArrayList<>();
            hldVar = gldVar;
        }
        return (fld) TLObject.TLdeserialize("messages.AvailableReactions", hldVar, inputSerializedData, i, z);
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
