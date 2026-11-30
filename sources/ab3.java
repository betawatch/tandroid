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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ab3 extends Handler {
    public final /* synthetic */ byte a = 0;
    public boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ab3(cw6 cw6Var, Looper looper) {
        super(looper);
        this.c = cw6Var;
        this.b = false;
    }

    public final boolean a(Message message, tt6 tt6Var) {
        long min;
        bb3 bb3Var = (bb3) message.obj;
        if (bb3Var.b) {
            int i = bb3Var.e + 1;
            bb3Var.e = i;
            ((cb3) this.c).i.getClass();
            if (i <= 3) {
                mb6 mb6Var = new mb6(bb3Var.a, tt6Var.a, SystemClock.elapsedRealtime());
                mb6Var.d = tt6Var.b;
                mb6Var.e = tt6Var.c;
                mb6Var.f = SystemClock.elapsedRealtime() - bb3Var.c;
                mb6Var.g = tt6Var.d;
                nb6 nb6Var = new nb6(mb6Var);
                w9f w9fVar = ((cb3) this.c).i;
                int i2 = bb3Var.e;
                w9fVar.getClass();
                for (Throwable fl2Var = tt6Var.getCause() instanceof IOException ? (IOException) tt6Var.getCause() : new fl2(tt6Var.getCause()); fl2Var != null; fl2Var = fl2Var.getCause()) {
                    if ((fl2Var instanceof e08) || (fl2Var instanceof FileNotFoundException) || (fl2Var instanceof jj5) || (fl2Var instanceof ub6) || ((fl2Var instanceof t73) && ((t73) fl2Var).a == 2008)) {
                        min = -9223372036854775807L;
                        break;
                    }
                }
                min = Math.min((i2 - 1) * 1000, 5000);
                if (min != -9223372036854775807L) {
                    synchronized (((cb3) this.c).o) {
                        ui4 ui4Var = ((cb3) this.c).y;
                        if (ui4Var != null) {
                            ((lp5) ui4Var.b).c(nb6Var);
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
        nb6 nb6Var;
        switch (this.a) {
            case 0:
                bb3 bb3Var = (bb3) message.obj;
                try {
                    int i = message.what;
                    if (i == 1) {
                        obj = ((cb3) this.c).k.p((l64) bb3Var.d);
                    } else {
                        if (i != 2) {
                            throw new RuntimeException();
                        }
                        cb3 cb3Var = (cb3) this.c;
                        st6 o = cb3Var.k.o(cb3Var.l, (k64) bb3Var.d);
                        synchronized (((cb3) this.c).o) {
                            try {
                                ui4 ui4Var = ((cb3) this.c).y;
                                if (ui4Var != null && (nb6Var = o.b) != null) {
                                    mb6 a = nb6Var.a();
                                    a.a = bb3Var.a;
                                    a.f = SystemClock.elapsedRealtime() - bb3Var.c;
                                    ((lp5) ui4Var.b).c(new nb6(a));
                                }
                            } finally {
                            }
                        }
                    }
                } catch (tt6 e) {
                    boolean a2 = a(message, e);
                    obj = e;
                    if (a2) {
                        return;
                    }
                } catch (Exception e2) {
                    bid.g("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e2);
                    obj = e2;
                }
                w9f w9fVar = ((cb3) this.c).i;
                long j = bb3Var.a;
                w9fVar.getClass();
                synchronized (this) {
                    if (!this.b) {
                        ((cb3) this.c).n.obtainMessage(message.what, Pair.create(bb3Var.d, obj)).sendToTarget();
                    }
                }
                return;
            default:
                cw6 cw6Var = (cw6) this.c;
                if (this.b) {
                    switch (message.what) {
                        case 1:
                            vy6.D(message.getData());
                            return;
                        case 2:
                            cw6Var.b((PlaybackStateCompat) message.obj);
                            return;
                        case 3:
                            cw6Var.a((MediaMetadataCompat) message.obj);
                            return;
                        case 4:
                            return;
                        case 5:
                            return;
                        case 6:
                            return;
                        case 7:
                            vy6.D((Bundle) message.obj);
                            return;
                        case 8:
                            cw6Var.d();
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
    public ab3(cb3 cb3Var, Looper looper) {
        super(looper);
        this.c = cb3Var;
    }
}
