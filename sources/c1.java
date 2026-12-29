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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class c1 extends Handler {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(u17 u17Var) {
        super(Looper.getMainLooper());
        this.a = (byte) 6;
        this.b = u17Var;
    }

    private final void a(Message message) {
        lo7 lo7Var;
        Pair pair = (Pair) message.obj;
        Object obj = pair.first;
        Object obj2 = pair.second;
        int i = message.what;
        if (i == 1) {
            dd3 dd3Var = (dd3) this.b;
            gj2 gj2Var = dd3Var.c;
            if (obj == dd3Var.z) {
                if (dd3Var.p == 2 || dd3Var.k()) {
                    dd3Var.z = null;
                    if (obj2 instanceof Exception) {
                        gj2Var.e0((Exception) obj2, false);
                        return;
                    }
                    try {
                        dd3Var.b.p0(((d07) obj2).a);
                        gj2Var.c = null;
                        HashSet hashSet = (HashSet) gj2Var.b;
                        fv5 q = fv5.q(hashSet);
                        hashSet.clear();
                        yr4 listIterator = q.listIterator(0);
                        while (listIterator.hasNext()) {
                            dd3 dd3Var2 = (dd3) listIterator.next();
                            if (dd3Var2.n()) {
                                dd3Var2.j(true);
                            }
                        }
                        return;
                    } catch (Exception e) {
                        gj2Var.e0(e, true);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i == 2) {
            dd3 dd3Var3 = (dd3) this.b;
            if (obj == dd3Var3.x && dd3Var3.k()) {
                dd3Var3.x = null;
                synchronized (dd3Var3.o) {
                    be3 be3Var = dd3Var3.y;
                    be3Var.getClass();
                    lo7Var = new lo7();
                    ((dv5) be3Var.b).g();
                    dd3Var3.y = null;
                }
                if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
                    dd3Var3.m((Throwable) obj2, false);
                    return;
                }
                try {
                    byte[] f0 = dd3Var3.b.f0(dd3Var3.v, ((d07) obj2).a);
                    if (dd3Var3.w != null && f0 != null && f0.length != 0) {
                        dd3Var3.w = f0;
                    }
                    dd3Var3.p = (byte) 4;
                    dd3Var3.i(new ao2(lo7Var, (byte) 20));
                } catch (Exception | NoSuchMethodError e2) {
                    dd3Var3.m(e2, true);
                }
            }
        }
    }

    private final void b(Message message) {
        q47 q47Var;
        p47 p47Var;
        c1 c1Var;
        if (message.what == 1) {
            synchronized (((p47) this.b).b) {
                q47Var = (q47) ((p47) this.b).d.get();
                p47Var = (p47) this.b;
                c1Var = (c1) p47Var.f;
            }
            if (q47Var == null || p47Var != q47Var.b() || c1Var == null) {
                return;
            }
            q47Var.e((f67) message.obj);
            ((p47) this.b).a(q47Var, c1Var);
            q47Var.e(null);
        }
    }

    private final void c(Message message) {
        s47 s47Var;
        p47 p47Var;
        c1 c1Var;
        if (message.what == 1) {
            synchronized (((p47) this.b).b) {
                s47Var = (s47) ((p47) this.b).d.get();
                p47Var = (p47) this.b;
                c1Var = (c1) p47Var.f;
            }
            if (s47Var == null || p47Var != s47Var.b() || c1Var == null) {
                return;
            }
            s47Var.d((e67) message.obj);
            ((p47) this.b).b(s47Var, c1Var);
            s47Var.d(null);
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
                    ((mkf) this.b).run();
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
        ez ezVar;
        ez ezVar2 = null;
        ezVar2 = null;
        ezVar2 = null;
        ezVar2 = null;
        ezVar2 = null;
        ezVar2 = null;
        switch (this.a) {
            case 0:
                if (message.what == 1) {
                    ((d1) this.b).h = message.arg1;
                    ((d1) this.b).i = false;
                    return;
                }
                return;
            case 1:
                fz fzVar = (fz) this.b;
                int i = message.what;
                if (i == 1) {
                    ezVar = (ez) message.obj;
                    try {
                        fzVar.a.queueInputBuffer(ezVar.a, 0, ezVar.b, ezVar.d, ezVar.e);
                    } catch (RuntimeException e) {
                        AtomicReference atomicReference = fzVar.d;
                        while (!atomicReference.compareAndSet(null, e) && atomicReference.get() == null) {
                        }
                    }
                } else {
                    if (i != 2) {
                        if (i == 3) {
                            fzVar.e.e();
                        } else if (i != 4) {
                            AtomicReference atomicReference2 = fzVar.d;
                            IllegalStateException illegalStateException = new IllegalStateException(String.valueOf(i));
                            while (!atomicReference2.compareAndSet(null, illegalStateException) && atomicReference2.get() == null) {
                            }
                        } else {
                            try {
                                fzVar.a.setParameters((Bundle) message.obj);
                            } catch (RuntimeException e2) {
                                AtomicReference atomicReference3 = fzVar.d;
                                while (!atomicReference3.compareAndSet(null, e2) && atomicReference3.get() == null) {
                                }
                            }
                        }
                        if (ezVar2 == null) {
                            fz.b(ezVar2);
                            return;
                        }
                        return;
                    }
                    ezVar = (ez) message.obj;
                    int i2 = ezVar.a;
                    MediaCodec.CryptoInfo cryptoInfo = ezVar.c;
                    long j = ezVar.d;
                    int i3 = ezVar.e;
                    try {
                        if (Build.VERSION.SDK_INT >= 31) {
                            fzVar.a.queueSecureInputBuffer(i2, 0, cryptoInfo, j, i3);
                        } else {
                            synchronized (fz.n) {
                                fzVar.a.queueSecureInputBuffer(i2, 0, cryptoInfo, j, i3);
                            }
                        }
                    } catch (RuntimeException e3) {
                        AtomicReference atomicReference4 = fzVar.d;
                        while (!atomicReference4.compareAndSet(null, e3) && atomicReference4.get() == null) {
                        }
                    }
                }
                ezVar2 = ezVar;
                if (ezVar2 == null) {
                }
            case 2:
                a(message);
                return;
            case 3:
                byte[] bArr = (byte[]) message.obj;
                if (bArr != null) {
                    ArrayList arrayList = ((hd3) this.b).x;
                    int size = arrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList.get(i4);
                        i4++;
                        dd3 dd3Var = (dd3) obj;
                        dd3Var.p();
                        if (Arrays.equals(dd3Var.v, bArr)) {
                            if (message.what == 2 && dd3Var.p == 4) {
                                String str = lbf.a;
                                dd3Var.j(false);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                return;
            case 4:
                k05 k05Var = (k05) this.b;
                j05 j05Var = k05Var.g;
                int i5 = message.what;
                if (i5 == 1) {
                    j05Var.getClass();
                    return;
                }
                if (i5 == 2) {
                    k05Var.f.removeMessages(3);
                    k05Var.j = false;
                    k05Var.k = true;
                    j05Var.onLongPress(k05Var.n);
                    return;
                }
                if (i5 != 3) {
                    cze.f(message, "Unknown message ");
                    return;
                }
                i05 i05Var = k05Var.h;
                if (i05Var != null) {
                    if (k05Var.i) {
                        k05Var.j = true;
                        return;
                    } else {
                        ((PhotoViewer) i05Var).g1(k05Var.n);
                        return;
                    }
                }
                return;
            case 5:
                l05 l05Var = (l05) this.b;
                m05 m05Var = l05Var.f;
                int i6 = message.what;
                if (i6 == 1) {
                    m05Var.onShowPress(l05Var.m);
                    return;
                }
                if (i6 == 2) {
                    l05Var.e.removeMessages(3);
                    l05Var.i = false;
                    l05Var.j = true;
                    m05Var.onLongPress(l05Var.m);
                    return;
                }
                if (i6 != 3) {
                    cze.f(message, "Unknown message ");
                    return;
                }
                m05 m05Var2 = l05Var.g;
                if (m05Var2 != null) {
                    if (l05Var.h) {
                        l05Var.i = true;
                        return;
                    } else {
                        m05Var2.onSingleTapConfirmed(l05Var.m);
                        return;
                    }
                }
                return;
            case 6:
                int i7 = message.what;
                int i8 = message.arg1;
                Object obj2 = message.obj;
                Bundle peekData = message.peekData();
                SparseArray sparseArray = ((u17) this.b).j;
                zi9 zi9Var = (zi9) sparseArray.get(i8);
                if (zi9Var == null) {
                    Log.w("MR2Provider", "Pending callback not found for control request.");
                    return;
                }
                sparseArray.remove(i8);
                if (i7 == 3) {
                    zi9Var.b((Bundle) obj2);
                    return;
                } else {
                    if (i7 == 4) {
                        zi9.a(peekData != null ? peekData.getString("error") : null, (Bundle) obj2);
                        return;
                    }
                    return;
                }
            case 7:
                c27 c27Var = (c27) this.b;
                c1 c1Var = c27Var.Q;
                int i9 = message.what;
                if (i9 == 1) {
                    c27Var.e((List) message.obj);
                    return;
                }
                if (i9 == 2) {
                    if (c27Var.r.isEmpty()) {
                        c27Var.i(2);
                        c1Var.removeMessages(2);
                        c1Var.removeMessages(3);
                        c1Var.sendMessageDelayed(c1Var.obtainMessage(3), 15000L);
                        return;
                    }
                    return;
                }
                if (i9 == 3 && c27Var.r.isEmpty()) {
                    c27Var.i(3);
                    c1Var.removeMessages(2);
                    c1Var.removeMessages(3);
                    c1Var.removeMessages(1);
                    c27Var.f.h(c27Var.h);
                    return;
                }
                return;
            case 8:
                if (message.what == 1) {
                    x27 x27Var = (x27) this.b;
                    List list = (List) message.obj;
                    x27Var.J = SystemClock.uptimeMillis();
                    x27Var.s.clear();
                    x27Var.s.addAll(list);
                    x27Var.w.D();
                    return;
                }
                return;
            case 9:
                i37 i37Var = (i37) this.b;
                int i10 = message.what;
                if (i10 == 1) {
                    i37Var.n();
                    return;
                } else {
                    if (i10 != 2 || i37Var.Q == null) {
                        return;
                    }
                    i37Var.Q = null;
                    i37Var.o();
                    return;
                }
            case 10:
                n37 n37Var = (n37) this.b;
                int i11 = message.what;
                if (i11 != 1) {
                    if (i11 == 2) {
                        n37Var.b = false;
                        n37Var.f((s27) n37Var.h);
                        return;
                    }
                    return;
                }
                n37Var.c = false;
                nk4 nk4Var = (nk4) n37Var.f;
                if (nk4Var != null) {
                    zs4 zs4Var = (zs4) n37Var.n;
                    n75 n75Var = (n75) nk4Var.a;
                    u37 d = n75Var.d(n37Var);
                    if (d != null) {
                        n75Var.m(d, zs4Var);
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
                j47 j47Var = (j47) message.obj;
                cl2 cl2Var = (cl2) this.b;
                if (cl2Var.B(j47Var)) {
                    i47 i47Var = j47Var.e;
                    i47Var.getClass();
                    i47Var.e();
                    cl2Var.H(j47Var);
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
