// default package

import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;
import org.telegram.messenger.a;
import org.telegram.ui.j;
import org.telegram.ui.o;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class nv implements l9d {
    public final /* synthetic */ j a;

    public nv(j jVar) {
        this.a = jVar;
    }

    @Override // l9d
    public final TextureView b(View view, boolean z, float f, int i, boolean z2) {
        j jVar = this.a;
        o oVar = jVar.y;
        if (z) {
            oVar.S.addView(oVar.R, l3f.c(-1.0f, -1));
            oVar.S.setVisibility(0);
            oVar.S.a(f, i);
            oVar.G0 = jVar.b;
            oVar.Q.addView(view, l3f.c(-1.0f, -1));
            oVar.Q.setVisibility(0);
        } else {
            oVar.S.removeView(oVar.R);
            oVar.G0 = null;
            oVar.S.setVisibility(8);
            oVar.Q.setVisibility(4);
        }
        return oVar.R;
    }

    @Override // l9d
    public final void d(float f) {
        this.a.y.S.a(f, 0);
    }

    @Override // l9d
    public final void e() {
        this.a.a.setVisibility(0);
        this.a.b.setVisibility(4);
        this.a.b.g(null, null, null, null, false);
        HashMap hashMap = new HashMap();
        hashMap.put("Referer", a.b.getPackageName());
        j jVar = this.a;
        jVar.a.loadUrl(jVar.w.url, hashMap);
    }

    @Override // l9d
    public final TextureView f(View view, boolean z, int i, int i2, boolean z2) {
        return null;
    }

    @Override // l9d
    public final void g(o9d o9dVar, boolean z) {
        o oVar = this.a.y;
        if (!z) {
            if (oVar.F0 == o9dVar) {
                oVar.F0 = null;
            }
            try {
                oVar.M.getWindow().clearFlags(128);
                return;
            } catch (Exception e) {
                cg4.g(e, true);
                return;
            }
        }
        o9d o9dVar2 = oVar.F0;
        if (o9dVar2 != null && o9dVar2 != o9dVar) {
            o9dVar2.a.f0();
            o9dVar2.n();
            o9dVar2.g0.d(true, true);
        }
        oVar.F0 = o9dVar;
        try {
            oVar.M.getWindow().addFlags(128);
        } catch (Exception e2) {
            cg4.g(e2, true);
        }
    }

    @Override // l9d
    public final ViewGroup h() {
        return null;
    }

    @Override // l9d
    public final boolean i() {
        return false;
    }

    @Override // l9d
    public final void c() {
    }

    @Override // l9d
    public final void a(boolean z, h9d h9dVar, float f, boolean z2) {
    }
}
