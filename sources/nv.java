// default package

import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;
import org.telegram.messenger.a;
import org.telegram.ui.j;
import org.telegram.ui.o;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class nv implements m7d {
    public final /* synthetic */ j a;

    public nv(j jVar) {
        this.a = jVar;
    }

    @Override // m7d
    public final TextureView b(View view, boolean z, float f, int i, boolean z2) {
        j jVar = this.a;
        o oVar = jVar.y;
        if (z) {
            oVar.S.addView(oVar.R, k1f.c(-1.0f, -1));
            oVar.S.setVisibility(0);
            oVar.S.a(f, i);
            oVar.G0 = jVar.b;
            oVar.Q.addView(view, k1f.c(-1.0f, -1));
            oVar.Q.setVisibility(0);
        } else {
            oVar.S.removeView(oVar.R);
            oVar.G0 = null;
            oVar.S.setVisibility(8);
            oVar.Q.setVisibility(4);
        }
        return oVar.R;
    }

    @Override // m7d
    public final void d(float f) {
        this.a.y.S.a(f, 0);
    }

    @Override // m7d
    public final void e() {
        this.a.a.setVisibility(0);
        this.a.b.setVisibility(4);
        this.a.b.g(null, null, null, null, false);
        HashMap hashMap = new HashMap();
        hashMap.put("Referer", a.b.getPackageName());
        j jVar = this.a;
        jVar.a.loadUrl(jVar.w.url, hashMap);
    }

    @Override // m7d
    public final TextureView f(View view, boolean z, int i, int i2, boolean z2) {
        return null;
    }

    @Override // m7d
    public final void g(p7d p7dVar, boolean z) {
        o oVar = this.a.y;
        if (!z) {
            if (oVar.F0 == p7dVar) {
                oVar.F0 = null;
            }
            try {
                oVar.M.getWindow().clearFlags(128);
                return;
            } catch (Exception e) {
                mf4.g(e, true);
                return;
            }
        }
        p7d p7dVar2 = oVar.F0;
        if (p7dVar2 != null && p7dVar2 != p7dVar) {
            p7dVar2.a.f0();
            p7dVar2.n();
            p7dVar2.g0.d(true, true);
        }
        oVar.F0 = p7dVar;
        try {
            oVar.M.getWindow().addFlags(128);
        } catch (Exception e2) {
            mf4.g(e2, true);
        }
    }

    @Override // m7d
    public final ViewGroup h() {
        return null;
    }

    @Override // m7d
    public final boolean i() {
        return false;
    }

    @Override // m7d
    public final void c() {
    }

    @Override // m7d
    public final void a(boolean z, i7d i7dVar, float f, boolean z2) {
    }
}
