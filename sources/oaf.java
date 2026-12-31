// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class oaf extends vb9 {
    public Context c;
    public View d;
    public int e;
    public u98 f;
    public View h;
    public boolean n;

    public final void D(View view) {
        this.h = null;
        if (this.d != view) {
            if (this.f != null && view != null) {
                ViewParent parent = view.getParent();
                u98 u98Var = this.f;
                if (parent == u98Var) {
                    if (u98Var.getItemAnimator() != null) {
                        this.f.getItemAnimator().g();
                    }
                    ViewParent parent2 = view.getParent();
                    u98 u98Var2 = this.f;
                    if (parent2 == u98Var2) {
                        this.h = view;
                        if (this.n) {
                            return;
                        }
                        this.n = true;
                        u98Var2.postOnAnimation(new u8f(this, (byte) 3));
                        return;
                    }
                }
            }
            this.e++;
            this.d = view;
            g(1);
        }
    }

    @Override // vb9
    public final int b() {
        return 2;
    }

    @Override // vb9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return this.e;
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        return i == 0 ? new bb9(new txe(this.c, (byte) 1)) : new bb9(this.d);
    }
}
