// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class uoc extends TLObject {
    public static uoc a(InputSerializedData inputSerializedData, int i, boolean z) {
        uoc uocVar;
        if (i != -2097560905) {
            uocVar = i != 1024677616 ? null : new woc();
        } else {
            voc vocVar = new voc();
            vocVar.messages = new ArrayList<>();
            uocVar = vocVar;
        }
        return (uoc) TLObject.TLdeserialize("payments.StarGiftOnchainSalePayload", uocVar, inputSerializedData, i, z);
    }
}
