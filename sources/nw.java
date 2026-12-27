// default package

import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;
import org.telegram.messenger.a;
import org.telegram.ui.j;
import org.telegram.ui.o;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class nw implements x3f {
    public final /* synthetic */ j a;

    public nw(j jVar) {
        this.a = jVar;
    }

    @Override // x3f
    public final TextureView b(View view, boolean z, float f, int i, boolean z2) {
        j jVar = this.a;
        o oVar = jVar.y;
        if (z) {
            oVar.V.addView(oVar.U, hyg.c(-1.0f, -1));
            oVar.V.setVisibility(0);
            oVar.V.a(f, i);
            oVar.J0 = jVar.b;
            oVar.T.addView(view, hyg.c(-1.0f, -1));
            oVar.T.setVisibility(0);
        } else {
            oVar.V.removeView(oVar.U);
            oVar.J0 = null;
            oVar.V.setVisibility(8);
            oVar.T.setVisibility(4);
        }
        return oVar.U;
    }

    @Override // x3f
    public final void d(float f) {
        this.a.y.V.a(f, 0);
    }

    @Override // x3f
    public final void e() {
        this.a.a.setVisibility(0);
        this.a.b.setVisibility(4);
        this.a.b.g(null, null, null, null, false);
        HashMap hashMap = new HashMap();
        hashMap.put("Referer", a.b.getPackageName());
        j jVar = this.a;
        jVar.a.loadUrl(jVar.w.url, hashMap);
    }

    @Override // x3f
    public final TextureView f(View view, boolean z, int i, int i2, boolean z2) {
        return null;
    }

    @Override // x3f
    public final void g(a4f a4fVar, boolean z) {
        o oVar = this.a.y;
        if (!z) {
            if (oVar.I0 == a4fVar) {
                oVar.I0 = null;
            }
            try {
                oVar.P.getWindow().clearFlags(128);
                return;
            } catch (Exception e) {
                lk4.g(e, true);
                return;
            }
        }
        a4f a4fVar2 = oVar.I0;
        if (a4fVar2 != null && a4fVar2 != a4fVar) {
            a4fVar2.a.f0();
            a4fVar2.n();
            a4fVar2.j0.d(true, true);
        }
        oVar.I0 = a4fVar;
        try {
            oVar.P.getWindow().addFlags(128);
        } catch (Exception e2) {
            lk4.g(e2, true);
        }
    }

    @Override // x3f
    public final ViewGroup h() {
        return null;
    }

    @Override // x3f
    public final boolean i() {
        return false;
    }

    @Override // x3f
    public final void c() {
    }

    @Override // x3f
    public final void a(boolean z, t3f t3fVar, float f, boolean z2) {
    }
}
