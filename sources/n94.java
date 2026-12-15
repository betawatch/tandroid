// default package

import android.content.Context;
import j$.util.function.IntConsumer$-CC;
import java.lang.ref.WeakReference;
import java.util.function.IntConsumer;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class n94 {
    public final WeakReference a;
    public final m94 b;
    public final /* synthetic */ o94 c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.function.IntConsumer, m94] */
    public n94(o94 o94Var, Context context) {
        this.c = o94Var;
        this.a = new WeakReference(context);
        ?? r0 = new IntConsumer() { // from class: m94
            @Override // java.util.function.IntConsumer
            public final void accept(int i) {
                o94 o94Var2 = n94.this.c;
                if (o94Var2.i0) {
                    return;
                }
                o94Var2.m1(1, 19, Integer.valueOf(i));
            }

            public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
                return IntConsumer$-CC.$default$andThen(this, intConsumer);
            }
        };
        this.b = r0;
        context.registerDeviceIdChangeListener(new wg2(o94Var.v.a(o94Var.t, null), (byte) 1), r0);
    }

    public final void a() {
        Context context = (Context) this.a.get();
        if (context == null) {
            return;
        }
        context.unregisterDeviceIdChangeListener(this.b);
    }
}
