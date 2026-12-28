// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class lqb extends TLObject {
    public String command;
    public String description;
    public boolean ephemeral;

    public static lqb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (lqb) TLObject.TLdeserialize("BotCommand", i != -1739401518 ? i != -1032140601 ? null : new nqb() : new mqb(), inputSerializedData, i, z);
    }
}
