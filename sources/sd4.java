// default package

import android.content.Context;
import j$.util.function.IntConsumer$-CC;
import java.lang.ref.WeakReference;
import java.util.function.IntConsumer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class sd4 {
    public final WeakReference a;
    public final qd4 b;
    public final /* synthetic */ td4 c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.function.IntConsumer, qd4] */
    public sd4(td4 td4Var, Context context) {
        this.c = td4Var;
        this.a = new WeakReference(context);
        ?? r0 = new IntConsumer() { // from class: qd4
            @Override // java.util.function.IntConsumer
            public final void accept(int i) {
                td4 td4Var2 = sd4.this.c;
                if (td4Var2.i0) {
                    return;
                }
                td4Var2.n1(1, 19, Integer.valueOf(i));
            }

            public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
                return IntConsumer$-CC.$default$andThen(this, intConsumer);
            }
        };
        this.b = r0;
        context.registerDeviceIdChangeListener(new rd4(td4Var.v.a(td4Var.t, null), (byte) 0), r0);
    }

    public final void a() {
        Context context = (Context) this.a.get();
        if (context == null) {
            return;
        }
        context.unregisterDeviceIdChangeListener(this.b);
    }
}
