// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class c6c extends TLObject {
    public static c6c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (c6c) TLObject.TLdeserialize("InputSecureFile", i != 859091184 ? i != 1399317950 ? null : new d6c() : new e6c(), inputSerializedData, i, z);
    }
}
