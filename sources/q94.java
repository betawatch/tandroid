// default package

import android.content.Context;
import j$.util.function.IntConsumer$-CC;
import java.lang.ref.WeakReference;
import java.util.function.IntConsumer;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class q94 {
    public final WeakReference a;
    public final p94 b;
    public final /* synthetic */ r94 c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.function.IntConsumer, p94] */
    public q94(r94 r94Var, Context context) {
        this.c = r94Var;
        this.a = new WeakReference(context);
        ?? r0 = new IntConsumer() { // from class: p94
            @Override // java.util.function.IntConsumer
            public final void accept(int i) {
                r94 r94Var2 = q94.this.c;
                if (r94Var2.i0) {
                    return;
                }
                r94Var2.m1(1, 19, Integer.valueOf(i));
            }

            public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
                return IntConsumer$-CC.$default$andThen(this, intConsumer);
            }
        };
        this.b = r0;
        context.registerDeviceIdChangeListener(new wg2(r94Var.v.a(r94Var.t, null), (byte) 1), r0);
    }

    public final void a() {
        Context context = (Context) this.a.get();
        if (context == null) {
            return;
        }
        context.unregisterDeviceIdChangeListener(this.b);
    }
}
