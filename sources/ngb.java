// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ngb extends jgb {
    @Override // jgb, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags |= 15;
        this.user_id = inputSerializedData.readInt64(z);
        this.description = inputSerializedData.readString(z);
        this.commands = Vector.deserialize(inputSerializedData, new ffb((byte) 2), z);
        this.menu_button = khb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }
}
