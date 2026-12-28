// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class jrb extends TLObject {
    public static jrb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (jrb) TLObject.TLdeserialize("BotMenuButton", i != -944407322 ? i != 1113113093 ? i != 1966318984 ? null : new lrb((byte) 1) : new lrb((byte) 0) : new krb(), inputSerializedData, i, z);
    }
}
