// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class j9d extends TLObject {
    public static j9d TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (j9d) TLObject.TLdeserialize("help.PromoData", i != -1942390465 ? i != -1728664459 ? i != 145021050 ? null : new k9d() : new l9d() : new TLRPC.TL_help_promoData_layer202(), inputSerializedData, i, z);
    }
}
