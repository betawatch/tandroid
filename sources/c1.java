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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class c1 extends Handler {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(f67 f67Var) {
        super(Looper.getMainLooper());
        this.a = (byte) 6;
        this.b = f67Var;
    }

    private final void a(Message message) {
        c5g c5gVar;
        Pair pair = (Pair) message.obj;
        Object obj = pair.first;
        Object obj2 = pair.second;
        int i = message.what;
        if (i == 1) {
            ef3 ef3Var = (ef3) this.b;
            yk2 yk2Var = ef3Var.c;
            if (obj == ef3Var.z) {
                if (ef3Var.p == 2 || ef3Var.k()) {
                    ef3Var.z = null;
                    if (obj2 instanceof Exception) {
                        yk2Var.X((Exception) obj2, false);
                        return;
                    }
                    try {
                        ef3Var.b.u(((p47) obj2).a);
                        yk2Var.c = null;
                        HashSet hashSet = (HashSet) yk2Var.b;
                        uz5 q = uz5.q(hashSet);
                        hashSet.clear();
                        xu4 listIterator = q.listIterator(0);
                        while (listIterator.hasNext()) {
                            ef3 ef3Var2 = (ef3) listIterator.next();
                            if (ef3Var2.n()) {
                                ef3Var2.j(true);
                            }
                        }
                        return;
                    } catch (Exception e) {
                        yk2Var.X(e, true);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i == 2) {
            ef3 ef3Var3 = (ef3) this.b;
            if (obj == ef3Var3.x && ef3Var3.k()) {
                ef3Var3.x = null;
                synchronized (ef3Var3.o) {
                    br4 br4Var = ef3Var3.y;
                    br4Var.getClass();
                    c5gVar = new c5g((byte) 21);
                    ((sz5) br4Var.b).g();
                    ef3Var3.y = null;
                }
                if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
                    ef3Var3.m((Throwable) obj2, false);
                    return;
                }
                try {
                    byte[] s = ef3Var3.b.s(ef3Var3.v, ((p47) obj2).a);
                    if (ef3Var3.w != null && s != null && s.length != 0) {
                        ef3Var3.w = s;
                    }
                    ef3Var3.p = (byte) 4;
                    ef3Var3.i(new lz2(c5gVar, (byte) 17));
                } catch (Exception | NoSuchMethodError e2) {
                    ef3Var3.m(e2, true);
                }
            }
        }
    }

    private final void b(Message message) {
        c97 c97Var;
        b97 b97Var;
        c1 c1Var;
        if (message.what == 1) {
            synchronized (((b97) this.b).b) {
                c97Var = (c97) ((b97) this.b).d.get();
                b97Var = (b97) this.b;
                c1Var = (c1) b97Var.f;
            }
            if (c97Var == null || b97Var != c97Var.b() || c1Var == null) {
                return;
            }
            c97Var.e((pa7) message.obj);
            ((b97) this.b).a(c97Var, c1Var);
            c97Var.e(null);
        }
    }

    private final void c(Message message) {
        e97 e97Var;
        b97 b97Var;
        c1 c1Var;
        if (message.what == 1) {
            synchronized (((b97) this.b).b) {
                e97Var = (e97) ((b97) this.b).d.get();
                b97Var = (b97) this.b;
                c1Var = (c1) b97Var.f;
            }
            if (e97Var == null || b97Var != e97Var.b() || c1Var == null) {
                return;
            }
            e97Var.d((oa7) message.obj);
            ((b97) this.b).b(e97Var, c1Var);
            e97Var.d(null);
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
                    ((k4d) this.b).run();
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
        vy vyVar;
        vy vyVar2 = null;
        vyVar2 = null;
        vyVar2 = null;
        vyVar2 = null;
        vyVar2 = null;
        vyVar2 = null;
        switch (this.a) {
            case 0:
                if (message.what == 1) {
                    ((d1) this.b).h = message.arg1;
                    ((d1) this.b).i = false;
                    return;
                }
                return;
            case 1:
                wy wyVar = (wy) this.b;
                int i = message.what;
                if (i == 1) {
                    vyVar = (vy) message.obj;
                    try {
                        wyVar.a.queueInputBuffer(vyVar.a, 0, vyVar.b, vyVar.d, vyVar.e);
                    } catch (RuntimeException e) {
                        AtomicReference atomicReference = wyVar.d;
                        while (!atomicReference.compareAndSet(null, e) && atomicReference.get() == null) {
                        }
                    }
                } else {
                    if (i != 2) {
                        if (i == 3) {
                            wyVar.e.e();
                        } else if (i != 4) {
                            AtomicReference atomicReference2 = wyVar.d;
                            IllegalStateException illegalStateException = new IllegalStateException(String.valueOf(i));
                            while (!atomicReference2.compareAndSet(null, illegalStateException) && atomicReference2.get() == null) {
                            }
                        } else {
                            try {
                                wyVar.a.setParameters((Bundle) message.obj);
                            } catch (RuntimeException e2) {
                                AtomicReference atomicReference3 = wyVar.d;
                                while (!atomicReference3.compareAndSet(null, e2) && atomicReference3.get() == null) {
                                }
                            }
                        }
                        if (vyVar2 == null) {
                            wy.b(vyVar2);
                            return;
                        }
                        return;
                    }
                    vyVar = (vy) message.obj;
                    int i2 = vyVar.a;
                    MediaCodec.CryptoInfo cryptoInfo = vyVar.c;
                    long j = vyVar.d;
                    int i3 = vyVar.e;
                    try {
                        if (Build.VERSION.SDK_INT >= 31) {
                            wyVar.a.queueSecureInputBuffer(i2, 0, cryptoInfo, j, i3);
                        } else {
                            synchronized (wy.n) {
                                wyVar.a.queueSecureInputBuffer(i2, 0, cryptoInfo, j, i3);
                            }
                        }
                    } catch (RuntimeException e3) {
                        AtomicReference atomicReference4 = wyVar.d;
                        while (!atomicReference4.compareAndSet(null, e3) && atomicReference4.get() == null) {
                        }
                    }
                }
                vyVar2 = vyVar;
                if (vyVar2 == null) {
                }
            case 2:
                a(message);
                return;
            case 3:
                byte[] bArr = (byte[]) message.obj;
                if (bArr != null) {
                    ArrayList arrayList = ((hf3) this.b).x;
                    int size = arrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList.get(i4);
                        i4++;
                        ef3 ef3Var = (ef3) obj;
                        ef3Var.p();
                        if (Arrays.equals(ef3Var.v, bArr)) {
                            if (message.what == 2 && ef3Var.p == 4) {
                                String str = ovc.a;
                                ef3Var.j(false);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                return;
            case 4:
                l35 l35Var = (l35) this.b;
                k35 k35Var = l35Var.g;
                int i5 = message.what;
                if (i5 == 1) {
                    k35Var.getClass();
                    return;
                }
                if (i5 == 2) {
                    l35Var.f.removeMessages(3);
                    l35Var.j = false;
                    l35Var.k = true;
                    k35Var.onLongPress(l35Var.n);
                    return;
                }
                if (i5 != 3) {
                    nhc.h(message, "Unknown message ");
                    return;
                }
                j35 j35Var = l35Var.h;
                if (j35Var != null) {
                    if (l35Var.i) {
                        l35Var.j = true;
                        return;
                    } else {
                        ((PhotoViewer) j35Var).f1(l35Var.n);
                        return;
                    }
                }
                return;
            case 5:
                m35 m35Var = (m35) this.b;
                n35 n35Var = m35Var.f;
                int i6 = message.what;
                if (i6 == 1) {
                    n35Var.onShowPress(m35Var.m);
                    return;
                }
                if (i6 == 2) {
                    m35Var.e.removeMessages(3);
                    m35Var.i = false;
                    m35Var.j = true;
                    n35Var.onLongPress(m35Var.m);
                    return;
                }
                if (i6 != 3) {
                    nhc.h(message, "Unknown message ");
                    return;
                }
                n35 n35Var2 = m35Var.g;
                if (n35Var2 != null) {
                    if (m35Var.h) {
                        m35Var.i = true;
                        return;
                    } else {
                        n35Var2.onSingleTapConfirmed(m35Var.m);
                        return;
                    }
                }
                return;
            case 6:
                int i7 = message.what;
                int i8 = message.arg1;
                Object obj2 = message.obj;
                Bundle peekData = message.peekData();
                SparseArray sparseArray = ((f67) this.b).j;
                zo9 zo9Var = (zo9) sparseArray.get(i8);
                if (zo9Var == null) {
                    Log.w("MR2Provider", "Pending callback not found for control request.");
                    return;
                }
                sparseArray.remove(i8);
                if (i7 == 3) {
                    zo9Var.b((Bundle) obj2);
                    return;
                } else {
                    if (i7 == 4) {
                        zo9.a(peekData != null ? peekData.getString("error") : null, (Bundle) obj2);
                        return;
                    }
                    return;
                }
            case 7:
                o67 o67Var = (o67) this.b;
                c1 c1Var = o67Var.Q;
                int i9 = message.what;
                if (i9 == 1) {
                    o67Var.e((List) message.obj);
                    return;
                }
                if (i9 == 2) {
                    if (o67Var.r.isEmpty()) {
                        o67Var.i(2);
                        c1Var.removeMessages(2);
                        c1Var.removeMessages(3);
                        c1Var.sendMessageDelayed(c1Var.obtainMessage(3), 15000L);
                        return;
                    }
                    return;
                }
                if (i9 == 3 && o67Var.r.isEmpty()) {
                    o67Var.i(3);
                    c1Var.removeMessages(2);
                    c1Var.removeMessages(3);
                    c1Var.removeMessages(1);
                    o67Var.f.h(o67Var.h);
                    return;
                }
                return;
            case 8:
                if (message.what == 1) {
                    k77 k77Var = (k77) this.b;
                    List list = (List) message.obj;
                    k77Var.J = SystemClock.uptimeMillis();
                    k77Var.s.clear();
                    k77Var.s.addAll(list);
                    k77Var.w.D();
                    return;
                }
                return;
            case 9:
                v77 v77Var = (v77) this.b;
                int i10 = message.what;
                if (i10 == 1) {
                    v77Var.n();
                    return;
                } else {
                    if (i10 != 2 || v77Var.Q == null) {
                        return;
                    }
                    v77Var.Q = null;
                    v77Var.o();
                    return;
                }
            case 10:
                a87 a87Var = (a87) this.b;
                int i11 = message.what;
                if (i11 != 1) {
                    if (i11 == 2) {
                        a87Var.b = false;
                        a87Var.f((f77) a87Var.h);
                        return;
                    }
                    return;
                }
                a87Var.c = false;
                hn4 hn4Var = (hn4) a87Var.f;
                if (hn4Var != null) {
                    zv4 zv4Var = (zv4) a87Var.n;
                    la5 la5Var = (la5) hn4Var.b;
                    g87 d = la5Var.d(a87Var);
                    if (d != null) {
                        la5Var.m(d, zv4Var);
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
                v87 v87Var = (v87) message.obj;
                p97 p97Var = (p97) this.b;
                if (p97Var.b0(v87Var)) {
                    u87 u87Var = v87Var.e;
                    u87Var.getClass();
                    u87Var.e();
                    p97Var.k0(v87Var);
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
