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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class bod extends mad implements IInterface {
    public static final ji6 i = new ji6("MediaRouterProxy", null);
    public final i07 b;
    public final le1 c;
    public final HashMap d;
    public final jpd e;
    public final boolean f;

    public bod(Context context, i07 i07Var, le1 le1Var, jd4 jd4Var) {
        super("com.google.android.gms.cast.framework.internal.IMediaRouter", (byte) 4);
        this.d = new HashMap();
        this.b = i07Var;
        this.c = le1Var;
        int i2 = Build.VERSION.SDK_INT;
        boolean z = false;
        ji6 ji6Var = i;
        if (i2 <= 32) {
            Log.i(ji6Var.a, ji6Var.d("Don't need to set MediaRouterParams for Android S v2 or below", new Object[0]));
            return;
        }
        ji6Var.b("Set up MediaRouterParams based on module flag and CastOptions for Android T or above", new Object[0]);
        this.e = new jpd(le1Var);
        Intent intent = new Intent(context, (Class<?>) l47.class);
        intent.setPackage(context.getPackageName());
        boolean isEmpty = context.getPackageManager().queryBroadcastReceivers(intent, 0).isEmpty();
        this.f = !isEmpty;
        if (!isEmpty) {
            rgf.a(tcf.b0);
        }
        jd4Var.m(new String[]{"com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED"}).addOnCompleteListener(new qib(this, le1Var, z, (byte) 15));
    }

    public final void T(o17 o17Var) {
        this.b.getClass();
        i07.b();
        k35 c = i07.c();
        c.D = o17Var;
        no3 no3Var = o17Var != null ? new no3((Object) c, (Object) o17Var, (byte) 6) : null;
        no3 no3Var2 = c.C;
        if (no3Var2 != null) {
            no3Var2.o();
        }
        c.C = no3Var;
        if (no3Var != null) {
            c.l();
        }
    }

    public final void U(a07 a07Var, int i2) {
        Set set = (Set) this.d.get(a07Var);
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                this.b.a(a07Var, (b07) it.next(), i2);
            }
        }
    }

    public final void V(a07 a07Var) {
        Set set = (Set) this.d.get(a07Var);
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                this.b.h((b07) it.next());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // mad
    public final boolean d(int i2, Parcel parcel, Parcel parcel2) {
        vjd vjdVar = null;
        Bundle bundle = null;
        HashMap hashMap = this.d;
        int i3 = 0;
        i07 i07Var = this.b;
        switch (i2) {
            case 1:
                Bundle bundle2 = (Bundle) trd.a(parcel, Bundle.CREATOR);
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.internal.IMediaRouterCallback");
                    vjdVar = queryLocalInterface instanceof vjd ? (vjd) queryLocalInterface : new vjd(readStrongBinder, "com.google.android.gms.cast.framework.internal.IMediaRouterCallback", (byte) 3);
                }
                trd.b(parcel);
                a07 b = a07.b(bundle2);
                if (b != null) {
                    if (!hashMap.containsKey(b)) {
                        hashMap.put(b, new HashSet());
                    }
                    ((Set) hashMap.get(b)).add(new bld(vjdVar));
                }
                parcel2.writeNoException();
                return true;
            case 2:
                Bundle bundle3 = (Bundle) trd.a(parcel, Bundle.CREATOR);
                int readInt = parcel.readInt();
                trd.b(parcel);
                a07 b2 = a07.b(bundle3);
                if (b2 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        U(b2, readInt);
                    } else {
                        new le9(Looper.getMainLooper(), (byte) 3).post(new vq((Object) this, (Object) b2, readInt, (byte) 6));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 3:
                Bundle bundle4 = (Bundle) trd.a(parcel, Bundle.CREATOR);
                trd.b(parcel);
                a07 b3 = a07.b(bundle4);
                if (b3 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        V(b3);
                    } else {
                        new le9(Looper.getMainLooper(), (byte) 3).post(new pv4((Object) this, (Object) b3, (byte) 19));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 4:
                Bundle bundle5 = (Bundle) trd.a(parcel, Bundle.CREATOR);
                int readInt2 = parcel.readInt();
                trd.b(parcel);
                a07 b4 = a07.b(bundle5);
                if (b4 != null) {
                    i07Var.getClass();
                    i07.b();
                    k35 c = i07.c();
                    ArrayList arrayList = c.j;
                    if (!b4.d()) {
                        if ((readInt2 & 2) != 0 || !c.p) {
                            k07 k07Var = c.u;
                            Object[] objArr = k07Var != null && k07Var.c && c.f();
                            int size = arrayList.size();
                            for (int i4 = 0; i4 < size; i4++) {
                                g07 g07Var = (g07) arrayList.get(i4);
                                if (((readInt2 & 1) != 0 && g07Var.d()) || ((objArr != false && !g07Var.d() && g07Var.c() != c.r) || !g07Var.h(b4))) {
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
                trd.b(parcel);
                ji6 ji6Var = i;
                ji6Var.b("select route with routeId = %s", readString);
                i07Var.getClass();
                i07.b();
                ArrayList arrayList2 = i07.c().j;
                int size2 = arrayList2.size();
                int i5 = 0;
                while (true) {
                    if (i5 < size2) {
                        Object obj = arrayList2.get(i5);
                        i5++;
                        g07 g07Var2 = (g07) obj;
                        if (g07Var2.c.equals(readString)) {
                            ji6Var.b("media route is found and selected", new Object[0]);
                            i07.b();
                            i07.c().i(g07Var2, 3);
                        }
                    }
                }
                parcel2.writeNoException();
                return true;
            case 6:
                i07Var.getClass();
                i07.b();
                g07 g07Var3 = i07.c().v;
                if (g07Var3 == null) {
                    knb.g("There is no default route.  The media router has not yet been fully initialized.");
                    return false;
                }
                i07.b();
                i07.c().i(g07Var3, 3);
                parcel2.writeNoException();
                return true;
            case 7:
                i07Var.getClass();
                i07.b();
                g07 g07Var4 = i07.c().v;
                if (g07Var4 == null) {
                    knb.g("There is no default route.  The media router has not yet been fully initialized.");
                    return false;
                }
                boolean equals = i07.f().c.equals(g07Var4.c);
                parcel2.writeNoException();
                int i6 = trd.a;
                parcel2.writeInt(equals ? 1 : 0);
                return true;
            case 8:
                String readString2 = parcel.readString();
                trd.b(parcel);
                i07Var.getClass();
                i07.b();
                ArrayList arrayList3 = i07.c().j;
                int size3 = arrayList3.size();
                int i7 = 0;
                while (true) {
                    if (i7 < size3) {
                        Object obj2 = arrayList3.get(i7);
                        i7++;
                        g07 g07Var5 = (g07) obj2;
                        if (g07Var5.c.equals(readString2)) {
                            bundle = g07Var5.s;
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
                i07Var.getClass();
                String str = i07.f().c;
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
                        i07Var.h((b07) it2.next());
                    }
                }
                hashMap.clear();
                parcel2.writeNoException();
                return true;
            case 12:
                i07Var.getClass();
                i07.b();
                g07 g07Var6 = i07.c().w;
                if (g07Var6 != null && i07.f().c.equals(g07Var6.c)) {
                    i3 = 1;
                }
                parcel2.writeNoException();
                int i8 = trd.a;
                parcel2.writeInt(i3);
                return true;
            case 13:
                int readInt3 = parcel.readInt();
                trd.b(parcel);
                i07Var.getClass();
                i07.j(readInt3);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
