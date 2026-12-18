// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class c74 extends x98 {
    public final /* synthetic */ i84 c;

    public c74(i84 i84Var) {
        this.c = i84Var;
    }

    @Override // x98
    public final void a(z2d z2dVar, Object obj) {
        z2dVar.removeView((View) obj);
    }

    @Override // x98
    public final int b() {
        return this.c.e.size();
    }

    @Override // x98
    public final CharSequence d(int i) {
        if (i == 0) {
            return on6.M0(2131751155, null);
        }
        if (i == 1) {
            return on6.M0(2131754875, null);
        }
        if (i != 2) {
            return null;
        }
        return on6.M0(2131754751, null);
    }

    @Override // x98
    public final Object e(z2d z2dVar, int i) {
        FrameLayout frameLayout = ((e84) this.c.e.get(i)).b;
        z2dVar.addView(frameLayout);
        return frameLayout;
    }

    @Override // x98
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
