// default package

import java.util.Map;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class p36 implements s08 {
    public final /* synthetic */ byte a;

    @Override // s64
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                throw new x64("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                t08 t08Var = (t08) obj2;
                t08Var.a(a79.f, entry.getKey());
                t08Var.a(a79.g, entry.getValue());
                return;
            default:
                throw new x64("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
