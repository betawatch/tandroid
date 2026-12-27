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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class c1 extends Handler {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(w67 w67Var) {
        super(Looper.getMainLooper());
        this.a = (byte) 6;
        this.b = w67Var;
    }

    private final void a(Message message) {
        gph gphVar;
        Pair pair = (Pair) message.obj;
        Object obj = pair.first;
        Object obj2 = pair.second;
        int i = message.what;
        if (i == 1) {
            yf3 yf3Var = (yf3) this.b;
            ea7 ea7Var = yf3Var.c;
            if (obj == yf3Var.z) {
                if (yf3Var.p == 2 || yf3Var.k()) {
                    yf3Var.z = null;
                    if (obj2 instanceof Exception) {
                        ea7Var.B((Exception) obj2, false);
                        return;
                    }
                    try {
                        yf3Var.b.v(((g57) obj2).a);
                        ea7Var.c = null;
                        HashSet hashSet = (HashSet) ea7Var.b;
                        r06 q = r06.q(hashSet);
                        hashSet.clear();
                        uv4 listIterator = q.listIterator(0);
                        while (listIterator.hasNext()) {
                            yf3 yf3Var2 = (yf3) listIterator.next();
                            if (yf3Var2.n()) {
                                yf3Var2.j(true);
                            }
                        }
                        return;
                    } catch (Exception e) {
                        ea7Var.B(e, true);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i == 2) {
            yf3 yf3Var3 = (yf3) this.b;
            if (obj == yf3Var3.x && yf3Var3.k()) {
                yf3Var3.x = null;
                synchronized (yf3Var3.o) {
                    yo4 yo4Var = yf3Var3.y;
                    yo4Var.getClass();
                    gphVar = new gph((byte) 21);
                    ((p06) yo4Var.b).g();
                    yf3Var3.y = null;
                }
                if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
                    yf3Var3.m((Throwable) obj2, false);
                    return;
                }
                try {
                    byte[] t = yf3Var3.b.t(yf3Var3.v, ((g57) obj2).a);
                    if (yf3Var3.w != null && t != null && t.length != 0) {
                        yf3Var3.w = t;
                    }
                    yf3Var3.p = (byte) 4;
                    yf3Var3.i(new nq2(gphVar, (byte) 20));
                } catch (Exception | NoSuchMethodError e2) {
                    yf3Var3.m(e2, true);
                }
            }
        }
    }

    private final void b(Message message) {
        s97 s97Var;
        r97 r97Var;
        c1 c1Var;
        if (message.what == 1) {
            synchronized (((r97) this.b).b) {
                s97Var = (s97) ((r97) this.b).d.get();
                r97Var = (r97) this.b;
                c1Var = (c1) r97Var.f;
            }
            if (s97Var == null || r97Var != s97Var.b() || c1Var == null) {
                return;
            }
            s97Var.e((gb7) message.obj);
            ((r97) this.b).a(s97Var, c1Var);
            s97Var.e(null);
        }
    }

    private final void c(Message message) {
        u97 u97Var;
        r97 r97Var;
        c1 c1Var;
        if (message.what == 1) {
            synchronized (((r97) this.b).b) {
                u97Var = (u97) ((r97) this.b).d.get();
                r97Var = (r97) this.b;
                c1Var = (c1) r97Var.f;
            }
            if (u97Var == null || r97Var != u97Var.b() || c1Var == null) {
                return;
            }
            u97Var.d((fb7) message.obj);
            ((r97) this.b).b(u97Var, c1Var);
            u97Var.d(null);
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
                    ((koe) this.b).run();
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
                    ArrayList arrayList = ((cg3) this.b).x;
                    int size = arrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList.get(i4);
                        i4++;
                        yf3 yf3Var = (yf3) obj;
                        yf3Var.p();
                        if (Arrays.equals(yf3Var.v, bArr)) {
                            if (message.what == 2 && yf3Var.p == 4) {
                                String str = ufe.a;
                                yf3Var.j(false);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                return;
            case 4:
                j45 j45Var = (j45) this.b;
                i45 i45Var = j45Var.g;
                int i5 = message.what;
                if (i5 == 1) {
                    i45Var.getClass();
                    return;
                }
                if (i5 == 2) {
                    j45Var.f.removeMessages(3);
                    j45Var.j = false;
                    j45Var.k = true;
                    i45Var.onLongPress(j45Var.n);
                    return;
                }
                if (i5 != 3) {
                    mvd.g(message, "Unknown message ");
                    return;
                }
                h45 h45Var = j45Var.h;
                if (h45Var != null) {
                    if (j45Var.i) {
                        j45Var.j = true;
                        return;
                    } else {
                        ((PhotoViewer) h45Var).g1(j45Var.n);
                        return;
                    }
                }
                return;
            case 5:
                k45 k45Var = (k45) this.b;
                l45 l45Var = k45Var.f;
                int i6 = message.what;
                if (i6 == 1) {
                    l45Var.onShowPress(k45Var.m);
                    return;
                }
                if (i6 == 2) {
                    k45Var.e.removeMessages(3);
                    k45Var.i = false;
                    k45Var.j = true;
                    l45Var.onLongPress(k45Var.m);
                    return;
                }
                if (i6 != 3) {
                    mvd.g(message, "Unknown message ");
                    return;
                }
                l45 l45Var2 = k45Var.g;
                if (l45Var2 != null) {
                    if (k45Var.h) {
                        k45Var.i = true;
                        return;
                    } else {
                        l45Var2.onSingleTapConfirmed(k45Var.m);
                        return;
                    }
                }
                return;
            case 6:
                int i7 = message.what;
                int i8 = message.arg1;
                Object obj2 = message.obj;
                Bundle peekData = message.peekData();
                SparseArray sparseArray = ((w67) this.b).j;
                np9 np9Var = (np9) sparseArray.get(i8);
                if (np9Var == null) {
                    Log.w("MR2Provider", "Pending callback not found for control request.");
                    return;
                }
                sparseArray.remove(i8);
                if (i7 == 3) {
                    np9Var.b((Bundle) obj2);
                    return;
                } else {
                    if (i7 == 4) {
                        np9.a(peekData != null ? peekData.getString("error") : null, (Bundle) obj2);
                        return;
                    }
                    return;
                }
            case 7:
                e77 e77Var = (e77) this.b;
                c1 c1Var = e77Var.Q;
                int i9 = message.what;
                if (i9 == 1) {
                    e77Var.e((List) message.obj);
                    return;
                }
                if (i9 == 2) {
                    if (e77Var.r.isEmpty()) {
                        e77Var.i(2);
                        c1Var.removeMessages(2);
                        c1Var.removeMessages(3);
                        c1Var.sendMessageDelayed(c1Var.obtainMessage(3), 15000L);
                        return;
                    }
                    return;
                }
                if (i9 == 3 && e77Var.r.isEmpty()) {
                    e77Var.i(3);
                    c1Var.removeMessages(2);
                    c1Var.removeMessages(3);
                    c1Var.removeMessages(1);
                    e77Var.f.h(e77Var.h);
                    return;
                }
                return;
            case 8:
                if (message.what == 1) {
                    a87 a87Var = (a87) this.b;
                    List list = (List) message.obj;
                    a87Var.J = SystemClock.uptimeMillis();
                    a87Var.s.clear();
                    a87Var.s.addAll(list);
                    a87Var.w.D();
                    return;
                }
                return;
            case 9:
                l87 l87Var = (l87) this.b;
                int i10 = message.what;
                if (i10 == 1) {
                    l87Var.n();
                    return;
                } else {
                    if (i10 != 2 || l87Var.Q == null) {
                        return;
                    }
                    l87Var.Q = null;
                    l87Var.o();
                    return;
                }
            case 10:
                q87 q87Var = (q87) this.b;
                int i11 = message.what;
                if (i11 != 1) {
                    if (i11 == 2) {
                        q87Var.b = false;
                        q87Var.f((v77) q87Var.h);
                        return;
                    }
                    return;
                }
                q87Var.c = false;
                qoh qohVar = (qoh) q87Var.f;
                if (qohVar != null) {
                    ww4 ww4Var = (ww4) q87Var.n;
                    ob5 ob5Var = (ob5) qohVar.a;
                    w87 d = ob5Var.d(q87Var);
                    if (d != null) {
                        ob5Var.m(d, ww4Var);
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
                l97 l97Var = (l97) message.obj;
                fa7 fa7Var = (fa7) this.b;
                if (fa7Var.a0(l97Var)) {
                    k97 k97Var = l97Var.e;
                    k97Var.getClass();
                    k97Var.e();
                    fa7Var.k0(l97Var);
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
