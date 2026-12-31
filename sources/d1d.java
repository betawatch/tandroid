// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class d1d extends TLObject {
    public int accent_color;
    public dlb base_theme;
    public int flags;
    public ArrayList<Integer> message_colors = new ArrayList<>();
    public boolean message_colors_animated;
    public int outbox_accent_color;
    public ibd wallpaper;

    public static d1d TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (d1d) TLObject.TLdeserialize("ThemeSettings", i != -1917524116 ? i != -1676371894 ? i != -94849324 ? null : new e1d() : new TLRPC.TL_themeSettings_layer131() : new f1d(), inputSerializedData, i, z);
    }
}
