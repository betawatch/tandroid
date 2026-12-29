// default package

import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class gi9 implements rh9 {
    public RecyclerView a;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public boolean h;
    public int i;
    public final fi9 k;
    public int b = -1;
    public final int j = nm.M(80.0f);
    public final hw6 l = new hw6(this, (byte) 19);

    public gi9(fi9 fi9Var) {
        this.k = fi9Var;
    }

    @Override // rh9
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        View H = recyclerView.H(motionEvent.getX(), motionEvent.getY());
        int U = H != null ? RecyclerView.U(H) : -1;
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        fi9 fi9Var = this.k;
        hw6 hw6Var = this.l;
        if (action == 1) {
            this.c = false;
            this.g = false;
            this.h = false;
            nm.r(hw6Var);
            fi9Var.s(false);
            return;
        }
        if (action == 2) {
            if (this.j > -1) {
                if (y >= 0.0f && y <= this.d) {
                    this.h = false;
                    if (!this.g) {
                        this.g = true;
                        nm.r(hw6Var);
                        nm.h3(hw6Var);
                    }
                    this.i = ((int) (this.d - (y - 0.0f))) / 2;
                } else if (y >= this.e && y <= this.f) {
                    this.g = false;
                    if (!this.h) {
                        this.h = true;
                        nm.r(hw6Var);
                        nm.h3(hw6Var);
                    }
                    this.i = ((int) ((y + this.f) - (this.e + r11))) / 2;
                } else if (this.g || this.h) {
                    nm.r(hw6Var);
                    this.g = false;
                    this.h = false;
                }
            }
            if (U == -1 || this.b == U) {
                return;
            }
            this.b = U;
            fi9Var.m0(H, !fi9Var.K0(U));
        }
    }

    @Override // rh9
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
        fi9 fi9Var = this.k;
        if (!fi9Var.B(i)) {
            this.c = false;
            return;
        }
        fi9Var.s(true);
        fi9Var.m0(view, z);
        this.c = true;
        this.b = i;
    }

    @Override // rh9
    public final void c(boolean z) {
    }
}
