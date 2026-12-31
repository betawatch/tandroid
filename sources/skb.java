// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class skb extends TLObject {
    public static skb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (skb) TLObject.TLdeserialize("AttachMenuBots", i != -237467044 ? i != 1011024320 ? null : new ukb() : new vkb(), inputSerializedData, i, z);
    }
}
