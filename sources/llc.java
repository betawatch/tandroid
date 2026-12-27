// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class llc extends TLObject {
    /* JADX WARN: Multi-variable type inference failed */
    public static llc a(InputSerializedData inputSerializedData, int i, boolean z) {
        nlc nlcVar;
        if (i == -1334846497) {
            nlcVar = new nlc();
        } else if (i != -352454890) {
            nlcVar = null;
        } else {
            mlc mlcVar = new mlc();
            mlcVar.reactions = new ArrayList<>();
            nlcVar = mlcVar;
        }
        return (llc) TLObject.TLdeserialize("messages.Reactions", nlcVar, inputSerializedData, i, z);
    }
}
