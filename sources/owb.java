// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class owb extends TLObject {
    public static owb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (owb) TLObject.TLdeserialize("EmojiList", i != 1209970170 ? i != 2048790993 ? null : new pwb() : new qwb(), inputSerializedData, i, z);
    }
}
