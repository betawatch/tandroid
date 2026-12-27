// default package

import j$.util.function.BiConsumer$-CC;
import java.util.List;
import java.util.function.BiConsumer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c33 implements BiConsumer {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e11 b;

    public /* synthetic */ c33(e11 e11Var, byte b) {
        this.a = b;
        this.b = e11Var;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        e11 e11Var = this.b;
        switch (b) {
            case 0:
                ((g33) e11Var).V1.addAll((List) obj2);
                break;
            default:
                ((yja) e11Var).e2.addAll((List) obj2);
                break;
        }
    }

    public final /* synthetic */ BiConsumer andThen(BiConsumer biConsumer) {
        byte b = this.a;
        return BiConsumer$-CC.$default$andThen(this, biConsumer);
    }
}
