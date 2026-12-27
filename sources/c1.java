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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class c1 extends Handler {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(k77 k77Var) {
        super(Looper.getMainLooper());
        this.a = (byte) 6;
        this.b = k77Var;
    }

    private final void a(Message message) {
        vqh vqhVar;
        Pair pair = (Pair) message.obj;
        Object obj = pair.first;
        Object obj2 = pair.second;
        int i = message.what;
        if (i == 1) {
            zf3 zf3Var = (zf3) this.b;
            sa7 sa7Var = zf3Var.c;
            if (obj == zf3Var.z) {
                if (zf3Var.p == 2 || zf3Var.k()) {
                    zf3Var.z = null;
                    if (obj2 instanceof Exception) {
                        sa7Var.B((Exception) obj2, false);
                        return;
                    }
                    try {
                        zf3Var.b.v(((u57) obj2).a);
                        sa7Var.c = null;
                        HashSet hashSet = (HashSet) sa7Var.b;
                        t06 q = t06.q(hashSet);
                        hashSet.clear();
                        vv4 listIterator = q.listIterator(0);
                        while (listIterator.hasNext()) {
                            zf3 zf3Var2 = (zf3) listIterator.next();
                            if (zf3Var2.n()) {
                                zf3Var2.j(true);
                            }
                        }
                        return;
                    } catch (Exception e) {
                        sa7Var.B(e, true);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i == 2) {
            zf3 zf3Var3 = (zf3) this.b;
            if (obj == zf3Var3.x && zf3Var3.k()) {
                zf3Var3.x = null;
                synchronized (zf3Var3.o) {
                    zo4 zo4Var = zf3Var3.y;
                    zo4Var.getClass();
                    vqhVar = new vqh((byte) 21);
                    ((r06) zo4Var.b).g();
                    zf3Var3.y = null;
                }
                if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
                    zf3Var3.m((Throwable) obj2, false);
                    return;
                }
                try {
                    byte[] t = zf3Var3.b.t(zf3Var3.v, ((u57) obj2).a);
                    if (zf3Var3.w != null && t != null && t.length != 0) {
                        zf3Var3.w = t;
                    }
                    zf3Var3.p = (byte) 4;
                    zf3Var3.i(new oq2(vqhVar, (byte) 20));
                } catch (Exception | NoSuchMethodError e2) {
                    zf3Var3.m(e2, true);
                }
            }
        }
    }

    private final void b(Message message) {
        ga7 ga7Var;
        fa7 fa7Var;
        c1 c1Var;
        if (message.what == 1) {
            synchronized (((fa7) this.b).b) {
                ga7Var = (ga7) ((fa7) this.b).d.get();
                fa7Var = (fa7) this.b;
                c1Var = (c1) fa7Var.f;
            }
            if (ga7Var == null || fa7Var != ga7Var.b() || c1Var == null) {
                return;
            }
            ga7Var.e((ub7) message.obj);
            ((fa7) this.b).a(ga7Var, c1Var);
            ga7Var.e(null);
        }
    }

    private final void c(Message message) {
        ia7 ia7Var;
        fa7 fa7Var;
        c1 c1Var;
        if (message.what == 1) {
            synchronized (((fa7) this.b).b) {
                ia7Var = (ia7) ((fa7) this.b).d.get();
                fa7Var = (fa7) this.b;
                c1Var = (c1) fa7Var.f;
            }
            if (ia7Var == null || fa7Var != ia7Var.b() || c1Var == null) {
                return;
            }
            ia7Var.d((tb7) message.obj);
            ((fa7) this.b).b(ia7Var, c1Var);
            ia7Var.d(null);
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
                    ((zpe) this.b).run();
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
        tz tzVar;
        tz tzVar2 = null;
        tzVar2 = null;
        tzVar2 = null;
        tzVar2 = null;
        tzVar2 = null;
        tzVar2 = null;
        switch (this.a) {
            case 0:
                if (message.what == 1) {
                    ((d1) this.b).h = message.arg1;
                    ((d1) this.b).i = false;
                    return;
                }
                return;
            case 1:
                uz uzVar = (uz) this.b;
                int i = message.what;
                if (i == 1) {
                    tzVar = (tz) message.obj;
                    try {
                        uzVar.a.queueInputBuffer(tzVar.a, 0, tzVar.b, tzVar.d, tzVar.e);
                    } catch (RuntimeException e) {
                        AtomicReference atomicReference = uzVar.d;
                        while (!atomicReference.compareAndSet(null, e) && atomicReference.get() == null) {
                        }
                    }
                } else {
                    if (i != 2) {
                        if (i == 3) {
                            uzVar.e.e();
                        } else if (i != 4) {
                            AtomicReference atomicReference2 = uzVar.d;
                            IllegalStateException illegalStateException = new IllegalStateException(String.valueOf(i));
                            while (!atomicReference2.compareAndSet(null, illegalStateException) && atomicReference2.get() == null) {
                            }
                        } else {
                            try {
                                uzVar.a.setParameters((Bundle) message.obj);
                            } catch (RuntimeException e2) {
                                AtomicReference atomicReference3 = uzVar.d;
                                while (!atomicReference3.compareAndSet(null, e2) && atomicReference3.get() == null) {
                                }
                            }
                        }
                        if (tzVar2 == null) {
                            uz.b(tzVar2);
                            return;
                        }
                        return;
                    }
                    tzVar = (tz) message.obj;
                    int i2 = tzVar.a;
                    MediaCodec.CryptoInfo cryptoInfo = tzVar.c;
                    long j = tzVar.d;
                    int i3 = tzVar.e;
                    try {
                        if (Build.VERSION.SDK_INT >= 31) {
                            uzVar.a.queueSecureInputBuffer(i2, 0, cryptoInfo, j, i3);
                        } else {
                            synchronized (uz.n) {
                                uzVar.a.queueSecureInputBuffer(i2, 0, cryptoInfo, j, i3);
                            }
                        }
                    } catch (RuntimeException e3) {
                        AtomicReference atomicReference4 = uzVar.d;
                        while (!atomicReference4.compareAndSet(null, e3) && atomicReference4.get() == null) {
                        }
                    }
                }
                tzVar2 = tzVar;
                if (tzVar2 == null) {
                }
            case 2:
                a(message);
                return;
            case 3:
                byte[] bArr = (byte[]) message.obj;
                if (bArr != null) {
                    ArrayList arrayList = ((dg3) this.b).x;
                    int size = arrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList.get(i4);
                        i4++;
                        zf3 zf3Var = (zf3) obj;
                        zf3Var.p();
                        if (Arrays.equals(zf3Var.v, bArr)) {
                            if (message.what == 2 && zf3Var.p == 4) {
                                String str = ghe.a;
                                zf3Var.j(false);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                return;
            case 4:
                k45 k45Var = (k45) this.b;
                j45 j45Var = k45Var.g;
                int i5 = message.what;
                if (i5 == 1) {
                    j45Var.getClass();
                    return;
                }
                if (i5 == 2) {
                    k45Var.f.removeMessages(3);
                    k45Var.j = false;
                    k45Var.k = true;
                    j45Var.onLongPress(k45Var.n);
                    return;
                }
                if (i5 != 3) {
                    zwd.g(message, "Unknown message ");
                    return;
                }
                i45 i45Var = k45Var.h;
                if (i45Var != null) {
                    if (k45Var.i) {
                        k45Var.j = true;
                        return;
                    } else {
                        ((PhotoViewer) i45Var).g1(k45Var.n);
                        return;
                    }
                }
                return;
            case 5:
                l45 l45Var = (l45) this.b;
                m45 m45Var = l45Var.f;
                int i6 = message.what;
                if (i6 == 1) {
                    m45Var.onShowPress(l45Var.m);
                    return;
                }
                if (i6 == 2) {
                    l45Var.e.removeMessages(3);
                    l45Var.i = false;
                    l45Var.j = true;
                    m45Var.onLongPress(l45Var.m);
                    return;
                }
                if (i6 != 3) {
                    zwd.g(message, "Unknown message ");
                    return;
                }
                m45 m45Var2 = l45Var.g;
                if (m45Var2 != null) {
                    if (l45Var.h) {
                        l45Var.i = true;
                        return;
                    } else {
                        m45Var2.onSingleTapConfirmed(l45Var.m);
                        return;
                    }
                }
                return;
            case 6:
                int i7 = message.what;
                int i8 = message.arg1;
                Object obj2 = message.obj;
                Bundle peekData = message.peekData();
                SparseArray sparseArray = ((k77) this.b).j;
                mq9 mq9Var = (mq9) sparseArray.get(i8);
                if (mq9Var == null) {
                    Log.w("MR2Provider", "Pending callback not found for control request.");
                    return;
                }
                sparseArray.remove(i8);
                if (i7 == 3) {
                    mq9Var.b((Bundle) obj2);
                    return;
                } else {
                    if (i7 == 4) {
                        mq9.a(peekData != null ? peekData.getString("error") : null, (Bundle) obj2);
                        return;
                    }
                    return;
                }
            case 7:
                s77 s77Var = (s77) this.b;
                c1 c1Var = s77Var.Q;
                int i9 = message.what;
                if (i9 == 1) {
                    s77Var.e((List) message.obj);
                    return;
                }
                if (i9 == 2) {
                    if (s77Var.r.isEmpty()) {
                        s77Var.i(2);
                        c1Var.removeMessages(2);
                        c1Var.removeMessages(3);
                        c1Var.sendMessageDelayed(c1Var.obtainMessage(3), 15000L);
                        return;
                    }
                    return;
                }
                if (i9 == 3 && s77Var.r.isEmpty()) {
                    s77Var.i(3);
                    c1Var.removeMessages(2);
                    c1Var.removeMessages(3);
                    c1Var.removeMessages(1);
                    s77Var.f.h(s77Var.h);
                    return;
                }
                return;
            case 8:
                if (message.what == 1) {
                    o87 o87Var = (o87) this.b;
                    List list = (List) message.obj;
                    o87Var.J = SystemClock.uptimeMillis();
                    o87Var.s.clear();
                    o87Var.s.addAll(list);
                    o87Var.w.D();
                    return;
                }
                return;
            case 9:
                z87 z87Var = (z87) this.b;
                int i10 = message.what;
                if (i10 == 1) {
                    z87Var.n();
                    return;
                } else {
                    if (i10 != 2 || z87Var.Q == null) {
                        return;
                    }
                    z87Var.Q = null;
                    z87Var.o();
                    return;
                }
            case 10:
                e97 e97Var = (e97) this.b;
                int i11 = message.what;
                if (i11 != 1) {
                    if (i11 == 2) {
                        e97Var.b = false;
                        e97Var.f((j87) e97Var.h);
                        return;
                    }
                    return;
                }
                e97Var.c = false;
                fqh fqhVar = (fqh) e97Var.f;
                if (fqhVar != null) {
                    xw4 xw4Var = (xw4) e97Var.n;
                    pb5 pb5Var = (pb5) fqhVar.a;
                    k97 d = pb5Var.d(e97Var);
                    if (d != null) {
                        pb5Var.m(d, xw4Var);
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
                z97 z97Var = (z97) message.obj;
                ta7 ta7Var = (ta7) this.b;
                if (ta7Var.a0(z97Var)) {
                    y97 y97Var = z97Var.e;
                    y97Var.getClass();
                    y97Var.e();
                    ta7Var.k0(z97Var);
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
