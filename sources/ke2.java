// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ke2 implements go6 {
    public long a;
    public long b;
    public boolean c;
    public Object d;
    public Object e;

    public final void a(long j) {
        this.a = j;
        if (this.c) {
            ((peb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
        }
    }

    public final void b() {
        if (this.c) {
            return;
        }
        ((peb) this.d).getClass();
        this.b = SystemClock.elapsedRealtime();
        this.c = true;
    }

    @Override // go6
    public final void e(di8 di8Var) {
        if (this.c) {
            a(r());
        }
        this.e = di8Var;
    }

    @Override // go6
    public final di8 g() {
        return (di8) this.e;
    }

    @Override // go6
    public final long r() {
        long j = this.a;
        if (!this.c) {
            return j;
        }
        ((peb) this.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.b;
        return (((di8) this.e).a == 1.0f ? ojf.X(elapsedRealtime) : elapsedRealtime * r6.c) + j;
    }

    @Override // go6
    public final boolean t() {
        return false;
    }
}
