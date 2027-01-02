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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class c1 extends Handler {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(pv6 pv6Var) {
        super(Looper.getMainLooper());
        this.a = (byte) 6;
        this.b = pv6Var;
    }

    private final void a(Message message) {
        hjh hjhVar;
        Pair pair = (Pair) message.obj;
        Object obj = pair.first;
        Object obj2 = pair.second;
        int i = message.what;
        if (i == 1) {
            ja3 ja3Var = (ja3) this.b;
            yg2 yg2Var = ja3Var.c;
            if (obj == ja3Var.z) {
                if (ja3Var.p == 2 || ja3Var.k()) {
                    ja3Var.z = null;
                    if (obj2 instanceof Exception) {
                        yg2Var.W((Exception) obj2, false);
                        return;
                    }
                    try {
                        ja3Var.b.U(((yt6) obj2).a);
                        yg2Var.c = null;
                        HashSet hashSet = (HashSet) yg2Var.b;
                        xp5 q = xp5.q(hashSet);
                        hashSet.clear();
                        sn4 listIterator = q.listIterator(0);
                        while (listIterator.hasNext()) {
                            ja3 ja3Var2 = (ja3) listIterator.next();
                            if (ja3Var2.n()) {
                                ja3Var2.j(true);
                            }
                        }
                        return;
                    } catch (Exception e) {
                        yg2Var.W(e, true);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i == 2) {
            ja3 ja3Var3 = (ja3) this.b;
            if (obj == ja3Var3.x && ja3Var3.k()) {
                ja3Var3.x = null;
                synchronized (ja3Var3.o) {
                    ya3 ya3Var = ja3Var3.y;
                    ya3Var.getClass();
                    hjhVar = new hjh((byte) 22);
                    ((vp5) ya3Var.b).g();
                    ja3Var3.y = null;
                }
                if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
                    ja3Var3.m((Throwable) obj2, false);
                    return;
                }
                try {
                    byte[] Q = ja3Var3.b.Q(ja3Var3.v, ((yt6) obj2).a);
                    if (ja3Var3.w != null && Q != null && Q.length != 0) {
                        ja3Var3.w = Q;
                    }
                    ja3Var3.p = (byte) 4;
                    ja3Var3.i(new ql2(hjhVar, (byte) 20));
                } catch (Exception | NoSuchMethodError e2) {
                    ja3Var3.m(e2, true);
                }
            }
        }
    }

    private final void b(Message message) {
        ly6 ly6Var;
        ky6 ky6Var;
        c1 c1Var;
        if (message.what == 1) {
            synchronized (((ky6) this.b).b) {
                ly6Var = (ly6) ((ky6) this.b).d.get();
                ky6Var = (ky6) this.b;
                c1Var = (c1) ky6Var.f;
            }
            if (ly6Var == null || ky6Var != ly6Var.b() || c1Var == null) {
                return;
            }
            ly6Var.e((a07) message.obj);
            ((ky6) this.b).a(ly6Var, c1Var);
            ly6Var.e(null);
        }
    }

    private final void c(Message message) {
        ny6 ny6Var;
        ky6 ky6Var;
        c1 c1Var;
        if (message.what == 1) {
            synchronized (((ky6) this.b).b) {
                ny6Var = (ny6) ((ky6) this.b).d.get();
                ky6Var = (ky6) this.b;
                c1Var = (c1) ky6Var.f;
            }
            if (ny6Var == null || ky6Var != ny6Var.b() || c1Var == null) {
                return;
            }
            ny6Var.d((zz6) message.obj);
            ((ky6) this.b).b(ny6Var, c1Var);
            ny6Var.d(null);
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
                    ((osf) this.b).run();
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
        zy zyVar;
        zy zyVar2 = null;
        zyVar2 = null;
        zyVar2 = null;
        zyVar2 = null;
        zyVar2 = null;
        zyVar2 = null;
        switch (this.a) {
            case 0:
                if (message.what == 1) {
                    ((d1) this.b).h = message.arg1;
                    ((d1) this.b).i = false;
                    return;
                }
                return;
            case 1:
                az azVar = (az) this.b;
                int i = message.what;
                if (i == 1) {
                    zyVar = (zy) message.obj;
                    try {
                        azVar.a.queueInputBuffer(zyVar.a, 0, zyVar.b, zyVar.d, zyVar.e);
                    } catch (RuntimeException e) {
                        AtomicReference atomicReference = azVar.d;
                        while (!atomicReference.compareAndSet(null, e) && atomicReference.get() == null) {
                        }
                    }
                } else {
                    if (i != 2) {
                        if (i == 3) {
                            azVar.e.e();
                        } else if (i != 4) {
                            AtomicReference atomicReference2 = azVar.d;
                            IllegalStateException illegalStateException = new IllegalStateException(String.valueOf(i));
                            while (!atomicReference2.compareAndSet(null, illegalStateException) && atomicReference2.get() == null) {
                            }
                        } else {
                            try {
                                azVar.a.setParameters((Bundle) message.obj);
                            } catch (RuntimeException e2) {
                                AtomicReference atomicReference3 = azVar.d;
                                while (!atomicReference3.compareAndSet(null, e2) && atomicReference3.get() == null) {
                                }
                            }
                        }
                        if (zyVar2 == null) {
                            az.b(zyVar2);
                            return;
                        }
                        return;
                    }
                    zyVar = (zy) message.obj;
                    int i2 = zyVar.a;
                    MediaCodec.CryptoInfo cryptoInfo = zyVar.c;
                    long j = zyVar.d;
                    int i3 = zyVar.e;
                    try {
                        if (Build.VERSION.SDK_INT >= 31) {
                            azVar.a.queueSecureInputBuffer(i2, 0, cryptoInfo, j, i3);
                        } else {
                            synchronized (az.n) {
                                azVar.a.queueSecureInputBuffer(i2, 0, cryptoInfo, j, i3);
                            }
                        }
                    } catch (RuntimeException e3) {
                        AtomicReference atomicReference4 = azVar.d;
                        while (!atomicReference4.compareAndSet(null, e3) && atomicReference4.get() == null) {
                        }
                    }
                }
                zyVar2 = zyVar;
                if (zyVar2 == null) {
                }
            case 2:
                a(message);
                return;
            case 3:
                byte[] bArr = (byte[]) message.obj;
                if (bArr != null) {
                    ArrayList arrayList = ((na3) this.b).x;
                    int size = arrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList.get(i4);
                        i4++;
                        ja3 ja3Var = (ja3) obj;
                        ja3Var.p();
                        if (Arrays.equals(ja3Var.v, bArr)) {
                            if (message.what == 2 && ja3Var.p == 4) {
                                String str = ojf.a;
                                ja3Var.j(false);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                return;
            case 4:
                aw4 aw4Var = (aw4) this.b;
                zv4 zv4Var = aw4Var.g;
                int i5 = message.what;
                if (i5 == 1) {
                    zv4Var.getClass();
                    return;
                }
                if (i5 == 2) {
                    aw4Var.f.removeMessages(3);
                    aw4Var.j = false;
                    aw4Var.k = true;
                    zv4Var.onLongPress(aw4Var.n);
                    return;
                }
                if (i5 != 3) {
                    o7f.f(message, "Unknown message ");
                    return;
                }
                yv4 yv4Var = aw4Var.h;
                if (yv4Var != null) {
                    if (aw4Var.i) {
                        aw4Var.j = true;
                        return;
                    } else {
                        ((PhotoViewer) yv4Var).g1(aw4Var.n);
                        return;
                    }
                }
                return;
            case 5:
                bw4 bw4Var = (bw4) this.b;
                cw4 cw4Var = bw4Var.f;
                int i6 = message.what;
                if (i6 == 1) {
                    cw4Var.onShowPress(bw4Var.m);
                    return;
                }
                if (i6 == 2) {
                    bw4Var.e.removeMessages(3);
                    bw4Var.i = false;
                    bw4Var.j = true;
                    cw4Var.onLongPress(bw4Var.m);
                    return;
                }
                if (i6 != 3) {
                    o7f.f(message, "Unknown message ");
                    return;
                }
                cw4 cw4Var2 = bw4Var.g;
                if (cw4Var2 != null) {
                    if (bw4Var.h) {
                        bw4Var.i = true;
                        return;
                    } else {
                        cw4Var2.onSingleTapConfirmed(bw4Var.m);
                        return;
                    }
                }
                return;
            case 6:
                int i7 = message.what;
                int i8 = message.arg1;
                Object obj2 = message.obj;
                Bundle peekData = message.peekData();
                SparseArray sparseArray = ((pv6) this.b).j;
                w99 w99Var = (w99) sparseArray.get(i8);
                if (w99Var == null) {
                    Log.w("MR2Provider", "Pending callback not found for control request.");
                    return;
                }
                sparseArray.remove(i8);
                if (i7 == 3) {
                    w99Var.b((Bundle) obj2);
                    return;
                } else {
                    if (i7 == 4) {
                        w99.a(peekData != null ? peekData.getString("error") : null, (Bundle) obj2);
                        return;
                    }
                    return;
                }
            case 7:
                xv6 xv6Var = (xv6) this.b;
                c1 c1Var = xv6Var.Q;
                int i9 = message.what;
                if (i9 == 1) {
                    xv6Var.e((List) message.obj);
                    return;
                }
                if (i9 == 2) {
                    if (xv6Var.r.isEmpty()) {
                        xv6Var.i(2);
                        c1Var.removeMessages(2);
                        c1Var.removeMessages(3);
                        c1Var.sendMessageDelayed(c1Var.obtainMessage(3), 15000L);
                        return;
                    }
                    return;
                }
                if (i9 == 3 && xv6Var.r.isEmpty()) {
                    xv6Var.i(3);
                    c1Var.removeMessages(2);
                    c1Var.removeMessages(3);
                    c1Var.removeMessages(1);
                    xv6Var.f.h(xv6Var.h);
                    return;
                }
                return;
            case 8:
                if (message.what == 1) {
                    sw6 sw6Var = (sw6) this.b;
                    List list = (List) message.obj;
                    sw6Var.J = SystemClock.uptimeMillis();
                    sw6Var.s.clear();
                    sw6Var.s.addAll(list);
                    sw6Var.w.D();
                    return;
                }
                return;
            case 9:
                dx6 dx6Var = (dx6) this.b;
                int i10 = message.what;
                if (i10 == 1) {
                    dx6Var.n();
                    return;
                } else {
                    if (i10 != 2 || dx6Var.Q == null) {
                        return;
                    }
                    dx6Var.Q = null;
                    dx6Var.o();
                    return;
                }
            case 10:
                ix6 ix6Var = (ix6) this.b;
                int i11 = message.what;
                if (i11 != 1) {
                    if (i11 == 2) {
                        ix6Var.b = false;
                        ix6Var.f((nw6) ix6Var.h);
                        return;
                    }
                    return;
                }
                ix6Var.c = false;
                kg4 kg4Var = (kg4) ix6Var.f;
                if (kg4Var != null) {
                    ro4 ro4Var = (ro4) ix6Var.n;
                    x25 x25Var = (x25) kg4Var.a;
                    px6 d = x25Var.d(ix6Var);
                    if (d != null) {
                        x25Var.m(d, ro4Var);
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
                ey6 ey6Var = (ey6) message.obj;
                qg2 qg2Var = (qg2) this.b;
                if (qg2Var.A(ey6Var)) {
                    dy6 dy6Var = ey6Var.e;
                    dy6Var.getClass();
                    dy6Var.e();
                    qg2Var.I(ey6Var);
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
