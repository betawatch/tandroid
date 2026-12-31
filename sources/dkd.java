// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class dkd extends TLObject {
    public static dkd a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != 16313608) {
            tLObject = i != 732034510 ? null : new fkd();
        } else {
            ekd ekdVar = new ekd();
            ekdVar.colors = new ArrayList<>();
            tLObject = ekdVar;
        }
        return (dkd) TLObject.TLdeserialize("help.PeerColors", tLObject, inputSerializedData, i, z);
    }
}
