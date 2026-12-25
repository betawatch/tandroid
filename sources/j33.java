// default package

import j$.util.function.BiConsumer$-CC;
import java.util.List;
import java.util.function.BiConsumer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class j33 implements BiConsumer {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j11 b;

    public /* synthetic */ j33(j11 j11Var, byte b) {
        this.a = b;
        this.b = j11Var;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        j11 j11Var = this.b;
        switch (b) {
            case 0:
                ((n33) j11Var).V1.addAll((List) obj2);
                break;
            default:
                ((fka) j11Var).e2.addAll((List) obj2);
                break;
        }
    }

    public final /* synthetic */ BiConsumer andThen(BiConsumer biConsumer) {
        byte b = this.a;
        return BiConsumer$-CC.$default$andThen(this, biConsumer);
    }
}
