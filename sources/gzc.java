// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class gzc extends TLObject {
    public float rate;

    public static gzc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (gzc) TLObject.TLdeserialize("StatsGraph", i != -1901828938 ? i != -1092839390 ? i != 1244130093 ? null : new izc() : new jzc() : new hzc(), inputSerializedData, i, z);
    }
}
