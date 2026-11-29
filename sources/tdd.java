// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class tdd extends d7d {
    public final /* synthetic */ byte b = 0;
    public final Object c;

    public tdd(d32 d32Var) {
        super("com.google.android.gms.cast.framework.ICastStateListener", (byte) 4);
        this.c = d32Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // d7d
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        CastDevice castDevice;
        CastDevice castDevice2;
        byte b = this.b;
        byte b2 = 6;
        Object obj = this.c;
        boolean z = false;
        Object[] objArr = 0;
        switch (b) {
            case 0:
                d32 d32Var = (d32) obj;
                if (i == 1) {
                    gt7 gt7Var = new gt7(d32Var);
                    parcel2.writeNoException();
                    jod.d(parcel2, gt7Var);
                    break;
                } else if (i == 2) {
                    int readInt = parcel.readInt();
                    jod.b(parcel);
                    d32Var.getClass();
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
                oba obaVar = (oba) obj;
                switch (i) {
                    case 1:
                        gt7 gt7Var2 = new gt7(obaVar);
                        parcel2.writeNoException();
                        jod.d(parcel2, gt7Var2);
                        break;
                    case 2:
                        Bundle bundle = (Bundle) jod.a(parcel, Bundle.CREATOR);
                        jod.b(parcel);
                        ((ne1) obaVar).i(bundle);
                        parcel2.writeNoException();
                        break;
                    case 3:
                        Bundle bundle2 = (Bundle) jod.a(parcel, Bundle.CREATOR);
                        jod.b(parcel);
                        ((ne1) obaVar).i(bundle2);
                        parcel2.writeNoException();
                        break;
                    case 4:
                        int i2 = jod.a;
                        int i3 = parcel.readInt() != 0 ? 1 : 0;
                        jod.b(parcel);
                        ne1 ne1Var = (ne1) obaVar;
                        hgd hgdVar = ne1Var.e;
                        if (hgdVar != null) {
                            try {
                                wfd wfdVar = (wfd) hgdVar;
                                Parcel R = wfdVar.R();
                                R.writeInt(i3);
                                R.writeInt(0);
                                wfdVar.V(R, 6);
                            } catch (RemoteException e) {
                                ne1.m.a(e, "Unable to call %s on %s.", "disconnectFromDevice", hgd.class.getSimpleName());
                            }
                            ne1Var.d(0);
                        }
                        parcel2.writeNoException();
                        break;
                    case 5:
                        ne1 ne1Var2 = (ne1) obaVar;
                        hze.e("Must be called from the main thread.");
                        nc9 nc9Var = ne1Var2.j;
                        long g = nc9Var == null ? 0L : nc9Var.g() - ne1Var2.j.a();
                        parcel2.writeNoException();
                        parcel2.writeLong(g);
                        break;
                    case 6:
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        break;
                    case 7:
                        Bundle bundle3 = (Bundle) jod.a(parcel, Bundle.CREATOR);
                        jod.b(parcel);
                        ((ne1) obaVar).k = CastDevice.b(bundle3);
                        parcel2.writeNoException();
                        break;
                    case 8:
                        Bundle bundle4 = (Bundle) jod.a(parcel, Bundle.CREATOR);
                        jod.b(parcel);
                        ((ne1) obaVar).k = CastDevice.b(bundle4);
                        parcel2.writeNoException();
                        break;
                    case 9:
                        Bundle bundle5 = (Bundle) jod.a(parcel, Bundle.CREATOR);
                        jod.b(parcel);
                        ne1 ne1Var3 = (ne1) obaVar;
                        CastDevice b3 = CastDevice.b(bundle5);
                        if (b3 != null) {
                            String str = b3.d;
                            if (!b3.equals(ne1Var3.k)) {
                                Object[] objArr2 = !TextUtils.isEmpty(str) && ((castDevice2 = ne1Var3.k) == null || !TextUtils.equals(castDevice2.d, str));
                                ne1Var3.k = b3;
                                ne1.m.b("update to device (%s) with name %s", b3, true != objArr2 ? "unchanged" : "changed");
                                if (objArr2 != false && (castDevice = ne1Var3.k) != null) {
                                    jof jofVar = ne1Var3.h;
                                    if (jofVar != null) {
                                        hg6 hg6Var = jof.v;
                                        Log.i(hg6Var.a, hg6Var.d("update Cast device to %s", castDevice));
                                        jofVar.o = castDevice;
                                        jofVar.b();
                                    }
                                    Iterator it = new HashSet(ne1Var3.d).iterator();
                                    while (it.hasNext()) {
                                        ((tpf) it.next()).getClass();
                                    }
                                }
                            }
                        }
                        parcel2.writeNoException();
                        break;
                }
            case 2:
                gfd gfdVar = (gfd) obj;
                me1 me1Var = gfdVar.d;
                if (i == 1) {
                    String readString = parcel.readString();
                    jod.b(parcel);
                    um5 f = new ne1(gfdVar.a, gfdVar.b, readString, gfdVar.d, gfdVar.e, new jof(gfdVar.a, me1Var, gfdVar.e)).f();
                    parcel2.writeNoException();
                    jod.d(parcel2, f);
                    break;
                } else if (i == 2) {
                    boolean z2 = me1Var.e;
                    parcel2.writeNoException();
                    int i4 = jod.a;
                    parcel2.writeInt(z2 ? 1 : 0);
                    break;
                } else if (i == 3) {
                    String str2 = gfdVar.b;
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
                    jod.b(parcel);
                    ((z6e) obj).publishProgress(Long.valueOf(readLong), Long.valueOf(readLong2));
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
                ne1 ne1Var4 = (ne1) obj;
                if (i == 1) {
                    String readString2 = parcel.readString();
                    String readString3 = parcel.readString();
                    jod.b(parcel);
                    and andVar = ne1Var4.i;
                    if (andVar != null && andVar.G == 2) {
                        xmb b4 = ymb.b();
                        b4.a = new hkd(andVar, readString2, readString3, objArr == true ? 1 : 0);
                        b4.d = (char) 8407;
                        andVar.e(1, b4.a()).addOnCompleteListener(new u6e(this, b2));
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 2) {
                    String readString4 = parcel.readString();
                    c46 c46Var = (c46) jod.a(parcel, c46.CREATOR);
                    jod.b(parcel);
                    and andVar2 = ne1Var4.i;
                    if (andVar2 != null && andVar2.G == 2) {
                        xmb b5 = ymb.b();
                        b5.a = new gq9((Object) andVar2, (Object) readString4, (Object) c46Var, (byte) 22);
                        b5.d = (char) 8406;
                        andVar2.e(1, b5.a()).addOnCompleteListener(new obd((Object) this, (byte) 10));
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 3) {
                    String readString5 = parcel.readString();
                    jod.b(parcel);
                    and andVar3 = ne1Var4.i;
                    if (andVar3 != null && andVar3.G == 2) {
                        xmb b6 = ymb.b();
                        b6.a = new nmb(andVar3, readString5, z, (byte) 14);
                        b6.d = (char) 8409;
                        andVar3.e(1, b6.a());
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 4) {
                    int readInt2 = parcel.readInt();
                    jod.b(parcel);
                    ne1.g(ne1Var4, readInt2);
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
    public tdd(ne1 ne1Var) {
        super("com.google.android.gms.cast.framework.ICastConnectionController", (byte) 4);
        this.c = ne1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tdd(oba obaVar) {
        super("com.google.android.gms.cast.framework.ISessionProxy", (byte) 4);
        this.c = obaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tdd(gfd gfdVar) {
        super("com.google.android.gms.cast.framework.ISessionProvider", (byte) 4);
        this.c = gfdVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tdd(z6e z6eVar) {
        super("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher", (byte) 4);
        this.c = z6eVar;
    }
}
