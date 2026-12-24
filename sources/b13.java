// default package

import j$.util.function.BiConsumer$-CC;
import java.util.List;
import java.util.function.BiConsumer;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b13 implements BiConsumer {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sz0 b;

    public /* synthetic */ b13(sz0 sz0Var, byte b) {
        this.a = b;
        this.b = sz0Var;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        sz0 sz0Var = this.b;
        switch (b) {
            case 0:
                ((f13) sz0Var).S1.addAll((List) obj2);
                break;
            default:
                ((pda) sz0Var).b2.addAll((List) obj2);
                break;
        }
    }

    public final /* synthetic */ BiConsumer andThen(BiConsumer biConsumer) {
        byte b = this.a;
        return BiConsumer$-CC.$default$andThen(this, biConsumer);
    }
}
