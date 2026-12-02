// default package

import j$.util.function.BiConsumer$-CC;
import java.util.List;
import java.util.function.BiConsumer;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k03 implements BiConsumer {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lz0 b;

    public /* synthetic */ k03(lz0 lz0Var, byte b) {
        this.a = b;
        this.b = lz0Var;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        lz0 lz0Var = this.b;
        switch (b) {
            case 0:
                ((o03) lz0Var).S1.addAll((List) obj2);
                break;
            default:
                ((e8a) lz0Var).b2.addAll((List) obj2);
                break;
        }
    }

    public final /* synthetic */ BiConsumer andThen(BiConsumer biConsumer) {
        byte b = this.a;
        return BiConsumer$-CC.$default$andThen(this, biConsumer);
    }
}
