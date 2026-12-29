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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class bd3 extends Handler {
    public final /* synthetic */ byte a = 0;
    public boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bd3(k27 k27Var, Looper looper) {
        super(looper);
        this.c = k27Var;
        this.b = false;
    }

    public final boolean a(Message message, e07 e07Var) {
        long min;
        cd3 cd3Var = (cd3) message.obj;
        if (cd3Var.b) {
            int i = cd3Var.e + 1;
            cd3Var.e = i;
            ((dd3) this.c).i.getClass();
            if (i <= 3) {
                hh6 hh6Var = new hh6(cd3Var.a, e07Var.a, SystemClock.elapsedRealtime());
                hh6Var.d = e07Var.b;
                hh6Var.e = e07Var.c;
                hh6Var.f = SystemClock.elapsedRealtime() - cd3Var.c;
                hh6Var.g = e07Var.d;
                ih6 ih6Var = new ih6(hh6Var);
                d8i d8iVar = ((dd3) this.c).i;
                int i2 = cd3Var.e;
                d8iVar.getClass();
                for (Throwable rm2Var = e07Var.getCause() instanceof IOException ? (IOException) e07Var.getCause() : new rm2(e07Var.getCause()); rm2Var != null; rm2Var = rm2Var.getCause()) {
                    if ((rm2Var instanceof u88) || (rm2Var instanceof FileNotFoundException) || (rm2Var instanceof zo5) || (rm2Var instanceof ph6) || ((rm2Var instanceof l93) && ((l93) rm2Var).a == 2008)) {
                        min = -9223372036854775807L;
                        break;
                    }
                }
                min = Math.min((i2 - 1) * 1000, 5000);
                if (min != -9223372036854775807L) {
                    synchronized (((dd3) this.c).o) {
                        be3 be3Var = ((dd3) this.c).y;
                        if (be3Var != null) {
                            ((dv5) be3Var.b).c(ih6Var);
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
        ih6 ih6Var;
        switch (this.a) {
            case 0:
                cd3 cd3Var = (cd3) message.obj;
                try {
                    int i = message.what;
                    if (i == 1) {
                        obj = ((dd3) this.c).k.r((m94) cd3Var.d);
                    } else {
                        if (i != 2) {
                            throw new RuntimeException();
                        }
                        dd3 dd3Var = (dd3) this.c;
                        d07 q = dd3Var.k.q(dd3Var.l, (l94) cd3Var.d);
                        synchronized (((dd3) this.c).o) {
                            try {
                                be3 be3Var = ((dd3) this.c).y;
                                if (be3Var != null && (ih6Var = q.b) != null) {
                                    hh6 a = ih6Var.a();
                                    a.a = cd3Var.a;
                                    a.f = SystemClock.elapsedRealtime() - cd3Var.c;
                                    ((dv5) be3Var.b).c(new ih6(a));
                                }
                            } finally {
                            }
                        }
                    }
                } catch (e07 e) {
                    boolean a2 = a(message, e);
                    obj = e;
                    if (a2) {
                        return;
                    }
                } catch (Exception e2) {
                    tgg.h("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e2);
                    obj = e2;
                }
                d8i d8iVar = ((dd3) this.c).i;
                long j = cd3Var.a;
                d8iVar.getClass();
                synchronized (this) {
                    if (!this.b) {
                        ((dd3) this.c).n.obtainMessage(message.what, Pair.create(cd3Var.d, obj)).sendToTarget();
                    }
                }
                return;
            default:
                k27 k27Var = (k27) this.c;
                if (this.b) {
                    switch (message.what) {
                        case 1:
                            d57.D(message.getData());
                            return;
                        case 2:
                            k27Var.b((PlaybackStateCompat) message.obj);
                            return;
                        case 3:
                            k27Var.a((MediaMetadataCompat) message.obj);
                            return;
                        case 4:
                            return;
                        case 5:
                            return;
                        case 6:
                            return;
                        case 7:
                            d57.D((Bundle) message.obj);
                            return;
                        case 8:
                            k27Var.d();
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
    public bd3(dd3 dd3Var, Looper looper) {
        super(looper);
        this.c = dd3Var;
    }
}
