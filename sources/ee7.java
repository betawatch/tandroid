// default package

import j$.util.function.Consumer$-CC;
import java.util.ArrayList;
import java.util.function.Consumer;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class ee7 implements Consumer {
    public final /* synthetic */ ah7 a;
    public final /* synthetic */ long b;

    public /* synthetic */ ee7(ah7 ah7Var, long j) {
        this.a = ah7Var;
        this.b = j;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void x(Object obj) {
        ah7 ah7Var = this.a;
        ah7Var.getClass();
        pl.e3(new sb7(ah7Var, (ArrayList) obj, this.b, (byte) 2));
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$-CC.$default$andThen(this, consumer);
    }
}
