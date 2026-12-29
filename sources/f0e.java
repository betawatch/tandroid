// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class f0e extends TLMethod {
    public sbc bot;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        dsb dsbVar;
        if (-1816172929 != i) {
            dsbVar = null;
        } else {
            dsbVar = new dsb();
            dsbVar.users = new ArrayList<>();
        }
        return (dsb) TLObject.TLdeserialize("attachMenuBotsBot", dsbVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.getAttachMenuBot";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1998676370);
        this.bot.serializeToStream(outputSerializedData);
    }
}
