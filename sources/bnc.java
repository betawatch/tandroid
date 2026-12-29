// default package

import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public enum bnc implements TLEnum {
    a(-1534675103),
    b(1124062251),
    c(536913176),
    d(1343122938),
    e(1777096355),
    f(399722706),
    h(1030105979),
    n(-778378131),
    r(961092808),
    s(-1777000467),
    w(-8759525),
    x(749010424),
    y(-1137792208),
    H(110621716);

    private final int constructor;

    bnc(int i) {
        this.constructor = i;
    }

    @Override // org.telegram.tgnet.TLEnum
    public final /* synthetic */ boolean is(TLObject tLObject) {
        return mob.d(this, tLObject);
    }

    @Override // org.telegram.tgnet.TLEnum
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(this.constructor);
    }
}
