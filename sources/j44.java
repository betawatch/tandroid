// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class j44 extends h38 {
    public final /* synthetic */ p54 c;

    public j44(p54 p54Var) {
        this.c = p54Var;
    }

    @Override // h38
    public final void a(psc pscVar, Object obj) {
        pscVar.removeView((View) obj);
    }

    @Override // h38
    public final int b() {
        return this.c.e.size();
    }

    @Override // h38
    public final CharSequence d(int i) {
        if (i == 0) {
            return ii6.M0(2131751155, null);
        }
        if (i == 1) {
            return ii6.M0(2131754875, null);
        }
        if (i != 2) {
            return null;
        }
        return ii6.M0(2131754751, null);
    }

    @Override // h38
    public final Object e(psc pscVar, int i) {
        FrameLayout frameLayout = ((l54) this.c.e.get(i)).b;
        pscVar.addView(frameLayout);
        return frameLayout;
    }

    @Override // h38
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
