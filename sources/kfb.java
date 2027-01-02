// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class kfb extends TLObject {
    public static kfb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (kfb) TLObject.TLdeserialize("AttachMenuBots", i != -237467044 ? i != 1011024320 ? null : new mfb() : new nfb(), inputSerializedData, i, z);
    }
}
