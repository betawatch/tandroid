// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class bhd extends lad {
    public final /* synthetic */ byte b = 3;
    public final Object c;

    public bhd(k32 k32Var) {
        super("com.google.android.gms.cast.framework.ICastStateListener", (byte) 4);
        this.c = k32Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // lad
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        CastDevice castDevice;
        CastDevice castDevice2;
        byte b = this.b;
        Object obj = this.c;
        boolean z = false;
        Object[] objArr = 0;
        switch (b) {
            case 0:
                k32 k32Var = (k32) obj;
                if (i == 1) {
                    yv7 yv7Var = new yv7(k32Var);
                    parcel2.writeNoException();
                    srd.d(parcel2, yv7Var);
                    break;
                } else if (i == 2) {
                    int readInt = parcel.readInt();
                    srd.b(parcel);
                    k32Var.getClass();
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
                hea heaVar = (hea) obj;
                switch (i) {
                    case 1:
                        yv7 yv7Var2 = new yv7(heaVar);
                        parcel2.writeNoException();
                        srd.d(parcel2, yv7Var2);
                        break;
                    case 2:
                        Bundle bundle = (Bundle) srd.a(parcel, Bundle.CREATOR);
                        srd.b(parcel);
                        ((me1) heaVar).i(bundle);
                        parcel2.writeNoException();
                        break;
                    case 3:
                        Bundle bundle2 = (Bundle) srd.a(parcel, Bundle.CREATOR);
                        srd.b(parcel);
                        ((me1) heaVar).i(bundle2);
                        parcel2.writeNoException();
                        break;
                    case 4:
                        int i2 = srd.a;
                        int i3 = parcel.readInt() != 0 ? 1 : 0;
                        srd.b(parcel);
                        me1 me1Var = (me1) heaVar;
                        pjd pjdVar = me1Var.e;
                        if (pjdVar != null) {
                            try {
                                ejd ejdVar = (ejd) pjdVar;
                                Parcel R = ejdVar.R();
                                R.writeInt(i3);
                                R.writeInt(0);
                                ejdVar.V(R, 6);
                            } catch (RemoteException e) {
                                me1.m.a(e, "Unable to call %s on %s.", "disconnectFromDevice", pjd.class.getSimpleName());
                            }
                            me1Var.d(0);
                        }
                        parcel2.writeNoException();
                        break;
                    case 5:
                        me1 me1Var2 = (me1) heaVar;
                        u2f.e("Must be called from the main thread.");
                        ef9 ef9Var = me1Var2.j;
                        long g = ef9Var == null ? 0L : ef9Var.g() - me1Var2.j.a();
                        parcel2.writeNoException();
                        parcel2.writeLong(g);
                        break;
                    case 6:
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        break;
                    case 7:
                        Bundle bundle3 = (Bundle) srd.a(parcel, Bundle.CREATOR);
                        srd.b(parcel);
                        ((me1) heaVar).k = CastDevice.b(bundle3);
                        parcel2.writeNoException();
                        break;
                    case 8:
                        Bundle bundle4 = (Bundle) srd.a(parcel, Bundle.CREATOR);
                        srd.b(parcel);
                        ((me1) heaVar).k = CastDevice.b(bundle4);
                        parcel2.writeNoException();
                        break;
                    case 9:
                        Bundle bundle5 = (Bundle) srd.a(parcel, Bundle.CREATOR);
                        srd.b(parcel);
                        me1 me1Var3 = (me1) heaVar;
                        CastDevice b2 = CastDevice.b(bundle5);
                        if (b2 != null) {
                            String str = b2.d;
                            if (!b2.equals(me1Var3.k)) {
                                Object[] objArr2 = !TextUtils.isEmpty(str) && ((castDevice2 = me1Var3.k) == null || !TextUtils.equals(castDevice2.d, str));
                                me1Var3.k = b2;
                                me1.m.b("update to device (%s) with name %s", b2, true != objArr2 ? "unchanged" : "changed");
                                if (objArr2 != false && (castDevice = me1Var3.k) != null) {
                                    rrf rrfVar = me1Var3.h;
                                    if (rrfVar != null) {
                                        ii6 ii6Var = rrf.v;
                                        Log.i(ii6Var.a, ii6Var.d("update Cast device to %s", castDevice));
                                        rrfVar.o = castDevice;
                                        rrfVar.b();
                                    }
                                    Iterator it = new HashSet(me1Var3.d).iterator();
                                    while (it.hasNext()) {
                                        ((btf) it.next()).getClass();
                                    }
                                }
                            }
                        }
                        parcel2.writeNoException();
                        break;
                }
            case 2:
                oid oidVar = (oid) obj;
                le1 le1Var = oidVar.d;
                if (i == 1) {
                    String readString = parcel.readString();
                    srd.b(parcel);
                    uo5 f = new me1(oidVar.a, oidVar.b, readString, oidVar.d, oidVar.e, new rrf(oidVar.a, le1Var, oidVar.e)).f();
                    parcel2.writeNoException();
                    srd.d(parcel2, f);
                    break;
                } else if (i == 2) {
                    boolean z2 = le1Var.e;
                    parcel2.writeNoException();
                    int i4 = srd.a;
                    parcel2.writeInt(z2 ? 1 : 0);
                    break;
                } else if (i == 3) {
                    String str2 = oidVar.b;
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
                    srd.b(parcel);
                    ((gae) obj).publishProgress(Long.valueOf(readLong), Long.valueOf(readLong2));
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
                me1 me1Var4 = (me1) obj;
                byte b3 = 5;
                if (i == 1) {
                    String readString2 = parcel.readString();
                    String readString3 = parcel.readString();
                    srd.b(parcel);
                    kqd kqdVar = me1Var4.i;
                    if (kqdVar != null && kqdVar.G == 2) {
                        spb b4 = tpb.b();
                        b4.a = new qnd(kqdVar, readString2, readString3, objArr == true ? 1 : 0);
                        b4.d = (char) 8407;
                        kqdVar.e(1, b4.a()).addOnCompleteListener(new mhe(this, b3));
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 2) {
                    String readString4 = parcel.readString();
                    b66 b66Var = (b66) srd.a(parcel, b66.CREATOR);
                    srd.b(parcel);
                    kqd kqdVar2 = me1Var4.i;
                    if (kqdVar2 != null && kqdVar2.G == 2) {
                        spb b5 = tpb.b();
                        b5.a = new xs9((Object) kqdVar2, (Object) readString4, (Object) b66Var, (byte) 22);
                        b5.d = (char) 8406;
                        kqdVar2.e(1, b5.a()).addOnCompleteListener(new wed((Object) this, (byte) 10));
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 3) {
                    String readString5 = parcel.readString();
                    srd.b(parcel);
                    kqd kqdVar3 = me1Var4.i;
                    if (kqdVar3 != null && kqdVar3.G == 2) {
                        spb b6 = tpb.b();
                        b6.a = new pib(kqdVar3, readString5, z, (byte) 16);
                        b6.d = (char) 8409;
                        kqdVar3.e(1, b6.a());
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 4) {
                    int readInt2 = parcel.readInt();
                    srd.b(parcel);
                    me1.g(me1Var4, readInt2);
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
    public bhd(me1 me1Var) {
        super("com.google.android.gms.cast.framework.ICastConnectionController", (byte) 4);
        this.c = me1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bhd(hea heaVar) {
        super("com.google.android.gms.cast.framework.ISessionProxy", (byte) 4);
        this.c = heaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bhd(oid oidVar) {
        super("com.google.android.gms.cast.framework.ISessionProvider", (byte) 4);
        this.c = oidVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bhd(gae gaeVar) {
        super("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher", (byte) 4);
        this.c = gaeVar;
    }
}
