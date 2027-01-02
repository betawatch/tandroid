// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class afb extends TLObject {
    public long emoji_id;
    public String title;

    public static afb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (afb) TLObject.TLdeserialize("AiComposeTone", i != -1683135468 ? i != -805945687 ? null : new cfb() : new dfb(), inputSerializedData, i, z);
    }
}
