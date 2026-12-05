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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class jl7 implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jl7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:183:0x0329, code lost:
    
        zf6.i("Shortcut must have an intent");
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:?, code lost:
    
        return null;
     */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object call() {
        eld eldVar;
        int i;
        switch (this.a) {
            case 0:
                ay ayVar = (ay) this.b;
                ayVar.d.set(true);
                try {
                    Process.setThreadPriority(10);
                    ayVar.a();
                    Binder.flushPendingCommands();
                    return null;
                } catch (Throwable th) {
                    try {
                        ayVar.c.set(true);
                        throw th;
                    } finally {
                        ayVar.b(null);
                    }
                }
            case 1:
                ArrayList arrayList = new ArrayList();
                Iterator it = ((ws) ((ShortcutInfoCompatSaverImpl) this.b).b.values()).iterator();
                while (true) {
                    zs zsVar = (zs) it;
                    if (!zsVar.hasNext()) {
                        return arrayList;
                    }
                    era eraVar = ((kra) zsVar.next()).c;
                    era eraVar2 = new era();
                    eraVar2.a = eraVar.a;
                    eraVar2.b = eraVar.b;
                    Intent[] intentArr = eraVar.c;
                    eraVar2.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                    eraVar2.d = eraVar.d;
                    eraVar2.e = eraVar.e;
                    eraVar2.f = eraVar.f;
                    eraVar2.g = eraVar.g;
                    eraVar2.h = eraVar.h;
                    eraVar2.k = eraVar.k;
                    eraVar2.l = eraVar.l;
                    eraVar2.m = eraVar.m;
                    jd8[] jd8VarArr = eraVar.i;
                    if (jd8VarArr != null) {
                        eraVar2.i = (jd8[]) Arrays.copyOf(jd8VarArr, jd8VarArr.length);
                    }
                    if (eraVar.j != null) {
                        eraVar2.j = new HashSet(eraVar.j);
                    }
                    PersistableBundle persistableBundle = eraVar.n;
                    if (persistableBundle != null) {
                        eraVar2.n = persistableBundle;
                    }
                    if (TextUtils.isEmpty(eraVar2.e)) {
                        zf6.i("Shortcut must have a non-empty label");
                        return null;
                    }
                    Intent[] intentArr2 = eraVar2.c;
                    if (intentArr2 != null && intentArr2.length != 0) {
                        arrayList.add(eraVar2);
                    }
                }
                break;
            case 2:
                return BitmapFactory.decodeFile(((kra) this.b).b);
            case 3:
                wpd wpdVar = (wpd) this.b;
                ti0 ti0Var = wpdVar.e;
                synchronized (ti0Var.a) {
                    if (ti0Var.b != 3) {
                        boolean z = ti0Var.b == 1;
                        synchronized (ti0Var.a) {
                            eldVar = ti0Var.i;
                        }
                        ti0 ti0Var2 = wpdVar.e;
                        if (eldVar == null) {
                            ti0Var2.k(0);
                            int i2 = wpdVar.d;
                            fj0 fj0Var = pwd.h;
                            ti0Var2.j(rt7.r1, i2, fj0Var);
                            wpdVar.c(fj0Var);
                        } else {
                            String packageName = ti0Var2.g.getPackageName();
                            int i3 = 25;
                            int i4 = 3;
                            int i5 = 25;
                            while (true) {
                                if (i5 >= 3) {
                                    try {
                                        tkd tkdVar = (tkd) eldVar;
                                        Parcel X = tkdVar.X();
                                        X.writeInt(i5);
                                        X.writeString(packageName);
                                        X.writeString("subs");
                                        Parcel Y = tkdVar.Y(X, 1);
                                        int readInt = Y.readInt();
                                        Y.recycle();
                                        if (readInt == 0) {
                                            wtd.g("BillingClient", "highestLevelSupportedForSubs: " + i5);
                                            i4 = readInt;
                                        } else {
                                            i5--;
                                            i4 = readInt;
                                        }
                                    } catch (Exception e) {
                                        wtd.i("BillingClient", "Exception while checking if billing is supported; try to reconnect", e);
                                        boolean z2 = e instanceof DeadObjectException;
                                        int i6 = z2 ? 91 : e instanceof RemoteException ? 90 : e instanceof SecurityException ? 92 : 42;
                                        String a = xq8.c(i6, 42) ? xvd.a(e) : null;
                                        wpdVar.e.k(0);
                                        wpdVar.b(z2 ? pwd.h : pwd.f, i6, a, z);
                                        wpdVar.c(z2 ? pwd.h : pwd.f);
                                    }
                                } else {
                                    i5 = 0;
                                }
                            }
                            ti0Var2.k = i5 >= 3;
                            if (i5 < 3) {
                                wtd.g("BillingClient", "In-app billing API does not support subscription on this device.");
                                i = 9;
                            } else {
                                i = 1;
                            }
                            while (true) {
                                if (i3 >= 3) {
                                    tkd tkdVar2 = (tkd) eldVar;
                                    Parcel X2 = tkdVar2.X();
                                    X2.writeInt(i3);
                                    X2.writeString(packageName);
                                    X2.writeString("inapp");
                                    Parcel Y2 = tkdVar2.Y(X2, 1);
                                    int readInt2 = Y2.readInt();
                                    Y2.recycle();
                                    if (readInt2 == 0) {
                                        ti0Var2.l = i3;
                                        wtd.g("BillingClient", "mHighestLevelSupportedForInApp: " + i3);
                                        i4 = readInt2;
                                    } else {
                                        i3--;
                                        i4 = readInt2;
                                    }
                                }
                            }
                            int i7 = ti0Var2.l;
                            ti0Var2.l = i7;
                            ti0Var2.w = i7 >= 26;
                            ti0Var2.v = i7 >= 24;
                            ti0Var2.u = i7 >= 21;
                            ti0Var2.t = i7 >= 20;
                            ti0Var2.s = i7 >= 19;
                            ti0Var2.r = i7 >= 17;
                            ti0Var2.q = i7 >= 16;
                            ti0Var2.p = i7 >= 15;
                            ti0Var2.o = i7 >= 14;
                            ti0Var2.n = i7 >= 9;
                            ti0Var2.m = i7 >= 6;
                            if (i7 < 3) {
                                wtd.h("BillingClient", "In-app billing API version 3 is not supported on this device.");
                                i = 36;
                            }
                            ti0.p(ti0Var2, i4);
                            if (i4 != 0) {
                                fj0 fj0Var2 = pwd.a;
                                wpdVar.b(fj0Var2, i, null, z);
                                wpdVar.c(fj0Var2);
                            } else {
                                try {
                                    Long a2 = wpdVar.a(z);
                                    if (z) {
                                        kue s = cve.s();
                                        s.b();
                                        cve.r((cve) s.b, 6);
                                        t3f r = b4f.r();
                                        int i8 = wpdVar.d;
                                        r.c(i8 > 0);
                                        r.d(i8);
                                        if (a2 != null) {
                                            long longValue = a2.longValue();
                                            r.b();
                                            b4f.p((b4f) r.b, longValue);
                                        }
                                        ti0 ti0Var3 = wpdVar.e;
                                        s.b();
                                        cve.q((cve) s.b, (b4f) r.a());
                                        ti0Var3.i((cve) s.a());
                                    } else {
                                        m2f p = x2f.p();
                                        jve s2 = cwe.s();
                                        s2.b();
                                        cwe.r((cwe) s2.b, 0);
                                        p.b();
                                        x2f.n((x2f) p.b, (cwe) s2.a());
                                        if (a2 != null) {
                                            long longValue2 = a2.longValue();
                                            p.b();
                                            x2f.o((x2f) p.b, longValue2);
                                        }
                                        wpdVar.e.h.I((x2f) p.a());
                                    }
                                } catch (Throwable th2) {
                                    wtd.i("BillingClient", "Unable to log.", th2);
                                }
                                wpdVar.c(pwd.g);
                            }
                        }
                    }
                }
                return null;
            case 4:
                return ((Context) this.b).getSharedPreferences("google_sdk_flags", 0);
            case 5:
                return c76.c.a(((qaf) this.b).g);
            case 6:
                return c76.c.a(((cef) this.b).g);
            case 7:
                return c76.c.a(((xgf) this.b).g);
            case 8:
                return c76.c.a(((dqf) this.b).a);
            default:
                return c76.c.a(((orf) this.b).g);
        }
    }
}
