// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class ied extends TLObject {
    public static ied a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (ied) TLObject.TLdeserialize("account.EmojiStatuses", i != -1866176559 ? i != -796072379 ? null : new ked() : new jed(), inputSerializedData, i, z);
    }
}
