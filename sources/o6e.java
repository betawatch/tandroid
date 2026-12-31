// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class o6e extends TLMethod {
    public u0c collectible;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        gjd gjdVar;
        if (1651093407 != i) {
            gjdVar = null;
        } else {
            gjdVar = new gjd();
            gjdVar.chats = new ArrayList<>();
            gjdVar.users = new ArrayList<>();
        }
        return (gjd) TLObject.TLdeserialize("fragment.collectibleInfo", gjdVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "fragment.getCollectibleInfo";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1105295942);
        this.collectible.serializeToStream(outputSerializedData);
    }
}
