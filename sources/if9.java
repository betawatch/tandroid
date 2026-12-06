// default package

import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class if9 implements te9 {
    public RecyclerView a;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public boolean h;
    public int i;
    public final hf9 k;
    public int b = -1;
    public final int j = ul.M(80.0f);
    public final q97 l = new q97(this, (byte) 16);

    public if9(hf9 hf9Var) {
        this.k = hf9Var;
    }

    @Override // te9
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        View F = recyclerView.F(motionEvent.getX(), motionEvent.getY());
        int S = F != null ? RecyclerView.S(F) : -1;
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        hf9 hf9Var = this.k;
        q97 q97Var = this.l;
        if (action == 1) {
            this.c = false;
            this.g = false;
            this.h = false;
            ul.r(q97Var);
            hf9Var.r(false);
            return;
        }
        if (action == 2) {
            if (this.j > -1) {
                if (y >= 0.0f && y <= this.d) {
                    this.h = false;
                    if (!this.g) {
                        this.g = true;
                        ul.r(q97Var);
                        ul.e3(q97Var);
                    }
                    this.i = ((int) (this.d - (y - 0.0f))) / 2;
                } else if (y >= this.e && y <= this.f) {
                    this.g = false;
                    if (!this.h) {
                        this.h = true;
                        ul.r(q97Var);
                        ul.e3(q97Var);
                    }
                    this.i = ((int) ((y + this.f) - (this.e + r11))) / 2;
                } else if (this.g || this.h) {
                    ul.r(q97Var);
                    this.g = false;
                    this.h = false;
                }
            }
            if (S == -1 || this.b == S) {
                return;
            }
            this.b = S;
            hf9Var.s0(F, !hf9Var.B0(S));
        }
    }

    @Override // te9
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
            ul.r(this.l);
            this.k.r(false);
        }
        return z;
    }

    public final void d(int i, View view, boolean z) {
        if (this.c) {
            return;
        }
        this.b = -1;
        ul.r(this.l);
        this.g = false;
        this.h = false;
        hf9 hf9Var = this.k;
        if (!hf9Var.D(i)) {
            this.c = false;
            return;
        }
        hf9Var.r(true);
        hf9Var.s0(view, z);
        this.c = true;
        this.b = i;
    }

    @Override // te9
    public final void c(boolean z) {
    }
}
