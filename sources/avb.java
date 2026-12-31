// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class avb extends TLObject {
    public static avb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (avb) TLObject.TLdeserialize("DialogPeer", i != -445792507 ? i != 795199716 ? i != 1363483106 ? null : new dvb() : new cvb() : new bvb(), inputSerializedData, i, z);
    }
}
