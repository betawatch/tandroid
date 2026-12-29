// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class hbd extends TLObject {
    /* JADX WARN: Multi-variable type inference failed */
    public static hbd a(InputSerializedData inputSerializedData, int i, boolean z) {
        jbd jbdVar;
        if (i == -1000708810) {
            jbdVar = new jbd();
        } else if (i != -860107216) {
            jbdVar = null;
        } else {
            ibd ibdVar = new ibd();
            ibdVar.entities = new ArrayList<>();
            jbdVar = ibdVar;
        }
        return (hbd) TLObject.TLdeserialize("help.AppUpdate", jbdVar, inputSerializedData, i, z);
    }
}
