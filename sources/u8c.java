// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class u8c extends TLObject {
    public static u8c a(InputSerializedData inputSerializedData, int i, boolean z) {
        u8c u8cVar;
        switch (i) {
            case -1715350371:
                u8cVar = new z8c();
                break;
            case -1222740358:
                u8cVar = new a9c();
                break;
            case -952869270:
                u8cVar = new w8c();
                break;
            case -146520221:
                v8c v8cVar = new v8c();
                v8cVar.value = new ArrayList<>();
                u8cVar = v8cVar;
                break;
            case 736157604:
                u8cVar = new y8c();
                break;
            case 1064139624:
                u8cVar = new x8c();
                break;
            default:
                u8cVar = null;
                break;
        }
        return (u8c) TLObject.TLdeserialize("JSONValue", u8cVar, inputSerializedData, i, z);
    }
}
