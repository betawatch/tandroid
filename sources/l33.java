// default package

import j$.util.function.BiConsumer$-CC;
import java.util.List;
import java.util.function.BiConsumer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l33 implements BiConsumer {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k11 b;

    public /* synthetic */ l33(k11 k11Var, byte b) {
        this.a = b;
        this.b = k11Var;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        k11 k11Var = this.b;
        switch (b) {
            case 0:
                ((p33) k11Var).V1.addAll((List) obj2);
                break;
            default:
                ((gla) k11Var).e2.addAll((List) obj2);
                break;
        }
    }

    public final /* synthetic */ BiConsumer andThen(BiConsumer biConsumer) {
        byte b = this.a;
        return BiConsumer$-CC.$default$andThen(this, biConsumer);
    }
}
