// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class utb extends TLObject {
    public static utb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (utb) TLObject.TLdeserialize("EmojiList", i != 1209970170 ? i != 2048790993 ? null : new vtb() : new wtb(), inputSerializedData, i, z);
    }
}
