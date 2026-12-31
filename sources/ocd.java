// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class ocd extends TLObject {
    public long access_hash;
    public ArrayList<jvb> attributes = new ArrayList<>();
    public String mime_type;
    public int size;
    public String url;

    public static ocd a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (ocd) TLObject.TLdeserialize("WebDocument", i != -971322408 ? i != -104284986 ? i != 475467473 ? null : new pcd() : new qcd() : new rcd(), inputSerializedData, i, z);
    }
}
