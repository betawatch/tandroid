// default package

import java.util.Map;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class c36 implements cz7 {
    public final /* synthetic */ byte a;

    @Override // j64
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                throw new m64("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                dz7 dz7Var = (dz7) obj2;
                dz7Var.a(s59.f, entry.getKey());
                dz7Var.a(s59.g, entry.getValue());
                return;
            default:
                throw new m64("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
