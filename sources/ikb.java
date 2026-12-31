// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class ikb extends TLObject {
    public long emoji_id;
    public String title;

    public static ikb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (ikb) TLObject.TLdeserialize("AiComposeTone", i != -1683135468 ? i != -805945687 ? null : new kkb() : new lkb(), inputSerializedData, i, z);
    }
}
