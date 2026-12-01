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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class fk7 implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fk7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:183:0x0329, code lost:
    
        te6.i("Shortcut must have an intent");
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:?, code lost:
    
        return null;
     */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object call() {
        qid qidVar;
        int i;
        switch (this.a) {
            case 0:
                mx mxVar = (mx) this.b;
                mxVar.d.set(true);
                try {
                    Process.setThreadPriority(10);
                    mxVar.a();
                    Binder.flushPendingCommands();
                    return null;
                } catch (Throwable th) {
                    try {
                        mxVar.c.set(true);
                        throw th;
                    } finally {
                        mxVar.b(null);
                    }
                }
            case 1:
                ArrayList arrayList = new ArrayList();
                Iterator it = ((is) ((ShortcutInfoCompatSaverImpl) this.b).b.values()).iterator();
                while (true) {
                    ls lsVar = (ls) it;
                    if (!lsVar.hasNext()) {
                        return arrayList;
                    }
                    ipa ipaVar = ((opa) lsVar.next()).c;
                    ipa ipaVar2 = new ipa();
                    ipaVar2.a = ipaVar.a;
                    ipaVar2.b = ipaVar.b;
                    Intent[] intentArr = ipaVar.c;
                    ipaVar2.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                    ipaVar2.d = ipaVar.d;
                    ipaVar2.e = ipaVar.e;
                    ipaVar2.f = ipaVar.f;
                    ipaVar2.g = ipaVar.g;
                    ipaVar2.h = ipaVar.h;
                    ipaVar2.k = ipaVar.k;
                    ipaVar2.l = ipaVar.l;
                    ipaVar2.m = ipaVar.m;
                    lb8[] lb8VarArr = ipaVar.i;
                    if (lb8VarArr != null) {
                        ipaVar2.i = (lb8[]) Arrays.copyOf(lb8VarArr, lb8VarArr.length);
                    }
                    if (ipaVar.j != null) {
                        ipaVar2.j = new HashSet(ipaVar.j);
                    }
                    PersistableBundle persistableBundle = ipaVar.n;
                    if (persistableBundle != null) {
                        ipaVar2.n = persistableBundle;
                    }
                    if (TextUtils.isEmpty(ipaVar2.e)) {
                        te6.i("Shortcut must have a non-empty label");
                        return null;
                    }
                    Intent[] intentArr2 = ipaVar2.c;
                    if (intentArr2 != null && intentArr2.length != 0) {
                        arrayList.add(ipaVar2);
                    }
                }
                break;
            case 2:
                return BitmapFactory.decodeFile(((opa) this.b).b);
            case 3:
                hnd hndVar = (hnd) this.b;
                fi0 fi0Var = hndVar.e;
                synchronized (fi0Var.a) {
                    if (fi0Var.b != 3) {
                        boolean z = fi0Var.b == 1;
                        synchronized (fi0Var.a) {
                            qidVar = fi0Var.i;
                        }
                        fi0 fi0Var2 = hndVar.e;
                        if (qidVar == null) {
                            fi0Var2.k(0);
                            int i2 = hndVar.d;
                            ri0 ri0Var = bud.h;
                            fi0Var2.j(or7.r1, i2, ri0Var);
                            hndVar.c(ri0Var);
                        } else {
                            String packageName = fi0Var2.g.getPackageName();
                            int i3 = 25;
                            int i4 = 3;
                            int i5 = 25;
                            while (true) {
                                if (i5 >= 3) {
                                    try {
                                        fid fidVar = (fid) qidVar;
                                        Parcel X = fidVar.X();
                                        X.writeInt(i5);
                                        X.writeString(packageName);
                                        X.writeString("subs");
                                        Parcel Y = fidVar.Y(X, 1);
                                        int readInt = Y.readInt();
                                        Y.recycle();
                                        if (readInt == 0) {
                                            hrd.g("BillingClient", "highestLevelSupportedForSubs: " + i5);
                                            i4 = readInt;
                                        } else {
                                            i5--;
                                            i4 = readInt;
                                        }
                                    } catch (Exception e) {
                                        hrd.i("BillingClient", "Exception while checking if billing is supported; try to reconnect", e);
                                        boolean z2 = e instanceof DeadObjectException;
                                        int i6 = z2 ? 91 : e instanceof RemoteException ? 90 : e instanceof SecurityException ? 92 : 42;
                                        String a = zo8.c(i6, 42) ? jtd.a(e) : null;
                                        hndVar.e.k(0);
                                        hndVar.b(z2 ? bud.h : bud.f, i6, a, z);
                                        hndVar.c(z2 ? bud.h : bud.f);
                                    }
                                } else {
                                    i5 = 0;
                                }
                            }
                            fi0Var2.k = i5 >= 3;
                            if (i5 < 3) {
                                hrd.g("BillingClient", "In-app billing API does not support subscription on this device.");
                                i = 9;
                            } else {
                                i = 1;
                            }
                            while (true) {
                                if (i3 >= 3) {
                                    fid fidVar2 = (fid) qidVar;
                                    Parcel X2 = fidVar2.X();
                                    X2.writeInt(i3);
                                    X2.writeString(packageName);
                                    X2.writeString("inapp");
                                    Parcel Y2 = fidVar2.Y(X2, 1);
                                    int readInt2 = Y2.readInt();
                                    Y2.recycle();
                                    if (readInt2 == 0) {
                                        fi0Var2.l = i3;
                                        hrd.g("BillingClient", "mHighestLevelSupportedForInApp: " + i3);
                                        i4 = readInt2;
                                    } else {
                                        i3--;
                                        i4 = readInt2;
                                    }
                                }
                            }
                            int i7 = fi0Var2.l;
                            fi0Var2.l = i7;
                            fi0Var2.w = i7 >= 26;
                            fi0Var2.v = i7 >= 24;
                            fi0Var2.u = i7 >= 21;
                            fi0Var2.t = i7 >= 20;
                            fi0Var2.s = i7 >= 19;
                            fi0Var2.r = i7 >= 17;
                            fi0Var2.q = i7 >= 16;
                            fi0Var2.p = i7 >= 15;
                            fi0Var2.o = i7 >= 14;
                            fi0Var2.n = i7 >= 9;
                            fi0Var2.m = i7 >= 6;
                            if (i7 < 3) {
                                hrd.h("BillingClient", "In-app billing API version 3 is not supported on this device.");
                                i = 36;
                            }
                            fi0.p(fi0Var2, i4);
                            if (i4 != 0) {
                                ri0 ri0Var2 = bud.a;
                                hndVar.b(ri0Var2, i, null, z);
                                hndVar.c(ri0Var2);
                            } else {
                                try {
                                    Long a2 = hndVar.a(z);
                                    if (z) {
                                        wre s = ose.s();
                                        s.b();
                                        ose.r((ose) s.b, 6);
                                        f1f r = n1f.r();
                                        int i8 = hndVar.d;
                                        r.c(i8 > 0);
                                        r.d(i8);
                                        if (a2 != null) {
                                            long longValue = a2.longValue();
                                            r.b();
                                            n1f.p((n1f) r.b, longValue);
                                        }
                                        fi0 fi0Var3 = hndVar.e;
                                        s.b();
                                        ose.q((ose) s.b, (n1f) r.a());
                                        fi0Var3.i((ose) s.a());
                                    } else {
                                        yze p = j0f.p();
                                        vse s2 = ote.s();
                                        s2.b();
                                        ote.r((ote) s2.b, 0);
                                        p.b();
                                        j0f.n((j0f) p.b, (ote) s2.a());
                                        if (a2 != null) {
                                            long longValue2 = a2.longValue();
                                            p.b();
                                            j0f.o((j0f) p.b, longValue2);
                                        }
                                        hndVar.e.h.C((j0f) p.a());
                                    }
                                } catch (Throwable th2) {
                                    hrd.i("BillingClient", "Unable to log.", th2);
                                }
                                hndVar.c(bud.g);
                            }
                        }
                    }
                }
                return null;
            case 4:
                return ((Context) this.b).getSharedPreferences("google_sdk_flags", 0);
            case 5:
                return x56.c.a(((c8f) this.b).g);
            case 6:
                return x56.c.a(((obf) this.b).g);
            case 7:
                return x56.c.a(((ief) this.b).g);
            case 8:
                return x56.c.a(((pnf) this.b).a);
            default:
                return x56.c.a(((apf) this.b).g);
        }
    }
}
