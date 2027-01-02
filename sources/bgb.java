// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class bgb extends TLObject {
    public long access_hash;
    public long id;
    public String short_name;
    public String title;

    public static bgb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (bgb) TLObject.TLdeserialize("BotApp", i != -1778593322 ? i != 1571189943 ? null : new egb() : new dgb(), inputSerializedData, i, z);
    }
}
