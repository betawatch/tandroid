// default package

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class s2e extends jpd implements IInterface {
    public static final jq6 i = new jq6("MediaRouterProxy", null);
    public final j87 b;
    public final qf1 c;
    public final HashMap d;
    public final a4e e;
    public final boolean f;

    public s2e(Context context, j87 j87Var, qf1 qf1Var, di4 di4Var) {
        super("com.google.android.gms.cast.framework.internal.IMediaRouter", (byte) 4);
        this.d = new HashMap();
        this.b = j87Var;
        this.c = qf1Var;
        int i2 = Build.VERSION.SDK_INT;
        jq6 jq6Var = i;
        if (i2 <= 32) {
            Log.i(jq6Var.a, jq6Var.d("Don't need to set MediaRouterParams for Android S v2 or below", new Object[0]));
            return;
        }
        jq6Var.b("Set up MediaRouterParams based on module flag and CastOptions for Android T or above", new Object[0]);
        this.e = new a4e(qf1Var);
        Intent intent = new Intent(context, (Class<?>) lc7.class);
        intent.setPackage(context.getPackageName());
        boolean isEmpty = context.getPackageManager().queryBroadcastReceivers(intent, 0).isEmpty();
        this.f = !isEmpty;
        if (!isEmpty) {
            jvf.a(krf.e0);
        }
        di4Var.m(new String[]{"com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED"}).addOnCompleteListener(new iga(this, qf1Var, (byte) 21));
    }

    public final void T(p97 p97Var) {
        this.b.getClass();
        j87.b();
        la5 c = j87.c();
        c.D = p97Var;
        re3 re3Var = p97Var != null ? new re3(c, p97Var) : null;
        re3 re3Var2 = c.C;
        if (re3Var2 != null) {
            re3Var2.k();
        }
        c.C = re3Var;
        if (re3Var != null) {
            c.l();
        }
    }

    public final void U(b87 b87Var, int i2) {
        Set set = (Set) this.d.get(b87Var);
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                this.b.a(b87Var, (c87) it.next(), i2);
            }
        }
    }

    public final void V(b87 b87Var) {
        Set set = (Set) this.d.get(b87Var);
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                this.b.h((c87) it.next());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jpd
    public final boolean d(int i2, Parcel parcel, Parcel parcel2) {
        ryd rydVar = null;
        Bundle bundle = null;
        HashMap hashMap = this.d;
        int i3 = 0;
        j87 j87Var = this.b;
        switch (i2) {
            case 1:
                Bundle bundle2 = (Bundle) l6e.a(parcel, Bundle.CREATOR);
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.internal.IMediaRouterCallback");
                    rydVar = queryLocalInterface instanceof ryd ? (ryd) queryLocalInterface : new ryd(readStrongBinder, "com.google.android.gms.cast.framework.internal.IMediaRouterCallback", (byte) 3);
                }
                l6e.b(parcel);
                b87 b = b87.b(bundle2);
                if (b != null) {
                    if (!hashMap.containsKey(b)) {
                        hashMap.put(b, new HashSet());
                    }
                    ((Set) hashMap.get(b)).add(new vzd(rydVar));
                }
                parcel2.writeNoException();
                return true;
            case 2:
                Bundle bundle3 = (Bundle) l6e.a(parcel, Bundle.CREATOR);
                int readInt = parcel.readInt();
                l6e.b(parcel);
                b87 b2 = b87.b(bundle3);
                if (b2 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        U(b2, readInt);
                    } else {
                        new yo9(Looper.getMainLooper(), (byte) 3).post(new kr((Object) this, (Object) b2, readInt, (byte) 6));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 3:
                Bundle bundle4 = (Bundle) l6e.a(parcel, Bundle.CREATOR);
                l6e.b(parcel);
                b87 b3 = b87.b(bundle4);
                if (b3 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        V(b3);
                    } else {
                        new yo9(Looper.getMainLooper(), (byte) 3).post(new vbe((Object) this, (Object) b3, (byte) 17));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 4:
                Bundle bundle5 = (Bundle) l6e.a(parcel, Bundle.CREATOR);
                int readInt2 = parcel.readInt();
                l6e.b(parcel);
                b87 b4 = b87.b(bundle5);
                if (b4 != null) {
                    j87Var.getClass();
                    j87.b();
                    la5 c = j87.c();
                    ArrayList arrayList = c.j;
                    if (!b4.d()) {
                        if ((readInt2 & 2) != 0 || !c.p) {
                            l87 l87Var = c.u;
                            Object[] objArr = l87Var != null && l87Var.c && c.f();
                            int size = arrayList.size();
                            for (int i4 = 0; i4 < size; i4++) {
                                h87 h87Var = (h87) arrayList.get(i4);
                                if (((readInt2 & 1) != 0 && h87Var.d()) || ((objArr != false && !h87Var.d() && h87Var.c() != c.r) || !h87Var.h(b4))) {
                                }
                            }
                        }
                        i3 = 1;
                    }
                }
                parcel2.writeNoException();
                parcel2.writeInt(i3);
                return true;
            case 5:
                String readString = parcel.readString();
                l6e.b(parcel);
                jq6 jq6Var = i;
                jq6Var.b("select route with routeId = %s", readString);
                j87Var.getClass();
                j87.b();
                ArrayList arrayList2 = j87.c().j;
                int size2 = arrayList2.size();
                int i5 = 0;
                while (true) {
                    if (i5 < size2) {
                        Object obj = arrayList2.get(i5);
                        i5++;
                        h87 h87Var2 = (h87) obj;
                        if (h87Var2.c.equals(readString)) {
                            jq6Var.b("media route is found and selected", new Object[0]);
                            j87.b();
                            j87.c().i(h87Var2, 3);
                        }
                    }
                }
                parcel2.writeNoException();
                return true;
            case 6:
                j87Var.getClass();
                j87.b();
                h87 h87Var3 = j87.c().v;
                if (h87Var3 == null) {
                    wzb.b("There is no default route.  The media router has not yet been fully initialized.");
                    return false;
                }
                j87.b();
                j87.c().i(h87Var3, 3);
                parcel2.writeNoException();
                return true;
            case 7:
                j87Var.getClass();
                j87.b();
                h87 h87Var4 = j87.c().v;
                if (h87Var4 == null) {
                    wzb.b("There is no default route.  The media router has not yet been fully initialized.");
                    return false;
                }
                boolean equals = j87.f().c.equals(h87Var4.c);
                parcel2.writeNoException();
                int i6 = l6e.a;
                parcel2.writeInt(equals ? 1 : 0);
                return true;
            case 8:
                String readString2 = parcel.readString();
                l6e.b(parcel);
                j87Var.getClass();
                j87.b();
                ArrayList arrayList3 = j87.c().j;
                int size3 = arrayList3.size();
                int i7 = 0;
                while (true) {
                    if (i7 < size3) {
                        Object obj2 = arrayList3.get(i7);
                        i7++;
                        h87 h87Var5 = (h87) obj2;
                        if (h87Var5.c.equals(readString2)) {
                            bundle = h87Var5.s;
                        }
                    }
                }
                parcel2.writeNoException();
                if (bundle == null) {
                    parcel2.writeInt(0);
                    return true;
                }
                parcel2.writeInt(1);
                bundle.writeToParcel(parcel2, 1);
                return true;
            case 9:
                j87Var.getClass();
                String str = j87.f().c;
                parcel2.writeNoException();
                parcel2.writeString(str);
                return true;
            case 10:
                parcel2.writeNoException();
                parcel2.writeInt(12451000);
                return true;
            case 11:
                Iterator it = hashMap.values().iterator();
                while (it.hasNext()) {
                    Iterator it2 = ((Set) it.next()).iterator();
                    while (it2.hasNext()) {
                        j87Var.h((c87) it2.next());
                    }
                }
                hashMap.clear();
                parcel2.writeNoException();
                return true;
            case 12:
                j87Var.getClass();
                j87.b();
                h87 h87Var6 = j87.c().w;
                if (h87Var6 != null && j87.f().c.equals(h87Var6.c)) {
                    i3 = 1;
                }
                parcel2.writeNoException();
                int i8 = l6e.a;
                parcel2.writeInt(i3);
                return true;
            case 13:
                int readInt3 = parcel.readInt();
                l6e.b(parcel);
                j87Var.getClass();
                j87.j(readInt3);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
