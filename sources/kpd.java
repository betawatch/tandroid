// default package

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.IOException;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class kpd implements Continuation, ef6, ct2, q0f {
    public static final /* synthetic */ kpd b = new kpd(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ kpd(byte b2) {
        this.a = b2;
    }

    @Override // ct2
    public final Object K(ko2 ko2Var) {
        switch (this.a) {
            case 2:
                synchronized (bxf.class) {
                    bxf.a(new mvf());
                }
                return new gpe();
            default:
                return new pua((Context) ko2Var.b(Context.class));
        }
    }

    @Override // q0f
    public final byte[] a(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // ef6
    public final void e(Object obj) {
        ((x65) obj).getClass();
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
