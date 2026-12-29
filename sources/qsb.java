// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class qsb extends TLObject {
    public long access_hash;
    public long id;
    public String short_name;
    public String title;

    public static qsb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (qsb) TLObject.TLdeserialize("BotApp", i != -1778593322 ? i != 1571189943 ? null : new ssb() : new rsb(), inputSerializedData, i, z);
    }
}
