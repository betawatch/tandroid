// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class ljd extends TLObject {
    public static ljd a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (ljd) TLObject.TLdeserialize("help.AppConfig", i != -585598930 ? i != 2094949405 ? null : new njd() : new mjd(), inputSerializedData, i, z);
    }
}
