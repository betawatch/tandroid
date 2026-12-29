// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class tsb extends TLObject {
    public String command;
    public String description;
    public boolean ephemeral;

    public static tsb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (tsb) TLObject.TLdeserialize("BotCommand", i != -1739401518 ? i != -1032140601 ? null : new vsb() : new usb(), inputSerializedData, i, z);
    }
}
