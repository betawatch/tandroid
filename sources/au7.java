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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class au7 implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ au7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        qzd qzdVar;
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
                    b2b b2bVar = ((h2b) ouVar.next()).c;
                    b2b b2bVar2 = new b2b();
                    b2bVar2.a = b2bVar.a;
                    b2bVar2.b = b2bVar.b;
                    Intent[] intentArr = b2bVar.c;
                    b2bVar2.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                    b2bVar2.d = b2bVar.d;
                    b2bVar2.e = b2bVar.e;
                    b2bVar2.f = b2bVar.f;
                    b2bVar2.g = b2bVar.g;
                    b2bVar2.h = b2bVar.h;
                    b2bVar2.k = b2bVar.k;
                    b2bVar2.l = b2bVar.l;
                    b2bVar2.m = b2bVar.m;
                    wm8[] wm8VarArr = b2bVar.i;
                    if (wm8VarArr != null) {
                        b2bVar2.i = (wm8[]) Arrays.copyOf(wm8VarArr, wm8VarArr.length);
                    }
                    if (b2bVar.j != null) {
                        b2bVar2.j = new HashSet(b2bVar.j);
                    }
                    PersistableBundle persistableBundle = b2bVar.n;
                    if (persistableBundle != null) {
                        b2bVar2.n = persistableBundle;
                    }
                    if (TextUtils.isEmpty(b2bVar2.e)) {
                        to6.k("Shortcut must have a non-empty label");
                        return null;
                    }
                    Intent[] intentArr2 = b2bVar2.c;
                    if (intentArr2 != null && intentArr2.length != 0) {
                        arrayList.add(b2bVar2);
                    }
                }
                to6.k("Shortcut must have an intent");
                return null;
            case 2:
                return BitmapFactory.decodeFile(((h2b) this.b).b);
            case 3:
                e4e e4eVar = (e4e) this.b;
                qk0 qk0Var = e4eVar.d;
                synchronized (qk0Var.a) {
                    if (qk0Var.b != 3) {
                        boolean z = qk0Var.b == 1;
                        synchronized (qk0Var.a) {
                            qzdVar = qk0Var.i;
                        }
                        qk0 qk0Var2 = e4eVar.d;
                        if (qzdVar == null) {
                            qk0Var2.k(0);
                            bl0 bl0Var = zae.h;
                            qk0Var2.j(v28.r1, bl0Var);
                            e4eVar.c(bl0Var);
                        } else {
                            String packageName = qk0Var2.g.getPackageName();
                            int i2 = 25;
                            int i3 = 3;
                            int i4 = 25;
                            while (true) {
                                if (i4 >= 3) {
                                    try {
                                        fzd fzdVar = (fzd) qzdVar;
                                        Parcel X = fzdVar.X();
                                        X.writeInt(i4);
                                        X.writeString(packageName);
                                        X.writeString("subs");
                                        Parcel Y = fzdVar.Y(X, 1);
                                        int readInt = Y.readInt();
                                        Y.recycle();
                                        if (readInt == 0) {
                                            f8e.g("BillingClient", "highestLevelSupportedForSubs: " + i4);
                                            i3 = readInt;
                                        } else {
                                            i4--;
                                            i3 = readInt;
                                        }
                                    } catch (Exception e) {
                                        f8e.i("BillingClient", "Exception while checking if billing is supported; try to reconnect", e);
                                        boolean z2 = e instanceof DeadObjectException;
                                        int i5 = z2 ? 91 : e instanceof RemoteException ? 90 : e instanceof SecurityException ? 92 : 42;
                                        String a = k09.c(i5, 42) ? hae.a(e) : null;
                                        e4eVar.d.k(0);
                                        e4eVar.b(z2 ? zae.h : zae.f, i5, a, z);
                                        e4eVar.c(z2 ? zae.h : zae.f);
                                    }
                                } else {
                                    i4 = 0;
                                }
                            }
                            qk0Var2.k = i4 >= 3;
                            if (i4 < 3) {
                                f8e.g("BillingClient", "In-app billing API does not support subscription on this device.");
                                i = 9;
                            } else {
                                i = 1;
                            }
                            while (true) {
                                if (i2 >= 3) {
                                    fzd fzdVar2 = (fzd) qzdVar;
                                    Parcel X2 = fzdVar2.X();
                                    X2.writeInt(i2);
                                    X2.writeString(packageName);
                                    X2.writeString("inapp");
                                    Parcel Y2 = fzdVar2.Y(X2, 1);
                                    int readInt2 = Y2.readInt();
                                    Y2.recycle();
                                    if (readInt2 == 0) {
                                        qk0Var2.l = i2;
                                        f8e.g("BillingClient", "mHighestLevelSupportedForInApp: " + i2);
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
                                f8e.h("BillingClient", "In-app billing API version 3 is not supported on this device.");
                                i = 36;
                            }
                            qk0.p(qk0Var2, i3);
                            if (i3 != 0) {
                                bl0 bl0Var2 = zae.a;
                                e4eVar.b(bl0Var2, i, null, z);
                                e4eVar.c(bl0Var2);
                            } else {
                                try {
                                    Long a2 = e4eVar.a(z);
                                    if (z) {
                                        s8f s = k9f.s();
                                        s.b();
                                        k9f.r((k9f) s.b, 6);
                                        aif r = iif.r();
                                        r.c(false);
                                        r.d();
                                        if (a2 != null) {
                                            long longValue = a2.longValue();
                                            r.b();
                                            iif.p((iif) r.b, longValue);
                                        }
                                        qk0 qk0Var3 = e4eVar.d;
                                        s.b();
                                        k9f.q((k9f) s.b, (iif) r.a());
                                        qk0Var3.i((k9f) s.a());
                                    } else {
                                        tgf p = ehf.p();
                                        r9f s2 = kaf.s();
                                        s2.b();
                                        kaf.r((kaf) s2.b, 0);
                                        p.b();
                                        ehf.n((ehf) p.b, (kaf) s2.a());
                                        if (a2 != null) {
                                            long longValue2 = a2.longValue();
                                            p.b();
                                            ehf.o((ehf) p.b, longValue2);
                                        }
                                        e4eVar.d.h.O((ehf) p.a());
                                    }
                                } catch (Throwable th2) {
                                    f8e.i("BillingClient", "Unable to log.", th2);
                                }
                                e4eVar.c(zae.g);
                            }
                        }
                    }
                }
                return null;
            case 4:
                return ((Context) this.b).getSharedPreferences("google_sdk_flags", 0);
            case 5:
                return xf6.c.a(((xof) this.b).g);
            case 6:
                return xf6.c.a(((ksf) this.b).g);
            case 7:
                return xf6.c.a(((evf) this.b).g);
            case 8:
                return xf6.c.a(((k4g) this.b).a);
            default:
                return xf6.c.a(((v5g) this.b).g);
        }
    }
}
