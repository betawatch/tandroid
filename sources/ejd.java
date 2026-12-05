// default package

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.IOException;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class ejd implements Continuation, ic6, ks2, lue {
    public static final /* synthetic */ ejd b = new ejd(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ ejd(byte b2) {
        this.a = b2;
    }

    @Override // ks2
    public final Object X(rn2 rn2Var) {
        switch (this.a) {
            case 2:
                synchronized (vqf.class) {
                    vqf.a(new gpf());
                }
                return new aje();
            default:
                return new hqa((Context) rn2Var.a(Context.class));
        }
    }

    @Override // lue
    public final byte[] a(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // ic6
    public final void d(Object obj) {
        ((k45) obj).getClass();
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
