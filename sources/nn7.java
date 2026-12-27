// default package

import j$.util.function.Consumer$-CC;
import java.util.ArrayList;
import java.util.function.Consumer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class nn7 implements Consumer {
    public final /* synthetic */ kq7 a;
    public final /* synthetic */ long b;

    public /* synthetic */ nn7(kq7 kq7Var, long j) {
        this.a = kq7Var;
        this.b = j;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void x(Object obj) {
        kq7 kq7Var = this.a;
        kq7Var.getClass();
        an.h3(new xk7(kq7Var, (ArrayList) obj, this.b, (byte) 3));
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$-CC.$default$andThen(this, consumer);
    }
}
