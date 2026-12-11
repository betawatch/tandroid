// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class hjd extends scd {
    public final /* synthetic */ byte b = 3;
    public final Object c;

    public hjd(p32 p32Var) {
        super("com.google.android.gms.cast.framework.ICastStateListener", (byte) 4);
        this.c = p32Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // scd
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
                    hy7 hy7Var = new hy7(p32Var);
                    parcel2.writeNoException();
                    ztd.d(parcel2, hy7Var);
                    break;
                } else if (i == 2) {
                    int readInt = parcel.readInt();
                    ztd.b(parcel);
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
                nga ngaVar = (nga) obj;
                switch (i) {
                    case 1:
                        hy7 hy7Var2 = new hy7(ngaVar);
                        parcel2.writeNoException();
                        ztd.d(parcel2, hy7Var2);
                        break;
                    case 2:
                        Bundle bundle = (Bundle) ztd.a(parcel, Bundle.CREATOR);
                        ztd.b(parcel);
                        ((we1) ngaVar).i(bundle);
                        parcel2.writeNoException();
                        break;
                    case 3:
                        Bundle bundle2 = (Bundle) ztd.a(parcel, Bundle.CREATOR);
                        ztd.b(parcel);
                        ((we1) ngaVar).i(bundle2);
                        parcel2.writeNoException();
                        break;
                    case 4:
                        int i2 = ztd.a;
                        int i3 = parcel.readInt() != 0 ? 1 : 0;
                        ztd.b(parcel);
                        we1 we1Var = (we1) ngaVar;
                        wld wldVar = we1Var.e;
                        if (wldVar != null) {
                            try {
                                lld lldVar = (lld) wldVar;
                                Parcel R = lldVar.R();
                                R.writeInt(i3);
                                R.writeInt(0);
                                lldVar.V(R, 6);
                            } catch (RemoteException e) {
                                we1.m.a(e, "Unable to call %s on %s.", "disconnectFromDevice", wld.class.getSimpleName());
                            }
                            we1Var.d(0);
                        }
                        parcel2.writeNoException();
                        break;
                    case 5:
                        we1 we1Var2 = (we1) ngaVar;
                        f5f.e("Must be called from the main thread.");
                        ph9 ph9Var = we1Var2.j;
                        long g = ph9Var == null ? 0L : ph9Var.g() - we1Var2.j.a();
                        parcel2.writeNoException();
                        parcel2.writeLong(g);
                        break;
                    case 6:
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        break;
                    case 7:
                        Bundle bundle3 = (Bundle) ztd.a(parcel, Bundle.CREATOR);
                        ztd.b(parcel);
                        ((we1) ngaVar).k = CastDevice.b(bundle3);
                        parcel2.writeNoException();
                        break;
                    case 8:
                        Bundle bundle4 = (Bundle) ztd.a(parcel, Bundle.CREATOR);
                        ztd.b(parcel);
                        ((we1) ngaVar).k = CastDevice.b(bundle4);
                        parcel2.writeNoException();
                        break;
                    case 9:
                        Bundle bundle5 = (Bundle) ztd.a(parcel, Bundle.CREATOR);
                        ztd.b(parcel);
                        we1 we1Var3 = (we1) ngaVar;
                        CastDevice b2 = CastDevice.b(bundle5);
                        if (b2 != null) {
                            String str = b2.d;
                            if (!b2.equals(we1Var3.k)) {
                                Object[] objArr2 = !TextUtils.isEmpty(str) && ((castDevice2 = we1Var3.k) == null || !TextUtils.equals(castDevice2.d, str));
                                we1Var3.k = b2;
                                we1.m.b("update to device (%s) with name %s", b2, true != objArr2 ? "unchanged" : "changed");
                                if (objArr2 != false && (castDevice = we1Var3.k) != null) {
                                    xtf xtfVar = we1Var3.h;
                                    if (xtfVar != null) {
                                        dk6 dk6Var = xtf.v;
                                        Log.i(dk6Var.a, dk6Var.d("update Cast device to %s", castDevice));
                                        xtfVar.o = castDevice;
                                        xtfVar.b();
                                    }
                                    Iterator it = new HashSet(we1Var3.d).iterator();
                                    while (it.hasNext()) {
                                        ((ivf) it.next()).getClass();
                                    }
                                }
                            }
                        }
                        parcel2.writeNoException();
                        break;
                }
            case 2:
                ukd ukdVar = (ukd) obj;
                ve1 ve1Var = ukdVar.d;
                if (i == 1) {
                    String readString = parcel.readString();
                    ztd.b(parcel);
                    mq5 f = new we1(ukdVar.a, ukdVar.b, readString, ukdVar.d, ukdVar.e, new xtf(ukdVar.a, ve1Var, ukdVar.e)).f();
                    parcel2.writeNoException();
                    ztd.d(parcel2, f);
                    break;
                } else if (i == 2) {
                    boolean z2 = ve1Var.e;
                    parcel2.writeNoException();
                    int i4 = ztd.a;
                    parcel2.writeInt(z2 ? 1 : 0);
                    break;
                } else if (i == 3) {
                    String str2 = ukdVar.b;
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
                    ztd.b(parcel);
                    ((nce) obj).publishProgress(Long.valueOf(readLong), Long.valueOf(readLong2));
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
                we1 we1Var4 = (we1) obj;
                if (i == 1) {
                    String readString2 = parcel.readString();
                    String readString3 = parcel.readString();
                    ztd.b(parcel);
                    rsd rsdVar = we1Var4.i;
                    if (rsdVar != null && rsdVar.G == 2) {
                        esb b3 = fsb.b();
                        b3.a = new xpd(rsdVar, readString2, readString3, objArr == true ? 1 : 0);
                        b3.d = (char) 8407;
                        rsdVar.e(1, b3.a()).addOnCompleteListener(new ykd((Object) this, (byte) 10));
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 2) {
                    String readString4 = parcel.readString();
                    w76 w76Var = (w76) ztd.a(parcel, w76.CREATOR);
                    ztd.b(parcel);
                    rsd rsdVar2 = we1Var4.i;
                    if (rsdVar2 != null && rsdVar2.G == 2) {
                        esb b4 = fsb.b();
                        b4.a = new op9(rsdVar2, readString4, w76Var, false, (byte) 23);
                        b4.d = (char) 8406;
                        rsdVar2.e(1, b4.a()).addOnCompleteListener(new lrd(this));
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 3) {
                    String readString5 = parcel.readString();
                    ztd.b(parcel);
                    rsd rsdVar3 = we1Var4.i;
                    if (rsdVar3 != null && rsdVar3.G == 2) {
                        esb b5 = fsb.b();
                        b5.a = new qec(rsdVar3, readString5, z, (byte) 14);
                        b5.d = (char) 8409;
                        rsdVar3.e(1, b5.a());
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 4) {
                    int readInt2 = parcel.readInt();
                    ztd.b(parcel);
                    we1.g(we1Var4, readInt2);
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
    public hjd(we1 we1Var) {
        super("com.google.android.gms.cast.framework.ICastConnectionController", (byte) 4);
        this.c = we1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hjd(nga ngaVar) {
        super("com.google.android.gms.cast.framework.ISessionProxy", (byte) 4);
        this.c = ngaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hjd(ukd ukdVar) {
        super("com.google.android.gms.cast.framework.ISessionProvider", (byte) 4);
        this.c = ukdVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hjd(nce nceVar) {
        super("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher", (byte) 4);
        this.c = nceVar;
    }
}
