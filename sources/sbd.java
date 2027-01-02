// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class sbd extends rbd {
    @Override // rbd, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.isDefault = TLObject.hasFlag(readInt32, 2);
        this.dark = TLObject.hasFlag(this.flags, 16);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.settings = nbd.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }
}
