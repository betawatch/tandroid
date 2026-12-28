// default package

import j$.util.function.Consumer$-CC;
import java.util.ArrayList;
import java.util.function.Consumer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class cg7 implements Consumer {
    public final /* synthetic */ gj7 a;
    public final /* synthetic */ long b;

    public /* synthetic */ cg7(gj7 gj7Var, long j) {
        this.a = gj7Var;
        this.b = j;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void x(Object obj) {
        gj7 gj7Var = this.a;
        gj7Var.getClass();
        nm.h3(new vd7(gj7Var, (ArrayList) obj, this.b, (byte) 3));
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$-CC.$default$andThen(this, consumer);
    }
}
