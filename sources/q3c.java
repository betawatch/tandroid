// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class q3c extends TLObject {
    public static q3c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (q3c) TLObject.TLdeserialize("InputSecureFile", i != 859091184 ? i != 1399317950 ? null : new r3c() : new s3c(), inputSerializedData, i, z);
    }
}
