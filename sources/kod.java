// default package

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.IOException;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class kod implements Continuation, fl6, mv2, caf {
    public static final /* synthetic */ kod b = new kod(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ kod(byte b2) {
        this.a = b2;
    }

    public static void b(wod wodVar, boolean z) {
        ou0 ou0Var;
        z3a z3aVar;
        lod g = ood.g(wodVar);
        StringBuilder sb = new StringBuilder("widget ");
        sb.append(wodVar.a);
        sb.append(": engine process died");
        dg9.s(z ? ", restarting" : "", sb);
        if (z && g != null && (z3aVar = g.y) != null) {
            if (!z3aVar.k0 || z3aVar.d0 == null) {
                return;
            }
            z3aVar.t0();
            z3aVar.s0();
            return;
        }
        if (!z || g == null || (ou0Var = g.p) == null || !ou0Var.J) {
            return;
        }
        ou0Var.g();
        ou0Var.f();
    }

    @Override // caf
    public final byte[] a(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // fl6
    public final void c(Object obj) {
        ((lc5) obj).getClass();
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

    @Override // mv2
    public final Object w(rq2 rq2Var) {
        switch (this.a) {
            case 3:
                synchronized (l6g.class) {
                    l6g.a(new w4g());
                }
                return new sye();
            default:
                return new f2b((Context) rq2Var.a(Context.class));
        }
    }
}
