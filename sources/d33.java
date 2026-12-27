// default package

import j$.util.function.BiConsumer$-CC;
import java.util.List;
import java.util.function.BiConsumer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d33 implements BiConsumer {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e11 b;

    public /* synthetic */ d33(e11 e11Var, byte b) {
        this.a = b;
        this.b = e11Var;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        e11 e11Var = this.b;
        switch (b) {
            case 0:
                ((h33) e11Var).V1.addAll((List) obj2);
                break;
            default:
                ((yka) e11Var).e2.addAll((List) obj2);
                break;
        }
    }

    public final /* synthetic */ BiConsumer andThen(BiConsumer biConsumer) {
        byte b = this.a;
        return BiConsumer$-CC.$default$andThen(this, biConsumer);
    }
}
