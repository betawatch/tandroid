// default package

import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class jh9 implements ug9 {
    public RecyclerView a;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public boolean h;
    public int i;
    public final ih9 k;
    public int b = -1;
    public final int j = bm.M(80.0f);
    public final hd7 l = new hd7(this, (byte) 15);

    public jh9(ih9 ih9Var) {
        this.k = ih9Var;
    }

    @Override // ug9
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        View G = recyclerView.G(motionEvent.getX(), motionEvent.getY());
        int T = G != null ? RecyclerView.T(G) : -1;
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        ih9 ih9Var = this.k;
        hd7 hd7Var = this.l;
        if (action == 1) {
            this.c = false;
            this.g = false;
            this.h = false;
            bm.r(hd7Var);
            ih9Var.m(false);
            return;
        }
        if (action == 2) {
            if (this.j > -1) {
                if (y >= 0.0f && y <= this.d) {
                    this.h = false;
                    if (!this.g) {
                        this.g = true;
                        bm.r(hd7Var);
                        bm.f3(hd7Var);
                    }
                    this.i = ((int) (this.d - (y - 0.0f))) / 2;
                } else if (y >= this.e && y <= this.f) {
                    this.g = false;
                    if (!this.h) {
                        this.h = true;
                        bm.r(hd7Var);
                        bm.f3(hd7Var);
                    }
                    this.i = ((int) ((y + this.f) - (this.e + r11))) / 2;
                } else if (this.g || this.h) {
                    bm.r(hd7Var);
                    this.g = false;
                    this.h = false;
                }
            }
            if (T == -1 || this.b == T) {
                return;
            }
            this.b = T;
            ih9Var.S(G, !ih9Var.c0(T));
        }
    }

    @Override // ug9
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
        ih9 ih9Var = this.k;
        if (!ih9Var.t(i)) {
            this.c = false;
            return;
        }
        ih9Var.m(true);
        ih9Var.S(view, z);
        this.c = true;
        this.b = i;
    }

    @Override // ug9
    public final void c(boolean z) {
    }
}
