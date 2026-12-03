// default package

import android.view.KeyEvent;
import android.view.View;
import org.telegram.ui.o;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kt implements gj8, cc9, k8 {
    public final /* synthetic */ o a;

    public /* synthetic */ kt(o oVar) {
        this.a = oVar;
    }

    @Override // gj8
    public final void a(float[] fArr) {
        o oVar = this.a;
        fArr[0] = oVar.K0;
        fArr[1] = oVar.v0[0].b.getMeasuredHeight();
    }

    @Override // cc9
    public final boolean c(int i, View view) {
        if (!(view instanceof vv)) {
            return false;
        }
        mx mxVar = ((vv) view).n;
        this.a.X(mxVar.a.articles.get(mxVar.b).url);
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
