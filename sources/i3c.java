// default package

import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public enum i3c implements TLEnum {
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

    i3c(int i) {
        this.constructor = i;
    }

    @Override // org.telegram.tgnet.TLEnum
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(this.constructor);
    }
}
