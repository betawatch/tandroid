// default package

import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;
import org.telegram.messenger.a;
import org.telegram.ui.j;
import org.telegram.ui.o;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class iv implements s6d {
    public final /* synthetic */ j a;

    public iv(j jVar) {
        this.a = jVar;
    }

    @Override // s6d
    public final TextureView b(View view, boolean z, float f, int i, boolean z2) {
        j jVar = this.a;
        o oVar = jVar.y;
        if (z) {
            oVar.S.addView(oVar.R, n0f.c(-1.0f, -1));
            oVar.S.setVisibility(0);
            oVar.S.a(f, i);
            oVar.G0 = jVar.b;
            oVar.Q.addView(view, n0f.c(-1.0f, -1));
            oVar.Q.setVisibility(0);
        } else {
            oVar.S.removeView(oVar.R);
            oVar.G0 = null;
            oVar.S.setVisibility(8);
            oVar.Q.setVisibility(4);
        }
        return oVar.R;
    }

    @Override // s6d
    public final void d(float f) {
        this.a.y.S.a(f, 0);
    }

    @Override // s6d
    public final void e() {
        this.a.a.setVisibility(0);
        this.a.b.setVisibility(4);
        this.a.b.g(null, null, null, null, false);
        HashMap hashMap = new HashMap();
        hashMap.put("Referer", a.b.getPackageName());
        j jVar = this.a;
        jVar.a.loadUrl(jVar.w.url, hashMap);
    }

    @Override // s6d
    public final TextureView f(View view, boolean z, int i, int i2, boolean z2) {
        return null;
    }

    @Override // s6d
    public final void g(v6d v6dVar, boolean z) {
        o oVar = this.a.y;
        if (!z) {
            if (oVar.F0 == v6dVar) {
                oVar.F0 = null;
            }
            try {
                oVar.M.getWindow().clearFlags(128);
                return;
            } catch (Exception e) {
                if4.g(e, true);
                return;
            }
        }
        v6d v6dVar2 = oVar.F0;
        if (v6dVar2 != null && v6dVar2 != v6dVar) {
            v6dVar2.a.f0();
            v6dVar2.n();
            v6dVar2.g0.d(true, true);
        }
        oVar.F0 = v6dVar;
        try {
            oVar.M.getWindow().addFlags(128);
        } catch (Exception e2) {
            if4.g(e2, true);
        }
    }

    @Override // s6d
    public final ViewGroup h() {
        return null;
    }

    @Override // s6d
    public final boolean i() {
        return false;
    }

    @Override // s6d
    public final void c() {
    }

    @Override // s6d
    public final void a(boolean z, o6d o6dVar, float f, boolean z2) {
    }
}
