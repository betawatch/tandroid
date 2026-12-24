// default package

import j$.util.function.Consumer$-CC;
import java.util.ArrayList;
import java.util.function.Consumer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class tn7 implements Consumer {
    public final /* synthetic */ pq7 a;
    public final /* synthetic */ long b;

    public /* synthetic */ tn7(pq7 pq7Var, long j) {
        this.a = pq7Var;
        this.b = j;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void x(Object obj) {
        pq7 pq7Var = this.a;
        pq7Var.getClass();
        cn.g3(new jl7(pq7Var, (ArrayList) obj, this.b, (byte) 2));
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$-CC.$default$andThen(this, consumer);
    }
}
