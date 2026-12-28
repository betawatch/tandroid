// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class d8g extends n1g {
    public final /* synthetic */ byte b = 3;
    public final Object c;

    public d8g(zx1 zx1Var) {
        super("com.google.android.gms.cast.framework.ICastStateListener", (byte) 4);
        this.c = zx1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // n1g
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        CastDevice castDevice;
        CastDevice castDevice2;
        byte b = this.b;
        byte b2 = 3;
        Object obj = this.c;
        boolean z = false;
        Object[] objArr = 0;
        switch (b) {
            case 0:
                zx1 zx1Var = (zx1) obj;
                if (i == 1) {
                    oz7 oz7Var = new oz7(zx1Var);
                    parcel2.writeNoException();
                    pig.d(parcel2, oz7Var);
                    break;
                } else if (i == 2) {
                    int readInt = parcel.readInt();
                    pig.b(parcel);
                    zx1Var.getClass();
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
                gha ghaVar = (gha) obj;
                switch (i) {
                    case 1:
                        oz7 oz7Var2 = new oz7(ghaVar);
                        parcel2.writeNoException();
                        pig.d(parcel2, oz7Var2);
                        break;
                    case 2:
                        Bundle bundle = (Bundle) pig.a(parcel, Bundle.CREATOR);
                        pig.b(parcel);
                        ((cf1) ghaVar).i(bundle);
                        parcel2.writeNoException();
                        break;
                    case 3:
                        Bundle bundle2 = (Bundle) pig.a(parcel, Bundle.CREATOR);
                        pig.b(parcel);
                        ((cf1) ghaVar).i(bundle2);
                        parcel2.writeNoException();
                        break;
                    case 4:
                        int i2 = pig.a;
                        int i3 = parcel.readInt() != 0 ? 1 : 0;
                        pig.b(parcel);
                        cf1 cf1Var = (cf1) ghaVar;
                        oag oagVar = cf1Var.e;
                        if (oagVar != null) {
                            try {
                                dag dagVar = (dag) oagVar;
                                Parcel R = dagVar.R();
                                R.writeInt(i3);
                                R.writeInt(0);
                                dagVar.V(R, 6);
                            } catch (RemoteException e) {
                                cf1.m.a(e, "Unable to call %s on %s.", "disconnectFromDevice", oag.class.getSimpleName());
                            }
                            cf1Var.d(0);
                        }
                        parcel2.writeNoException();
                        break;
                    case 5:
                        cf1 cf1Var2 = (cf1) ghaVar;
                        dvh.e("Must be called from the main thread.");
                        ai9 ai9Var = cf1Var2.j;
                        long g = ai9Var == null ? 0L : ai9Var.g() - cf1Var2.j.a();
                        parcel2.writeNoException();
                        parcel2.writeLong(g);
                        break;
                    case 6:
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        break;
                    case 7:
                        Bundle bundle3 = (Bundle) pig.a(parcel, Bundle.CREATOR);
                        pig.b(parcel);
                        ((cf1) ghaVar).k = CastDevice.b(bundle3);
                        parcel2.writeNoException();
                        break;
                    case 8:
                        Bundle bundle4 = (Bundle) pig.a(parcel, Bundle.CREATOR);
                        pig.b(parcel);
                        ((cf1) ghaVar).k = CastDevice.b(bundle4);
                        parcel2.writeNoException();
                        break;
                    case 9:
                        Bundle bundle5 = (Bundle) pig.a(parcel, Bundle.CREATOR);
                        pig.b(parcel);
                        cf1 cf1Var3 = (cf1) ghaVar;
                        CastDevice b3 = CastDevice.b(bundle5);
                        if (b3 != null) {
                            String str = b3.d;
                            if (!b3.equals(cf1Var3.k)) {
                                Object[] objArr2 = !TextUtils.isEmpty(str) && ((castDevice2 = cf1Var3.k) == null || !TextUtils.equals(castDevice2.d, str));
                                cf1Var3.k = b3;
                                cf1.m.b("update to device (%s) with name %s", b3, true != objArr2 ? "unchanged" : "changed");
                                if (objArr2 != false && (castDevice = cf1Var3.k) != null) {
                                    kii kiiVar = cf1Var3.h;
                                    if (kiiVar != null) {
                                        el6 el6Var = kii.v;
                                        Log.i(el6Var.a, el6Var.d("update Cast device to %s", castDevice));
                                        kiiVar.o = castDevice;
                                        kiiVar.b();
                                    }
                                    Iterator it = new HashSet(cf1Var3.d).iterator();
                                    while (it.hasNext()) {
                                        ((uji) it.next()).getClass();
                                    }
                                }
                            }
                        }
                        parcel2.writeNoException();
                        break;
                }
            case 2:
                n9g n9gVar = (n9g) obj;
                bf1 bf1Var = n9gVar.d;
                if (i == 1) {
                    String readString = parcel.readString();
                    pig.b(parcel);
                    nr5 f = new cf1(n9gVar.a, n9gVar.b, readString, n9gVar.d, n9gVar.e, new kii(n9gVar.a, bf1Var, n9gVar.e)).f();
                    parcel2.writeNoException();
                    pig.d(parcel2, f);
                    break;
                } else if (i == 2) {
                    boolean z2 = bf1Var.e;
                    parcel2.writeNoException();
                    int i4 = pig.a;
                    parcel2.writeInt(z2 ? 1 : 0);
                    break;
                } else if (i == 3) {
                    String str2 = n9gVar.b;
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
                    pig.b(parcel);
                    ((c1h) obj).publishProgress(Long.valueOf(readLong), Long.valueOf(readLong2));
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
                cf1 cf1Var4 = (cf1) obj;
                byte b4 = 25;
                if (i == 1) {
                    String readString2 = parcel.readString();
                    String readString3 = parcel.readString();
                    pig.b(parcel);
                    ghg ghgVar = cf1Var4.i;
                    if (ghgVar != null && ghgVar.G == 2) {
                        xee b5 = yee.b();
                        b5.a = new neg(ghgVar, readString2, readString3, objArr == true ? 1 : 0);
                        b5.d = (char) 8407;
                        ghgVar.e(1, b5.a()).addOnCompleteListener(new x6b(this, b4));
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 2) {
                    String readString4 = parcel.readString();
                    a96 a96Var = (a96) pig.a(parcel, a96.CREATOR);
                    pig.b(parcel);
                    ghg ghgVar2 = cf1Var4.i;
                    if (ghgVar2 != null && ghgVar2.G == 2) {
                        xee b6 = yee.b();
                        b6.a = new y7g(b2, ghgVar2, a96Var, readString4);
                        b6.d = (char) 8406;
                        ghgVar2.e(1, b6.a()).addOnCompleteListener(new zfg(this));
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 3) {
                    String readString5 = parcel.readString();
                    pig.b(parcel);
                    ghg ghgVar3 = cf1Var4.i;
                    if (ghgVar3 != null && ghgVar3.G == 2) {
                        xee b7 = yee.b();
                        b7.a = new cj9(ghgVar3, readString5, z, b4);
                        b7.d = (char) 8409;
                        ghgVar3.e(1, b7.a());
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 4) {
                    int readInt2 = parcel.readInt();
                    pig.b(parcel);
                    cf1.g(cf1Var4, readInt2);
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
    public d8g(cf1 cf1Var) {
        super("com.google.android.gms.cast.framework.ICastConnectionController", (byte) 4);
        this.c = cf1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d8g(gha ghaVar) {
        super("com.google.android.gms.cast.framework.ISessionProxy", (byte) 4);
        this.c = ghaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d8g(n9g n9gVar) {
        super("com.google.android.gms.cast.framework.ISessionProvider", (byte) 4);
        this.c = n9gVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d8g(c1h c1hVar) {
        super("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher", (byte) 4);
        this.c = c1hVar;
    }
}
