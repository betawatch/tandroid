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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class and extends m9d implements IInterface {
    public static final ph6 i = new ph6("MediaRouterProxy", null);
    public final pz6 b;
    public final zd1 c;
    public final HashMap d;
    public final iod e;
    public final boolean f;

    public and(Context context, pz6 pz6Var, zd1 zd1Var, oc4 oc4Var) {
        super("com.google.android.gms.cast.framework.internal.IMediaRouter", (byte) 4);
        this.d = new HashMap();
        this.b = pz6Var;
        this.c = zd1Var;
        int i2 = Build.VERSION.SDK_INT;
        boolean z = false;
        ph6 ph6Var = i;
        if (i2 <= 32) {
            Log.i(ph6Var.a, ph6Var.d("Don't need to set MediaRouterParams for Android S v2 or below", new Object[0]));
            return;
        }
        ph6Var.b("Set up MediaRouterParams based on module flag and CastOptions for Android T or above", new Object[0]);
        this.e = new iod(zd1Var);
        Intent intent = new Intent(context, (Class<?>) s37.class);
        intent.setPackage(context.getPackageName());
        boolean isEmpty = context.getPackageManager().queryBroadcastReceivers(intent, 0).isEmpty();
        this.f = !isEmpty;
        if (!isEmpty) {
            qff.a(sbf.b0);
        }
        oc4Var.m(new String[]{"com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED"}).addOnCompleteListener(new pob(this, zd1Var, z, (byte) 13));
    }

    public final void T(v07 v07Var) {
        this.b.getClass();
        pz6.b();
        q25 c = pz6.c();
        c.D = v07Var;
        vn3 vn3Var = v07Var != null ? new vn3((Object) c, (Object) v07Var, (byte) 6) : null;
        vn3 vn3Var2 = c.C;
        if (vn3Var2 != null) {
            vn3Var2.o();
        }
        c.C = vn3Var;
        if (vn3Var != null) {
            c.l();
        }
    }

    public final void U(hz6 hz6Var, int i2) {
        Set set = (Set) this.d.get(hz6Var);
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                this.b.a(hz6Var, (iz6) it.next(), i2);
            }
        }
    }

    public final void V(hz6 hz6Var) {
        Set set = (Set) this.d.get(hz6Var);
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                this.b.h((iz6) it.next());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // m9d
    public final boolean d(int i2, Parcel parcel, Parcel parcel2) {
        vid vidVar = null;
        Bundle bundle = null;
        HashMap hashMap = this.d;
        int i3 = 0;
        pz6 pz6Var = this.b;
        switch (i2) {
            case 1:
                Bundle bundle2 = (Bundle) sqd.a(parcel, Bundle.CREATOR);
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.internal.IMediaRouterCallback");
                    vidVar = queryLocalInterface instanceof vid ? (vid) queryLocalInterface : new vid(readStrongBinder, "com.google.android.gms.cast.framework.internal.IMediaRouterCallback", (byte) 3);
                }
                sqd.b(parcel);
                hz6 b = hz6.b(bundle2);
                if (b != null) {
                    if (!hashMap.containsKey(b)) {
                        hashMap.put(b, new HashSet());
                    }
                    ((Set) hashMap.get(b)).add(new akd(vidVar));
                }
                parcel2.writeNoException();
                return true;
            case 2:
                Bundle bundle3 = (Bundle) sqd.a(parcel, Bundle.CREATOR);
                int readInt = parcel.readInt();
                sqd.b(parcel);
                hz6 b2 = hz6.b(bundle3);
                if (b2 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        U(b2, readInt);
                    } else {
                        new ud9(Looper.getMainLooper(), (byte) 3).post(new iq((Object) this, (Object) b2, readInt, (byte) 6));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 3:
                Bundle bundle4 = (Bundle) sqd.a(parcel, Bundle.CREATOR);
                sqd.b(parcel);
                hz6 b3 = hz6.b(bundle4);
                if (b3 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        V(b3);
                    } else {
                        new ud9(Looper.getMainLooper(), (byte) 3).post(new wu4((Object) this, (Object) b3, (byte) 19));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 4:
                Bundle bundle5 = (Bundle) sqd.a(parcel, Bundle.CREATOR);
                int readInt2 = parcel.readInt();
                sqd.b(parcel);
                hz6 b4 = hz6.b(bundle5);
                if (b4 != null) {
                    pz6Var.getClass();
                    pz6.b();
                    q25 c = pz6.c();
                    ArrayList arrayList = c.j;
                    if (!b4.d()) {
                        if ((readInt2 & 2) != 0 || !c.p) {
                            rz6 rz6Var = c.u;
                            Object[] objArr = rz6Var != null && rz6Var.c && c.f();
                            int size = arrayList.size();
                            for (int i4 = 0; i4 < size; i4++) {
                                nz6 nz6Var = (nz6) arrayList.get(i4);
                                if (((readInt2 & 1) != 0 && nz6Var.d()) || ((objArr != false && !nz6Var.d() && nz6Var.c() != c.r) || !nz6Var.h(b4))) {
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
                sqd.b(parcel);
                ph6 ph6Var = i;
                ph6Var.b("select route with routeId = %s", readString);
                pz6Var.getClass();
                pz6.b();
                ArrayList arrayList2 = pz6.c().j;
                int size2 = arrayList2.size();
                int i5 = 0;
                while (true) {
                    if (i5 < size2) {
                        Object obj = arrayList2.get(i5);
                        i5++;
                        nz6 nz6Var2 = (nz6) obj;
                        if (nz6Var2.c.equals(readString)) {
                            ph6Var.b("media route is found and selected", new Object[0]);
                            pz6.b();
                            pz6.c().i(nz6Var2, 3);
                        }
                    }
                }
                parcel2.writeNoException();
                return true;
            case 6:
                pz6Var.getClass();
                pz6.b();
                nz6 nz6Var3 = pz6.c().v;
                if (nz6Var3 == null) {
                    qmb.g("There is no default route.  The media router has not yet been fully initialized.");
                    return false;
                }
                pz6.b();
                pz6.c().i(nz6Var3, 3);
                parcel2.writeNoException();
                return true;
            case 7:
                pz6Var.getClass();
                pz6.b();
                nz6 nz6Var4 = pz6.c().v;
                if (nz6Var4 == null) {
                    qmb.g("There is no default route.  The media router has not yet been fully initialized.");
                    return false;
                }
                boolean equals = pz6.f().c.equals(nz6Var4.c);
                parcel2.writeNoException();
                int i6 = sqd.a;
                parcel2.writeInt(equals ? 1 : 0);
                return true;
            case 8:
                String readString2 = parcel.readString();
                sqd.b(parcel);
                pz6Var.getClass();
                pz6.b();
                ArrayList arrayList3 = pz6.c().j;
                int size3 = arrayList3.size();
                int i7 = 0;
                while (true) {
                    if (i7 < size3) {
                        Object obj2 = arrayList3.get(i7);
                        i7++;
                        nz6 nz6Var5 = (nz6) obj2;
                        if (nz6Var5.c.equals(readString2)) {
                            bundle = nz6Var5.s;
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
                pz6Var.getClass();
                String str = pz6.f().c;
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
                        pz6Var.h((iz6) it2.next());
                    }
                }
                hashMap.clear();
                parcel2.writeNoException();
                return true;
            case 12:
                pz6Var.getClass();
                pz6.b();
                nz6 nz6Var6 = pz6.c().w;
                if (nz6Var6 != null && pz6.f().c.equals(nz6Var6.c)) {
                    i3 = 1;
                }
                parcel2.writeNoException();
                int i8 = sqd.a;
                parcel2.writeInt(i3);
                return true;
            case 13:
                int readInt3 = parcel.readInt();
                sqd.b(parcel);
                pz6Var.getClass();
                pz6.j(readInt3);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
