// default package

import android.os.SystemClock;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class kl {
    public final View a;
    public final Runnable b;
    public int c;
    public int d;
    public boolean e;
    public final short f;
    public final t43 g;
    public boolean h;
    public long i;
    public int j;

    /* JADX WARN: Type inference failed for: r2v1, types: [int, short] */
    public kl(View view, long j, t43 t43Var) {
        this.f = (short) 200;
        t43 t43Var2 = t43.f;
        this.a = view;
        this.f = (int) j;
        this.g = t43Var;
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
            float a = bwe.a((elapsedRealtime - this.i) / j, 0.0f, 1.0f);
            if (elapsedRealtime - this.i >= 0) {
                int i2 = this.j;
                int i3 = this.d;
                t43 t43Var = this.g;
                if (t43Var == null) {
                    this.c = en2.f(a, i2, i3);
                } else {
                    this.c = en2.f(t43Var.getInterpolation(a), i2, i3);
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

    public kl(View view) {
        this.f = (short) 200;
        this.g = t43.f;
        this.a = view;
        this.e = true;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [int, short] */
    public kl(View view, long j, t43 t43Var, int i) {
        this.f = (short) 200;
        t43 t43Var2 = t43.f;
        this.a = view;
        this.f = (int) j;
        this.g = t43Var;
        this.e = true;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [int, short] */
    public kl(Runnable runnable, long j, t43 t43Var) {
        this.f = (short) 200;
        t43 t43Var2 = t43.f;
        this.b = runnable;
        this.f = (int) j;
        this.g = t43Var;
        this.e = true;
    }
}
