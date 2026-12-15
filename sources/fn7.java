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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class fn7 implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fn7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:183:0x0329, code lost:
    
        ei6.j("Shortcut must have an intent");
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:?, code lost:
    
        return null;
     */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object call() {
        ond ondVar;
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
                    ota otaVar = ((uta) mtVar.next()).c;
                    ota otaVar2 = new ota();
                    otaVar2.a = otaVar.a;
                    otaVar2.b = otaVar.b;
                    Intent[] intentArr = otaVar.c;
                    otaVar2.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                    otaVar2.d = otaVar.d;
                    otaVar2.e = otaVar.e;
                    otaVar2.f = otaVar.f;
                    otaVar2.g = otaVar.g;
                    otaVar2.h = otaVar.h;
                    otaVar2.k = otaVar.k;
                    otaVar2.l = otaVar.l;
                    otaVar2.m = otaVar.m;
                    of8[] of8VarArr = otaVar.i;
                    if (of8VarArr != null) {
                        otaVar2.i = (of8[]) Arrays.copyOf(of8VarArr, of8VarArr.length);
                    }
                    if (otaVar.j != null) {
                        otaVar2.j = new HashSet(otaVar.j);
                    }
                    PersistableBundle persistableBundle = otaVar.n;
                    if (persistableBundle != null) {
                        otaVar2.n = persistableBundle;
                    }
                    if (TextUtils.isEmpty(otaVar2.e)) {
                        ei6.j("Shortcut must have a non-empty label");
                        return null;
                    }
                    Intent[] intentArr2 = otaVar2.c;
                    if (intentArr2 != null && intentArr2.length != 0) {
                        arrayList.add(otaVar2);
                    }
                }
                break;
            case 2:
                return BitmapFactory.decodeFile(((uta) this.b).b);
            case 3:
                esd esdVar = (esd) this.b;
                ej0 ej0Var = esdVar.e;
                synchronized (ej0Var.a) {
                    if (ej0Var.b != 3) {
                        boolean z = ej0Var.b == 1;
                        synchronized (ej0Var.a) {
                            ondVar = ej0Var.i;
                        }
                        ej0 ej0Var2 = esdVar.e;
                        if (ondVar == null) {
                            ej0Var2.k(0);
                            int i2 = esdVar.d;
                            qj0 qj0Var = yyd.h;
                            ej0Var2.j(ov7.r1, i2, qj0Var);
                            esdVar.c(qj0Var);
                        } else {
                            String packageName = ej0Var2.g.getPackageName();
                            int i3 = 25;
                            int i4 = 3;
                            int i5 = 25;
                            while (true) {
                                if (i5 >= 3) {
                                    try {
                                        dnd dndVar = (dnd) ondVar;
                                        Parcel X = dndVar.X();
                                        X.writeInt(i5);
                                        X.writeString(packageName);
                                        X.writeString("subs");
                                        Parcel Y = dndVar.Y(X, 1);
                                        int readInt = Y.readInt();
                                        Y.recycle();
                                        if (readInt == 0) {
                                            ewd.g("BillingClient", "highestLevelSupportedForSubs: " + i5);
                                            i4 = readInt;
                                        } else {
                                            i5--;
                                            i4 = readInt;
                                        }
                                    } catch (Exception e) {
                                        ewd.i("BillingClient", "Exception while checking if billing is supported; try to reconnect", e);
                                        boolean z2 = e instanceof DeadObjectException;
                                        int i6 = z2 ? 91 : e instanceof RemoteException ? 90 : e instanceof SecurityException ? 92 : 42;
                                        String a = zs8.c(i6, 42) ? gyd.a(e) : null;
                                        esdVar.e.k(0);
                                        esdVar.b(z2 ? yyd.h : yyd.f, i6, a, z);
                                        esdVar.c(z2 ? yyd.h : yyd.f);
                                    }
                                } else {
                                    i5 = 0;
                                }
                            }
                            ej0Var2.k = i5 >= 3;
                            if (i5 < 3) {
                                ewd.g("BillingClient", "In-app billing API does not support subscription on this device.");
                                i = 9;
                            } else {
                                i = 1;
                            }
                            while (true) {
                                if (i3 >= 3) {
                                    dnd dndVar2 = (dnd) ondVar;
                                    Parcel X2 = dndVar2.X();
                                    X2.writeInt(i3);
                                    X2.writeString(packageName);
                                    X2.writeString("inapp");
                                    Parcel Y2 = dndVar2.Y(X2, 1);
                                    int readInt2 = Y2.readInt();
                                    Y2.recycle();
                                    if (readInt2 == 0) {
                                        ej0Var2.l = i3;
                                        ewd.g("BillingClient", "mHighestLevelSupportedForInApp: " + i3);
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
                                ewd.h("BillingClient", "In-app billing API version 3 is not supported on this device.");
                                i = 36;
                            }
                            ej0.p(ej0Var2, i4);
                            if (i4 != 0) {
                                qj0 qj0Var2 = yyd.a;
                                esdVar.b(qj0Var2, i, null, z);
                                esdVar.c(qj0Var2);
                            } else {
                                try {
                                    Long a2 = esdVar.a(z);
                                    if (z) {
                                        twe s = lxe.s();
                                        s.b();
                                        lxe.r((lxe) s.b, 6);
                                        b6f r = j6f.r();
                                        int i8 = esdVar.d;
                                        r.c(i8 > 0);
                                        r.d(i8);
                                        if (a2 != null) {
                                            long longValue = a2.longValue();
                                            r.b();
                                            j6f.p((j6f) r.b, longValue);
                                        }
                                        ej0 ej0Var3 = esdVar.e;
                                        s.b();
                                        lxe.q((lxe) s.b, (j6f) r.a());
                                        ej0Var3.i((lxe) s.a());
                                    } else {
                                        u4f p = f5f.p();
                                        sxe s2 = lye.s();
                                        s2.b();
                                        lye.r((lye) s2.b, 0);
                                        p.b();
                                        f5f.n((f5f) p.b, (lye) s2.a());
                                        if (a2 != null) {
                                            long longValue2 = a2.longValue();
                                            p.b();
                                            f5f.o((f5f) p.b, longValue2);
                                        }
                                        esdVar.e.h.L((f5f) p.a());
                                    }
                                } catch (Throwable th2) {
                                    ewd.i("BillingClient", "Unable to log.", th2);
                                }
                                esdVar.c(yyd.g);
                            }
                        }
                    }
                }
                return null;
            case 4:
                return ((Context) this.b).getSharedPreferences("google_sdk_flags", 0);
            case 5:
                return i96.c.a(((zcf) this.b).g);
            case 6:
                return i96.c.a(((lgf) this.b).g);
            case 7:
                return i96.c.a(((gjf) this.b).g);
            case 8:
                return i96.c.a(((nsf) this.b).a);
            default:
                return i96.c.a(((ytf) this.b).g);
        }
    }
}
