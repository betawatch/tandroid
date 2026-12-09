// default package

import android.os.SystemClock;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class fm {
    public final View a;
    public final Runnable b;
    public int c;
    public int d;
    public boolean e;
    public final short f;
    public final t63 g;
    public boolean h;
    public long i;
    public int j;

    /* JADX WARN: Type inference failed for: r2v1, types: [int, short] */
    public fm(View view, long j, t63 t63Var) {
        this.f = (short) 200;
        t63 t63Var2 = t63.f;
        this.a = view;
        this.f = (int) j;
        this.g = t63Var;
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
            float a = r2f.a((elapsedRealtime - this.i) / j, 0.0f, 1.0f);
            if (elapsedRealtime - this.i >= 0) {
                int i2 = this.j;
                int i3 = this.d;
                t63 t63Var = this.g;
                if (t63Var == null) {
                    this.c = vo2.f(a, i2, i3);
                } else {
                    this.c = vo2.f(t63Var.getInterpolation(a), i2, i3);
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

    public fm(View view) {
        this.f = (short) 200;
        this.g = t63.f;
        this.a = view;
        this.e = true;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [int, short] */
    public fm(View view, long j, t63 t63Var, int i) {
        this.f = (short) 200;
        t63 t63Var2 = t63.f;
        this.a = view;
        this.f = (int) j;
        this.g = t63Var;
        this.e = true;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [int, short] */
    public fm(Runnable runnable, long j, t63 t63Var) {
        this.f = (short) 200;
        t63 t63Var2 = t63.f;
        this.b = runnable;
        this.f = (int) j;
        this.g = t63Var;
        this.e = true;
    }
}
