// default package

import android.view.KeyEvent;
import android.view.View;
import org.telegram.ui.o;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class pt implements vk8, sd9, m8 {
    public final /* synthetic */ o a;

    public /* synthetic */ pt(o oVar) {
        this.a = oVar;
    }

    @Override // vk8
    public final void b(float[] fArr) {
        o oVar = this.a;
        fArr[0] = oVar.K0;
        fArr[1] = oVar.v0[0].b.getMeasuredHeight();
    }

    @Override // sd9
    public final boolean d(int i, View view) {
        if (!(view instanceof aw)) {
            return false;
        }
        rx rxVar = ((aw) view).n;
        this.a.X(rxVar.a.articles.get(rxVar.b).url);
        return true;
    }

    @Override // m8
    public final void l(KeyEvent keyEvent) {
        o oVar;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (oVar = this.a).I) != null && o8Var.isShowing()) {
            oVar.I.d(true);
        }
    }
}
