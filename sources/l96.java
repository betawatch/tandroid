// default package

import java.util.Map;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class l96 implements t68 {
    public final /* synthetic */ byte a;

    @Override // ha4
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                throw new ma4("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                u68 u68Var = (u68) obj2;
                u68Var.a(fe9.f, entry.getKey());
                u68Var.a(fe9.g, entry.getValue());
                return;
            default:
                throw new ma4("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
