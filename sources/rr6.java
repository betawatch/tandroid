// default package

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.Surface;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class rr6 implements Handler.Callback {
    public final Handler a;
    public final /* synthetic */ sr6 b;

    public rr6(sr6 sr6Var, ar6 ar6Var) {
        this.b = sr6Var;
        Handler q = dkc.q(this);
        this.a = q;
        ar6Var.m(this, q);
    }

    public final void a(long j) {
        Surface surface;
        sr6 sr6Var = this.b;
        bec becVar = sr6Var.c1;
        if (this != sr6Var.Q1 || sr6Var.c0 == null) {
            return;
        }
        if (j == Long.MAX_VALUE) {
            sr6Var.M0 = true;
            return;
        }
        try {
            sr6Var.I0(j);
            foc focVar = sr6Var.L1;
            if (!focVar.equals(foc.d) && !focVar.equals(sr6Var.M1)) {
                sr6Var.M1 = focVar;
                becVar.v(focVar);
            }
            sr6Var.O0.e++;
            rmc rmcVar = sr6Var.f1;
            boolean z = rmcVar.e != 3;
            rmcVar.e = 3;
            rmcVar.k.getClass();
            rmcVar.g = dkc.T(SystemClock.elapsedRealtime());
            if (z && (surface = sr6Var.v1) != null) {
                becVar.t(surface);
                sr6Var.y1 = true;
            }
            sr6Var.n0(j);
        } catch (j84 e) {
            sr6Var.N0 = e;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            return false;
        }
        int i = message.arg1;
        int i2 = message.arg2;
        String str = dkc.a;
        a(((i & 4294967295L) << 32) | (i2 & 4294967295L));
        return true;
    }
}
