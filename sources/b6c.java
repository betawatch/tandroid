// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLParseException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public enum b6c implements TLEnum {
    a(1268654752),
    b(-1161583078);

    private final int constructor;

    b6c(int i) {
        this.constructor = i;
    }

    public static b6c a(InputSerializedData inputSerializedData, int i, boolean z) {
        b6c b6cVar = i != -1161583078 ? i != 1268654752 ? null : a : b;
        if (b6cVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "ReactionNotificationsFrom", i, z);
        }
        return b6cVar;
    }

    @Override // org.telegram.tgnet.TLEnum
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(this.constructor);
    }
}
