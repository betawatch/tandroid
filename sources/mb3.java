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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class mb3 extends Handler {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mb3(ny6 ny6Var, Looper looper) {
        super(looper);
        this.c = ny6Var;
        this.b = false;
    }

    public final boolean a(Message message, hw6 hw6Var) {
        long min;
        nb3 nb3Var = (nb3) message.obj;
        if (nb3Var.b) {
            int i = nb3Var.e + 1;
            nb3Var.e = i;
            ((ob3) this.c).i.getClass();
            if (i <= 3) {
                td6 td6Var = new td6(nb3Var.a, hw6Var.a, SystemClock.elapsedRealtime());
                td6Var.d = hw6Var.b;
                td6Var.e = hw6Var.c;
                td6Var.f = SystemClock.elapsedRealtime() - nb3Var.c;
                td6Var.g = hw6Var.d;
                ud6 ud6Var = new ud6(td6Var);
                rfi rfiVar = ((ob3) this.c).i;
                int i2 = nb3Var.e;
                rfiVar.getClass();
                for (Throwable el2Var = hw6Var.getCause() instanceof IOException ? (IOException) hw6Var.getCause() : new el2(hw6Var.getCause()); el2Var != null; el2Var = el2Var.getCause()) {
                    if ((el2Var instanceof k48) || (el2Var instanceof FileNotFoundException) || (el2Var instanceof vl5) || (el2Var instanceof be6) || ((el2Var instanceof w73) && ((w73) el2Var).a == 2008)) {
                        min = -9223372036854775807L;
                        break;
                    }
                }
                min = Math.min((i2 - 1) * 1000, 5000);
                if (min != -9223372036854775807L) {
                    synchronized (((ob3) this.c).o) {
                        lh3 lh3Var = ((ob3) this.c).y;
                        if (lh3Var != null) {
                            ((tr5) lh3Var.b).c(ud6Var);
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
        ud6 ud6Var;
        switch (this.a) {
            case 0:
                nb3 nb3Var = (nb3) message.obj;
                try {
                    int i = message.what;
                    if (i == 1) {
                        obj = ((ob3) this.c).k.r((l74) nb3Var.d);
                    } else {
                        if (i != 2) {
                            throw new RuntimeException();
                        }
                        ob3 ob3Var = (ob3) this.c;
                        gw6 q = ob3Var.k.q(ob3Var.l, (k74) nb3Var.d);
                        synchronized (((ob3) this.c).o) {
                            try {
                                lh3 lh3Var = ((ob3) this.c).y;
                                if (lh3Var != null && (ud6Var = q.b) != null) {
                                    td6 a = ud6Var.a();
                                    a.a = nb3Var.a;
                                    a.f = SystemClock.elapsedRealtime() - nb3Var.c;
                                    ((tr5) lh3Var.b).c(new ud6(a));
                                }
                            } finally {
                            }
                        }
                    }
                } catch (hw6 e) {
                    boolean a2 = a(message, e);
                    obj = e;
                    if (a2) {
                        return;
                    }
                } catch (Exception e2) {
                    log.h("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e2);
                    obj = e2;
                }
                rfi rfiVar = ((ob3) this.c).i;
                long j = nb3Var.a;
                rfiVar.getClass();
                synchronized (this) {
                    if (!this.b) {
                        ((ob3) this.c).n.obtainMessage(message.what, Pair.create(nb3Var.d, obj)).sendToTarget();
                    }
                }
                return;
            default:
                ny6 ny6Var = (ny6) this.c;
                if (this.b) {
                    switch (message.what) {
                        case 1:
                            f17.B(message.getData());
                            return;
                        case 2:
                            ny6Var.b((PlaybackStateCompat) message.obj);
                            return;
                        case 3:
                            ny6Var.a((MediaMetadataCompat) message.obj);
                            return;
                        case 4:
                            return;
                        case 5:
                            return;
                        case 6:
                            return;
                        case 7:
                            f17.B((Bundle) message.obj);
                            return;
                        case 8:
                            ny6Var.d();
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
    public mb3(ob3 ob3Var, Looper looper) {
        super(looper);
        this.c = ob3Var;
    }
}
