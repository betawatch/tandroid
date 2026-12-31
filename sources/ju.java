// default package

import android.view.KeyEvent;
import android.view.View;
import org.telegram.ui.l;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ju implements kj8, hb9, m8 {
    public final /* synthetic */ l a;

    public /* synthetic */ ju(l lVar) {
        this.a = lVar;
    }

    @Override // kj8
    public final void a(float[] fArr) {
        l lVar = this.a;
        fArr[0] = lVar.N0;
        fArr[1] = lVar.y0[0].b.getMeasuredHeight();
    }

    @Override // hb9
    public final boolean f(int i, View view) {
        if (!(view instanceof pw)) {
            return false;
        }
        ey eyVar = ((pw) view).n;
        this.a.X(eyVar.a.articles.get(eyVar.b).url);
        return true;
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        l lVar;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (lVar = this.a).L) != null && o8Var.isShowing()) {
            lVar.L.d(true);
        }
    }
}
