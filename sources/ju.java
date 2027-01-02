// default package

import android.view.KeyEvent;
import android.view.View;
import org.telegram.ui.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ju implements qg8, q79, m8 {
    public final /* synthetic */ l a;

    public /* synthetic */ ju(l lVar) {
        this.a = lVar;
    }

    @Override // qg8
    public final void a(float[] fArr) {
        l lVar = this.a;
        fArr[0] = lVar.N0;
        fArr[1] = lVar.y0[0].b.getMeasuredHeight();
    }

    @Override // q79
    public final boolean f(int i, View view) {
        if (!(view instanceof pw)) {
            return false;
        }
        dy dyVar = ((pw) view).n;
        this.a.X(dyVar.a.articles.get(dyVar.b).url);
        return true;
    }

    @Override // m8
    public final void p(KeyEvent keyEvent) {
        l lVar;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (lVar = this.a).L) != null && o8Var.isShowing()) {
            lVar.L.d(true);
        }
    }
}
