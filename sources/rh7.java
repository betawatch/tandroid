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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class rh7 implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rh7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        qlg qlgVar;
        int i;
        switch (this.a) {
            case 0:
                uy uyVar = (uy) this.b;
                uyVar.d.set(true);
                try {
                    Process.setThreadPriority(10);
                    uyVar.a();
                    Binder.flushPendingCommands();
                    return null;
                } catch (Throwable th) {
                    try {
                        uyVar.c.set(true);
                        throw th;
                    } finally {
                        uyVar.b(null);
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
                    aia aiaVar = ((gia) ztVar.next()).c;
                    aia aiaVar2 = new aia();
                    aiaVar2.a = aiaVar.a;
                    aiaVar2.b = aiaVar.b;
                    Intent[] intentArr = aiaVar.c;
                    aiaVar2.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                    aiaVar2.d = aiaVar.d;
                    aiaVar2.e = aiaVar.e;
                    aiaVar2.f = aiaVar.f;
                    aiaVar2.g = aiaVar.g;
                    aiaVar2.h = aiaVar.h;
                    aiaVar2.k = aiaVar.k;
                    aiaVar2.l = aiaVar.l;
                    aiaVar2.m = aiaVar.m;
                    t98[] t98VarArr = aiaVar.i;
                    if (t98VarArr != null) {
                        aiaVar2.i = (t98[]) Arrays.copyOf(t98VarArr, t98VarArr.length);
                    }
                    if (aiaVar.j != null) {
                        aiaVar2.j = new HashSet(aiaVar.j);
                    }
                    PersistableBundle persistableBundle = aiaVar.n;
                    if (persistableBundle != null) {
                        aiaVar2.n = persistableBundle;
                    }
                    if (TextUtils.isEmpty(aiaVar2.e)) {
                        ld6.l("Shortcut must have a non-empty label");
                        return null;
                    }
                    Intent[] intentArr2 = aiaVar2.c;
                    if (intentArr2 != null && intentArr2.length != 0) {
                        arrayList.add(aiaVar2);
                    }
                }
                ld6.l("Shortcut must have an intent");
                return null;
            case 2:
                return BitmapFactory.decodeFile(((gia) this.b).b);
            case 3:
                eqg eqgVar = (eqg) this.b;
                nj0 nj0Var = eqgVar.d;
                synchronized (nj0Var.a) {
                    if (nj0Var.b != 3) {
                        boolean z = nj0Var.b == 1;
                        synchronized (nj0Var.a) {
                            qlgVar = nj0Var.i;
                        }
                        nj0 nj0Var2 = eqgVar.d;
                        if (qlgVar == null) {
                            nj0Var2.k(0);
                            yj0 yj0Var = xwg.h;
                            nj0Var2.j(jq7.r1, yj0Var);
                            eqgVar.c(yj0Var);
                        } else {
                            String packageName = nj0Var2.g.getPackageName();
                            int i2 = 25;
                            int i3 = 3;
                            int i4 = 25;
                            while (true) {
                                if (i4 >= 3) {
                                    try {
                                        flg flgVar = (flg) qlgVar;
                                        Parcel X = flgVar.X();
                                        X.writeInt(i4);
                                        X.writeString(packageName);
                                        X.writeString("subs");
                                        Parcel Y = flgVar.Y(X, 1);
                                        int readInt = Y.readInt();
                                        Y.recycle();
                                        if (readInt == 0) {
                                            fug.g("BillingClient", "highestLevelSupportedForSubs: " + i4);
                                            i3 = readInt;
                                        } else {
                                            i4--;
                                            i3 = readInt;
                                        }
                                    } catch (Exception e) {
                                        fug.i("BillingClient", "Exception while checking if billing is supported; try to reconnect", e);
                                        boolean z2 = e instanceof DeadObjectException;
                                        int i5 = z2 ? 91 : e instanceof RemoteException ? 90 : e instanceof SecurityException ? 92 : 42;
                                        String a = qm8.c(i5, 42) ? gwg.a(e) : null;
                                        eqgVar.d.k(0);
                                        eqgVar.b(z2 ? xwg.h : xwg.f, i5, a, z);
                                        eqgVar.c(z2 ? xwg.h : xwg.f);
                                    }
                                } else {
                                    i4 = 0;
                                }
                            }
                            nj0Var2.k = i4 >= 3;
                            if (i4 < 3) {
                                fug.g("BillingClient", "In-app billing API does not support subscription on this device.");
                                i = 9;
                            } else {
                                i = 1;
                            }
                            while (true) {
                                if (i2 >= 3) {
                                    flg flgVar2 = (flg) qlgVar;
                                    Parcel X2 = flgVar2.X();
                                    X2.writeInt(i2);
                                    X2.writeString(packageName);
                                    X2.writeString("inapp");
                                    Parcel Y2 = flgVar2.Y(X2, 1);
                                    int readInt2 = Y2.readInt();
                                    Y2.recycle();
                                    if (readInt2 == 0) {
                                        nj0Var2.l = i2;
                                        fug.g("BillingClient", "mHighestLevelSupportedForInApp: " + i2);
                                        i3 = readInt2;
                                    } else {
                                        i2--;
                                        i3 = readInt2;
                                    }
                                }
                            }
                            int i6 = nj0Var2.l;
                            nj0Var2.l = i6;
                            nj0Var2.w = i6 >= 26;
                            nj0Var2.v = i6 >= 24;
                            nj0Var2.u = i6 >= 21;
                            nj0Var2.t = i6 >= 20;
                            nj0Var2.s = i6 >= 19;
                            nj0Var2.r = i6 >= 17;
                            nj0Var2.q = i6 >= 16;
                            nj0Var2.p = i6 >= 15;
                            nj0Var2.o = i6 >= 14;
                            nj0Var2.n = i6 >= 9;
                            nj0Var2.m = i6 >= 6;
                            if (i6 < 3) {
                                fug.h("BillingClient", "In-app billing API version 3 is not supported on this device.");
                                i = 36;
                            }
                            nj0.p(nj0Var2, i3);
                            if (i3 != 0) {
                                yj0 yj0Var2 = xwg.a;
                                eqgVar.b(yj0Var2, i, null, z);
                                eqgVar.c(yj0Var2);
                            } else {
                                try {
                                    Long a2 = eqgVar.a(z);
                                    if (z) {
                                        puh s = hvh.s();
                                        s.b();
                                        hvh.r((hvh) s.b, 6);
                                        x3i r = f4i.r();
                                        r.c(false);
                                        r.d();
                                        if (a2 != null) {
                                            long longValue = a2.longValue();
                                            r.b();
                                            f4i.p((f4i) r.b, longValue);
                                        }
                                        nj0 nj0Var3 = eqgVar.d;
                                        s.b();
                                        hvh.q((hvh) s.b, (f4i) r.a());
                                        nj0Var3.i((hvh) s.a());
                                    } else {
                                        r2i p = c3i.p();
                                        ovh s2 = hwh.s();
                                        s2.b();
                                        hwh.r((hwh) s2.b, 0);
                                        p.b();
                                        c3i.n((c3i) p.b, (hwh) s2.a());
                                        if (a2 != null) {
                                            long longValue2 = a2.longValue();
                                            p.b();
                                            c3i.o((c3i) p.b, longValue2);
                                        }
                                        eqgVar.d.h.n((c3i) p.a());
                                    }
                                } catch (Throwable th2) {
                                    fug.i("BillingClient", "Unable to log.", th2);
                                }
                                eqgVar.c(xwg.g);
                            }
                        }
                    }
                }
                return null;
            case 4:
                return ((Context) this.b).getSharedPreferences("google_sdk_flags", 0);
            case 5:
                return e46.c.a(((vai) this.b).g);
            case 6:
                return e46.c.a(((hei) this.b).g);
            case 7:
                return e46.c.a(((bhi) this.b).g);
            case 8:
                return e46.c.a(((fqi) this.b).a);
            default:
                return e46.c.a(((qri) this.b).g);
        }
    }
}
