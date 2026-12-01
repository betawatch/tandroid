// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class q24 extends dz7 {
    public final /* synthetic */ w34 c;

    public q24(w34 w34Var) {
        this.c = w34Var;
    }

    @Override // dz7
    public final void a(lnc lncVar, Object obj) {
        lncVar.removeView((View) obj);
    }

    @Override // dz7
    public final int b() {
        return this.c.e.size();
    }

    @Override // dz7
    public final CharSequence d(int i) {
        if (i == 0) {
            return ue6.M0(2131751153, null);
        }
        if (i == 1) {
            return ue6.M0(2131754875, null);
        }
        if (i != 2) {
            return null;
        }
        return ue6.M0(2131754751, null);
    }

    @Override // dz7
    public final Object e(lnc lncVar, int i) {
        FrameLayout frameLayout = ((s34) this.c.e.get(i)).b;
        lncVar.addView(frameLayout);
        return frameLayout;
    }

    @Override // dz7
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
