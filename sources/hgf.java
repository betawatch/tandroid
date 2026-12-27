// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class hgf extends o9f {
    public final /* synthetic */ byte b = 3;
    public final Object c;

    public hgf(tz1 tz1Var) {
        super("com.google.android.gms.cast.framework.ICastStateListener", (byte) 4);
        this.c = tz1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // o9f
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        CastDevice castDevice;
        CastDevice castDevice2;
        byte b = this.b;
        Object obj = this.c;
        byte b2 = 0;
        switch (b) {
            case 0:
                tz1 tz1Var = (tz1) obj;
                if (i == 1) {
                    h68 h68Var = new h68(tz1Var);
                    parcel2.writeNoException();
                    sqf.d(parcel2, h68Var);
                    break;
                } else if (i == 2) {
                    int readInt = parcel.readInt();
                    sqf.b(parcel);
                    tz1Var.getClass();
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
                kqa kqaVar = (kqa) obj;
                switch (i) {
                    case 1:
                        h68 h68Var2 = new h68(kqaVar);
                        parcel2.writeNoException();
                        sqf.d(parcel2, h68Var2);
                        break;
                    case 2:
                        Bundle bundle = (Bundle) sqf.a(parcel, Bundle.CREATOR);
                        sqf.b(parcel);
                        ((kg1) kqaVar).i(bundle);
                        parcel2.writeNoException();
                        break;
                    case 3:
                        Bundle bundle2 = (Bundle) sqf.a(parcel, Bundle.CREATOR);
                        sqf.b(parcel);
                        ((kg1) kqaVar).i(bundle2);
                        parcel2.writeNoException();
                        break;
                    case 4:
                        int i2 = sqf.a;
                        int i3 = parcel.readInt() != 0 ? 1 : 0;
                        sqf.b(parcel);
                        kg1 kg1Var = (kg1) kqaVar;
                        sif sifVar = kg1Var.e;
                        if (sifVar != null) {
                            try {
                                hif hifVar = (hif) sifVar;
                                Parcel R = hifVar.R();
                                R.writeInt(i3);
                                R.writeInt(0);
                                hifVar.V(R, 6);
                            } catch (RemoteException e) {
                                kg1.m.a(e, "Unable to call %s on %s.", "disconnectFromDevice", sif.class.getSimpleName());
                            }
                            kg1Var.d(0);
                        }
                        parcel2.writeNoException();
                        break;
                    case 5:
                        kg1 kg1Var2 = (kg1) kqaVar;
                        t2h.e("Must be called from the main thread.");
                        gq9 gq9Var = kg1Var2.j;
                        long g = gq9Var == null ? 0L : gq9Var.g() - kg1Var2.j.a();
                        parcel2.writeNoException();
                        parcel2.writeLong(g);
                        break;
                    case 6:
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        break;
                    case 7:
                        Bundle bundle3 = (Bundle) sqf.a(parcel, Bundle.CREATOR);
                        sqf.b(parcel);
                        ((kg1) kqaVar).k = CastDevice.b(bundle3);
                        parcel2.writeNoException();
                        break;
                    case 8:
                        Bundle bundle4 = (Bundle) sqf.a(parcel, Bundle.CREATOR);
                        sqf.b(parcel);
                        ((kg1) kqaVar).k = CastDevice.b(bundle4);
                        parcel2.writeNoException();
                        break;
                    case 9:
                        Bundle bundle5 = (Bundle) sqf.a(parcel, Bundle.CREATOR);
                        sqf.b(parcel);
                        kg1 kg1Var3 = (kg1) kqaVar;
                        CastDevice b3 = CastDevice.b(bundle5);
                        if (b3 != null) {
                            String str = b3.d;
                            if (!b3.equals(kg1Var3.k)) {
                                Object[] objArr = !TextUtils.isEmpty(str) && ((castDevice2 = kg1Var3.k) == null || !TextUtils.equals(castDevice2.d, str));
                                kg1Var3.k = b3;
                                kg1.m.b("update to device (%s) with name %s", b3, true != objArr ? "unchanged" : "changed");
                                if (objArr != false && (castDevice = kg1Var3.k) != null) {
                                    oqh oqhVar = kg1Var3.h;
                                    if (oqhVar != null) {
                                        jr6 jr6Var = oqh.v;
                                        Log.i(jr6Var.a, jr6Var.d("update Cast device to %s", castDevice));
                                        oqhVar.o = castDevice;
                                        oqhVar.b();
                                    }
                                    Iterator it = new HashSet(kg1Var3.d).iterator();
                                    while (it.hasNext()) {
                                        ((yrh) it.next()).getClass();
                                    }
                                }
                            }
                        }
                        parcel2.writeNoException();
                        break;
                }
            case 2:
                rhf rhfVar = (rhf) obj;
                jg1 jg1Var = rhfVar.d;
                if (i == 1) {
                    String readString = parcel.readString();
                    sqf.b(parcel);
                    ax5 f = new kg1(rhfVar.a, rhfVar.b, readString, rhfVar.d, rhfVar.e, new oqh(rhfVar.a, jg1Var, rhfVar.e)).f();
                    parcel2.writeNoException();
                    sqf.d(parcel2, f);
                    break;
                } else if (i == 2) {
                    boolean z = jg1Var.e;
                    parcel2.writeNoException();
                    int i4 = sqf.a;
                    parcel2.writeInt(z ? 1 : 0);
                    break;
                } else if (i == 3) {
                    String str2 = rhfVar.b;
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
                    sqf.b(parcel);
                    ((g9g) obj).publishProgress(Long.valueOf(readLong), Long.valueOf(readLong2));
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
                kg1 kg1Var4 = (kg1) obj;
                if (i == 1) {
                    String readString2 = parcel.readString();
                    String readString3 = parcel.readString();
                    sqf.b(parcel);
                    jpf jpfVar = kg1Var4.i;
                    if (jpfVar != null && jpfVar.G == 2) {
                        bmd b4 = cmd.b();
                        b4.a = new qmf(jpfVar, readString2, readString3, b2);
                        b4.d = (char) 8407;
                        jpfVar.e(1, b4.a()).addOnCompleteListener(new hde((Object) this, (byte) 17));
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 2) {
                    String readString4 = parcel.readString();
                    af6 af6Var = (af6) sqf.a(parcel, af6.CREATOR);
                    sqf.b(parcel);
                    jpf jpfVar2 = kg1Var4.i;
                    if (jpfVar2 != null && jpfVar2.G == 2) {
                        bmd b5 = cmd.b();
                        b5.a = new sg8(jpfVar2, readString4, af6Var, false, (byte) 28);
                        b5.d = (char) 8406;
                        jpfVar2.e(1, b5.a()).addOnCompleteListener(new cef((Object) this, (byte) 10));
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 3) {
                    String readString5 = parcel.readString();
                    sqf.b(parcel);
                    jpf jpfVar3 = kg1Var4.i;
                    if (jpfVar3 != null && jpfVar3.G == 2) {
                        bmd b6 = cmd.b();
                        b6.a = new m7b(jpfVar3, readString5, (byte) 19);
                        b6.d = (char) 8409;
                        jpfVar3.e(1, b6.a());
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 4) {
                    int readInt2 = parcel.readInt();
                    sqf.b(parcel);
                    kg1.g(kg1Var4, readInt2);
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
    public hgf(kg1 kg1Var) {
        super("com.google.android.gms.cast.framework.ICastConnectionController", (byte) 4);
        this.c = kg1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hgf(kqa kqaVar) {
        super("com.google.android.gms.cast.framework.ISessionProxy", (byte) 4);
        this.c = kqaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hgf(rhf rhfVar) {
        super("com.google.android.gms.cast.framework.ISessionProvider", (byte) 4);
        this.c = rhfVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hgf(g9g g9gVar) {
        super("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher", (byte) 4);
        this.c = g9gVar;
    }
}
