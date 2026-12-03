// default package

import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;
import org.telegram.messenger.a;
import org.telegram.ui.j;
import org.telegram.ui.o;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class cv implements v4d {
    public final /* synthetic */ j a;

    public cv(j jVar) {
        this.a = jVar;
    }

    @Override // v4d
    public final TextureView b(View view, boolean z, float f, int i, boolean z2) {
        j jVar = this.a;
        o oVar = jVar.y;
        if (z) {
            oVar.S.addView(oVar.R, sye.c(-1.0f, -1));
            oVar.S.setVisibility(0);
            oVar.S.a(f, i);
            oVar.G0 = jVar.b;
            oVar.Q.addView(view, sye.c(-1.0f, -1));
            oVar.Q.setVisibility(0);
        } else {
            oVar.S.removeView(oVar.R);
            oVar.G0 = null;
            oVar.S.setVisibility(8);
            oVar.Q.setVisibility(4);
        }
        return oVar.R;
    }

    @Override // v4d
    public final void d(float f) {
        this.a.y.S.a(f, 0);
    }

    @Override // v4d
    public final void e() {
        this.a.a.setVisibility(0);
        this.a.b.setVisibility(4);
        this.a.b.g(null, null, null, null, false);
        HashMap hashMap = new HashMap();
        hashMap.put("Referer", a.b.getPackageName());
        j jVar = this.a;
        jVar.a.loadUrl(jVar.w.url, hashMap);
    }

    @Override // v4d
    public final TextureView f(View view, boolean z, int i, int i2, boolean z2) {
        return null;
    }

    @Override // v4d
    public final void g(y4d y4dVar, boolean z) {
        o oVar = this.a.y;
        if (!z) {
            if (oVar.F0 == y4dVar) {
                oVar.F0 = null;
            }
            try {
                oVar.M.getWindow().clearFlags(128);
                return;
            } catch (Exception e) {
                ue4.g(e, true);
                return;
            }
        }
        y4d y4dVar2 = oVar.F0;
        if (y4dVar2 != null && y4dVar2 != y4dVar) {
            y4dVar2.a.f0();
            y4dVar2.n();
            y4dVar2.g0.d(true, true);
        }
        oVar.F0 = y4dVar;
        try {
            oVar.M.getWindow().addFlags(128);
        } catch (Exception e2) {
            ue4.g(e2, true);
        }
    }

    @Override // v4d
    public final ViewGroup h() {
        return null;
    }

    @Override // v4d
    public final boolean i() {
        return false;
    }

    @Override // v4d
    public final void c() {
    }

    @Override // v4d
    public final void a(boolean z, r4d r4dVar, float f, boolean z2) {
    }
}
