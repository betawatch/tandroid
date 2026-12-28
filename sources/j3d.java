// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class j3d extends TLObject {
    public long hash;
    public ArrayList<TLRPC.EmojiStatus> statuses = new ArrayList<>();

    public static j3d a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (j3d) TLObject.TLdeserialize("account.EmojiStatuses", i != -1866176559 ? i != -796072379 ? null : new l3d() : new k3d(), inputSerializedData, i, z);
    }
}
