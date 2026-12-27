// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLParseException;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public enum j7c implements TLEnum {
    a(1268654752),
    b(-1161583078);

    private final int constructor;

    j7c(int i) {
        this.constructor = i;
    }

    public static j7c a(InputSerializedData inputSerializedData, int i, boolean z) {
        j7c j7cVar = i != -1161583078 ? i != 1268654752 ? null : a : b;
        if (j7cVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "ReactionNotificationsFrom", i, z);
        }
        return j7cVar;
    }

    @Override // org.telegram.tgnet.TLEnum
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(this.constructor);
    }
}
