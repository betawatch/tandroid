// default package

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.IOException;
import java.nio.ShortBuffer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class rhf implements m50, Continuation, kb6, ar2, xuh {
    public static final /* synthetic */ rhf b = new rhf(2);
    public final /* synthetic */ byte a;

    public /* synthetic */ rhf(byte b2) {
        this.a = b2;
    }

    public static void a(w9g w9gVar, boolean z) {
        at0 at0Var;
        fq9 fq9Var;
        n9g g = q9g.g(w9gVar);
        StringBuilder sb = new StringBuilder("widget ");
        sb.append(w9gVar.a);
        sb.append(": engine process died");
        dd8.q(z ? ", restarting" : "", sb);
        if (z && g != null && (fq9Var = g.y) != null) {
            if (!fq9Var.k0 || fq9Var.d0 == null) {
                return;
            }
            fq9Var.t0();
            fq9Var.s0();
            return;
        }
        if (!z || g == null || (at0Var = g.p) == null || !at0Var.J) {
            return;
        }
        at0Var.h();
        at0Var.g();
    }

    @Override // xuh
    public final byte[] b(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // m50
    public final void g(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i > i2) {
            qf6.j("Illegal use of UpsampleAudioResampler");
            return;
        }
        if (i3 != 1 && i3 != 2) {
            qf6.j(loa.k(i3, "Illegal use of UpsampleAudioResampler. Channels:"));
            return;
        }
        int remaining = shortBuffer.remaining() / i3;
        int ceil = ((int) Math.ceil((i2 / i) * remaining)) - remaining;
        float f = remaining;
        float f2 = f / f;
        float f3 = ceil;
        float f4 = f3 / f3;
        while (remaining > 0 && ceil > 0) {
            if (f2 >= f4) {
                shortBuffer2.put(shortBuffer.get());
                if (i3 == 2) {
                    shortBuffer2.put(shortBuffer.get());
                }
                remaining--;
                f2 = remaining / f;
            } else {
                shortBuffer2.put(shortBuffer2.get(shortBuffer2.position() - i3));
                if (i3 == 2) {
                    shortBuffer2.put(shortBuffer2.get(shortBuffer2.position() - i3));
                }
                ceil--;
                f4 = ceil / f3;
            }
        }
    }

    @Override // kb6
    public final void n(Object obj) {
        ((j55) obj).getClass();
    }

    @Override // ar2
    public final Object p0(hm2 hm2Var) {
        switch (this.a) {
            case 4:
                synchronized (eri.class) {
                    eri.a(new ppi());
                }
                return new ojh((byte) 0);
            default:
                return new yla((Context) hm2Var.b(Context.class));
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
