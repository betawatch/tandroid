// default package

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.IOException;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class qhd implements Continuation, xb6, js2, wse {
    public static final /* synthetic */ qhd b = new qhd(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ qhd(byte b2) {
        this.a = b2;
    }

    @Override // xb6
    public final void R(Object obj) {
        ((b45) obj).getClass();
    }

    @Override // js2
    public final Object X(rn2 rn2Var) {
        switch (this.a) {
            case 2:
                synchronized (hpf.class) {
                    hpf.a(new snf());
                }
                return new lhe();
            default:
                return new apa((Context) rn2Var.b(Context.class));
        }
    }

    @Override // wse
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
