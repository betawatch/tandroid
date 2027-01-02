// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class m4c extends TLObject {
    public static m4c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (m4c) TLObject.TLdeserialize("InputSecureFile", i != 859091184 ? i != 1399317950 ? null : new n4c() : new o4c(), inputSerializedData, i, z);
    }
}
