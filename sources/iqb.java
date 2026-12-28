// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class iqb extends TLObject {
    public long access_hash;
    public long id;
    public String short_name;
    public String title;

    public static iqb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (iqb) TLObject.TLdeserialize("BotApp", i != -1778593322 ? i != 1571189943 ? null : new kqb() : new jqb(), inputSerializedData, i, z);
    }
}
