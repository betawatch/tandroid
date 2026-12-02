// default package

import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class dd9 implements oc9 {
    public RecyclerView a;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public boolean h;
    public int i;
    public final cd9 k;
    public int b = -1;
    public final int j = gl.M(80.0f);
    public final f87 l = new f87(this, (byte) 16);

    public dd9(cd9 cd9Var) {
        this.k = cd9Var;
    }

    @Override // oc9
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        View F = recyclerView.F(motionEvent.getX(), motionEvent.getY());
        int S = F != null ? RecyclerView.S(F) : -1;
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        cd9 cd9Var = this.k;
        f87 f87Var = this.l;
        if (action == 1) {
            this.c = false;
            this.g = false;
            this.h = false;
            gl.r(f87Var);
            cd9Var.q(false);
            return;
        }
        if (action == 2) {
            if (this.j > -1) {
                if (y >= 0.0f && y <= this.d) {
                    this.h = false;
                    if (!this.g) {
                        this.g = true;
                        gl.r(f87Var);
                        gl.d3(f87Var);
                    }
                    this.i = ((int) (this.d - (y - 0.0f))) / 2;
                } else if (y >= this.e && y <= this.f) {
                    this.g = false;
                    if (!this.h) {
                        this.h = true;
                        gl.r(f87Var);
                        gl.d3(f87Var);
                    }
                    this.i = ((int) ((y + this.f) - (this.e + r11))) / 2;
                } else if (this.g || this.h) {
                    gl.r(f87Var);
                    this.g = false;
                    this.h = false;
                }
            }
            if (S == -1 || this.b == S) {
                return;
            }
            this.b = S;
            cd9Var.k0(F, !cd9Var.s0(S));
        }
    }

    @Override // oc9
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
            gl.r(this.l);
            this.k.q(false);
        }
        return z;
    }

    public final void d(int i, View view, boolean z) {
        if (this.c) {
            return;
        }
        this.b = -1;
        gl.r(this.l);
        this.g = false;
        this.h = false;
        cd9 cd9Var = this.k;
        if (!cd9Var.w(i)) {
            this.c = false;
            return;
        }
        cd9Var.q(true);
        cd9Var.k0(view, z);
        this.c = true;
        this.b = i;
    }

    @Override // oc9
    public final void c(boolean z) {
    }
}
