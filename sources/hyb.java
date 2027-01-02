// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class hyb extends TLObject {
    public long access_hash;
    public long channel_id;

    public static hyb a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject mybVar;
        switch (i) {
            case -1343524562:
                mybVar = new myb();
                break;
            case -292807034:
                mybVar = new jyb();
                break;
            case -212145112:
                mybVar = new iyb();
                break;
            case 707290417:
                mybVar = new lyb();
                break;
            case 1536380829:
                mybVar = new kyb();
                break;
            default:
                mybVar = null;
                break;
        }
        return (hyb) TLObject.TLdeserialize("InputChannel", mybVar, inputSerializedData, i, z);
    }
}
