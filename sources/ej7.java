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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ej7 implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ej7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        mhd mhdVar;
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
                    aoa aoaVar = ((goa) msVar.next()).c;
                    aoa aoaVar2 = new aoa();
                    aoaVar2.a = aoaVar.a;
                    aoaVar2.b = aoaVar.b;
                    Intent[] intentArr = aoaVar.c;
                    aoaVar2.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                    aoaVar2.d = aoaVar.d;
                    aoaVar2.e = aoaVar.e;
                    aoaVar2.f = aoaVar.f;
                    aoaVar2.g = aoaVar.g;
                    aoaVar2.h = aoaVar.h;
                    aoaVar2.k = aoaVar.k;
                    aoaVar2.l = aoaVar.l;
                    aoaVar2.m = aoaVar.m;
                    ga8[] ga8VarArr = aoaVar.i;
                    if (ga8VarArr != null) {
                        aoaVar2.i = (ga8[]) Arrays.copyOf(ga8VarArr, ga8VarArr.length);
                    }
                    if (aoaVar.j != null) {
                        aoaVar2.j = new HashSet(aoaVar.j);
                    }
                    PersistableBundle persistableBundle = aoaVar.n;
                    if (persistableBundle != null) {
                        aoaVar2.n = persistableBundle;
                    }
                    if (TextUtils.isEmpty(aoaVar2.e)) {
                        wd6.i("Shortcut must have a non-empty label");
                        return null;
                    }
                    Intent[] intentArr2 = aoaVar2.c;
                    if (intentArr2 != null && intentArr2.length != 0) {
                        arrayList.add(aoaVar2);
                    }
                }
                wd6.i("Shortcut must have an intent");
                return null;
            case 2:
                return BitmapFactory.decodeFile(((goa) this.b).b);
            case 3:
                cmd cmdVar = (cmd) this.b;
                vh0 vh0Var = cmdVar.d;
                synchronized (vh0Var.a) {
                    if (vh0Var.b != 3) {
                        boolean z = vh0Var.b == 1;
                        synchronized (vh0Var.a) {
                            mhdVar = vh0Var.i;
                        }
                        vh0 vh0Var2 = cmdVar.d;
                        if (mhdVar == null) {
                            vh0Var2.k(0);
                            gi0 gi0Var = wsd.h;
                            vh0Var2.j(lq7.r1, gi0Var);
                            cmdVar.c(gi0Var);
                        } else {
                            String packageName = vh0Var2.g.getPackageName();
                            int i2 = 25;
                            int i3 = 3;
                            int i4 = 25;
                            while (true) {
                                if (i4 >= 3) {
                                    try {
                                        bhd bhdVar = (bhd) mhdVar;
                                        Parcel X = bhdVar.X();
                                        X.writeInt(i4);
                                        X.writeString(packageName);
                                        X.writeString("subs");
                                        Parcel Y = bhdVar.Y(X, 1);
                                        int readInt = Y.readInt();
                                        Y.recycle();
                                        if (readInt == 0) {
                                            dqd.g("BillingClient", "highestLevelSupportedForSubs: " + i4);
                                            i3 = readInt;
                                        } else {
                                            i4--;
                                            i3 = readInt;
                                        }
                                    } catch (Exception e) {
                                        dqd.i("BillingClient", "Exception while checking if billing is supported; try to reconnect", e);
                                        boolean z2 = e instanceof DeadObjectException;
                                        int i5 = z2 ? 91 : e instanceof RemoteException ? 90 : e instanceof SecurityException ? 92 : 42;
                                        String a = tn8.c(i5, 42) ? esd.a(e) : null;
                                        cmdVar.d.k(0);
                                        cmdVar.b(z2 ? wsd.h : wsd.f, i5, a, z);
                                        cmdVar.c(z2 ? wsd.h : wsd.f);
                                    }
                                } else {
                                    i4 = 0;
                                }
                            }
                            vh0Var2.k = i4 >= 3;
                            if (i4 < 3) {
                                dqd.g("BillingClient", "In-app billing API does not support subscription on this device.");
                                i = 9;
                            } else {
                                i = 1;
                            }
                            while (true) {
                                if (i2 >= 3) {
                                    bhd bhdVar2 = (bhd) mhdVar;
                                    Parcel X2 = bhdVar2.X();
                                    X2.writeInt(i2);
                                    X2.writeString(packageName);
                                    X2.writeString("inapp");
                                    Parcel Y2 = bhdVar2.Y(X2, 1);
                                    int readInt2 = Y2.readInt();
                                    Y2.recycle();
                                    if (readInt2 == 0) {
                                        vh0Var2.l = i2;
                                        dqd.g("BillingClient", "mHighestLevelSupportedForInApp: " + i2);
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
                                dqd.h("BillingClient", "In-app billing API version 3 is not supported on this device.");
                                i = 36;
                            }
                            vh0.p(vh0Var2, i3);
                            if (i3 != 0) {
                                gi0 gi0Var2 = wsd.a;
                                cmdVar.b(gi0Var2, i, null, z);
                                cmdVar.c(gi0Var2);
                            } else {
                                try {
                                    Long a2 = cmdVar.a(z);
                                    if (z) {
                                        tqe s = lre.s();
                                        s.b();
                                        lre.r((lre) s.b, 6);
                                        c0f r = k0f.r();
                                        r.c(false);
                                        r.d();
                                        if (a2 != null) {
                                            long longValue = a2.longValue();
                                            r.b();
                                            k0f.p((k0f) r.b, longValue);
                                        }
                                        vh0 vh0Var3 = cmdVar.d;
                                        s.b();
                                        lre.q((lre) s.b, (k0f) r.a());
                                        vh0Var3.i((lre) s.a());
                                    } else {
                                        vye p = gze.p();
                                        sre s2 = lse.s();
                                        s2.b();
                                        lse.r((lse) s2.b, 0);
                                        p.b();
                                        gze.n((gze) p.b, (lse) s2.a());
                                        if (a2 != null) {
                                            long longValue2 = a2.longValue();
                                            p.b();
                                            gze.o((gze) p.b, longValue2);
                                        }
                                        cmdVar.d.h.o((gze) p.a());
                                    }
                                } catch (Throwable th2) {
                                    dqd.i("BillingClient", "Unable to log.", th2);
                                }
                                cmdVar.c(wsd.g);
                            }
                        }
                    }
                }
                return null;
            case 4:
                return ((Context) this.b).getSharedPreferences("google_sdk_flags", 0);
            case 5:
                return a56.c.a(((z6f) this.b).g);
            case 6:
                return a56.c.a(((laf) this.b).g);
            case 7:
                return a56.c.a(((fdf) this.b).g);
            case 8:
                return a56.c.a(((mmf) this.b).a);
            default:
                return a56.c.a(((xnf) this.b).g);
        }
    }
}
