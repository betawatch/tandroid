// default package

import android.graphics.Paint;
import android.view.ViewGroup;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class aj5 extends Paint {
    public final /* synthetic */ rk5 a;

    public aj5(rk5 rk5Var) {
        this.a = rk5Var;
    }

    @Override // android.graphics.Paint
    public final void setAlpha(int i) {
        super.setAlpha(i);
        ViewGroup viewGroup = this.a.b;
        if (viewGroup != null) {
            viewGroup.invalidate();
        }
    }
}
