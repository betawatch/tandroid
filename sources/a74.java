// default package

import android.content.Context;
import j$.util.function.IntConsumer$-CC;
import java.lang.ref.WeakReference;
import java.util.function.IntConsumer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class a74 {
    public final WeakReference a;
    public final z64 b;
    public final /* synthetic */ b74 c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.function.IntConsumer, z64] */
    public a74(b74 b74Var, Context context) {
        this.c = b74Var;
        this.a = new WeakReference(context);
        ?? r0 = new IntConsumer() { // from class: z64
            @Override // java.util.function.IntConsumer
            public final void accept(int i) {
                b74 b74Var2 = a74.this.c;
                if (b74Var2.i0) {
                    return;
                }
                b74Var2.m1(1, 19, Integer.valueOf(i));
            }

            public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
                return IntConsumer$-CC.$default$andThen(this, intConsumer);
            }
        };
        this.b = r0;
        context.registerDeviceIdChangeListener(new ye2(b74Var.v.a(b74Var.t, null), (byte) 1), r0);
    }

    public final void a() {
        Context context = (Context) this.a.get();
        if (context == null) {
            return;
        }
        context.unregisterDeviceIdChangeListener(this.b);
    }
}
