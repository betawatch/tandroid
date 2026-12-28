// default package

import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class og9 implements zf9 {
    public RecyclerView a;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public boolean h;
    public int i;
    public final ng9 k;
    public int b = -1;
    public final int j = nm.M(80.0f);
    public final bv6 l = new bv6(this, (byte) 19);

    public og9(ng9 ng9Var) {
        this.k = ng9Var;
    }

    @Override // zf9
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        View H = recyclerView.H(motionEvent.getX(), motionEvent.getY());
        int U = H != null ? RecyclerView.U(H) : -1;
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        ng9 ng9Var = this.k;
        bv6 bv6Var = this.l;
        if (action == 1) {
            this.c = false;
            this.g = false;
            this.h = false;
            nm.r(bv6Var);
            ng9Var.s(false);
            return;
        }
        if (action == 2) {
            if (this.j > -1) {
                if (y >= 0.0f && y <= this.d) {
                    this.h = false;
                    if (!this.g) {
                        this.g = true;
                        nm.r(bv6Var);
                        nm.h3(bv6Var);
                    }
                    this.i = ((int) (this.d - (y - 0.0f))) / 2;
                } else if (y >= this.e && y <= this.f) {
                    this.g = false;
                    if (!this.h) {
                        this.h = true;
                        nm.r(bv6Var);
                        nm.h3(bv6Var);
                    }
                    this.i = ((int) ((y + this.f) - (this.e + r11))) / 2;
                } else if (this.g || this.h) {
                    nm.r(bv6Var);
                    this.g = false;
                    this.h = false;
                }
            }
            if (U == -1 || this.b == U) {
                return;
            }
            this.b = U;
            ng9Var.q0(H, !ng9Var.J0(U));
        }
    }

    @Override // zf9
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
            nm.r(this.l);
            this.k.s(false);
        }
        return z;
    }

    public final void d(int i, View view, boolean z) {
        if (this.c) {
            return;
        }
        this.b = -1;
        nm.r(this.l);
        this.g = false;
        this.h = false;
        ng9 ng9Var = this.k;
        if (!ng9Var.B(i)) {
            this.c = false;
            return;
        }
        ng9Var.s(true);
        ng9Var.q0(view, z);
        this.c = true;
        this.b = i;
    }

    @Override // zf9
    public final void c(boolean z) {
    }
}
