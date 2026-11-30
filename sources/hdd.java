// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class hdd extends r6d {
    public final /* synthetic */ byte b = 0;
    public final Object c;

    public hdd(h22 h22Var) {
        super("com.google.android.gms.cast.framework.ICastStateListener", (byte) 4);
        this.c = h22Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // r6d
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        CastDevice castDevice;
        CastDevice castDevice2;
        byte b = this.b;
        Object obj = this.c;
        boolean z = false;
        Object[] objArr = 0;
        switch (b) {
            case 0:
                h22 h22Var = (h22) obj;
                if (i == 1) {
                    ws7 ws7Var = new ws7(h22Var);
                    parcel2.writeNoException();
                    xnd.d(parcel2, ws7Var);
                    break;
                } else if (i == 2) {
                    int readInt = parcel.readInt();
                    xnd.b(parcel);
                    h22Var.getClass();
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
                iba ibaVar = (iba) obj;
                switch (i) {
                    case 1:
                        ws7 ws7Var2 = new ws7(ibaVar);
                        parcel2.writeNoException();
                        xnd.d(parcel2, ws7Var2);
                        break;
                    case 2:
                        Bundle bundle = (Bundle) xnd.a(parcel, Bundle.CREATOR);
                        xnd.b(parcel);
                        ((od1) ibaVar).i(bundle);
                        parcel2.writeNoException();
                        break;
                    case 3:
                        Bundle bundle2 = (Bundle) xnd.a(parcel, Bundle.CREATOR);
                        xnd.b(parcel);
                        ((od1) ibaVar).i(bundle2);
                        parcel2.writeNoException();
                        break;
                    case 4:
                        int i2 = xnd.a;
                        int i3 = parcel.readInt() != 0 ? 1 : 0;
                        xnd.b(parcel);
                        od1 od1Var = (od1) ibaVar;
                        vfd vfdVar = od1Var.e;
                        if (vfdVar != null) {
                            try {
                                kfd kfdVar = (kfd) vfdVar;
                                Parcel R = kfdVar.R();
                                R.writeInt(i3);
                                R.writeInt(0);
                                kfdVar.V(R, 6);
                            } catch (RemoteException e) {
                                od1.m.a(e, "Unable to call %s on %s.", "disconnectFromDevice", vfd.class.getSimpleName());
                            }
                            od1Var.d(0);
                        }
                        parcel2.writeNoException();
                        break;
                    case 5:
                        od1 od1Var2 = (od1) ibaVar;
                        vye.e("Must be called from the main thread.");
                        dc9 dc9Var = od1Var2.j;
                        long g = dc9Var == null ? 0L : dc9Var.g() - od1Var2.j.a();
                        parcel2.writeNoException();
                        parcel2.writeLong(g);
                        break;
                    case 6:
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        break;
                    case 7:
                        Bundle bundle3 = (Bundle) xnd.a(parcel, Bundle.CREATOR);
                        xnd.b(parcel);
                        ((od1) ibaVar).k = CastDevice.b(bundle3);
                        parcel2.writeNoException();
                        break;
                    case 8:
                        Bundle bundle4 = (Bundle) xnd.a(parcel, Bundle.CREATOR);
                        xnd.b(parcel);
                        ((od1) ibaVar).k = CastDevice.b(bundle4);
                        parcel2.writeNoException();
                        break;
                    case 9:
                        Bundle bundle5 = (Bundle) xnd.a(parcel, Bundle.CREATOR);
                        xnd.b(parcel);
                        od1 od1Var3 = (od1) ibaVar;
                        CastDevice b2 = CastDevice.b(bundle5);
                        if (b2 != null) {
                            String str = b2.d;
                            if (!b2.equals(od1Var3.k)) {
                                Object[] objArr2 = !TextUtils.isEmpty(str) && ((castDevice2 = od1Var3.k) == null || !TextUtils.equals(castDevice2.d, str));
                                od1Var3.k = b2;
                                od1.m.b("update to device (%s) with name %s", b2, true != objArr2 ? "unchanged" : "changed");
                                if (objArr2 != false && (castDevice = od1Var3.k) != null) {
                                    xnf xnfVar = od1Var3.h;
                                    if (xnfVar != null) {
                                        mf6 mf6Var = xnf.v;
                                        Log.i(mf6Var.a, mf6Var.d("update Cast device to %s", castDevice));
                                        xnfVar.o = castDevice;
                                        xnfVar.b();
                                    }
                                    Iterator it = new HashSet(od1Var3.d).iterator();
                                    while (it.hasNext()) {
                                        ((hpf) it.next()).getClass();
                                    }
                                }
                            }
                        }
                        parcel2.writeNoException();
                        break;
                }
            case 2:
                ued uedVar = (ued) obj;
                nd1 nd1Var = uedVar.d;
                if (i == 1) {
                    String readString = parcel.readString();
                    xnd.b(parcel);
                    zl5 f = new od1(uedVar.a, uedVar.b, readString, uedVar.d, uedVar.e, new xnf(uedVar.a, nd1Var, uedVar.e)).f();
                    parcel2.writeNoException();
                    xnd.d(parcel2, f);
                    break;
                } else if (i == 2) {
                    boolean z2 = nd1Var.e;
                    parcel2.writeNoException();
                    int i4 = xnd.a;
                    parcel2.writeInt(z2 ? 1 : 0);
                    break;
                } else if (i == 3) {
                    String str2 = uedVar.b;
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
                    xnd.b(parcel);
                    ((l6e) obj).publishProgress(Long.valueOf(readLong), Long.valueOf(readLong2));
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
                od1 od1Var4 = (od1) obj;
                byte b3 = 5;
                if (i == 1) {
                    String readString2 = parcel.readString();
                    String readString3 = parcel.readString();
                    xnd.b(parcel);
                    omd omdVar = od1Var4.i;
                    if (omdVar != null && omdVar.G == 2) {
                        lmb b4 = mmb.b();
                        b4.a = new vjd(omdVar, readString2, readString3, objArr == true ? 1 : 0);
                        b4.d = (char) 8407;
                        omdVar.e(1, b4.a()).addOnCompleteListener(new rde(this, b3));
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 2) {
                    String readString4 = parcel.readString();
                    h36 h36Var = (h36) xnd.a(parcel, h36.CREATOR);
                    xnd.b(parcel);
                    omd omdVar2 = od1Var4.i;
                    if (omdVar2 != null && omdVar2.G == 2) {
                        lmb b5 = mmb.b();
                        b5.a = new uq9((Object) omdVar2, (Object) readString4, (Object) h36Var, (byte) 21);
                        b5.d = (char) 8406;
                        omdVar2.e(1, b5.a()).addOnCompleteListener(new ude(this));
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 3) {
                    String readString5 = parcel.readString();
                    xnd.b(parcel);
                    omd omdVar3 = od1Var4.i;
                    if (omdVar3 != null && omdVar3.G == 2) {
                        lmb b6 = mmb.b();
                        b6.a = new qkc(omdVar3, readString5, z, (byte) 12);
                        b6.d = (char) 8409;
                        omdVar3.e(1, b6.a());
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 4) {
                    int readInt2 = parcel.readInt();
                    xnd.b(parcel);
                    od1.g(od1Var4, readInt2);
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
    public hdd(od1 od1Var) {
        super("com.google.android.gms.cast.framework.ICastConnectionController", (byte) 4);
        this.c = od1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hdd(iba ibaVar) {
        super("com.google.android.gms.cast.framework.ISessionProxy", (byte) 4);
        this.c = ibaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hdd(ued uedVar) {
        super("com.google.android.gms.cast.framework.ISessionProvider", (byte) 4);
        this.c = uedVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hdd(l6e l6eVar) {
        super("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher", (byte) 4);
        this.c = l6eVar;
    }
}
