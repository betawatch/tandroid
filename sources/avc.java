// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class avc extends TLObject {
    public int accent_color;
    public nsb base_theme;
    public int flags;
    public ArrayList<Integer> message_colors = new ArrayList<>();
    public boolean message_colors_animated;
    public int outbox_accent_color;
    public m4d wallpaper;

    public static avc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (avc) TLObject.TLdeserialize("ThemeSettings", i != -1917524116 ? i != -1676371894 ? i != -94849324 ? null : new bvc() : new TLRPC.TL_themeSettings_layer131() : new cvc(), inputSerializedData, i, z);
    }
}
