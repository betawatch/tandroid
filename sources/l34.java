// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class l34 extends sz7 {
    public final /* synthetic */ r44 c;

    public l34(r44 r44Var) {
        this.c = r44Var;
    }

    @Override // sz7
    public final void a(foc focVar, Object obj) {
        focVar.removeView((View) obj);
    }

    @Override // sz7
    public final int b() {
        return this.c.e.size();
    }

    @Override // sz7
    public final CharSequence d(int i) {
        if (i == 0) {
            return of6.M0(2131751153, null);
        }
        if (i == 1) {
            return of6.M0(2131754875, null);
        }
        if (i != 2) {
            return null;
        }
        return of6.M0(2131754751, null);
    }

    @Override // sz7
    public final Object e(foc focVar, int i) {
        FrameLayout frameLayout = ((n44) this.c.e.get(i)).b;
        focVar.addView(frameLayout);
        return frameLayout;
    }

    @Override // sz7
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
