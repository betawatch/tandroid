// default package

import java.util.Map;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class uz5 implements gv7 {
    public final /* synthetic */ byte a;

    @Override // u44
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                throw new x44("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                hv7 hv7Var = (hv7) obj2;
                hv7Var.a(i19.f, entry.getKey());
                hv7Var.a(i19.g, entry.getValue());
                return;
            default:
                throw new x44("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
