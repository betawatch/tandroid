// default package

import android.accounts.Account;
import android.content.AttributionSource;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class aj0 {
    public static final hg4[] D = new hg4[0];
    public boolean A;
    public volatile cxg B;
    public final AtomicInteger C;
    public int a;
    public long b;
    public long c;
    public int d;
    public long e;
    public volatile String f;
    public rz g;
    public final Context h;
    public final Looper i;
    public final njh j;
    public final amf k;
    public final Object l;
    public final Object m;
    public vff n;
    public yi0 o;
    public IInterface p;
    public final ArrayList q;
    public v3g r;
    public byte s;
    public final h8a t;
    public final hde u;
    public final short v;
    public final String w;
    public volatile String x;
    public volatile v00 y;
    public mx2 z;

    /* JADX WARN: Multi-variable type inference failed */
    public aj0(Context context, Looper looper, njh njhVar, int i, h8a h8aVar, hde hdeVar, String str) {
        Object obj = vb5.d;
        this.f = null;
        this.l = new Object();
        this.m = new Object();
        this.q = new ArrayList();
        this.s = (byte) 1;
        this.z = null;
        this.A = false;
        this.B = null;
        this.C = new AtomicInteger(0);
        t2h.i(context, "Context must not be null");
        this.h = context;
        t2h.i(looper, "Looper must not be null");
        this.i = looper;
        t2h.i(njhVar, "Supervisor must not be null");
        this.j = njhVar;
        this.k = new amf(this, looper);
        this.v = i;
        this.t = h8aVar;
        this.u = hdeVar;
        this.w = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A(int i, IInterface iInterface) {
        rz rzVar;
        t2h.b((i == 4) == (iInterface != null));
        synchronized (this.l) {
            this.s = i;
            this.p = iInterface;
            Bundle bundle = null;
            if (i == 1) {
                v3g v3gVar = this.r;
                if (v3gVar != null) {
                    njh njhVar = this.j;
                    String str = (String) this.g.c;
                    t2h.h(str);
                    String str2 = (String) this.g.d;
                    if (this.w == null) {
                        this.h.getClass();
                    }
                    njhVar.c(str, str2, v3gVar, this.g.b);
                    this.r = null;
                }
            } else if (i == 2 || i == 3) {
                v3g v3gVar2 = this.r;
                if (v3gVar2 != null && (rzVar = this.g) != null) {
                    String str3 = (String) rzVar.c;
                    String str4 = (String) rzVar.d;
                    StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 70 + String.valueOf(str4).length());
                    sb.append("Calling connect() while still connected, missing disconnect() for ");
                    sb.append(str3);
                    sb.append(" on ");
                    sb.append(str4);
                    Log.e("GmsClient", sb.toString());
                    njh njhVar2 = this.j;
                    String str5 = (String) this.g.c;
                    t2h.h(str5);
                    String str6 = (String) this.g.d;
                    if (this.w == null) {
                        this.h.getClass();
                    }
                    njhVar2.c(str5, str6, v3gVar2, this.g.b);
                    this.C.incrementAndGet();
                }
                v3g v3gVar3 = new v3g(this, this.C.get());
                this.r = v3gVar3;
                String o = o();
                String n = n();
                boolean p = p();
                this.g = new rz(o, n, p, (byte) 15);
                if (p && i() < 17895000) {
                    throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf((String) this.g.c)));
                }
                njh njhVar3 = this.j;
                String str7 = (String) this.g.c;
                t2h.h(str7);
                String str8 = (String) this.g.d;
                String str9 = this.w;
                if (str9 == null) {
                    str9 = this.h.getClass().getName();
                }
                mx2 b = njhVar3.b(new cdh(str7, str8, this.g.b), v3gVar3, str9);
                if (!b.d()) {
                    rz rzVar2 = this.g;
                    String str10 = (String) rzVar2.c;
                    String str11 = (String) rzVar2.d;
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str10).length() + 34 + String.valueOf(str11).length());
                    sb2.append("unable to connect to service: ");
                    sb2.append(str10);
                    sb2.append(" on ");
                    sb2.append(str11);
                    Log.w("GmsClient", sb2.toString());
                    int i2 = b.b;
                    if (i2 == -1) {
                        i2 = 16;
                    }
                    if (b.c != null) {
                        bundle = new Bundle();
                        bundle.putParcelable("pendingIntent", b.c);
                    }
                    int i3 = this.C.get();
                    lgg lggVar = new lgg(this, i2, bundle);
                    amf amfVar = this.k;
                    amfVar.sendMessage(amfVar.obtainMessage(7, i3, -1, lggVar));
                }
            } else if (i == 4) {
                t2h.h(iInterface);
                IInterface iInterface2 = iInterface;
                this.c = System.currentTimeMillis();
            }
        }
    }

    public void a(yi0 yi0Var) {
        t2h.i(yi0Var, "Connection progress callbacks cannot be null.");
        this.o = yi0Var;
        A(2, null);
    }

    public IInterface b(IBinder iBinder) {
        iBinder.getClass();
        int i = lv5.b;
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
        return queryLocalInterface instanceof mv5 ? (mv5) queryLocalInterface : new kv5(iBinder);
    }

    public void c() {
        this.C.incrementAndGet();
        ArrayList arrayList = this.q;
        synchronized (arrayList) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((cff) arrayList.get(i)).d();
            }
            arrayList.clear();
        }
        synchronized (this.m) {
            this.n = null;
        }
        A(1, null);
    }

    public final void d(String str) {
        this.f = str;
        c();
    }

    public void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        byte b;
        IInterface iInterface;
        vff vffVar;
        long j;
        synchronized (this.l) {
            b = this.s;
            iInterface = this.p;
        }
        synchronized (this.m) {
            vffVar = this.n;
        }
        printWriter.append((CharSequence) str).append("mConnectState=");
        if (b == 1) {
            printWriter.print("DISCONNECTED");
        } else if (b == 2) {
            printWriter.print("REMOTE_CONNECTING");
        } else if (b == 3) {
            printWriter.print("LOCAL_CONNECTING");
        } else if (b == 4) {
            printWriter.print("CONNECTED");
        } else if (b != 5) {
            printWriter.print("UNKNOWN");
        } else {
            printWriter.print("DISCONNECTING");
        }
        printWriter.append(" mService=");
        if (iInterface == null) {
            printWriter.append("null");
        } else {
            printWriter.append((CharSequence) l()).append("@").append((CharSequence) Integer.toHexString(System.identityHashCode(iInterface.asBinder())));
        }
        printWriter.append(" mServiceBroker=");
        if (vffVar == null) {
            printWriter.println("null");
        } else {
            printWriter.append("IGmsServiceBroker@").println(Integer.toHexString(System.identityHashCode(vffVar.a)));
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US);
        if (this.c > 0) {
            PrintWriter append = printWriter.append((CharSequence) str).append("lastConnectedTime=");
            long j2 = this.c;
            String format = simpleDateFormat.format(new Date(j2));
            j = 0;
            StringBuilder sb = new StringBuilder(String.valueOf(j2).length() + 1 + String.valueOf(format).length());
            sb.append(j2);
            sb.append(" ");
            sb.append(format);
            append.println(sb.toString());
        } else {
            j = 0;
        }
        if (this.b > j) {
            printWriter.append((CharSequence) str).append("lastSuspendedCause=");
            int i = this.a;
            if (i == 1) {
                printWriter.append("CAUSE_SERVICE_DISCONNECTED");
            } else if (i == 2) {
                printWriter.append("CAUSE_NETWORK_LOST");
            } else if (i != 3) {
                printWriter.append((CharSequence) String.valueOf(i));
            } else {
                printWriter.append("CAUSE_DEAD_OBJECT_EXCEPTION");
            }
            PrintWriter append2 = printWriter.append(" lastSuspendedTime=");
            long j3 = this.b;
            String format2 = simpleDateFormat.format(new Date(j3));
            StringBuilder sb2 = new StringBuilder(String.valueOf(j3).length() + 1 + String.valueOf(format2).length());
            sb2.append(j3);
            sb2.append(" ");
            sb2.append(format2);
            append2.println(sb2.toString());
        }
        if (this.e > j) {
            printWriter.append((CharSequence) str).append("lastFailedStatus=").append((CharSequence) hjg.a(this.d));
            PrintWriter append3 = printWriter.append(" lastFailedTime=");
            long j4 = this.e;
            String format3 = simpleDateFormat.format(new Date(j4));
            StringBuilder sb3 = new StringBuilder(String.valueOf(j4).length() + 1 + String.valueOf(format3).length());
            sb3.append(j4);
            sb3.append(" ");
            sb3.append(format3);
            append3.println(sb3.toString());
        }
    }

    public hg4[] f() {
        return D;
    }

    public Bundle g() {
        return null;
    }

    public Bundle h() {
        return new Bundle();
    }

    public int i() {
        return 17895000;
    }

    public void j(wu5 wu5Var, Set set) {
        String attributionTag;
        Bundle h = h();
        if (Build.VERSION.SDK_INT < 31) {
            attributionTag = this.x;
        } else if (this.y == null) {
            attributionTag = this.x;
        } else {
            AttributionSource attributionSource = this.y.a;
            attributionTag = attributionSource == null ? this.x : attributionSource.getAttributionTag() == null ? this.x : attributionSource.getAttributionTag();
        }
        String str = attributionTag;
        short s = this.v;
        int i = wb5.a;
        Scope[] scopeArr = y45.I;
        Bundle bundle = new Bundle();
        hg4[] hg4VarArr = y45.J;
        y45 y45Var = new y45(6, s, i, null, null, scopeArr, bundle, null, hg4VarArr, hg4VarArr, true, 0, false, str);
        y45Var.d = this.h.getPackageName();
        y45Var.h = h;
        if (set != null) {
            y45Var.f = (Scope[]) set.toArray(new Scope[0]);
        }
        if (w()) {
            y45Var.n = new Account("<<default account>>", "com.google");
            if (wu5Var != null) {
                y45Var.e = wu5Var.asBinder();
            }
        } else if (this instanceof kgf) {
            y45Var.n = null;
        }
        y45Var.r = D;
        y45Var.s = f();
        if (x()) {
            y45Var.y = true;
        }
        try {
            synchronized (this.m) {
                vff vffVar = this.n;
                if (vffVar != null) {
                    vffVar.a(new wxf(this, this.C.get()), y45Var);
                } else {
                    Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                }
            }
        } catch (DeadObjectException e) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            int i2 = this.C.get();
            amf amfVar = this.k;
            amfVar.sendMessage(amfVar.obtainMessage(6, i2, 3));
        } catch (RemoteException e2) {
            e = e2;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            u(8, null, null, this.C.get());
        } catch (SecurityException e3) {
            throw e3;
        } catch (RuntimeException e4) {
            e = e4;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            u(8, null, null, this.C.get());
        }
    }

    public final IInterface k() {
        IInterface iInterface;
        synchronized (this.l) {
            if (this.s == 5) {
                throw new DeadObjectException();
            }
            if (!q()) {
                throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
            }
            IInterface iInterface2 = this.p;
            t2h.i(iInterface2, "Client is connected but service is null");
            iInterface = iInterface2;
        }
        return iInterface;
    }

    public String l() {
        return "com.google.android.gms.identitycredentials.internal.IIdentityCredentialService";
    }

    public Intent m() {
        throw new UnsupportedOperationException("Not a sign in API");
    }

    public String n() {
        return "com.google.android.gms.identitycredentials.service.START";
    }

    public String o() {
        return "com.google.android.gms";
    }

    public boolean p() {
        return i() >= 211700000;
    }

    public final boolean q() {
        boolean z;
        synchronized (this.l) {
            z = this.s == 4;
        }
        return z;
    }

    public final boolean r() {
        boolean z;
        synchronized (this.l) {
            byte b = this.s;
            z = true;
            if (b != 2 && b != 3) {
                z = false;
            }
        }
        return z;
    }

    public void s(mx2 mx2Var) {
        this.d = mx2Var.b;
        this.e = System.currentTimeMillis();
    }

    public void t(int i) {
        this.a = i;
        this.b = System.currentTimeMillis();
    }

    public void u(int i, IBinder iBinder, Bundle bundle, int i2) {
        c9g c9gVar = new c9g(this, i, iBinder, bundle);
        amf amfVar = this.k;
        amfVar.sendMessage(amfVar.obtainMessage(1, i2, -1, c9gVar));
    }

    public boolean v() {
        return true;
    }

    public boolean w() {
        return false;
    }

    public boolean x() {
        return this instanceof ju9;
    }

    public final /* synthetic */ boolean y(int i, int i2, IInterface iInterface) {
        synchronized (this.l) {
            if (this.s != i) {
                return false;
            }
            A(i2, iInterface);
            return true;
        }
    }

    public final /* synthetic */ void z() {
        byte b;
        int i;
        synchronized (this.l) {
            b = this.s;
        }
        if (b == 3) {
            this.A = true;
            i = 5;
        } else {
            i = 4;
        }
        amf amfVar = this.k;
        amfVar.sendMessage(amfVar.obtainMessage(i, this.C.get(), 16));
    }
}
