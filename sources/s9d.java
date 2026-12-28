// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class s9d extends TLObject {
    public int hash;
    public ArrayList<ksc> timezones = new ArrayList<>();

    public static s9d a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (s9d) TLObject.TLdeserialize("help.TimezonesList", i != -1761146676 ? i != 2071260529 ? null : new t9d() : new u9d(), inputSerializedData, i, z);
    }
}
