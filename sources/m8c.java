// default package

import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public enum m8c implements TLEnum {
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

    m8c(int i) {
        this.constructor = i;
    }

    @Override // org.telegram.tgnet.TLEnum
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(this.constructor);
    }
}
