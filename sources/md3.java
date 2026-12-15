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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class md3 extends Handler {
    public final /* synthetic */ byte a = 0;
    public boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public md3(z07 z07Var, Looper looper) {
        super(looper);
        this.c = z07Var;
        this.b = false;
    }

    public final boolean a(Message message, ry6 ry6Var) {
        long min;
        nd3 nd3Var = (nd3) message.obj;
        if (nd3Var.b) {
            int i = nd3Var.e + 1;
            nd3Var.e = i;
            ((od3) this.c).i.getClass();
            if (i <= 3) {
                yg6 yg6Var = new yg6(nd3Var.a, ry6Var.a, SystemClock.elapsedRealtime());
                yg6Var.d = ry6Var.b;
                yg6Var.e = ry6Var.c;
                yg6Var.f = SystemClock.elapsedRealtime() - nd3Var.c;
                yg6Var.g = ry6Var.d;
                zg6 zg6Var = new zg6(yg6Var);
                ohf ohfVar = ((od3) this.c).i;
                int i2 = nd3Var.e;
                ohfVar.getClass();
                for (Throwable in2Var = ry6Var.getCause() instanceof IOException ? (IOException) ry6Var.getCause() : new in2(ry6Var.getCause()); in2Var != null; in2Var = in2Var.getCause()) {
                    if ((in2Var instanceof s68) || (in2Var instanceof FileNotFoundException) || (in2Var instanceof ro5) || (in2Var instanceof gh6) || ((in2Var instanceof fa3) && ((fa3) in2Var).a == 2008)) {
                        min = -9223372036854775807L;
                        break;
                    }
                }
                min = Math.min((i2 - 1) * 1000, 5000);
                if (min != -9223372036854775807L) {
                    synchronized (((od3) this.c).o) {
                        vl4 vl4Var = ((od3) this.c).y;
                        if (vl4Var != null) {
                            ((tu5) vl4Var.b).c(zg6Var);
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
        zg6 zg6Var;
        switch (this.a) {
            case 0:
                nd3 nd3Var = (nd3) message.obj;
                try {
                    int i = message.what;
                    if (i == 1) {
                        obj = ((od3) this.c).k.r((y84) nd3Var.d);
                    } else {
                        if (i != 2) {
                            throw new RuntimeException();
                        }
                        od3 od3Var = (od3) this.c;
                        qy6 q = od3Var.k.q(od3Var.l, (x84) nd3Var.d);
                        synchronized (((od3) this.c).o) {
                            try {
                                vl4 vl4Var = ((od3) this.c).y;
                                if (vl4Var != null && (zg6Var = q.b) != null) {
                                    yg6 a = zg6Var.a();
                                    a.a = nd3Var.a;
                                    a.f = SystemClock.elapsedRealtime() - nd3Var.c;
                                    ((tu5) vl4Var.b).c(new zg6(a));
                                }
                            } finally {
                            }
                        }
                    }
                } catch (ry6 e) {
                    boolean a2 = a(message, e);
                    obj = e;
                    if (a2) {
                        return;
                    }
                } catch (Exception e2) {
                    zpd.g("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e2);
                    obj = e2;
                }
                ohf ohfVar = ((od3) this.c).i;
                long j = nd3Var.a;
                ohfVar.getClass();
                synchronized (this) {
                    if (!this.b) {
                        ((od3) this.c).n.obtainMessage(message.what, Pair.create(nd3Var.d, obj)).sendToTarget();
                    }
                }
                return;
            default:
                z07 z07Var = (z07) this.c;
                if (this.b) {
                    switch (message.what) {
                        case 1:
                            s37.D(message.getData());
                            return;
                        case 2:
                            z07Var.b((PlaybackStateCompat) message.obj);
                            return;
                        case 3:
                            z07Var.a((MediaMetadataCompat) message.obj);
                            return;
                        case 4:
                            return;
                        case 5:
                            return;
                        case 6:
                            return;
                        case 7:
                            s37.D((Bundle) message.obj);
                            return;
                        case 8:
                            z07Var.d();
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
