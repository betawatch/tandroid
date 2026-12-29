// default package

import j$.util.function.Consumer$-CC;
import java.util.ArrayList;
import java.util.function.Consumer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class ih7 implements Consumer {
    public final /* synthetic */ mk7 a;
    public final /* synthetic */ long b;

    public /* synthetic */ ih7(mk7 mk7Var, long j) {
        this.a = mk7Var;
        this.b = j;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void x(Object obj) {
        mk7 mk7Var = this.a;
        mk7Var.getClass();
        nm.h3(new cf7(mk7Var, (ArrayList) obj, this.b, (byte) 3));
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$-CC.$default$andThen(this, consumer);
    }
}
