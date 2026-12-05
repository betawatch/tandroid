// default package

import android.os.SystemClock;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class tl {
    public final View a;
    public final Runnable b;
    public int c;
    public int d;
    public boolean e;
    public final short f;
    public final j63 g;
    public boolean h;
    public long i;
    public int j;

    /* JADX WARN: Type inference failed for: r2v1, types: [int, short] */
    public tl(View view, long j, j63 j63Var) {
        this.f = (short) 200;
        j63 j63Var2 = j63.f;
        this.a = view;
        this.f = (int) j;
        this.g = j63Var;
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
            float a = p1f.a((elapsedRealtime - this.i) / j, 0.0f, 1.0f);
            if (elapsedRealtime - this.i >= 0) {
                int i2 = this.j;
                int i3 = this.d;
                j63 j63Var = this.g;
                if (j63Var == null) {
                    this.c = mo2.f(a, i2, i3);
                } else {
                    this.c = mo2.f(j63Var.getInterpolation(a), i2, i3);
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

    public tl(View view) {
        this.f = (short) 200;
        this.g = j63.f;
        this.a = view;
        this.e = true;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [int, short] */
    public tl(View view, long j, j63 j63Var, int i) {
        this.f = (short) 200;
        j63 j63Var2 = j63.f;
        this.a = view;
        this.f = (int) j;
        this.g = j63Var;
        this.e = true;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [int, short] */
    public tl(Runnable runnable, long j, j63 j63Var) {
        this.f = (short) 200;
        j63 j63Var2 = j63.f;
        this.b = runnable;
        this.f = (int) j;
        this.g = j63Var;
        this.e = true;
    }
}
