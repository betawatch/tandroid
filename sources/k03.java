// default package

import j$.util.function.BiConsumer$-CC;
import java.util.List;
import java.util.function.BiConsumer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k03 implements BiConsumer {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mz0 b;

    public /* synthetic */ k03(mz0 mz0Var, byte b) {
        this.a = b;
        this.b = mz0Var;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        mz0 mz0Var = this.b;
        switch (b) {
            case 0:
                ((o03) mz0Var).S1.addAll((List) obj2);
                break;
            default:
                ((l9a) mz0Var).b2.addAll((List) obj2);
                break;
        }
    }

    public final /* synthetic */ BiConsumer andThen(BiConsumer biConsumer) {
        byte b = this.a;
        return BiConsumer$-CC.$default$andThen(this, biConsumer);
    }
}
