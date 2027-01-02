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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class tcg extends Binder implements IInterface {
    public final /* synthetic */ byte a;

    public tcg(String str, byte b) {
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
        int i = ytg.a;
        int dataAvail = parcel.dataAvail();
        if (dataAvail <= 0) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(dataAvail).length() + 45);
        sb.append("Parcel data not fully consumed, unread size: ");
        sb.append(dataAvail);
        throw new BadParcelableException(sb.toString());
    }

    public abstract void P(Status status, ar5 ar5Var);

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

    public abstract void f(Status status, b54 b54Var);

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        boolean z;
        wp createFromParcel;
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
                neg negVar = (neg) this;
                if (i == 3) {
                    Parcelable.Creator<Status> creator = Status.CREATOR;
                    int i3 = idg.a;
                    Status createFromParcel2 = parcel.readInt() == 0 ? null : creator.createFromParcel(parcel);
                    vdg createFromParcel3 = parcel.readInt() == 0 ? null : vdg.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? wp.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail = parcel.dataAvail();
                    if (dataAvail > 0) {
                        throw new BadParcelableException(dja.j(dataAvail, "Parcel data not fully consumed, unread size: "));
                    }
                    createFromParcel2.getClass();
                    if (!createFromParcel2.b() || createFromParcel3 == null) {
                        ej0 ej0Var = scg.l;
                        Log.w(ej0Var.b, ej0Var.b("Failed to get verification support info. Status: " + createFromParcel2, new Object[0]));
                    } else {
                        ej0 ej0Var2 = scg.l;
                        Log.i(ej0Var2.b, ej0Var2.b("Verification support info received.", new Object[0]));
                        ej0Var2.a("result: " + createFromParcel3, new Object[0]);
                    }
                    tdi.a(createFromParcel2, createFromParcel3, negVar.b);
                    return true;
                }
                if (i == 4) {
                    Parcelable.Creator<Status> creator2 = Status.CREATOR;
                    int i4 = idg.a;
                    Status createFromParcel4 = parcel.readInt() == 0 ? null : creator2.createFromParcel(parcel);
                    ndg createFromParcel5 = parcel.readInt() == 0 ? null : ndg.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? wp.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail2 = parcel.dataAvail();
                    if (dataAvail2 > 0) {
                        throw new BadParcelableException(dja.j(dataAvail2, "Parcel data not fully consumed, unread size: "));
                    }
                    createFromParcel4.getClass();
                    tag.b();
                } else if (i == 5) {
                    Parcelable.Creator<Status> creator3 = Status.CREATOR;
                    int i5 = idg.a;
                    Status createFromParcel6 = parcel.readInt() == 0 ? null : creator3.createFromParcel(parcel);
                    zdg createFromParcel7 = parcel.readInt() == 0 ? null : zdg.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? wp.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail3 = parcel.dataAvail();
                    if (dataAvail3 > 0) {
                        throw new BadParcelableException(dja.j(dataAvail3, "Parcel data not fully consumed, unread size: "));
                    }
                    createFromParcel6.getClass();
                    tag.b();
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
                dvg dvgVar = (dvg) this;
                if (i != 1) {
                    return false;
                }
                int readInt = parcel.readInt();
                int i6 = omg.a;
                int dataAvail4 = parcel.dataAvail();
                if (dataAvail4 > 0) {
                    throw new BadParcelableException(dja.j(dataAvail4, "Parcel data not fully consumed, unread size: "));
                }
                dvgVar.b.a(Integer.valueOf(readInt));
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
                wuh wuhVar = (wuh) this;
                switch (i) {
                    case 1:
                        wuhVar.b.a((Status) stg.a(parcel, Status.CREATOR));
                        return true;
                    case 2:
                        tag.b();
                        break;
                    case 3:
                        parcel.readLong();
                        tag.b();
                        break;
                    case 4:
                        tag.b();
                        break;
                    case 5:
                        parcel.readLong();
                        tag.b();
                        break;
                    case 6:
                        tag.b();
                        break;
                    case 7:
                        tag.b();
                        break;
                    case 8:
                        tag.b();
                        break;
                    case 9:
                        tag.b();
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
                kt5 kt5Var = (kt5) this;
                TaskCompletionSource taskCompletionSource = kt5Var.c;
                byte b = kt5Var.b;
                switch (i) {
                    case 1:
                        Status status = (Status) ytg.a(parcel, Status.CREATOR);
                        g98 g98Var = (g98) ytg.a(parcel, g98.CREATOR);
                        a(parcel);
                        status.getClass();
                        switch (b) {
                            case 1:
                                tdi.a(status, g98Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 2:
                        Status status2 = (Status) ytg.a(parcel, Status.CREATOR);
                        a(parcel);
                        status2.getClass();
                        tag.b();
                        break;
                    case 3:
                        Status status3 = (Status) ytg.a(parcel, Status.CREATOR);
                        a(parcel);
                        status3.getClass();
                        tag.b();
                        break;
                    case 4:
                        Status status4 = (Status) ytg.a(parcel, Status.CREATOR);
                        a(parcel);
                        status4.getClass();
                        tag.b();
                        break;
                    case 5:
                        Status status5 = (Status) ytg.a(parcel, Status.CREATOR);
                        a(parcel);
                        status5.getClass();
                        tag.b();
                        break;
                    case 6:
                        Status status6 = (Status) ytg.a(parcel, Status.CREATOR);
                        a(parcel);
                        status6.getClass();
                        tag.b();
                        break;
                    case 7:
                        Status status7 = (Status) ytg.a(parcel, Status.CREATOR);
                        d03 d03Var = (d03) ytg.a(parcel, d03.CREATOR);
                        a(parcel);
                        status7.getClass();
                        switch (b) {
                            case 0:
                                tdi.a(status7, d03Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 8:
                        Status status8 = (Status) ytg.a(parcel, Status.CREATOR);
                        a(parcel);
                        status8.getClass();
                        tag.b();
                        break;
                    case 9:
                        Status status9 = (Status) ytg.a(parcel, Status.CREATOR);
                        a(parcel);
                        status9.getClass();
                        throw new UnsupportedOperationException();
                    case 10:
                        Status status10 = (Status) ytg.a(parcel, Status.CREATOR);
                        a(parcel);
                        status10.getClass();
                        throw new UnsupportedOperationException();
                    case 11:
                        Status status11 = (Status) ytg.a(parcel, Status.CREATOR);
                        a(parcel);
                        status11.getClass();
                        tag.b();
                        break;
                    case 12:
                        Status status12 = (Status) ytg.a(parcel, Status.CREATOR);
                        a(parcel);
                        status12.getClass();
                        tag.b();
                        break;
                    case 13:
                        Status status13 = (Status) ytg.a(parcel, Status.CREATOR);
                        a(parcel);
                        status13.getClass();
                        tag.b();
                        break;
                    case 14:
                        Status status14 = (Status) ytg.a(parcel, Status.CREATOR);
                        a(parcel);
                        status14.getClass();
                        tag.b();
                        break;
                    case 15:
                        Status status15 = (Status) ytg.a(parcel, Status.CREATOR);
                        a(parcel);
                        status15.getClass();
                        tag.b();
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
                emi emiVar = (emi) this;
                if (i == 1) {
                    emiVar.b.a(new jki((Status) hug.a(parcel, Status.CREATOR), (iig) hug.a(parcel, iig.CREATOR)));
                    return true;
                }
                if (i == 2) {
                    parcel.readString();
                    tag.b();
                } else if (i == 3) {
                    tag.b();
                } else if (i == 4) {
                    parcel.readInt();
                    tag.b();
                } else if (i == 6) {
                    tag.b();
                } else if (i == 8) {
                    tag.b();
                } else if (i == 10) {
                    parcel.readInt();
                    tag.b();
                } else if (i == 11) {
                    tag.b();
                } else if (i == 15) {
                    tag.b();
                } else if (i == 16) {
                    parcel.readString();
                    parcel.readInt();
                    tag.b();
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
                    Status status16 = (Status) gug.a(parcel, Status.CREATOR);
                    ar5 ar5Var = (ar5) gug.a(parcel, ar5.CREATOR);
                    int dataAvail5 = parcel.dataAvail();
                    if (dataAvail5 > 0) {
                        throw new BadParcelableException(dja.j(dataAvail5, "Parcel data not fully consumed, unread size: "));
                    }
                    P(status16, ar5Var);
                    return true;
                }
                if (i != 2) {
                    return false;
                }
                Status status17 = (Status) gug.a(parcel, Status.CREATOR);
                b54 b54Var = (b54) gug.a(parcel, b54.CREATOR);
                int dataAvail6 = parcel.dataAvail();
                if (dataAvail6 > 0) {
                    throw new BadParcelableException(dja.j(dataAvail6, "Parcel data not fully consumed, unread size: "));
                }
                f(status17, b54Var);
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
                        int i7 = iug.a;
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
                        int i8 = iug.a;
                        parcel.readInt();
                        return true;
                    case 7:
                        return true;
                    case 8:
                        return true;
                    case 9:
                        Status status18 = (Status) iug.a(parcel, Status.CREATOR);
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
                        Status status19 = (Status) iug.a(parcel, Status.CREATOR);
                        a58 a58Var = (a58) iug.a(parcel, a58.CREATOR);
                        R(status19, a58Var);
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

    public void R(Status status, a58 a58Var) {
    }

    public void S(int i, boolean z) {
    }

    public tcg(byte b) {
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
}
