// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class fx4 implements hx4 {
    public final /* synthetic */ WeakReference a;
    public final /* synthetic */ gx4 b;

    public fx4(WeakReference weakReference, gx4 gx4Var) {
        this.a = weakReference;
        this.b = gx4Var;
    }

    @Override // hx4
    public final void a(ex4 ex4Var, int[] iArr) {
        Object obj = this.a.get();
        if (obj == null) {
            ix4.a().c(this);
        } else {
            this.b.b(obj, ex4Var, iArr);
        }
    }
}
