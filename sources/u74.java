// default package

import android.content.Context;
import j$.util.function.IntConsumer$-CC;
import java.lang.ref.WeakReference;
import java.util.function.IntConsumer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class u74 {
    public final WeakReference a;
    public final t74 b;
    public final /* synthetic */ v74 c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.function.IntConsumer, t74] */
    public u74(v74 v74Var, Context context) {
        this.c = v74Var;
        this.a = new WeakReference(context);
        ?? r0 = new IntConsumer() { // from class: t74
            @Override // java.util.function.IntConsumer
            public final void accept(int i) {
                v74 v74Var2 = u74.this.c;
                if (v74Var2.i0) {
                    return;
                }
                v74Var2.m1(1, 19, Integer.valueOf(i));
            }

            public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
                return IntConsumer$-CC.$default$andThen(this, intConsumer);
            }
        };
        this.b = r0;
        context.registerDeviceIdChangeListener(new vf2(v74Var.v.a(v74Var.t, null), (byte) 1), r0);
    }

    public final void a() {
        Context context = (Context) this.a.get();
        if (context == null) {
            return;
        }
        context.unregisterDeviceIdChangeListener(this.b);
    }
}
