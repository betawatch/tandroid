// default package

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Pair;
import java.io.FileNotFoundException;
import java.io.IOException;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class cf3 extends Handler {
    public final /* synthetic */ byte a = 0;
    public boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cf3(x67 x67Var, Looper looper) {
        super(looper);
        this.c = x67Var;
        this.b = false;
    }

    public final boolean a(Message message, q47 q47Var) {
        long min;
        df3 df3Var = (df3) message.obj;
        if (df3Var.b) {
            int i = df3Var.e + 1;
            df3Var.e = i;
            ((ef3) this.c).i.getClass();
            if (i <= 3) {
                hm6 hm6Var = new hm6(df3Var.a, q47Var.a, SystemClock.elapsedRealtime());
                hm6Var.d = q47Var.b;
                hm6Var.e = q47Var.c;
                hm6Var.f = SystemClock.elapsedRealtime() - df3Var.c;
                hm6Var.g = q47Var.d;
                im6 im6Var = new im6(hm6Var);
                ewe eweVar = ((ef3) this.c).i;
                int i2 = df3Var.e;
                eweVar.getClass();
                for (Throwable lo2Var = q47Var.getCause() instanceof IOException ? (IOException) q47Var.getCause() : new lo2(q47Var.getCause()); lo2Var != null; lo2Var = lo2Var.getCause()) {
                    if ((lo2Var instanceof md8) || (lo2Var instanceof FileNotFoundException) || (lo2Var instanceof ot5) || (lo2Var instanceof pm6) || ((lo2Var instanceof lb3) && ((lb3) lo2Var).a == 2008)) {
                        min = -9223372036854775807L;
                        break;
                    }
                }
                min = Math.min((i2 - 1) * 1000, 5000);
                if (min != -9223372036854775807L) {
                    synchronized (((ef3) this.c).o) {
                        br4 br4Var = ((ef3) this.c).y;
                        if (br4Var != null) {
                            ((sz5) br4Var.b).c(im6Var);
                        }
                    }
                    synchronized (this) {
                        if (this.b) {
                            return false;
                        }
                        sendMessageDelayed(Message.obtain(message), min);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final synchronized void b() {
        removeCallbacksAndMessages(null);
        this.b = true;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Object obj;
        im6 im6Var;
        switch (this.a) {
            case 0:
                df3 df3Var = (df3) message.obj;
                try {
                    int i = message.what;
                    if (i == 1) {
                        obj = ((ef3) this.c).k.n((bc4) df3Var.d);
                    } else {
                        if (i != 2) {
                            throw new RuntimeException();
                        }
                        ef3 ef3Var = (ef3) this.c;
                        p47 m = ef3Var.k.m(ef3Var.l, (ac4) df3Var.d);
                        synchronized (((ef3) this.c).o) {
                            try {
                                br4 br4Var = ((ef3) this.c).y;
                                if (br4Var != null && (im6Var = m.b) != null) {
                                    hm6 a = im6Var.a();
                                    a.a = df3Var.a;
                                    a.f = SystemClock.elapsedRealtime() - df3Var.c;
                                    ((sz5) br4Var.b).c(new im6(a));
                                }
                            } finally {
                            }
                        }
                    }
                } catch (q47 e) {
                    boolean a2 = a(message, e);
                    obj = e;
                    if (a2) {
                        return;
                    }
                } catch (Exception e2) {
                    v0e.h("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e2);
                    obj = e2;
                }
                ewe eweVar = ((ef3) this.c).i;
                long j = df3Var.a;
                eweVar.getClass();
                synchronized (this) {
                    if (!this.b) {
                        ((ef3) this.c).n.obtainMessage(message.what, Pair.create(df3Var.d, obj)).sendToTarget();
                    }
                }
                return;
            default:
                x67 x67Var = (x67) this.c;
                if (this.b) {
                    switch (message.what) {
                        case 1:
                            p97.B(message.getData());
                            return;
                        case 2:
                            x67Var.b((PlaybackStateCompat) message.obj);
                            return;
                        case 3:
                            x67Var.a((MediaMetadataCompat) message.obj);
                            return;
                        case 4:
                            return;
                        case 5:
                            return;
                        case 6:
                            return;
                        case 7:
                            p97.B((Bundle) message.obj);
                            return;
                        case 8:
                            x67Var.d();
                            return;
                        case 9:
                            ((Integer) message.obj).getClass();
                            return;
                        case 10:
                        default:
                            return;
                        case 11:
                            ((Boolean) message.obj).getClass();
                            return;
                        case 12:
                            ((Integer) message.obj).getClass();
                            return;
                    }
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cf3(ef3 ef3Var, Looper looper) {
        super(looper);
        this.c = ef3Var;
    }
}
