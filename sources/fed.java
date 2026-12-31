// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class fed extends TLObject {
    public long hash;
    public ArrayList<rwb> statuses = new ArrayList<>();

    public static fed a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (fed) TLObject.TLdeserialize("account.EmojiStatuses", i != -1866176559 ? i != -796072379 ? null : new hed() : new ged(), inputSerializedData, i, z);
    }
}
