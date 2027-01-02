// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class phb extends TLObject {
    public long bot_id;
    public h1d description;
    public long icon;

    public static phb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (phb) TLObject.TLdeserialize("BotVerification", i != -147976487 ? i != -113453988 ? null : new rhb() : new qhb(), inputSerializedData, i, z);
    }
}
