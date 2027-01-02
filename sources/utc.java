// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class utc extends TLObject {
    /* JADX WARN: Multi-variable type inference failed */
    public static utc a(InputSerializedData inputSerializedData, int i, boolean z) {
        vtc vtcVar;
        if (i == -2103600678) {
            vtcVar = new vtc();
        } else if (i != 41187252) {
            vtcVar = null;
        } else {
            wtc wtcVar = new wtc();
            wtcVar.types = new ArrayList<>();
            vtcVar = wtcVar;
        }
        return (utc) TLObject.TLdeserialize("SecureRequiredType", vtcVar, inputSerializedData, i, z);
    }
}
