// default package

import android.os.SystemClock;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class gm {
    public final View a;
    public final Runnable b;
    public int c;
    public int d;
    public boolean e;
    public final short f;
    public final i83 g;
    public boolean h;
    public long i;
    public int j;

    /* JADX WARN: Type inference failed for: r2v1, types: [int, short] */
    public gm(View view, long j, i83 i83Var) {
        this.f = (short) 200;
        i83 i83Var2 = i83.f;
        this.a = view;
        this.f = (int) j;
        this.g = i83Var;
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
            float a = dff.a((elapsedRealtime - this.i) / j, 0.0f, 1.0f);
            if (elapsedRealtime - this.i >= 0) {
                int i2 = this.j;
                int i3 = this.d;
                i83 i83Var = this.g;
                if (i83Var == null) {
                    this.c = lq2.f(a, i2, i3);
                } else {
                    this.c = lq2.f(i83Var.getInterpolation(a), i2, i3);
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

    public gm(View view) {
        this.f = (short) 200;
        this.g = i83.f;
        this.a = view;
        this.e = true;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [int, short] */
    public gm(View view, long j, i83 i83Var, int i) {
        this.f = (short) 200;
        i83 i83Var2 = i83.f;
        this.a = view;
        this.f = (int) j;
        this.g = i83Var;
        this.e = true;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [int, short] */
    public gm(Runnable runnable, long j, i83 i83Var) {
        this.f = (short) 200;
        i83 i83Var2 = i83.f;
        this.b = runnable;
        this.f = (int) j;
        this.g = i83Var;
        this.e = true;
    }
}
