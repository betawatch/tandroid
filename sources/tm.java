// default package

import android.os.SystemClock;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class tm {
    public final View a;
    public final Runnable b;
    public int c;
    public int d;
    public boolean e;
    public final short f;
    public final q33 g;
    public boolean h;
    public long i;
    public int j;

    /* JADX WARN: Type inference failed for: r2v1, types: [int, short] */
    public tm(View view, long j, q33 q33Var) {
        this.f = (short) 200;
        q33 q33Var2 = q33.f;
        this.a = view;
        this.f = (int) j;
        this.g = q33Var;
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
            float a = s3i.a((elapsedRealtime - this.i) / j, 0.0f, 1.0f);
            if (elapsedRealtime - this.i >= 0) {
                int i2 = this.j;
                int i3 = this.d;
                q33 q33Var = this.g;
                if (q33Var == null) {
                    this.c = im2.f(a, i2, i3);
                } else {
                    this.c = im2.f(q33Var.getInterpolation(a), i2, i3);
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

    public tm(View view) {
        this.f = (short) 200;
        this.g = q33.f;
        this.a = view;
        this.e = true;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [int, short] */
    public tm(View view, long j, q33 q33Var, int i) {
        this.f = (short) 200;
        q33 q33Var2 = q33.f;
        this.a = view;
        this.f = (int) j;
        this.g = q33Var;
        this.e = true;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [int, short] */
    public tm(Runnable runnable, long j, q33 q33Var) {
        this.f = (short) 200;
        q33 q33Var2 = q33.f;
        this.b = runnable;
        this.f = (int) j;
        this.g = q33Var;
        this.e = true;
    }
}
