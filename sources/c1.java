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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class c1 extends Handler {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(xx6 xx6Var) {
        super(Looper.getMainLooper());
        this.a = (byte) 6;
        this.b = xx6Var;
    }

    private final void a(Message message) {
        ojh ojhVar;
        Pair pair = (Pair) message.obj;
        Object obj = pair.first;
        Object obj2 = pair.second;
        int i = message.what;
        if (i == 1) {
            ob3 ob3Var = (ob3) this.b;
            e17 e17Var = ob3Var.c;
            if (obj == ob3Var.z) {
                if (ob3Var.p == 2 || ob3Var.k()) {
                    ob3Var.z = null;
                    if (obj2 instanceof Exception) {
                        e17Var.u((Exception) obj2, false);
                        return;
                    }
                    try {
                        ob3Var.b.n0(((gw6) obj2).a);
                        e17Var.c = null;
                        HashSet hashSet = (HashSet) e17Var.b;
                        vr5 q = vr5.q(hashSet);
                        hashSet.clear();
                        mp4 listIterator = q.listIterator(0);
                        while (listIterator.hasNext()) {
                            ob3 ob3Var2 = (ob3) listIterator.next();
                            if (ob3Var2.n()) {
                                ob3Var2.j(true);
                            }
                        }
                        return;
                    } catch (Exception e) {
                        e17Var.u(e, true);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i == 2) {
            ob3 ob3Var3 = (ob3) this.b;
            if (obj == ob3Var3.x && ob3Var3.k()) {
                ob3Var3.x = null;
                synchronized (ob3Var3.o) {
                    lh3 lh3Var = ob3Var3.y;
                    lh3Var.getClass();
                    ojhVar = new ojh((byte) 22);
                    ((tr5) lh3Var.b).g();
                    ob3Var3.y = null;
                }
                if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
                    ob3Var3.m((Throwable) obj2, false);
                    return;
                }
                try {
                    byte[] Z = ob3Var3.b.Z(ob3Var3.v, ((gw6) obj2).a);
                    if (ob3Var3.w != null && Z != null && Z.length != 0) {
                        ob3Var3.w = Z;
                    }
                    ob3Var3.p = (byte) 4;
                    ob3Var3.i(new mm2(ojhVar, (byte) 20));
                } catch (Exception | NoSuchMethodError e2) {
                    ob3Var3.m(e2, true);
                }
            }
        }
    }

    private final void b(Message message) {
        s07 s07Var;
        r07 r07Var;
        c1 c1Var;
        if (message.what == 1) {
            synchronized (((r07) this.b).b) {
                s07Var = (s07) ((r07) this.b).d.get();
                r07Var = (r07) this.b;
                c1Var = (c1) r07Var.f;
            }
            if (s07Var == null || r07Var != s07Var.b() || c1Var == null) {
                return;
            }
            s07Var.e((i27) message.obj);
            ((r07) this.b).a(s07Var, c1Var);
            s07Var.e(null);
        }
    }

    private final void c(Message message) {
        u07 u07Var;
        r07 r07Var;
        c1 c1Var;
        if (message.what == 1) {
            synchronized (((r07) this.b).b) {
                u07Var = (u07) ((r07) this.b).d.get();
                r07Var = (r07) this.b;
                c1Var = (c1) r07Var.f;
            }
            if (u07Var == null || r07Var != u07Var.b() || c1Var == null) {
                return;
            }
            u07Var.d((h27) message.obj);
            ((r07) this.b).b(u07Var, c1Var);
            u07Var.d(null);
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
                    ((qsf) this.b).run();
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
        az azVar;
        az azVar2 = null;
        azVar2 = null;
        azVar2 = null;
        azVar2 = null;
        azVar2 = null;
        azVar2 = null;
        switch (this.a) {
            case 0:
                if (message.what == 1) {
                    ((d1) this.b).h = message.arg1;
                    ((d1) this.b).i = false;
                    return;
                }
                return;
            case 1:
                bz bzVar = (bz) this.b;
                int i = message.what;
                if (i == 1) {
                    azVar = (az) message.obj;
                    try {
                        bzVar.a.queueInputBuffer(azVar.a, 0, azVar.b, azVar.d, azVar.e);
                    } catch (RuntimeException e) {
                        AtomicReference atomicReference = bzVar.d;
                        while (!atomicReference.compareAndSet(null, e) && atomicReference.get() == null) {
                        }
                    }
                } else {
                    if (i != 2) {
                        if (i == 3) {
                            bzVar.e.e();
                        } else if (i != 4) {
                            AtomicReference atomicReference2 = bzVar.d;
                            IllegalStateException illegalStateException = new IllegalStateException(String.valueOf(i));
                            while (!atomicReference2.compareAndSet(null, illegalStateException) && atomicReference2.get() == null) {
                            }
                        } else {
                            try {
                                bzVar.a.setParameters((Bundle) message.obj);
                            } catch (RuntimeException e2) {
                                AtomicReference atomicReference3 = bzVar.d;
                                while (!atomicReference3.compareAndSet(null, e2) && atomicReference3.get() == null) {
                                }
                            }
                        }
                        if (azVar2 == null) {
                            bz.d(azVar2);
                            return;
                        }
                        return;
                    }
                    azVar = (az) message.obj;
                    int i2 = azVar.a;
                    MediaCodec.CryptoInfo cryptoInfo = azVar.c;
                    long j = azVar.d;
                    int i3 = azVar.e;
                    try {
                        if (Build.VERSION.SDK_INT >= 31) {
                            bzVar.a.queueSecureInputBuffer(i2, 0, cryptoInfo, j, i3);
                        } else {
                            synchronized (bz.n) {
                                bzVar.a.queueSecureInputBuffer(i2, 0, cryptoInfo, j, i3);
                            }
                        }
                    } catch (RuntimeException e3) {
                        AtomicReference atomicReference4 = bzVar.d;
                        while (!atomicReference4.compareAndSet(null, e3) && atomicReference4.get() == null) {
                        }
                    }
                }
                azVar2 = azVar;
                if (azVar2 == null) {
                }
            case 2:
                a(message);
                return;
            case 3:
                byte[] bArr = (byte[]) message.obj;
                if (bArr != null) {
                    ArrayList arrayList = ((sb3) this.b).x;
                    int size = arrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList.get(i4);
                        i4++;
                        ob3 ob3Var = (ob3) obj;
                        ob3Var.p();
                        if (Arrays.equals(ob3Var.v, bArr)) {
                            if (message.what == 2 && ob3Var.p == 4) {
                                String str = pjf.a;
                                ob3Var.j(false);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                return;
            case 4:
                ux4 ux4Var = (ux4) this.b;
                tx4 tx4Var = ux4Var.g;
                int i5 = message.what;
                if (i5 == 1) {
                    tx4Var.getClass();
                    return;
                }
                if (i5 == 2) {
                    ux4Var.f.removeMessages(3);
                    ux4Var.j = false;
                    ux4Var.k = true;
                    tx4Var.onLongPress(ux4Var.n);
                    return;
                }
                if (i5 != 3) {
                    v8f.g(message, "Unknown message ");
                    return;
                }
                sx4 sx4Var = ux4Var.h;
                if (sx4Var != null) {
                    if (ux4Var.i) {
                        ux4Var.j = true;
                        return;
                    } else {
                        ((PhotoViewer) sx4Var).g1(ux4Var.n);
                        return;
                    }
                }
                return;
            case 5:
                vx4 vx4Var = (vx4) this.b;
                wx4 wx4Var = vx4Var.f;
                int i6 = message.what;
                if (i6 == 1) {
                    wx4Var.onShowPress(vx4Var.m);
                    return;
                }
                if (i6 == 2) {
                    vx4Var.e.removeMessages(3);
                    vx4Var.i = false;
                    vx4Var.j = true;
                    wx4Var.onLongPress(vx4Var.m);
                    return;
                }
                if (i6 != 3) {
                    v8f.g(message, "Unknown message ");
                    return;
                }
                wx4 wx4Var2 = vx4Var.g;
                if (wx4Var2 != null) {
                    if (vx4Var.h) {
                        vx4Var.i = true;
                        return;
                    } else {
                        wx4Var2.onSingleTapConfirmed(vx4Var.m);
                        return;
                    }
                }
                return;
            case 6:
                int i7 = message.what;
                int i8 = message.arg1;
                Object obj2 = message.obj;
                Bundle peekData = message.peekData();
                SparseArray sparseArray = ((xx6) this.b).j;
                pd9 pd9Var = (pd9) sparseArray.get(i8);
                if (pd9Var == null) {
                    Log.w("MR2Provider", "Pending callback not found for control request.");
                    return;
                }
                sparseArray.remove(i8);
                if (i7 == 3) {
                    pd9Var.b((Bundle) obj2);
                    return;
                } else {
                    if (i7 == 4) {
                        pd9.a(peekData != null ? peekData.getString("error") : null, (Bundle) obj2);
                        return;
                    }
                    return;
                }
            case 7:
                fy6 fy6Var = (fy6) this.b;
                c1 c1Var = fy6Var.Q;
                int i9 = message.what;
                if (i9 == 1) {
                    fy6Var.e((List) message.obj);
                    return;
                }
                if (i9 == 2) {
                    if (fy6Var.r.isEmpty()) {
                        fy6Var.i(2);
                        c1Var.removeMessages(2);
                        c1Var.removeMessages(3);
                        c1Var.sendMessageDelayed(c1Var.obtainMessage(3), 15000L);
                        return;
                    }
                    return;
                }
                if (i9 == 3 && fy6Var.r.isEmpty()) {
                    fy6Var.i(3);
                    c1Var.removeMessages(2);
                    c1Var.removeMessages(3);
                    c1Var.removeMessages(1);
                    fy6Var.f.h(fy6Var.h);
                    return;
                }
                return;
            case 8:
                if (message.what == 1) {
                    az6 az6Var = (az6) this.b;
                    List list = (List) message.obj;
                    az6Var.J = SystemClock.uptimeMillis();
                    az6Var.s.clear();
                    az6Var.s.addAll(list);
                    az6Var.w.D();
                    return;
                }
                return;
            case 9:
                lz6 lz6Var = (lz6) this.b;
                int i10 = message.what;
                if (i10 == 1) {
                    lz6Var.n();
                    return;
                } else {
                    if (i10 != 2 || lz6Var.Q == null) {
                        return;
                    }
                    lz6Var.Q = null;
                    lz6Var.o();
                    return;
                }
            case 10:
                qz6 qz6Var = (qz6) this.b;
                int i11 = message.what;
                if (i11 != 1) {
                    if (i11 == 2) {
                        qz6Var.b = false;
                        qz6Var.f((vy6) qz6Var.h);
                        return;
                    }
                    return;
                }
                qz6Var.c = false;
                bn3 bn3Var = (bn3) qz6Var.f;
                if (bn3Var != null) {
                    lq4 lq4Var = (lq4) qz6Var.n;
                    t45 t45Var = (t45) bn3Var.b;
                    wz6 d = t45Var.d(qz6Var);
                    if (d != null) {
                        t45Var.m(d, lq4Var);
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
                l07 l07Var = (l07) message.obj;
                oh2 oh2Var = (oh2) this.b;
                if (oh2Var.B(l07Var)) {
                    k07 k07Var = l07Var.e;
                    k07Var.getClass();
                    k07Var.g();
                    oh2Var.I(l07Var);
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
