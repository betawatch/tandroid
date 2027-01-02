// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class rlc extends TLObject {
    public static rlc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (rlc) TLObject.TLdeserialize("PasswordKdfAlgo", i != -732254058 ? i != 982592842 ? null : new slc() : new tlc(), inputSerializedData, i, z);
    }
}
