// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class qbd extends TLObject {
    /* JADX WARN: Multi-variable type inference failed */
    public static qbd a(InputSerializedData inputSerializedData, int i, boolean z) {
        rbd rbdVar;
        if (i == 410107472) {
            rbd rbdVar2 = new rbd();
            rbdVar2.users = new ArrayList<>();
            rbdVar = rbdVar2;
        } else if (i != 572915951) {
            rbdVar = null;
        } else {
            sbd sbdVar = new sbd();
            sbdVar.users = new ArrayList<>();
            rbdVar = sbdVar;
        }
        return (qbd) TLObject.TLdeserialize("messages.ExportedChatInvite", rbdVar, inputSerializedData, i, z);
    }
}
