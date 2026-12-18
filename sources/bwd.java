// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class bwd extends jpd {
    public final /* synthetic */ byte b = 1;
    public final Object c;

    public bwd(dz1 dz1Var) {
        super("com.google.android.gms.cast.framework.ICastStateListener", (byte) 4);
        this.c = dz1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jpd
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        CastDevice castDevice;
        CastDevice castDevice2;
        byte b = this.b;
        Object obj = this.c;
        byte b2 = 0;
        switch (b) {
            case 0:
                dz1 dz1Var = (dz1) obj;
                if (i == 1) {
                    l58 l58Var = new l58(dz1Var);
                    parcel2.writeNoException();
                    l6e.d(parcel2, l58Var);
                    break;
                } else if (i == 2) {
                    int readInt = parcel.readInt();
                    l6e.b(parcel);
                    dz1Var.getClass();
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
                aqa aqaVar = (aqa) obj;
                switch (i) {
                    case 1:
                        l58 l58Var2 = new l58(aqaVar);
                        parcel2.writeNoException();
                        l6e.d(parcel2, l58Var2);
                        break;
                    case 2:
                        Bundle bundle = (Bundle) l6e.a(parcel, Bundle.CREATOR);
                        l6e.b(parcel);
                        ((rf1) aqaVar).i(bundle);
                        parcel2.writeNoException();
                        break;
                    case 3:
                        Bundle bundle2 = (Bundle) l6e.a(parcel, Bundle.CREATOR);
                        l6e.b(parcel);
                        ((rf1) aqaVar).i(bundle2);
                        parcel2.writeNoException();
                        break;
                    case 4:
                        int i2 = l6e.a;
                        int i3 = parcel.readInt() != 0 ? 1 : 0;
                        l6e.b(parcel);
                        rf1 rf1Var = (rf1) aqaVar;
                        myd mydVar = rf1Var.e;
                        if (mydVar != null) {
                            try {
                                byd bydVar = (byd) mydVar;
                                Parcel R = bydVar.R();
                                R.writeInt(i3);
                                R.writeInt(0);
                                bydVar.V(R, 6);
                            } catch (RemoteException e) {
                                rf1.m.a(e, "Unable to call %s on %s.", "disconnectFromDevice", myd.class.getSimpleName());
                            }
                            rf1Var.d(0);
                        }
                        parcel2.writeNoException();
                        break;
                    case 5:
                        rf1 rf1Var2 = (rf1) aqaVar;
                        mif.e("Must be called from the main thread.");
                        tp9 tp9Var = rf1Var2.j;
                        long g = tp9Var == null ? 0L : tp9Var.g() - rf1Var2.j.a();
                        parcel2.writeNoException();
                        parcel2.writeLong(g);
                        break;
                    case 6:
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        break;
                    case 7:
                        Bundle bundle3 = (Bundle) l6e.a(parcel, Bundle.CREATOR);
                        l6e.b(parcel);
                        ((rf1) aqaVar).k = CastDevice.b(bundle3);
                        parcel2.writeNoException();
                        break;
                    case 8:
                        Bundle bundle4 = (Bundle) l6e.a(parcel, Bundle.CREATOR);
                        l6e.b(parcel);
                        ((rf1) aqaVar).k = CastDevice.b(bundle4);
                        parcel2.writeNoException();
                        break;
                    case 9:
                        Bundle bundle5 = (Bundle) l6e.a(parcel, Bundle.CREATOR);
                        l6e.b(parcel);
                        rf1 rf1Var3 = (rf1) aqaVar;
                        CastDevice b3 = CastDevice.b(bundle5);
                        if (b3 != null) {
                            String str = b3.d;
                            if (!b3.equals(rf1Var3.k)) {
                                Object[] objArr = !TextUtils.isEmpty(str) && ((castDevice2 = rf1Var3.k) == null || !TextUtils.equals(castDevice2.d, str));
                                rf1Var3.k = b3;
                                rf1.m.b("update to device (%s) with name %s", b3, true != objArr ? "unchanged" : "changed");
                                if (objArr != false && (castDevice = rf1Var3.k) != null) {
                                    k6g k6gVar = rf1Var3.h;
                                    if (k6gVar != null) {
                                        jq6 jq6Var = k6g.v;
                                        Log.i(jq6Var.a, jq6Var.d("update Cast device to %s", castDevice));
                                        k6gVar.o = castDevice;
                                        k6gVar.b();
                                    }
                                    Iterator it = new HashSet(rf1Var3.d).iterator();
                                    while (it.hasNext()) {
                                        ((u7g) it.next()).getClass();
                                    }
                                }
                            }
                        }
                        parcel2.writeNoException();
                        break;
                }
            case 2:
                lxd lxdVar = (lxd) obj;
                qf1 qf1Var = lxdVar.d;
                if (i == 1) {
                    String readString = parcel.readString();
                    l6e.b(parcel);
                    ew5 f = new rf1(lxdVar.a, lxdVar.b, readString, lxdVar.d, lxdVar.e, new k6g(lxdVar.a, qf1Var, lxdVar.e)).f();
                    parcel2.writeNoException();
                    l6e.d(parcel2, f);
                    break;
                } else if (i == 2) {
                    boolean z = qf1Var.e;
                    parcel2.writeNoException();
                    int i4 = l6e.a;
                    parcel2.writeInt(z ? 1 : 0);
                    break;
                } else if (i == 3) {
                    String str2 = lxdVar.b;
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
                    l6e.b(parcel);
                    ((zoe) obj).publishProgress(Long.valueOf(readLong), Long.valueOf(readLong2));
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
                rf1 rf1Var4 = (rf1) obj;
                if (i == 1) {
                    String readString2 = parcel.readString();
                    String readString3 = parcel.readString();
                    l6e.b(parcel);
                    c5e c5eVar = rf1Var4.i;
                    if (c5eVar != null && c5eVar.G == 2) {
                        e2c b4 = f2c.b();
                        b4.a = new k2e(c5eVar, readString2, readString3, b2);
                        b4.d = (char) 8407;
                        c5eVar.e(1, b4.a()).addOnCompleteListener(new zzb((Object) this, (byte) 21));
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 2) {
                    String readString4 = parcel.readString();
                    be6 be6Var = (be6) l6e.a(parcel, be6.CREATOR);
                    l6e.b(parcel);
                    c5e c5eVar2 = rf1Var4.i;
                    if (c5eVar2 != null && c5eVar2.G == 2) {
                        e2c b5 = f2c.b();
                        b5.a = new e29(c5eVar2, readString4, be6Var, false, (byte) 28);
                        b5.d = (char) 8406;
                        c5eVar2.e(1, b5.a()).addOnCompleteListener(new hue(this));
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 3) {
                    String readString5 = parcel.readString();
                    l6e.b(parcel);
                    c5e c5eVar3 = rf1Var4.i;
                    if (c5eVar3 != null && c5eVar3.G == 2) {
                        e2c b6 = f2c.b();
                        b6.a = new iga(c5eVar3, readString5, (byte) 22);
                        b6.d = (char) 8409;
                        c5eVar3.e(1, b6.a());
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 4) {
                    int readInt2 = parcel.readInt();
                    l6e.b(parcel);
                    rf1.g(rf1Var4, readInt2);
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
    public bwd(rf1 rf1Var) {
        super("com.google.android.gms.cast.framework.ICastConnectionController", (byte) 4);
        this.c = rf1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bwd(aqa aqaVar) {
        super("com.google.android.gms.cast.framework.ISessionProxy", (byte) 4);
        this.c = aqaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bwd(lxd lxdVar) {
        super("com.google.android.gms.cast.framework.ISessionProvider", (byte) 4);
        this.c = lxdVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bwd(zoe zoeVar) {
        super("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher", (byte) 4);
        this.c = zoeVar;
    }
}
