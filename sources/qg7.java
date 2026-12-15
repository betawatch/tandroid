// default package

import j$.util.function.Consumer$-CC;
import java.util.ArrayList;
import java.util.function.Consumer;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class qg7 implements Consumer {
    public final /* synthetic */ oj7 a;
    public final /* synthetic */ long b;

    public /* synthetic */ qg7(oj7 oj7Var, long j) {
        this.a = oj7Var;
        this.b = j;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void x(Object obj) {
        oj7 oj7Var = this.a;
        oj7Var.getClass();
        bm.f3(new he7(oj7Var, (ArrayList) obj, this.b, (byte) 2));
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$-CC.$default$andThen(this, consumer);
    }
}
