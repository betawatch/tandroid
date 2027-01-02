// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class gjg extends tcg {
    public final /* synthetic */ byte b = 3;
    public final Object c;

    public gjg(nw1 nw1Var) {
        super("com.google.android.gms.cast.framework.ICastStateListener", (byte) 4);
        this.c = nw1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // tcg
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        CastDevice castDevice;
        CastDevice castDevice2;
        byte b = this.b;
        Object obj = this.c;
        boolean z = false;
        Object[] objArr = 0;
        switch (b) {
            case 0:
                nw1 nw1Var = (nw1) obj;
                if (i == 1) {
                    xt7 xt7Var = new xt7(nw1Var);
                    parcel2.writeNoException();
                    rtg.d(parcel2, xt7Var);
                    break;
                } else if (i == 2) {
                    int readInt = parcel.readInt();
                    rtg.b(parcel);
                    nw1Var.getClass();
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
                g8a g8aVar = (g8a) obj;
                switch (i) {
                    case 1:
                        xt7 xt7Var2 = new xt7(g8aVar);
                        parcel2.writeNoException();
                        rtg.d(parcel2, xt7Var2);
                        break;
                    case 2:
                        Bundle bundle = (Bundle) rtg.a(parcel, Bundle.CREATOR);
                        rtg.b(parcel);
                        ((ie1) g8aVar).i(bundle);
                        parcel2.writeNoException();
                        break;
                    case 3:
                        Bundle bundle2 = (Bundle) rtg.a(parcel, Bundle.CREATOR);
                        rtg.b(parcel);
                        ((ie1) g8aVar).i(bundle2);
                        parcel2.writeNoException();
                        break;
                    case 4:
                        int i2 = rtg.a;
                        int i3 = parcel.readInt() != 0 ? 1 : 0;
                        rtg.b(parcel);
                        ie1 ie1Var = (ie1) g8aVar;
                        rlg rlgVar = ie1Var.e;
                        if (rlgVar != null) {
                            try {
                                glg glgVar = (glg) rlgVar;
                                Parcel R = glgVar.R();
                                R.writeInt(i3);
                                R.writeInt(0);
                                glgVar.V(R, 6);
                            } catch (RemoteException e) {
                                ie1.m.a(e, "Unable to call %s on %s.", "disconnectFromDevice", rlg.class.getSimpleName());
                            }
                            ie1Var.d(0);
                        }
                        parcel2.writeNoException();
                        break;
                    case 5:
                        ie1 ie1Var2 = (ie1) g8aVar;
                        c7i.e("Must be called from the main thread.");
                        pa9 pa9Var = ie1Var2.j;
                        long g = pa9Var == null ? 0L : pa9Var.g() - ie1Var2.j.a();
                        parcel2.writeNoException();
                        parcel2.writeLong(g);
                        break;
                    case 6:
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        break;
                    case 7:
                        Bundle bundle3 = (Bundle) rtg.a(parcel, Bundle.CREATOR);
                        rtg.b(parcel);
                        ((ie1) g8aVar).k = CastDevice.b(bundle3);
                        parcel2.writeNoException();
                        break;
                    case 8:
                        Bundle bundle4 = (Bundle) rtg.a(parcel, Bundle.CREATOR);
                        rtg.b(parcel);
                        ((ie1) g8aVar).k = CastDevice.b(bundle4);
                        parcel2.writeNoException();
                        break;
                    case 9:
                        Bundle bundle5 = (Bundle) rtg.a(parcel, Bundle.CREATOR);
                        rtg.b(parcel);
                        ie1 ie1Var3 = (ie1) g8aVar;
                        CastDevice b2 = CastDevice.b(bundle5);
                        if (b2 != null) {
                            String str = b2.d;
                            if (!b2.equals(ie1Var3.k)) {
                                Object[] objArr2 = !TextUtils.isEmpty(str) && ((castDevice2 = ie1Var3.k) == null || !TextUtils.equals(castDevice2.d, str));
                                ie1Var3.k = b2;
                                ie1.m.b("update to device (%s) with name %s", b2, true != objArr2 ? "unchanged" : "changed");
                                if (objArr2 != false && (castDevice = ie1Var3.k) != null) {
                                    iti itiVar = ie1Var3.h;
                                    if (itiVar != null) {
                                        dg6 dg6Var = iti.v;
                                        Log.i(dg6Var.a, dg6Var.d("update Cast device to %s", castDevice));
                                        itiVar.o = castDevice;
                                        itiVar.b();
                                    }
                                    Iterator it = new HashSet(ie1Var3.d).iterator();
                                    while (it.hasNext()) {
                                        ((sui) it.next()).getClass();
                                    }
                                }
                            }
                        }
                        parcel2.writeNoException();
                        break;
                }
            case 2:
                qkg qkgVar = (qkg) obj;
                he1 he1Var = qkgVar.d;
                if (i == 1) {
                    String readString = parcel.readString();
                    rtg.b(parcel);
                    lm5 f = new ie1(qkgVar.a, qkgVar.b, readString, qkgVar.d, qkgVar.e, new iti(qkgVar.a, he1Var, qkgVar.e)).f();
                    parcel2.writeNoException();
                    rtg.d(parcel2, f);
                    break;
                } else if (i == 2) {
                    boolean z2 = he1Var.e;
                    parcel2.writeNoException();
                    int i4 = rtg.a;
                    parcel2.writeInt(z2 ? 1 : 0);
                    break;
                } else if (i == 3) {
                    String str2 = qkgVar.b;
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
                    rtg.b(parcel);
                    ((dch) obj).publishProgress(Long.valueOf(readLong), Long.valueOf(readLong2));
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
                ie1 ie1Var4 = (ie1) obj;
                if (i == 1) {
                    String readString2 = parcel.readString();
                    String readString3 = parcel.readString();
                    rtg.b(parcel);
                    isg isgVar = ie1Var4.i;
                    if (isgVar != null && isgVar.G == 2) {
                        bre b3 = cre.b();
                        b3.a = new rpg(isgVar, readString2, readString3, objArr == true ? 1 : 0);
                        b3.d = (char) 8407;
                        isgVar.e(1, b3.a()).addOnCompleteListener(new abb((Object) this, (byte) 23));
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 2) {
                    String readString4 = parcel.readString();
                    o36 o36Var = (o36) rtg.a(parcel, o36.CREATOR);
                    rtg.b(parcel);
                    isg isgVar2 = ie1Var4.i;
                    if (isgVar2 != null && isgVar2.G == 2) {
                        bre b4 = cre.b();
                        b4.a = new mlf((byte) 10, (Object) isgVar2, (Object) o36Var, readString4);
                        b4.d = (char) 8406;
                        isgVar2.e(1, b4.a()).addOnCompleteListener(new pcb(this, (byte) 19));
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 3) {
                    String readString5 = parcel.readString();
                    rtg.b(parcel);
                    isg isgVar3 = ie1Var4.i;
                    if (isgVar3 != null && isgVar3.G == 2) {
                        bre b5 = cre.b();
                        b5.a = new ubg(isgVar3, readString5, z, (byte) 9);
                        b5.d = (char) 8409;
                        isgVar3.e(1, b5.a());
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 4) {
                    int readInt2 = parcel.readInt();
                    rtg.b(parcel);
                    ie1.g(ie1Var4, readInt2);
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
    public gjg(ie1 ie1Var) {
        super("com.google.android.gms.cast.framework.ICastConnectionController", (byte) 4);
        this.c = ie1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gjg(g8a g8aVar) {
        super("com.google.android.gms.cast.framework.ISessionProxy", (byte) 4);
        this.c = g8aVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gjg(qkg qkgVar) {
        super("com.google.android.gms.cast.framework.ISessionProvider", (byte) 4);
        this.c = qkgVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gjg(dch dchVar) {
        super("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher", (byte) 4);
        this.c = dchVar;
    }
}
