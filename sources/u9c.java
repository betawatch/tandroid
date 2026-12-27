// default package

import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public enum u9c implements TLEnum {
    a(-39945236),
    b(1814361053),
    c(344356834),
    d(-1419371685),
    e(371037736),
    f(104314861),
    h(-68239120),
    n(-1472172887),
    r(-1122524854),
    s(511092620);

    private final int constructor;

    u9c(int i) {
        this.constructor = i;
    }

    @Override // org.telegram.tgnet.TLEnum
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(this.constructor);
    }
}
