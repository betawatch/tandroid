// default package

import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class uo9 implements fo9 {
    public RecyclerView a;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public boolean h;
    public int i;
    public final to9 k;
    public int b = -1;
    public final int j = an.M(80.0f);
    public final mj7 l = new mj7(this, (byte) 15);

    public uo9(to9 to9Var) {
        this.k = to9Var;
    }

    @Override // fo9
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        View H = recyclerView.H(motionEvent.getX(), motionEvent.getY());
        int U = H != null ? RecyclerView.U(H) : -1;
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        to9 to9Var = this.k;
        mj7 mj7Var = this.l;
        if (action == 1) {
            this.c = false;
            this.g = false;
            this.h = false;
            an.r(mj7Var);
            to9Var.e(false);
            return;
        }
        if (action == 2) {
            if (this.j > -1) {
                if (y >= 0.0f && y <= this.d) {
                    this.h = false;
                    if (!this.g) {
                        this.g = true;
                        an.r(mj7Var);
                        an.h3(mj7Var);
                    }
                    this.i = ((int) (this.d - (y - 0.0f))) / 2;
                } else if (y >= this.e && y <= this.f) {
                    this.g = false;
                    if (!this.h) {
                        this.h = true;
                        an.r(mj7Var);
                        an.h3(mj7Var);
                    }
                    this.i = ((int) ((y + this.f) - (this.e + r11))) / 2;
                } else if (this.g || this.h) {
                    an.r(mj7Var);
                    this.g = false;
                    this.h = false;
                }
            }
            if (U == -1 || this.b == U) {
                return;
            }
            this.b = U;
            to9Var.v(H, !to9Var.B(U));
        }
    }

    @Override // fo9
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
        to9 to9Var = this.k;
        if (!to9Var.m(i)) {
            this.c = false;
            return;
        }
        to9Var.e(true);
        to9Var.v(view, z);
        this.c = true;
        this.b = i;
    }

    @Override // fo9
    public final void c(boolean z) {
    }
}
