// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class mld extends ved {
    public final /* synthetic */ byte b = 4;
    public final Object c;

    public mld(p32 p32Var) {
        super("com.google.android.gms.cast.framework.ICastStateListener", (byte) 4);
        this.c = p32Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ved
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        CastDevice castDevice;
        CastDevice castDevice2;
        byte b = this.b;
        Object obj = this.c;
        boolean z = false;
        Object[] objArr = 0;
        switch (b) {
            case 0:
                p32 p32Var = (p32) obj;
                if (i == 1) {
                    iz7 iz7Var = new iz7(p32Var);
                    parcel2.writeNoException();
                    cwd.d(parcel2, iz7Var);
                    break;
                } else if (i == 2) {
                    int readInt = parcel.readInt();
                    cwd.b(parcel);
                    p32Var.getClass();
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
                bia biaVar = (bia) obj;
                switch (i) {
                    case 1:
                        iz7 iz7Var2 = new iz7(biaVar);
                        parcel2.writeNoException();
                        cwd.d(parcel2, iz7Var2);
                        break;
                    case 2:
                        Bundle bundle = (Bundle) cwd.a(parcel, Bundle.CREATOR);
                        cwd.b(parcel);
                        ((af1) biaVar).i(bundle);
                        parcel2.writeNoException();
                        break;
                    case 3:
                        Bundle bundle2 = (Bundle) cwd.a(parcel, Bundle.CREATOR);
                        cwd.b(parcel);
                        ((af1) biaVar).i(bundle2);
                        parcel2.writeNoException();
                        break;
                    case 4:
                        int i2 = cwd.a;
                        int i3 = parcel.readInt() != 0 ? 1 : 0;
                        cwd.b(parcel);
                        af1 af1Var = (af1) biaVar;
                        aod aodVar = af1Var.e;
                        if (aodVar != null) {
                            try {
                                pnd pndVar = (pnd) aodVar;
                                Parcel R = pndVar.R();
                                R.writeInt(i3);
                                R.writeInt(0);
                                pndVar.V(R, 6);
                            } catch (RemoteException e) {
                                af1.m.a(e, "Unable to call %s on %s.", "disconnectFromDevice", aod.class.getSimpleName());
                            }
                            af1Var.d(0);
                        }
                        parcel2.writeNoException();
                        break;
                    case 5:
                        af1 af1Var2 = (af1) biaVar;
                        l7f.e("Must be called from the main thread.");
                        vi9 vi9Var = af1Var2.j;
                        long g = vi9Var == null ? 0L : vi9Var.g() - af1Var2.j.a();
                        parcel2.writeNoException();
                        parcel2.writeLong(g);
                        break;
                    case 6:
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        break;
                    case 7:
                        Bundle bundle3 = (Bundle) cwd.a(parcel, Bundle.CREATOR);
                        cwd.b(parcel);
                        ((af1) biaVar).k = CastDevice.b(bundle3);
                        parcel2.writeNoException();
                        break;
                    case 8:
                        Bundle bundle4 = (Bundle) cwd.a(parcel, Bundle.CREATOR);
                        cwd.b(parcel);
                        ((af1) biaVar).k = CastDevice.b(bundle4);
                        parcel2.writeNoException();
                        break;
                    case 9:
                        Bundle bundle5 = (Bundle) cwd.a(parcel, Bundle.CREATOR);
                        cwd.b(parcel);
                        af1 af1Var3 = (af1) biaVar;
                        CastDevice b2 = CastDevice.b(bundle5);
                        if (b2 != null) {
                            String str = b2.d;
                            if (!b2.equals(af1Var3.k)) {
                                Object[] objArr2 = !TextUtils.isEmpty(str) && ((castDevice2 = af1Var3.k) == null || !TextUtils.equals(castDevice2.d, str));
                                af1Var3.k = b2;
                                af1.m.b("update to device (%s) with name %s", b2, true != objArr2 ? "unchanged" : "changed");
                                if (objArr2 != false && (castDevice = af1Var3.k) != null) {
                                    cwf cwfVar = af1Var3.h;
                                    if (cwfVar != null) {
                                        cl6 cl6Var = cwf.v;
                                        Log.i(cl6Var.a, cl6Var.d("update Cast device to %s", castDevice));
                                        cwfVar.o = castDevice;
                                        cwfVar.b();
                                    }
                                    Iterator it = new HashSet(af1Var3.d).iterator();
                                    while (it.hasNext()) {
                                        ((mxf) it.next()).getClass();
                                    }
                                }
                            }
                        }
                        parcel2.writeNoException();
                        break;
                }
            case 2:
                zmd zmdVar = (zmd) obj;
                ze1 ze1Var = zmdVar.d;
                if (i == 1) {
                    String readString = parcel.readString();
                    cwd.b(parcel);
                    kr5 f = new af1(zmdVar.a, zmdVar.b, readString, zmdVar.d, zmdVar.e, new cwf(zmdVar.a, ze1Var, zmdVar.e)).f();
                    parcel2.writeNoException();
                    cwd.d(parcel2, f);
                    break;
                } else if (i == 2) {
                    boolean z2 = ze1Var.e;
                    parcel2.writeNoException();
                    int i4 = cwd.a;
                    parcel2.writeInt(z2 ? 1 : 0);
                    break;
                } else if (i == 3) {
                    String str2 = zmdVar.b;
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
                    cwd.b(parcel);
                    ((ree) obj).publishProgress(Long.valueOf(readLong), Long.valueOf(readLong2));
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
                af1 af1Var4 = (af1) obj;
                if (i == 1) {
                    String readString2 = parcel.readString();
                    String readString3 = parcel.readString();
                    cwd.b(parcel);
                    uud uudVar = af1Var4.i;
                    if (uudVar != null && uudVar.G == 2) {
                        aub b3 = bub.b();
                        b3.a = new bsd(uudVar, readString2, readString3, objArr == true ? 1 : 0);
                        b3.d = (char) 8407;
                        uudVar.e(1, b3.a()).addOnCompleteListener(new cjd((Object) this, (byte) 12));
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 2) {
                    String readString4 = parcel.readString();
                    v86 v86Var = (v86) cwd.a(parcel, v86.CREATOR);
                    cwd.b(parcel);
                    uud uudVar2 = af1Var4.i;
                    if (uudVar2 != null && uudVar2.G == 2) {
                        aub b4 = bub.b();
                        b4.a = new cn9((Object) uudVar2, readString4, (Object) v86Var, (byte) 24);
                        b4.d = (char) 8406;
                        uudVar2.e(1, b4.a()).addOnCompleteListener(new o1e(this));
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 3) {
                    String readString5 = parcel.readString();
                    cwd.b(parcel);
                    uud uudVar3 = af1Var4.i;
                    if (uudVar3 != null && uudVar3.G == 2) {
                        aub b5 = bub.b();
                        b5.a = new sgc(uudVar3, readString5, z, (byte) 14);
                        b5.d = (char) 8409;
                        uudVar3.e(1, b5.a());
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 4) {
                    int readInt2 = parcel.readInt();
                    cwd.b(parcel);
                    af1.g(af1Var4, readInt2);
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
    public mld(af1 af1Var) {
        super("com.google.android.gms.cast.framework.ICastConnectionController", (byte) 4);
        this.c = af1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mld(bia biaVar) {
        super("com.google.android.gms.cast.framework.ISessionProxy", (byte) 4);
        this.c = biaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mld(zmd zmdVar) {
        super("com.google.android.gms.cast.framework.ISessionProvider", (byte) 4);
        this.c = zmdVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mld(ree reeVar) {
        super("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher", (byte) 4);
        this.c = reeVar;
    }
}
