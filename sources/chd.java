// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class chd extends mad {
    public final /* synthetic */ byte b = 3;
    public final Object c;

    public chd(k32 k32Var) {
        super("com.google.android.gms.cast.framework.ICastStateListener", (byte) 4);
        this.c = k32Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // mad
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
                    zv7 zv7Var = new zv7(k32Var);
                    parcel2.writeNoException();
                    trd.d(parcel2, zv7Var);
                    break;
                } else if (i == 2) {
                    int readInt = parcel.readInt();
                    trd.b(parcel);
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
                iea ieaVar = (iea) obj;
                switch (i) {
                    case 1:
                        zv7 zv7Var2 = new zv7(ieaVar);
                        parcel2.writeNoException();
                        trd.d(parcel2, zv7Var2);
                        break;
                    case 2:
                        Bundle bundle = (Bundle) trd.a(parcel, Bundle.CREATOR);
                        trd.b(parcel);
                        ((me1) ieaVar).i(bundle);
                        parcel2.writeNoException();
                        break;
                    case 3:
                        Bundle bundle2 = (Bundle) trd.a(parcel, Bundle.CREATOR);
                        trd.b(parcel);
                        ((me1) ieaVar).i(bundle2);
                        parcel2.writeNoException();
                        break;
                    case 4:
                        int i2 = trd.a;
                        int i3 = parcel.readInt() != 0 ? 1 : 0;
                        trd.b(parcel);
                        me1 me1Var = (me1) ieaVar;
                        qjd qjdVar = me1Var.e;
                        if (qjdVar != null) {
                            try {
                                fjd fjdVar = (fjd) qjdVar;
                                Parcel R = fjdVar.R();
                                R.writeInt(i3);
                                R.writeInt(0);
                                fjdVar.V(R, 6);
                            } catch (RemoteException e) {
                                me1.m.a(e, "Unable to call %s on %s.", "disconnectFromDevice", qjd.class.getSimpleName());
                            }
                            me1Var.d(0);
                        }
                        parcel2.writeNoException();
                        break;
                    case 5:
                        me1 me1Var2 = (me1) ieaVar;
                        v2f.e("Must be called from the main thread.");
                        ff9 ff9Var = me1Var2.j;
                        long g = ff9Var == null ? 0L : ff9Var.g() - me1Var2.j.a();
                        parcel2.writeNoException();
                        parcel2.writeLong(g);
                        break;
                    case 6:
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        break;
                    case 7:
                        Bundle bundle3 = (Bundle) trd.a(parcel, Bundle.CREATOR);
                        trd.b(parcel);
                        ((me1) ieaVar).k = CastDevice.b(bundle3);
                        parcel2.writeNoException();
                        break;
                    case 8:
                        Bundle bundle4 = (Bundle) trd.a(parcel, Bundle.CREATOR);
                        trd.b(parcel);
                        ((me1) ieaVar).k = CastDevice.b(bundle4);
                        parcel2.writeNoException();
                        break;
                    case 9:
                        Bundle bundle5 = (Bundle) trd.a(parcel, Bundle.CREATOR);
                        trd.b(parcel);
                        me1 me1Var3 = (me1) ieaVar;
                        CastDevice b2 = CastDevice.b(bundle5);
                        if (b2 != null) {
                            String str = b2.d;
                            if (!b2.equals(me1Var3.k)) {
                                Object[] objArr2 = !TextUtils.isEmpty(str) && ((castDevice2 = me1Var3.k) == null || !TextUtils.equals(castDevice2.d, str));
                                me1Var3.k = b2;
                                me1.m.b("update to device (%s) with name %s", b2, true != objArr2 ? "unchanged" : "changed");
                                if (objArr2 != false && (castDevice = me1Var3.k) != null) {
                                    srf srfVar = me1Var3.h;
                                    if (srfVar != null) {
                                        ji6 ji6Var = srf.v;
                                        Log.i(ji6Var.a, ji6Var.d("update Cast device to %s", castDevice));
                                        srfVar.o = castDevice;
                                        srfVar.b();
                                    }
                                    Iterator it = new HashSet(me1Var3.d).iterator();
                                    while (it.hasNext()) {
                                        ((ctf) it.next()).getClass();
                                    }
                                }
                            }
                        }
                        parcel2.writeNoException();
                        break;
                }
            case 2:
                pid pidVar = (pid) obj;
                le1 le1Var = pidVar.d;
                if (i == 1) {
                    String readString = parcel.readString();
                    trd.b(parcel);
                    vo5 f = new me1(pidVar.a, pidVar.b, readString, pidVar.d, pidVar.e, new srf(pidVar.a, le1Var, pidVar.e)).f();
                    parcel2.writeNoException();
                    trd.d(parcel2, f);
                    break;
                } else if (i == 2) {
                    boolean z2 = le1Var.e;
                    parcel2.writeNoException();
                    int i4 = trd.a;
                    parcel2.writeInt(z2 ? 1 : 0);
                    break;
                } else if (i == 3) {
                    String str2 = pidVar.b;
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
                    trd.b(parcel);
                    ((hae) obj).publishProgress(Long.valueOf(readLong), Long.valueOf(readLong2));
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
                    trd.b(parcel);
                    lqd lqdVar = me1Var4.i;
                    if (lqdVar != null && lqdVar.G == 2) {
                        tpb b4 = upb.b();
                        b4.a = new rnd(lqdVar, readString2, readString3, objArr == true ? 1 : 0);
                        b4.d = (char) 8407;
                        lqdVar.e(1, b4.a()).addOnCompleteListener(new nhe(this, b3));
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 2) {
                    String readString4 = parcel.readString();
                    c66 c66Var = (c66) trd.a(parcel, c66.CREATOR);
                    trd.b(parcel);
                    lqd lqdVar2 = me1Var4.i;
                    if (lqdVar2 != null && lqdVar2.G == 2) {
                        tpb b5 = upb.b();
                        b5.a = new ys9((Object) lqdVar2, (Object) readString4, (Object) c66Var, (byte) 22);
                        b5.d = (char) 8406;
                        lqdVar2.e(1, b5.a()).addOnCompleteListener(new xed((Object) this, (byte) 10));
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 3) {
                    String readString5 = parcel.readString();
                    trd.b(parcel);
                    lqd lqdVar3 = me1Var4.i;
                    if (lqdVar3 != null && lqdVar3.G == 2) {
                        tpb b6 = upb.b();
                        b6.a = new qib(lqdVar3, readString5, z, (byte) 16);
                        b6.d = (char) 8409;
                        lqdVar3.e(1, b6.a());
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 4) {
                    int readInt2 = parcel.readInt();
                    trd.b(parcel);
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
    public chd(me1 me1Var) {
        super("com.google.android.gms.cast.framework.ICastConnectionController", (byte) 4);
        this.c = me1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public chd(iea ieaVar) {
        super("com.google.android.gms.cast.framework.ISessionProxy", (byte) 4);
        this.c = ieaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public chd(pid pidVar) {
        super("com.google.android.gms.cast.framework.ISessionProvider", (byte) 4);
        this.c = pidVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public chd(hae haeVar) {
        super("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher", (byte) 4);
        this.c = haeVar;
    }
}
