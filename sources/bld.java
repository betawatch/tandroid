// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class bld extends ked {
    public final /* synthetic */ byte b = 4;
    public final Object c;

    public bld(p32 p32Var) {
        super("com.google.android.gms.cast.framework.ICastStateListener", (byte) 4);
        this.c = p32Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ked
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        CastDevice castDevice;
        CastDevice castDevice2;
        byte b = this.b;
        Object obj = this.c;
        byte b2 = 0;
        switch (b) {
            case 0:
                p32 p32Var = (p32) obj;
                if (i == 1) {
                    ez7 ez7Var = new ez7(p32Var);
                    parcel2.writeNoException();
                    qvd.d(parcel2, ez7Var);
                    break;
                } else if (i == 2) {
                    int readInt = parcel.readInt();
                    qvd.b(parcel);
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
                xha xhaVar = (xha) obj;
                switch (i) {
                    case 1:
                        ez7 ez7Var2 = new ez7(xhaVar);
                        parcel2.writeNoException();
                        qvd.d(parcel2, ez7Var2);
                        break;
                    case 2:
                        Bundle bundle = (Bundle) qvd.a(parcel, Bundle.CREATOR);
                        qvd.b(parcel);
                        ((af1) xhaVar).i(bundle);
                        parcel2.writeNoException();
                        break;
                    case 3:
                        Bundle bundle2 = (Bundle) qvd.a(parcel, Bundle.CREATOR);
                        qvd.b(parcel);
                        ((af1) xhaVar).i(bundle2);
                        parcel2.writeNoException();
                        break;
                    case 4:
                        int i2 = qvd.a;
                        int i3 = parcel.readInt() != 0 ? 1 : 0;
                        qvd.b(parcel);
                        af1 af1Var = (af1) xhaVar;
                        pnd pndVar = af1Var.e;
                        if (pndVar != null) {
                            try {
                                end endVar = (end) pndVar;
                                Parcel R = endVar.R();
                                R.writeInt(i3);
                                R.writeInt(0);
                                endVar.V(R, 6);
                            } catch (RemoteException e) {
                                af1.m.a(e, "Unable to call %s on %s.", "disconnectFromDevice", pnd.class.getSimpleName());
                            }
                            af1Var.d(0);
                        }
                        parcel2.writeNoException();
                        break;
                    case 5:
                        af1 af1Var2 = (af1) xhaVar;
                        z6f.e("Must be called from the main thread.");
                        ri9 ri9Var = af1Var2.j;
                        long g = ri9Var == null ? 0L : ri9Var.g() - af1Var2.j.a();
                        parcel2.writeNoException();
                        parcel2.writeLong(g);
                        break;
                    case 6:
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        break;
                    case 7:
                        Bundle bundle3 = (Bundle) qvd.a(parcel, Bundle.CREATOR);
                        qvd.b(parcel);
                        ((af1) xhaVar).k = CastDevice.b(bundle3);
                        parcel2.writeNoException();
                        break;
                    case 8:
                        Bundle bundle4 = (Bundle) qvd.a(parcel, Bundle.CREATOR);
                        qvd.b(parcel);
                        ((af1) xhaVar).k = CastDevice.b(bundle4);
                        parcel2.writeNoException();
                        break;
                    case 9:
                        Bundle bundle5 = (Bundle) qvd.a(parcel, Bundle.CREATOR);
                        qvd.b(parcel);
                        af1 af1Var3 = (af1) xhaVar;
                        CastDevice b3 = CastDevice.b(bundle5);
                        if (b3 != null) {
                            String str = b3.d;
                            if (!b3.equals(af1Var3.k)) {
                                Object[] objArr = !TextUtils.isEmpty(str) && ((castDevice2 = af1Var3.k) == null || !TextUtils.equals(castDevice2.d, str));
                                af1Var3.k = b3;
                                af1.m.b("update to device (%s) with name %s", b3, true != objArr ? "unchanged" : "changed");
                                if (objArr != false && (castDevice = af1Var3.k) != null) {
                                    qvf qvfVar = af1Var3.h;
                                    if (qvfVar != null) {
                                        zk6 zk6Var = qvf.v;
                                        Log.i(zk6Var.a, zk6Var.d("update Cast device to %s", castDevice));
                                        qvfVar.o = castDevice;
                                        qvfVar.b();
                                    }
                                    Iterator it = new HashSet(af1Var3.d).iterator();
                                    while (it.hasNext()) {
                                        ((axf) it.next()).getClass();
                                    }
                                }
                            }
                        }
                        parcel2.writeNoException();
                        break;
                }
            case 2:
                omd omdVar = (omd) obj;
                ze1 ze1Var = omdVar.d;
                if (i == 1) {
                    String readString = parcel.readString();
                    qvd.b(parcel);
                    hr5 f = new af1(omdVar.a, omdVar.b, readString, omdVar.d, omdVar.e, new qvf(omdVar.a, ze1Var, omdVar.e)).f();
                    parcel2.writeNoException();
                    qvd.d(parcel2, f);
                    break;
                } else if (i == 2) {
                    boolean z = ze1Var.e;
                    parcel2.writeNoException();
                    int i4 = qvd.a;
                    parcel2.writeInt(z ? 1 : 0);
                    break;
                } else if (i == 3) {
                    String str2 = omdVar.b;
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
                    qvd.b(parcel);
                    ((fee) obj).publishProgress(Long.valueOf(readLong), Long.valueOf(readLong2));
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
                    qvd.b(parcel);
                    iud iudVar = af1Var4.i;
                    if (iudVar != null && iudVar.G == 2) {
                        qtb b4 = rtb.b();
                        b4.a = new prd(iudVar, readString2, readString3, b2);
                        b4.d = (char) 8407;
                        iudVar.e(1, b4.a()).addOnCompleteListener(new rid((Object) this, (byte) 12));
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 2) {
                    String readString4 = parcel.readString();
                    s86 s86Var = (s86) qvd.a(parcel, s86.CREATOR);
                    qvd.b(parcel);
                    iud iudVar2 = af1Var4.i;
                    if (iudVar2 != null && iudVar2.G == 2) {
                        qtb b5 = rtb.b();
                        b5.a = new ym9((Object) iudVar2, readString4, (Object) s86Var, (byte) 24);
                        b5.d = (char) 8406;
                        iudVar2.e(1, b5.a()).addOnCompleteListener(new c1e(this));
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 3) {
                    String readString5 = parcel.readString();
                    qvd.b(parcel);
                    iud iudVar3 = af1Var4.i;
                    if (iudVar3 != null && iudVar3.G == 2) {
                        qtb b6 = rtb.b();
                        b6.a = new bza(iudVar3, readString5, (byte) 18);
                        b6.d = (char) 8409;
                        iudVar3.e(1, b6.a());
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 4) {
                    int readInt2 = parcel.readInt();
                    qvd.b(parcel);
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
    public bld(af1 af1Var) {
        super("com.google.android.gms.cast.framework.ICastConnectionController", (byte) 4);
        this.c = af1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bld(xha xhaVar) {
        super("com.google.android.gms.cast.framework.ISessionProxy", (byte) 4);
        this.c = xhaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bld(omd omdVar) {
        super("com.google.android.gms.cast.framework.ISessionProvider", (byte) 4);
        this.c = omdVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bld(fee feeVar) {
        super("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher", (byte) 4);
        this.c = feeVar;
    }
}
