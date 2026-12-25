// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class gxd extends oqd {
    public final /* synthetic */ byte b = 3;
    public final Object c;

    public gxd(zz1 zz1Var) {
        super("com.google.android.gms.cast.framework.ICastStateListener", (byte) 4);
        this.c = zz1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // oqd
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        CastDevice castDevice;
        CastDevice castDevice2;
        byte b = this.b;
        Object obj = this.c;
        byte b2 = 0;
        switch (b) {
            case 0:
                zz1 zz1Var = (zz1) obj;
                if (i == 1) {
                    m68 m68Var = new m68(zz1Var);
                    parcel2.writeNoException();
                    r7e.d(parcel2, m68Var);
                    break;
                } else if (i == 2) {
                    int readInt = parcel.readInt();
                    r7e.b(parcel);
                    zz1Var.getClass();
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
                rqa rqaVar = (rqa) obj;
                switch (i) {
                    case 1:
                        m68 m68Var2 = new m68(rqaVar);
                        parcel2.writeNoException();
                        r7e.d(parcel2, m68Var2);
                        break;
                    case 2:
                        Bundle bundle = (Bundle) r7e.a(parcel, Bundle.CREATOR);
                        r7e.b(parcel);
                        ((pg1) rqaVar).i(bundle);
                        parcel2.writeNoException();
                        break;
                    case 3:
                        Bundle bundle2 = (Bundle) r7e.a(parcel, Bundle.CREATOR);
                        r7e.b(parcel);
                        ((pg1) rqaVar).i(bundle2);
                        parcel2.writeNoException();
                        break;
                    case 4:
                        int i2 = r7e.a;
                        int i3 = parcel.readInt() != 0 ? 1 : 0;
                        r7e.b(parcel);
                        pg1 pg1Var = (pg1) rqaVar;
                        rzd rzdVar = pg1Var.e;
                        if (rzdVar != null) {
                            try {
                                gzd gzdVar = (gzd) rzdVar;
                                Parcel R = gzdVar.R();
                                R.writeInt(i3);
                                R.writeInt(0);
                                gzdVar.V(R, 6);
                            } catch (RemoteException e) {
                                pg1.m.a(e, "Unable to call %s on %s.", "disconnectFromDevice", rzd.class.getSimpleName());
                            }
                            pg1Var.d(0);
                        }
                        parcel2.writeNoException();
                        break;
                    case 5:
                        pg1 pg1Var2 = (pg1) rqaVar;
                        rjf.e("Must be called from the main thread.");
                        lq9 lq9Var = pg1Var2.j;
                        long g = lq9Var == null ? 0L : lq9Var.g() - pg1Var2.j.a();
                        parcel2.writeNoException();
                        parcel2.writeLong(g);
                        break;
                    case 6:
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        break;
                    case 7:
                        Bundle bundle3 = (Bundle) r7e.a(parcel, Bundle.CREATOR);
                        r7e.b(parcel);
                        ((pg1) rqaVar).k = CastDevice.b(bundle3);
                        parcel2.writeNoException();
                        break;
                    case 8:
                        Bundle bundle4 = (Bundle) r7e.a(parcel, Bundle.CREATOR);
                        r7e.b(parcel);
                        ((pg1) rqaVar).k = CastDevice.b(bundle4);
                        parcel2.writeNoException();
                        break;
                    case 9:
                        Bundle bundle5 = (Bundle) r7e.a(parcel, Bundle.CREATOR);
                        r7e.b(parcel);
                        pg1 pg1Var3 = (pg1) rqaVar;
                        CastDevice b3 = CastDevice.b(bundle5);
                        if (b3 != null) {
                            String str = b3.d;
                            if (!b3.equals(pg1Var3.k)) {
                                Object[] objArr = !TextUtils.isEmpty(str) && ((castDevice2 = pg1Var3.k) == null || !TextUtils.equals(castDevice2.d, str));
                                pg1Var3.k = b3;
                                pg1.m.b("update to device (%s) with name %s", b3, true != objArr ? "unchanged" : "changed");
                                if (objArr != false && (castDevice = pg1Var3.k) != null) {
                                    n7g n7gVar = pg1Var3.h;
                                    if (n7gVar != null) {
                                        pr6 pr6Var = n7g.v;
                                        Log.i(pr6Var.a, pr6Var.d("update Cast device to %s", castDevice));
                                        n7gVar.o = castDevice;
                                        n7gVar.b();
                                    }
                                    Iterator it = new HashSet(pg1Var3.d).iterator();
                                    while (it.hasNext()) {
                                        ((x8g) it.next()).getClass();
                                    }
                                }
                            }
                        }
                        parcel2.writeNoException();
                        break;
                }
            case 2:
                qyd qydVar = (qyd) obj;
                og1 og1Var = qydVar.d;
                if (i == 1) {
                    String readString = parcel.readString();
                    r7e.b(parcel);
                    hx5 f = new pg1(qydVar.a, qydVar.b, readString, qydVar.d, qydVar.e, new n7g(qydVar.a, og1Var, qydVar.e)).f();
                    parcel2.writeNoException();
                    r7e.d(parcel2, f);
                    break;
                } else if (i == 2) {
                    boolean z = og1Var.e;
                    parcel2.writeNoException();
                    int i4 = r7e.a;
                    parcel2.writeInt(z ? 1 : 0);
                    break;
                } else if (i == 3) {
                    String str2 = qydVar.b;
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
                    r7e.b(parcel);
                    ((fqe) obj).publishProgress(Long.valueOf(readLong), Long.valueOf(readLong2));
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
                pg1 pg1Var4 = (pg1) obj;
                if (i == 1) {
                    String readString2 = parcel.readString();
                    String readString3 = parcel.readString();
                    r7e.b(parcel);
                    i6e i6eVar = pg1Var4.i;
                    if (i6eVar != null && i6eVar.G == 2) {
                        z2c b4 = a3c.b();
                        b4.a = new p3e(i6eVar, readString2, readString3, b2);
                        b4.d = (char) 8407;
                        i6eVar.e(1, b4.a()).addOnCompleteListener(new awd((Object) this, (byte) 11));
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 2) {
                    String readString4 = parcel.readString();
                    hf6 hf6Var = (hf6) r7e.a(parcel, hf6.CREATOR);
                    r7e.b(parcel);
                    i6e i6eVar2 = pg1Var4.i;
                    if (i6eVar2 != null && i6eVar2.G == 2) {
                        z2c b5 = a3c.b();
                        b5.a = new xg8(i6eVar2, readString4, hf6Var, false, (byte) 28);
                        b5.d = (char) 8406;
                        i6eVar2.e(1, b5.a()).addOnCompleteListener(new kkd((Object) this, (byte) 13));
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 3) {
                    String readString5 = parcel.readString();
                    r7e.b(parcel);
                    i6e i6eVar3 = pg1Var4.i;
                    if (i6eVar3 != null && i6eVar3.G == 2) {
                        z2c b6 = a3c.b();
                        b6.a = new t7b(i6eVar3, readString5, (byte) 19);
                        b6.d = (char) 8409;
                        i6eVar3.e(1, b6.a());
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 4) {
                    int readInt2 = parcel.readInt();
                    r7e.b(parcel);
                    pg1.g(pg1Var4, readInt2);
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
    public gxd(pg1 pg1Var) {
        super("com.google.android.gms.cast.framework.ICastConnectionController", (byte) 4);
        this.c = pg1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gxd(rqa rqaVar) {
        super("com.google.android.gms.cast.framework.ISessionProxy", (byte) 4);
        this.c = rqaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gxd(qyd qydVar) {
        super("com.google.android.gms.cast.framework.ISessionProvider", (byte) 4);
        this.c = qydVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gxd(fqe fqeVar) {
        super("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher", (byte) 4);
        this.c = fqeVar;
    }
}
