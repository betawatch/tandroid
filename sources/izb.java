// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class izb extends TLObject {
    public static izb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (izb) TLObject.TLdeserialize("EmojiList", i != 1209970170 ? i != 2048790993 ? null : new jzb() : new kzb(), inputSerializedData, i, z);
    }
}
