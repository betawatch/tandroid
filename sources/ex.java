// default package

import android.text.TextUtils;
import org.telegram.ui.j;
import org.telegram.ui.k;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ex extends cz0 {
    @Override // cz0
    public final String b() {
        sw0 sw0Var = this.b;
        return (sw0Var == null || TextUtils.isEmpty(sw0Var.getTitle())) ? super.b() : this.b.getTitle();
    }

    public final void c(k kVar) {
        if (kVar != null) {
            j jVar = kVar.f;
            jVar.J();
            this.b = jVar.getWebView();
            this.d = jVar.getProxy();
            sw0 sw0Var = this.b;
            if (sw0Var != null) {
                sw0Var.onPause();
                this.E = this.b.getTitle();
                this.F = this.b.getFavicon();
                this.x = this.b.getUrl();
                this.q = kVar.x;
                this.r = kVar.y;
            }
        }
    }
}
