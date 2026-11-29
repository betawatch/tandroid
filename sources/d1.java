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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class d1 extends Handler {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(ew6 ew6Var) {
        super(Looper.getMainLooper());
        this.a = (byte) 6;
        this.b = ew6Var;
    }

    private final void a(Message message) {
        yk2 yk2Var;
        byte b;
        Pair pair = (Pair) message.obj;
        Object obj = pair.first;
        Object obj2 = pair.second;
        int i = message.what;
        if (i == 1) {
            bc3 bc3Var = (bc3) this.b;
            si2 si2Var = bc3Var.c;
            if (obj == bc3Var.z) {
                if (bc3Var.p == 2 || bc3Var.k()) {
                    bc3Var.z = null;
                    if (obj2 instanceof Exception) {
                        si2Var.N((Exception) obj2, false);
                        return;
                    }
                    try {
                        bc3Var.b.o(((mu6) obj2).a);
                        si2Var.c = null;
                        HashSet hashSet = (HashSet) si2Var.b;
                        kq5 q = kq5.q(hashSet);
                        hashSet.clear();
                        iq5 listIterator = q.listIterator(0);
                        while (listIterator.hasNext()) {
                            bc3 bc3Var2 = (bc3) listIterator.next();
                            if (bc3Var2.n()) {
                                bc3Var2.j(true);
                            }
                        }
                        return;
                    } catch (Exception e) {
                        si2Var.N(e, true);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i == 2) {
            bc3 bc3Var3 = (bc3) this.b;
            if (obj == bc3Var3.x && bc3Var3.k()) {
                bc3Var3.x = null;
                synchronized (bc3Var3.o) {
                    tk3 tk3Var = bc3Var3.y;
                    tk3Var.getClass();
                    b = 21;
                    yk2Var = new yk2(b);
                    ((hq5) tk3Var.b).f();
                    bc3Var3.y = null;
                }
                if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
                    bc3Var3.m((Throwable) obj2, false);
                    return;
                }
                try {
                    byte[] l = bc3Var3.b.l(bc3Var3.v, ((mu6) obj2).a);
                    if (bc3Var3.w != null && l != null && l.length != 0) {
                        bc3Var3.w = l;
                    }
                    bc3Var3.p = (byte) 4;
                    bc3Var3.i(new uh2(yk2Var, b));
                } catch (Exception | NoSuchMethodError e2) {
                    bc3Var3.m(e2, true);
                }
            }
        }
    }

    private final void b(Message message) {
        bz6 bz6Var;
        az6 az6Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((az6) this.b).b) {
                bz6Var = (bz6) ((az6) this.b).d.get();
                az6Var = (az6) this.b;
                d1Var = (d1) az6Var.f;
            }
            if (bz6Var == null || az6Var != bz6Var.b() || d1Var == null) {
                return;
            }
            bz6Var.e((p07) message.obj);
            ((az6) this.b).a(bz6Var, d1Var);
            bz6Var.e(null);
        }
    }

    private final void c(Message message) {
        dz6 dz6Var;
        az6 az6Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((az6) this.b).b) {
                dz6Var = (dz6) ((az6) this.b).d.get();
                az6Var = (az6) this.b;
                d1Var = (d1) az6Var.f;
            }
            if (dz6Var == null || az6Var != dz6Var.b() || d1Var == null) {
                return;
            }
            dz6Var.d((o07) message.obj);
            ((az6) this.b).b(dz6Var, d1Var);
            dz6Var.d(null);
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
                    ((rmc) this.b).run();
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
        ty tyVar;
        ty tyVar2 = null;
        tyVar2 = null;
        tyVar2 = null;
        tyVar2 = null;
        tyVar2 = null;
        tyVar2 = null;
        switch (this.a) {
            case 0:
                if (message.what == 1) {
                    ((e1) this.b).h = message.arg1;
                    ((e1) this.b).i = false;
                    return;
                }
                return;
            case 1:
                uy uyVar = (uy) this.b;
                int i = message.what;
                if (i == 1) {
                    tyVar = (ty) message.obj;
                    try {
                        uyVar.a.queueInputBuffer(tyVar.a, 0, tyVar.b, tyVar.d, tyVar.e);
                    } catch (RuntimeException e) {
                        AtomicReference atomicReference = uyVar.d;
                        while (!atomicReference.compareAndSet(null, e) && atomicReference.get() == null) {
                        }
                    }
                } else {
                    if (i != 2) {
                        if (i == 3) {
                            uyVar.e.e();
                        } else if (i != 4) {
                            AtomicReference atomicReference2 = uyVar.d;
                            IllegalStateException illegalStateException = new IllegalStateException(String.valueOf(i));
                            while (!atomicReference2.compareAndSet(null, illegalStateException) && atomicReference2.get() == null) {
                            }
                        } else {
                            try {
                                uyVar.a.setParameters((Bundle) message.obj);
                            } catch (RuntimeException e2) {
                                AtomicReference atomicReference3 = uyVar.d;
                                while (!atomicReference3.compareAndSet(null, e2) && atomicReference3.get() == null) {
                                }
                            }
                        }
                        if (tyVar2 == null) {
                            uy.e(tyVar2);
                            return;
                        }
                        return;
                    }
                    tyVar = (ty) message.obj;
                    int i2 = tyVar.a;
                    MediaCodec.CryptoInfo cryptoInfo = tyVar.c;
                    long j = tyVar.d;
                    int i3 = tyVar.e;
                    try {
                        if (Build.VERSION.SDK_INT >= 31) {
                            uyVar.a.queueSecureInputBuffer(i2, 0, cryptoInfo, j, i3);
                        } else {
                            synchronized (uy.n) {
                                uyVar.a.queueSecureInputBuffer(i2, 0, cryptoInfo, j, i3);
                            }
                        }
                    } catch (RuntimeException e3) {
                        AtomicReference atomicReference4 = uyVar.d;
                        while (!atomicReference4.compareAndSet(null, e3) && atomicReference4.get() == null) {
                        }
                    }
                }
                tyVar2 = tyVar;
                if (tyVar2 == null) {
                }
            case 2:
                a(message);
                return;
            case 3:
                byte[] bArr = (byte[]) message.obj;
                if (bArr != null) {
                    ArrayList arrayList = ((ec3) this.b).x;
                    int size = arrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList.get(i4);
                        i4++;
                        bc3 bc3Var = (bc3) obj;
                        bc3Var.p();
                        if (Arrays.equals(bc3Var.v, bArr)) {
                            if (message.what == 2 && bc3Var.p == 4) {
                                String str = ifc.a;
                                bc3Var.j(false);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                return;
            case 4:
                jw4 jw4Var = (jw4) this.b;
                iw4 iw4Var = jw4Var.g;
                int i5 = message.what;
                if (i5 == 1) {
                    iw4Var.getClass();
                    return;
                }
                if (i5 == 2) {
                    jw4Var.f.removeMessages(3);
                    jw4Var.j = false;
                    jw4Var.k = true;
                    iw4Var.onLongPress(jw4Var.n);
                    return;
                }
                if (i5 != 3) {
                    okb.e(message, "Unknown message ");
                    return;
                }
                hw4 hw4Var = jw4Var.h;
                if (hw4Var != null) {
                    if (jw4Var.i) {
                        jw4Var.j = true;
                        return;
                    } else {
                        ((PhotoViewer) hw4Var).f1(jw4Var.n);
                        return;
                    }
                }
                return;
            case 5:
                kw4 kw4Var = (kw4) this.b;
                lw4 lw4Var = kw4Var.f;
                int i6 = message.what;
                if (i6 == 1) {
                    lw4Var.onShowPress(kw4Var.m);
                    return;
                }
                if (i6 == 2) {
                    kw4Var.e.removeMessages(3);
                    kw4Var.i = false;
                    kw4Var.j = true;
                    lw4Var.onLongPress(kw4Var.m);
                    return;
                }
                if (i6 != 3) {
                    okb.e(message, "Unknown message ");
                    return;
                }
                lw4 lw4Var2 = kw4Var.g;
                if (lw4Var2 != null) {
                    if (kw4Var.h) {
                        kw4Var.i = true;
                        return;
                    } else {
                        lw4Var2.onSingleTapConfirmed(kw4Var.m);
                        return;
                    }
                }
                return;
            case 6:
                int i7 = message.what;
                int i8 = message.arg1;
                Object obj2 = message.obj;
                Bundle peekData = message.peekData();
                SparseArray sparseArray = ((ew6) this.b).j;
                ub9 ub9Var = (ub9) sparseArray.get(i8);
                if (ub9Var == null) {
                    Log.w("MR2Provider", "Pending callback not found for control request.");
                    return;
                }
                sparseArray.remove(i8);
                if (i7 == 3) {
                    ub9Var.b((Bundle) obj2);
                    return;
                } else {
                    if (i7 == 4) {
                        ub9.a(peekData != null ? peekData.getString("error") : null, (Bundle) obj2);
                        return;
                    }
                    return;
                }
            case 7:
                mw6 mw6Var = (mw6) this.b;
                d1 d1Var = mw6Var.N;
                int i9 = message.what;
                if (i9 == 1) {
                    mw6Var.e((List) message.obj);
                    return;
                }
                if (i9 == 2) {
                    if (mw6Var.r.isEmpty()) {
                        mw6Var.i(2);
                        d1Var.removeMessages(2);
                        d1Var.removeMessages(3);
                        d1Var.sendMessageDelayed(d1Var.obtainMessage(3), 15000L);
                        return;
                    }
                    return;
                }
                if (i9 == 3 && mw6Var.r.isEmpty()) {
                    mw6Var.i(3);
                    d1Var.removeMessages(2);
                    d1Var.removeMessages(3);
                    d1Var.removeMessages(1);
                    mw6Var.f.h(mw6Var.h);
                    return;
                }
                return;
            case 8:
                if (message.what == 1) {
                    jx6 jx6Var = (jx6) this.b;
                    List list = (List) message.obj;
                    jx6Var.G = SystemClock.uptimeMillis();
                    jx6Var.s.clear();
                    jx6Var.s.addAll(list);
                    jx6Var.w.D();
                    return;
                }
                return;
            case 9:
                ux6 ux6Var = (ux6) this.b;
                int i10 = message.what;
                if (i10 == 1) {
                    ux6Var.n();
                    return;
                } else {
                    if (i10 != 2 || ux6Var.N == null) {
                        return;
                    }
                    ux6Var.N = null;
                    ux6Var.o();
                    return;
                }
            case 10:
                zx6 zx6Var = (zx6) this.b;
                int i11 = message.what;
                if (i11 != 1) {
                    if (i11 == 2) {
                        zx6Var.b = false;
                        zx6Var.f((ex6) zx6Var.h);
                        return;
                    }
                    return;
                }
                zx6Var.c = false;
                tk3 tk3Var = (tk3) zx6Var.f;
                if (tk3Var != null) {
                    ip4 ip4Var = (ip4) zx6Var.n;
                    t15 t15Var = (t15) tk3Var.b;
                    fy6 d = t15Var.d(zx6Var);
                    if (d != null) {
                        t15Var.m(d, ip4Var);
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
                uy6 uy6Var = (uy6) message.obj;
                oz6 oz6Var = (oz6) this.b;
                if (oz6Var.W(uy6Var)) {
                    ty6 ty6Var = uy6Var.e;
                    ty6Var.getClass();
                    ty6Var.e();
                    oz6Var.g0(uy6Var);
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
