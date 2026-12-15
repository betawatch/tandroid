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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class md3 extends Handler {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public md3(c17 c17Var, Looper looper) {
        super(looper);
        this.c = c17Var;
        this.b = false;
    }

    public final boolean a(Message message, uy6 uy6Var) {
        long min;
        nd3 nd3Var = (nd3) message.obj;
        if (nd3Var.b) {
            int i = nd3Var.e + 1;
            nd3Var.e = i;
            ((od3) this.c).i.getClass();
            if (i <= 3) {
                ah6 ah6Var = new ah6(nd3Var.a, uy6Var.a, SystemClock.elapsedRealtime());
                ah6Var.d = uy6Var.b;
                ah6Var.e = uy6Var.c;
                ah6Var.f = SystemClock.elapsedRealtime() - nd3Var.c;
                ah6Var.g = uy6Var.d;
                bh6 bh6Var = new bh6(ah6Var);
                yhf yhfVar = ((od3) this.c).i;
                int i2 = nd3Var.e;
                yhfVar.getClass();
                for (Throwable in2Var = uy6Var.getCause() instanceof IOException ? (IOException) uy6Var.getCause() : new in2(uy6Var.getCause()); in2Var != null; in2Var = in2Var.getCause()) {
                    if ((in2Var instanceof v68) || (in2Var instanceof FileNotFoundException) || (in2Var instanceof to5) || (in2Var instanceof ih6) || ((in2Var instanceof fa3) && ((fa3) in2Var).a == 2008)) {
                        min = -9223372036854775807L;
                        break;
                    }
                }
                min = Math.min((i2 - 1) * 1000, 5000);
                if (min != -9223372036854775807L) {
                    synchronized (((od3) this.c).o) {
                        xl4 xl4Var = ((od3) this.c).y;
                        if (xl4Var != null) {
                            ((vu5) xl4Var.b).c(bh6Var);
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
        bh6 bh6Var;
        switch (this.a) {
            case 0:
                nd3 nd3Var = (nd3) message.obj;
                try {
                    int i = message.what;
                    if (i == 1) {
                        obj = ((od3) this.c).k.r((a94) nd3Var.d);
                    } else {
                        if (i != 2) {
                            throw new RuntimeException();
                        }
                        od3 od3Var = (od3) this.c;
                        ty6 q = od3Var.k.q(od3Var.l, (z84) nd3Var.d);
                        synchronized (((od3) this.c).o) {
                            try {
                                xl4 xl4Var = ((od3) this.c).y;
                                if (xl4Var != null && (bh6Var = q.b) != null) {
                                    ah6 a = bh6Var.a();
                                    a.a = nd3Var.a;
                                    a.f = SystemClock.elapsedRealtime() - nd3Var.c;
                                    ((vu5) xl4Var.b).c(new bh6(a));
                                }
                            } finally {
                            }
                        }
                    }
                } catch (uy6 e) {
                    boolean a2 = a(message, e);
                    obj = e;
                    if (a2) {
                        return;
                    }
                } catch (Exception e2) {
                    jqd.g("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e2);
                    obj = e2;
                }
                yhf yhfVar = ((od3) this.c).i;
                long j = nd3Var.a;
                yhfVar.getClass();
                synchronized (this) {
                    if (!this.b) {
                        ((od3) this.c).n.obtainMessage(message.what, Pair.create(nd3Var.d, obj)).sendToTarget();
                    }
                }
                return;
            default:
                c17 c17Var = (c17) this.c;
                if (this.b) {
                    switch (message.what) {
                        case 1:
                            v37.D(message.getData());
                            return;
                        case 2:
                            c17Var.b((PlaybackStateCompat) message.obj);
                            return;
                        case 3:
                            c17Var.a((MediaMetadataCompat) message.obj);
                            return;
                        case 4:
                            return;
                        case 5:
                            return;
                        case 6:
                            return;
                        case 7:
                            v37.D((Bundle) message.obj);
                            return;
                        case 8:
                            c17Var.d();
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
    public md3(od3 od3Var, Looper looper) {
        super(looper);
        this.c = od3Var;
    }
}
