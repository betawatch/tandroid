// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class f2d extends TLObject {
    public long access_hash;
    public ArrayList<TLRPC.DocumentAttribute> attributes = new ArrayList<>();
    public String mime_type;
    public int size;
    public String url;

    public static f2d TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (f2d) TLObject.TLdeserialize("WebDocument", i != -971322408 ? i != -104284986 ? i != 475467473 ? null : new g2d() : new h2d() : new TLRPC.TL_webDocument_layer81(), inputSerializedData, i, z);
    }
}
