// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class hgd extends TLObject {
    public static hgd a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (hgd) TLObject.TLdeserialize("auth.Authorization", i != 782418132 ? i != 872119224 ? i != 1148485274 ? null : new jgd() : new kgd() : new igd(), inputSerializedData, i, z);
    }
}
