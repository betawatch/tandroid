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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class pl7 implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pl7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:183:0x0329, code lost:
    
        eg6.i("Shortcut must have an intent");
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:?, code lost:
    
        return null;
     */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object call() {
        jld jldVar;
        int i;
        switch (this.a) {
            case 0:
                gy gyVar = (gy) this.b;
                gyVar.d.set(true);
                try {
                    Process.setThreadPriority(10);
                    gyVar.a();
                    Binder.flushPendingCommands();
                    return null;
                } catch (Throwable th) {
                    try {
                        gyVar.c.set(true);
                        throw th;
                    } finally {
                        gyVar.b(null);
                    }
                }
            case 1:
                ArrayList arrayList = new ArrayList();
                Iterator it = ((bt) ((ShortcutInfoCompatSaverImpl) this.b).b.values()).iterator();
                while (true) {
                    et etVar = (et) it;
                    if (!etVar.hasNext()) {
                        return arrayList;
                    }
                    rra rraVar = ((xra) etVar.next()).c;
                    rra rraVar2 = new rra();
                    rraVar2.a = rraVar.a;
                    rraVar2.b = rraVar.b;
                    Intent[] intentArr = rraVar.c;
                    rraVar2.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                    rraVar2.d = rraVar.d;
                    rraVar2.e = rraVar.e;
                    rraVar2.f = rraVar.f;
                    rraVar2.g = rraVar.g;
                    rraVar2.h = rraVar.h;
                    rraVar2.k = rraVar.k;
                    rraVar2.l = rraVar.l;
                    rraVar2.m = rraVar.m;
                    qd8[] qd8VarArr = rraVar.i;
                    if (qd8VarArr != null) {
                        rraVar2.i = (qd8[]) Arrays.copyOf(qd8VarArr, qd8VarArr.length);
                    }
                    if (rraVar.j != null) {
                        rraVar2.j = new HashSet(rraVar.j);
                    }
                    PersistableBundle persistableBundle = rraVar.n;
                    if (persistableBundle != null) {
                        rraVar2.n = persistableBundle;
                    }
                    if (TextUtils.isEmpty(rraVar2.e)) {
                        eg6.i("Shortcut must have a non-empty label");
                        return null;
                    }
                    Intent[] intentArr2 = rraVar2.c;
                    if (intentArr2 != null && intentArr2.length != 0) {
                        arrayList.add(rraVar2);
                    }
                }
                break;
            case 2:
                return BitmapFactory.decodeFile(((xra) this.b).b);
            case 3:
                aqd aqdVar = (aqd) this.b;
                yi0 yi0Var = aqdVar.e;
                synchronized (yi0Var.a) {
                    if (yi0Var.b != 3) {
                        boolean z = yi0Var.b == 1;
                        synchronized (yi0Var.a) {
                            jldVar = yi0Var.i;
                        }
                        yi0 yi0Var2 = aqdVar.e;
                        if (jldVar == null) {
                            yi0Var2.k(0);
                            int i2 = aqdVar.d;
                            kj0 kj0Var = uwd.h;
                            yi0Var2.j(yt7.r1, i2, kj0Var);
                            aqdVar.c(kj0Var);
                        } else {
                            String packageName = yi0Var2.g.getPackageName();
                            int i3 = 25;
                            int i4 = 3;
                            int i5 = 25;
                            while (true) {
                                if (i5 >= 3) {
                                    try {
                                        ykd ykdVar = (ykd) jldVar;
                                        Parcel X = ykdVar.X();
                                        X.writeInt(i5);
                                        X.writeString(packageName);
                                        X.writeString("subs");
                                        Parcel Y = ykdVar.Y(X, 1);
                                        int readInt = Y.readInt();
                                        Y.recycle();
                                        if (readInt == 0) {
                                            bud.g("BillingClient", "highestLevelSupportedForSubs: " + i5);
                                            i4 = readInt;
                                        } else {
                                            i5--;
                                            i4 = readInt;
                                        }
                                    } catch (Exception e) {
                                        bud.i("BillingClient", "Exception while checking if billing is supported; try to reconnect", e);
                                        boolean z2 = e instanceof DeadObjectException;
                                        int i6 = z2 ? 91 : e instanceof RemoteException ? 90 : e instanceof SecurityException ? 92 : 42;
                                        String a = er8.c(i6, 42) ? cwd.a(e) : null;
                                        aqdVar.e.k(0);
                                        aqdVar.b(z2 ? uwd.h : uwd.f, i6, a, z);
                                        aqdVar.c(z2 ? uwd.h : uwd.f);
                                    }
                                } else {
                                    i5 = 0;
                                }
                            }
                            yi0Var2.k = i5 >= 3;
                            if (i5 < 3) {
                                bud.g("BillingClient", "In-app billing API does not support subscription on this device.");
                                i = 9;
                            } else {
                                i = 1;
                            }
                            while (true) {
                                if (i3 >= 3) {
                                    ykd ykdVar2 = (ykd) jldVar;
                                    Parcel X2 = ykdVar2.X();
                                    X2.writeInt(i3);
                                    X2.writeString(packageName);
                                    X2.writeString("inapp");
                                    Parcel Y2 = ykdVar2.Y(X2, 1);
                                    int readInt2 = Y2.readInt();
                                    Y2.recycle();
                                    if (readInt2 == 0) {
                                        yi0Var2.l = i3;
                                        bud.g("BillingClient", "mHighestLevelSupportedForInApp: " + i3);
                                        i4 = readInt2;
                                    } else {
                                        i3--;
                                        i4 = readInt2;
                                    }
                                }
                            }
                            int i7 = yi0Var2.l;
                            yi0Var2.l = i7;
                            yi0Var2.w = i7 >= 26;
                            yi0Var2.v = i7 >= 24;
                            yi0Var2.u = i7 >= 21;
                            yi0Var2.t = i7 >= 20;
                            yi0Var2.s = i7 >= 19;
                            yi0Var2.r = i7 >= 17;
                            yi0Var2.q = i7 >= 16;
                            yi0Var2.p = i7 >= 15;
                            yi0Var2.o = i7 >= 14;
                            yi0Var2.n = i7 >= 9;
                            yi0Var2.m = i7 >= 6;
                            if (i7 < 3) {
                                bud.h("BillingClient", "In-app billing API version 3 is not supported on this device.");
                                i = 36;
                            }
                            yi0.p(yi0Var2, i4);
                            if (i4 != 0) {
                                kj0 kj0Var2 = uwd.a;
                                aqdVar.b(kj0Var2, i, null, z);
                                aqdVar.c(kj0Var2);
                            } else {
                                try {
                                    Long a2 = aqdVar.a(z);
                                    if (z) {
                                        pue s = hve.s();
                                        s.b();
                                        hve.r((hve) s.b, 6);
                                        x3f r = f4f.r();
                                        int i8 = aqdVar.d;
                                        r.c(i8 > 0);
                                        r.d(i8);
                                        if (a2 != null) {
                                            long longValue = a2.longValue();
                                            r.b();
                                            f4f.p((f4f) r.b, longValue);
                                        }
                                        yi0 yi0Var3 = aqdVar.e;
                                        s.b();
                                        hve.q((hve) s.b, (f4f) r.a());
                                        yi0Var3.i((hve) s.a());
                                    } else {
                                        q2f p = b3f.p();
                                        ove s2 = hwe.s();
                                        s2.b();
                                        hwe.r((hwe) s2.b, 0);
                                        p.b();
                                        b3f.n((b3f) p.b, (hwe) s2.a());
                                        if (a2 != null) {
                                            long longValue2 = a2.longValue();
                                            p.b();
                                            b3f.o((b3f) p.b, longValue2);
                                        }
                                        aqdVar.e.h.E((b3f) p.a());
                                    }
                                } catch (Throwable th2) {
                                    bud.i("BillingClient", "Unable to log.", th2);
                                }
                                aqdVar.c(uwd.g);
                            }
                        }
                    }
                }
                return null;
            case 4:
                return ((Context) this.b).getSharedPreferences("google_sdk_flags", 0);
            case 5:
                return h76.c.a(((waf) this.b).g);
            case 6:
                return h76.c.a(((ief) this.b).g);
            case 7:
                return h76.c.a(((dhf) this.b).g);
            case 8:
                return h76.c.a(((jqf) this.b).a);
            default:
                return h76.c.a(((urf) this.b).g);
        }
    }
}
