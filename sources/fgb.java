// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class fgb extends TLObject {
    public String command;
    public String description;
    public boolean ephemeral;

    public static fgb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (fgb) TLObject.TLdeserialize("BotCommand", i != -1739401518 ? i != -1032140601 ? null : new hgb() : new ggb(), inputSerializedData, i, z);
    }
}
