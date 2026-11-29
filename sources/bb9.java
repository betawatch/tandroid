// default package

import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class bb9 implements ma9 {
    public RecyclerView a;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public boolean h;
    public int i;
    public final ab9 k;
    public int b = -1;
    public final int j = hm.L(80.0f);
    public final pk7 l = new pk7(this, (byte) 14);

    public bb9(ab9 ab9Var) {
        this.k = ab9Var;
    }

    @Override // ma9
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        View F = recyclerView.F(motionEvent.getX(), motionEvent.getY());
        int S = F != null ? RecyclerView.S(F) : -1;
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        ab9 ab9Var = this.k;
        pk7 pk7Var = this.l;
        if (action == 1) {
            this.c = false;
            this.g = false;
            this.h = false;
            hm.r(pk7Var);
            ab9Var.s(false);
            return;
        }
        if (action == 2) {
            if (this.j > -1) {
                if (y >= 0.0f && y <= this.d) {
                    this.h = false;
                    if (!this.g) {
                        this.g = true;
                        hm.r(pk7Var);
                        hm.c3(pk7Var);
                    }
                    this.i = ((int) (this.d - (y - 0.0f))) / 2;
                } else if (y >= this.e && y <= this.f) {
                    this.g = false;
                    if (!this.h) {
                        this.h = true;
                        hm.r(pk7Var);
                        hm.c3(pk7Var);
                    }
                    this.i = ((int) ((y + this.f) - (this.e + r11))) / 2;
                } else if (this.g || this.h) {
                    hm.r(pk7Var);
                    this.g = false;
                    this.h = false;
                }
            }
            if (S == -1 || this.b == S) {
                return;
            }
            this.b = S;
            ab9Var.k0(F, !ab9Var.q0(S));
        }
    }

    @Override // ma9
    public final boolean b(RecyclerView recyclerView, MotionEvent motionEvent) {
        boolean z = this.c && !(recyclerView.getAdapter() == null || recyclerView.getAdapter().b() == 0);
        if (z) {
            this.a = recyclerView;
            int i = this.j;
            if (i > -1) {
                this.d = i;
                this.e = recyclerView.getMeasuredHeight() - i;
                this.f = recyclerView.getMeasuredHeight();
            }
        }
        if (z && motionEvent.getAction() == 1) {
            this.c = false;
            this.g = false;
            this.h = false;
            hm.r(this.l);
            this.k.s(false);
        }
        return z;
    }

    public final void d(int i, View view, boolean z) {
        if (this.c) {
            return;
        }
        this.b = -1;
        hm.r(this.l);
        this.g = false;
        this.h = false;
        ab9 ab9Var = this.k;
        if (!ab9Var.w(i)) {
            this.c = false;
            return;
        }
        ab9Var.s(true);
        ab9Var.k0(view, z);
        this.c = true;
        this.b = i;
    }

    @Override // ma9
    public final void c(boolean z) {
    }
}
