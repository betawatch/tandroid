// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class dwb extends TLObject {
    public double _long;
    public long access_hash;
    public int accuracy_radius;
    public double lat;

    public static dwb a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject fwbVar;
        switch (i) {
            case -1297942941:
                fwbVar = new fwb();
                break;
            case 43446532:
                fwbVar = new hwb((byte) 0);
                break;
            case 286776671:
                fwbVar = new gwb();
                break;
            case 541710092:
                fwbVar = new hwb((byte) 1);
                break;
            default:
                fwbVar = null;
                break;
        }
        return (dwb) TLObject.TLdeserialize("GeoPoint", fwbVar, inputSerializedData, i, z);
    }
}
