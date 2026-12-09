// default package

import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class mg9 implements xf9 {
    public RecyclerView a;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public boolean h;
    public int i;
    public final lg9 k;
    public int b = -1;
    public final int j = bm.M(80.0f);
    public final va7 l = new va7(this, (byte) 16);

    public mg9(lg9 lg9Var) {
        this.k = lg9Var;
    }

    @Override // xf9
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        View F = recyclerView.F(motionEvent.getX(), motionEvent.getY());
        int S = F != null ? RecyclerView.S(F) : -1;
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        lg9 lg9Var = this.k;
        va7 va7Var = this.l;
        if (action == 1) {
            this.c = false;
            this.g = false;
            this.h = false;
            bm.r(va7Var);
            lg9Var.r(false);
            return;
        }
        if (action == 2) {
            if (this.j > -1) {
                if (y >= 0.0f && y <= this.d) {
                    this.h = false;
                    if (!this.g) {
                        this.g = true;
                        bm.r(va7Var);
                        bm.f3(va7Var);
                    }
                    this.i = ((int) (this.d - (y - 0.0f))) / 2;
                } else if (y >= this.e && y <= this.f) {
                    this.g = false;
                    if (!this.h) {
                        this.h = true;
                        bm.r(va7Var);
                        bm.f3(va7Var);
                    }
                    this.i = ((int) ((y + this.f) - (this.e + r11))) / 2;
                } else if (this.g || this.h) {
                    bm.r(va7Var);
                    this.g = false;
                    this.h = false;
                }
            }
            if (S == -1 || this.b == S) {
                return;
            }
            this.b = S;
            lg9Var.s0(F, !lg9Var.A0(S));
        }
    }

    @Override // xf9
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
            this.k.r(false);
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
        lg9 lg9Var = this.k;
        if (!lg9Var.D(i)) {
            this.c = false;
            return;
        }
        lg9Var.r(true);
        lg9Var.s0(view, z);
        this.c = true;
        this.b = i;
    }

    @Override // xf9
    public final void c(boolean z) {
    }
}
