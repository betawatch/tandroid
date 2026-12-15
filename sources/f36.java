// default package

import java.util.Map;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class f36 implements gz7 {
    public final /* synthetic */ byte a;

    @Override // m64
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                throw new p64("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                hz7 hz7Var = (hz7) obj2;
                hz7Var.a(w59.f, entry.getKey());
                hz7Var.a(w59.g, entry.getValue());
                return;
            default:
                throw new p64("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
