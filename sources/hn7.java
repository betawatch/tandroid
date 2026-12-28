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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class hn7 implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hn7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        nag nagVar;
        int i;
        switch (this.a) {
            case 0:
                zy zyVar = (zy) this.b;
                zyVar.d.set(true);
                try {
                    Process.setThreadPriority(10);
                    zyVar.a();
                    Binder.flushPendingCommands();
                    return null;
                } catch (Throwable th) {
                    try {
                        zyVar.c.set(true);
                        throw th;
                    } finally {
                        zyVar.b(null);
                    }
                }
            case 1:
                ArrayList arrayList = new ArrayList();
                Iterator it = ((ut) ((ShortcutInfoCompatSaverImpl) this.b).b.values()).iterator();
                while (true) {
                    yt ytVar = (yt) it;
                    if (!ytVar.hasNext()) {
                        return arrayList;
                    }
                    vra vraVar = ((bsa) ytVar.next()).c;
                    vra vraVar2 = new vra();
                    vraVar2.a = vraVar.a;
                    vraVar2.b = vraVar.b;
                    Intent[] intentArr = vraVar.c;
                    vraVar2.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                    vraVar2.d = vraVar.d;
                    vraVar2.e = vraVar.e;
                    vraVar2.f = vraVar.f;
                    vraVar2.g = vraVar.g;
                    vraVar2.h = vraVar.h;
                    vraVar2.k = vraVar.k;
                    vraVar2.l = vraVar.l;
                    vraVar2.m = vraVar.m;
                    of8[] of8VarArr = vraVar.i;
                    if (of8VarArr != null) {
                        vraVar2.i = (of8[]) Arrays.copyOf(of8VarArr, of8VarArr.length);
                    }
                    if (vraVar.j != null) {
                        vraVar2.j = new HashSet(vraVar.j);
                    }
                    PersistableBundle persistableBundle = vraVar.n;
                    if (persistableBundle != null) {
                        vraVar2.n = persistableBundle;
                    }
                    if (TextUtils.isEmpty(vraVar2.e)) {
                        ji6.l("Shortcut must have a non-empty label");
                        return null;
                    }
                    Intent[] intentArr2 = vraVar2.c;
                    if (intentArr2 != null && intentArr2.length != 0) {
                        arrayList.add(vraVar2);
                    }
                }
                ji6.l("Shortcut must have an intent");
                return null;
            case 2:
                return BitmapFactory.decodeFile(((bsa) this.b).b);
            case 3:
                afg afgVar = (afg) this.b;
                uj0 uj0Var = afgVar.d;
                synchronized (uj0Var.a) {
                    if (uj0Var.b != 3) {
                        boolean z = uj0Var.b == 1;
                        synchronized (uj0Var.a) {
                            nagVar = uj0Var.i;
                        }
                        uj0 uj0Var2 = afgVar.d;
                        if (nagVar == null) {
                            uj0Var2.k(0);
                            fk0 fk0Var = wlg.h;
                            uj0Var2.j(yv7.r1, fk0Var);
                            afgVar.c(fk0Var);
                        } else {
                            String packageName = uj0Var2.g.getPackageName();
                            int i2 = 25;
                            int i3 = 3;
                            int i4 = 25;
                            while (true) {
                                if (i4 >= 3) {
                                    try {
                                        cag cagVar = (cag) nagVar;
                                        Parcel X = cagVar.X();
                                        X.writeInt(i4);
                                        X.writeString(packageName);
                                        X.writeString("subs");
                                        Parcel Y = cagVar.Y(X, 1);
                                        int readInt = Y.readInt();
                                        Y.recycle();
                                        if (readInt == 0) {
                                            djg.g("BillingClient", "highestLevelSupportedForSubs: " + i4);
                                            i3 = readInt;
                                        } else {
                                            i4--;
                                            i3 = readInt;
                                        }
                                    } catch (Exception e) {
                                        djg.i("BillingClient", "Exception while checking if billing is supported; try to reconnect", e);
                                        boolean z2 = e instanceof DeadObjectException;
                                        int i5 = z2 ? 91 : e instanceof RemoteException ? 90 : e instanceof SecurityException ? 92 : 42;
                                        String a = vs8.c(i5, 42) ? elg.a(e) : null;
                                        afgVar.d.k(0);
                                        afgVar.b(z2 ? wlg.h : wlg.f, i5, a, z);
                                        afgVar.c(z2 ? wlg.h : wlg.f);
                                    }
                                } else {
                                    i4 = 0;
                                }
                            }
                            uj0Var2.k = i4 >= 3;
                            if (i4 < 3) {
                                djg.g("BillingClient", "In-app billing API does not support subscription on this device.");
                                i = 9;
                            } else {
                                i = 1;
                            }
                            while (true) {
                                if (i2 >= 3) {
                                    cag cagVar2 = (cag) nagVar;
                                    Parcel X2 = cagVar2.X();
                                    X2.writeInt(i2);
                                    X2.writeString(packageName);
                                    X2.writeString("inapp");
                                    Parcel Y2 = cagVar2.Y(X2, 1);
                                    int readInt2 = Y2.readInt();
                                    Y2.recycle();
                                    if (readInt2 == 0) {
                                        uj0Var2.l = i2;
                                        djg.g("BillingClient", "mHighestLevelSupportedForInApp: " + i2);
                                        i3 = readInt2;
                                    } else {
                                        i2--;
                                        i3 = readInt2;
                                    }
                                }
                            }
                            int i6 = uj0Var2.l;
                            uj0Var2.l = i6;
                            uj0Var2.w = i6 >= 26;
                            uj0Var2.v = i6 >= 24;
                            uj0Var2.u = i6 >= 21;
                            uj0Var2.t = i6 >= 20;
                            uj0Var2.s = i6 >= 19;
                            uj0Var2.r = i6 >= 17;
                            uj0Var2.q = i6 >= 16;
                            uj0Var2.p = i6 >= 15;
                            uj0Var2.o = i6 >= 14;
                            uj0Var2.n = i6 >= 9;
                            uj0Var2.m = i6 >= 6;
                            if (i6 < 3) {
                                djg.h("BillingClient", "In-app billing API version 3 is not supported on this device.");
                                i = 36;
                            }
                            uj0.p(uj0Var2, i3);
                            if (i3 != 0) {
                                fk0 fk0Var2 = wlg.a;
                                afgVar.b(fk0Var2, i, null, z);
                                afgVar.c(fk0Var2);
                            } else {
                                try {
                                    Long a2 = afgVar.a(z);
                                    if (z) {
                                        ojh s = gkh.s();
                                        s.b();
                                        gkh.r((gkh) s.b, 6);
                                        wsh r = eth.r();
                                        r.c(false);
                                        r.d();
                                        if (a2 != null) {
                                            long longValue = a2.longValue();
                                            r.b();
                                            eth.p((eth) r.b, longValue);
                                        }
                                        uj0 uj0Var3 = afgVar.d;
                                        s.b();
                                        gkh.q((gkh) s.b, (eth) r.a());
                                        uj0Var3.i((gkh) s.a());
                                    } else {
                                        prh p = ash.p();
                                        nkh s2 = glh.s();
                                        s2.b();
                                        glh.r((glh) s2.b, 0);
                                        p.b();
                                        ash.n((ash) p.b, (glh) s2.a());
                                        if (a2 != null) {
                                            long longValue2 = a2.longValue();
                                            p.b();
                                            ash.o((ash) p.b, longValue2);
                                        }
                                        afgVar.d.h.r1((ash) p.a());
                                    }
                                } catch (Throwable th2) {
                                    djg.i("BillingClient", "Unable to log.", th2);
                                }
                                afgVar.c(wlg.g);
                            }
                        }
                    }
                }
                return null;
            case 4:
                return ((Context) this.b).getSharedPreferences("google_sdk_flags", 0);
            case 5:
                return q96.c.a(((uzh) this.b).g);
            case 6:
                return q96.c.a(((h3i) this.b).g);
            case 7:
                return q96.c.a(((c6i) this.b).g);
            case 8:
                return q96.c.a(((hfi) this.b).a);
            default:
                return q96.c.a(((sgi) this.b).g);
        }
    }
}
