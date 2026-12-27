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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ku7 implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ku7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        gkf gkfVar;
        int i;
        switch (this.a) {
            case 0:
                oz ozVar = (oz) this.b;
                ozVar.d.set(true);
                try {
                    Process.setThreadPriority(10);
                    ozVar.a();
                    Binder.flushPendingCommands();
                    return null;
                } catch (Throwable th) {
                    try {
                        ozVar.c.set(true);
                        throw th;
                    } finally {
                        ozVar.b(null);
                    }
                }
            case 1:
                ArrayList arrayList = new ArrayList();
                Iterator it = ((iu) ((ShortcutInfoCompatSaverImpl) this.b).b.values()).iterator();
                while (true) {
                    mu muVar = (mu) it;
                    if (!muVar.hasNext()) {
                        return arrayList;
                    }
                    t2b t2bVar = ((z2b) muVar.next()).c;
                    t2b t2bVar2 = new t2b();
                    t2bVar2.a = t2bVar.a;
                    t2bVar2.b = t2bVar.b;
                    Intent[] intentArr = t2bVar.c;
                    t2bVar2.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                    t2bVar2.d = t2bVar.d;
                    t2bVar2.e = t2bVar.e;
                    t2bVar2.f = t2bVar.f;
                    t2bVar2.g = t2bVar.g;
                    t2bVar2.h = t2bVar.h;
                    t2bVar2.k = t2bVar.k;
                    t2bVar2.l = t2bVar.l;
                    t2bVar2.m = t2bVar.m;
                    sn8[] sn8VarArr = t2bVar.i;
                    if (sn8VarArr != null) {
                        t2bVar2.i = (sn8[]) Arrays.copyOf(sn8VarArr, sn8VarArr.length);
                    }
                    if (t2bVar.j != null) {
                        t2bVar2.j = new HashSet(t2bVar.j);
                    }
                    PersistableBundle persistableBundle = t2bVar.n;
                    if (persistableBundle != null) {
                        t2bVar2.n = persistableBundle;
                    }
                    if (TextUtils.isEmpty(t2bVar2.e)) {
                        po6.j("Shortcut must have a non-empty label");
                        return null;
                    }
                    Intent[] intentArr2 = t2bVar2.c;
                    if (intentArr2 != null && intentArr2.length != 0) {
                        arrayList.add(t2bVar2);
                    }
                }
                po6.j("Shortcut must have an intent");
                return null;
            case 2:
                return BitmapFactory.decodeFile(((z2b) this.b).b);
            case 3:
                uof uofVar = (uof) this.b;
                nk0 nk0Var = uofVar.d;
                synchronized (nk0Var.a) {
                    if (nk0Var.b != 3) {
                        boolean z = nk0Var.b == 1;
                        synchronized (nk0Var.a) {
                            gkfVar = nk0Var.i;
                        }
                        nk0 nk0Var2 = uofVar.d;
                        if (gkfVar == null) {
                            nk0Var2.k(0);
                            yk0 yk0Var = pvf.h;
                            nk0Var2.j(e38.r1, yk0Var);
                            uofVar.c(yk0Var);
                        } else {
                            String packageName = nk0Var2.g.getPackageName();
                            int i2 = 25;
                            int i3 = 3;
                            int i4 = 25;
                            while (true) {
                                if (i4 >= 3) {
                                    try {
                                        vjf vjfVar = (vjf) gkfVar;
                                        Parcel X = vjfVar.X();
                                        X.writeInt(i4);
                                        X.writeString(packageName);
                                        X.writeString("subs");
                                        Parcel Y = vjfVar.Y(X, 1);
                                        int readInt = Y.readInt();
                                        Y.recycle();
                                        if (readInt == 0) {
                                            vsf.g("BillingClient", "highestLevelSupportedForSubs: " + i4);
                                            i3 = readInt;
                                        } else {
                                            i4--;
                                            i3 = readInt;
                                        }
                                    } catch (Exception e) {
                                        vsf.i("BillingClient", "Exception while checking if billing is supported; try to reconnect", e);
                                        boolean z2 = e instanceof DeadObjectException;
                                        int i5 = z2 ? 91 : e instanceof RemoteException ? 90 : e instanceof SecurityException ? 92 : 42;
                                        String a = g19.c(i5, 42) ? xuf.a(e) : null;
                                        uofVar.d.k(0);
                                        uofVar.b(z2 ? pvf.h : pvf.f, i5, a, z);
                                        uofVar.c(z2 ? pvf.h : pvf.f);
                                    }
                                } else {
                                    i4 = 0;
                                }
                            }
                            nk0Var2.k = i4 >= 3;
                            if (i4 < 3) {
                                vsf.g("BillingClient", "In-app billing API does not support subscription on this device.");
                                i = 9;
                            } else {
                                i = 1;
                            }
                            while (true) {
                                if (i2 >= 3) {
                                    vjf vjfVar2 = (vjf) gkfVar;
                                    Parcel X2 = vjfVar2.X();
                                    X2.writeInt(i2);
                                    X2.writeString(packageName);
                                    X2.writeString("inapp");
                                    Parcel Y2 = vjfVar2.Y(X2, 1);
                                    int readInt2 = Y2.readInt();
                                    Y2.recycle();
                                    if (readInt2 == 0) {
                                        nk0Var2.l = i2;
                                        vsf.g("BillingClient", "mHighestLevelSupportedForInApp: " + i2);
                                        i3 = readInt2;
                                    } else {
                                        i2--;
                                        i3 = readInt2;
                                    }
                                }
                            }
                            int i6 = nk0Var2.l;
                            nk0Var2.l = i6;
                            nk0Var2.w = i6 >= 26;
                            nk0Var2.v = i6 >= 24;
                            nk0Var2.u = i6 >= 21;
                            nk0Var2.t = i6 >= 20;
                            nk0Var2.s = i6 >= 19;
                            nk0Var2.r = i6 >= 17;
                            nk0Var2.q = i6 >= 16;
                            nk0Var2.p = i6 >= 15;
                            nk0Var2.o = i6 >= 14;
                            nk0Var2.n = i6 >= 9;
                            nk0Var2.m = i6 >= 6;
                            if (i6 < 3) {
                                vsf.h("BillingClient", "In-app billing API version 3 is not supported on this device.");
                                i = 36;
                            }
                            nk0.p(nk0Var2, i3);
                            if (i3 != 0) {
                                yk0 yk0Var2 = pvf.a;
                                uofVar.b(yk0Var2, i, null, z);
                                uofVar.c(yk0Var2);
                            } else {
                                try {
                                    Long a2 = uofVar.a(z);
                                    if (z) {
                                        htg s = ztg.s();
                                        s.b();
                                        ztg.r((ztg) s.b, 6);
                                        p2h r = x2h.r();
                                        r.c(false);
                                        r.d();
                                        if (a2 != null) {
                                            long longValue = a2.longValue();
                                            r.b();
                                            x2h.p((x2h) r.b, longValue);
                                        }
                                        nk0 nk0Var3 = uofVar.d;
                                        s.b();
                                        ztg.q((ztg) s.b, (x2h) r.a());
                                        nk0Var3.i((ztg) s.a());
                                    } else {
                                        i1h p = t1h.p();
                                        gug s2 = zug.s();
                                        s2.b();
                                        zug.r((zug) s2.b, 0);
                                        p.b();
                                        t1h.n((t1h) p.b, (zug) s2.a());
                                        if (a2 != null) {
                                            long longValue2 = a2.longValue();
                                            p.b();
                                            t1h.o((t1h) p.b, longValue2);
                                        }
                                        uofVar.d.h.N((t1h) p.a());
                                    }
                                } catch (Throwable th2) {
                                    vsf.i("BillingClient", "Unable to log.", th2);
                                }
                                uofVar.c(pvf.g);
                            }
                        }
                    }
                }
                return null;
            case 4:
                return ((Context) this.b).getSharedPreferences("google_sdk_flags", 0);
            case 5:
                return sf6.c.a(((m9h) this.b).g);
            case 6:
                return sf6.c.a(((zch) this.b).g);
            case 7:
                return sf6.c.a(((tfh) this.b).g);
            case 8:
                return sf6.c.a(((zoh) this.b).a);
            default:
                return sf6.c.a(((lqh) this.b).g);
        }
    }
}
