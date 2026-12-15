// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class old extends xed {
    public final /* synthetic */ byte b = 4;
    public final Object c;

    public old(p32 p32Var) {
        super("com.google.android.gms.cast.framework.ICastStateListener", (byte) 4);
        this.c = p32Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xed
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
                    kz7 kz7Var = new kz7(p32Var);
                    parcel2.writeNoException();
                    ewd.d(parcel2, kz7Var);
                    break;
                } else if (i == 2) {
                    int readInt = parcel.readInt();
                    ewd.b(parcel);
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
                dia diaVar = (dia) obj;
                switch (i) {
                    case 1:
                        kz7 kz7Var2 = new kz7(diaVar);
                        parcel2.writeNoException();
                        ewd.d(parcel2, kz7Var2);
                        break;
                    case 2:
                        Bundle bundle = (Bundle) ewd.a(parcel, Bundle.CREATOR);
                        ewd.b(parcel);
                        ((af1) diaVar).i(bundle);
                        parcel2.writeNoException();
                        break;
                    case 3:
                        Bundle bundle2 = (Bundle) ewd.a(parcel, Bundle.CREATOR);
                        ewd.b(parcel);
                        ((af1) diaVar).i(bundle2);
                        parcel2.writeNoException();
                        break;
                    case 4:
                        int i2 = ewd.a;
                        int i3 = parcel.readInt() != 0 ? 1 : 0;
                        ewd.b(parcel);
                        af1 af1Var = (af1) diaVar;
                        cod codVar = af1Var.e;
                        if (codVar != null) {
                            try {
                                rnd rndVar = (rnd) codVar;
                                Parcel R = rndVar.R();
                                R.writeInt(i3);
                                R.writeInt(0);
                                rndVar.V(R, 6);
                            } catch (RemoteException e) {
                                af1.m.a(e, "Unable to call %s on %s.", "disconnectFromDevice", cod.class.getSimpleName());
                            }
                            af1Var.d(0);
                        }
                        parcel2.writeNoException();
                        break;
                    case 5:
                        af1 af1Var2 = (af1) diaVar;
                        n7f.e("Must be called from the main thread.");
                        xi9 xi9Var = af1Var2.j;
                        long g = xi9Var == null ? 0L : xi9Var.g() - af1Var2.j.a();
                        parcel2.writeNoException();
                        parcel2.writeLong(g);
                        break;
                    case 6:
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        break;
                    case 7:
                        Bundle bundle3 = (Bundle) ewd.a(parcel, Bundle.CREATOR);
                        ewd.b(parcel);
                        ((af1) diaVar).k = CastDevice.b(bundle3);
                        parcel2.writeNoException();
                        break;
                    case 8:
                        Bundle bundle4 = (Bundle) ewd.a(parcel, Bundle.CREATOR);
                        ewd.b(parcel);
                        ((af1) diaVar).k = CastDevice.b(bundle4);
                        parcel2.writeNoException();
                        break;
                    case 9:
                        Bundle bundle5 = (Bundle) ewd.a(parcel, Bundle.CREATOR);
                        ewd.b(parcel);
                        af1 af1Var3 = (af1) diaVar;
                        CastDevice b2 = CastDevice.b(bundle5);
                        if (b2 != null) {
                            String str = b2.d;
                            if (!b2.equals(af1Var3.k)) {
                                Object[] objArr2 = !TextUtils.isEmpty(str) && ((castDevice2 = af1Var3.k) == null || !TextUtils.equals(castDevice2.d, str));
                                af1Var3.k = b2;
                                af1.m.b("update to device (%s) with name %s", b2, true != objArr2 ? "unchanged" : "changed");
                                if (objArr2 != false && (castDevice = af1Var3.k) != null) {
                                    ewf ewfVar = af1Var3.h;
                                    if (ewfVar != null) {
                                        el6 el6Var = ewf.v;
                                        Log.i(el6Var.a, el6Var.d("update Cast device to %s", castDevice));
                                        ewfVar.o = castDevice;
                                        ewfVar.b();
                                    }
                                    Iterator it = new HashSet(af1Var3.d).iterator();
                                    while (it.hasNext()) {
                                        ((oxf) it.next()).getClass();
                                    }
                                }
                            }
                        }
                        parcel2.writeNoException();
                        break;
                }
            case 2:
                bnd bndVar = (bnd) obj;
                ze1 ze1Var = bndVar.d;
                if (i == 1) {
                    String readString = parcel.readString();
                    ewd.b(parcel);
                    mr5 f = new af1(bndVar.a, bndVar.b, readString, bndVar.d, bndVar.e, new ewf(bndVar.a, ze1Var, bndVar.e)).f();
                    parcel2.writeNoException();
                    ewd.d(parcel2, f);
                    break;
                } else if (i == 2) {
                    boolean z2 = ze1Var.e;
                    parcel2.writeNoException();
                    int i4 = ewd.a;
                    parcel2.writeInt(z2 ? 1 : 0);
                    break;
                } else if (i == 3) {
                    String str2 = bndVar.b;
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
                    ewd.b(parcel);
                    ((tee) obj).publishProgress(Long.valueOf(readLong), Long.valueOf(readLong2));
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
                af1 af1Var4 = (af1) obj;
                if (i == 1) {
                    String readString2 = parcel.readString();
                    String readString3 = parcel.readString();
                    ewd.b(parcel);
                    wud wudVar = af1Var4.i;
                    if (wudVar != null && wudVar.G == 2) {
                        dub b3 = eub.b();
                        b3.a = new dsd(wudVar, readString2, readString3, objArr == true ? 1 : 0);
                        b3.d = (char) 8407;
                        wudVar.e(1, b3.a()).addOnCompleteListener(new ejd((Object) this, (byte) 12));
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 2) {
                    String readString4 = parcel.readString();
                    x86 x86Var = (x86) ewd.a(parcel, x86.CREATOR);
                    ewd.b(parcel);
                    wud wudVar2 = af1Var4.i;
                    if (wudVar2 != null && wudVar2.G == 2) {
                        dub b4 = eub.b();
                        b4.a = new en9((Object) wudVar2, readString4, (Object) x86Var, (byte) 24);
                        b4.d = (char) 8406;
                        wudVar2.e(1, b4.a()).addOnCompleteListener(new q1e(this));
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 3) {
                    String readString5 = parcel.readString();
                    ewd.b(parcel);
                    wud wudVar3 = af1Var4.i;
                    if (wudVar3 != null && wudVar3.G == 2) {
                        dub b5 = eub.b();
                        b5.a = new ugc(wudVar3, readString5, z, (byte) 14);
                        b5.d = (char) 8409;
                        wudVar3.e(1, b5.a());
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 4) {
                    int readInt2 = parcel.readInt();
                    ewd.b(parcel);
                    af1.g(af1Var4, readInt2);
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
    public old(af1 af1Var) {
        super("com.google.android.gms.cast.framework.ICastConnectionController", (byte) 4);
        this.c = af1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public old(dia diaVar) {
        super("com.google.android.gms.cast.framework.ISessionProxy", (byte) 4);
        this.c = diaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public old(bnd bndVar) {
        super("com.google.android.gms.cast.framework.ISessionProvider", (byte) 4);
        this.c = bndVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public old(tee teeVar) {
        super("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher", (byte) 4);
        this.c = teeVar;
    }
}
