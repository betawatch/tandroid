// default package

import android.view.KeyEvent;
import android.view.View;
import org.telegram.ui.o;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jt implements fj8, bc9, k8 {
    public final /* synthetic */ o a;

    public /* synthetic */ jt(o oVar) {
        this.a = oVar;
    }

    @Override // fj8
    public final void a(float[] fArr) {
        o oVar = this.a;
        fArr[0] = oVar.K0;
        fArr[1] = oVar.v0[0].b.getMeasuredHeight();
    }

    @Override // bc9
    public final boolean c(int i, View view) {
        if (!(view instanceof uv)) {
            return false;
        }
        lx lxVar = ((uv) view).n;
        this.a.X(lxVar.a.articles.get(lxVar.b).url);
        return true;
    }

    @Override // k8
    public final void j(KeyEvent keyEvent) {
        o oVar;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (oVar = this.a).I) != null && m8Var.isShowing()) {
            oVar.I.d(true);
        }
    }
}
