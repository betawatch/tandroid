// default package

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.IOException;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class qgd implements Continuation, db6, wr2, wre {
    public static final /* synthetic */ qgd b = new qgd(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ qgd(byte b2) {
        this.a = b2;
    }

    @Override // wr2
    public final Object X(dn2 dn2Var) {
        switch (this.a) {
            case 2:
                synchronized (gof.class) {
                    gof.a(new rmf());
                }
                return new mge();
            default:
                return new koa((Context) dn2Var.a(Context.class));
        }
    }

    @Override // db6
    public final void a(Object obj) {
        ((h35) obj).getClass();
    }

    @Override // wre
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
