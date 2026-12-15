// default package

import j$.util.function.Consumer$-CC;
import java.util.ArrayList;
import java.util.function.Consumer;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class ng7 implements Consumer {
    public final /* synthetic */ lj7 a;
    public final /* synthetic */ long b;

    public /* synthetic */ ng7(lj7 lj7Var, long j) {
        this.a = lj7Var;
        this.b = j;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void x(Object obj) {
        lj7 lj7Var = this.a;
        lj7Var.getClass();
        bm.f3(new ee7(lj7Var, (ArrayList) obj, this.b, (byte) 2));
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$-CC.$default$andThen(this, consumer);
    }
}
