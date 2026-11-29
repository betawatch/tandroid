// default package

import android.os.BadParcelableException;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class d7d extends Binder implements IInterface {
    public final /* synthetic */ byte a;

    public d7d(String str, byte b) {
        this.a = b;
        switch (b) {
            case 2:
                attachInterface(this, str);
                break;
            case 3:
            case 5:
            case 7:
            case 10:
            case 11:
            default:
                attachInterface(this, str);
                break;
            case 4:
                attachInterface(this, str);
                break;
            case 6:
                attachInterface(this, str);
                break;
            case 8:
                attachInterface(this, str);
                break;
            case 9:
                attachInterface(this, str);
                break;
            case 12:
                attachInterface(this, str);
                break;
        }
    }

    public static void a(Parcel parcel) {
        int i = qod.a;
        int dataAvail = parcel.dataAvail();
        if (dataAvail <= 0) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(dataAvail).length() + 45);
        sb.append("Parcel data not fully consumed, unread size: ");
        sb.append(dataAvail);
        throw new BadParcelableException(sb.toString());
    }

    public abstract void P(Status status, lr5 lr5Var);

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        byte b = this.a;
        return this;
    }

    public abstract boolean b(int i, Parcel parcel, Parcel parcel2);

    public abstract boolean c(int i, Parcel parcel, Parcel parcel2);

    public boolean d(int i, Parcel parcel, Parcel parcel2) {
        return false;
    }

    public abstract boolean e(Parcel parcel, int i);

    public abstract void f(Status status, r64 r64Var);

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        boolean z;
        ip createFromParcel;
        boolean z2;
        boolean z3;
        boolean z4;
        switch (this.a) {
            case 0:
                if (i > 16777215) {
                    z = super.onTransact(i, parcel, parcel2, i2);
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                    z = false;
                }
                if (z) {
                    return true;
                }
                x8d x8dVar = (x8d) this;
                if (i == 3) {
                    Parcelable.Creator<Status> creator = Status.CREATOR;
                    int i3 = s7d.a;
                    Status createFromParcel2 = parcel.readInt() == 0 ? null : creator.createFromParcel(parcel);
                    f8d createFromParcel3 = parcel.readInt() == 0 ? null : f8d.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? ip.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail = parcel.dataAvail();
                    if (dataAvail > 0) {
                        throw new BadParcelableException(mk9.k(dataAvail, "Parcel data not fully consumed, unread size: "));
                    }
                    createFromParcel2.getClass();
                    if (!createFromParcel2.b() || createFromParcel3 == null) {
                        mi0 mi0Var = c7d.l;
                        Log.w(mi0Var.b, mi0Var.b("Failed to get verification support info. Status: " + createFromParcel2, new Object[0]));
                    } else {
                        mi0 mi0Var2 = c7d.l;
                        Log.i(mi0Var2.b, mi0Var2.b("Verification support info received.", new Object[0]));
                        mi0Var2.a("result: " + createFromParcel3, new Object[0]);
                    }
                    g3f.a(createFromParcel2, createFromParcel3, x8dVar.b);
                    return true;
                }
                if (i == 4) {
                    Parcelable.Creator<Status> creator2 = Status.CREATOR;
                    int i4 = s7d.a;
                    Status createFromParcel4 = parcel.readInt() == 0 ? null : creator2.createFromParcel(parcel);
                    x7d createFromParcel5 = parcel.readInt() == 0 ? null : x7d.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? ip.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail2 = parcel.dataAvail();
                    if (dataAvail2 > 0) {
                        throw new BadParcelableException(mk9.k(dataAvail2, "Parcel data not fully consumed, unread size: "));
                    }
                    createFromParcel4.getClass();
                    w3d.b();
                } else if (i == 5) {
                    Parcelable.Creator<Status> creator3 = Status.CREATOR;
                    int i5 = s7d.a;
                    Status createFromParcel6 = parcel.readInt() == 0 ? null : creator3.createFromParcel(parcel);
                    j8d createFromParcel7 = parcel.readInt() == 0 ? null : j8d.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? ip.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail3 = parcel.dataAvail();
                    if (dataAvail3 > 0) {
                        throw new BadParcelableException(mk9.k(dataAvail3, "Parcel data not fully consumed, unread size: "));
                    }
                    createFromParcel6.getClass();
                    w3d.b();
                }
                return false;
            case 1:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                return b(i, parcel, parcel2);
            case 2:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                return c(i, parcel, parcel2);
            case 3:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                vpd vpdVar = (vpd) this;
                if (i != 1) {
                    return false;
                }
                int readInt = parcel.readInt();
                int i6 = dhd.a;
                int dataAvail4 = parcel.dataAvail();
                if (dataAvail4 > 0) {
                    throw new BadParcelableException(mk9.k(dataAvail4, "Parcel data not fully consumed, unread size: "));
                }
                vpdVar.b.a(Integer.valueOf(readInt));
                return true;
            case 4:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                return d(i, parcel, parcel2);
            case 5:
                if (i > 16777215) {
                    z2 = super.onTransact(i, parcel, parcel2, i2);
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                    z2 = false;
                }
                if (z2) {
                    return true;
                }
                upe upeVar = (upe) this;
                switch (i) {
                    case 1:
                        upeVar.b.a((Status) kod.a(parcel, Status.CREATOR));
                        return true;
                    case 2:
                        w3d.b();
                        break;
                    case 3:
                        parcel.readLong();
                        w3d.b();
                        break;
                    case 4:
                        w3d.b();
                        break;
                    case 5:
                        parcel.readLong();
                        w3d.b();
                        break;
                    case 6:
                        w3d.b();
                        break;
                    case 7:
                        w3d.b();
                        break;
                    case 8:
                        w3d.b();
                        break;
                    case 9:
                        w3d.b();
                        break;
                }
                return false;
            case 6:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                return d(i, parcel, parcel2);
            case 7:
                if (i > 16777215) {
                    z3 = super.onTransact(i, parcel, parcel2, i2);
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                    z3 = false;
                }
                if (z3) {
                    return true;
                }
                nt5 nt5Var = (nt5) this;
                TaskCompletionSource taskCompletionSource = nt5Var.c;
                byte b = nt5Var.b;
                switch (i) {
                    case 1:
                        Status status = (Status) qod.a(parcel, Status.CREATOR);
                        y88 y88Var = (y88) qod.a(parcel, y88.CREATOR);
                        a(parcel);
                        status.getClass();
                        switch (b) {
                            case 1:
                                g3f.a(status, y88Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 2:
                        Status status2 = (Status) qod.a(parcel, Status.CREATOR);
                        a(parcel);
                        status2.getClass();
                        w3d.b();
                        break;
                    case 3:
                        Status status3 = (Status) qod.a(parcel, Status.CREATOR);
                        a(parcel);
                        status3.getClass();
                        w3d.b();
                        break;
                    case 4:
                        Status status4 = (Status) qod.a(parcel, Status.CREATOR);
                        a(parcel);
                        status4.getClass();
                        w3d.b();
                        break;
                    case 5:
                        Status status5 = (Status) qod.a(parcel, Status.CREATOR);
                        a(parcel);
                        status5.getClass();
                        w3d.b();
                        break;
                    case 6:
                        Status status6 = (Status) qod.a(parcel, Status.CREATOR);
                        a(parcel);
                        status6.getClass();
                        w3d.b();
                        break;
                    case 7:
                        Status status7 = (Status) qod.a(parcel, Status.CREATOR);
                        c23 c23Var = (c23) qod.a(parcel, c23.CREATOR);
                        a(parcel);
                        status7.getClass();
                        switch (b) {
                            case 0:
                                g3f.a(status7, c23Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 8:
                        Status status8 = (Status) qod.a(parcel, Status.CREATOR);
                        a(parcel);
                        status8.getClass();
                        w3d.b();
                        break;
                    case 9:
                        Status status9 = (Status) qod.a(parcel, Status.CREATOR);
                        a(parcel);
                        status9.getClass();
                        throw new UnsupportedOperationException();
                    case 10:
                        Status status10 = (Status) qod.a(parcel, Status.CREATOR);
                        a(parcel);
                        status10.getClass();
                        throw new UnsupportedOperationException();
                    case 11:
                        Status status11 = (Status) qod.a(parcel, Status.CREATOR);
                        a(parcel);
                        status11.getClass();
                        w3d.b();
                        break;
                    case 12:
                        Status status12 = (Status) qod.a(parcel, Status.CREATOR);
                        a(parcel);
                        status12.getClass();
                        w3d.b();
                        break;
                    case 13:
                        Status status13 = (Status) qod.a(parcel, Status.CREATOR);
                        a(parcel);
                        status13.getClass();
                        w3d.b();
                        break;
                    case 14:
                        Status status14 = (Status) qod.a(parcel, Status.CREATOR);
                        a(parcel);
                        status14.getClass();
                        w3d.b();
                        break;
                    case 15:
                        Status status15 = (Status) qod.a(parcel, Status.CREATOR);
                        a(parcel);
                        status15.getClass();
                        w3d.b();
                        break;
                }
                return false;
            case 8:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                return e(parcel, i);
            case 9:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                return d(i, parcel, parcel2);
            case 10:
            default:
                return super.onTransact(i, parcel, parcel2, i2);
            case 11:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                ehf ehfVar = (ehf) this;
                if (i == 1) {
                    ehfVar.b.a(new iff((Status) zod.a(parcel, Status.CREATOR), (ucd) zod.a(parcel, ucd.CREATOR)));
                    return true;
                }
                if (i == 2) {
                    parcel.readString();
                    w3d.b();
                } else if (i == 3) {
                    w3d.b();
                } else if (i == 4) {
                    parcel.readInt();
                    w3d.b();
                } else if (i == 6) {
                    w3d.b();
                } else if (i == 8) {
                    w3d.b();
                } else if (i == 10) {
                    parcel.readInt();
                    w3d.b();
                } else if (i == 11) {
                    w3d.b();
                } else if (i == 15) {
                    w3d.b();
                } else if (i == 16) {
                    parcel.readString();
                    parcel.readInt();
                    w3d.b();
                }
                return false;
            case 12:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                return d(i, parcel, parcel2);
            case 13:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                if (i == 1) {
                    Status status16 = (Status) yod.a(parcel, Status.CREATOR);
                    lr5 lr5Var = (lr5) yod.a(parcel, lr5.CREATOR);
                    int dataAvail5 = parcel.dataAvail();
                    if (dataAvail5 > 0) {
                        throw new BadParcelableException(mk9.k(dataAvail5, "Parcel data not fully consumed, unread size: "));
                    }
                    P(status16, lr5Var);
                    return true;
                }
                if (i != 2) {
                    return false;
                }
                Status status17 = (Status) yod.a(parcel, Status.CREATOR);
                r64 r64Var = (r64) yod.a(parcel, r64.CREATOR);
                int dataAvail6 = parcel.dataAvail();
                if (dataAvail6 > 0) {
                    throw new BadParcelableException(mk9.k(dataAvail6, "Parcel data not fully consumed, unread size: "));
                }
                f(status17, r64Var);
                return true;
            case 14:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                switch (i) {
                    case 1:
                        parcel.readInt();
                        return true;
                    case 2:
                        parcel.readInt();
                        return true;
                    case 3:
                        int readInt2 = parcel.readInt();
                        int i7 = apd.a;
                        z4 = parcel.readInt() != 0;
                        S(readInt2, z4);
                        return true;
                    case 4:
                        parcel.readInt();
                        return true;
                    case 5:
                    default:
                        return false;
                    case 6:
                        parcel.readInt();
                        int i8 = apd.a;
                        parcel.readInt();
                        return true;
                    case 7:
                        return true;
                    case 8:
                        return true;
                    case 9:
                        Status status18 = (Status) apd.a(parcel, Status.CREATOR);
                        z4 = parcel.readInt() != 0;
                        Q(status18, z4);
                        return true;
                    case 10:
                        return true;
                    case 11:
                        return true;
                    case 12:
                        return true;
                    case 13:
                        return true;
                    case 14:
                        Status status19 = (Status) apd.a(parcel, Status.CREATOR);
                        c48 c48Var = (c48) apd.a(parcel, c48.CREATOR);
                        R(status19, c48Var);
                        return true;
                    case 15:
                        return true;
                    case 16:
                        return true;
                    case 17:
                        return true;
                    case 18:
                        parcel.readInt();
                        return true;
                    case 19:
                        return true;
                }
        }
    }

    public void Q(Status status, boolean z) {
    }

    public void R(Status status, c48 c48Var) {
    }

    public void S(int i, boolean z) {
    }

    public d7d(byte b) {
        this.a = b;
        switch (b) {
            case 14:
                attachInterface(this, "com.google.android.gms.wallet.internal.IWalletServiceCallbacks");
                break;
            default:
                attachInterface(this, "com.google.android.gms.recaptchabase.internal.IRecaptchaBaseCallbacks");
                break;
        }
    }

    public /* synthetic */ d7d(byte b, boolean z) {
        this.a = b;
    }
}
