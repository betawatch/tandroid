// default package

import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ih9 implements tg9 {
    public RecyclerView a;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public boolean h;
    public int i;
    public final hh9 k;
    public int b = -1;
    public final int j = bm.M(80.0f);
    public final gd7 l = new gd7(this, (byte) 15);

    public ih9(hh9 hh9Var) {
        this.k = hh9Var;
    }

    @Override // tg9
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        View G = recyclerView.G(motionEvent.getX(), motionEvent.getY());
        int T = G != null ? RecyclerView.T(G) : -1;
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        hh9 hh9Var = this.k;
        gd7 gd7Var = this.l;
        if (action == 1) {
            this.c = false;
            this.g = false;
            this.h = false;
            bm.r(gd7Var);
            hh9Var.m(false);
            return;
        }
        if (action == 2) {
            if (this.j > -1) {
                if (y >= 0.0f && y <= this.d) {
                    this.h = false;
                    if (!this.g) {
                        this.g = true;
                        bm.r(gd7Var);
                        bm.f3(gd7Var);
                    }
                    this.i = ((int) (this.d - (y - 0.0f))) / 2;
                } else if (y >= this.e && y <= this.f) {
                    this.g = false;
                    if (!this.h) {
                        this.h = true;
                        bm.r(gd7Var);
                        bm.f3(gd7Var);
                    }
                    this.i = ((int) ((y + this.f) - (this.e + r11))) / 2;
                } else if (this.g || this.h) {
                    bm.r(gd7Var);
                    this.g = false;
                    this.h = false;
                }
            }
            if (T == -1 || this.b == T) {
                return;
            }
            this.b = T;
            hh9Var.S(G, !hh9Var.c0(T));
        }
    }

    @Override // tg9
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
            bm.r(this.l);
            this.k.m(false);
        }
        return z;
    }

    public final void d(int i, View view, boolean z) {
        if (this.c) {
            return;
        }
        this.b = -1;
        bm.r(this.l);
        this.g = false;
        this.h = false;
        hh9 hh9Var = this.k;
        if (!hh9Var.t(i)) {
            this.c = false;
            return;
        }
        hh9Var.m(true);
        hh9Var.S(view, z);
        this.c = true;
        this.b = i;
    }

    @Override // tg9
    public final void c(boolean z) {
    }
}
