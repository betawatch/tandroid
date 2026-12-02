// default package

import android.view.KeyEvent;
import android.view.View;
import org.telegram.ui.o;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jt implements gj8, cc9, k8 {
    public final /* synthetic */ o a;

    public /* synthetic */ jt(o oVar) {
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
