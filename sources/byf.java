// default package

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.IOException;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class byf implements Continuation, ue6, ps2, pjh {
    public static final /* synthetic */ byf b = new byf(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ byf(byte b2) {
        this.a = b2;
    }

    public static void b(lyf lyfVar, boolean z) {
        lt0 lt0Var;
        ku9 ku9Var;
        cyf g = fyf.g(lyfVar);
        StringBuilder sb = new StringBuilder("widget ");
        sb.append(lyfVar.a);
        sb.append(": engine process died");
        g59.r(z ? ", restarting" : "", sb);
        if (z && g != null && (ku9Var = g.y) != null) {
            if (!ku9Var.k0 || ku9Var.d0 == null) {
                return;
            }
            ku9Var.t0();
            ku9Var.s0();
            return;
        }
        if (!z || g == null || (lt0Var = g.p) == null || !lt0Var.J) {
            return;
        }
        lt0Var.i();
        lt0Var.g();
    }

    @Override // pjh
    public final byte[] a(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // ue6
    public final void q(Object obj) {
        ((d85) obj).getClass();
    }

    @Override // ps2
    public final Object r0(un2 un2Var) {
        switch (this.a) {
            case 3:
                synchronized (zfi.class) {
                    zfi.a(new kei());
                }
                return new g8h();
            default:
                return new zqa((Context) un2Var.b(Context.class));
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
