// default package

import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class dg9 implements of9 {
    public RecyclerView a;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public boolean h;
    public int i;
    public final cg9 k;
    public int b = -1;
    public final int j = am.M(80.0f);
    public final ic7 l = new ic7(this, (byte) 15);

    public dg9(cg9 cg9Var) {
        this.k = cg9Var;
    }

    @Override // of9
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        View F = recyclerView.F(motionEvent.getX(), motionEvent.getY());
        int S = F != null ? RecyclerView.S(F) : -1;
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        cg9 cg9Var = this.k;
        ic7 ic7Var = this.l;
        if (action == 1) {
            this.c = false;
            this.g = false;
            this.h = false;
            am.r(ic7Var);
            cg9Var.q(false);
            return;
        }
        if (action == 2) {
            if (this.j > -1) {
                if (y >= 0.0f && y <= this.d) {
                    this.h = false;
                    if (!this.g) {
                        this.g = true;
                        am.r(ic7Var);
                        am.f3(ic7Var);
                    }
                    this.i = ((int) (this.d - (y - 0.0f))) / 2;
                } else if (y >= this.e && y <= this.f) {
                    this.g = false;
                    if (!this.h) {
                        this.h = true;
                        am.r(ic7Var);
                        am.f3(ic7Var);
                    }
                    this.i = ((int) ((y + this.f) - (this.e + r11))) / 2;
                } else if (this.g || this.h) {
                    am.r(ic7Var);
                    this.g = false;
                    this.h = false;
                }
            }
            if (S == -1 || this.b == S) {
                return;
            }
            this.b = S;
            cg9Var.r0(F, !cg9Var.A0(S));
        }
    }

    @Override // of9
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
            am.r(this.l);
            this.k.q(false);
        }
        return z;
    }

    public final void d(int i, View view, boolean z) {
        if (this.c) {
            return;
        }
        this.b = -1;
        am.r(this.l);
        this.g = false;
        this.h = false;
        cg9 cg9Var = this.k;
        if (!cg9Var.C(i)) {
            this.c = false;
            return;
        }
        cg9Var.q(true);
        cg9Var.r0(view, z);
        this.c = true;
        this.b = i;
    }

    @Override // of9
    public final void c(boolean z) {
    }
}
