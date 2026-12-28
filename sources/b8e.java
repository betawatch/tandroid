// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class b8e extends TLMethod {
    public h4c call;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        pgd pgdVar;
        if (-1658995418 != i) {
            pgdVar = null;
        } else {
            pgdVar = new pgd();
            pgdVar.top_donors = new ArrayList<>();
            pgdVar.chats = new ArrayList<>();
            pgdVar.users = new ArrayList<>();
        }
        return (pgd) TLObject.TLdeserialize("phone.groupCallStars", pgdVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "phone.getGroupCallStars";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1868784386);
        this.call.serializeToStream(outputSerializedData);
    }
}
