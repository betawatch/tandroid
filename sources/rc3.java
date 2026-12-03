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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class rc3 extends Handler {
    public final /* synthetic */ byte a = 0;
    public boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rc3(vy6 vy6Var, Looper looper) {
        super(looper);
        this.c = vy6Var;
        this.b = false;
    }

    public final boolean a(Message message, nw6 nw6Var) {
        long min;
        sc3 sc3Var = (sc3) message.obj;
        if (sc3Var.b) {
            int i = sc3Var.e + 1;
            sc3Var.e = i;
            ((tc3) this.c).i.getClass();
            if (i <= 3) {
                je6 je6Var = new je6(sc3Var.a, nw6Var.a, SystemClock.elapsedRealtime());
                je6Var.d = nw6Var.b;
                je6Var.e = nw6Var.c;
                je6Var.f = SystemClock.elapsedRealtime() - sc3Var.c;
                je6Var.g = nw6Var.d;
                ke6 ke6Var = new ke6(je6Var);
                qdf qdfVar = ((tc3) this.c).i;
                int i2 = sc3Var.e;
                qdfVar.getClass();
                for (Throwable om2Var = nw6Var.getCause() instanceof IOException ? (IOException) nw6Var.getCause() : new om2(nw6Var.getCause()); om2Var != null; om2Var = om2Var.getCause()) {
                    if ((om2Var instanceof g38) || (om2Var instanceof FileNotFoundException) || (om2Var instanceof gm5) || (om2Var instanceof re6) || ((om2Var instanceof k93) && ((k93) om2Var).a == 2008)) {
                        min = -9223372036854775807L;
                        break;
                    }
                }
                min = Math.min((i2 - 1) * 1000, 5000);
                if (min != -9223372036854775807L) {
                    synchronized (((tc3) this.c).o) {
                        gj4 gj4Var = ((tc3) this.c).y;
                        if (gj4Var != null) {
                            ((hs5) gj4Var.b).c(ke6Var);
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
        ke6 ke6Var;
        switch (this.a) {
            case 0:
                sc3 sc3Var = (sc3) message.obj;
                try {
                    int i = message.what;
                    if (i == 1) {
                        obj = ((tc3) this.c).k.p((e84) sc3Var.d);
                    } else {
                        if (i != 2) {
                            throw new RuntimeException();
                        }
                        tc3 tc3Var = (tc3) this.c;
                        mw6 o = tc3Var.k.o(tc3Var.l, (d84) sc3Var.d);
                        synchronized (((tc3) this.c).o) {
                            try {
                                gj4 gj4Var = ((tc3) this.c).y;
                                if (gj4Var != null && (ke6Var = o.b) != null) {
                                    je6 a = ke6Var.a();
                                    a.a = sc3Var.a;
                                    a.f = SystemClock.elapsedRealtime() - sc3Var.c;
                                    ((hs5) gj4Var.b).c(new ke6(a));
                                }
                            } finally {
                            }
                        }
                    }
                } catch (nw6 e) {
                    boolean a2 = a(message, e);
                    obj = e;
                    if (a2) {
                        return;
                    }
                } catch (Exception e2) {
                    amd.g("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e2);
                    obj = e2;
                }
                qdf qdfVar = ((tc3) this.c).i;
                long j = sc3Var.a;
                qdfVar.getClass();
                synchronized (this) {
                    if (!this.b) {
                        ((tc3) this.c).n.obtainMessage(message.what, Pair.create(sc3Var.d, obj)).sendToTarget();
                    }
                }
                return;
            default:
                vy6 vy6Var = (vy6) this.c;
                if (this.b) {
                    switch (message.what) {
                        case 1:
                            p17.E(message.getData());
                            return;
                        case 2:
                            vy6Var.b((PlaybackStateCompat) message.obj);
                            return;
                        case 3:
                            vy6Var.a((MediaMetadataCompat) message.obj);
                            return;
                        case 4:
                            return;
                        case 5:
                            return;
                        case 6:
                            return;
                        case 7:
                            p17.E((Bundle) message.obj);
                            return;
                        case 8:
                            vy6Var.d();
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
    public rc3(tc3 tc3Var, Looper looper) {
        super(looper);
        this.c = tc3Var;
    }
}
