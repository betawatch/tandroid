// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class u24 extends y08 {
    public final /* synthetic */ w34 c;

    public u24(w34 w34Var) {
        this.c = w34Var;
    }

    @Override // y08
    public final void a(erf erfVar, Object obj) {
        erfVar.removeView((View) obj);
    }

    @Override // y08
    public final int b() {
        return this.c.e.size();
    }

    @Override // y08
    public final CharSequence d(int i) {
        if (i == 0) {
            return rf6.M0(2131751119, null);
        }
        if (i == 1) {
            return rf6.M0(2131754875, null);
        }
        if (i != 2) {
            return null;
        }
        return rf6.M0(2131754751, null);
    }

    @Override // y08
    public final Object e(erf erfVar, int i) {
        FrameLayout frameLayout = ((t34) this.c.e.get(i)).b;
        erfVar.addView(frameLayout);
        return frameLayout;
    }

    @Override // y08
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
