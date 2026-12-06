// default package

import j$.util.function.Consumer$-CC;
import java.util.ArrayList;
import java.util.function.Consumer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class ue7 implements Consumer {
    public final /* synthetic */ qh7 a;
    public final /* synthetic */ long b;

    public /* synthetic */ ue7(qh7 qh7Var, long j) {
        this.a = qh7Var;
        this.b = j;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void x(Object obj) {
        qh7 qh7Var = this.a;
        qh7Var.getClass();
        ul.e3(new lc7(qh7Var, (ArrayList) obj, this.b, (byte) 2));
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$-CC.$default$andThen(this, consumer);
    }
}
