// default package

import java.util.Map;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class s36 implements m08 {
    public final /* synthetic */ byte a;

    @Override // k64
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                throw new n64("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                n08 n08Var = (n08) obj2;
                n08Var.a(s79.f, entry.getKey());
                n08Var.a(s79.g, entry.getValue());
                return;
            default:
                throw new n64("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
