// default package

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.IOException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class b6f implements Continuation, xk6, dv2, trg {
    public static final /* synthetic */ b6f b = new b6f(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ b6f(byte b2) {
        this.a = b2;
    }

    public static void b(m6f m6fVar, boolean z) {
        ju0 ju0Var;
        t2a t2aVar;
        c6f g = g6f.g(m6fVar);
        StringBuilder sb = new StringBuilder("widget ");
        sb.append(m6fVar.a);
        sb.append(": engine process died");
        dd9.r(z ? ", restarting" : "", sb);
        if (z && g != null && (t2aVar = g.y) != null) {
            if (!t2aVar.k0 || t2aVar.d0 == null) {
                return;
            }
            t2aVar.t0();
            t2aVar.s0();
            return;
        }
        if (!z || g == null || (ju0Var = g.p) == null || !ju0Var.J) {
            return;
        }
        ju0Var.g();
        ju0Var.f();
    }

    @Override // trg
    public final byte[] a(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // xk6
    public final void i(Object obj) {
        ((ec5) obj).getClass();
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final /* synthetic */ Object then(Task task) {
        if (task.isSuccessful()) {
            return (Bundle) task.getResult();
        }
        if (Log.isLoggable("Rpc", 3)) {
            Log.d("Rpc", "Error making request: ".concat(String.valueOf(task.getException())));
        }
        throw new IOException("SERVICE_NOT_AVAILABLE", task.getException());
    }

    @Override // dv2
    public final Object x(iq2 iq2Var) {
        switch (this.a) {
            case 3:
                synchronized (coh.class) {
                    coh.a(new nmh());
                }
                return new jgg();
            default:
                return new y0b((Context) iq2Var.a(Context.class));
        }
    }
}
