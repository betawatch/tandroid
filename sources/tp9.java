// default package

import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class tp9 implements ep9 {
    public RecyclerView a;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public boolean h;
    public int i;
    public final sp9 k;
    public int b = -1;
    public final int j = an.M(80.0f);
    public final ak7 l = new ak7(this, (byte) 15);

    public tp9(sp9 sp9Var) {
        this.k = sp9Var;
    }

    @Override // ep9
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        View H = recyclerView.H(motionEvent.getX(), motionEvent.getY());
        int U = H != null ? RecyclerView.U(H) : -1;
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        sp9 sp9Var = this.k;
        ak7 ak7Var = this.l;
        if (action == 1) {
            this.c = false;
            this.g = false;
            this.h = false;
            an.r(ak7Var);
            sp9Var.e(false);
            return;
        }
        if (action == 2) {
            if (this.j > -1) {
                if (y >= 0.0f && y <= this.d) {
                    this.h = false;
                    if (!this.g) {
                        this.g = true;
                        an.r(ak7Var);
                        an.h3(ak7Var);
                    }
                    this.i = ((int) (this.d - (y - 0.0f))) / 2;
                } else if (y >= this.e && y <= this.f) {
                    this.g = false;
                    if (!this.h) {
                        this.h = true;
                        an.r(ak7Var);
                        an.h3(ak7Var);
                    }
                    this.i = ((int) ((y + this.f) - (this.e + r11))) / 2;
                } else if (this.g || this.h) {
                    an.r(ak7Var);
                    this.g = false;
                    this.h = false;
                }
            }
            if (U == -1 || this.b == U) {
                return;
            }
            this.b = U;
            sp9Var.v(H, !sp9Var.B(U));
        }
    }

    @Override // ep9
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
            an.r(this.l);
            this.k.e(false);
        }
        return z;
    }

    public final void d(int i, View view, boolean z) {
        if (this.c) {
            return;
        }
        this.b = -1;
        an.r(this.l);
        this.g = false;
        this.h = false;
        sp9 sp9Var = this.k;
        if (!sp9Var.m(i)) {
            this.c = false;
            return;
        }
        sp9Var.e(true);
        sp9Var.v(view, z);
        this.c = true;
        this.b = i;
    }

    @Override // ep9
    public final void c(boolean z) {
    }
}
