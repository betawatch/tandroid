// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class cld extends TLObject {
    public static cld a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (cld) TLObject.TLdeserialize("messages.AllStickers", i != -843329861 ? i != -395967805 ? null : new eld() : new dld(), inputSerializedData, i, z);
    }
}
