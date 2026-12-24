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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class fg3 extends Handler {
    public final /* synthetic */ byte a = 0;
    public boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fg3(i87 i87Var, Looper looper) {
        super(looper);
        this.c = i87Var;
        this.b = false;
    }

    public final boolean a(Message message, c67 c67Var) {
        long min;
        gg3 gg3Var = (gg3) message.obj;
        if (gg3Var.b) {
            int i = gg3Var.e + 1;
            gg3Var.e = i;
            ((hg3) this.c).i.getClass();
            if (i <= 3) {
                qn6 qn6Var = new qn6(gg3Var.a, c67Var.a, SystemClock.elapsedRealtime());
                qn6Var.d = c67Var.b;
                qn6Var.e = c67Var.c;
                qn6Var.f = SystemClock.elapsedRealtime() - gg3Var.c;
                qn6Var.g = c67Var.d;
                rn6 rn6Var = new rn6(qn6Var);
                sye syeVar = ((hg3) this.c).i;
                int i2 = gg3Var.e;
                syeVar.getClass();
                for (Throwable np2Var = c67Var.getCause() instanceof IOException ? (IOException) c67Var.getCause() : new np2(c67Var.getCause()); np2Var != null; np2Var = np2Var.getCause()) {
                    if ((np2Var instanceof bf8) || (np2Var instanceof FileNotFoundException) || (np2Var instanceof vu5) || (np2Var instanceof yn6) || ((np2Var instanceof pc3) && ((pc3) np2Var).a == 2008)) {
                        min = -9223372036854775807L;
                        break;
                    }
                }
                min = Math.min((i2 - 1) * 1000, 5000);
                if (min != -9223372036854775807L) {
                    synchronized (((hg3) this.c).o) {
                        up4 up4Var = ((hg3) this.c).y;
                        if (up4Var != null) {
                            ((z06) up4Var.b).c(rn6Var);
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
        rn6 rn6Var;
        switch (this.a) {
            case 0:
                gg3 gg3Var = (gg3) message.obj;
                try {
                    int i = message.what;
                    if (i == 1) {
                        obj = ((hg3) this.c).k.o((hd4) gg3Var.d);
                    } else {
                        if (i != 2) {
                            throw new RuntimeException();
                        }
                        hg3 hg3Var = (hg3) this.c;
                        b67 m = hg3Var.k.m(hg3Var.l, (gd4) gg3Var.d);
                        synchronized (((hg3) this.c).o) {
                            try {
                                up4 up4Var = ((hg3) this.c).y;
                                if (up4Var != null && (rn6Var = m.b) != null) {
                                    qn6 a = rn6Var.a();
                                    a.a = gg3Var.a;
                                    a.f = SystemClock.elapsedRealtime() - gg3Var.c;
                                    ((z06) up4Var.b).c(new rn6(a));
                                }
                            } finally {
                            }
                        }
                    }
                } catch (c67 e) {
                    boolean a2 = a(message, e);
                    obj = e;
                    if (a2) {
                        return;
                    }
                } catch (Exception e2) {
                    j3e.h("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e2);
                    obj = e2;
                }
                sye syeVar = ((hg3) this.c).i;
                long j = gg3Var.a;
                syeVar.getClass();
                synchronized (this) {
                    if (!this.b) {
                        ((hg3) this.c).n.obtainMessage(message.what, Pair.create(gg3Var.d, obj)).sendToTarget();
                    }
                }
                return;
            default:
                i87 i87Var = (i87) this.c;
                if (this.b) {
                    switch (message.what) {
                        case 1:
                            bb7.C(message.getData());
                            return;
                        case 2:
                            i87Var.b((PlaybackStateCompat) message.obj);
                            return;
                        case 3:
                            i87Var.a((MediaMetadataCompat) message.obj);
                            return;
                        case 4:
                            return;
                        case 5:
                            return;
                        case 6:
                            return;
                        case 7:
                            bb7.C((Bundle) message.obj);
                            return;
                        case 8:
                            i87Var.d();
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
    public fg3(hg3 hg3Var, Looper looper) {
        super(looper);
        this.c = hg3Var;
    }
}
