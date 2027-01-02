// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class qzb extends TLObject {
    public long id;
    public String name;
    public int parts;

    public static qzb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (qzb) TLObject.TLdeserialize("InputFile", i != -181407105 ? i != -95482955 ? i != 1658620744 ? null : new b0c() : new a0c() : new zzb(), inputSerializedData, i, z);
    }
}
