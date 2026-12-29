// default package

import android.text.TextUtils;
import org.telegram.ui.j;
import org.telegram.ui.k;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ix extends nz0 {
    @Override // nz0
    public final String b() {
        dx0 dx0Var = this.b;
        return (dx0Var == null || TextUtils.isEmpty(dx0Var.getTitle())) ? super.b() : this.b.getTitle();
    }

    public final void c(k kVar) {
        if (kVar != null) {
            j jVar = kVar.f;
            jVar.J();
            this.b = jVar.getWebView();
            this.d = jVar.getProxy();
            dx0 dx0Var = this.b;
            if (dx0Var != null) {
                dx0Var.onPause();
                this.E = this.b.getTitle();
                this.F = this.b.getFavicon();
                this.x = this.b.getUrl();
                this.q = kVar.x;
                this.r = kVar.y;
            }
        }
    }
}
