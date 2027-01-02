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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ha3 extends Handler {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ha3(fw6 fw6Var, Looper looper) {
        super(looper);
        this.c = fw6Var;
        this.b = false;
    }

    public final boolean a(Message message, zt6 zt6Var) {
        long min;
        ia3 ia3Var = (ia3) message.obj;
        if (ia3Var.b) {
            int i = ia3Var.e + 1;
            ia3Var.e = i;
            ((ja3) this.c).i.getClass();
            if (i <= 3) {
                rb6 rb6Var = new rb6(ia3Var.a, zt6Var.a, SystemClock.elapsedRealtime());
                rb6Var.d = zt6Var.b;
                rb6Var.e = zt6Var.c;
                rb6Var.f = SystemClock.elapsedRealtime() - ia3Var.c;
                rb6Var.g = zt6Var.d;
                sb6 sb6Var = new sb6(rb6Var);
                kfi kfiVar = ((ja3) this.c).i;
                int i2 = ia3Var.e;
                kfiVar.getClass();
                for (Throwable ik2Var = zt6Var.getCause() instanceof IOException ? (IOException) zt6Var.getCause() : new ik2(zt6Var.getCause()); ik2Var != null; ik2Var = ik2Var.getCause()) {
                    if ((ik2Var instanceof u18) || (ik2Var instanceof FileNotFoundException) || (ik2Var instanceof xj5) || (ik2Var instanceof zb6) || ((ik2Var instanceof s63) && ((s63) ik2Var).a == 2008)) {
                        min = -9223372036854775807L;
                        break;
                    }
                }
                min = Math.min((i2 - 1) * 1000, 5000);
                if (min != -9223372036854775807L) {
                    synchronized (((ja3) this.c).o) {
                        ya3 ya3Var = ((ja3) this.c).y;
                        if (ya3Var != null) {
                            ((vp5) ya3Var.b).c(sb6Var);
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
        sb6 sb6Var;
        switch (this.a) {
            case 0:
                ia3 ia3Var = (ia3) message.obj;
                try {
                    int i = message.what;
                    if (i == 1) {
                        obj = ((ja3) this.c).k.A((t54) ia3Var.d);
                    } else {
                        if (i != 2) {
                            throw new RuntimeException();
                        }
                        ja3 ja3Var = (ja3) this.c;
                        yt6 z = ja3Var.k.z(ja3Var.l, (s54) ia3Var.d);
                        synchronized (((ja3) this.c).o) {
                            try {
                                ya3 ya3Var = ((ja3) this.c).y;
                                if (ya3Var != null && (sb6Var = z.b) != null) {
                                    rb6 a = sb6Var.a();
                                    a.a = ia3Var.a;
                                    a.f = SystemClock.elapsedRealtime() - ia3Var.c;
                                    ((vp5) ya3Var.b).c(new sb6(a));
                                }
                            } finally {
                            }
                        }
                    }
                } catch (zt6 e) {
                    boolean a2 = a(message, e);
                    obj = e;
                    if (a2) {
                        return;
                    }
                } catch (Exception e2) {
                    dog.h("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e2);
                    obj = e2;
                }
                kfi kfiVar = ((ja3) this.c).i;
                long j = ia3Var.a;
                kfiVar.getClass();
                synchronized (this) {
                    if (!this.b) {
                        ((ja3) this.c).n.obtainMessage(message.what, Pair.create(ia3Var.d, obj)).sendToTarget();
                    }
                }
                return;
            default:
                fw6 fw6Var = (fw6) this.c;
                if (this.b) {
                    switch (message.what) {
                        case 1:
                            yy6.F(message.getData());
                            return;
                        case 2:
                            fw6Var.b((PlaybackStateCompat) message.obj);
                            return;
                        case 3:
                            fw6Var.a((MediaMetadataCompat) message.obj);
                            return;
                        case 4:
                            return;
                        case 5:
                            return;
                        case 6:
                            return;
                        case 7:
                            yy6.F((Bundle) message.obj);
                            return;
                        case 8:
                            fw6Var.d();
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
    public ha3(ja3 ja3Var, Looper looper) {
        super(looper);
        this.c = ja3Var;
    }
}
