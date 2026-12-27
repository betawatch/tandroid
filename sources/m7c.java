// default package

import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public enum m7c implements TLEnum {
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

    m7c(int i) {
        this.constructor = i;
    }

    @Override // org.telegram.tgnet.TLEnum
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(this.constructor);
    }
}
