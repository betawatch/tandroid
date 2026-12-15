// default package

import j$.util.function.Consumer$-CC;
import java.util.ArrayList;
import java.util.function.Consumer;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class kg7 implements Consumer {
    public final /* synthetic */ ij7 a;
    public final /* synthetic */ long b;

    public /* synthetic */ kg7(ij7 ij7Var, long j) {
        this.a = ij7Var;
        this.b = j;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void x(Object obj) {
        ij7 ij7Var = this.a;
        ij7Var.getClass();
        bm.f3(new be7(ij7Var, (ArrayList) obj, this.b, (byte) 2));
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$-CC.$default$andThen(this, consumer);
    }
}
