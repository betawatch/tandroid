// default package

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.IOException;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class amd implements Continuation, qe6, et2, gxe {
    public static final /* synthetic */ amd b = new amd(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ amd(byte b2) {
        this.a = b2;
    }

    @Override // et2
    public final Object H(mo2 mo2Var) {
        switch (this.a) {
            case 2:
                synchronized (rtf.class) {
                    rtf.a(new csf());
                }
                return new wle();
            default:
                return new wsa((Context) mo2Var.a(Context.class));
        }
    }

    @Override // gxe
    public final byte[] a(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // qe6
    public final void b(Object obj) {
        ((n65) obj).getClass();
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
