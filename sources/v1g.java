// default package

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.IOException;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class v1g implements Continuation, ye6, qs2, jnh {
    public static final /* synthetic */ v1g b = new v1g(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ v1g(byte b2) {
        this.a = b2;
    }

    public static void b(f2g f2gVar, boolean z) {
        lt0 lt0Var;
        ew9 ew9Var;
        w1g g = z1g.g(f2gVar);
        StringBuilder sb = new StringBuilder("widget ");
        sb.append(f2gVar.a);
        sb.append(": engine process died");
        y69.r(z ? ", restarting" : "", sb);
        if (z && g != null && (ew9Var = g.y) != null) {
            if (!ew9Var.k0 || ew9Var.d0 == null) {
                return;
            }
            ew9Var.t0();
            ew9Var.s0();
            return;
        }
        if (!z || g == null || (lt0Var = g.p) == null || !lt0Var.J) {
            return;
        }
        lt0Var.i();
        lt0Var.g();
    }

    @Override // jnh
    public final byte[] a(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // ye6
    public final void q(Object obj) {
        ((e85) obj).getClass();
    }

    @Override // qs2
    public final Object q0(vn2 vn2Var) {
        switch (this.a) {
            case 3:
                synchronized (tji.class) {
                    tji.a(new eii());
                }
                return new ach();
            default:
                return new ssa((Context) vn2Var.b(Context.class));
        }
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
}
