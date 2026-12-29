// default package

import android.content.Context;
import j$.util.function.IntConsumer$-CC;
import java.lang.ref.WeakReference;
import java.util.function.IntConsumer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ea4 {
    public final WeakReference a;
    public final ca4 b;
    public final /* synthetic */ fa4 c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [ca4, java.util.function.IntConsumer] */
    public ea4(fa4 fa4Var, Context context) {
        this.c = fa4Var;
        this.a = new WeakReference(context);
        ?? r0 = new IntConsumer() { // from class: ca4
            @Override // java.util.function.IntConsumer
            public final void accept(int i) {
                fa4 fa4Var2 = ea4.this.c;
                if (fa4Var2.i0) {
                    return;
                }
                fa4Var2.n1(1, 19, Integer.valueOf(i));
            }

            public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
                return IntConsumer$-CC.$default$andThen(this, intConsumer);
            }
        };
        this.b = r0;
        context.registerDeviceIdChangeListener(new da4(fa4Var.v.a(fa4Var.t, null), (byte) 0), r0);
    }

    public final void a() {
        Context context = (Context) this.a.get();
        if (context == null) {
            return;
        }
        context.unregisterDeviceIdChangeListener(this.b);
    }
}
