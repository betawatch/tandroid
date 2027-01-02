// default package

import android.text.TextUtils;
import org.telegram.ui.j;
import org.telegram.ui.k;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ex extends xy0 {
    @Override // xy0
    public final String b() {
        ow0 ow0Var = this.b;
        return (ow0Var == null || TextUtils.isEmpty(ow0Var.getTitle())) ? super.b() : this.b.getTitle();
    }

    public final void c(k kVar) {
        if (kVar != null) {
            j jVar = kVar.f;
            jVar.J();
            this.b = jVar.getWebView();
            this.d = jVar.getProxy();
            ow0 ow0Var = this.b;
            if (ow0Var != null) {
                ow0Var.onPause();
                this.E = this.b.getTitle();
                this.F = this.b.getFavicon();
                this.x = this.b.getUrl();
                this.q = kVar.x;
                this.r = kVar.y;
            }
        }
    }
}
