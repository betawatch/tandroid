// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class j0c extends TLObject {
    public long access_hash;
    public long id;
    public String slug;

    public static j0c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (j0c) TLObject.TLdeserialize("InputGroupCall", i != -1945083841 ? i != -659913713 ? i != -33127873 ? null : new m0c() : new k0c() : new l0c(), inputSerializedData, i, z);
    }
}
