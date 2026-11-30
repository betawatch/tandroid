// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class u14 extends yx7 {
    public final /* synthetic */ a34 c;

    public u14(a34 a34Var) {
        this.c = a34Var;
    }

    @Override // yx7
    public final void a(emc emcVar, Object obj) {
        emcVar.removeView((View) obj);
    }

    @Override // yx7
    public final int b() {
        return this.c.e.size();
    }

    @Override // yx7
    public final CharSequence d(int i) {
        if (i == 0) {
            return xd6.M0(2131751153, null);
        }
        if (i == 1) {
            return xd6.M0(2131754875, null);
        }
        if (i != 2) {
            return null;
        }
        return xd6.M0(2131754751, null);
    }

    @Override // yx7
    public final Object e(emc emcVar, int i) {
        FrameLayout frameLayout = ((w24) this.c.e.get(i)).b;
        emcVar.addView(frameLayout);
        return frameLayout;
    }

    @Override // yx7
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
