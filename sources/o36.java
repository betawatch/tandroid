// default package

import java.util.Map;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class o36 implements mz7 {
    public final /* synthetic */ byte a;

    @Override // r64
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                throw new w64("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                nz7 nz7Var = (nz7) obj2;
                nz7Var.a(i59.f, entry.getKey());
                nz7Var.a(i59.g, entry.getValue());
                return;
            default:
                throw new w64("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
