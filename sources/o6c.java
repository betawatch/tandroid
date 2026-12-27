// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class o6c extends TLObject {
    public static o6c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (o6c) TLObject.TLdeserialize("SecurePasswordKdfAlgo", i != -2042159726 ? i != -1141711456 ? i != 4883767 ? null : new r6c() : new p6c() : new q6c(), inputSerializedData, i, z);
    }
}
