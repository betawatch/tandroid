// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class qwb extends TLObject {
    public static qwb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (qwb) TLObject.TLdeserialize("ChannelLocation", i != -1078612597 ? i != 547062491 ? null : new rwb() : new swb(), inputSerializedData, i, z);
    }
}
