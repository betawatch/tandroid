// default package

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.IOException;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class rgd implements Continuation, db6, wr2, xre {
    public static final /* synthetic */ rgd b = new rgd(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ rgd(byte b2) {
        this.a = b2;
    }

    @Override // wr2
    public final Object X(dn2 dn2Var) {
        switch (this.a) {
            case 2:
                synchronized (hof.class) {
                    hof.a(new smf());
                }
                return new nge();
            default:
                return new loa((Context) dn2Var.a(Context.class));
        }
    }

    @Override // db6
    public final void a(Object obj) {
        ((g35) obj).getClass();
    }

    @Override // xre
    public final byte[] b(int i, int i2, byte[] bArr) {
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
