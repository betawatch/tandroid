// default package

import android.os.SystemClock;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ll {
    public final View a;
    public final Runnable b;
    public int c;
    public int d;
    public boolean e;
    public final short f;
    public final v43 g;
    public boolean h;
    public long i;
    public int j;

    /* JADX WARN: Type inference failed for: r2v1, types: [int, short] */
    public ll(View view, long j, v43 v43Var) {
        this.f = (short) 200;
        v43 v43Var2 = v43.f;
        this.a = view;
        this.f = (int) j;
        this.g = v43Var;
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
            float a = xxe.a((elapsedRealtime - this.i) / j, 0.0f, 1.0f);
            if (elapsedRealtime - this.i >= 0) {
                int i2 = this.j;
                int i3 = this.d;
                v43 v43Var = this.g;
                if (v43Var == null) {
                    this.c = fn2.f(a, i2, i3);
                } else {
                    this.c = fn2.f(v43Var.getInterpolation(a), i2, i3);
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

    public ll(View view) {
        this.f = (short) 200;
        this.g = v43.f;
        this.a = view;
        this.e = true;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [int, short] */
    public ll(View view, long j, v43 v43Var, int i) {
        this.f = (short) 200;
        v43 v43Var2 = v43.f;
        this.a = view;
        this.f = (int) j;
        this.g = v43Var;
        this.e = true;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [int, short] */
    public ll(Runnable runnable, long j, v43 v43Var) {
        this.f = (short) 200;
        v43 v43Var2 = v43.f;
        this.b = runnable;
        this.f = (int) j;
        this.g = v43Var;
        this.e = true;
    }
}
