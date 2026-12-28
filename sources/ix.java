// default package

import android.text.TextUtils;
import org.telegram.ui.j;
import org.telegram.ui.k;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ix extends nz0 {
    @Override // nz0
    public final String b() {
        cx0 cx0Var = this.b;
        return (cx0Var == null || TextUtils.isEmpty(cx0Var.getTitle())) ? super.b() : this.b.getTitle();
    }

    public final void c(k kVar) {
        if (kVar != null) {
            j jVar = kVar.f;
            jVar.J();
            this.b = jVar.getWebView();
            this.d = jVar.getProxy();
            cx0 cx0Var = this.b;
            if (cx0Var != null) {
                cx0Var.onPause();
                this.E = this.b.getTitle();
                this.F = this.b.getFavicon();
                this.x = this.b.getUrl();
                this.q = kVar.x;
                this.r = kVar.y;
            }
        }
    }
}
