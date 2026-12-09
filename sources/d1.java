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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class d1 extends Handler {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(zz6 zz6Var) {
        super(Looper.getMainLooper());
        this.a = (byte) 6;
        this.b = zz6Var;
    }

    private final void a(Message message) {
        pl2 pl2Var;
        Pair pair = (Pair) message.obj;
        Object obj = pair.first;
        Object obj2 = pair.second;
        int i = message.what;
        if (i == 1) {
            cd3 cd3Var = (cd3) this.b;
            jj2 jj2Var = cd3Var.c;
            if (obj == cd3Var.z) {
                if (cd3Var.p == 2 || cd3Var.k()) {
                    cd3Var.z = null;
                    if (obj2 instanceof Exception) {
                        jj2Var.E((Exception) obj2, false);
                        return;
                    }
                    try {
                        cd3Var.b.q(((hy6) obj2).a);
                        jj2Var.c = null;
                        HashSet hashSet = (HashSet) jj2Var.b;
                        cu5 q = cu5.q(hashSet);
                        hashSet.clear();
                        au5 listIterator = q.listIterator(0);
                        while (listIterator.hasNext()) {
                            cd3 cd3Var2 = (cd3) listIterator.next();
                            if (cd3Var2.n()) {
                                cd3Var2.j(true);
                            }
                        }
                        return;
                    } catch (Exception e) {
                        jj2Var.E(e, true);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i == 2) {
            cd3 cd3Var3 = (cd3) this.b;
            if (obj == cd3Var3.x && cd3Var3.k()) {
                cd3Var3.x = null;
                synchronized (cd3Var3.o) {
                    so4 so4Var = cd3Var3.y;
                    so4Var.getClass();
                    pl2Var = new pl2((byte) 21);
                    ((zt5) so4Var.b).f();
                    cd3Var3.y = null;
                }
                if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
                    cd3Var3.m((Throwable) obj2, false);
                    return;
                }
                try {
                    byte[] o = cd3Var3.b.o(cd3Var3.v, ((hy6) obj2).a);
                    if (cd3Var3.w != null && o != null && o.length != 0) {
                        cd3Var3.w = o;
                    }
                    cd3Var3.p = (byte) 4;
                    cd3Var3.i(new nv2(pl2Var, (byte) 19));
                } catch (Exception | NoSuchMethodError e2) {
                    cd3Var3.m(e2, true);
                }
            }
        }
    }

    private final void b(Message message) {
        w27 w27Var;
        v27 v27Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((v27) this.b).b) {
                w27Var = (w27) ((v27) this.b).d.get();
                v27Var = (v27) this.b;
                d1Var = (d1) v27Var.f;
            }
            if (w27Var == null || v27Var != w27Var.b() || d1Var == null) {
                return;
            }
            w27Var.e((k47) message.obj);
            ((v27) this.b).a(w27Var, d1Var);
            w27Var.e(null);
        }
    }

    private final void c(Message message) {
        y27 y27Var;
        v27 v27Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((v27) this.b).b) {
                y27Var = (y27) ((v27) this.b).d.get();
                v27Var = (v27) this.b;
                d1Var = (d1) v27Var.f;
            }
            if (y27Var == null || v27Var != y27Var.b() || d1Var == null) {
                return;
            }
            y27Var.d((j47) message.obj);
            ((v27) this.b).b(y27Var, d1Var);
            y27Var.d(null);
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
                    ((gsc) this.b).run();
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
        qy qyVar;
        qy qyVar2 = null;
        qyVar2 = null;
        qyVar2 = null;
        qyVar2 = null;
        qyVar2 = null;
        qyVar2 = null;
        switch (this.a) {
            case 0:
                if (message.what == 1) {
                    ((e1) this.b).h = message.arg1;
                    ((e1) this.b).i = false;
                    return;
                }
                return;
            case 1:
                ry ryVar = (ry) this.b;
                int i = message.what;
                if (i == 1) {
                    qyVar = (qy) message.obj;
                    try {
                        ryVar.a.queueInputBuffer(qyVar.a, 0, qyVar.b, qyVar.d, qyVar.e);
                    } catch (RuntimeException e) {
                        AtomicReference atomicReference = ryVar.d;
                        while (!atomicReference.compareAndSet(null, e) && atomicReference.get() == null) {
                        }
                    }
                } else {
                    if (i != 2) {
                        if (i == 3) {
                            ryVar.e.e();
                        } else if (i != 4) {
                            AtomicReference atomicReference2 = ryVar.d;
                            IllegalStateException illegalStateException = new IllegalStateException(String.valueOf(i));
                            while (!atomicReference2.compareAndSet(null, illegalStateException) && atomicReference2.get() == null) {
                            }
                        } else {
                            try {
                                ryVar.a.setParameters((Bundle) message.obj);
                            } catch (RuntimeException e2) {
                                AtomicReference atomicReference3 = ryVar.d;
                                while (!atomicReference3.compareAndSet(null, e2) && atomicReference3.get() == null) {
                                }
                            }
                        }
                        if (qyVar2 == null) {
                            ry.e(qyVar2);
                            return;
                        }
                        return;
                    }
                    qyVar = (qy) message.obj;
                    int i2 = qyVar.a;
                    MediaCodec.CryptoInfo cryptoInfo = qyVar.c;
                    long j = qyVar.d;
                    int i3 = qyVar.e;
                    try {
                        if (Build.VERSION.SDK_INT >= 31) {
                            ryVar.a.queueSecureInputBuffer(i2, 0, cryptoInfo, j, i3);
                        } else {
                            synchronized (ry.n) {
                                ryVar.a.queueSecureInputBuffer(i2, 0, cryptoInfo, j, i3);
                            }
                        }
                    } catch (RuntimeException e3) {
                        AtomicReference atomicReference4 = ryVar.d;
                        while (!atomicReference4.compareAndSet(null, e3) && atomicReference4.get() == null) {
                        }
                    }
                }
                qyVar2 = qyVar;
                if (qyVar2 == null) {
                }
            case 2:
                a(message);
                return;
            case 3:
                byte[] bArr = (byte[]) message.obj;
                if (bArr != null) {
                    ArrayList arrayList = ((gd3) this.b).x;
                    int size = arrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList.get(i4);
                        i4++;
                        cd3 cd3Var = (cd3) obj;
                        cd3Var.p();
                        if (Arrays.equals(cd3Var.v, bArr)) {
                            if (message.what == 2 && cd3Var.p == 4) {
                                String str = wkc.a;
                                cd3Var.j(false);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                return;
            case 4:
                ty4 ty4Var = (ty4) this.b;
                sy4 sy4Var = ty4Var.g;
                int i5 = message.what;
                if (i5 == 1) {
                    sy4Var.getClass();
                    return;
                }
                if (i5 == 2) {
                    ty4Var.f.removeMessages(3);
                    ty4Var.j = false;
                    ty4Var.k = true;
                    sy4Var.onLongPress(ty4Var.n);
                    return;
                }
                if (i5 != 3) {
                    ffc.e(message, "Unknown message ");
                    return;
                }
                ry4 ry4Var = ty4Var.h;
                if (ry4Var != null) {
                    if (ty4Var.i) {
                        ty4Var.j = true;
                        return;
                    } else {
                        ((PhotoViewer) ry4Var).f1(ty4Var.n);
                        return;
                    }
                }
                return;
            case 5:
                uy4 uy4Var = (uy4) this.b;
                vy4 vy4Var = uy4Var.f;
                int i6 = message.what;
                if (i6 == 1) {
                    vy4Var.onShowPress(uy4Var.m);
                    return;
                }
                if (i6 == 2) {
                    uy4Var.e.removeMessages(3);
                    uy4Var.i = false;
                    uy4Var.j = true;
                    vy4Var.onLongPress(uy4Var.m);
                    return;
                }
                if (i6 != 3) {
                    ffc.e(message, "Unknown message ");
                    return;
                }
                vy4 vy4Var2 = uy4Var.g;
                if (vy4Var2 != null) {
                    if (uy4Var.h) {
                        uy4Var.i = true;
                        return;
                    } else {
                        vy4Var2.onSingleTapConfirmed(uy4Var.m);
                        return;
                    }
                }
                return;
            case 6:
                int i7 = message.what;
                int i8 = message.arg1;
                Object obj2 = message.obj;
                Bundle peekData = message.peekData();
                SparseArray sparseArray = ((zz6) this.b).j;
                fh9 fh9Var = (fh9) sparseArray.get(i8);
                if (fh9Var == null) {
                    Log.w("MR2Provider", "Pending callback not found for control request.");
                    return;
                }
                sparseArray.remove(i8);
                if (i7 == 3) {
                    fh9Var.b((Bundle) obj2);
                    return;
                } else {
                    if (i7 == 4) {
                        fh9.a(peekData != null ? peekData.getString("error") : null, (Bundle) obj2);
                        return;
                    }
                    return;
                }
            case 7:
                h07 h07Var = (h07) this.b;
                d1 d1Var = h07Var.N;
                int i9 = message.what;
                if (i9 == 1) {
                    h07Var.e((List) message.obj);
                    return;
                }
                if (i9 == 2) {
                    if (h07Var.r.isEmpty()) {
                        h07Var.i(2);
                        d1Var.removeMessages(2);
                        d1Var.removeMessages(3);
                        d1Var.sendMessageDelayed(d1Var.obtainMessage(3), 15000L);
                        return;
                    }
                    return;
                }
                if (i9 == 3 && h07Var.r.isEmpty()) {
                    h07Var.i(3);
                    d1Var.removeMessages(2);
                    d1Var.removeMessages(3);
                    d1Var.removeMessages(1);
                    h07Var.f.h(h07Var.h);
                    return;
                }
                return;
            case 8:
                if (message.what == 1) {
                    e17 e17Var = (e17) this.b;
                    List list = (List) message.obj;
                    e17Var.G = SystemClock.uptimeMillis();
                    e17Var.s.clear();
                    e17Var.s.addAll(list);
                    e17Var.w.D();
                    return;
                }
                return;
            case 9:
                p17 p17Var = (p17) this.b;
                int i10 = message.what;
                if (i10 == 1) {
                    p17Var.n();
                    return;
                } else {
                    if (i10 != 2 || p17Var.N == null) {
                        return;
                    }
                    p17Var.N = null;
                    p17Var.o();
                    return;
                }
            case 10:
                u17 u17Var = (u17) this.b;
                int i11 = message.what;
                if (i11 != 1) {
                    if (i11 == 2) {
                        u17Var.b = false;
                        u17Var.f((z07) u17Var.h);
                        return;
                    }
                    return;
                }
                u17Var.c = false;
                wr3 wr3Var = (wr3) u17Var.f;
                if (wr3Var != null) {
                    pr4 pr4Var = (pr4) u17Var.n;
                    e55 e55Var = (e55) wr3Var.b;
                    a27 d = e55Var.d(u17Var);
                    if (d != null) {
                        e55Var.m(d, pr4Var);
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
                p27 p27Var = (p27) message.obj;
                j37 j37Var = (j37) this.b;
                if (j37Var.b0(p27Var)) {
                    o27 o27Var = p27Var.e;
                    o27Var.getClass();
                    o27Var.e();
                    j37Var.l0(p27Var);
                    return;
                }
                return;
            default:
                super.handleMessage(message);
                return;
        }
    }

    public /* synthetic */ d1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d1(Object obj, Looper looper, byte b) {
        super(looper);
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d1(Looper looper, Object obj, byte b) {
        super(looper);
        this.a = b;
        this.b = obj;
    }
}
