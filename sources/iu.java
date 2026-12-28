// default package

import android.view.KeyEvent;
import android.view.View;
import org.telegram.ui.l;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iu implements mm8, af9, k8 {
    public final /* synthetic */ l a;

    public /* synthetic */ iu(l lVar) {
        this.a = lVar;
    }

    @Override // mm8
    public final void b(float[] fArr) {
        l lVar = this.a;
        fArr[0] = lVar.N0;
        fArr[1] = lVar.y0[0].b.getMeasuredHeight();
    }

    @Override // af9
    public final boolean f(int i, View view) {
        if (!(view instanceof rw)) {
            return false;
        }
        iy iyVar = ((rw) view).n;
        this.a.X(iyVar.a.articles.get(iyVar.b).url);
        return true;
    }

    @Override // k8
    public final void n(KeyEvent keyEvent) {
        l lVar;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (lVar = this.a).L) != null && m8Var.isShowing()) {
            lVar.L.d(true);
        }
    }
}
