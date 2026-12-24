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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ou7 implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ou7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        z0e z0eVar;
        int i;
        switch (this.a) {
            case 0:
                qz qzVar = (qz) this.b;
                qzVar.d.set(true);
                try {
                    Process.setThreadPriority(10);
                    qzVar.a();
                    Binder.flushPendingCommands();
                    return null;
                } catch (Throwable th) {
                    try {
                        qzVar.c.set(true);
                        throw th;
                    } finally {
                        qzVar.b(null);
                    }
                }
            case 1:
                ArrayList arrayList = new ArrayList();
                Iterator it = ((ku) ((ShortcutInfoCompatSaverImpl) this.b).b.values()).iterator();
                while (true) {
                    ou ouVar = (ou) it;
                    if (!ouVar.hasNext()) {
                        return arrayList;
                    }
                    b3b b3bVar = ((h3b) ouVar.next()).c;
                    b3b b3bVar2 = new b3b();
                    b3bVar2.a = b3bVar.a;
                    b3bVar2.b = b3bVar.b;
                    Intent[] intentArr = b3bVar.c;
                    b3bVar2.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                    b3bVar2.d = b3bVar.d;
                    b3bVar2.e = b3bVar.e;
                    b3bVar2.f = b3bVar.f;
                    b3bVar2.g = b3bVar.g;
                    b3bVar2.h = b3bVar.h;
                    b3bVar2.k = b3bVar.k;
                    b3bVar2.l = b3bVar.l;
                    b3bVar2.m = b3bVar.m;
                    wn8[] wn8VarArr = b3bVar.i;
                    if (wn8VarArr != null) {
                        b3bVar2.i = (wn8[]) Arrays.copyOf(wn8VarArr, wn8VarArr.length);
                    }
                    if (b3bVar.j != null) {
                        b3bVar2.j = new HashSet(b3bVar.j);
                    }
                    PersistableBundle persistableBundle = b3bVar.n;
                    if (persistableBundle != null) {
                        b3bVar2.n = persistableBundle;
                    }
                    if (TextUtils.isEmpty(b3bVar2.e)) {
                        wo6.j("Shortcut must have a non-empty label");
                        return null;
                    }
                    Intent[] intentArr2 = b3bVar2.c;
                    if (intentArr2 != null && intentArr2.length != 0) {
                        arrayList.add(b3bVar2);
                    }
                }
                wo6.j("Shortcut must have an intent");
                return null;
            case 2:
                return BitmapFactory.decodeFile(((h3b) this.b).b);
            case 3:
                n5e n5eVar = (n5e) this.b;
                qk0 qk0Var = n5eVar.d;
                synchronized (qk0Var.a) {
                    if (qk0Var.b != 3) {
                        boolean z = qk0Var.b == 1;
                        synchronized (qk0Var.a) {
                            z0eVar = qk0Var.i;
                        }
                        qk0 qk0Var2 = n5eVar.d;
                        if (z0eVar == null) {
                            qk0Var2.k(0);
                            bl0 bl0Var = hce.h;
                            qk0Var2.j(j38.r1, bl0Var);
                            n5eVar.c(bl0Var);
                        } else {
                            String packageName = qk0Var2.g.getPackageName();
                            int i2 = 25;
                            int i3 = 3;
                            int i4 = 25;
                            while (true) {
                                if (i4 >= 3) {
                                    try {
                                        o0e o0eVar = (o0e) z0eVar;
                                        Parcel X = o0eVar.X();
                                        X.writeInt(i4);
                                        X.writeString(packageName);
                                        X.writeString("subs");
                                        Parcel Y = o0eVar.Y(X, 1);
                                        int readInt = Y.readInt();
                                        Y.recycle();
                                        if (readInt == 0) {
                                            o9e.g("BillingClient", "highestLevelSupportedForSubs: " + i4);
                                            i3 = readInt;
                                        } else {
                                            i4--;
                                            i3 = readInt;
                                        }
                                    } catch (Exception e) {
                                        o9e.i("BillingClient", "Exception while checking if billing is supported; try to reconnect", e);
                                        boolean z2 = e instanceof DeadObjectException;
                                        int i5 = z2 ? 91 : e instanceof RemoteException ? 90 : e instanceof SecurityException ? 92 : 42;
                                        String a = j19.c(i5, 42) ? pbe.a(e) : null;
                                        n5eVar.d.k(0);
                                        n5eVar.b(z2 ? hce.h : hce.f, i5, a, z);
                                        n5eVar.c(z2 ? hce.h : hce.f);
                                    }
                                } else {
                                    i4 = 0;
                                }
                            }
                            qk0Var2.k = i4 >= 3;
                            if (i4 < 3) {
                                o9e.g("BillingClient", "In-app billing API does not support subscription on this device.");
                                i = 9;
                            } else {
                                i = 1;
                            }
                            while (true) {
                                if (i2 >= 3) {
                                    o0e o0eVar2 = (o0e) z0eVar;
                                    Parcel X2 = o0eVar2.X();
                                    X2.writeInt(i2);
                                    X2.writeString(packageName);
                                    X2.writeString("inapp");
                                    Parcel Y2 = o0eVar2.Y(X2, 1);
                                    int readInt2 = Y2.readInt();
                                    Y2.recycle();
                                    if (readInt2 == 0) {
                                        qk0Var2.l = i2;
                                        o9e.g("BillingClient", "mHighestLevelSupportedForInApp: " + i2);
                                        i3 = readInt2;
                                    } else {
                                        i2--;
                                        i3 = readInt2;
                                    }
                                }
                            }
                            int i6 = qk0Var2.l;
                            qk0Var2.l = i6;
                            qk0Var2.w = i6 >= 26;
                            qk0Var2.v = i6 >= 24;
                            qk0Var2.u = i6 >= 21;
                            qk0Var2.t = i6 >= 20;
                            qk0Var2.s = i6 >= 19;
                            qk0Var2.r = i6 >= 17;
                            qk0Var2.q = i6 >= 16;
                            qk0Var2.p = i6 >= 15;
                            qk0Var2.o = i6 >= 14;
                            qk0Var2.n = i6 >= 9;
                            qk0Var2.m = i6 >= 6;
                            if (i6 < 3) {
                                o9e.h("BillingClient", "In-app billing API version 3 is not supported on this device.");
                                i = 36;
                            }
                            qk0.p(qk0Var2, i3);
                            if (i3 != 0) {
                                bl0 bl0Var2 = hce.a;
                                n5eVar.b(bl0Var2, i, null, z);
                                n5eVar.c(bl0Var2);
                            } else {
                                try {
                                    Long a2 = n5eVar.a(z);
                                    if (z) {
                                        baf s = taf.s();
                                        s.b();
                                        taf.r((taf) s.b, 6);
                                        jjf r = rjf.r();
                                        r.c(false);
                                        r.d();
                                        if (a2 != null) {
                                            long longValue = a2.longValue();
                                            r.b();
                                            rjf.p((rjf) r.b, longValue);
                                        }
                                        qk0 qk0Var3 = n5eVar.d;
                                        s.b();
                                        taf.q((taf) s.b, (rjf) r.a());
                                        qk0Var3.i((taf) s.a());
                                    } else {
                                        cif p = nif.p();
                                        abf s2 = tbf.s();
                                        s2.b();
                                        tbf.r((tbf) s2.b, 0);
                                        p.b();
                                        nif.n((nif) p.b, (tbf) s2.a());
                                        if (a2 != null) {
                                            long longValue2 = a2.longValue();
                                            p.b();
                                            nif.o((nif) p.b, longValue2);
                                        }
                                        n5eVar.d.h.O((nif) p.a());
                                    }
                                } catch (Throwable th2) {
                                    o9e.i("BillingClient", "Unable to log.", th2);
                                }
                                n5eVar.c(hce.g);
                            }
                        }
                    }
                }
                return null;
            case 4:
                return ((Context) this.b).getSharedPreferences("google_sdk_flags", 0);
            case 5:
                return ag6.c.a(((gqf) this.b).g);
            case 6:
                return ag6.c.a(((ttf) this.b).g);
            case 7:
                return ag6.c.a(((nwf) this.b).g);
            case 8:
                return ag6.c.a(((t5g) this.b).a);
            default:
                return ag6.c.a(((e7g) this.b).g);
        }
    }
}
