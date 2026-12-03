// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class bhd extends lad {
    public final /* synthetic */ byte b = 3;
    public final Object c;

    public bhd(l32 l32Var) {
        super("com.google.android.gms.cast.framework.ICastStateListener", (byte) 4);
        this.c = l32Var;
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
                l32 l32Var = (l32) obj;
                if (i == 1) {
                    zv7 zv7Var = new zv7(l32Var);
                    parcel2.writeNoException();
                    srd.d(parcel2, zv7Var);
                    break;
                } else if (i == 2) {
                    int readInt = parcel.readInt();
                    srd.b(parcel);
                    l32Var.getClass();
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
                        srd.d(parcel2, zv7Var2);
                        break;
                    case 2:
                        Bundle bundle = (Bundle) srd.a(parcel, Bundle.CREATOR);
                        srd.b(parcel);
                        ((ne1) ieaVar).i(bundle);
                        parcel2.writeNoException();
                        break;
                    case 3:
                        Bundle bundle2 = (Bundle) srd.a(parcel, Bundle.CREATOR);
                        srd.b(parcel);
                        ((ne1) ieaVar).i(bundle2);
                        parcel2.writeNoException();
                        break;
                    case 4:
                        int i2 = srd.a;
                        int i3 = parcel.readInt() != 0 ? 1 : 0;
                        srd.b(parcel);
                        ne1 ne1Var = (ne1) ieaVar;
                        pjd pjdVar = ne1Var.e;
                        if (pjdVar != null) {
                            try {
                                ejd ejdVar = (ejd) pjdVar;
                                Parcel R = ejdVar.R();
                                R.writeInt(i3);
                                R.writeInt(0);
                                ejdVar.V(R, 6);
                            } catch (RemoteException e) {
                                ne1.m.a(e, "Unable to call %s on %s.", "disconnectFromDevice", pjd.class.getSimpleName());
                            }
                            ne1Var.d(0);
                        }
                        parcel2.writeNoException();
                        break;
                    case 5:
                        ne1 ne1Var2 = (ne1) ieaVar;
                        u2f.e("Must be called from the main thread.");
                        ff9 ff9Var = ne1Var2.j;
                        long g = ff9Var == null ? 0L : ff9Var.g() - ne1Var2.j.a();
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
                        ((ne1) ieaVar).k = CastDevice.b(bundle3);
                        parcel2.writeNoException();
                        break;
                    case 8:
                        Bundle bundle4 = (Bundle) srd.a(parcel, Bundle.CREATOR);
                        srd.b(parcel);
                        ((ne1) ieaVar).k = CastDevice.b(bundle4);
                        parcel2.writeNoException();
                        break;
                    case 9:
                        Bundle bundle5 = (Bundle) srd.a(parcel, Bundle.CREATOR);
                        srd.b(parcel);
                        ne1 ne1Var3 = (ne1) ieaVar;
                        CastDevice b2 = CastDevice.b(bundle5);
                        if (b2 != null) {
                            String str = b2.d;
                            if (!b2.equals(ne1Var3.k)) {
                                Object[] objArr2 = !TextUtils.isEmpty(str) && ((castDevice2 = ne1Var3.k) == null || !TextUtils.equals(castDevice2.d, str));
                                ne1Var3.k = b2;
                                ne1.m.b("update to device (%s) with name %s", b2, true != objArr2 ? "unchanged" : "changed");
                                if (objArr2 != false && (castDevice = ne1Var3.k) != null) {
                                    rrf rrfVar = ne1Var3.h;
                                    if (rrfVar != null) {
                                        ki6 ki6Var = rrf.v;
                                        Log.i(ki6Var.a, ki6Var.d("update Cast device to %s", castDevice));
                                        rrfVar.o = castDevice;
                                        rrfVar.b();
                                    }
                                    Iterator it = new HashSet(ne1Var3.d).iterator();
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
                me1 me1Var = oidVar.d;
                if (i == 1) {
                    String readString = parcel.readString();
                    srd.b(parcel);
                    wo5 f = new ne1(oidVar.a, oidVar.b, readString, oidVar.d, oidVar.e, new rrf(oidVar.a, me1Var, oidVar.e)).f();
                    parcel2.writeNoException();
                    srd.d(parcel2, f);
                    break;
                } else if (i == 2) {
                    boolean z2 = me1Var.e;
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
                ne1 ne1Var4 = (ne1) obj;
                byte b3 = 5;
                if (i == 1) {
                    String readString2 = parcel.readString();
                    String readString3 = parcel.readString();
                    srd.b(parcel);
                    kqd kqdVar = ne1Var4.i;
                    if (kqdVar != null && kqdVar.G == 2) {
                        tpb b4 = upb.b();
                        b4.a = new qnd(kqdVar, readString2, readString3, objArr == true ? 1 : 0);
                        b4.d = (char) 8407;
                        kqdVar.e(1, b4.a()).addOnCompleteListener(new mhe(this, b3));
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 2) {
                    String readString4 = parcel.readString();
                    d66 d66Var = (d66) srd.a(parcel, d66.CREATOR);
                    srd.b(parcel);
                    kqd kqdVar2 = ne1Var4.i;
                    if (kqdVar2 != null && kqdVar2.G == 2) {
                        tpb b5 = upb.b();
                        b5.a = new ys9((Object) kqdVar2, (Object) readString4, (Object) d66Var, (byte) 22);
                        b5.d = (char) 8406;
                        kqdVar2.e(1, b5.a()).addOnCompleteListener(new wed((Object) this, (byte) 10));
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 3) {
                    String readString5 = parcel.readString();
                    srd.b(parcel);
                    kqd kqdVar3 = ne1Var4.i;
                    if (kqdVar3 != null && kqdVar3.G == 2) {
                        tpb b6 = upb.b();
                        b6.a = new qib(kqdVar3, readString5, z, (byte) 16);
                        b6.d = (char) 8409;
                        kqdVar3.e(1, b6.a());
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 4) {
                    int readInt2 = parcel.readInt();
                    srd.b(parcel);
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
    public bhd(ne1 ne1Var) {
        super("com.google.android.gms.cast.framework.ICastConnectionController", (byte) 4);
        this.c = ne1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bhd(iea ieaVar) {
        super("com.google.android.gms.cast.framework.ISessionProxy", (byte) 4);
        this.c = ieaVar;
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
