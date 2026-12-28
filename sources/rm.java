// default package

import android.os.SystemClock;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class rm {
    public final View a;
    public final Runnable b;
    public int c;
    public int d;
    public boolean e;
    public final short f;
    public final h63 g;
    public boolean h;
    public long i;
    public int j;

    /* JADX WARN: Type inference failed for: r2v1, types: [int, short] */
    public rm(View view, long j, h63 h63Var) {
        this.f = (short) 200;
        h63 h63Var2 = h63.f;
        this.a = view;
        this.f = (int) j;
        this.g = h63Var;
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
            float a = trh.a((elapsedRealtime - this.i) / j, 0.0f, 1.0f);
            if (elapsedRealtime - this.i >= 0) {
                int i2 = this.j;
                int i3 = this.d;
                h63 h63Var = this.g;
                if (h63Var == null) {
                    this.c = ro2.f(a, i2, i3);
                } else {
                    this.c = ro2.f(h63Var.getInterpolation(a), i2, i3);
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

    public rm(View view) {
        this.f = (short) 200;
        this.g = h63.f;
        this.a = view;
        this.e = true;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [int, short] */
    public rm(View view, long j, h63 h63Var, int i) {
        this.f = (short) 200;
        h63 h63Var2 = h63.f;
        this.a = view;
        this.f = (int) j;
        this.g = h63Var;
        this.e = true;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [int, short] */
    public rm(Runnable runnable, long j, h63 h63Var) {
        this.f = (short) 200;
        h63 h63Var2 = h63.f;
        this.b = runnable;
        this.f = (int) j;
        this.g = h63Var;
        this.e = true;
    }
}
