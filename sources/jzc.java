// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class jzc extends TLObject {
    public float rate;

    public static jzc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (jzc) TLObject.TLdeserialize("StatsGraph", i != -1901828938 ? i != -1092839390 ? i != 1244130093 ? null : new lzc() : new mzc() : new kzc(), inputSerializedData, i, z);
    }
}
