// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class orb extends TLObject {
    public long bot_id;
    public TLRPC.TL_textWithEntities description;
    public long icon;

    public static orb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (orb) TLObject.TLdeserialize("BotVerification", i != -147976487 ? i != -113453988 ? null : new TL_bots.botVerification_layer229() : new prb(), inputSerializedData, i, z);
    }
}
