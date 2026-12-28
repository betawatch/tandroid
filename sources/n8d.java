// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class n8d extends TLObject {
    /* JADX WARN: Multi-variable type inference failed */
    public static n8d a(InputSerializedData inputSerializedData, int i, boolean z) {
        p8d p8dVar;
        if (i == -1000708810) {
            p8dVar = new p8d();
        } else if (i != -860107216) {
            p8dVar = null;
        } else {
            o8d o8dVar = new o8d();
            o8dVar.entities = new ArrayList<>();
            p8dVar = o8dVar;
        }
        return (n8d) TLObject.TLdeserialize("help.AppUpdate", p8dVar, inputSerializedData, i, z);
    }
}
