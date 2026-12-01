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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class fk7 implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fk7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:183:0x0329, code lost:
    
        ue6.j("Shortcut must have an intent");
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:?, code lost:
    
        return null;
     */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object call() {
        pid pidVar;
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
                    hpa hpaVar = ((npa) lsVar.next()).c;
                    hpa hpaVar2 = new hpa();
                    hpaVar2.a = hpaVar.a;
                    hpaVar2.b = hpaVar.b;
                    Intent[] intentArr = hpaVar.c;
                    hpaVar2.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                    hpaVar2.d = hpaVar.d;
                    hpaVar2.e = hpaVar.e;
                    hpaVar2.f = hpaVar.f;
                    hpaVar2.g = hpaVar.g;
                    hpaVar2.h = hpaVar.h;
                    hpaVar2.k = hpaVar.k;
                    hpaVar2.l = hpaVar.l;
                    hpaVar2.m = hpaVar.m;
                    kb8[] kb8VarArr = hpaVar.i;
                    if (kb8VarArr != null) {
                        hpaVar2.i = (kb8[]) Arrays.copyOf(kb8VarArr, kb8VarArr.length);
                    }
                    if (hpaVar.j != null) {
                        hpaVar2.j = new HashSet(hpaVar.j);
                    }
                    PersistableBundle persistableBundle = hpaVar.n;
                    if (persistableBundle != null) {
                        hpaVar2.n = persistableBundle;
                    }
                    if (TextUtils.isEmpty(hpaVar2.e)) {
                        ue6.j("Shortcut must have a non-empty label");
                        return null;
                    }
                    Intent[] intentArr2 = hpaVar2.c;
                    if (intentArr2 != null && intentArr2.length != 0) {
                        arrayList.add(hpaVar2);
                    }
                }
                break;
            case 2:
                return BitmapFactory.decodeFile(((npa) this.b).b);
            case 3:
                gnd gndVar = (gnd) this.b;
                fi0 fi0Var = gndVar.e;
                synchronized (fi0Var.a) {
                    if (fi0Var.b != 3) {
                        boolean z = fi0Var.b == 1;
                        synchronized (fi0Var.a) {
                            pidVar = fi0Var.i;
                        }
                        fi0 fi0Var2 = gndVar.e;
                        if (pidVar == null) {
                            fi0Var2.k(0);
                            int i2 = gndVar.d;
                            ri0 ri0Var = aud.h;
                            fi0Var2.j(nr7.r1, i2, ri0Var);
                            gndVar.c(ri0Var);
                        } else {
                            String packageName = fi0Var2.g.getPackageName();
                            int i3 = 25;
                            int i4 = 3;
                            int i5 = 25;
                            while (true) {
                                if (i5 >= 3) {
                                    try {
                                        eid eidVar = (eid) pidVar;
                                        Parcel X = eidVar.X();
                                        X.writeInt(i5);
                                        X.writeString(packageName);
                                        X.writeString("subs");
                                        Parcel Y = eidVar.Y(X, 1);
                                        int readInt = Y.readInt();
                                        Y.recycle();
                                        if (readInt == 0) {
                                            grd.g("BillingClient", "highestLevelSupportedForSubs: " + i5);
                                            i4 = readInt;
                                        } else {
                                            i5--;
                                            i4 = readInt;
                                        }
                                    } catch (Exception e) {
                                        grd.i("BillingClient", "Exception while checking if billing is supported; try to reconnect", e);
                                        boolean z2 = e instanceof DeadObjectException;
                                        int i6 = z2 ? 91 : e instanceof RemoteException ? 90 : e instanceof SecurityException ? 92 : 42;
                                        String a = yo8.c(i6, 42) ? itd.a(e) : null;
                                        gndVar.e.k(0);
                                        gndVar.b(z2 ? aud.h : aud.f, i6, a, z);
                                        gndVar.c(z2 ? aud.h : aud.f);
                                    }
                                } else {
                                    i5 = 0;
                                }
                            }
                            fi0Var2.k = i5 >= 3;
                            if (i5 < 3) {
                                grd.g("BillingClient", "In-app billing API does not support subscription on this device.");
                                i = 9;
                            } else {
                                i = 1;
                            }
                            while (true) {
                                if (i3 >= 3) {
                                    eid eidVar2 = (eid) pidVar;
                                    Parcel X2 = eidVar2.X();
                                    X2.writeInt(i3);
                                    X2.writeString(packageName);
                                    X2.writeString("inapp");
                                    Parcel Y2 = eidVar2.Y(X2, 1);
                                    int readInt2 = Y2.readInt();
                                    Y2.recycle();
                                    if (readInt2 == 0) {
                                        fi0Var2.l = i3;
                                        grd.g("BillingClient", "mHighestLevelSupportedForInApp: " + i3);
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
                                grd.h("BillingClient", "In-app billing API version 3 is not supported on this device.");
                                i = 36;
                            }
                            fi0.p(fi0Var2, i4);
                            if (i4 != 0) {
                                ri0 ri0Var2 = aud.a;
                                gndVar.b(ri0Var2, i, null, z);
                                gndVar.c(ri0Var2);
                            } else {
                                try {
                                    Long a2 = gndVar.a(z);
                                    if (z) {
                                        vre s = nse.s();
                                        s.b();
                                        nse.r((nse) s.b, 6);
                                        e1f r = m1f.r();
                                        int i8 = gndVar.d;
                                        r.c(i8 > 0);
                                        r.d(i8);
                                        if (a2 != null) {
                                            long longValue = a2.longValue();
                                            r.b();
                                            m1f.p((m1f) r.b, longValue);
                                        }
                                        fi0 fi0Var3 = gndVar.e;
                                        s.b();
                                        nse.q((nse) s.b, (m1f) r.a());
                                        fi0Var3.i((nse) s.a());
                                    } else {
                                        xze p = i0f.p();
                                        use s2 = nte.s();
                                        s2.b();
                                        nte.r((nte) s2.b, 0);
                                        p.b();
                                        i0f.n((i0f) p.b, (nte) s2.a());
                                        if (a2 != null) {
                                            long longValue2 = a2.longValue();
                                            p.b();
                                            i0f.o((i0f) p.b, longValue2);
                                        }
                                        gndVar.e.h.C((i0f) p.a());
                                    }
                                } catch (Throwable th2) {
                                    grd.i("BillingClient", "Unable to log.", th2);
                                }
                                gndVar.c(aud.g);
                            }
                        }
                    }
                }
                return null;
            case 4:
                return ((Context) this.b).getSharedPreferences("google_sdk_flags", 0);
            case 5:
                return y56.c.a(((b8f) this.b).g);
            case 6:
                return y56.c.a(((nbf) this.b).g);
            case 7:
                return y56.c.a(((hef) this.b).g);
            case 8:
                return y56.c.a(((onf) this.b).a);
            default:
                return y56.c.a(((zof) this.b).g);
        }
    }
}
