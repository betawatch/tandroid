// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class csb extends TLObject {
    public static csb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (csb) TLObject.TLdeserialize("AttachMenuBots", i != -237467044 ? i != 1011024320 ? null : new esb() : new fsb(), inputSerializedData, i, z);
    }
}
