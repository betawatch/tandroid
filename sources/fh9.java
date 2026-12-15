// default package

import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class fh9 implements qg9 {
    public RecyclerView a;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public boolean h;
    public int i;
    public final eh9 k;
    public int b = -1;
    public final int j = bm.M(80.0f);
    public final dd7 l = new dd7(this, (byte) 15);

    public fh9(eh9 eh9Var) {
        this.k = eh9Var;
    }

    @Override // qg9
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        View G = recyclerView.G(motionEvent.getX(), motionEvent.getY());
        int T = G != null ? RecyclerView.T(G) : -1;
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        eh9 eh9Var = this.k;
        dd7 dd7Var = this.l;
        if (action == 1) {
            this.c = false;
            this.g = false;
            this.h = false;
            bm.r(dd7Var);
            eh9Var.m(false);
            return;
        }
        if (action == 2) {
            if (this.j > -1) {
                if (y >= 0.0f && y <= this.d) {
                    this.h = false;
                    if (!this.g) {
                        this.g = true;
                        bm.r(dd7Var);
                        bm.f3(dd7Var);
                    }
                    this.i = ((int) (this.d - (y - 0.0f))) / 2;
                } else if (y >= this.e && y <= this.f) {
                    this.g = false;
                    if (!this.h) {
                        this.h = true;
                        bm.r(dd7Var);
                        bm.f3(dd7Var);
                    }
                    this.i = ((int) ((y + this.f) - (this.e + r11))) / 2;
                } else if (this.g || this.h) {
                    bm.r(dd7Var);
                    this.g = false;
                    this.h = false;
                }
            }
            if (T == -1 || this.b == T) {
                return;
            }
            this.b = T;
            eh9Var.S(G, !eh9Var.c0(T));
        }
    }

    @Override // qg9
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
        eh9 eh9Var = this.k;
        if (!eh9Var.t(i)) {
            this.c = false;
            return;
        }
        eh9Var.m(true);
        eh9Var.S(view, z);
        this.c = true;
        this.b = i;
    }

    @Override // qg9
    public final void c(boolean z) {
    }
}
