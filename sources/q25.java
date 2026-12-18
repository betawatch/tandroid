// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class q25 implements s25 {
    public final /* synthetic */ WeakReference a;
    public final /* synthetic */ r25 b;

    public q25(WeakReference weakReference, r25 r25Var) {
        this.a = weakReference;
        this.b = r25Var;
    }

    @Override // s25
    public final void a(p25 p25Var, int[] iArr) {
        Object obj = this.a.get();
        if (obj == null) {
            t25.a().c(this);
        } else {
            this.b.c(obj, p25Var, iArr);
        }
    }
}
