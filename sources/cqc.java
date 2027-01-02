// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public enum cqc implements TLEnum {
    a(1268654752),
    b(-1161583078);

    public final int constructor;

    cqc(int i) {
        this.constructor = i;
    }

    public static cqc a(InputSerializedData inputSerializedData, int i, boolean z) {
        cqc cqcVar = i != -1161583078 ? i != 1268654752 ? null : a : b;
        if (cqcVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "ReactionNotificationsFrom", i, z);
        }
        return cqcVar;
    }

    @Override // org.telegram.tgnet.TLEnum
    public final /* synthetic */ boolean is(TLObject tLObject) {
        return dja.b(this, tLObject);
    }

    @Override // org.telegram.tgnet.TLEnum
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(this.constructor);
    }
}
