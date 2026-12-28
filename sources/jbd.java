// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class jbd extends TLObject {
    public static jbd a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != 1155883043) {
            tLObject = i != 1508266805 ? null : new lbd();
        } else {
            kbd kbdVar = new kbd();
            kbdVar.params = new ArrayList<>();
            tLObject = kbdVar;
        }
        return (jbd) TLObject.TLdeserialize("messages.EmojiGameInfo", tLObject, inputSerializedData, i, z);
    }
}
