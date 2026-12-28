// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public enum clc implements TLEnum {
    a(1268654752),
    b(-1161583078);

    private final int constructor;

    clc(int i) {
        this.constructor = i;
    }

    public static clc a(InputSerializedData inputSerializedData, int i, boolean z) {
        clc clcVar = i != -1161583078 ? i != 1268654752 ? null : a : b;
        if (clcVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "ReactionNotificationsFrom", i, z);
        }
        return clcVar;
    }

    @Override // org.telegram.tgnet.TLEnum
    public final /* synthetic */ boolean is(TLObject tLObject) {
        return emb.d(this, tLObject);
    }

    @Override // org.telegram.tgnet.TLEnum
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(this.constructor);
    }
}
