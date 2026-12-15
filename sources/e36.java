// default package

import java.util.Map;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class e36 implements fz7 {
    public final /* synthetic */ byte a;

    @Override // l64
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                throw new o64("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                gz7 gz7Var = (gz7) obj2;
                gz7Var.a(v59.f, entry.getKey());
                gz7Var.a(v59.g, entry.getValue());
                return;
            default:
                throw new o64("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
