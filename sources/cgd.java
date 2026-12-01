// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class cgd extends m9d {
    public final /* synthetic */ byte b = 4;
    public final Object c;

    public cgd(x22 x22Var) {
        super("com.google.android.gms.cast.framework.ICastStateListener", (byte) 4);
        this.c = x22Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // m9d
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
                    iv7 iv7Var = new iv7(x22Var);
                    parcel2.writeNoException();
                    sqd.d(parcel2, iv7Var);
                    break;
                } else if (i == 2) {
                    int readInt = parcel.readInt();
                    sqd.b(parcel);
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
                sda sdaVar = (sda) obj;
                switch (i) {
                    case 1:
                        iv7 iv7Var2 = new iv7(sdaVar);
                        parcel2.writeNoException();
                        sqd.d(parcel2, iv7Var2);
                        break;
                    case 2:
                        Bundle bundle = (Bundle) sqd.a(parcel, Bundle.CREATOR);
                        sqd.b(parcel);
                        ((ae1) sdaVar).i(bundle);
                        parcel2.writeNoException();
                        break;
                    case 3:
                        Bundle bundle2 = (Bundle) sqd.a(parcel, Bundle.CREATOR);
                        sqd.b(parcel);
                        ((ae1) sdaVar).i(bundle2);
                        parcel2.writeNoException();
                        break;
                    case 4:
                        int i2 = sqd.a;
                        int i3 = parcel.readInt() != 0 ? 1 : 0;
                        sqd.b(parcel);
                        ae1 ae1Var = (ae1) sdaVar;
                        qid qidVar = ae1Var.e;
                        if (qidVar != null) {
                            try {
                                fid fidVar = (fid) qidVar;
                                Parcel R = fidVar.R();
                                R.writeInt(i3);
                                R.writeInt(0);
                                fidVar.V(R, 6);
                            } catch (RemoteException e) {
                                ae1.m.a(e, "Unable to call %s on %s.", "disconnectFromDevice", qid.class.getSimpleName());
                            }
                            ae1Var.d(0);
                        }
                        parcel2.writeNoException();
                        break;
                    case 5:
                        ae1 ae1Var2 = (ae1) sdaVar;
                        w1f.e("Must be called from the main thread.");
                        oe9 oe9Var = ae1Var2.j;
                        long g = oe9Var == null ? 0L : oe9Var.g() - ae1Var2.j.a();
                        parcel2.writeNoException();
                        parcel2.writeLong(g);
                        break;
                    case 6:
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        break;
                    case 7:
                        Bundle bundle3 = (Bundle) sqd.a(parcel, Bundle.CREATOR);
                        sqd.b(parcel);
                        ((ae1) sdaVar).k = CastDevice.b(bundle3);
                        parcel2.writeNoException();
                        break;
                    case 8:
                        Bundle bundle4 = (Bundle) sqd.a(parcel, Bundle.CREATOR);
                        sqd.b(parcel);
                        ((ae1) sdaVar).k = CastDevice.b(bundle4);
                        parcel2.writeNoException();
                        break;
                    case 9:
                        Bundle bundle5 = (Bundle) sqd.a(parcel, Bundle.CREATOR);
                        sqd.b(parcel);
                        ae1 ae1Var3 = (ae1) sdaVar;
                        CastDevice b2 = CastDevice.b(bundle5);
                        if (b2 != null) {
                            String str = b2.d;
                            if (!b2.equals(ae1Var3.k)) {
                                Object[] objArr2 = !TextUtils.isEmpty(str) && ((castDevice2 = ae1Var3.k) == null || !TextUtils.equals(castDevice2.d, str));
                                ae1Var3.k = b2;
                                ae1.m.b("update to device (%s) with name %s", b2, true != objArr2 ? "unchanged" : "changed");
                                if (objArr2 != false && (castDevice = ae1Var3.k) != null) {
                                    rqf rqfVar = ae1Var3.h;
                                    if (rqfVar != null) {
                                        ph6 ph6Var = rqf.v;
                                        Log.i(ph6Var.a, ph6Var.d("update Cast device to %s", castDevice));
                                        rqfVar.o = castDevice;
                                        rqfVar.b();
                                    }
                                    Iterator it = new HashSet(ae1Var3.d).iterator();
                                    while (it.hasNext()) {
                                        ((bsf) it.next()).getClass();
                                    }
                                }
                            }
                        }
                        parcel2.writeNoException();
                        break;
                }
            case 2:
                phd phdVar = (phd) obj;
                zd1 zd1Var = phdVar.d;
                if (i == 1) {
                    String readString = parcel.readString();
                    sqd.b(parcel);
                    bo5 f = new ae1(phdVar.a, phdVar.b, readString, phdVar.d, phdVar.e, new rqf(phdVar.a, zd1Var, phdVar.e)).f();
                    parcel2.writeNoException();
                    sqd.d(parcel2, f);
                    break;
                } else if (i == 2) {
                    boolean z2 = zd1Var.e;
                    parcel2.writeNoException();
                    int i4 = sqd.a;
                    parcel2.writeInt(z2 ? 1 : 0);
                    break;
                } else if (i == 3) {
                    String str2 = phdVar.b;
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
                    sqd.b(parcel);
                    ((h9e) obj).publishProgress(Long.valueOf(readLong), Long.valueOf(readLong2));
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
                    sqd.b(parcel);
                    kpd kpdVar = ae1Var4.i;
                    if (kpdVar != null && kpdVar.G == 2) {
                        zob b3 = apb.b();
                        b3.a = new qmd(kpdVar, readString2, readString3, objArr == true ? 1 : 0);
                        b3.d = (char) 8407;
                        kpdVar.e(1, b3.a()).addOnCompleteListener(new nsd((Object) this, (byte) 8));
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 2) {
                    String readString4 = parcel.readString();
                    i56 i56Var = (i56) sqd.a(parcel, i56.CREATOR);
                    sqd.b(parcel);
                    kpd kpdVar2 = ae1Var4.i;
                    if (kpdVar2 != null && kpdVar2.G == 2) {
                        zob b4 = apb.b();
                        b4.a = new gs9((Object) kpdVar2, (Object) readString4, (Object) i56Var, (byte) 22);
                        b4.d = (char) 8406;
                        kpdVar2.e(1, b4.a()).addOnCompleteListener(new u3e(this));
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 3) {
                    String readString5 = parcel.readString();
                    sqd.b(parcel);
                    kpd kpdVar3 = ae1Var4.i;
                    if (kpdVar3 != null && kpdVar3.G == 2) {
                        zob b5 = apb.b();
                        b5.a = new pob(kpdVar3, readString5, z, (byte) 14);
                        b5.d = (char) 8409;
                        kpdVar3.e(1, b5.a());
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 4) {
                    int readInt2 = parcel.readInt();
                    sqd.b(parcel);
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
    public cgd(ae1 ae1Var) {
        super("com.google.android.gms.cast.framework.ICastConnectionController", (byte) 4);
        this.c = ae1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cgd(sda sdaVar) {
        super("com.google.android.gms.cast.framework.ISessionProxy", (byte) 4);
        this.c = sdaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cgd(phd phdVar) {
        super("com.google.android.gms.cast.framework.ISessionProvider", (byte) 4);
        this.c = phdVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cgd(h9e h9eVar) {
        super("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher", (byte) 4);
        this.c = h9eVar;
    }
}
