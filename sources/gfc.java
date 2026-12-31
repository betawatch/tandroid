// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class gfc extends TLObject {
    public String attachPath;
    public float downloadProgress;
    public float uploadProgress;

    public static gfc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (gfc) TLObject.TLdeserialize("MessageExtendedMedia", i != -1386050360 ? i != -297296796 ? null : new hfc() : new ifc(), inputSerializedData, i, z);
    }
}
