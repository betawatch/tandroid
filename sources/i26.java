// default package

import java.util.Map;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class i26 implements sy7 {
    public final /* synthetic */ byte a;

    @Override // x54
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                throw new a64("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                ty7 ty7Var = (ty7) obj2;
                ty7Var.a(b59.f, entry.getKey());
                ty7Var.a(b59.g, entry.getValue());
                return;
            default:
                throw new a64("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
