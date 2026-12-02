// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
