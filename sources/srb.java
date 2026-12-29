// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class srb extends TLObject {
    public long emoji_id;
    public String title;

    public static srb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (srb) TLObject.TLdeserialize("AiComposeTone", i != -1683135468 ? i != -805945687 ? null : new urb() : new vrb(), inputSerializedData, i, z);
    }
}
