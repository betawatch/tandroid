// default package

import android.os.Handler;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class as9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ is9 b;
    public final /* synthetic */ ls9 c;

    public /* synthetic */ as9(is9 is9Var, ls9 ls9Var, byte b) {
        this.a = b;
        this.b = is9Var;
        this.c = ls9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ss9 ss9Var;
        byte b = 2;
        switch (this.a) {
            case 0:
                is9 is9Var = this.b;
                as9 as9Var = new as9(is9Var, this.c, (byte) 3);
                Handler handler = is9Var.n;
                if (handler != null) {
                    handler.post(as9Var);
                    return;
                }
                return;
            case 1:
                is9 is9Var2 = this.b;
                as9 as9Var2 = new as9(is9Var2, this.c, b);
                Handler handler2 = is9Var2.n;
                if (handler2 != null) {
                    handler2.post(as9Var2);
                    return;
                }
                return;
            case 2:
                is9 is9Var3 = this.b;
                ls9 ls9Var = this.c;
                if (is9Var3.U && !is9Var3.Y && is9Var3.w == ls9Var) {
                    is9Var3.f();
                    if (is9Var3.f0 == 0) {
                        is9Var3.f0 = ls9Var.e;
                    }
                    is9Var3.j.b("common A/V start completed: segmentElapsedMs=" + is9.x(is9Var3.C0));
                    cu9 cu9Var = (cu9) is9Var3.k.b;
                    cu9Var.i.post(new nt9(cu9Var, b));
                    return;
                }
                return;
            default:
                is9 is9Var4 = this.b;
                ls9 ls9Var2 = this.c;
                if (!is9Var4.U || is9Var4.Y || is9Var4.w != ls9Var2 || is9Var4.z == null || (ss9Var = is9Var4.v) == null) {
                    return;
                }
                try {
                    long j = ls9Var2.F;
                    if (j <= 0) {
                        throw new IllegalArgumentException("Invalid recording time origin");
                    }
                    ss9Var.p = j;
                    ss9Var.Q = -1L;
                    ss9Var.R = 0L;
                    ss9Var.S = -1L;
                    ss9Var.q = Long.MAX_VALUE;
                    ss9Var.t0 = true;
                    is9Var4.j.b("common A/V start armed; waiting for next camera frame: segmentElapsedMs=" + is9.x(is9Var4.C0));
                    return;
                } catch (RuntimeException e) {
                    is9Var4.f();
                    is9Var4.M(e);
                    return;
                }
        }
    }
}
