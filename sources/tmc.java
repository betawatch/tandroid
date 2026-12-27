// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class tmc extends TLObject {
    /* JADX WARN: Multi-variable type inference failed */
    public static tmc a(InputSerializedData inputSerializedData, int i, boolean z) {
        vmc vmcVar;
        if (i == -1334846497) {
            vmcVar = new vmc();
        } else if (i != -352454890) {
            vmcVar = null;
        } else {
            umc umcVar = new umc();
            umcVar.reactions = new ArrayList<>();
            vmcVar = umcVar;
        }
        return (tmc) TLObject.TLdeserialize("messages.Reactions", vmcVar, inputSerializedData, i, z);
    }
}
