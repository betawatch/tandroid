// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class g0c extends TLObject {
    public double _long;
    public double lat;

    public static g0c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (g0c) TLObject.TLdeserialize("InputGeoPoint", i != -457104426 ? i != 1210199983 ? null : new h0c() : new i0c(), inputSerializedData, i, z);
    }
}
