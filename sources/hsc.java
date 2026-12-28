// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class hsc extends TLObject {
    public int accent_color;
    public fqb base_theme;
    public int flags;
    public ArrayList<Integer> message_colors = new ArrayList<>();
    public boolean message_colors_animated;
    public int outbox_accent_color;
    public s1d wallpaper;

    public static hsc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (hsc) TLObject.TLdeserialize("ThemeSettings", i != -1917524116 ? i != -1676371894 ? i != -94849324 ? null : new isc() : new TLRPC.TL_themeSettings_layer131() : new jsc(), inputSerializedData, i, z);
    }
}
