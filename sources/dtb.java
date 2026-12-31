// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class dtb extends TLObject {
    /* JADX WARN: Multi-variable type inference failed */
    public static dtb a(InputSerializedData inputSerializedData, int i, boolean z) {
        etb etbVar;
        if (i == -1008731132) {
            etbVar = new etb();
        } else if (i != 878246344) {
            etbVar = null;
        } else {
            ftb ftbVar = new ftb();
            ftbVar.theme_settings = new ArrayList<>();
            etbVar = ftbVar;
        }
        return (dtb) TLObject.TLdeserialize("ChatTheme", etbVar, inputSerializedData, i, z);
    }
}
