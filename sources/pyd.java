// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class pyd extends xrd {
    public final /* synthetic */ byte b = 0;
    public final Object c;

    public pyd(b02 b02Var) {
        super("com.google.android.gms.cast.framework.ICastStateListener", (byte) 4);
        this.c = b02Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xrd
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        CastDevice castDevice;
        CastDevice castDevice2;
        byte b = this.b;
        Object obj = this.c;
        byte b2 = 0;
        switch (b) {
            case 0:
                b02 b02Var = (b02) obj;
                if (i == 1) {
                    a78 a78Var = new a78(b02Var);
                    parcel2.writeNoException();
                    a9e.d(parcel2, a78Var);
                    break;
                } else if (i == 2) {
                    int readInt = parcel.readInt();
                    a9e.b(parcel);
                    b02Var.getClass();
                    Log.d("CAST_STATE", "onCastStateChanged " + readInt);
                    parcel2.writeNoException();
                    break;
                } else if (i == 3) {
                    parcel2.writeNoException();
                    parcel2.writeInt(12451000);
                    break;
                } else {
                    break;
                }
            case 1:
                rra rraVar = (rra) obj;
                switch (i) {
                    case 1:
                        a78 a78Var2 = new a78(rraVar);
                        parcel2.writeNoException();
                        a9e.d(parcel2, a78Var2);
                        break;
                    case 2:
                        Bundle bundle = (Bundle) a9e.a(parcel, Bundle.CREATOR);
                        a9e.b(parcel);
                        ((rg1) rraVar).i(bundle);
                        parcel2.writeNoException();
                        break;
                    case 3:
                        Bundle bundle2 = (Bundle) a9e.a(parcel, Bundle.CREATOR);
                        a9e.b(parcel);
                        ((rg1) rraVar).i(bundle2);
                        parcel2.writeNoException();
                        break;
                    case 4:
                        int i2 = a9e.a;
                        int i3 = parcel.readInt() != 0 ? 1 : 0;
                        a9e.b(parcel);
                        rg1 rg1Var = (rg1) rraVar;
                        a1e a1eVar = rg1Var.e;
                        if (a1eVar != null) {
                            try {
                                p0e p0eVar = (p0e) a1eVar;
                                Parcel R = p0eVar.R();
                                R.writeInt(i3);
                                R.writeInt(0);
                                p0eVar.V(R, 6);
                            } catch (RemoteException e) {
                                rg1.m.a(e, "Unable to call %s on %s.", "disconnectFromDevice", a1e.class.getSimpleName());
                            }
                            rg1Var.d(0);
                        }
                        parcel2.writeNoException();
                        break;
                    case 5:
                        rg1 rg1Var2 = (rg1) rraVar;
                        zkf.e("Must be called from the main thread.");
                        lr9 lr9Var = rg1Var2.j;
                        long g = lr9Var == null ? 0L : lr9Var.g() - rg1Var2.j.a();
                        parcel2.writeNoException();
                        parcel2.writeLong(g);
                        break;
                    case 6:
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        break;
                    case 7:
                        Bundle bundle3 = (Bundle) a9e.a(parcel, Bundle.CREATOR);
                        a9e.b(parcel);
                        ((rg1) rraVar).k = CastDevice.b(bundle3);
                        parcel2.writeNoException();
                        break;
                    case 8:
                        Bundle bundle4 = (Bundle) a9e.a(parcel, Bundle.CREATOR);
                        a9e.b(parcel);
                        ((rg1) rraVar).k = CastDevice.b(bundle4);
                        parcel2.writeNoException();
                        break;
                    case 9:
                        Bundle bundle5 = (Bundle) a9e.a(parcel, Bundle.CREATOR);
                        a9e.b(parcel);
                        rg1 rg1Var3 = (rg1) rraVar;
                        CastDevice b3 = CastDevice.b(bundle5);
                        if (b3 != null) {
                            String str = b3.d;
                            if (!b3.equals(rg1Var3.k)) {
                                Object[] objArr = !TextUtils.isEmpty(str) && ((castDevice2 = rg1Var3.k) == null || !TextUtils.equals(castDevice2.d, str));
                                rg1Var3.k = b3;
                                rg1.m.b("update to device (%s) with name %s", b3, true != objArr ? "unchanged" : "changed");
                                if (objArr != false && (castDevice = rg1Var3.k) != null) {
                                    w8g w8gVar = rg1Var3.h;
                                    if (w8gVar != null) {
                                        sr6 sr6Var = w8g.v;
                                        Log.i(sr6Var.a, sr6Var.d("update Cast device to %s", castDevice));
                                        w8gVar.o = castDevice;
                                        w8gVar.b();
                                    }
                                    Iterator it = new HashSet(rg1Var3.d).iterator();
                                    while (it.hasNext()) {
                                        ((gag) it.next()).getClass();
                                    }
                                }
                            }
                        }
                        parcel2.writeNoException();
                        break;
                }
            case 2:
                zzd zzdVar = (zzd) obj;
                qg1 qg1Var = zzdVar.d;
                if (i == 1) {
                    String readString = parcel.readString();
                    a9e.b(parcel);
                    lx5 f = new rg1(zzdVar.a, zzdVar.b, readString, zzdVar.d, zzdVar.e, new w8g(zzdVar.a, qg1Var, zzdVar.e)).f();
                    parcel2.writeNoException();
                    a9e.d(parcel2, f);
                    break;
                } else if (i == 2) {
                    boolean z = qg1Var.e;
                    parcel2.writeNoException();
                    int i4 = a9e.a;
                    parcel2.writeInt(z ? 1 : 0);
                    break;
                } else if (i == 3) {
                    String str2 = zzdVar.b;
                    parcel2.writeNoException();
                    parcel2.writeString(str2);
                    break;
                } else if (i == 4) {
                    parcel2.writeNoException();
                    parcel2.writeInt(12451000);
                    break;
                } else {
                    break;
                }
            case 3:
                if (i == 1) {
                    long readLong = parcel.readLong();
                    long readLong2 = parcel.readLong();
                    a9e.b(parcel);
                    ((ore) obj).publishProgress(Long.valueOf(readLong), Long.valueOf(readLong2));
                    parcel2.writeNoException();
                    break;
                } else if (i == 2) {
                    parcel2.writeNoException();
                    parcel2.writeInt(12451000);
                    break;
                } else {
                    break;
                }
            default:
                rg1 rg1Var4 = (rg1) obj;
                if (i == 1) {
                    String readString2 = parcel.readString();
                    String readString3 = parcel.readString();
                    a9e.b(parcel);
                    r7e r7eVar = rg1Var4.i;
                    if (r7eVar != null && r7eVar.G == 2) {
                        f4c b4 = g4c.b();
                        b4.a = new y4e(r7eVar, readString2, readString3, b2);
                        b4.d = (char) 8407;
                        r7eVar.e(1, b4.a()).addOnCompleteListener(new jxd((Object) this, (byte) 11));
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 2) {
                    String readString4 = parcel.readString();
                    kf6 kf6Var = (kf6) a9e.a(parcel, kf6.CREATOR);
                    a9e.b(parcel);
                    r7e r7eVar2 = rg1Var4.i;
                    if (r7eVar2 != null && r7eVar2.G == 2) {
                        f4c b5 = g4c.b();
                        b5.a = new xh8(r7eVar2, readString4, kf6Var, false, (byte) 28);
                        b5.d = (char) 8406;
                        r7eVar2.e(1, b5.a()).addOnCompleteListener(new tld((Object) this, (byte) 13));
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 3) {
                    String readString5 = parcel.readString();
                    a9e.b(parcel);
                    r7e r7eVar3 = rg1Var4.i;
                    if (r7eVar3 != null && r7eVar3.G == 2) {
                        f4c b6 = g4c.b();
                        b6.a = new s8b(r7eVar3, readString5, (byte) 19);
                        b6.d = (char) 8409;
                        r7eVar3.e(1, b6.a());
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 4) {
                    int readInt2 = parcel.readInt();
                    a9e.b(parcel);
                    rg1.g(rg1Var4, readInt2);
                    parcel2.writeNoException();
                    break;
                } else if (i == 5) {
                    parcel2.writeNoException();
                    parcel2.writeInt(12451000);
                    break;
                } else {
                    break;
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pyd(rg1 rg1Var) {
        super("com.google.android.gms.cast.framework.ICastConnectionController", (byte) 4);
        this.c = rg1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pyd(rra rraVar) {
        super("com.google.android.gms.cast.framework.ISessionProxy", (byte) 4);
        this.c = rraVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pyd(zzd zzdVar) {
        super("com.google.android.gms.cast.framework.ISessionProvider", (byte) 4);
        this.c = zzdVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pyd(ore oreVar) {
        super("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher", (byte) 4);
        this.c = oreVar;
    }
}
