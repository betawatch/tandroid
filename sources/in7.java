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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class in7 implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ in7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:183:0x0329, code lost:
    
        gi6.j("Shortcut must have an intent");
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:?, code lost:
    
        return null;
     */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object call() {
        xnd xndVar;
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
                    rta rtaVar = ((xta) mtVar.next()).c;
                    rta rtaVar2 = new rta();
                    rtaVar2.a = rtaVar.a;
                    rtaVar2.b = rtaVar.b;
                    Intent[] intentArr = rtaVar.c;
                    rtaVar2.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                    rtaVar2.d = rtaVar.d;
                    rtaVar2.e = rtaVar.e;
                    rtaVar2.f = rtaVar.f;
                    rtaVar2.g = rtaVar.g;
                    rtaVar2.h = rtaVar.h;
                    rtaVar2.k = rtaVar.k;
                    rtaVar2.l = rtaVar.l;
                    rtaVar2.m = rtaVar.m;
                    rf8[] rf8VarArr = rtaVar.i;
                    if (rf8VarArr != null) {
                        rtaVar2.i = (rf8[]) Arrays.copyOf(rf8VarArr, rf8VarArr.length);
                    }
                    if (rtaVar.j != null) {
                        rtaVar2.j = new HashSet(rtaVar.j);
                    }
                    PersistableBundle persistableBundle = rtaVar.n;
                    if (persistableBundle != null) {
                        rtaVar2.n = persistableBundle;
                    }
                    if (TextUtils.isEmpty(rtaVar2.e)) {
                        gi6.j("Shortcut must have a non-empty label");
                        return null;
                    }
                    Intent[] intentArr2 = rtaVar2.c;
                    if (intentArr2 != null && intentArr2.length != 0) {
                        arrayList.add(rtaVar2);
                    }
                }
                break;
            case 2:
                return BitmapFactory.decodeFile(((xta) this.b).b);
            case 3:
                osd osdVar = (osd) this.b;
                ej0 ej0Var = osdVar.e;
                synchronized (ej0Var.a) {
                    if (ej0Var.b != 3) {
                        boolean z = ej0Var.b == 1;
                        synchronized (ej0Var.a) {
                            xndVar = ej0Var.i;
                        }
                        ej0 ej0Var2 = osdVar.e;
                        if (xndVar == null) {
                            ej0Var2.k(0);
                            int i2 = osdVar.d;
                            qj0 qj0Var = izd.h;
                            ej0Var2.j(rv7.r1, i2, qj0Var);
                            osdVar.c(qj0Var);
                        } else {
                            String packageName = ej0Var2.g.getPackageName();
                            int i3 = 25;
                            int i4 = 3;
                            int i5 = 25;
                            while (true) {
                                if (i5 >= 3) {
                                    try {
                                        mnd mndVar = (mnd) xndVar;
                                        Parcel X = mndVar.X();
                                        X.writeInt(i5);
                                        X.writeString(packageName);
                                        X.writeString("subs");
                                        Parcel Y = mndVar.Y(X, 1);
                                        int readInt = Y.readInt();
                                        Y.recycle();
                                        if (readInt == 0) {
                                            owd.g("BillingClient", "highestLevelSupportedForSubs: " + i5);
                                            i4 = readInt;
                                        } else {
                                            i5--;
                                            i4 = readInt;
                                        }
                                    } catch (Exception e) {
                                        owd.i("BillingClient", "Exception while checking if billing is supported; try to reconnect", e);
                                        boolean z2 = e instanceof DeadObjectException;
                                        int i6 = z2 ? 91 : e instanceof RemoteException ? 90 : e instanceof SecurityException ? 92 : 42;
                                        String a = ct8.c(i6, 42) ? qyd.a(e) : null;
                                        osdVar.e.k(0);
                                        osdVar.b(z2 ? izd.h : izd.f, i6, a, z);
                                        osdVar.c(z2 ? izd.h : izd.f);
                                    }
                                } else {
                                    i5 = 0;
                                }
                            }
                            ej0Var2.k = i5 >= 3;
                            if (i5 < 3) {
                                owd.g("BillingClient", "In-app billing API does not support subscription on this device.");
                                i = 9;
                            } else {
                                i = 1;
                            }
                            while (true) {
                                if (i3 >= 3) {
                                    mnd mndVar2 = (mnd) xndVar;
                                    Parcel X2 = mndVar2.X();
                                    X2.writeInt(i3);
                                    X2.writeString(packageName);
                                    X2.writeString("inapp");
                                    Parcel Y2 = mndVar2.Y(X2, 1);
                                    int readInt2 = Y2.readInt();
                                    Y2.recycle();
                                    if (readInt2 == 0) {
                                        ej0Var2.l = i3;
                                        owd.g("BillingClient", "mHighestLevelSupportedForInApp: " + i3);
                                        i4 = readInt2;
                                    } else {
                                        i3--;
                                        i4 = readInt2;
                                    }
                                }
                            }
                            int i7 = ej0Var2.l;
                            ej0Var2.l = i7;
                            ej0Var2.w = i7 >= 26;
                            ej0Var2.v = i7 >= 24;
                            ej0Var2.u = i7 >= 21;
                            ej0Var2.t = i7 >= 20;
                            ej0Var2.s = i7 >= 19;
                            ej0Var2.r = i7 >= 17;
                            ej0Var2.q = i7 >= 16;
                            ej0Var2.p = i7 >= 15;
                            ej0Var2.o = i7 >= 14;
                            ej0Var2.n = i7 >= 9;
                            ej0Var2.m = i7 >= 6;
                            if (i7 < 3) {
                                owd.h("BillingClient", "In-app billing API version 3 is not supported on this device.");
                                i = 36;
                            }
                            ej0.p(ej0Var2, i4);
                            if (i4 != 0) {
                                qj0 qj0Var2 = izd.a;
                                osdVar.b(qj0Var2, i, null, z);
                                osdVar.c(qj0Var2);
                            } else {
                                try {
                                    Long a2 = osdVar.a(z);
                                    if (z) {
                                        dxe s = vxe.s();
                                        s.b();
                                        vxe.r((vxe) s.b, 6);
                                        l6f r = t6f.r();
                                        int i8 = osdVar.d;
                                        r.c(i8 > 0);
                                        r.d(i8);
                                        if (a2 != null) {
                                            long longValue = a2.longValue();
                                            r.b();
                                            t6f.p((t6f) r.b, longValue);
                                        }
                                        ej0 ej0Var3 = osdVar.e;
                                        s.b();
                                        vxe.q((vxe) s.b, (t6f) r.a());
                                        ej0Var3.i((vxe) s.a());
                                    } else {
                                        e5f p = p5f.p();
                                        cye s2 = vye.s();
                                        s2.b();
                                        vye.r((vye) s2.b, 0);
                                        p.b();
                                        p5f.n((p5f) p.b, (vye) s2.a());
                                        if (a2 != null) {
                                            long longValue2 = a2.longValue();
                                            p.b();
                                            p5f.o((p5f) p.b, longValue2);
                                        }
                                        osdVar.e.h.H((p5f) p.a());
                                    }
                                } catch (Throwable th2) {
                                    owd.i("BillingClient", "Unable to log.", th2);
                                }
                                osdVar.c(izd.g);
                            }
                        }
                    }
                }
                return null;
            case 4:
                return ((Context) this.b).getSharedPreferences("google_sdk_flags", 0);
            case 5:
                return k96.c.a(((jdf) this.b).g);
            case 6:
                return k96.c.a(((vgf) this.b).g);
            case 7:
                return k96.c.a(((qjf) this.b).g);
            case 8:
                return k96.c.a(((xsf) this.b).a);
            default:
                return k96.c.a(((iuf) this.b).g);
        }
    }
}
