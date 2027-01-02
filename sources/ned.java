// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ned extends TLObject {
    public ArrayList<qlc> passkeys;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "account.passkeys";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.passkeys = Vector.deserialize(inputSerializedData, new j0d((byte) 19), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-119494116);
        Vector.serialize(outputSerializedData, this.passkeys);
    }
}
