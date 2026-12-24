// default package

import android.os.SystemClock;
import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class fm {
    public final View a;
    public final Runnable b;
    public int c;
    public int d;
    public boolean e;
    public final short f;
    public final a73 g;
    public boolean h;
    public long i;
    public int j;

    /* JADX WARN: Type inference failed for: r2v1, types: [int, short] */
    public fm(View view, long j, a73 a73Var) {
        this.f = (short) 200;
        a73 a73Var2 = a73.f;
        this.a = view;
        this.f = (int) j;
        this.g = a73Var;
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
            float a = t7f.a((elapsedRealtime - this.i) / j, 0.0f, 1.0f);
            if (elapsedRealtime - this.i >= 0) {
                int i2 = this.j;
                int i3 = this.d;
                a73 a73Var = this.g;
                if (a73Var == null) {
                    this.c = fp2.f(a, i2, i3);
                } else {
                    this.c = fp2.f(a73Var.getInterpolation(a), i2, i3);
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
        this.g = a73.f;
        this.a = view;
        this.e = true;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [int, short] */
    public fm(View view, long j, a73 a73Var, int i) {
        this.f = (short) 200;
        a73 a73Var2 = a73.f;
        this.a = view;
        this.f = (int) j;
        this.g = a73Var;
        this.e = true;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [int, short] */
    public fm(Runnable runnable, long j, a73 a73Var) {
        this.f = (short) 200;
        a73 a73Var2 = a73.f;
        this.b = runnable;
        this.f = (int) j;
        this.g = a73Var;
        this.e = true;
    }
}
