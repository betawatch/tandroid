// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class cad extends TLObject {
    public ArrayList<cqb> effects = new ArrayList<>();
    public ArrayList<TLRPC.Document> documents = new ArrayList<>();

    public static cad a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (cad) TLObject.TLdeserialize("messages.AvailableEffects", i != -1109696146 ? i != -772957605 ? null : new ead() : new dad(), inputSerializedData, i, z);
    }
}
