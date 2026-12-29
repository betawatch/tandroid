// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class sxd extends TLMethod {
    public String path;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        rbd rbdVar;
        if (i == 1722786150) {
            rbdVar = new rbd();
        } else if (i != 1783556146) {
            rbdVar = null;
        } else {
            qbd qbdVar = new qbd();
            qbdVar.entities = new ArrayList<>();
            rbdVar = qbdVar;
        }
        return (pbd) TLObject.TLdeserialize("help.DeepLinkInfo", rbdVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "help.getDeepLinkInfo";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1072547679);
        outputSerializedData.writeString(this.path);
    }
}
