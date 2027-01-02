// default package

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.IOException;
import java.nio.ShortBuffer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class qhf implements l50, Continuation, h96, eq2, quh {
    public static final /* synthetic */ qhf b = new qhf(2);
    public final /* synthetic */ byte a;

    public /* synthetic */ qhf(byte b2) {
        this.a = b2;
    }

    public static void a(r9g r9gVar, boolean z) {
        xs0 xs0Var;
        yl9 yl9Var;
        i9g g = l9g.g(r9gVar);
        StringBuilder sb = new StringBuilder("widget ");
        sb.append(r9gVar.a);
        sb.append(": engine process died");
        s98.q(z ? ", restarting" : "", sb);
        if (z && g != null && (yl9Var = g.y) != null) {
            if (!yl9Var.k0 || yl9Var.d0 == null) {
                return;
            }
            yl9Var.t0();
            yl9Var.s0();
            return;
        }
        if (!z || g == null || (xs0Var = g.p) == null || !xs0Var.J) {
            return;
        }
        xs0Var.g();
        xs0Var.f();
    }

    @Override // eq2
    public final Object G(ll2 ll2Var) {
        switch (this.a) {
            case 4:
                synchronized (xqi.class) {
                    xqi.a(new ipi());
                }
                return new hjh((byte) 0);
            default:
                return new dha((Context) ll2Var.b(Context.class));
        }
    }

    @Override // quh
    public final byte[] b(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // l50
    public final void g(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i > i2) {
            ld6.l("Illegal use of UpsampleAudioResampler");
            return;
        }
        if (i3 != 1 && i3 != 2) {
            ld6.l(dja.j(i3, "Illegal use of UpsampleAudioResampler. Channels:"));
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

    @Override // h96
    public final void l(Object obj) {
        ((n35) obj).getClass();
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
