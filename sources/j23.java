// default package

import j$.util.function.BiConsumer$-CC;
import java.util.List;
import java.util.function.BiConsumer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j23 implements BiConsumer {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k01 b;

    public /* synthetic */ j23(k01 k01Var, byte b) {
        this.a = b;
        this.b = k01Var;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        k01 k01Var = this.b;
        switch (b) {
            case 0:
                ((n23) k01Var).V1.addAll((List) obj2);
                break;
            default:
                ((nja) k01Var).e2.addAll((List) obj2);
                break;
        }
    }

    public final /* synthetic */ BiConsumer andThen(BiConsumer biConsumer) {
        byte b = this.a;
        return BiConsumer$-CC.$default$andThen(this, biConsumer);
    }
}
