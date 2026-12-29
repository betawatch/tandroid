// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class k2e extends TLMethod {
    public sbc bot;
    public String id;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        qfd qfdVar;
        if (-11046771 != i) {
            qfdVar = null;
        } else {
            qfdVar = new qfd();
            qfdVar.peer_types = new ArrayList<>();
            qfdVar.users = new ArrayList<>();
        }
        return (qfd) TLObject.TLdeserialize("messages.preparedInlineMessage", qfdVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.getPreparedInlineMessage";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2055291464);
        this.bot.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.id);
    }
}
