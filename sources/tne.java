// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class tne extends TLMethod {
    public g6c id;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        pud pudVar;
        if (997004590 != i) {
            pudVar = null;
        } else {
            pudVar = new pud();
            pudVar.chats = new ArrayList<>();
            pudVar.users = new ArrayList<>();
        }
        return (pud) TLObject.TLdeserialize("users.userFull", pudVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "users.getFullUser";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1240508136);
        this.id.serializeToStream(outputSerializedData);
    }
}
