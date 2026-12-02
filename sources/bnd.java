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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class bnd extends n9d implements IInterface {
    public static final oh6 i = new oh6("MediaRouterProxy", null);
    public final oz6 b;
    public final zd1 c;
    public final HashMap d;
    public final jod e;
    public final boolean f;

    public bnd(Context context, oz6 oz6Var, zd1 zd1Var, nc4 nc4Var) {
        super("com.google.android.gms.cast.framework.internal.IMediaRouter", (byte) 4);
        this.d = new HashMap();
        this.b = oz6Var;
        this.c = zd1Var;
        int i2 = Build.VERSION.SDK_INT;
        boolean z = false;
        oh6 oh6Var = i;
        if (i2 <= 32) {
            Log.i(oh6Var.a, oh6Var.d("Don't need to set MediaRouterParams for Android S v2 or below", new Object[0]));
            return;
        }
        oh6Var.b("Set up MediaRouterParams based on module flag and CastOptions for Android T or above", new Object[0]);
        this.e = new jod(zd1Var);
        Intent intent = new Intent(context, (Class<?>) r37.class);
        intent.setPackage(context.getPackageName());
        boolean isEmpty = context.getPackageManager().queryBroadcastReceivers(intent, 0).isEmpty();
        this.f = !isEmpty;
        if (!isEmpty) {
            rff.a(tbf.b0);
        }
        nc4Var.m(new String[]{"com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED"}).addOnCompleteListener(new qob(this, zd1Var, z, (byte) 13));
    }

    public final void T(u07 u07Var) {
        this.b.getClass();
        oz6.b();
        p25 c = oz6.c();
        c.D = u07Var;
        un3 un3Var = u07Var != null ? new un3((Object) c, (Object) u07Var, (byte) 6) : null;
        un3 un3Var2 = c.C;
        if (un3Var2 != null) {
            un3Var2.o();
        }
        c.C = un3Var;
        if (un3Var != null) {
            c.l();
        }
    }

    public final void U(gz6 gz6Var, int i2) {
        Set set = (Set) this.d.get(gz6Var);
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                this.b.a(gz6Var, (hz6) it.next(), i2);
            }
        }
    }

    public final void V(gz6 gz6Var) {
        Set set = (Set) this.d.get(gz6Var);
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                this.b.h((hz6) it.next());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // n9d
    public final boolean d(int i2, Parcel parcel, Parcel parcel2) {
        wid widVar = null;
        Bundle bundle = null;
        HashMap hashMap = this.d;
        int i3 = 0;
        oz6 oz6Var = this.b;
        switch (i2) {
            case 1:
                Bundle bundle2 = (Bundle) tqd.a(parcel, Bundle.CREATOR);
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.internal.IMediaRouterCallback");
                    widVar = queryLocalInterface instanceof wid ? (wid) queryLocalInterface : new wid(readStrongBinder, "com.google.android.gms.cast.framework.internal.IMediaRouterCallback", (byte) 3);
                }
                tqd.b(parcel);
                gz6 b = gz6.b(bundle2);
                if (b != null) {
                    if (!hashMap.containsKey(b)) {
                        hashMap.put(b, new HashSet());
                    }
                    ((Set) hashMap.get(b)).add(new bkd(widVar));
                }
                parcel2.writeNoException();
                return true;
            case 2:
                Bundle bundle3 = (Bundle) tqd.a(parcel, Bundle.CREATOR);
                int readInt = parcel.readInt();
                tqd.b(parcel);
                gz6 b2 = gz6.b(bundle3);
                if (b2 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        U(b2, readInt);
                    } else {
                        new vd9(Looper.getMainLooper(), (byte) 3).post(new iq((Object) this, (Object) b2, readInt, (byte) 6));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 3:
                Bundle bundle4 = (Bundle) tqd.a(parcel, Bundle.CREATOR);
                tqd.b(parcel);
                gz6 b3 = gz6.b(bundle4);
                if (b3 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        V(b3);
                    } else {
                        new vd9(Looper.getMainLooper(), (byte) 3).post(new vu4((Object) this, (Object) b3, (byte) 19));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 4:
                Bundle bundle5 = (Bundle) tqd.a(parcel, Bundle.CREATOR);
                int readInt2 = parcel.readInt();
                tqd.b(parcel);
                gz6 b4 = gz6.b(bundle5);
                if (b4 != null) {
                    oz6Var.getClass();
                    oz6.b();
                    p25 c = oz6.c();
                    ArrayList arrayList = c.j;
                    if (!b4.d()) {
                        if ((readInt2 & 2) != 0 || !c.p) {
                            qz6 qz6Var = c.u;
                            Object[] objArr = qz6Var != null && qz6Var.c && c.f();
                            int size = arrayList.size();
                            for (int i4 = 0; i4 < size; i4++) {
                                mz6 mz6Var = (mz6) arrayList.get(i4);
                                if (((readInt2 & 1) != 0 && mz6Var.d()) || ((objArr != false && !mz6Var.d() && mz6Var.c() != c.r) || !mz6Var.h(b4))) {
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
                tqd.b(parcel);
                oh6 oh6Var = i;
                oh6Var.b("select route with routeId = %s", readString);
                oz6Var.getClass();
                oz6.b();
                ArrayList arrayList2 = oz6.c().j;
                int size2 = arrayList2.size();
                int i5 = 0;
                while (true) {
                    if (i5 < size2) {
                        Object obj = arrayList2.get(i5);
                        i5++;
                        mz6 mz6Var2 = (mz6) obj;
                        if (mz6Var2.c.equals(readString)) {
                            oh6Var.b("media route is found and selected", new Object[0]);
                            oz6.b();
                            oz6.c().i(mz6Var2, 3);
                        }
                    }
                }
                parcel2.writeNoException();
                return true;
            case 6:
                oz6Var.getClass();
                oz6.b();
                mz6 mz6Var3 = oz6.c().v;
                if (mz6Var3 == null) {
                    rmb.g("There is no default route.  The media router has not yet been fully initialized.");
                    return false;
                }
                oz6.b();
                oz6.c().i(mz6Var3, 3);
                parcel2.writeNoException();
                return true;
            case 7:
                oz6Var.getClass();
                oz6.b();
                mz6 mz6Var4 = oz6.c().v;
                if (mz6Var4 == null) {
                    rmb.g("There is no default route.  The media router has not yet been fully initialized.");
                    return false;
                }
                boolean equals = oz6.f().c.equals(mz6Var4.c);
                parcel2.writeNoException();
                int i6 = tqd.a;
                parcel2.writeInt(equals ? 1 : 0);
                return true;
            case 8:
                String readString2 = parcel.readString();
                tqd.b(parcel);
                oz6Var.getClass();
                oz6.b();
                ArrayList arrayList3 = oz6.c().j;
                int size3 = arrayList3.size();
                int i7 = 0;
                while (true) {
                    if (i7 < size3) {
                        Object obj2 = arrayList3.get(i7);
                        i7++;
                        mz6 mz6Var5 = (mz6) obj2;
                        if (mz6Var5.c.equals(readString2)) {
                            bundle = mz6Var5.s;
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
                oz6Var.getClass();
                String str = oz6.f().c;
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
                        oz6Var.h((hz6) it2.next());
                    }
                }
                hashMap.clear();
                parcel2.writeNoException();
                return true;
            case 12:
                oz6Var.getClass();
                oz6.b();
                mz6 mz6Var6 = oz6.c().w;
                if (mz6Var6 != null && oz6.f().c.equals(mz6Var6.c)) {
                    i3 = 1;
                }
                parcel2.writeNoException();
                int i8 = tqd.a;
                parcel2.writeInt(i3);
                return true;
            case 13:
                int readInt3 = parcel.readInt();
                tqd.b(parcel);
                oz6Var.getClass();
                oz6.j(readInt3);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
