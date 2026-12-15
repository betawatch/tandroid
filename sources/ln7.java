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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ln7 implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ln7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:183:0x0329, code lost:
    
        ji6.j("Shortcut must have an intent");
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:?, code lost:
    
        return null;
     */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object call() {
        bod bodVar;
        int i;
        switch (this.a) {
            case 0:
                ly lyVar = (ly) this.b;
                lyVar.d.set(true);
                try {
                    Process.setThreadPriority(10);
                    lyVar.a();
                    Binder.flushPendingCommands();
                    return null;
                } catch (Throwable th) {
                    try {
                        lyVar.c.set(true);
                        throw th;
                    } finally {
                        lyVar.b(null);
                    }
                }
            case 1:
                ArrayList arrayList = new ArrayList();
                Iterator it = ((jt) ((ShortcutInfoCompatSaverImpl) this.b).b.values()).iterator();
                while (true) {
                    mt mtVar = (mt) it;
                    if (!mtVar.hasNext()) {
                        return arrayList;
                    }
                    uta utaVar = ((aua) mtVar.next()).c;
                    uta utaVar2 = new uta();
                    utaVar2.a = utaVar.a;
                    utaVar2.b = utaVar.b;
                    Intent[] intentArr = utaVar.c;
                    utaVar2.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                    utaVar2.d = utaVar.d;
                    utaVar2.e = utaVar.e;
                    utaVar2.f = utaVar.f;
                    utaVar2.g = utaVar.g;
                    utaVar2.h = utaVar.h;
                    utaVar2.k = utaVar.k;
                    utaVar2.l = utaVar.l;
                    utaVar2.m = utaVar.m;
                    uf8[] uf8VarArr = utaVar.i;
                    if (uf8VarArr != null) {
                        utaVar2.i = (uf8[]) Arrays.copyOf(uf8VarArr, uf8VarArr.length);
                    }
                    if (utaVar.j != null) {
                        utaVar2.j = new HashSet(utaVar.j);
                    }
                    PersistableBundle persistableBundle = utaVar.n;
                    if (persistableBundle != null) {
                        utaVar2.n = persistableBundle;
                    }
                    if (TextUtils.isEmpty(utaVar2.e)) {
                        ji6.j("Shortcut must have a non-empty label");
                        return null;
                    }
                    Intent[] intentArr2 = utaVar2.c;
                    if (intentArr2 != null && intentArr2.length != 0) {
                        arrayList.add(utaVar2);
                    }
                }
                break;
            case 2:
                return BitmapFactory.decodeFile(((aua) this.b).b);
            case 3:
                ssd ssdVar = (ssd) this.b;
                ej0 ej0Var = ssdVar.e;
                synchronized (ej0Var.a) {
                    if (ej0Var.b != 3) {
                        boolean z = ej0Var.b == 1;
                        synchronized (ej0Var.a) {
                            bodVar = ej0Var.i;
                        }
                        ej0 ej0Var2 = ssdVar.e;
                        if (bodVar == null) {
                            ej0Var2.k(0);
                            int i2 = ssdVar.d;
                            qj0 qj0Var = mzd.h;
                            ej0Var2.j(uv7.r1, i2, qj0Var);
                            ssdVar.c(qj0Var);
                        } else {
                            String packageName = ej0Var2.g.getPackageName();
                            int i3 = 25;
                            int i4 = 3;
                            int i5 = 25;
                            while (true) {
                                if (i5 >= 3) {
                                    try {
                                        qnd qndVar = (qnd) bodVar;
                                        Parcel X = qndVar.X();
                                        X.writeInt(i5);
                                        X.writeString(packageName);
                                        X.writeString("subs");
                                        Parcel Y = qndVar.Y(X, 1);
                                        int readInt = Y.readInt();
                                        Y.recycle();
                                        if (readInt == 0) {
                                            swd.g("BillingClient", "highestLevelSupportedForSubs: " + i5);
                                            i4 = readInt;
                                        } else {
                                            i5--;
                                            i4 = readInt;
                                        }
                                    } catch (Exception e) {
                                        swd.i("BillingClient", "Exception while checking if billing is supported; try to reconnect", e);
                                        boolean z2 = e instanceof DeadObjectException;
                                        int i6 = z2 ? 91 : e instanceof RemoteException ? 90 : e instanceof SecurityException ? 92 : 42;
                                        String a = ft8.c(i6, 42) ? uyd.a(e) : null;
                                        ssdVar.e.k(0);
                                        ssdVar.b(z2 ? mzd.h : mzd.f, i6, a, z);
                                        ssdVar.c(z2 ? mzd.h : mzd.f);
                                    }
                                } else {
                                    i5 = 0;
                                }
                            }
                            ej0Var2.k = i5 >= 3;
                            if (i5 < 3) {
                                swd.g("BillingClient", "In-app billing API does not support subscription on this device.");
                                i = 9;
                            } else {
                                i = 1;
                            }
                            while (true) {
                                if (i3 >= 3) {
                                    qnd qndVar2 = (qnd) bodVar;
                                    Parcel X2 = qndVar2.X();
                                    X2.writeInt(i3);
                                    X2.writeString(packageName);
                                    X2.writeString("inapp");
                                    Parcel Y2 = qndVar2.Y(X2, 1);
                                    int readInt2 = Y2.readInt();
                                    Y2.recycle();
                                    if (readInt2 == 0) {
                                        ej0Var2.l = i3;
                                        swd.g("BillingClient", "mHighestLevelSupportedForInApp: " + i3);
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
                                swd.h("BillingClient", "In-app billing API version 3 is not supported on this device.");
                                i = 36;
                            }
                            ej0.p(ej0Var2, i4);
                            if (i4 != 0) {
                                qj0 qj0Var2 = mzd.a;
                                ssdVar.b(qj0Var2, i, null, z);
                                ssdVar.c(qj0Var2);
                            } else {
                                try {
                                    Long a2 = ssdVar.a(z);
                                    if (z) {
                                        hxe s = zxe.s();
                                        s.b();
                                        zxe.r((zxe) s.b, 6);
                                        p6f r = x6f.r();
                                        int i8 = ssdVar.d;
                                        r.c(i8 > 0);
                                        r.d(i8);
                                        if (a2 != null) {
                                            long longValue = a2.longValue();
                                            r.b();
                                            x6f.p((x6f) r.b, longValue);
                                        }
                                        ej0 ej0Var3 = ssdVar.e;
                                        s.b();
                                        zxe.q((zxe) s.b, (x6f) r.a());
                                        ej0Var3.i((zxe) s.a());
                                    } else {
                                        i5f p = t5f.p();
                                        gye s2 = zye.s();
                                        s2.b();
                                        zye.r((zye) s2.b, 0);
                                        p.b();
                                        t5f.n((t5f) p.b, (zye) s2.a());
                                        if (a2 != null) {
                                            long longValue2 = a2.longValue();
                                            p.b();
                                            t5f.o((t5f) p.b, longValue2);
                                        }
                                        ssdVar.e.h.H((t5f) p.a());
                                    }
                                } catch (Throwable th2) {
                                    swd.i("BillingClient", "Unable to log.", th2);
                                }
                                ssdVar.c(mzd.g);
                            }
                        }
                    }
                }
                return null;
            case 4:
                return ((Context) this.b).getSharedPreferences("google_sdk_flags", 0);
            case 5:
                return n96.c.a(((ndf) this.b).g);
            case 6:
                return n96.c.a(((zgf) this.b).g);
            case 7:
                return n96.c.a(((ujf) this.b).g);
            case 8:
                return n96.c.a(((btf) this.b).a);
            default:
                return n96.c.a(((muf) this.b).g);
        }
    }
}
