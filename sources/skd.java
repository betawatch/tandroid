// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class skd extends TLObject {
    public int hash;
    public ArrayList<l1d> timezones = new ArrayList<>();

    public static skd a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (skd) TLObject.TLdeserialize("help.TimezonesList", i != -1761146676 ? i != 2071260529 ? null : new tkd() : new ukd(), inputSerializedData, i, z);
    }
}
