// default package

import java.util.Map;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class h36 implements iz7 {
    public final /* synthetic */ byte a;

    @Override // m64
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                throw new p64("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                jz7 jz7Var = (jz7) obj2;
                jz7Var.a(y59.f, entry.getKey());
                jz7Var.a(y59.g, entry.getValue());
                return;
            default:
                throw new p64("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
