// default package

import j$.util.function.Consumer$-CC;
import java.util.ArrayList;
import java.util.function.Consumer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class en7 implements Consumer {
    public final /* synthetic */ cq7 a;
    public final /* synthetic */ long b;

    public /* synthetic */ en7(cq7 cq7Var, long j) {
        this.a = cq7Var;
        this.b = j;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void x(Object obj) {
        cq7 cq7Var = this.a;
        cq7Var.getClass();
        cn.g3(new tk7(cq7Var, (ArrayList) obj, this.b, (byte) 2));
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$-CC.$default$andThen(this, consumer);
    }
}
