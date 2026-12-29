// default package

import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public enum foc implements TLEnum {
    a(-1376497949),
    /* JADX INFO: Fake field, exist only in values array */
    EF1(-1685456582),
    /* JADX INFO: Fake field, exist only in values array */
    EF2(-170010905),
    b(-606798099),
    c(177124030),
    /* JADX INFO: Fake field, exist only in values array */
    EF8(-1041980751),
    d(-1631091139),
    e(777640226),
    f(1490799288),
    h(505595789);

    private final int constructor;

    foc(int i) {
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
