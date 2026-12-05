// default package

import j$.util.function.Consumer$-CC;
import java.util.ArrayList;
import java.util.function.Consumer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class pe7 implements Consumer {
    public final /* synthetic */ kh7 a;
    public final /* synthetic */ long b;

    public /* synthetic */ pe7(kh7 kh7Var, long j) {
        this.a = kh7Var;
        this.b = j;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void x(Object obj) {
        kh7 kh7Var = this.a;
        kh7Var.getClass();
        pl.e3(new dc7(kh7Var, (ArrayList) obj, this.b, (byte) 2));
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$-CC.$default$andThen(this, consumer);
    }
}
