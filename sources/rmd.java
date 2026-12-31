// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class rmd extends TLObject {
    /* JADX WARN: Multi-variable type inference failed */
    public static rmd a(InputSerializedData inputSerializedData, int i, boolean z) {
        smd smdVar;
        if (i == 410107472) {
            smd smdVar2 = new smd();
            smdVar2.users = new ArrayList<>();
            smdVar = smdVar2;
        } else if (i != 572915951) {
            smdVar = null;
        } else {
            tmd tmdVar = new tmd();
            tmdVar.users = new ArrayList<>();
            smdVar = tmdVar;
        }
        return (rmd) TLObject.TLdeserialize("messages.ExportedChatInvite", smdVar, inputSerializedData, i, z);
    }
}
