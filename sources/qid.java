// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class qid extends acd {
    public final /* synthetic */ byte b = 2;
    public final Object c;

    public qid(k32 k32Var) {
        super("com.google.android.gms.cast.framework.ICastStateListener", (byte) 4);
        this.c = k32Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // acd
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
                    ix7 ix7Var = new ix7(k32Var);
                    parcel2.writeNoException();
                    itd.d(parcel2, ix7Var);
                    break;
                } else if (i == 2) {
                    int readInt = parcel.readInt();
                    itd.b(parcel);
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
                pfa pfaVar = (pfa) obj;
                switch (i) {
                    case 1:
                        ix7 ix7Var2 = new ix7(pfaVar);
                        parcel2.writeNoException();
                        itd.d(parcel2, ix7Var2);
                        break;
                    case 2:
                        Bundle bundle = (Bundle) itd.a(parcel, Bundle.CREATOR);
                        itd.b(parcel);
                        ((ne1) pfaVar).i(bundle);
                        parcel2.writeNoException();
                        break;
                    case 3:
                        Bundle bundle2 = (Bundle) itd.a(parcel, Bundle.CREATOR);
                        itd.b(parcel);
                        ((ne1) pfaVar).i(bundle2);
                        parcel2.writeNoException();
                        break;
                    case 4:
                        int i2 = itd.a;
                        int i3 = parcel.readInt() != 0 ? 1 : 0;
                        itd.b(parcel);
                        ne1 ne1Var = (ne1) pfaVar;
                        fld fldVar = ne1Var.e;
                        if (fldVar != null) {
                            try {
                                ukd ukdVar = (ukd) fldVar;
                                Parcel R = ukdVar.R();
                                R.writeInt(i3);
                                R.writeInt(0);
                                ukdVar.V(R, 6);
                            } catch (RemoteException e) {
                                ne1.m.a(e, "Unable to call %s on %s.", "disconnectFromDevice", fld.class.getSimpleName());
                            }
                            ne1Var.d(0);
                        }
                        parcel2.writeNoException();
                        break;
                    case 5:
                        ne1 ne1Var2 = (ne1) pfaVar;
                        n4f.e("Must be called from the main thread.");
                        kg9 kg9Var = ne1Var2.j;
                        long g = kg9Var == null ? 0L : kg9Var.g() - ne1Var2.j.a();
                        parcel2.writeNoException();
                        parcel2.writeLong(g);
                        break;
                    case 6:
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        break;
                    case 7:
                        Bundle bundle3 = (Bundle) itd.a(parcel, Bundle.CREATOR);
                        itd.b(parcel);
                        ((ne1) pfaVar).k = CastDevice.b(bundle3);
                        parcel2.writeNoException();
                        break;
                    case 8:
                        Bundle bundle4 = (Bundle) itd.a(parcel, Bundle.CREATOR);
                        itd.b(parcel);
                        ((ne1) pfaVar).k = CastDevice.b(bundle4);
                        parcel2.writeNoException();
                        break;
                    case 9:
                        Bundle bundle5 = (Bundle) itd.a(parcel, Bundle.CREATOR);
                        itd.b(parcel);
                        ne1 ne1Var3 = (ne1) pfaVar;
                        CastDevice b2 = CastDevice.b(bundle5);
                        if (b2 != null) {
                            String str = b2.d;
                            if (!b2.equals(ne1Var3.k)) {
                                Object[] objArr2 = !TextUtils.isEmpty(str) && ((castDevice2 = ne1Var3.k) == null || !TextUtils.equals(castDevice2.d, str));
                                ne1Var3.k = b2;
                                ne1.m.b("update to device (%s) with name %s", b2, true != objArr2 ? "unchanged" : "changed");
                                if (objArr2 != false && (castDevice = ne1Var3.k) != null) {
                                    gtf gtfVar = ne1Var3.h;
                                    if (gtfVar != null) {
                                        ui6 ui6Var = gtf.v;
                                        Log.i(ui6Var.a, ui6Var.d("update Cast device to %s", castDevice));
                                        gtfVar.o = castDevice;
                                        gtfVar.b();
                                    }
                                    Iterator it = new HashSet(ne1Var3.d).iterator();
                                    while (it.hasNext()) {
                                        ((ruf) it.next()).getClass();
                                    }
                                }
                            }
                        }
                        parcel2.writeNoException();
                        break;
                }
            case 2:
                dkd dkdVar = (dkd) obj;
                me1 me1Var = dkdVar.d;
                if (i == 1) {
                    String readString = parcel.readString();
                    itd.b(parcel);
                    dp5 f = new ne1(dkdVar.a, dkdVar.b, readString, dkdVar.d, dkdVar.e, new gtf(dkdVar.a, me1Var, dkdVar.e)).f();
                    parcel2.writeNoException();
                    itd.d(parcel2, f);
                    break;
                } else if (i == 2) {
                    boolean z2 = me1Var.e;
                    parcel2.writeNoException();
                    int i4 = itd.a;
                    parcel2.writeInt(z2 ? 1 : 0);
                    break;
                } else if (i == 3) {
                    String str2 = dkdVar.b;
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
                    itd.b(parcel);
                    ((wbe) obj).publishProgress(Long.valueOf(readLong), Long.valueOf(readLong2));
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
                    itd.b(parcel);
                    asd asdVar = ne1Var4.i;
                    if (asdVar != null && asdVar.G == 2) {
                        grb b3 = hrb.b();
                        b3.a = new gpd(asdVar, readString2, readString3, objArr == true ? 1 : 0);
                        b3.d = (char) 8407;
                        asdVar.e(1, b3.a()).addOnCompleteListener(new hkd((Object) this, (byte) 10));
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 2) {
                    String readString4 = parcel.readString();
                    m66 m66Var = (m66) itd.a(parcel, m66.CREATOR);
                    itd.b(parcel);
                    asd asdVar2 = ne1Var4.i;
                    if (asdVar2 != null && asdVar2.G == 2) {
                        grb b4 = hrb.b();
                        b4.a = new du9((Object) asdVar2, (Object) readString4, (Object) m66Var, (byte) 22);
                        b4.d = (char) 8406;
                        asdVar2.e(1, b4.a()).addOnCompleteListener(new egd((Object) this, (byte) 11));
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 3) {
                    String readString5 = parcel.readString();
                    itd.b(parcel);
                    asd asdVar3 = ne1Var4.i;
                    if (asdVar3 != null && asdVar3.G == 2) {
                        grb b5 = hrb.b();
                        b5.a = new dkb(asdVar3, readString5, z, (byte) 16);
                        b5.d = (char) 8409;
                        asdVar3.e(1, b5.a());
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 4) {
                    int readInt2 = parcel.readInt();
                    itd.b(parcel);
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
    public qid(ne1 ne1Var) {
        super("com.google.android.gms.cast.framework.ICastConnectionController", (byte) 4);
        this.c = ne1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qid(pfa pfaVar) {
        super("com.google.android.gms.cast.framework.ISessionProxy", (byte) 4);
        this.c = pfaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qid(dkd dkdVar) {
        super("com.google.android.gms.cast.framework.ISessionProvider", (byte) 4);
        this.c = dkdVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qid(wbe wbeVar) {
        super("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher", (byte) 4);
        this.c = wbeVar;
    }
}
