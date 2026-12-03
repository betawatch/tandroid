// default package

import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class td9 implements ed9 {
    public RecyclerView a;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public boolean h;
    public int i;
    public final sd9 k;
    public int b = -1;
    public final int j = pl.M(80.0f);
    public final a97 l = new a97(this, (byte) 16);

    public td9(sd9 sd9Var) {
        this.k = sd9Var;
    }

    @Override // ed9
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        View F = recyclerView.F(motionEvent.getX(), motionEvent.getY());
        int S = F != null ? RecyclerView.S(F) : -1;
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        sd9 sd9Var = this.k;
        a97 a97Var = this.l;
        if (action == 1) {
            this.c = false;
            this.g = false;
            this.h = false;
            pl.r(a97Var);
            sd9Var.q(false);
            return;
        }
        if (action == 2) {
            if (this.j > -1) {
                if (y >= 0.0f && y <= this.d) {
                    this.h = false;
                    if (!this.g) {
                        this.g = true;
                        pl.r(a97Var);
                        pl.e3(a97Var);
                    }
                    this.i = ((int) (this.d - (y - 0.0f))) / 2;
                } else if (y >= this.e && y <= this.f) {
                    this.g = false;
                    if (!this.h) {
                        this.h = true;
                        pl.r(a97Var);
                        pl.e3(a97Var);
                    }
                    this.i = ((int) ((y + this.f) - (this.e + r11))) / 2;
                } else if (this.g || this.h) {
                    pl.r(a97Var);
                    this.g = false;
                    this.h = false;
                }
            }
            if (S == -1 || this.b == S) {
                return;
            }
            this.b = S;
            sd9Var.k0(F, !sd9Var.s0(S));
        }
    }

    @Override // ed9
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
            pl.r(this.l);
            this.k.q(false);
        }
        return z;
    }

    public final void d(int i, View view, boolean z) {
        if (this.c) {
            return;
        }
        this.b = -1;
        pl.r(this.l);
        this.g = false;
        this.h = false;
        sd9 sd9Var = this.k;
        if (!sd9Var.v(i)) {
            this.c = false;
            return;
        }
        sd9Var.q(true);
        sd9Var.k0(view, z);
        this.c = true;
        this.b = i;
    }

    @Override // ed9
    public final void c(boolean z) {
    }
}
