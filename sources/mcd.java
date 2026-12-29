// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class mcd extends TLObject {
    public int hash;
    public ArrayList<dvc> timezones = new ArrayList<>();

    public static mcd a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (mcd) TLObject.TLdeserialize("help.TimezonesList", i != -1761146676 ? i != 2071260529 ? null : new ncd() : new ocd(), inputSerializedData, i, z);
    }
}
