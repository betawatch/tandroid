// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class pjd extends zcd {
    public final /* synthetic */ byte b = 2;
    public final Object c;

    public pjd(t32 t32Var) {
        super("com.google.android.gms.cast.framework.ICastStateListener", (byte) 4);
        this.c = t32Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // zcd
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        CastDevice castDevice;
        CastDevice castDevice2;
        byte b = this.b;
        Object obj = this.c;
        boolean z = false;
        Object[] objArr = 0;
        switch (b) {
            case 0:
                t32 t32Var = (t32) obj;
                if (i == 1) {
                    uy7 uy7Var = new uy7(t32Var);
                    parcel2.writeNoException();
                    fud.d(parcel2, uy7Var);
                    break;
                } else if (i == 2) {
                    int readInt = parcel.readInt();
                    fud.b(parcel);
                    t32Var.getClass();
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
                vga vgaVar = (vga) obj;
                switch (i) {
                    case 1:
                        uy7 uy7Var2 = new uy7(vgaVar);
                        parcel2.writeNoException();
                        fud.d(parcel2, uy7Var2);
                        break;
                    case 2:
                        Bundle bundle = (Bundle) fud.a(parcel, Bundle.CREATOR);
                        fud.b(parcel);
                        ((xe1) vgaVar).i(bundle);
                        parcel2.writeNoException();
                        break;
                    case 3:
                        Bundle bundle2 = (Bundle) fud.a(parcel, Bundle.CREATOR);
                        fud.b(parcel);
                        ((xe1) vgaVar).i(bundle2);
                        parcel2.writeNoException();
                        break;
                    case 4:
                        int i2 = fud.a;
                        int i3 = parcel.readInt() != 0 ? 1 : 0;
                        fud.b(parcel);
                        xe1 xe1Var = (xe1) vgaVar;
                        dmd dmdVar = xe1Var.e;
                        if (dmdVar != null) {
                            try {
                                sld sldVar = (sld) dmdVar;
                                Parcel R = sldVar.R();
                                R.writeInt(i3);
                                R.writeInt(0);
                                sldVar.V(R, 6);
                            } catch (RemoteException e) {
                                xe1.m.a(e, "Unable to call %s on %s.", "disconnectFromDevice", dmd.class.getSimpleName());
                            }
                            xe1Var.d(0);
                        }
                        parcel2.writeNoException();
                        break;
                    case 5:
                        xe1 xe1Var2 = (xe1) vgaVar;
                        o5f.e("Must be called from the main thread.");
                        yh9 yh9Var = xe1Var2.j;
                        long g = yh9Var == null ? 0L : yh9Var.g() - xe1Var2.j.a();
                        parcel2.writeNoException();
                        parcel2.writeLong(g);
                        break;
                    case 6:
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        break;
                    case 7:
                        Bundle bundle3 = (Bundle) fud.a(parcel, Bundle.CREATOR);
                        fud.b(parcel);
                        ((xe1) vgaVar).k = CastDevice.b(bundle3);
                        parcel2.writeNoException();
                        break;
                    case 8:
                        Bundle bundle4 = (Bundle) fud.a(parcel, Bundle.CREATOR);
                        fud.b(parcel);
                        ((xe1) vgaVar).k = CastDevice.b(bundle4);
                        parcel2.writeNoException();
                        break;
                    case 9:
                        Bundle bundle5 = (Bundle) fud.a(parcel, Bundle.CREATOR);
                        fud.b(parcel);
                        xe1 xe1Var3 = (xe1) vgaVar;
                        CastDevice b2 = CastDevice.b(bundle5);
                        if (b2 != null) {
                            String str = b2.d;
                            if (!b2.equals(xe1Var3.k)) {
                                Object[] objArr2 = !TextUtils.isEmpty(str) && ((castDevice2 = xe1Var3.k) == null || !TextUtils.equals(castDevice2.d, str));
                                xe1Var3.k = b2;
                                xe1.m.b("update to device (%s) with name %s", b2, true != objArr2 ? "unchanged" : "changed");
                                if (objArr2 != false && (castDevice = xe1Var3.k) != null) {
                                    fuf fufVar = xe1Var3.h;
                                    if (fufVar != null) {
                                        ek6 ek6Var = fuf.v;
                                        Log.i(ek6Var.a, ek6Var.d("update Cast device to %s", castDevice));
                                        fufVar.o = castDevice;
                                        fufVar.b();
                                    }
                                    Iterator it = new HashSet(xe1Var3.d).iterator();
                                    while (it.hasNext()) {
                                        ((qvf) it.next()).getClass();
                                    }
                                }
                            }
                        }
                        parcel2.writeNoException();
                        break;
                }
            case 2:
                cld cldVar = (cld) obj;
                we1 we1Var = cldVar.d;
                if (i == 1) {
                    String readString = parcel.readString();
                    fud.b(parcel);
                    nq5 f = new xe1(cldVar.a, cldVar.b, readString, cldVar.d, cldVar.e, new fuf(cldVar.a, we1Var, cldVar.e)).f();
                    parcel2.writeNoException();
                    fud.d(parcel2, f);
                    break;
                } else if (i == 2) {
                    boolean z2 = we1Var.e;
                    parcel2.writeNoException();
                    int i4 = fud.a;
                    parcel2.writeInt(z2 ? 1 : 0);
                    break;
                } else if (i == 3) {
                    String str2 = cldVar.b;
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
                    fud.b(parcel);
                    ((uce) obj).publishProgress(Long.valueOf(readLong), Long.valueOf(readLong2));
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
                xe1 xe1Var4 = (xe1) obj;
                if (i == 1) {
                    String readString2 = parcel.readString();
                    String readString3 = parcel.readString();
                    fud.b(parcel);
                    xsd xsdVar = xe1Var4.i;
                    if (xsdVar != null && xsdVar.G == 2) {
                        isb b3 = jsb.b();
                        b3.a = new eqd(xsdVar, readString2, readString3, objArr == true ? 1 : 0);
                        b3.d = (char) 8407;
                        xsdVar.e(1, b3.a()).addOnCompleteListener(new awd((Object) this, (byte) 8));
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 2) {
                    String readString4 = parcel.readString();
                    y76 y76Var = (y76) fud.a(parcel, y76.CREATOR);
                    fud.b(parcel);
                    xsd xsdVar2 = xe1Var4.i;
                    if (xsdVar2 != null && xsdVar2.G == 2) {
                        isb b4 = jsb.b();
                        b4.a = new kv9((Object) xsdVar2, (Object) readString4, (Object) y76Var, (byte) 22);
                        b4.d = (char) 8406;
                        xsdVar2.e(1, b4.a()).addOnCompleteListener(new cke(this));
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 3) {
                    String readString5 = parcel.readString();
                    fud.b(parcel);
                    xsd xsdVar3 = xe1Var4.i;
                    if (xsdVar3 != null && xsdVar3.G == 2) {
                        isb b5 = jsb.b();
                        b5.a = new vec(xsdVar3, readString5, z, (byte) 14);
                        b5.d = (char) 8409;
                        xsdVar3.e(1, b5.a());
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 4) {
                    int readInt2 = parcel.readInt();
                    fud.b(parcel);
                    xe1.g(xe1Var4, readInt2);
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
    public pjd(xe1 xe1Var) {
        super("com.google.android.gms.cast.framework.ICastConnectionController", (byte) 4);
        this.c = xe1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pjd(vga vgaVar) {
        super("com.google.android.gms.cast.framework.ISessionProxy", (byte) 4);
        this.c = vgaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pjd(cld cldVar) {
        super("com.google.android.gms.cast.framework.ISessionProvider", (byte) 4);
        this.c = cldVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pjd(uce uceVar) {
        super("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher", (byte) 4);
        this.c = uceVar;
    }
}
