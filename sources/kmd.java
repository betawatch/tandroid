// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class kmd extends TLObject {
    public static kmd a(InputSerializedData inputSerializedData, int i, boolean z) {
        kmd kmdVar;
        if (i != 1155883043) {
            kmdVar = i != 1508266805 ? null : new mmd();
        } else {
            lmd lmdVar = new lmd();
            lmdVar.params = new ArrayList<>();
            kmdVar = lmdVar;
        }
        return (kmd) TLObject.TLdeserialize("messages.EmojiGameInfo", kmdVar, inputSerializedData, i, z);
    }
}
