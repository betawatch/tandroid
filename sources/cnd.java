// default package

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.IOException;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class cnd implements Continuation, dl6, kv2, t8f {
    public static final /* synthetic */ cnd b = new cnd(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ cnd(byte b2) {
        this.a = b2;
    }

    public static void b(mnd mndVar, boolean z) {
        nu0 nu0Var;
        y2a y2aVar;
        dnd g = gnd.g(mndVar);
        StringBuilder sb = new StringBuilder("widget ");
        sb.append(mndVar.a);
        sb.append(": engine process died");
        hd9.r(z ? ", restarting" : "", sb);
        if (z && g != null && (y2aVar = g.y) != null) {
            if (!y2aVar.k0 || y2aVar.d0 == null) {
                return;
            }
            y2aVar.t0();
            y2aVar.s0();
            return;
        }
        if (!z || g == null || (nu0Var = g.p) == null || !nu0Var.J) {
            return;
        }
        nu0Var.g();
        nu0Var.f();
    }

    @Override // t8f
    public final byte[] a(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // dl6
    public final void c(Object obj) {
        ((ic5) obj).getClass();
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

    @Override // kv2
    public final Object w(pq2 pq2Var) {
        switch (this.a) {
            case 3:
                synchronized (c5g.class) {
                    c5g.a(new n3g());
                }
                return new jxe();
            default:
                return new f1b((Context) pq2Var.a(Context.class));
        }
    }
}
