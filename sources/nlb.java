// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class nlb extends TLObject {
    public String command;
    public String description;
    public boolean ephemeral;

    public static nlb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (nlb) TLObject.TLdeserialize("BotCommand", i != -1739401518 ? i != -1032140601 ? null : new plb() : new olb(), inputSerializedData, i, z);
    }
}
