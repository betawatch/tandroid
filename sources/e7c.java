// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class e7c extends TLObject {
    public static e7c a(InputSerializedData inputSerializedData, int i, boolean z) {
        e7c e7cVar;
        switch (i) {
            case -1715350371:
                e7cVar = new j7c();
                break;
            case -1222740358:
                e7cVar = new k7c();
                break;
            case -952869270:
                e7cVar = new g7c();
                break;
            case -146520221:
                f7c f7cVar = new f7c();
                f7cVar.value = new ArrayList<>();
                e7cVar = f7cVar;
                break;
            case 736157604:
                e7cVar = new i7c();
                break;
            case 1064139624:
                e7cVar = new h7c();
                break;
            default:
                e7cVar = null;
                break;
        }
        return (e7c) TLObject.TLdeserialize("JSONValue", e7cVar, inputSerializedData, i, z);
    }
}
