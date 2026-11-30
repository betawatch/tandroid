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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class d1 extends Handler {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(kv6 kv6Var) {
        super(Looper.getMainLooper());
        this.a = (byte) 6;
        this.b = kv6Var;
    }

    private final void a(Message message) {
        zj2 zj2Var;
        Pair pair = (Pair) message.obj;
        Object obj = pair.first;
        Object obj2 = pair.second;
        int i = message.what;
        if (i == 1) {
            cb3 cb3Var = (cb3) this.b;
            uy6 uy6Var = cb3Var.c;
            if (obj == cb3Var.z) {
                if (cb3Var.p == 2 || cb3Var.k()) {
                    cb3Var.z = null;
                    if (obj2 instanceof Exception) {
                        uy6Var.E((Exception) obj2, false);
                        return;
                    }
                    try {
                        cb3Var.b.r(((st6) obj2).a);
                        uy6Var.c = null;
                        HashSet hashSet = (HashSet) uy6Var.b;
                        op5 q = op5.q(hashSet);
                        hashSet.clear();
                        mp5 listIterator = q.listIterator(0);
                        while (listIterator.hasNext()) {
                            cb3 cb3Var2 = (cb3) listIterator.next();
                            if (cb3Var2.n()) {
                                cb3Var2.j(true);
                            }
                        }
                        return;
                    } catch (Exception e) {
                        uy6Var.E(e, true);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i == 2) {
            cb3 cb3Var3 = (cb3) this.b;
            if (obj == cb3Var3.x && cb3Var3.k()) {
                cb3Var3.x = null;
                synchronized (cb3Var3.o) {
                    ui4 ui4Var = cb3Var3.y;
                    ui4Var.getClass();
                    zj2Var = new zj2((byte) 21);
                    ((lp5) ui4Var.b).f();
                    cb3Var3.y = null;
                }
                if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
                    cb3Var3.m((Throwable) obj2, false);
                    return;
                }
                try {
                    byte[] l = cb3Var3.b.l(cb3Var3.v, ((st6) obj2).a);
                    if (cb3Var3.w != null && l != null && l.length != 0) {
                        cb3Var3.w = l;
                    }
                    cb3Var3.p = (byte) 4;
                    cb3Var3.i(new qt2(zj2Var, (byte) 19));
                } catch (Exception | NoSuchMethodError e2) {
                    cb3Var3.m(e2, true);
                }
            }
        }
    }

    private final void b(Message message) {
        iy6 iy6Var;
        hy6 hy6Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((hy6) this.b).b) {
                iy6Var = (iy6) ((hy6) this.b).d.get();
                hy6Var = (hy6) this.b;
                d1Var = (d1) hy6Var.f;
            }
            if (iy6Var == null || hy6Var != iy6Var.b() || d1Var == null) {
                return;
            }
            iy6Var.e((wz6) message.obj);
            ((hy6) this.b).a(iy6Var, d1Var);
            iy6Var.e(null);
        }
    }

    private final void c(Message message) {
        ky6 ky6Var;
        hy6 hy6Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((hy6) this.b).b) {
                ky6Var = (ky6) ((hy6) this.b).d.get();
                hy6Var = (hy6) this.b;
                d1Var = (d1) hy6Var.f;
            }
            if (ky6Var == null || hy6Var != ky6Var.b() || d1Var == null) {
                return;
            }
            ky6Var.d((vz6) message.obj);
            ((hy6) this.b).b(ky6Var, d1Var);
            ky6Var.d(null);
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
                    ((hmc) this.b).run();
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
        sx sxVar;
        sx sxVar2 = null;
        sxVar2 = null;
        sxVar2 = null;
        sxVar2 = null;
        sxVar2 = null;
        sxVar2 = null;
        switch (this.a) {
            case 0:
                if (message.what == 1) {
                    ((e1) this.b).h = message.arg1;
                    ((e1) this.b).i = false;
                    return;
                }
                return;
            case 1:
                tx txVar = (tx) this.b;
                int i = message.what;
                if (i == 1) {
                    sxVar = (sx) message.obj;
                    try {
                        txVar.a.queueInputBuffer(sxVar.a, 0, sxVar.b, sxVar.d, sxVar.e);
                    } catch (RuntimeException e) {
                        AtomicReference atomicReference = txVar.d;
                        while (!atomicReference.compareAndSet(null, e) && atomicReference.get() == null) {
                        }
                    }
                } else {
                    if (i != 2) {
                        if (i == 3) {
                            txVar.e.e();
                        } else if (i != 4) {
                            AtomicReference atomicReference2 = txVar.d;
                            IllegalStateException illegalStateException = new IllegalStateException(String.valueOf(i));
                            while (!atomicReference2.compareAndSet(null, illegalStateException) && atomicReference2.get() == null) {
                            }
                        } else {
                            try {
                                txVar.a.setParameters((Bundle) message.obj);
                            } catch (RuntimeException e2) {
                                AtomicReference atomicReference3 = txVar.d;
                                while (!atomicReference3.compareAndSet(null, e2) && atomicReference3.get() == null) {
                                }
                            }
                        }
                        if (sxVar2 == null) {
                            tx.e(sxVar2);
                            return;
                        }
                        return;
                    }
                    sxVar = (sx) message.obj;
                    int i2 = sxVar.a;
                    MediaCodec.CryptoInfo cryptoInfo = sxVar.c;
                    long j = sxVar.d;
                    int i3 = sxVar.e;
                    try {
                        if (Build.VERSION.SDK_INT >= 31) {
                            txVar.a.queueSecureInputBuffer(i2, 0, cryptoInfo, j, i3);
                        } else {
                            synchronized (tx.n) {
                                txVar.a.queueSecureInputBuffer(i2, 0, cryptoInfo, j, i3);
                            }
                        }
                    } catch (RuntimeException e3) {
                        AtomicReference atomicReference4 = txVar.d;
                        while (!atomicReference4.compareAndSet(null, e3) && atomicReference4.get() == null) {
                        }
                    }
                }
                sxVar2 = sxVar;
                if (sxVar2 == null) {
                }
            case 2:
                a(message);
                return;
            case 3:
                byte[] bArr = (byte[]) message.obj;
                if (bArr != null) {
                    ArrayList arrayList = ((fb3) this.b).x;
                    int size = arrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList.get(i4);
                        i4++;
                        cb3 cb3Var = (cb3) obj;
                        cb3Var.p();
                        if (Arrays.equals(cb3Var.v, bArr)) {
                            if (message.what == 2 && cb3Var.p == 4) {
                                String str = xec.a;
                                cb3Var.j(false);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                return;
            case 4:
                ov4 ov4Var = (ov4) this.b;
                nv4 nv4Var = ov4Var.g;
                int i5 = message.what;
                if (i5 == 1) {
                    nv4Var.getClass();
                    return;
                }
                if (i5 == 2) {
                    ov4Var.f.removeMessages(3);
                    ov4Var.j = false;
                    ov4Var.k = true;
                    nv4Var.onLongPress(ov4Var.n);
                    return;
                }
                if (i5 != 3) {
                    wtb.h(message, "Unknown message ");
                    return;
                }
                mv4 mv4Var = ov4Var.h;
                if (mv4Var != null) {
                    if (ov4Var.i) {
                        ov4Var.j = true;
                        return;
                    } else {
                        ((PhotoViewer) mv4Var).f1(ov4Var.n);
                        return;
                    }
                }
                return;
            case 5:
                pv4 pv4Var = (pv4) this.b;
                qv4 qv4Var = pv4Var.f;
                int i6 = message.what;
                if (i6 == 1) {
                    qv4Var.onShowPress(pv4Var.m);
                    return;
                }
                if (i6 == 2) {
                    pv4Var.e.removeMessages(3);
                    pv4Var.i = false;
                    pv4Var.j = true;
                    qv4Var.onLongPress(pv4Var.m);
                    return;
                }
                if (i6 != 3) {
                    wtb.h(message, "Unknown message ");
                    return;
                }
                qv4 qv4Var2 = pv4Var.g;
                if (qv4Var2 != null) {
                    if (pv4Var.h) {
                        pv4Var.i = true;
                        return;
                    } else {
                        qv4Var2.onSingleTapConfirmed(pv4Var.m);
                        return;
                    }
                }
                return;
            case 6:
                int i7 = message.what;
                int i8 = message.arg1;
                Object obj2 = message.obj;
                Bundle peekData = message.peekData();
                SparseArray sparseArray = ((kv6) this.b).j;
                kb9 kb9Var = (kb9) sparseArray.get(i8);
                if (kb9Var == null) {
                    Log.w("MR2Provider", "Pending callback not found for control request.");
                    return;
                }
                sparseArray.remove(i8);
                if (i7 == 3) {
                    kb9Var.b((Bundle) obj2);
                    return;
                } else {
                    if (i7 == 4) {
                        kb9.a(peekData != null ? peekData.getString("error") : null, (Bundle) obj2);
                        return;
                    }
                    return;
                }
            case 7:
                sv6 sv6Var = (sv6) this.b;
                d1 d1Var = sv6Var.N;
                int i9 = message.what;
                if (i9 == 1) {
                    sv6Var.e((List) message.obj);
                    return;
                }
                if (i9 == 2) {
                    if (sv6Var.r.isEmpty()) {
                        sv6Var.i(2);
                        d1Var.removeMessages(2);
                        d1Var.removeMessages(3);
                        d1Var.sendMessageDelayed(d1Var.obtainMessage(3), 15000L);
                        return;
                    }
                    return;
                }
                if (i9 == 3 && sv6Var.r.isEmpty()) {
                    sv6Var.i(3);
                    d1Var.removeMessages(2);
                    d1Var.removeMessages(3);
                    d1Var.removeMessages(1);
                    sv6Var.f.h(sv6Var.h);
                    return;
                }
                return;
            case 8:
                if (message.what == 1) {
                    pw6 pw6Var = (pw6) this.b;
                    List list = (List) message.obj;
                    pw6Var.G = SystemClock.uptimeMillis();
                    pw6Var.s.clear();
                    pw6Var.s.addAll(list);
                    pw6Var.w.D();
                    return;
                }
                return;
            case 9:
                ax6 ax6Var = (ax6) this.b;
                int i10 = message.what;
                if (i10 == 1) {
                    ax6Var.n();
                    return;
                } else {
                    if (i10 != 2 || ax6Var.N == null) {
                        return;
                    }
                    ax6Var.N = null;
                    ax6Var.o();
                    return;
                }
            case 10:
                fx6 fx6Var = (fx6) this.b;
                int i11 = message.what;
                if (i11 != 1) {
                    if (i11 == 2) {
                        fx6Var.b = false;
                        fx6Var.f((kw6) fx6Var.h);
                        return;
                    }
                    return;
                }
                fx6Var.c = false;
                ui4 ui4Var = (ui4) fx6Var.f;
                if (ui4Var != null) {
                    dp4 dp4Var = (dp4) fx6Var.n;
                    x05 x05Var = (x05) ui4Var.b;
                    mx6 d = x05Var.d(fx6Var);
                    if (d != null) {
                        x05Var.m(d, dp4Var);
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
                by6 by6Var = (by6) message.obj;
                vy6 vy6Var = (vy6) this.b;
                if (vy6Var.Y(by6Var)) {
                    ay6 ay6Var = by6Var.e;
                    ay6Var.getClass();
                    ay6Var.e();
                    vy6Var.k0(by6Var);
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
