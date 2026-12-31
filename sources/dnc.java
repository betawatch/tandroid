// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class dnc extends TLObject {
    public int accent_color;
    public long background_emoji_id;
    public long collectible_id;
    public int color;
    public ArrayList<Integer> colors = null;
    public int dark_accent_color;
    public ArrayList<Integer> dark_colors;
    public int flags;
    public long gift_emoji_id;

    public static dnc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (dnc) TLObject.TLdeserialize("PeerColor", i != -1253352753 ? i != -1192589655 ? i != -1178573926 ? null : new gnc() : new enc() : new fnc(), inputSerializedData, i, z);
    }
}
