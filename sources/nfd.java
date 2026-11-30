// default package

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.IOException;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class nfd implements Continuation, fa6, dr2, uqe {
    public static final /* synthetic */ nfd b = new nfd(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ nfd(byte b2) {
        this.a = b2;
    }

    @Override // fa6
    public final void R(Object obj) {
        ((i25) obj).getClass();
    }

    @Override // uqe
    public final byte[] a(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // dr2
    public final Object b0(km2 km2Var) {
        switch (this.a) {
            case 2:
                synchronized (enf.class) {
                    enf.a(new plf());
                }
                return new jfe();
            default:
                return new ena((Context) km2Var.a(Context.class));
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
