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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class bi7 implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bi7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        ufd ufdVar;
        int i;
        switch (this.a) {
            case 0:
                nx nxVar = (nx) this.b;
                nxVar.d.set(true);
                try {
                    Process.setThreadPriority(10);
                    nxVar.a();
                    Binder.flushPendingCommands();
                    return null;
                } catch (Throwable th) {
                    try {
                        nxVar.c.set(true);
                        throw th;
                    } finally {
                        nxVar.b(null);
                    }
                }
            case 1:
                ArrayList arrayList = new ArrayList();
                Iterator it = ((js) ((ShortcutInfoCompatSaverImpl) this.b).b.values()).iterator();
                while (true) {
                    ms msVar = (ms) it;
                    if (!msVar.hasNext()) {
                        return arrayList;
                    }
                    tma tmaVar = ((zma) msVar.next()).c;
                    tma tmaVar2 = new tma();
                    tmaVar2.a = tmaVar.a;
                    tmaVar2.b = tmaVar.b;
                    Intent[] intentArr = tmaVar.c;
                    tmaVar2.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                    tmaVar2.d = tmaVar.d;
                    tmaVar2.e = tmaVar.e;
                    tmaVar2.f = tmaVar.f;
                    tmaVar2.g = tmaVar.g;
                    tmaVar2.h = tmaVar.h;
                    tmaVar2.k = tmaVar.k;
                    tmaVar2.l = tmaVar.l;
                    tmaVar2.m = tmaVar.m;
                    z88[] z88VarArr = tmaVar.i;
                    if (z88VarArr != null) {
                        tmaVar2.i = (z88[]) Arrays.copyOf(z88VarArr, z88VarArr.length);
                    }
                    if (tmaVar.j != null) {
                        tmaVar2.j = new HashSet(tmaVar.j);
                    }
                    PersistableBundle persistableBundle = tmaVar.n;
                    if (persistableBundle != null) {
                        tmaVar2.n = persistableBundle;
                    }
                    if (TextUtils.isEmpty(tmaVar2.e)) {
                        kr5.i("Shortcut must have a non-empty label");
                        return null;
                    }
                    Intent[] intentArr2 = tmaVar2.c;
                    if (intentArr2 != null && intentArr2.length != 0) {
                        arrayList.add(tmaVar2);
                    }
                }
                kr5.i("Shortcut must have an intent");
                return null;
            case 2:
                return BitmapFactory.decodeFile(((zma) this.b).b);
            case 3:
                kkd kkdVar = (kkd) this.b;
                vh0 vh0Var = kkdVar.d;
                synchronized (vh0Var.a) {
                    if (vh0Var.b != 3) {
                        boolean z = vh0Var.b == 1;
                        synchronized (vh0Var.a) {
                            ufdVar = vh0Var.i;
                        }
                        vh0 vh0Var2 = kkdVar.d;
                        if (ufdVar == null) {
                            vh0Var2.k(0);
                            gi0 gi0Var = erd.h;
                            vh0Var2.j(ep7.r1, gi0Var);
                            kkdVar.c(gi0Var);
                        } else {
                            String packageName = vh0Var2.g.getPackageName();
                            int i2 = 25;
                            int i3 = 3;
                            int i4 = 25;
                            while (true) {
                                if (i4 >= 3) {
                                    try {
                                        jfd jfdVar = (jfd) ufdVar;
                                        Parcel X = jfdVar.X();
                                        X.writeInt(i4);
                                        X.writeString(packageName);
                                        X.writeString("subs");
                                        Parcel Y = jfdVar.Y(X, 1);
                                        int readInt = Y.readInt();
                                        Y.recycle();
                                        if (readInt == 0) {
                                            lod.g("BillingClient", "highestLevelSupportedForSubs: " + i4);
                                            i3 = readInt;
                                        } else {
                                            i4--;
                                            i3 = readInt;
                                        }
                                    } catch (Exception e) {
                                        lod.i("BillingClient", "Exception while checking if billing is supported; try to reconnect", e);
                                        boolean z2 = e instanceof DeadObjectException;
                                        int i5 = z2 ? 91 : e instanceof RemoteException ? 90 : e instanceof SecurityException ? 92 : 42;
                                        String a = km8.c(i5, 42) ? mqd.a(e) : null;
                                        kkdVar.d.k(0);
                                        kkdVar.b(z2 ? erd.h : erd.f, i5, a, z);
                                        kkdVar.c(z2 ? erd.h : erd.f);
                                    }
                                } else {
                                    i4 = 0;
                                }
                            }
                            vh0Var2.k = i4 >= 3;
                            if (i4 < 3) {
                                lod.g("BillingClient", "In-app billing API does not support subscription on this device.");
                                i = 9;
                            } else {
                                i = 1;
                            }
                            while (true) {
                                if (i2 >= 3) {
                                    jfd jfdVar2 = (jfd) ufdVar;
                                    Parcel X2 = jfdVar2.X();
                                    X2.writeInt(i2);
                                    X2.writeString(packageName);
                                    X2.writeString("inapp");
                                    Parcel Y2 = jfdVar2.Y(X2, 1);
                                    int readInt2 = Y2.readInt();
                                    Y2.recycle();
                                    if (readInt2 == 0) {
                                        vh0Var2.l = i2;
                                        lod.g("BillingClient", "mHighestLevelSupportedForInApp: " + i2);
                                        i3 = readInt2;
                                    } else {
                                        i2--;
                                        i3 = readInt2;
                                    }
                                }
                            }
                            int i6 = vh0Var2.l;
                            vh0Var2.l = i6;
                            vh0Var2.w = i6 >= 26;
                            vh0Var2.v = i6 >= 24;
                            vh0Var2.u = i6 >= 21;
                            vh0Var2.t = i6 >= 20;
                            vh0Var2.s = i6 >= 19;
                            vh0Var2.r = i6 >= 17;
                            vh0Var2.q = i6 >= 16;
                            vh0Var2.p = i6 >= 15;
                            vh0Var2.o = i6 >= 14;
                            vh0Var2.n = i6 >= 9;
                            vh0Var2.m = i6 >= 6;
                            if (i6 < 3) {
                                lod.h("BillingClient", "In-app billing API version 3 is not supported on this device.");
                                i = 36;
                            }
                            vh0.p(vh0Var2, i3);
                            if (i3 != 0) {
                                gi0 gi0Var2 = erd.a;
                                kkdVar.b(gi0Var2, i, null, z);
                                kkdVar.c(gi0Var2);
                            } else {
                                try {
                                    Long a2 = kkdVar.a(z);
                                    if (z) {
                                        bpe s = tpe.s();
                                        s.b();
                                        tpe.r((tpe) s.b, 6);
                                        jye r = rye.r();
                                        r.c(false);
                                        r.d();
                                        if (a2 != null) {
                                            long longValue = a2.longValue();
                                            r.b();
                                            rye.p((rye) r.b, longValue);
                                        }
                                        vh0 vh0Var3 = kkdVar.d;
                                        s.b();
                                        tpe.q((tpe) s.b, (rye) r.a());
                                        vh0Var3.i((tpe) s.a());
                                    } else {
                                        cxe p = nxe.p();
                                        aqe s2 = tqe.s();
                                        s2.b();
                                        tqe.r((tqe) s2.b, 0);
                                        p.b();
                                        nxe.n((nxe) p.b, (tqe) s2.a());
                                        if (a2 != null) {
                                            long longValue2 = a2.longValue();
                                            p.b();
                                            nxe.o((nxe) p.b, longValue2);
                                        }
                                        kkdVar.d.h.o((nxe) p.a());
                                    }
                                } catch (Throwable th2) {
                                    lod.i("BillingClient", "Unable to log.", th2);
                                }
                                kkdVar.c(erd.g);
                            }
                        }
                    }
                }
                return null;
            case 4:
                return ((Context) this.b).getSharedPreferences("google_sdk_flags", 0);
            case 5:
                return x36.c.a(((g5f) this.b).g);
            case 6:
                return x36.c.a(((t8f) this.b).g);
            case 7:
                return x36.c.a(((nbf) this.b).g);
            case 8:
                return x36.c.a(((ukf) this.b).a);
            default:
                return x36.c.a(((fmf) this.b).g);
        }
    }
}
