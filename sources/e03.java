// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class e03 extends o8 {
    public final /* synthetic */ j03 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e03(j03 j03Var, ViewGroup viewGroup) {
        super(viewGroup, -2, -2);
        this.p = j03Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        n03 n03Var = this.p.a;
        n03Var.k = null;
        n03Var.K = false;
        if (n03Var.R) {
            n03Var.b();
        }
    }
}
