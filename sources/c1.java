// default package

import android.media.MediaCodec;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.ui.PhotoViewer;
import org.webrtc.Logging;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class c1 extends Handler {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(c77 c77Var) {
        super(Looper.getMainLooper());
        this.a = (byte) 6;
        this.b = c77Var;
    }

    private final void a(Message message) {
        f6g f6gVar;
        Pair pair = (Pair) message.obj;
        Object obj = pair.first;
        Object obj2 = pair.second;
        int i = message.what;
        if (i == 1) {
            fg3 fg3Var = (fg3) this.b;
            la7 la7Var = fg3Var.c;
            if (obj == fg3Var.z) {
                if (fg3Var.p == 2 || fg3Var.k()) {
                    fg3Var.z = null;
                    if (obj2 instanceof Exception) {
                        la7Var.I((Exception) obj2, false);
                        return;
                    }
                    try {
                        fg3Var.b.t(((m57) obj2).a);
                        la7Var.c = null;
                        HashSet hashSet = (HashSet) la7Var.b;
                        x06 q = x06.q(hashSet);
                        hashSet.clear();
                        zv4 listIterator = q.listIterator(0);
                        while (listIterator.hasNext()) {
                            fg3 fg3Var2 = (fg3) listIterator.next();
                            if (fg3Var2.n()) {
                                fg3Var2.j(true);
                            }
                        }
                        return;
                    } catch (Exception e) {
                        la7Var.I(e, true);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i == 2) {
            fg3 fg3Var3 = (fg3) this.b;
            if (obj == fg3Var3.x && fg3Var3.k()) {
                fg3Var3.x = null;
                synchronized (fg3Var3.o) {
                    sp4 sp4Var = fg3Var3.y;
                    sp4Var.getClass();
                    f6gVar = new f6g((byte) 21);
                    ((v06) sp4Var.b).g();
                    fg3Var3.y = null;
                }
                if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
                    fg3Var3.m((Throwable) obj2, false);
                    return;
                }
                try {
                    byte[] r = fg3Var3.b.r(fg3Var3.v, ((m57) obj2).a);
                    if (fg3Var3.w != null && r != null && r.length != 0) {
                        fg3Var3.w = r;
                    }
                    fg3Var3.p = (byte) 4;
                    fg3Var3.i(new uq2(f6gVar, (byte) 20));
                } catch (Exception | NoSuchMethodError e2) {
                    fg3Var3.m(e2, true);
                }
            }
        }
    }

    private final void b(Message message) {
        z97 z97Var;
        y97 y97Var;
        c1 c1Var;
        if (message.what == 1) {
            synchronized (((y97) this.b).b) {
                z97Var = (z97) ((y97) this.b).d.get();
                y97Var = (y97) this.b;
                c1Var = (c1) y97Var.f;
            }
            if (z97Var == null || y97Var != z97Var.b() || c1Var == null) {
                return;
            }
            z97Var.e((nb7) message.obj);
            ((y97) this.b).a(z97Var, c1Var);
            z97Var.e(null);
        }
    }

    private final void c(Message message) {
        ba7 ba7Var;
        y97 y97Var;
        c1 c1Var;
        if (message.what == 1) {
            synchronized (((y97) this.b).b) {
                ba7Var = (ba7) ((y97) this.b).d.get();
                y97Var = (y97) this.b;
                c1Var = (c1) y97Var.f;
            }
            if (ba7Var == null || y97Var != ba7Var.b() || c1Var == null) {
                return;
            }
            ba7Var.d((mb7) message.obj);
            ((y97) this.b).b(ba7Var, c1Var);
            ba7Var.d(null);
        }
    }

    @Override // android.os.Handler
    public final void dispatchMessage(Message message) {
        switch (this.a) {
            case 14:
                try {
                    super.dispatchMessage(message);
                    return;
                } catch (Exception e) {
                    Logging.e("VoIPEglRenderer", "Exception on VoIPEglRenderer thread", e);
                    ((i5d) this.b).run();
                    throw e;
                }
            default:
                super.dispatchMessage(message);
                return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:149:? A[RETURN, SYNTHETIC] */
    @Override // android.os.Handler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void handleMessage(Message message) {
        vz vzVar;
        vz vzVar2 = null;
        vzVar2 = null;
        vzVar2 = null;
        vzVar2 = null;
        vzVar2 = null;
        vzVar2 = null;
        switch (this.a) {
            case 0:
                if (message.what == 1) {
                    ((d1) this.b).h = message.arg1;
                    ((d1) this.b).i = false;
                    return;
                }
                return;
            case 1:
                wz wzVar = (wz) this.b;
                int i = message.what;
                if (i == 1) {
                    vzVar = (vz) message.obj;
                    try {
                        wzVar.a.queueInputBuffer(vzVar.a, 0, vzVar.b, vzVar.d, vzVar.e);
                    } catch (RuntimeException e) {
                        AtomicReference atomicReference = wzVar.d;
                        while (!atomicReference.compareAndSet(null, e) && atomicReference.get() == null) {
                        }
                    }
                } else {
                    if (i != 2) {
                        if (i == 3) {
                            wzVar.e.e();
                        } else if (i != 4) {
                            AtomicReference atomicReference2 = wzVar.d;
                            IllegalStateException illegalStateException = new IllegalStateException(String.valueOf(i));
                            while (!atomicReference2.compareAndSet(null, illegalStateException) && atomicReference2.get() == null) {
                            }
                        } else {
                            try {
                                wzVar.a.setParameters((Bundle) message.obj);
                            } catch (RuntimeException e2) {
                                AtomicReference atomicReference3 = wzVar.d;
                                while (!atomicReference3.compareAndSet(null, e2) && atomicReference3.get() == null) {
                                }
                            }
                        }
                        if (vzVar2 == null) {
                            wz.b(vzVar2);
                            return;
                        }
                        return;
                    }
                    vzVar = (vz) message.obj;
                    int i2 = vzVar.a;
                    MediaCodec.CryptoInfo cryptoInfo = vzVar.c;
                    long j = vzVar.d;
                    int i3 = vzVar.e;
                    try {
                        if (Build.VERSION.SDK_INT >= 31) {
                            wzVar.a.queueSecureInputBuffer(i2, 0, cryptoInfo, j, i3);
                        } else {
                            synchronized (wz.n) {
                                wzVar.a.queueSecureInputBuffer(i2, 0, cryptoInfo, j, i3);
                            }
                        }
                    } catch (RuntimeException e3) {
                        AtomicReference atomicReference4 = wzVar.d;
                        while (!atomicReference4.compareAndSet(null, e3) && atomicReference4.get() == null) {
                        }
                    }
                }
                vzVar2 = vzVar;
                if (vzVar2 == null) {
                }
            case 2:
                a(message);
                return;
            case 3:
                byte[] bArr = (byte[]) message.obj;
                if (bArr != null) {
                    ArrayList arrayList = ((jg3) this.b).x;
                    int size = arrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList.get(i4);
                        i4++;
                        fg3 fg3Var = (fg3) obj;
                        fg3Var.p();
                        if (Arrays.equals(fg3Var.v, bArr)) {
                            if (message.what == 2 && fg3Var.p == 4) {
                                String str = swc.a;
                                fg3Var.j(false);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                return;
            case 4:
                n45 n45Var = (n45) this.b;
                m45 m45Var = n45Var.g;
                int i5 = message.what;
                if (i5 == 1) {
                    m45Var.getClass();
                    return;
                }
                if (i5 == 2) {
                    n45Var.f.removeMessages(3);
                    n45Var.j = false;
                    n45Var.k = true;
                    m45Var.onLongPress(n45Var.n);
                    return;
                }
                if (i5 != 3) {
                    qac.f(message, "Unknown message ");
                    return;
                }
                l45 l45Var = n45Var.h;
                if (l45Var != null) {
                    if (n45Var.i) {
                        n45Var.j = true;
                        return;
                    } else {
                        ((PhotoViewer) l45Var).g1(n45Var.n);
                        return;
                    }
                }
                return;
            case 5:
                o45 o45Var = (o45) this.b;
                p45 p45Var = o45Var.f;
                int i6 = message.what;
                if (i6 == 1) {
                    p45Var.onShowPress(o45Var.m);
                    return;
                }
                if (i6 == 2) {
                    o45Var.e.removeMessages(3);
                    o45Var.i = false;
                    o45Var.j = true;
                    p45Var.onLongPress(o45Var.m);
                    return;
                }
                if (i6 != 3) {
                    qac.f(message, "Unknown message ");
                    return;
                }
                p45 p45Var2 = o45Var.g;
                if (p45Var2 != null) {
                    if (o45Var.h) {
                        o45Var.i = true;
                        return;
                    } else {
                        p45Var2.onSingleTapConfirmed(o45Var.m);
                        return;
                    }
                }
                return;
            case 6:
                int i7 = message.what;
                int i8 = message.arg1;
                Object obj2 = message.obj;
                Bundle peekData = message.peekData();
                SparseArray sparseArray = ((c77) this.b).j;
                sp9 sp9Var = (sp9) sparseArray.get(i8);
                if (sp9Var == null) {
                    Log.w("MR2Provider", "Pending callback not found for control request.");
                    return;
                }
                sparseArray.remove(i8);
                if (i7 == 3) {
                    sp9Var.b((Bundle) obj2);
                    return;
                } else {
                    if (i7 == 4) {
                        sp9.a(peekData != null ? peekData.getString("error") : null, (Bundle) obj2);
                        return;
                    }
                    return;
                }
            case 7:
                k77 k77Var = (k77) this.b;
                c1 c1Var = k77Var.Q;
                int i9 = message.what;
                if (i9 == 1) {
                    k77Var.e((List) message.obj);
                    return;
                }
                if (i9 == 2) {
                    if (k77Var.r.isEmpty()) {
                        k77Var.i(2);
                        c1Var.removeMessages(2);
                        c1Var.removeMessages(3);
                        c1Var.sendMessageDelayed(c1Var.obtainMessage(3), 15000L);
                        return;
                    }
                    return;
                }
                if (i9 == 3 && k77Var.r.isEmpty()) {
                    k77Var.i(3);
                    c1Var.removeMessages(2);
                    c1Var.removeMessages(3);
                    c1Var.removeMessages(1);
                    k77Var.f.h(k77Var.h);
                    return;
                }
                return;
            case 8:
                if (message.what == 1) {
                    g87 g87Var = (g87) this.b;
                    List list = (List) message.obj;
                    g87Var.J = SystemClock.uptimeMillis();
                    g87Var.s.clear();
                    g87Var.s.addAll(list);
                    g87Var.w.D();
                    return;
                }
                return;
            case 9:
                r87 r87Var = (r87) this.b;
                int i10 = message.what;
                if (i10 == 1) {
                    r87Var.n();
                    return;
                } else {
                    if (i10 != 2 || r87Var.Q == null) {
                        return;
                    }
                    r87Var.Q = null;
                    r87Var.o();
                    return;
                }
            case 10:
                w87 w87Var = (w87) this.b;
                int i11 = message.what;
                if (i11 != 1) {
                    if (i11 == 2) {
                        w87Var.b = false;
                        w87Var.f((b87) w87Var.h);
                        return;
                    }
                    return;
                }
                w87Var.c = false;
                jo4 jo4Var = (jo4) w87Var.f;
                if (jo4Var != null) {
                    bx4 bx4Var = (bx4) w87Var.n;
                    sb5 sb5Var = (sb5) jo4Var.b;
                    d97 d = sb5Var.d(w87Var);
                    if (d != null) {
                        sb5Var.m(d, bx4Var);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                c(message);
                return;
            case 12:
                b(message);
                return;
            case 13:
                s97 s97Var = (s97) message.obj;
                ma7 ma7Var = (ma7) this.b;
                if (ma7Var.c0(s97Var)) {
                    r97 r97Var = s97Var.e;
                    r97Var.getClass();
                    r97Var.e();
                    ma7Var.n0(s97Var);
                    return;
                }
                return;
            default:
                super.handleMessage(message);
                return;
        }
    }

    public /* synthetic */ c1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c1(Object obj, Looper looper, byte b) {
        super(looper);
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c1(Looper looper, Object obj, byte b) {
        super(looper);
        this.a = b;
        this.b = obj;
    }
}
