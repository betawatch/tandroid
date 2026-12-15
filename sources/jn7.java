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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class jn7 implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jn7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:183:0x0329, code lost:
    
        hi6.j("Shortcut must have an intent");
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:?, code lost:
    
        return null;
     */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object call() {
        znd zndVar;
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
                    sta staVar = ((yta) mtVar.next()).c;
                    sta staVar2 = new sta();
                    staVar2.a = staVar.a;
                    staVar2.b = staVar.b;
                    Intent[] intentArr = staVar.c;
                    staVar2.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                    staVar2.d = staVar.d;
                    staVar2.e = staVar.e;
                    staVar2.f = staVar.f;
                    staVar2.g = staVar.g;
                    staVar2.h = staVar.h;
                    staVar2.k = staVar.k;
                    staVar2.l = staVar.l;
                    staVar2.m = staVar.m;
                    sf8[] sf8VarArr = staVar.i;
                    if (sf8VarArr != null) {
                        staVar2.i = (sf8[]) Arrays.copyOf(sf8VarArr, sf8VarArr.length);
                    }
                    if (staVar.j != null) {
                        staVar2.j = new HashSet(staVar.j);
                    }
                    PersistableBundle persistableBundle = staVar.n;
                    if (persistableBundle != null) {
                        staVar2.n = persistableBundle;
                    }
                    if (TextUtils.isEmpty(staVar2.e)) {
                        hi6.j("Shortcut must have a non-empty label");
                        return null;
                    }
                    Intent[] intentArr2 = staVar2.c;
                    if (intentArr2 != null && intentArr2.length != 0) {
                        arrayList.add(staVar2);
                    }
                }
                break;
            case 2:
                return BitmapFactory.decodeFile(((yta) this.b).b);
            case 3:
                qsd qsdVar = (qsd) this.b;
                ej0 ej0Var = qsdVar.e;
                synchronized (ej0Var.a) {
                    if (ej0Var.b != 3) {
                        boolean z = ej0Var.b == 1;
                        synchronized (ej0Var.a) {
                            zndVar = ej0Var.i;
                        }
                        ej0 ej0Var2 = qsdVar.e;
                        if (zndVar == null) {
                            ej0Var2.k(0);
                            int i2 = qsdVar.d;
                            qj0 qj0Var = kzd.h;
                            ej0Var2.j(sv7.r1, i2, qj0Var);
                            qsdVar.c(qj0Var);
                        } else {
                            String packageName = ej0Var2.g.getPackageName();
                            int i3 = 25;
                            int i4 = 3;
                            int i5 = 25;
                            while (true) {
                                if (i5 >= 3) {
                                    try {
                                        ond ondVar = (ond) zndVar;
                                        Parcel X = ondVar.X();
                                        X.writeInt(i5);
                                        X.writeString(packageName);
                                        X.writeString("subs");
                                        Parcel Y = ondVar.Y(X, 1);
                                        int readInt = Y.readInt();
                                        Y.recycle();
                                        if (readInt == 0) {
                                            qwd.g("BillingClient", "highestLevelSupportedForSubs: " + i5);
                                            i4 = readInt;
                                        } else {
                                            i5--;
                                            i4 = readInt;
                                        }
                                    } catch (Exception e) {
                                        qwd.i("BillingClient", "Exception while checking if billing is supported; try to reconnect", e);
                                        boolean z2 = e instanceof DeadObjectException;
                                        int i6 = z2 ? 91 : e instanceof RemoteException ? 90 : e instanceof SecurityException ? 92 : 42;
                                        String a = dt8.c(i6, 42) ? syd.a(e) : null;
                                        qsdVar.e.k(0);
                                        qsdVar.b(z2 ? kzd.h : kzd.f, i6, a, z);
                                        qsdVar.c(z2 ? kzd.h : kzd.f);
                                    }
                                } else {
                                    i5 = 0;
                                }
                            }
                            ej0Var2.k = i5 >= 3;
                            if (i5 < 3) {
                                qwd.g("BillingClient", "In-app billing API does not support subscription on this device.");
                                i = 9;
                            } else {
                                i = 1;
                            }
                            while (true) {
                                if (i3 >= 3) {
                                    ond ondVar2 = (ond) zndVar;
                                    Parcel X2 = ondVar2.X();
                                    X2.writeInt(i3);
                                    X2.writeString(packageName);
                                    X2.writeString("inapp");
                                    Parcel Y2 = ondVar2.Y(X2, 1);
                                    int readInt2 = Y2.readInt();
                                    Y2.recycle();
                                    if (readInt2 == 0) {
                                        ej0Var2.l = i3;
                                        qwd.g("BillingClient", "mHighestLevelSupportedForInApp: " + i3);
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
                                qwd.h("BillingClient", "In-app billing API version 3 is not supported on this device.");
                                i = 36;
                            }
                            ej0.p(ej0Var2, i4);
                            if (i4 != 0) {
                                qj0 qj0Var2 = kzd.a;
                                qsdVar.b(qj0Var2, i, null, z);
                                qsdVar.c(qj0Var2);
                            } else {
                                try {
                                    Long a2 = qsdVar.a(z);
                                    if (z) {
                                        fxe s = xxe.s();
                                        s.b();
                                        xxe.r((xxe) s.b, 6);
                                        n6f r = v6f.r();
                                        int i8 = qsdVar.d;
                                        r.c(i8 > 0);
                                        r.d(i8);
                                        if (a2 != null) {
                                            long longValue = a2.longValue();
                                            r.b();
                                            v6f.p((v6f) r.b, longValue);
                                        }
                                        ej0 ej0Var3 = qsdVar.e;
                                        s.b();
                                        xxe.q((xxe) s.b, (v6f) r.a());
                                        ej0Var3.i((xxe) s.a());
                                    } else {
                                        g5f p = r5f.p();
                                        eye s2 = xye.s();
                                        s2.b();
                                        xye.r((xye) s2.b, 0);
                                        p.b();
                                        r5f.n((r5f) p.b, (xye) s2.a());
                                        if (a2 != null) {
                                            long longValue2 = a2.longValue();
                                            p.b();
                                            r5f.o((r5f) p.b, longValue2);
                                        }
                                        qsdVar.e.h.H((r5f) p.a());
                                    }
                                } catch (Throwable th2) {
                                    qwd.i("BillingClient", "Unable to log.", th2);
                                }
                                qsdVar.c(kzd.g);
                            }
                        }
                    }
                }
                return null;
            case 4:
                return ((Context) this.b).getSharedPreferences("google_sdk_flags", 0);
            case 5:
                return l96.c.a(((ldf) this.b).g);
            case 6:
                return l96.c.a(((xgf) this.b).g);
            case 7:
                return l96.c.a(((sjf) this.b).g);
            case 8:
                return l96.c.a(((zsf) this.b).a);
            default:
                return l96.c.a(((kuf) this.b).g);
        }
    }
}
