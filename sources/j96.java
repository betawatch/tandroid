// default package

import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class j96 implements f68 {
    public final /* synthetic */ byte a;

    @Override // ga4
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                throw new la4("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                g68 g68Var = (g68) obj2;
                g68Var.a(fd9.f, entry.getKey());
                g68Var.a(fd9.g, entry.getValue());
                return;
            default:
                throw new la4("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
