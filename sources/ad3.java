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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ad3 extends Handler {
    public final /* synthetic */ byte a = 0;
    public boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ad3(r07 r07Var, Looper looper) {
        super(looper);
        this.c = r07Var;
        this.b = false;
    }

    public final boolean a(Message message, iy6 iy6Var) {
        long min;
        bd3 bd3Var = (bd3) message.obj;
        if (bd3Var.b) {
            int i = bd3Var.e + 1;
            bd3Var.e = i;
            ((cd3) this.c).i.getClass();
            if (i <= 3) {
                dg6 dg6Var = new dg6(bd3Var.a, iy6Var.a, SystemClock.elapsedRealtime());
                dg6Var.d = iy6Var.b;
                dg6Var.e = iy6Var.c;
                dg6Var.f = SystemClock.elapsedRealtime() - bd3Var.c;
                dg6Var.g = iy6Var.d;
                eg6 eg6Var = new eg6(dg6Var);
                egf egfVar = ((cd3) this.c).i;
                int i2 = bd3Var.e;
                egfVar.getClass();
                for (Throwable wm2Var = iy6Var.getCause() instanceof IOException ? (IOException) iy6Var.getCause() : new wm2(iy6Var.getCause()); wm2Var != null; wm2Var = wm2Var.getCause()) {
                    if ((wm2Var instanceof c68) || (wm2Var instanceof FileNotFoundException) || (wm2Var instanceof xn5) || (wm2Var instanceof lg6) || ((wm2Var instanceof t93) && ((t93) wm2Var).a == 2008)) {
                        min = -9223372036854775807L;
                        break;
                    }
                }
                min = Math.min((i2 - 1) * 1000, 5000);
                if (min != -9223372036854775807L) {
                    synchronized (((cd3) this.c).o) {
                        so4 so4Var = ((cd3) this.c).y;
                        if (so4Var != null) {
                            ((zt5) so4Var.b).c(eg6Var);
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
        eg6 eg6Var;
        switch (this.a) {
            case 0:
                bd3 bd3Var = (bd3) message.obj;
                try {
                    int i = message.what;
                    if (i == 1) {
                        obj = ((cd3) this.c).k.p((l84) bd3Var.d);
                    } else {
                        if (i != 2) {
                            throw new RuntimeException();
                        }
                        cd3 cd3Var = (cd3) this.c;
                        hy6 o = cd3Var.k.o(cd3Var.l, (k84) bd3Var.d);
                        synchronized (((cd3) this.c).o) {
                            try {
                                so4 so4Var = ((cd3) this.c).y;
                                if (so4Var != null && (eg6Var = o.b) != null) {
                                    dg6 a = eg6Var.a();
                                    a.a = bd3Var.a;
                                    a.f = SystemClock.elapsedRealtime() - bd3Var.c;
                                    ((zt5) so4Var.b).c(new eg6(a));
                                }
                            } finally {
                            }
                        }
                    }
                } catch (iy6 e) {
                    boolean a2 = a(message, e);
                    obj = e;
                    if (a2) {
                        return;
                    }
                } catch (Exception e2) {
                    ood.g("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e2);
                    obj = e2;
                }
                egf egfVar = ((cd3) this.c).i;
                long j = bd3Var.a;
                egfVar.getClass();
                synchronized (this) {
                    if (!this.b) {
                        ((cd3) this.c).n.obtainMessage(message.what, Pair.create(bd3Var.d, obj)).sendToTarget();
                    }
                }
                return;
            default:
                r07 r07Var = (r07) this.c;
                if (this.b) {
                    switch (message.what) {
                        case 1:
                            j37.E(message.getData());
                            return;
                        case 2:
                            r07Var.b((PlaybackStateCompat) message.obj);
                            return;
                        case 3:
                            r07Var.a((MediaMetadataCompat) message.obj);
                            return;
                        case 4:
                            return;
                        case 5:
                            return;
                        case 6:
                            return;
                        case 7:
                            j37.E((Bundle) message.obj);
                            return;
                        case 8:
                            r07Var.d();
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
    public ad3(cd3 cd3Var, Looper looper) {
        super(looper);
        this.c = cd3Var;
    }
}
