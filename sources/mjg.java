// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class mjg extends xcg {
    public final /* synthetic */ byte b = 3;
    public final Object c;

    public mjg(zw1 zw1Var) {
        super("com.google.android.gms.cast.framework.ICastStateListener", (byte) 4);
        this.c = zw1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xcg
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        CastDevice castDevice;
        CastDevice castDevice2;
        byte b = this.b;
        Object obj = this.c;
        byte b2 = 0;
        byte b3 = 1;
        switch (b) {
            case 0:
                zw1 zw1Var = (zw1) obj;
                if (i == 1) {
                    nw7 nw7Var = new nw7(zw1Var);
                    parcel2.writeNoException();
                    ytg.d(parcel2, nw7Var);
                } else if (i == 2) {
                    int readInt = parcel.readInt();
                    ytg.b(parcel);
                    zw1Var.getClass();
                    Log.d("CAST_STATE", "onCastStateChanged " + readInt);
                    parcel2.writeNoException();
                } else if (i == 3) {
                    parcel2.writeNoException();
                    parcel2.writeInt(12451000);
                }
                break;
            case 1:
                tca tcaVar = (tca) obj;
                switch (i) {
                    case 1:
                        nw7 nw7Var2 = new nw7(tcaVar);
                        parcel2.writeNoException();
                        ytg.d(parcel2, nw7Var2);
                        break;
                    case 2:
                        Bundle bundle = (Bundle) ytg.a(parcel, Bundle.CREATOR);
                        ytg.b(parcel);
                        ((oe1) tcaVar).i(bundle);
                        parcel2.writeNoException();
                        break;
                    case 3:
                        Bundle bundle2 = (Bundle) ytg.a(parcel, Bundle.CREATOR);
                        ytg.b(parcel);
                        ((oe1) tcaVar).i(bundle2);
                        parcel2.writeNoException();
                        break;
                    case 4:
                        int i2 = ytg.a;
                        int i3 = parcel.readInt() != 0 ? 1 : 0;
                        ytg.b(parcel);
                        oe1 oe1Var = (oe1) tcaVar;
                        xlg xlgVar = oe1Var.e;
                        if (xlgVar != null) {
                            try {
                                mlg mlgVar = (mlg) xlgVar;
                                Parcel R = mlgVar.R();
                                R.writeInt(i3);
                                R.writeInt(0);
                                mlgVar.V(R, 6);
                            } catch (RemoteException e) {
                                oe1.m.a(e, "Unable to call %s on %s.", "disconnectFromDevice", xlg.class.getSimpleName());
                            }
                            oe1Var.d(0);
                        }
                        parcel2.writeNoException();
                        break;
                    case 5:
                        oe1 oe1Var2 = (oe1) tcaVar;
                        z6i.e("Must be called from the main thread.");
                        ie9 ie9Var = oe1Var2.j;
                        long g = ie9Var == null ? 0L : ie9Var.g() - oe1Var2.j.a();
                        parcel2.writeNoException();
                        parcel2.writeLong(g);
                        break;
                    case 6:
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        break;
                    case 7:
                        Bundle bundle3 = (Bundle) ytg.a(parcel, Bundle.CREATOR);
                        ytg.b(parcel);
                        ((oe1) tcaVar).k = CastDevice.b(bundle3);
                        parcel2.writeNoException();
                        break;
                    case 8:
                        Bundle bundle4 = (Bundle) ytg.a(parcel, Bundle.CREATOR);
                        ytg.b(parcel);
                        ((oe1) tcaVar).k = CastDevice.b(bundle4);
                        parcel2.writeNoException();
                        break;
                    case 9:
                        Bundle bundle5 = (Bundle) ytg.a(parcel, Bundle.CREATOR);
                        ytg.b(parcel);
                        oe1 oe1Var3 = (oe1) tcaVar;
                        CastDevice b4 = CastDevice.b(bundle5);
                        if (b4 != null) {
                            String str = b4.d;
                            if (!b4.equals(oe1Var3.k)) {
                                Object[] objArr = !TextUtils.isEmpty(str) && ((castDevice2 = oe1Var3.k) == null || !TextUtils.equals(castDevice2.d, str));
                                oe1Var3.k = b4;
                                oe1.m.b("update to device (%s) with name %s", b4, true != objArr ? "unchanged" : "changed");
                                if (objArr != false && (castDevice = oe1Var3.k) != null) {
                                    pti ptiVar = oe1Var3.h;
                                    if (ptiVar != null) {
                                        ii6 ii6Var = pti.v;
                                        Log.i(ii6Var.a, ii6Var.d("update Cast device to %s", castDevice));
                                        ptiVar.o = castDevice;
                                        ptiVar.b();
                                    }
                                    Iterator it = new HashSet(oe1Var3.d).iterator();
                                    while (it.hasNext()) {
                                        ((zui) it.next()).getClass();
                                    }
                                }
                            }
                        }
                        parcel2.writeNoException();
                        break;
                }
                break;
            case 2:
                wkg wkgVar = (wkg) obj;
                ne1 ne1Var = wkgVar.d;
                if (i == 1) {
                    String readString = parcel.readString();
                    ytg.b(parcel);
                    jo5 f = new oe1(wkgVar.a, wkgVar.b, readString, wkgVar.d, wkgVar.e, new pti(wkgVar.a, ne1Var, wkgVar.e)).f();
                    parcel2.writeNoException();
                    ytg.d(parcel2, f);
                } else if (i == 2) {
                    boolean z = ne1Var.e;
                    parcel2.writeNoException();
                    int i4 = ytg.a;
                    parcel2.writeInt(z ? 1 : 0);
                } else if (i == 3) {
                    String str2 = wkgVar.b;
                    parcel2.writeNoException();
                    parcel2.writeString(str2);
                } else if (i == 4) {
                    parcel2.writeNoException();
                    parcel2.writeInt(12451000);
                }
                break;
            case 3:
                if (i == 1) {
                    long readLong = parcel.readLong();
                    long readLong2 = parcel.readLong();
                    ytg.b(parcel);
                    ((kch) obj).publishProgress(Long.valueOf(readLong), Long.valueOf(readLong2));
                    parcel2.writeNoException();
                } else if (i == 2) {
                    parcel2.writeNoException();
                    parcel2.writeInt(12451000);
                }
                break;
            default:
                oe1 oe1Var4 = (oe1) obj;
                if (i == 1) {
                    String readString2 = parcel.readString();
                    String readString3 = parcel.readString();
                    ytg.b(parcel);
                    psg psgVar = oe1Var4.i;
                    if (psgVar != null && psgVar.G == 2) {
                        wqe b5 = xqe.b();
                        b5.a = new xpg(psgVar, readString2, readString3, b2);
                        b5.d = (char) 8407;
                        psgVar.e(1, b5.a()).addOnCompleteListener(new ina((Object) this, (byte) 27));
                    }
                    parcel2.writeNoException();
                } else if (i == 2) {
                    String readString4 = parcel.readString();
                    t56 t56Var = (t56) ytg.a(parcel, t56.CREATOR);
                    ytg.b(parcel);
                    psg psgVar2 = oe1Var4.i;
                    if (psgVar2 != null && psgVar2.G == 2) {
                        wqe b6 = xqe.b();
                        b6.a = new qqf(psgVar2, readString4, t56Var, (byte) 8);
                        b6.d = (char) 8406;
                        psgVar2.e(1, b6.a()).addOnCompleteListener(new y6g((Object) this, (byte) 13));
                    }
                    parcel2.writeNoException();
                } else if (i == 3) {
                    String readString5 = parcel.readString();
                    ytg.b(parcel);
                    psg psgVar3 = oe1Var4.i;
                    if (psgVar3 != null && psgVar3.G == 2) {
                        wqe b7 = xqe.b();
                        b7.a = new rpg(psgVar3, readString5, b3);
                        b7.d = (char) 8409;
                        psgVar3.e(1, b7.a());
                    }
                    parcel2.writeNoException();
                } else if (i == 4) {
                    int readInt2 = parcel.readInt();
                    ytg.b(parcel);
                    oe1.g(oe1Var4, readInt2);
                    parcel2.writeNoException();
                } else if (i == 5) {
                    parcel2.writeNoException();
                    parcel2.writeInt(12451000);
                }
                break;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mjg(oe1 oe1Var) {
        super("com.google.android.gms.cast.framework.ICastConnectionController", (byte) 4);
        this.c = oe1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mjg(tca tcaVar) {
        super("com.google.android.gms.cast.framework.ISessionProxy", (byte) 4);
        this.c = tcaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mjg(wkg wkgVar) {
        super("com.google.android.gms.cast.framework.ISessionProvider", (byte) 4);
        this.c = wkgVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mjg(kch kchVar) {
        super("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher", (byte) 4);
        this.c = kchVar;
    }
}
