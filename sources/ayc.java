// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class ayc extends TLObject {
    public long amount;
    public int nanos;

    public static ayc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (ayc) TLObject.TLdeserialize("StarsAmount", i != -1145654109 ? i != 1957618656 ? null : new cyc() : new byc(), inputSerializedData, i, z);
    }
}
