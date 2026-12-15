// default package

import android.content.Context;
import j$.util.function.IntConsumer$-CC;
import java.lang.ref.WeakReference;
import java.util.function.IntConsumer;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class p94 {
    public final WeakReference a;
    public final o94 b;
    public final /* synthetic */ q94 c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.function.IntConsumer, o94] */
    public p94(q94 q94Var, Context context) {
        this.c = q94Var;
        this.a = new WeakReference(context);
        ?? r0 = new IntConsumer() { // from class: o94
            @Override // java.util.function.IntConsumer
            public final void accept(int i) {
                q94 q94Var2 = p94.this.c;
                if (q94Var2.i0) {
                    return;
                }
                q94Var2.m1(1, 19, Integer.valueOf(i));
            }

            public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
                return IntConsumer$-CC.$default$andThen(this, intConsumer);
            }
        };
        this.b = r0;
        context.registerDeviceIdChangeListener(new wg2(q94Var.v.a(q94Var.t, null), (byte) 1), r0);
    }

    public final void a() {
        Context context = (Context) this.a.get();
        if (context == null) {
            return;
        }
        context.unregisterDeviceIdChangeListener(this.b);
    }
}
