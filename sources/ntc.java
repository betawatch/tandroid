// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class ntc extends TLObject {
    public static ntc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (ntc) TLObject.TLdeserialize("SecurePasswordKdfAlgo", i != -2042159726 ? i != -1141711456 ? i != 4883767 ? null : new qtc() : new otc() : new ptc(), inputSerializedData, i, z);
    }
}
