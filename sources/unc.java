// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public enum unc implements TLEnum {
    a(1268654752),
    b(-1161583078);

    private final int constructor;

    unc(int i) {
        this.constructor = i;
    }

    public static unc a(InputSerializedData inputSerializedData, int i, boolean z) {
        unc uncVar = i != -1161583078 ? i != 1268654752 ? null : a : b;
        if (uncVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "ReactionNotificationsFrom", i, z);
        }
        return uncVar;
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
