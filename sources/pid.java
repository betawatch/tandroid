// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class pid extends TLObject {
    public static pid a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -2097560905) {
            tLObject = i != 1024677616 ? null : new rid();
        } else {
            qid qidVar = new qid();
            qidVar.messages = new ArrayList<>();
            tLObject = qidVar;
        }
        return (pid) TLObject.TLdeserialize("payments.StarGiftOnchainSalePayload", tLObject, inputSerializedData, i, z);
    }
}
