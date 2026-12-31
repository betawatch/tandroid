// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class jlb extends TLObject {
    public long access_hash;
    public long id;
    public String short_name;
    public String title;

    public static jlb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (jlb) TLObject.TLdeserialize("BotApp", i != -1778593322 ? i != 1571189943 ? null : new mlb() : new llb(), inputSerializedData, i, z);
    }
}
