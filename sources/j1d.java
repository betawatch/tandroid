// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class j1d extends TLObject {
    public int accent_color;
    public vfb base_theme;
    public int flags;
    public ArrayList<Integer> message_colors = new ArrayList<>();
    public boolean message_colors_animated;
    public int outbox_accent_color;
    public mbd wallpaper;

    public static j1d TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (j1d) TLObject.TLdeserialize("ThemeSettings", i != -1917524116 ? i != -1676371894 ? i != -94849324 ? null : new k1d() : new TLRPC.TL_themeSettings_layer131() : new l1d(), inputSerializedData, i, z);
    }
}
