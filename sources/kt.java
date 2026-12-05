// default package

import android.view.KeyEvent;
import android.view.View;
import org.telegram.ui.o;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kt implements ok8, jd9, l8 {
    public final /* synthetic */ o a;

    public /* synthetic */ kt(o oVar) {
        this.a = oVar;
    }

    @Override // ok8
    public final void b(float[] fArr) {
        o oVar = this.a;
        fArr[0] = oVar.K0;
        fArr[1] = oVar.v0[0].b.getMeasuredHeight();
    }

    @Override // jd9
    public final boolean c(int i, View view) {
        if (!(view instanceof vv)) {
            return false;
        }
        mx mxVar = ((vv) view).n;
        this.a.X(mxVar.a.articles.get(mxVar.b).url);
        return true;
    }

    @Override // l8
    public final void m(KeyEvent keyEvent) {
        o oVar;
        n8 n8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (n8Var = (oVar = this.a).I) != null && n8Var.isShowing()) {
            oVar.I.d(true);
        }
    }
}
