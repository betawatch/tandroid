// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class igd extends TLObject {
    public long hash;

    public static igd a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (igd) TLObject.TLdeserialize("messages.SavedReactionTags", i != -2003084817 ? i != 844731658 ? null : new jgd() : new kgd(), inputSerializedData, i, z);
    }
}
