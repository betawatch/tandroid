// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class uhb extends thb {
    @Override // thb, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.can_modify_custom_description = TLObject.hasFlag(readInt32, 2);
        this.icon = inputSerializedData.readInt64(z);
        this.company = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.custom_description = ndi.a(inputSerializedData.readString(z));
        }
    }
}
