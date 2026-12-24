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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class no7 implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ no7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        jrd jrdVar;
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
                    lva lvaVar = ((rva) mtVar.next()).c;
                    lva lvaVar2 = new lva();
                    lvaVar2.a = lvaVar.a;
                    lvaVar2.b = lvaVar.b;
                    Intent[] intentArr = lvaVar.c;
                    lvaVar2.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                    lvaVar2.d = lvaVar.d;
                    lvaVar2.e = lvaVar.e;
                    lvaVar2.f = lvaVar.f;
                    lvaVar2.g = lvaVar.g;
                    lvaVar2.h = lvaVar.h;
                    lvaVar2.k = lvaVar.k;
                    lvaVar2.l = lvaVar.l;
                    lvaVar2.m = lvaVar.m;
                    ih8[] ih8VarArr = lvaVar.i;
                    if (ih8VarArr != null) {
                        lvaVar2.i = (ih8[]) Arrays.copyOf(ih8VarArr, ih8VarArr.length);
                    }
                    if (lvaVar.j != null) {
                        lvaVar2.j = new HashSet(lvaVar.j);
                    }
                    PersistableBundle persistableBundle = lvaVar.n;
                    if (persistableBundle != null) {
                        lvaVar2.n = persistableBundle;
                    }
                    if (TextUtils.isEmpty(lvaVar2.e)) {
                        vi6.i("Shortcut must have a non-empty label");
                        return null;
                    }
                    Intent[] intentArr2 = lvaVar2.c;
                    if (intentArr2 != null && intentArr2.length != 0) {
                        arrayList.add(lvaVar2);
                    }
                }
                vi6.i("Shortcut must have an intent");
                return null;
            case 2:
                return BitmapFactory.decodeFile(((rva) this.b).b);
            case 3:
                bwd bwdVar = (bwd) this.b;
                ej0 ej0Var = bwdVar.d;
                synchronized (ej0Var.a) {
                    if (ej0Var.b != 3) {
                        boolean z = ej0Var.b == 1;
                        synchronized (ej0Var.a) {
                            jrdVar = ej0Var.i;
                        }
                        ej0 ej0Var2 = bwdVar.d;
                        if (jrdVar == null) {
                            ej0Var2.k(0);
                            pj0 pj0Var = w2e.h;
                            ej0Var2.j(xw7.r1, pj0Var);
                            bwdVar.c(pj0Var);
                        } else {
                            String packageName = ej0Var2.g.getPackageName();
                            int i2 = 25;
                            int i3 = 3;
                            int i4 = 25;
                            while (true) {
                                if (i4 >= 3) {
                                    try {
                                        yqd yqdVar = (yqd) jrdVar;
                                        Parcel X = yqdVar.X();
                                        X.writeInt(i4);
                                        X.writeString(packageName);
                                        X.writeString("subs");
                                        Parcel Y = yqdVar.Y(X, 1);
                                        int readInt = Y.readInt();
                                        Y.recycle();
                                        if (readInt == 0) {
                                            d0e.g("BillingClient", "highestLevelSupportedForSubs: " + i4);
                                            i3 = readInt;
                                        } else {
                                            i4--;
                                            i3 = readInt;
                                        }
                                    } catch (Exception e) {
                                        d0e.i("BillingClient", "Exception while checking if billing is supported; try to reconnect", e);
                                        boolean z2 = e instanceof DeadObjectException;
                                        int i5 = z2 ? 91 : e instanceof RemoteException ? 90 : e instanceof SecurityException ? 92 : 42;
                                        String a = vu8.c(i5, 42) ? e2e.a(e) : null;
                                        bwdVar.d.k(0);
                                        bwdVar.b(z2 ? w2e.h : w2e.f, i5, a, z);
                                        bwdVar.c(z2 ? w2e.h : w2e.f);
                                    }
                                } else {
                                    i4 = 0;
                                }
                            }
                            ej0Var2.k = i4 >= 3;
                            if (i4 < 3) {
                                d0e.g("BillingClient", "In-app billing API does not support subscription on this device.");
                                i = 9;
                            } else {
                                i = 1;
                            }
                            while (true) {
                                if (i2 >= 3) {
                                    yqd yqdVar2 = (yqd) jrdVar;
                                    Parcel X2 = yqdVar2.X();
                                    X2.writeInt(i2);
                                    X2.writeString(packageName);
                                    X2.writeString("inapp");
                                    Parcel Y2 = yqdVar2.Y(X2, 1);
                                    int readInt2 = Y2.readInt();
                                    Y2.recycle();
                                    if (readInt2 == 0) {
                                        ej0Var2.l = i2;
                                        d0e.g("BillingClient", "mHighestLevelSupportedForInApp: " + i2);
                                        i3 = readInt2;
                                    } else {
                                        i2--;
                                        i3 = readInt2;
                                    }
                                }
                            }
                            int i6 = ej0Var2.l;
                            ej0Var2.l = i6;
                            ej0Var2.w = i6 >= 26;
                            ej0Var2.v = i6 >= 24;
                            ej0Var2.u = i6 >= 21;
                            ej0Var2.t = i6 >= 20;
                            ej0Var2.s = i6 >= 19;
                            ej0Var2.r = i6 >= 17;
                            ej0Var2.q = i6 >= 16;
                            ej0Var2.p = i6 >= 15;
                            ej0Var2.o = i6 >= 14;
                            ej0Var2.n = i6 >= 9;
                            ej0Var2.m = i6 >= 6;
                            if (i6 < 3) {
                                d0e.h("BillingClient", "In-app billing API version 3 is not supported on this device.");
                                i = 36;
                            }
                            ej0.p(ej0Var2, i3);
                            if (i3 != 0) {
                                pj0 pj0Var2 = w2e.a;
                                bwdVar.b(pj0Var2, i, null, z);
                                bwdVar.c(pj0Var2);
                            } else {
                                try {
                                    Long a2 = bwdVar.a(z);
                                    if (z) {
                                        p0f s = h1f.s();
                                        s.b();
                                        h1f.r((h1f) s.b, 6);
                                        x9f r = faf.r();
                                        r.c(false);
                                        r.d();
                                        if (a2 != null) {
                                            long longValue = a2.longValue();
                                            r.b();
                                            faf.p((faf) r.b, longValue);
                                        }
                                        ej0 ej0Var3 = bwdVar.d;
                                        s.b();
                                        h1f.q((h1f) s.b, (faf) r.a());
                                        ej0Var3.i((h1f) s.a());
                                    } else {
                                        q8f p = b9f.p();
                                        o1f s2 = h2f.s();
                                        s2.b();
                                        h2f.r((h2f) s2.b, 0);
                                        p.b();
                                        b9f.n((b9f) p.b, (h2f) s2.a());
                                        if (a2 != null) {
                                            long longValue2 = a2.longValue();
                                            p.b();
                                            b9f.o((b9f) p.b, longValue2);
                                        }
                                        bwdVar.d.h.I((b9f) p.a());
                                    }
                                } catch (Throwable th2) {
                                    d0e.i("BillingClient", "Unable to log.", th2);
                                }
                                bwdVar.c(w2e.g);
                            }
                        }
                    }
                }
                return null;
            case 4:
                return ((Context) this.b).getSharedPreferences("google_sdk_flags", 0);
            case 5:
                return z96.c.a(((vgf) this.b).g);
            case 6:
                return z96.c.a(((hkf) this.b).g);
            case 7:
                return z96.c.a(((cnf) this.b).g);
            case 8:
                return z96.c.a(((jwf) this.b).a);
            default:
                return z96.c.a(((uxf) this.b).g);
        }
    }
}
