// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class paf extends d89 {
    public Context c;
    public View d;
    public int e;
    public b78 f;
    public View h;
    public boolean n;

    public final void D(View view) {
        this.h = null;
        if (this.d != view) {
            if (this.f != null && view != null) {
                ViewParent parent = view.getParent();
                b78 b78Var = this.f;
                if (parent == b78Var) {
                    if (b78Var.getItemAnimator() != null) {
                        this.f.getItemAnimator().g();
                    }
                    ViewParent parent2 = view.getParent();
                    b78 b78Var2 = this.f;
                    if (parent2 == b78Var2) {
                        this.h = view;
                        if (this.n) {
                            return;
                        }
                        this.n = true;
                        b78Var2.postOnAnimation(new t9f(this, (byte) 2));
                        return;
                    }
                }
            }
            this.e++;
            this.d = view;
            g(1);
        }
    }

    @Override // d89
    public final int b() {
        return 2;
    }

    @Override // d89
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return this.e;
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        return i == 0 ? new k79(new xxe(this.c, (byte) 1)) : new k79(this.d);
    }
}
