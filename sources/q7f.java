// default package

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.IOException;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class q7f implements Continuation, zk6, ev2, itg {
    public static final /* synthetic */ q7f b = new q7f(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ q7f(byte b2) {
        this.a = b2;
    }

    public static void b(b8f b8fVar, boolean z) {
        ju0 ju0Var;
        s3a s3aVar;
        r7f g = v7f.g(b8fVar);
        StringBuilder sb = new StringBuilder("widget ");
        sb.append(b8fVar.a);
        sb.append(": engine process died");
        de9.r(z ? ", restarting" : "", sb);
        if (z && g != null && (s3aVar = g.y) != null) {
            if (!s3aVar.k0 || s3aVar.d0 == null) {
                return;
            }
            s3aVar.t0();
            s3aVar.s0();
            return;
        }
        if (!z || g == null || (ju0Var = g.p) == null || !ju0Var.J) {
            return;
        }
        ju0Var.g();
        ju0Var.f();
    }

    @Override // itg
    public final byte[] a(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // zk6
    public final void i(Object obj) {
        ((fc5) obj).getClass();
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

    @Override // ev2
    public final Object x(jq2 jq2Var) {
        switch (this.a) {
            case 3:
                synchronized (rph.class) {
                    rph.a(new coh());
                }
                return new yhg();
            default:
                return new x1b((Context) jq2Var.a(Context.class));
        }
    }
}
