// default package

import android.content.Context;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.os.Binder;
import android.os.DeadObjectException;
import android.os.Parcel;
import android.os.PersistableBundle;
import android.os.Process;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class im7 implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ im7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:183:0x0329, code lost:
    
        ih6.i("Shortcut must have an intent");
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:?, code lost:
    
        return null;
     */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object call() {
        vld vldVar;
        int i;
        switch (this.a) {
            case 0:
                ky kyVar = (ky) this.b;
                kyVar.d.set(true);
                try {
                    Process.setThreadPriority(10);
                    kyVar.a();
                    Binder.flushPendingCommands();
                    return null;
                } catch (Throwable th) {
                    try {
                        kyVar.c.set(true);
                        throw th;
                    } finally {
                        kyVar.b(null);
                    }
                }
            case 1:
                ArrayList arrayList = new ArrayList();
                Iterator it = ((ht) ((ShortcutInfoCompatSaverImpl) this.b).b.values()).iterator();
                while (true) {
                    lt ltVar = (lt) it;
                    if (!ltVar.hasNext()) {
                        return arrayList;
                    }
                    fsa fsaVar = ((lsa) ltVar.next()).c;
                    fsa fsaVar2 = new fsa();
                    fsaVar2.a = fsaVar.a;
                    fsaVar2.b = fsaVar.b;
                    Intent[] intentArr = fsaVar.c;
                    fsaVar2.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                    fsaVar2.d = fsaVar.d;
                    fsaVar2.e = fsaVar.e;
                    fsaVar2.f = fsaVar.f;
                    fsaVar2.g = fsaVar.g;
                    fsaVar2.h = fsaVar.h;
                    fsaVar2.k = fsaVar.k;
                    fsaVar2.l = fsaVar.l;
                    fsaVar2.m = fsaVar.m;
                    me8[] me8VarArr = fsaVar.i;
                    if (me8VarArr != null) {
                        fsaVar2.i = (me8[]) Arrays.copyOf(me8VarArr, me8VarArr.length);
                    }
                    if (fsaVar.j != null) {
                        fsaVar2.j = new HashSet(fsaVar.j);
                    }
                    PersistableBundle persistableBundle = fsaVar.n;
                    if (persistableBundle != null) {
                        fsaVar2.n = persistableBundle;
                    }
                    if (TextUtils.isEmpty(fsaVar2.e)) {
                        ih6.i("Shortcut must have a non-empty label");
                        return null;
                    }
                    Intent[] intentArr2 = fsaVar2.c;
                    if (intentArr2 != null && intentArr2.length != 0) {
                        arrayList.add(fsaVar2);
                    }
                }
                break;
            case 2:
                return BitmapFactory.decodeFile(((lsa) this.b).b);
            case 3:
                mqd mqdVar = (mqd) this.b;
                ej0 ej0Var = mqdVar.e;
                synchronized (ej0Var.a) {
                    if (ej0Var.b != 3) {
                        boolean z = ej0Var.b == 1;
                        synchronized (ej0Var.a) {
                            vldVar = ej0Var.i;
                        }
                        ej0 ej0Var2 = mqdVar.e;
                        if (vldVar == null) {
                            ej0Var2.k(0);
                            int i2 = mqdVar.d;
                            qj0 qj0Var = gxd.h;
                            ej0Var2.j(ru7.r1, i2, qj0Var);
                            mqdVar.c(qj0Var);
                        } else {
                            String packageName = ej0Var2.g.getPackageName();
                            int i3 = 25;
                            int i4 = 3;
                            int i5 = 25;
                            while (true) {
                                if (i5 >= 3) {
                                    try {
                                        kld kldVar = (kld) vldVar;
                                        Parcel X = kldVar.X();
                                        X.writeInt(i5);
                                        X.writeString(packageName);
                                        X.writeString("subs");
                                        Parcel Y = kldVar.Y(X, 1);
                                        int readInt = Y.readInt();
                                        Y.recycle();
                                        if (readInt == 0) {
                                            nud.g("BillingClient", "highestLevelSupportedForSubs: " + i5);
                                            i4 = readInt;
                                        } else {
                                            i5--;
                                            i4 = readInt;
                                        }
                                    } catch (Exception e) {
                                        nud.i("BillingClient", "Exception while checking if billing is supported; try to reconnect", e);
                                        boolean z2 = e instanceof DeadObjectException;
                                        int i6 = z2 ? 91 : e instanceof RemoteException ? 90 : e instanceof SecurityException ? 92 : 42;
                                        String a = zr8.c(i6, 42) ? owd.a(e) : null;
                                        mqdVar.e.k(0);
                                        mqdVar.b(z2 ? gxd.h : gxd.f, i6, a, z);
                                        mqdVar.c(z2 ? gxd.h : gxd.f);
                                    }
                                } else {
                                    i5 = 0;
                                }
                            }
                            ej0Var2.k = i5 >= 3;
                            if (i5 < 3) {
                                nud.g("BillingClient", "In-app billing API does not support subscription on this device.");
                                i = 9;
                            } else {
                                i = 1;
                            }
                            while (true) {
                                if (i3 >= 3) {
                                    kld kldVar2 = (kld) vldVar;
                                    Parcel X2 = kldVar2.X();
                                    X2.writeInt(i3);
                                    X2.writeString(packageName);
                                    X2.writeString("inapp");
                                    Parcel Y2 = kldVar2.Y(X2, 1);
                                    int readInt2 = Y2.readInt();
                                    Y2.recycle();
                                    if (readInt2 == 0) {
                                        ej0Var2.l = i3;
                                        nud.g("BillingClient", "mHighestLevelSupportedForInApp: " + i3);
                                        i4 = readInt2;
                                    } else {
                                        i3--;
                                        i4 = readInt2;
                                    }
                                }
                            }
                            int i7 = ej0Var2.l;
                            ej0Var2.l = i7;
                            ej0Var2.w = i7 >= 26;
                            ej0Var2.v = i7 >= 24;
                            ej0Var2.u = i7 >= 21;
                            ej0Var2.t = i7 >= 20;
                            ej0Var2.s = i7 >= 19;
                            ej0Var2.r = i7 >= 17;
                            ej0Var2.q = i7 >= 16;
                            ej0Var2.p = i7 >= 15;
                            ej0Var2.o = i7 >= 14;
                            ej0Var2.n = i7 >= 9;
                            ej0Var2.m = i7 >= 6;
                            if (i7 < 3) {
                                nud.h("BillingClient", "In-app billing API version 3 is not supported on this device.");
                                i = 36;
                            }
                            ej0.p(ej0Var2, i4);
                            if (i4 != 0) {
                                qj0 qj0Var2 = gxd.a;
                                mqdVar.b(qj0Var2, i, null, z);
                                mqdVar.c(qj0Var2);
                            } else {
                                try {
                                    Long a2 = mqdVar.a(z);
                                    if (z) {
                                        ave s = sve.s();
                                        s.b();
                                        sve.r((sve) s.b, 6);
                                        i4f r = q4f.r();
                                        int i8 = mqdVar.d;
                                        r.c(i8 > 0);
                                        r.d(i8);
                                        if (a2 != null) {
                                            long longValue = a2.longValue();
                                            r.b();
                                            q4f.p((q4f) r.b, longValue);
                                        }
                                        ej0 ej0Var3 = mqdVar.e;
                                        s.b();
                                        sve.q((sve) s.b, (q4f) r.a());
                                        ej0Var3.i((sve) s.a());
                                    } else {
                                        b3f p = m3f.p();
                                        zve s2 = swe.s();
                                        s2.b();
                                        swe.r((swe) s2.b, 0);
                                        p.b();
                                        m3f.n((m3f) p.b, (swe) s2.a());
                                        if (a2 != null) {
                                            long longValue2 = a2.longValue();
                                            p.b();
                                            m3f.o((m3f) p.b, longValue2);
                                        }
                                        mqdVar.e.h.G((m3f) p.a());
                                    }
                                } catch (Throwable th2) {
                                    nud.i("BillingClient", "Unable to log.", th2);
                                }
                                mqdVar.c(gxd.g);
                            }
                        }
                    }
                }
                return null;
            case 4:
                return ((Context) this.b).getSharedPreferences("google_sdk_flags", 0);
            case 5:
                return m86.c.a(((hbf) this.b).g);
            case 6:
                return m86.c.a(((tef) this.b).g);
            case 7:
                return m86.c.a(((ohf) this.b).g);
            case 8:
                return m86.c.a(((uqf) this.b).a);
            default:
                return m86.c.a(((fsf) this.b).g);
        }
    }
}
