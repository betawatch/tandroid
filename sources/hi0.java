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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class hi0 {
    public static final tc4[] D = new tc4[0];
    public boolean A;
    public volatile ssh B;
    public final AtomicInteger C;
    public int a;
    public long b;
    public long c;
    public int d;
    public long e;
    public volatile String f;
    public cz g;
    public final Context h;
    public final Looper i;
    public final efi j;
    public final rhg k;
    public final Object l;
    public final Object m;
    public kbg n;
    public fi0 o;
    public IInterface p;
    public final ArrayList q;
    public lzg r;
    public byte s;
    public final ovf t;
    public final q8b u;
    public final short v;
    public final String w;
    public volatile String x;
    public volatile g00 y;
    public wu2 z;

    /* JADX WARN: Multi-variable type inference failed */
    public hi0(Context context, Looper looper, efi efiVar, int i, ovf ovfVar, q8b q8bVar, String str) {
        Object obj = v75.d;
        this.f = null;
        this.l = new Object();
        this.m = new Object();
        this.q = new ArrayList();
        this.s = (byte) 1;
        this.z = null;
        this.A = false;
        this.B = null;
        this.C = new AtomicInteger(0);
        ryh.i(context, "Context must not be null");
        this.h = context;
        ryh.i(looper, "Looper must not be null");
        this.i = looper;
        ryh.i(efiVar, "Supervisor must not be null");
        this.j = efiVar;
        this.k = new rhg(this, looper);
        this.v = i;
        this.t = ovfVar;
        this.u = q8bVar;
        this.w = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A(int i, IInterface iInterface) {
        cz czVar;
        ryh.b((i == 4) == (iInterface != null));
        synchronized (this.l) {
            this.s = i;
            this.p = iInterface;
            Bundle bundle = null;
            if (i == 1) {
                lzg lzgVar = this.r;
                if (lzgVar != null) {
                    efi efiVar = this.j;
                    String str = (String) this.g.c;
                    ryh.h(str);
                    String str2 = (String) this.g.d;
                    if (this.w == null) {
                        this.h.getClass();
                    }
                    efiVar.c(str, str2, lzgVar, this.g.b);
                    this.r = null;
                }
            } else if (i == 2 || i == 3) {
                lzg lzgVar2 = this.r;
                if (lzgVar2 != null && (czVar = this.g) != null) {
                    String str3 = (String) czVar.c;
                    String str4 = (String) czVar.d;
                    StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 70 + String.valueOf(str4).length());
                    sb.append("Calling connect() while still connected, missing disconnect() for ");
                    sb.append(str3);
                    sb.append(" on ");
                    sb.append(str4);
                    Log.e("GmsClient", sb.toString());
                    efi efiVar2 = this.j;
                    String str5 = (String) this.g.c;
                    ryh.h(str5);
                    String str6 = (String) this.g.d;
                    if (this.w == null) {
                        this.h.getClass();
                    }
                    efiVar2.c(str5, str6, lzgVar2, this.g.b);
                    this.C.incrementAndGet();
                }
                lzg lzgVar3 = new lzg(this, this.C.get());
                this.r = lzgVar3;
                String o = o();
                String n = n();
                boolean p = p();
                this.g = new cz(o, n, p, (byte) 15);
                if (p && i() < 17895000) {
                    throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf((String) this.g.c)));
                }
                efi efiVar3 = this.j;
                String str7 = (String) this.g.c;
                ryh.h(str7);
                String str8 = (String) this.g.d;
                String str9 = this.w;
                if (str9 == null) {
                    str9 = this.h.getClass().getName();
                }
                wu2 b = efiVar3.b(new s8i(str7, str8, this.g.b), lzgVar3, str9);
                if (!b.d()) {
                    cz czVar2 = this.g;
                    String str10 = (String) czVar2.c;
                    String str11 = (String) czVar2.d;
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
                    cch cchVar = new cch(this, i2, bundle);
                    rhg rhgVar = this.k;
                    rhgVar.sendMessage(rhgVar.obtainMessage(7, i3, -1, cchVar));
                }
            } else if (i == 4) {
                ryh.h(iInterface);
                IInterface iInterface2 = iInterface;
                this.c = System.currentTimeMillis();
            }
        }
    }

    public void a(fi0 fi0Var) {
        ryh.i(fi0Var, "Connection progress callbacks cannot be null.");
        this.o = fi0Var;
        A(2, null);
    }

    public IInterface b(IBinder iBinder) {
        iBinder.getClass();
        int i = aq5.b;
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
        return queryLocalInterface instanceof bq5 ? (bq5) queryLocalInterface : new zp5(iBinder);
    }

    public void c() {
        this.C.incrementAndGet();
        ArrayList arrayList = this.q;
        synchronized (arrayList) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((tag) arrayList.get(i)).d();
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
        kbg kbgVar;
        long j;
        synchronized (this.l) {
            b = this.s;
            iInterface = this.p;
        }
        synchronized (this.m) {
            kbgVar = this.n;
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
        if (kbgVar == null) {
            printWriter.println("null");
        } else {
            printWriter.append("IGmsServiceBroker@").println(Integer.toHexString(System.identityHashCode(kbgVar.a)));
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
            printWriter.append((CharSequence) str).append("lastFailedStatus=").append((CharSequence) nfh.a(this.d));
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

    public tc4[] f() {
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

    public void j(lp5 lp5Var, Set set) {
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
        int i = w75.a;
        Scope[] scopeArr = z05.I;
        Bundle bundle = new Bundle();
        tc4[] tc4VarArr = z05.J;
        z05 z05Var = new z05(6, s, i, null, null, scopeArr, bundle, null, tc4VarArr, tc4VarArr, true, 0, false, str);
        z05Var.d = this.h.getPackageName();
        z05Var.h = h;
        if (set != null) {
            z05Var.f = (Scope[]) set.toArray(new Scope[0]);
        }
        if (w()) {
            z05Var.n = new Account("<<default account>>", "com.google");
            if (lp5Var != null) {
                z05Var.e = lp5Var.asBinder();
            }
        } else if (this instanceof acg) {
            z05Var.n = null;
        }
        z05Var.r = D;
        z05Var.s = f();
        if (x()) {
            z05Var.y = true;
        }
        try {
            synchronized (this.m) {
                kbg kbgVar = this.n;
                if (kbgVar != null) {
                    kbgVar.a(new ntg(this, this.C.get()), z05Var);
                } else {
                    Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                }
            }
        } catch (DeadObjectException e) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            int i2 = this.C.get();
            rhg rhgVar = this.k;
            rhgVar.sendMessage(rhgVar.obtainMessage(6, i2, 3));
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
            ryh.i(iInterface2, "Client is connected but service is null");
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

    public void s(wu2 wu2Var) {
        this.d = wu2Var.b;
        this.e = System.currentTimeMillis();
    }

    public void t(int i) {
        this.a = i;
        this.b = System.currentTimeMillis();
    }

    public void u(int i, IBinder iBinder, Bundle bundle, int i2) {
        s4h s4hVar = new s4h(this, i, iBinder, bundle);
        rhg rhgVar = this.k;
        rhgVar.sendMessage(rhgVar.obtainMessage(1, i2, -1, s4hVar));
    }

    public boolean v() {
        return true;
    }

    public boolean w() {
        return false;
    }

    public boolean x() {
        return this instanceof vn9;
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
        rhg rhgVar = this.k;
        rhgVar.sendMessage(rhgVar.obtainMessage(i, this.C.get(), 16));
    }
}
