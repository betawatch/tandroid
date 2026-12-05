// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class ox4 implements qx4 {
    public final /* synthetic */ WeakReference a;
    public final /* synthetic */ px4 b;

    public ox4(WeakReference weakReference, px4 px4Var) {
        this.a = weakReference;
        this.b = px4Var;
    }

    @Override // qx4
    public final void a(nx4 nx4Var, int[] iArr) {
        Object obj = this.a.get();
        if (obj == null) {
            rx4.a().c(this);
        } else {
            this.b.b(obj, nx4Var, iArr);
        }
    }
}
