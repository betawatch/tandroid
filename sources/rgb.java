// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class rgb extends jgb {
    @Override // jgb, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags |= 7;
        this.user_id = inputSerializedData.readInt32(z);
        inputSerializedData.readInt32(z);
        inputSerializedData.readString(z);
        this.description = inputSerializedData.readString(z);
        this.commands = Vector.deserialize(inputSerializedData, new ffb((byte) 2), z);
    }
}
