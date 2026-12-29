// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class f3e extends TLMethod {
    public String emoticon;
    public long hash;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        zgd zgdVar;
        if (i == -244016606) {
            zgdVar = new zgd();
        } else if (i != 816245886) {
            zgdVar = null;
        } else {
            ygd ygdVar = new ygd();
            ygdVar.stickers = new ArrayList<>();
            zgdVar = ygdVar;
        }
        return (xgd) TLObject.TLdeserialize("messages.Stickers", zgdVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.getStickers";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-710552671);
        outputSerializedData.writeString(this.emoticon);
        outputSerializedData.writeInt64(this.hash);
    }
}
