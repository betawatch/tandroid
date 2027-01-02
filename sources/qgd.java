// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class qgd extends TLObject {
    public lgd next_type;
    public String phone_code_hash;
    public int timeout;
    public rgd type;

    public static qgd a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (qgd) TLObject.TLdeserialize("auth.SentCode", i != -125665601 ? i != 596704836 ? i != 1577067778 ? null : new dhd() : new fhd() : new ehd(), inputSerializedData, i, z);
    }
}
