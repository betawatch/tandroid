// default package

import android.os.SystemClock;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class en {
    public final View a;
    public final Runnable b;
    public int c;
    public int d;
    public boolean e;
    public final short f;
    public final d93 g;
    public boolean h;
    public long i;
    public int j;

    /* JADX WARN: Type inference failed for: r2v1, types: [int, short] */
    public en(View view, long j, d93 d93Var) {
        this.f = (short) 200;
        d93 d93Var2 = d93.f;
        this.a = view;
        this.f = (int) j;
        this.g = d93Var;
        this.e = true;
    }

    public final int a(int i, boolean z) {
        long j = this.f;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (z || j <= 0 || this.e) {
            this.d = i;
            this.c = i;
            this.h = false;
            this.e = false;
        } else if (this.d != i) {
            this.h = true;
            this.d = i;
            this.j = this.c;
            this.i = elapsedRealtime;
        }
        if (this.h) {
            float a = x0h.a((elapsedRealtime - this.i) / j, 0.0f, 1.0f);
            if (elapsedRealtime - this.i >= 0) {
                int i2 = this.j;
                int i3 = this.d;
                d93 d93Var = this.g;
                if (d93Var == null) {
                    this.c = gr2.f(a, i2, i3);
                } else {
                    this.c = gr2.f(d93Var.getInterpolation(a), i2, i3);
                }
            }
            if (a >= 1.0f) {
                this.h = false;
            } else {
                View view = this.a;
                if (view != null) {
                    view.invalidate();
                }
                Runnable runnable = this.b;
                if (runnable != null) {
                    runnable.run();
                }
            }
        }
        return this.c;
    }

    public en(View view) {
        this.f = (short) 200;
        this.g = d93.f;
        this.a = view;
        this.e = true;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [int, short] */
    public en(View view, long j, d93 d93Var, int i) {
        this.f = (short) 200;
        d93 d93Var2 = d93.f;
        this.a = view;
        this.f = (int) j;
        this.g = d93Var;
        this.e = true;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [int, short] */
    public en(Runnable runnable, long j, d93 d93Var) {
        this.f = (short) 200;
        d93 d93Var2 = d93.f;
        this.b = runnable;
        this.f = (int) j;
        this.g = d93Var;
        this.e = true;
    }
}
