// default package

import java.util.Map;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class tx5 implements us7 {
    public final /* synthetic */ byte a;

    @Override // u34
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                throw new x34("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                vs7 vs7Var = (vs7) obj2;
                vs7Var.a(wy8.f, entry.getKey());
                vs7Var.a(wy8.g, entry.getValue());
                return;
            default:
                throw new x34("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
