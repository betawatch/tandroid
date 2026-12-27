// default package

import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public enum p4c implements TLEnum {
    a(941870144),
    b(-786326563),
    c(-698740276),
    d(-1107622874),
    e(-1529000952),
    f(-1111124044),
    h(-88417185),
    n(55761658),
    r(-610373422),
    s(1461304012),
    w(1304334886),
    x(-512548031),
    y(1335282456),
    H(-1360618136);

    private final int constructor;

    p4c(int i) {
        this.constructor = i;
    }

    @Override // org.telegram.tgnet.TLEnum
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(this.constructor);
    }
}
