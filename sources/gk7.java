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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class gk7 implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gk7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        wlg wlgVar;
        int i;
        switch (this.a) {
            case 0:
                vy vyVar = (vy) this.b;
                vyVar.d.set(true);
                try {
                    Process.setThreadPriority(10);
                    vyVar.a();
                    Binder.flushPendingCommands();
                    return null;
                } catch (Throwable th) {
                    try {
                        vyVar.c.set(true);
                        throw th;
                    } finally {
                        vyVar.b(null);
                    }
                }
            case 1:
                ArrayList arrayList = new ArrayList();
                Iterator it = ((vt) ((ShortcutInfoCompatSaverImpl) this.b).b.values()).iterator();
                while (true) {
                    zt ztVar = (zt) it;
                    if (!ztVar.hasNext()) {
                        return arrayList;
                    }
                    wma wmaVar = ((cna) ztVar.next()).c;
                    wma wmaVar2 = new wma();
                    wmaVar2.a = wmaVar.a;
                    wmaVar2.b = wmaVar.b;
                    Intent[] intentArr = wmaVar.c;
                    wmaVar2.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                    wmaVar2.d = wmaVar.d;
                    wmaVar2.e = wmaVar.e;
                    wmaVar2.f = wmaVar.f;
                    wmaVar2.g = wmaVar.g;
                    wmaVar2.h = wmaVar.h;
                    wmaVar2.k = wmaVar.k;
                    wmaVar2.l = wmaVar.l;
                    wmaVar2.m = wmaVar.m;
                    kc8[] kc8VarArr = wmaVar.i;
                    if (kc8VarArr != null) {
                        wmaVar2.i = (kc8[]) Arrays.copyOf(kc8VarArr, kc8VarArr.length);
                    }
                    if (wmaVar.j != null) {
                        wmaVar2.j = new HashSet(wmaVar.j);
                    }
                    PersistableBundle persistableBundle = wmaVar.n;
                    if (persistableBundle != null) {
                        wmaVar2.n = persistableBundle;
                    }
                    if (TextUtils.isEmpty(wmaVar2.e)) {
                        qf6.j("Shortcut must have a non-empty label");
                        return null;
                    }
                    Intent[] intentArr2 = wmaVar2.c;
                    if (intentArr2 != null && intentArr2.length != 0) {
                        arrayList.add(wmaVar2);
                    }
                }
                qf6.j("Shortcut must have an intent");
                return null;
            case 2:
                return BitmapFactory.decodeFile(((cna) this.b).b);
            case 3:
                kqg kqgVar = (kqg) this.b;
                oj0 oj0Var = kqgVar.d;
                synchronized (oj0Var.a) {
                    if (oj0Var.b != 3) {
                        boolean z = oj0Var.b == 1;
                        synchronized (oj0Var.a) {
                            wlgVar = oj0Var.i;
                        }
                        oj0 oj0Var2 = kqgVar.d;
                        if (wlgVar == null) {
                            oj0Var2.k(0);
                            zj0 zj0Var = exg.h;
                            oj0Var2.j(ws7.r1, zj0Var);
                            kqgVar.c(zj0Var);
                        } else {
                            String packageName = oj0Var2.g.getPackageName();
                            int i2 = 25;
                            int i3 = 3;
                            int i4 = 25;
                            while (true) {
                                if (i4 >= 3) {
                                    try {
                                        llg llgVar = (llg) wlgVar;
                                        Parcel X = llgVar.X();
                                        X.writeInt(i4);
                                        X.writeString(packageName);
                                        X.writeString("subs");
                                        Parcel Y = llgVar.Y(X, 1);
                                        int readInt = Y.readInt();
                                        Y.recycle();
                                        if (readInt == 0) {
                                            mug.g("BillingClient", "highestLevelSupportedForSubs: " + i4);
                                            i3 = readInt;
                                        } else {
                                            i4--;
                                            i3 = readInt;
                                        }
                                    } catch (Exception e) {
                                        mug.i("BillingClient", "Exception while checking if billing is supported; try to reconnect", e);
                                        boolean z2 = e instanceof DeadObjectException;
                                        int i5 = z2 ? 91 : e instanceof RemoteException ? 90 : e instanceof SecurityException ? 92 : 42;
                                        String a = qp8.c(i5, 42) ? nwg.a(e) : null;
                                        kqgVar.d.k(0);
                                        kqgVar.b(z2 ? exg.h : exg.f, i5, a, z);
                                        kqgVar.c(z2 ? exg.h : exg.f);
                                    }
                                } else {
                                    i4 = 0;
                                }
                            }
                            oj0Var2.k = i4 >= 3;
                            if (i4 < 3) {
                                mug.g("BillingClient", "In-app billing API does not support subscription on this device.");
                                i = 9;
                            } else {
                                i = 1;
                            }
                            while (true) {
                                if (i2 >= 3) {
                                    llg llgVar2 = (llg) wlgVar;
                                    Parcel X2 = llgVar2.X();
                                    X2.writeInt(i2);
                                    X2.writeString(packageName);
                                    X2.writeString("inapp");
                                    Parcel Y2 = llgVar2.Y(X2, 1);
                                    int readInt2 = Y2.readInt();
                                    Y2.recycle();
                                    if (readInt2 == 0) {
                                        oj0Var2.l = i2;
                                        mug.g("BillingClient", "mHighestLevelSupportedForInApp: " + i2);
                                        i3 = readInt2;
                                    } else {
                                        i2--;
                                        i3 = readInt2;
                                    }
                                }
                            }
                            int i6 = oj0Var2.l;
                            oj0Var2.l = i6;
                            oj0Var2.w = i6 >= 26;
                            oj0Var2.v = i6 >= 24;
                            oj0Var2.u = i6 >= 21;
                            oj0Var2.t = i6 >= 20;
                            oj0Var2.s = i6 >= 19;
                            oj0Var2.r = i6 >= 17;
                            oj0Var2.q = i6 >= 16;
                            oj0Var2.p = i6 >= 15;
                            oj0Var2.o = i6 >= 14;
                            oj0Var2.n = i6 >= 9;
                            oj0Var2.m = i6 >= 6;
                            if (i6 < 3) {
                                mug.h("BillingClient", "In-app billing API version 3 is not supported on this device.");
                                i = 36;
                            }
                            oj0.p(oj0Var2, i3);
                            if (i3 != 0) {
                                zj0 zj0Var2 = exg.a;
                                kqgVar.b(zj0Var2, i, null, z);
                                kqgVar.c(zj0Var2);
                            } else {
                                try {
                                    Long a2 = kqgVar.a(z);
                                    if (z) {
                                        wuh s = ovh.s();
                                        s.b();
                                        ovh.r((ovh) s.b, 6);
                                        e4i r = m4i.r();
                                        r.c(false);
                                        r.d();
                                        if (a2 != null) {
                                            long longValue = a2.longValue();
                                            r.b();
                                            m4i.p((m4i) r.b, longValue);
                                        }
                                        oj0 oj0Var3 = kqgVar.d;
                                        s.b();
                                        ovh.q((ovh) s.b, (m4i) r.a());
                                        oj0Var3.i((ovh) s.a());
                                    } else {
                                        y2i p = j3i.p();
                                        vvh s2 = owh.s();
                                        s2.b();
                                        owh.r((owh) s2.b, 0);
                                        p.b();
                                        j3i.n((j3i) p.b, (owh) s2.a());
                                        if (a2 != null) {
                                            long longValue2 = a2.longValue();
                                            p.b();
                                            j3i.o((j3i) p.b, longValue2);
                                        }
                                        kqgVar.d.h.g((j3i) p.a());
                                    }
                                } catch (Throwable th2) {
                                    mug.i("BillingClient", "Unable to log.", th2);
                                }
                                kqgVar.c(exg.g);
                            }
                        }
                    }
                }
                return null;
            case 4:
                return ((Context) this.b).getSharedPreferences("google_sdk_flags", 0);
            case 5:
                return j66.c.a(((bbi) this.b).g);
            case 6:
                return j66.c.a(((nei) this.b).g);
            case 7:
                return j66.c.a(((hhi) this.b).g);
            case 8:
                return j66.c.a(((mqi) this.b).a);
            default:
                return j66.c.a(((xri) this.b).g);
        }
    }
}
