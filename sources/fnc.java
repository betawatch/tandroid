// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class fnc extends enc {
    @Override // enc, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.udp_p2p = TLObject.hasFlag(readInt32, 1);
        this.udp_reflector = TLObject.hasFlag(this.flags, 2);
        this.min_layer = inputSerializedData.readInt32(z);
        this.max_layer = inputSerializedData.readInt32(z);
    }
}
