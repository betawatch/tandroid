// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class bdd extends TLObject {
    /* JADX WARN: Multi-variable type inference failed */
    public static bdd a(InputSerializedData inputSerializedData, int i, boolean z) {
        ddd dddVar;
        if (i == -1334846497) {
            dddVar = new ddd();
        } else if (i != -352454890) {
            dddVar = null;
        } else {
            cdd cddVar = new cdd();
            cddVar.reactions = new ArrayList<>();
            dddVar = cddVar;
        }
        return (bdd) TLObject.TLdeserialize("messages.Reactions", dddVar, inputSerializedData, i, z);
    }
}
