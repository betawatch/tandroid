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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class aod extends lad implements IInterface {
    public static final ii6 i = new ii6("MediaRouterProxy", null);
    public final h07 b;
    public final le1 c;
    public final HashMap d;
    public final ipd e;
    public final boolean f;

    public aod(Context context, h07 h07Var, le1 le1Var, id4 id4Var) {
        super("com.google.android.gms.cast.framework.internal.IMediaRouter", (byte) 4);
        this.d = new HashMap();
        this.b = h07Var;
        this.c = le1Var;
        int i2 = Build.VERSION.SDK_INT;
        boolean z = false;
        ii6 ii6Var = i;
        if (i2 <= 32) {
            Log.i(ii6Var.a, ii6Var.d("Don't need to set MediaRouterParams for Android S v2 or below", new Object[0]));
            return;
        }
        ii6Var.b("Set up MediaRouterParams based on module flag and CastOptions for Android T or above", new Object[0]);
        this.e = new ipd(le1Var);
        Intent intent = new Intent(context, (Class<?>) k47.class);
        intent.setPackage(context.getPackageName());
        boolean isEmpty = context.getPackageManager().queryBroadcastReceivers(intent, 0).isEmpty();
        this.f = !isEmpty;
        if (!isEmpty) {
            qgf.a(scf.b0);
        }
        id4Var.m(new String[]{"com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED"}).addOnCompleteListener(new pib(this, le1Var, z, (byte) 15));
    }

    public final void T(n17 n17Var) {
        this.b.getClass();
        h07.b();
        j35 c = h07.c();
        c.D = n17Var;
        no3 no3Var = n17Var != null ? new no3((Object) c, (Object) n17Var, (byte) 6) : null;
        no3 no3Var2 = c.C;
        if (no3Var2 != null) {
            no3Var2.o();
        }
        c.C = no3Var;
        if (no3Var != null) {
            c.l();
        }
    }

    public final void U(zz6 zz6Var, int i2) {
        Set set = (Set) this.d.get(zz6Var);
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                this.b.a(zz6Var, (a07) it.next(), i2);
            }
        }
    }

    public final void V(zz6 zz6Var) {
        Set set = (Set) this.d.get(zz6Var);
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                this.b.h((a07) it.next());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // lad
    public final boolean d(int i2, Parcel parcel, Parcel parcel2) {
        ujd ujdVar = null;
        Bundle bundle = null;
        HashMap hashMap = this.d;
        int i3 = 0;
        h07 h07Var = this.b;
        switch (i2) {
            case 1:
                Bundle bundle2 = (Bundle) srd.a(parcel, Bundle.CREATOR);
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.internal.IMediaRouterCallback");
                    ujdVar = queryLocalInterface instanceof ujd ? (ujd) queryLocalInterface : new ujd(readStrongBinder, "com.google.android.gms.cast.framework.internal.IMediaRouterCallback", (byte) 3);
                }
                srd.b(parcel);
                zz6 b = zz6.b(bundle2);
                if (b != null) {
                    if (!hashMap.containsKey(b)) {
                        hashMap.put(b, new HashSet());
                    }
                    ((Set) hashMap.get(b)).add(new ald(ujdVar));
                }
                parcel2.writeNoException();
                return true;
            case 2:
                Bundle bundle3 = (Bundle) srd.a(parcel, Bundle.CREATOR);
                int readInt = parcel.readInt();
                srd.b(parcel);
                zz6 b2 = zz6.b(bundle3);
                if (b2 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        U(b2, readInt);
                    } else {
                        new ke9(Looper.getMainLooper(), (byte) 3).post(new vq((Object) this, (Object) b2, readInt, (byte) 6));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 3:
                Bundle bundle4 = (Bundle) srd.a(parcel, Bundle.CREATOR);
                srd.b(parcel);
                zz6 b3 = zz6.b(bundle4);
                if (b3 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        V(b3);
                    } else {
                        new ke9(Looper.getMainLooper(), (byte) 3).post(new ov4((Object) this, (Object) b3, (byte) 19));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 4:
                Bundle bundle5 = (Bundle) srd.a(parcel, Bundle.CREATOR);
                int readInt2 = parcel.readInt();
                srd.b(parcel);
                zz6 b4 = zz6.b(bundle5);
                if (b4 != null) {
                    h07Var.getClass();
                    h07.b();
                    j35 c = h07.c();
                    ArrayList arrayList = c.j;
                    if (!b4.d()) {
                        if ((readInt2 & 2) != 0 || !c.p) {
                            j07 j07Var = c.u;
                            Object[] objArr = j07Var != null && j07Var.c && c.f();
                            int size = arrayList.size();
                            for (int i4 = 0; i4 < size; i4++) {
                                f07 f07Var = (f07) arrayList.get(i4);
                                if (((readInt2 & 1) != 0 && f07Var.d()) || ((objArr != false && !f07Var.d() && f07Var.c() != c.r) || !f07Var.h(b4))) {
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
                srd.b(parcel);
                ii6 ii6Var = i;
                ii6Var.b("select route with routeId = %s", readString);
                h07Var.getClass();
                h07.b();
                ArrayList arrayList2 = h07.c().j;
                int size2 = arrayList2.size();
                int i5 = 0;
                while (true) {
                    if (i5 < size2) {
                        Object obj = arrayList2.get(i5);
                        i5++;
                        f07 f07Var2 = (f07) obj;
                        if (f07Var2.c.equals(readString)) {
                            ii6Var.b("media route is found and selected", new Object[0]);
                            h07.b();
                            h07.c().i(f07Var2, 3);
                        }
                    }
                }
                parcel2.writeNoException();
                return true;
            case 6:
                h07Var.getClass();
                h07.b();
                f07 f07Var3 = h07.c().v;
                if (f07Var3 == null) {
                    jnb.g("There is no default route.  The media router has not yet been fully initialized.");
                    return false;
                }
                h07.b();
                h07.c().i(f07Var3, 3);
                parcel2.writeNoException();
                return true;
            case 7:
                h07Var.getClass();
                h07.b();
                f07 f07Var4 = h07.c().v;
                if (f07Var4 == null) {
                    jnb.g("There is no default route.  The media router has not yet been fully initialized.");
                    return false;
                }
                boolean equals = h07.f().c.equals(f07Var4.c);
                parcel2.writeNoException();
                int i6 = srd.a;
                parcel2.writeInt(equals ? 1 : 0);
                return true;
            case 8:
                String readString2 = parcel.readString();
                srd.b(parcel);
                h07Var.getClass();
                h07.b();
                ArrayList arrayList3 = h07.c().j;
                int size3 = arrayList3.size();
                int i7 = 0;
                while (true) {
                    if (i7 < size3) {
                        Object obj2 = arrayList3.get(i7);
                        i7++;
                        f07 f07Var5 = (f07) obj2;
                        if (f07Var5.c.equals(readString2)) {
                            bundle = f07Var5.s;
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
                h07Var.getClass();
                String str = h07.f().c;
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
                        h07Var.h((a07) it2.next());
                    }
                }
                hashMap.clear();
                parcel2.writeNoException();
                return true;
            case 12:
                h07Var.getClass();
                h07.b();
                f07 f07Var6 = h07.c().w;
                if (f07Var6 != null && h07.f().c.equals(f07Var6.c)) {
                    i3 = 1;
                }
                parcel2.writeNoException();
                int i8 = srd.a;
                parcel2.writeInt(i3);
                return true;
            case 13:
                int readInt3 = parcel.readInt();
                srd.b(parcel);
                h07Var.getClass();
                h07.j(readInt3);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
