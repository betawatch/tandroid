// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class mnc extends TLObject {
    public static mnc a(InputSerializedData inputSerializedData, int i, boolean z) {
        mnc mncVar;
        if (i != -2097560905) {
            mncVar = i != 1024677616 ? null : new onc();
        } else {
            nnc nncVar = new nnc();
            nncVar.messages = new ArrayList<>();
            mncVar = nncVar;
        }
        return (mnc) TLObject.TLdeserialize("payments.StarGiftOnchainSalePayload", mncVar, inputSerializedData, i, z);
    }
}
