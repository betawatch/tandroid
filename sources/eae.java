// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class eae extends TLMethod {
    private int flags;
    public skc info;
    public c7c invoice;
    public boolean save;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        gjd gjdVar;
        if (-784000893 != i) {
            gjdVar = null;
        } else {
            gjdVar = new gjd();
            gjdVar.shipping_options = new ArrayList<>();
        }
        return (gjd) TLObject.TLdeserialize("payments.validatedRequestedInfo", gjdVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "payments.validateRequestedInfo";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1228345045);
        int flag = TLObject.setFlag(this.flags, 1, this.save);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.invoice.serializeToStream(outputSerializedData);
        this.info.serializeToStream(outputSerializedData);
    }
}
