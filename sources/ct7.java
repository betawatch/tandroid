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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ct7 implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ct7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        lyd lydVar;
        int i;
        switch (this.a) {
            case 0:
                qy qyVar = (qy) this.b;
                qyVar.d.set(true);
                try {
                    Process.setThreadPriority(10);
                    qyVar.a();
                    Binder.flushPendingCommands();
                    return null;
                } catch (Throwable th) {
                    try {
                        qyVar.c.set(true);
                        throw th;
                    } finally {
                        qyVar.b(null);
                    }
                }
            case 1:
                ArrayList arrayList = new ArrayList();
                Iterator it = ((kt) ((ShortcutInfoCompatSaverImpl) this.b).b.values()).iterator();
                while (true) {
                    ot otVar = (ot) it;
                    if (!otVar.hasNext()) {
                        return arrayList;
                    }
                    n1b n1bVar = ((t1b) otVar.next()).c;
                    n1b n1bVar2 = new n1b();
                    n1bVar2.a = n1bVar.a;
                    n1bVar2.b = n1bVar.b;
                    Intent[] intentArr = n1bVar.c;
                    n1bVar2.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                    n1bVar2.d = n1bVar.d;
                    n1bVar2.e = n1bVar.e;
                    n1bVar2.f = n1bVar.f;
                    n1bVar2.g = n1bVar.g;
                    n1bVar2.h = n1bVar.h;
                    n1bVar2.k = n1bVar.k;
                    n1bVar2.l = n1bVar.l;
                    n1bVar2.m = n1bVar.m;
                    km8[] km8VarArr = n1bVar.i;
                    if (km8VarArr != null) {
                        n1bVar2.i = (km8[]) Arrays.copyOf(km8VarArr, km8VarArr.length);
                    }
                    if (n1bVar.j != null) {
                        n1bVar2.j = new HashSet(n1bVar.j);
                    }
                    PersistableBundle persistableBundle = n1bVar.n;
                    if (persistableBundle != null) {
                        n1bVar2.n = persistableBundle;
                    }
                    if (TextUtils.isEmpty(n1bVar2.e)) {
                        nn6.k("Shortcut must have a non-empty label");
                        return null;
                    }
                    Intent[] intentArr2 = n1bVar2.c;
                    if (intentArr2 != null && intentArr2.length != 0) {
                        arrayList.add(n1bVar2);
                    }
                }
                nn6.k("Shortcut must have an intent");
                return null;
            case 2:
                return BitmapFactory.decodeFile(((t1b) this.b).b);
            case 3:
                y2e y2eVar = (y2e) this.b;
                qj0 qj0Var = y2eVar.d;
                synchronized (qj0Var.a) {
                    if (qj0Var.b != 3) {
                        boolean z = qj0Var.b == 1;
                        synchronized (qj0Var.a) {
                            lydVar = qj0Var.i;
                        }
                        qj0 qj0Var2 = y2eVar.d;
                        if (lydVar == null) {
                            qj0Var2.k(0);
                            bk0 bk0Var = s9e.h;
                            qj0Var2.j(v18.r1, bk0Var);
                            y2eVar.c(bk0Var);
                        } else {
                            String packageName = qj0Var2.g.getPackageName();
                            int i2 = 25;
                            int i3 = 3;
                            int i4 = 25;
                            while (true) {
                                if (i4 >= 3) {
                                    try {
                                        ayd aydVar = (ayd) lydVar;
                                        Parcel X = aydVar.X();
                                        X.writeInt(i4);
                                        X.writeString(packageName);
                                        X.writeString("subs");
                                        Parcel Y = aydVar.Y(X, 1);
                                        int readInt = Y.readInt();
                                        Y.recycle();
                                        if (readInt == 0) {
                                            z6e.g("BillingClient", "highestLevelSupportedForSubs: " + i4);
                                            i3 = readInt;
                                        } else {
                                            i4--;
                                            i3 = readInt;
                                        }
                                    } catch (Exception e) {
                                        z6e.i("BillingClient", "Exception while checking if billing is supported; try to reconnect", e);
                                        boolean z2 = e instanceof DeadObjectException;
                                        int i5 = z2 ? 91 : e instanceof RemoteException ? 90 : e instanceof SecurityException ? 92 : 42;
                                        String a = wz8.c(i5, 42) ? a9e.a(e) : null;
                                        y2eVar.d.k(0);
                                        y2eVar.b(z2 ? s9e.h : s9e.f, i5, a, z);
                                        y2eVar.c(z2 ? s9e.h : s9e.f);
                                    }
                                } else {
                                    i4 = 0;
                                }
                            }
                            qj0Var2.k = i4 >= 3;
                            if (i4 < 3) {
                                z6e.g("BillingClient", "In-app billing API does not support subscription on this device.");
                                i = 9;
                            } else {
                                i = 1;
                            }
                            while (true) {
                                if (i2 >= 3) {
                                    ayd aydVar2 = (ayd) lydVar;
                                    Parcel X2 = aydVar2.X();
                                    X2.writeInt(i2);
                                    X2.writeString(packageName);
                                    X2.writeString("inapp");
                                    Parcel Y2 = aydVar2.Y(X2, 1);
                                    int readInt2 = Y2.readInt();
                                    Y2.recycle();
                                    if (readInt2 == 0) {
                                        qj0Var2.l = i2;
                                        z6e.g("BillingClient", "mHighestLevelSupportedForInApp: " + i2);
                                        i3 = readInt2;
                                    } else {
                                        i2--;
                                        i3 = readInt2;
                                    }
                                }
                            }
                            int i6 = qj0Var2.l;
                            qj0Var2.l = i6;
                            qj0Var2.w = i6 >= 26;
                            qj0Var2.v = i6 >= 24;
                            qj0Var2.u = i6 >= 21;
                            qj0Var2.t = i6 >= 20;
                            qj0Var2.s = i6 >= 19;
                            qj0Var2.r = i6 >= 17;
                            qj0Var2.q = i6 >= 16;
                            qj0Var2.p = i6 >= 15;
                            qj0Var2.o = i6 >= 14;
                            qj0Var2.n = i6 >= 9;
                            qj0Var2.m = i6 >= 6;
                            if (i6 < 3) {
                                z6e.h("BillingClient", "In-app billing API version 3 is not supported on this device.");
                                i = 36;
                            }
                            qj0.p(qj0Var2, i3);
                            if (i3 != 0) {
                                bk0 bk0Var2 = s9e.a;
                                y2eVar.b(bk0Var2, i, null, z);
                                y2eVar.c(bk0Var2);
                            } else {
                                try {
                                    Long a2 = y2eVar.a(z);
                                    if (z) {
                                        o7f s = g8f.s();
                                        s.b();
                                        g8f.r((g8f) s.b, 6);
                                        wgf r = ehf.r();
                                        r.c(false);
                                        r.d();
                                        if (a2 != null) {
                                            long longValue = a2.longValue();
                                            r.b();
                                            ehf.p((ehf) r.b, longValue);
                                        }
                                        qj0 qj0Var3 = y2eVar.d;
                                        s.b();
                                        g8f.q((g8f) s.b, (ehf) r.a());
                                        qj0Var3.i((g8f) s.a());
                                    } else {
                                        pff p = agf.p();
                                        n8f s2 = g9f.s();
                                        s2.b();
                                        g9f.r((g9f) s2.b, 0);
                                        p.b();
                                        agf.n((agf) p.b, (g9f) s2.a());
                                        if (a2 != null) {
                                            long longValue2 = a2.longValue();
                                            p.b();
                                            agf.o((agf) p.b, longValue2);
                                        }
                                        y2eVar.d.h.V((agf) p.a());
                                    }
                                } catch (Throwable th2) {
                                    z6e.i("BillingClient", "Unable to log.", th2);
                                }
                                y2eVar.c(s9e.g);
                            }
                        }
                    }
                }
                return null;
            case 4:
                return ((Context) this.b).getSharedPreferences("google_sdk_flags", 0);
            case 5:
                return re6.c.a(((tnf) this.b).g);
            case 6:
                return re6.c.a(((grf) this.b).g);
            case 7:
                return re6.c.a(((auf) this.b).g);
            case 8:
                return re6.c.a(((h3g) this.b).a);
            default:
                return re6.c.a(((s4g) this.b).g);
        }
    }
}
