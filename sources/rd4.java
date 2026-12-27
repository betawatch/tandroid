// default package

import android.content.Context;
import j$.util.function.IntConsumer$-CC;
import java.lang.ref.WeakReference;
import java.util.function.IntConsumer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class rd4 {
    public final WeakReference a;
    public final pd4 b;
    public final /* synthetic */ sd4 c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.function.IntConsumer, pd4] */
    public rd4(sd4 sd4Var, Context context) {
        this.c = sd4Var;
        this.a = new WeakReference(context);
        ?? r0 = new IntConsumer() { // from class: pd4
            @Override // java.util.function.IntConsumer
            public final void accept(int i) {
                sd4 sd4Var2 = rd4.this.c;
                if (sd4Var2.i0) {
                    return;
                }
                sd4Var2.n1(1, 19, Integer.valueOf(i));
            }

            public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
                return IntConsumer$-CC.$default$andThen(this, intConsumer);
            }
        };
        this.b = r0;
        context.registerDeviceIdChangeListener(new qd4(sd4Var.v.a(sd4Var.t, null), (byte) 0), r0);
    }

    public final void a() {
        Context context = (Context) this.a.get();
        if (context == null) {
            return;
        }
        context.unregisterDeviceIdChangeListener(this.b);
    }
}
