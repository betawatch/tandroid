// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class g2f extends gh9 {
    public Context c;
    public View d;
    public int e;
    public le8 f;
    public View h;
    public boolean n;

    public final void D(View view) {
        this.h = null;
        if (this.d != view) {
            if (this.f != null && view != null) {
                ViewParent parent = view.getParent();
                le8 le8Var = this.f;
                if (parent == le8Var) {
                    if (le8Var.getItemAnimator() != null) {
                        this.f.getItemAnimator().g();
                    }
                    ViewParent parent2 = view.getParent();
                    le8 le8Var2 = this.f;
                    if (parent2 == le8Var2) {
                        this.h = view;
                        if (this.n) {
                            return;
                        }
                        this.n = true;
                        le8Var2.postOnAnimation(new axe(this, (byte) 6));
                        return;
                    }
                }
            }
            this.e++;
            this.d = view;
            g(1);
        }
    }

    @Override // gh9
    public final int b() {
        return 2;
    }

    @Override // gh9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return this.e;
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        return i == 0 ? new mg9(new xoe(this.c, (byte) 1)) : new mg9(this.d);
    }
}
