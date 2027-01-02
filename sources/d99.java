// default package

import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class d99 implements o89 {
    public RecyclerView a;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public boolean h;
    public int i;
    public final c99 k;
    public int b = -1;
    public final int j = pm.M(80.0f);
    public final ci6 l = new ci6(this, (byte) 22);

    public d99(c99 c99Var) {
        this.k = c99Var;
    }

    @Override // o89
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        View H = recyclerView.H(motionEvent.getX(), motionEvent.getY());
        int U = H != null ? RecyclerView.U(H) : -1;
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        c99 c99Var = this.k;
        ci6 ci6Var = this.l;
        if (action == 1) {
            this.c = false;
            this.g = false;
            this.h = false;
            pm.r(ci6Var);
            c99Var.t(false);
            return;
        }
        if (action == 2) {
            if (this.j > -1) {
                if (y >= 0.0f && y <= this.d) {
                    this.h = false;
                    if (!this.g) {
                        this.g = true;
                        pm.r(ci6Var);
                        pm.h3(ci6Var);
                    }
                    this.i = ((int) (this.d - (y - 0.0f))) / 2;
                } else if (y >= this.e && y <= this.f) {
                    this.g = false;
                    if (!this.h) {
                        this.h = true;
                        pm.r(ci6Var);
                        pm.h3(ci6Var);
                    }
                    this.i = ((int) ((y + this.f) - (this.e + r11))) / 2;
                } else if (this.g || this.h) {
                    pm.r(ci6Var);
                    this.g = false;
                    this.h = false;
                }
            }
            if (U == -1 || this.b == U) {
                return;
            }
            this.b = U;
            c99Var.V0(H, !c99Var.c1(U));
        }
    }

    @Override // o89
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
            pm.r(this.l);
            this.k.t(false);
        }
        return z;
    }

    public final void d(int i, View view, boolean z) {
        if (this.c) {
            return;
        }
        this.b = -1;
        pm.r(this.l);
        this.g = false;
        this.h = false;
        c99 c99Var = this.k;
        if (!c99Var.w(i)) {
            this.c = false;
            return;
        }
        c99Var.t(true);
        c99Var.V0(view, z);
        this.c = true;
        this.b = i;
    }

    @Override // o89
    public final void c(boolean z) {
    }
}
