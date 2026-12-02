// default package

import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;
import org.telegram.messenger.a;
import org.telegram.ui.j;
import org.telegram.ui.o;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class pu implements x3d {
    public final /* synthetic */ j a;

    public pu(j jVar) {
        this.a = jVar;
    }

    @Override // x3d
    public final TextureView b(View view, boolean z, float f, int i, boolean z2) {
        j jVar = this.a;
        o oVar = jVar.y;
        if (z) {
            oVar.S.addView(oVar.R, vxe.c(-1.0f, -1));
            oVar.S.setVisibility(0);
            oVar.S.a(f, i);
            oVar.G0 = jVar.b;
            oVar.Q.addView(view, vxe.c(-1.0f, -1));
            oVar.Q.setVisibility(0);
        } else {
            oVar.S.removeView(oVar.R);
            oVar.G0 = null;
            oVar.S.setVisibility(8);
            oVar.Q.setVisibility(4);
        }
        return oVar.R;
    }

    @Override // x3d
    public final void d(float f) {
        this.a.y.S.a(f, 0);
    }

    @Override // x3d
    public final void e() {
        this.a.a.setVisibility(0);
        this.a.b.setVisibility(4);
        this.a.b.g(null, null, null, null, false);
        HashMap hashMap = new HashMap();
        hashMap.put("Referer", a.b.getPackageName());
        j jVar = this.a;
        jVar.a.loadUrl(jVar.w.url, hashMap);
    }

    @Override // x3d
    public final TextureView f(View view, boolean z, int i, int i2, boolean z2) {
        return null;
    }

    @Override // x3d
    public final void g(a4d a4dVar, boolean z) {
        o oVar = this.a.y;
        if (!z) {
            if (oVar.F0 == a4dVar) {
                oVar.F0 = null;
            }
            try {
                oVar.M.getWindow().clearFlags(128);
                return;
            } catch (Exception e) {
                zd4.g(e, true);
                return;
            }
        }
        a4d a4dVar2 = oVar.F0;
        if (a4dVar2 != null && a4dVar2 != a4dVar) {
            a4dVar2.a.f0();
            a4dVar2.n();
            a4dVar2.g0.d(true, true);
        }
        oVar.F0 = a4dVar;
        try {
            oVar.M.getWindow().addFlags(128);
        } catch (Exception e2) {
            zd4.g(e2, true);
        }
    }

    @Override // x3d
    public final ViewGroup h() {
        return null;
    }

    @Override // x3d
    public final boolean i() {
        return false;
    }

    @Override // x3d
    public final void c() {
    }

    @Override // x3d
    public final void a(boolean z, t3d t3dVar, float f, boolean z2) {
    }
}
