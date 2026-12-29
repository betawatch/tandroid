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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class mo7 implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mo7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        heg hegVar;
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
                    ota otaVar = ((uta) ytVar.next()).c;
                    ota otaVar2 = new ota();
                    otaVar2.a = otaVar.a;
                    otaVar2.b = otaVar.b;
                    Intent[] intentArr = otaVar.c;
                    otaVar2.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                    otaVar2.d = otaVar.d;
                    otaVar2.e = otaVar.e;
                    otaVar2.f = otaVar.f;
                    otaVar2.g = otaVar.g;
                    otaVar2.h = otaVar.h;
                    otaVar2.k = otaVar.k;
                    otaVar2.l = otaVar.l;
                    otaVar2.m = otaVar.m;
                    gh8[] gh8VarArr = otaVar.i;
                    if (gh8VarArr != null) {
                        otaVar2.i = (gh8[]) Arrays.copyOf(gh8VarArr, gh8VarArr.length);
                    }
                    if (otaVar.j != null) {
                        otaVar2.j = new HashSet(otaVar.j);
                    }
                    PersistableBundle persistableBundle = otaVar.n;
                    if (persistableBundle != null) {
                        otaVar2.n = persistableBundle;
                    }
                    if (TextUtils.isEmpty(otaVar2.e)) {
                        ej6.j("Shortcut must have a non-empty label");
                        return null;
                    }
                    Intent[] intentArr2 = otaVar2.c;
                    if (intentArr2 != null && intentArr2.length != 0) {
                        arrayList.add(otaVar2);
                    }
                }
                ej6.j("Shortcut must have an intent");
                return null;
            case 2:
                return BitmapFactory.decodeFile(((uta) this.b).b);
            case 3:
                uig uigVar = (uig) this.b;
                uj0 uj0Var = uigVar.d;
                synchronized (uj0Var.a) {
                    if (uj0Var.b != 3) {
                        boolean z = uj0Var.b == 1;
                        synchronized (uj0Var.a) {
                            hegVar = uj0Var.i;
                        }
                        uj0 uj0Var2 = uigVar.d;
                        if (hegVar == null) {
                            uj0Var2.k(0);
                            fk0 fk0Var = qpg.h;
                            uj0Var2.j(ex7.r1, fk0Var);
                            uigVar.c(fk0Var);
                        } else {
                            String packageName = uj0Var2.g.getPackageName();
                            int i2 = 25;
                            int i3 = 3;
                            int i4 = 25;
                            while (true) {
                                if (i4 >= 3) {
                                    try {
                                        wdg wdgVar = (wdg) hegVar;
                                        Parcel X = wdgVar.X();
                                        X.writeInt(i4);
                                        X.writeString(packageName);
                                        X.writeString("subs");
                                        Parcel Y = wdgVar.Y(X, 1);
                                        int readInt = Y.readInt();
                                        Y.recycle();
                                        if (readInt == 0) {
                                            xmg.g("BillingClient", "highestLevelSupportedForSubs: " + i4);
                                            i3 = readInt;
                                        } else {
                                            i4--;
                                            i3 = readInt;
                                        }
                                    } catch (Exception e) {
                                        xmg.i("BillingClient", "Exception while checking if billing is supported; try to reconnect", e);
                                        boolean z2 = e instanceof DeadObjectException;
                                        int i5 = z2 ? 91 : e instanceof RemoteException ? 90 : e instanceof SecurityException ? 92 : 42;
                                        String a = nu8.c(i5, 42) ? yog.a(e) : null;
                                        uigVar.d.k(0);
                                        uigVar.b(z2 ? qpg.h : qpg.f, i5, a, z);
                                        uigVar.c(z2 ? qpg.h : qpg.f);
                                    }
                                } else {
                                    i4 = 0;
                                }
                            }
                            uj0Var2.k = i4 >= 3;
                            if (i4 < 3) {
                                xmg.g("BillingClient", "In-app billing API does not support subscription on this device.");
                                i = 9;
                            } else {
                                i = 1;
                            }
                            while (true) {
                                if (i2 >= 3) {
                                    wdg wdgVar2 = (wdg) hegVar;
                                    Parcel X2 = wdgVar2.X();
                                    X2.writeInt(i2);
                                    X2.writeString(packageName);
                                    X2.writeString("inapp");
                                    Parcel Y2 = wdgVar2.Y(X2, 1);
                                    int readInt2 = Y2.readInt();
                                    Y2.recycle();
                                    if (readInt2 == 0) {
                                        uj0Var2.l = i2;
                                        xmg.g("BillingClient", "mHighestLevelSupportedForInApp: " + i2);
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
                                xmg.h("BillingClient", "In-app billing API version 3 is not supported on this device.");
                                i = 36;
                            }
                            uj0.p(uj0Var2, i3);
                            if (i3 != 0) {
                                fk0 fk0Var2 = qpg.a;
                                uigVar.b(fk0Var2, i, null, z);
                                uigVar.c(fk0Var2);
                            } else {
                                try {
                                    Long a2 = uigVar.a(z);
                                    if (z) {
                                        inh s = aoh.s();
                                        s.b();
                                        aoh.r((aoh) s.b, 6);
                                        qwh r = ywh.r();
                                        r.c(false);
                                        r.d();
                                        if (a2 != null) {
                                            long longValue = a2.longValue();
                                            r.b();
                                            ywh.p((ywh) r.b, longValue);
                                        }
                                        uj0 uj0Var3 = uigVar.d;
                                        s.b();
                                        aoh.q((aoh) s.b, (ywh) r.a());
                                        uj0Var3.i((aoh) s.a());
                                    } else {
                                        jvh p = uvh.p();
                                        hoh s2 = aph.s();
                                        s2.b();
                                        aph.r((aph) s2.b, 0);
                                        p.b();
                                        uvh.n((uvh) p.b, (aph) s2.a());
                                        if (a2 != null) {
                                            long longValue2 = a2.longValue();
                                            p.b();
                                            uvh.o((uvh) p.b, longValue2);
                                        }
                                        uigVar.d.h.r1((uvh) p.a());
                                    }
                                } catch (Throwable th2) {
                                    xmg.i("BillingClient", "Unable to log.", th2);
                                }
                                uigVar.c(qpg.g);
                            }
                        }
                    }
                }
                return null;
            case 4:
                return ((Context) this.b).getSharedPreferences("google_sdk_flags", 0);
            case 5:
                return u96.c.a(((n3i) this.b).g);
            case 6:
                return u96.c.a(((a7i) this.b).g);
            case 7:
                return u96.c.a(((v9i) this.b).g);
            case 8:
                return u96.c.a(((bji) this.b).a);
            default:
                return u96.c.a(((mki) this.b).g);
        }
    }
}
