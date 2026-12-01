// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class dgd extends n9d {
    public final /* synthetic */ byte b = 4;
    public final Object c;

    public dgd(x22 x22Var) {
        super("com.google.android.gms.cast.framework.ICastStateListener", (byte) 4);
        this.c = x22Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // n9d
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        CastDevice castDevice;
        CastDevice castDevice2;
        byte b = this.b;
        Object obj = this.c;
        boolean z = false;
        Object[] objArr = 0;
        switch (b) {
            case 0:
                x22 x22Var = (x22) obj;
                if (i == 1) {
                    jv7 jv7Var = new jv7(x22Var);
                    parcel2.writeNoException();
                    tqd.d(parcel2, jv7Var);
                    break;
                } else if (i == 2) {
                    int readInt = parcel.readInt();
                    tqd.b(parcel);
                    x22Var.getClass();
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
                tda tdaVar = (tda) obj;
                switch (i) {
                    case 1:
                        jv7 jv7Var2 = new jv7(tdaVar);
                        parcel2.writeNoException();
                        tqd.d(parcel2, jv7Var2);
                        break;
                    case 2:
                        Bundle bundle = (Bundle) tqd.a(parcel, Bundle.CREATOR);
                        tqd.b(parcel);
                        ((ae1) tdaVar).i(bundle);
                        parcel2.writeNoException();
                        break;
                    case 3:
                        Bundle bundle2 = (Bundle) tqd.a(parcel, Bundle.CREATOR);
                        tqd.b(parcel);
                        ((ae1) tdaVar).i(bundle2);
                        parcel2.writeNoException();
                        break;
                    case 4:
                        int i2 = tqd.a;
                        int i3 = parcel.readInt() != 0 ? 1 : 0;
                        tqd.b(parcel);
                        ae1 ae1Var = (ae1) tdaVar;
                        rid ridVar = ae1Var.e;
                        if (ridVar != null) {
                            try {
                                gid gidVar = (gid) ridVar;
                                Parcel R = gidVar.R();
                                R.writeInt(i3);
                                R.writeInt(0);
                                gidVar.V(R, 6);
                            } catch (RemoteException e) {
                                ae1.m.a(e, "Unable to call %s on %s.", "disconnectFromDevice", rid.class.getSimpleName());
                            }
                            ae1Var.d(0);
                        }
                        parcel2.writeNoException();
                        break;
                    case 5:
                        ae1 ae1Var2 = (ae1) tdaVar;
                        x1f.e("Must be called from the main thread.");
                        pe9 pe9Var = ae1Var2.j;
                        long g = pe9Var == null ? 0L : pe9Var.g() - ae1Var2.j.a();
                        parcel2.writeNoException();
                        parcel2.writeLong(g);
                        break;
                    case 6:
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        break;
                    case 7:
                        Bundle bundle3 = (Bundle) tqd.a(parcel, Bundle.CREATOR);
                        tqd.b(parcel);
                        ((ae1) tdaVar).k = CastDevice.b(bundle3);
                        parcel2.writeNoException();
                        break;
                    case 8:
                        Bundle bundle4 = (Bundle) tqd.a(parcel, Bundle.CREATOR);
                        tqd.b(parcel);
                        ((ae1) tdaVar).k = CastDevice.b(bundle4);
                        parcel2.writeNoException();
                        break;
                    case 9:
                        Bundle bundle5 = (Bundle) tqd.a(parcel, Bundle.CREATOR);
                        tqd.b(parcel);
                        ae1 ae1Var3 = (ae1) tdaVar;
                        CastDevice b2 = CastDevice.b(bundle5);
                        if (b2 != null) {
                            String str = b2.d;
                            if (!b2.equals(ae1Var3.k)) {
                                Object[] objArr2 = !TextUtils.isEmpty(str) && ((castDevice2 = ae1Var3.k) == null || !TextUtils.equals(castDevice2.d, str));
                                ae1Var3.k = b2;
                                ae1.m.b("update to device (%s) with name %s", b2, true != objArr2 ? "unchanged" : "changed");
                                if (objArr2 != false && (castDevice = ae1Var3.k) != null) {
                                    sqf sqfVar = ae1Var3.h;
                                    if (sqfVar != null) {
                                        oh6 oh6Var = sqf.v;
                                        Log.i(oh6Var.a, oh6Var.d("update Cast device to %s", castDevice));
                                        sqfVar.o = castDevice;
                                        sqfVar.b();
                                    }
                                    Iterator it = new HashSet(ae1Var3.d).iterator();
                                    while (it.hasNext()) {
                                        ((csf) it.next()).getClass();
                                    }
                                }
                            }
                        }
                        parcel2.writeNoException();
                        break;
                }
            case 2:
                qhd qhdVar = (qhd) obj;
                zd1 zd1Var = qhdVar.d;
                if (i == 1) {
                    String readString = parcel.readString();
                    tqd.b(parcel);
                    ao5 f = new ae1(qhdVar.a, qhdVar.b, readString, qhdVar.d, qhdVar.e, new sqf(qhdVar.a, zd1Var, qhdVar.e)).f();
                    parcel2.writeNoException();
                    tqd.d(parcel2, f);
                    break;
                } else if (i == 2) {
                    boolean z2 = zd1Var.e;
                    parcel2.writeNoException();
                    int i4 = tqd.a;
                    parcel2.writeInt(z2 ? 1 : 0);
                    break;
                } else if (i == 3) {
                    String str2 = qhdVar.b;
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
                    tqd.b(parcel);
                    ((i9e) obj).publishProgress(Long.valueOf(readLong), Long.valueOf(readLong2));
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
                ae1 ae1Var4 = (ae1) obj;
                if (i == 1) {
                    String readString2 = parcel.readString();
                    String readString3 = parcel.readString();
                    tqd.b(parcel);
                    lpd lpdVar = ae1Var4.i;
                    if (lpdVar != null && lpdVar.G == 2) {
                        apb b3 = bpb.b();
                        b3.a = new rmd(lpdVar, readString2, readString3, objArr == true ? 1 : 0);
                        b3.d = (char) 8407;
                        lpdVar.e(1, b3.a()).addOnCompleteListener(new osd((Object) this, (byte) 8));
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 2) {
                    String readString4 = parcel.readString();
                    h56 h56Var = (h56) tqd.a(parcel, h56.CREATOR);
                    tqd.b(parcel);
                    lpd lpdVar2 = ae1Var4.i;
                    if (lpdVar2 != null && lpdVar2.G == 2) {
                        apb b4 = bpb.b();
                        b4.a = new is9((Object) lpdVar2, (Object) readString4, (Object) h56Var, (byte) 22);
                        b4.d = (char) 8406;
                        lpdVar2.e(1, b4.a()).addOnCompleteListener(new v3e(this));
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 3) {
                    String readString5 = parcel.readString();
                    tqd.b(parcel);
                    lpd lpdVar3 = ae1Var4.i;
                    if (lpdVar3 != null && lpdVar3.G == 2) {
                        apb b5 = bpb.b();
                        b5.a = new qob(lpdVar3, readString5, z, (byte) 14);
                        b5.d = (char) 8409;
                        lpdVar3.e(1, b5.a());
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 4) {
                    int readInt2 = parcel.readInt();
                    tqd.b(parcel);
                    ae1.g(ae1Var4, readInt2);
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
    public dgd(ae1 ae1Var) {
        super("com.google.android.gms.cast.framework.ICastConnectionController", (byte) 4);
        this.c = ae1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dgd(tda tdaVar) {
        super("com.google.android.gms.cast.framework.ISessionProxy", (byte) 4);
        this.c = tdaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dgd(qhd qhdVar) {
        super("com.google.android.gms.cast.framework.ISessionProvider", (byte) 4);
        this.c = qhdVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dgd(i9e i9eVar) {
        super("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher", (byte) 4);
        this.c = i9eVar;
    }
}
