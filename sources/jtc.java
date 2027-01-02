// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class jtc extends TLObject {
    public static jtc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (jtc) TLObject.TLdeserialize("SecureFile", i != -534283678 ? i != 1679398724 ? i != 2097791614 ? null : new ktc() : new ltc() : new mtc(), inputSerializedData, i, z);
    }
}
