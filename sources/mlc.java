// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class mlc extends TLObject {
    public static mlc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (mlc) TLObject.TLdeserialize("PaidReactionPrivacy", i != -596837136 ? i != 520887001 ? i != 543872158 ? null : new olc() : new nlc() : new plc(), inputSerializedData, i, z);
    }
}
