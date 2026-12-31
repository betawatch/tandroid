// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class fje extends TLMethod {
    private int flags;
    public zmc info;
    public g2c invoice;
    public boolean save;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        asd asdVar;
        if (-784000893 != i) {
            asdVar = null;
        } else {
            asdVar = new asd();
            asdVar.shipping_options = new ArrayList<>();
        }
        return (asd) TLObject.TLdeserialize("payments.validatedRequestedInfo", asdVar, inputSerializedData, i, z);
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
