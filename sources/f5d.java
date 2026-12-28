// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class f5d extends TLObject {
    public ArrayList<qzc> users = new ArrayList<>();

    public static f5d a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (f5d) TLObject.TLdeserialize("aicompose.Tones", i != -1040948989 ? i != 1822232318 ? null : new g5d() : new h5d(), inputSerializedData, i, z);
    }
}
