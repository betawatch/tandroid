// default package

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.IOException;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class phd implements Continuation, wb6, js2, vse {
    public static final /* synthetic */ phd b = new phd(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ phd(byte b2) {
        this.a = b2;
    }

    @Override // wb6
    public final void R(Object obj) {
        ((a45) obj).getClass();
    }

    @Override // js2
    public final Object X(rn2 rn2Var) {
        switch (this.a) {
            case 2:
                synchronized (gpf.class) {
                    gpf.a(new rnf());
                }
                return new khe();
            default:
                return new zoa((Context) rn2Var.b(Context.class));
        }
    }

    @Override // vse
    public final byte[] a(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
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
