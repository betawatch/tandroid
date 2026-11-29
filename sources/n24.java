// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class n24 extends bx7 {
    public final /* synthetic */ t34 c;

    public n24(t34 t34Var) {
        this.c = t34Var;
    }

    @Override // bx7
    public final void a(hlc hlcVar, Object obj) {
        hlcVar.removeView((View) obj);
    }

    @Override // bx7
    public final int b() {
        return this.c.e.size();
    }

    @Override // bx7
    public final CharSequence d(int i) {
        if (i == 0) {
            return nd6.M0(2131751129, null);
        }
        if (i == 1) {
            return nd6.M0(2131754875, null);
        }
        if (i != 2) {
            return null;
        }
        return nd6.M0(2131754751, null);
    }

    @Override // bx7
    public final Object e(hlc hlcVar, int i) {
        FrameLayout frameLayout = ((p34) this.c.e.get(i)).b;
        hlcVar.addView(frameLayout);
        return frameLayout;
    }

    @Override // bx7
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
