// default package

import j$.util.function.BiConsumer$-CC;
import java.util.List;
import java.util.function.BiConsumer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class p03 implements BiConsumer {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rz0 b;

    public /* synthetic */ p03(rz0 rz0Var, byte b) {
        this.a = b;
        this.b = rz0Var;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        rz0 rz0Var = this.b;
        switch (b) {
            case 0:
                ((t03) rz0Var).S1.addAll((List) obj2);
                break;
            default:
                ((w9a) rz0Var).b2.addAll((List) obj2);
                break;
        }
    }

    public final /* synthetic */ BiConsumer andThen(BiConsumer biConsumer) {
        byte b = this.a;
        return BiConsumer$-CC.$default$andThen(this, biConsumer);
    }
}
