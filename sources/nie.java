// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class nie extends TLMethod {
    public String slug;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        xrd xrdVar;
        if (1097619176 != i) {
            xrdVar = null;
        } else {
            xrdVar = new xrd();
            xrdVar.chats = new ArrayList<>();
            xrdVar.users = new ArrayList<>();
        }
        return (xrd) TLObject.TLdeserialize("payments.uniqueStarGift", xrdVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "payments.getUniqueStarGift";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1583919758);
        outputSerializedData.writeString(this.slug);
    }
}
