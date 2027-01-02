// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class khb extends TLObject {
    public static khb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (khb) TLObject.TLdeserialize("BotMenuButton", i != -944407322 ? i != 1113113093 ? i != 1966318984 ? null : new mhb((byte) 1) : new mhb((byte) 0) : new lhb(), inputSerializedData, i, z);
    }
}
