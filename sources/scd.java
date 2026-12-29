// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class scd extends TLObject {
    public static scd a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (scd) TLObject.TLdeserialize("messages.AllStickers", i != -843329861 ? i != -395967805 ? null : new ucd() : new tcd(), inputSerializedData, i, z);
    }
}
