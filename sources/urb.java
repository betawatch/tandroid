// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class urb extends TLObject {
    public static urb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (urb) TLObject.TLdeserialize("DialogPeer", i != -445792507 ? i != 795199716 ? i != 1363483106 ? null : new xrb() : new wrb() : new vrb(), inputSerializedData, i, z);
    }
}
