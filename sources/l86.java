// default package

import java.util.Map;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class l86 implements j58 {
    public final /* synthetic */ byte a;

    @Override // g94
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                throw new l94("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                k58 k58Var = (k58) obj2;
                k58Var.a(qc9.f, entry.getKey());
                k58Var.a(qc9.g, entry.getValue());
                return;
            default:
                throw new l94("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
