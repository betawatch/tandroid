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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class acd extends Binder implements IInterface {
    public final /* synthetic */ byte a;

    public acd(String str, byte b) {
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
        int i = ptd.a;
        int dataAvail = parcel.dataAvail();
        if (dataAvail <= 0) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(dataAvail).length() + 45);
        sb.append("Parcel data not fully consumed, unread size: ");
        sb.append(dataAvail);
        throw new BadParcelableException(sb.toString());
    }

    public abstract void P(Status status, st5 st5Var);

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

    public abstract void f(Status status, o74 o74Var);

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        boolean z;
        vo createFromParcel;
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
                udd uddVar = (udd) this;
                if (i == 3) {
                    Parcelable.Creator<Status> creator = Status.CREATOR;
                    int i3 = pcd.a;
                    Status createFromParcel2 = parcel.readInt() == 0 ? null : creator.createFromParcel(parcel);
                    cdd createFromParcel3 = parcel.readInt() == 0 ? null : cdd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? vo.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail = parcel.dataAvail();
                    if (dataAvail > 0) {
                        throw new BadParcelableException(io9.j(dataAvail, "Parcel data not fully consumed, unread size: "));
                    }
                    createFromParcel2.getClass();
                    if (!createFromParcel2.b() || createFromParcel3 == null) {
                        ki0 ki0Var = zbd.l;
                        Log.w(ki0Var.b, ki0Var.b("Failed to get verification support info. Status: " + createFromParcel2, new Object[0]));
                    } else {
                        ki0 ki0Var2 = zbd.l;
                        Log.i(ki0Var2.b, ki0Var2.b("Verification support info received.", new Object[0]));
                        ki0Var2.a("result: " + createFromParcel3, new Object[0]);
                    }
                    i8f.a(createFromParcel2, createFromParcel3, uddVar.b);
                    return true;
                }
                if (i == 4) {
                    Parcelable.Creator<Status> creator2 = Status.CREATOR;
                    int i4 = pcd.a;
                    Status createFromParcel4 = parcel.readInt() == 0 ? null : creator2.createFromParcel(parcel);
                    ucd createFromParcel5 = parcel.readInt() == 0 ? null : ucd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? vo.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail2 = parcel.dataAvail();
                    if (dataAvail2 > 0) {
                        throw new BadParcelableException(io9.j(dataAvail2, "Parcel data not fully consumed, unread size: "));
                    }
                    createFromParcel4.getClass();
                    b8d.b();
                } else if (i == 5) {
                    Parcelable.Creator<Status> creator3 = Status.CREATOR;
                    int i5 = pcd.a;
                    Status createFromParcel6 = parcel.readInt() == 0 ? null : creator3.createFromParcel(parcel);
                    gdd createFromParcel7 = parcel.readInt() == 0 ? null : gdd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? vo.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail3 = parcel.dataAvail();
                    if (dataAvail3 > 0) {
                        throw new BadParcelableException(io9.j(dataAvail3, "Parcel data not fully consumed, unread size: "));
                    }
                    createFromParcel6.getClass();
                    b8d.b();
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
                uud uudVar = (uud) this;
                if (i != 1) {
                    return false;
                }
                int readInt = parcel.readInt();
                int i6 = cmd.a;
                int dataAvail4 = parcel.dataAvail();
                if (dataAvail4 > 0) {
                    throw new BadParcelableException(io9.j(dataAvail4, "Parcel data not fully consumed, unread size: "));
                }
                uudVar.b.a(Integer.valueOf(readInt));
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
                rue rueVar = (rue) this;
                switch (i) {
                    case 1:
                        rueVar.b.a((Status) jtd.a(parcel, Status.CREATOR));
                        return true;
                    case 2:
                        b8d.b();
                        break;
                    case 3:
                        parcel.readLong();
                        b8d.b();
                        break;
                    case 4:
                        b8d.b();
                        break;
                    case 5:
                        parcel.readLong();
                        b8d.b();
                        break;
                    case 6:
                        b8d.b();
                        break;
                    case 7:
                        b8d.b();
                        break;
                    case 8:
                        b8d.b();
                        break;
                    case 9:
                        b8d.b();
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
                wv5 wv5Var = (wv5) this;
                TaskCompletionSource taskCompletionSource = wv5Var.c;
                byte b = wv5Var.b;
                switch (i) {
                    case 1:
                        Status status = (Status) ptd.a(parcel, Status.CREATOR);
                        xc8 xc8Var = (xc8) ptd.a(parcel, xc8.CREATOR);
                        a(parcel);
                        status.getClass();
                        switch (b) {
                            case 1:
                                i8f.a(status, xc8Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 2:
                        Status status2 = (Status) ptd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status2.getClass();
                        b8d.b();
                        break;
                    case 3:
                        Status status3 = (Status) ptd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status3.getClass();
                        b8d.b();
                        break;
                    case 4:
                        Status status4 = (Status) ptd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status4.getClass();
                        b8d.b();
                        break;
                    case 5:
                        Status status5 = (Status) ptd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status5.getClass();
                        b8d.b();
                        break;
                    case 6:
                        Status status6 = (Status) ptd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status6.getClass();
                        b8d.b();
                        break;
                    case 7:
                        Status status7 = (Status) ptd.a(parcel, Status.CREATOR);
                        t23 t23Var = (t23) ptd.a(parcel, t23.CREATOR);
                        a(parcel);
                        status7.getClass();
                        switch (b) {
                            case 0:
                                i8f.a(status7, t23Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 8:
                        Status status8 = (Status) ptd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status8.getClass();
                        b8d.b();
                        break;
                    case 9:
                        Status status9 = (Status) ptd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status9.getClass();
                        throw new UnsupportedOperationException();
                    case 10:
                        Status status10 = (Status) ptd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status10.getClass();
                        throw new UnsupportedOperationException();
                    case 11:
                        Status status11 = (Status) ptd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status11.getClass();
                        b8d.b();
                        break;
                    case 12:
                        Status status12 = (Status) ptd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status12.getClass();
                        b8d.b();
                        break;
                    case 13:
                        Status status13 = (Status) ptd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status13.getClass();
                        b8d.b();
                        break;
                    case 14:
                        Status status14 = (Status) ptd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status14.getClass();
                        b8d.b();
                        break;
                    case 15:
                        Status status15 = (Status) ptd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status15.getClass();
                        b8d.b();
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
                bmf bmfVar = (bmf) this;
                if (i == 1) {
                    bmfVar.b.a(new fkf((Status) ytd.a(parcel, Status.CREATOR), (rhd) ytd.a(parcel, rhd.CREATOR)));
                    return true;
                }
                if (i == 2) {
                    parcel.readString();
                    b8d.b();
                } else if (i == 3) {
                    b8d.b();
                } else if (i == 4) {
                    parcel.readInt();
                    b8d.b();
                } else if (i == 6) {
                    b8d.b();
                } else if (i == 8) {
                    b8d.b();
                } else if (i == 10) {
                    parcel.readInt();
                    b8d.b();
                } else if (i == 11) {
                    b8d.b();
                } else if (i == 15) {
                    b8d.b();
                } else if (i == 16) {
                    parcel.readString();
                    parcel.readInt();
                    b8d.b();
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
                    Status status16 = (Status) xtd.a(parcel, Status.CREATOR);
                    st5 st5Var = (st5) xtd.a(parcel, st5.CREATOR);
                    int dataAvail5 = parcel.dataAvail();
                    if (dataAvail5 > 0) {
                        throw new BadParcelableException(io9.j(dataAvail5, "Parcel data not fully consumed, unread size: "));
                    }
                    P(status16, st5Var);
                    return true;
                }
                if (i != 2) {
                    return false;
                }
                Status status17 = (Status) xtd.a(parcel, Status.CREATOR);
                o74 o74Var = (o74) xtd.a(parcel, o74.CREATOR);
                int dataAvail6 = parcel.dataAvail();
                if (dataAvail6 > 0) {
                    throw new BadParcelableException(io9.j(dataAvail6, "Parcel data not fully consumed, unread size: "));
                }
                f(status17, o74Var);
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
                        int i7 = ztd.a;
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
                        int i8 = ztd.a;
                        parcel.readInt();
                        return true;
                    case 7:
                        return true;
                    case 8:
                        return true;
                    case 9:
                        Status status18 = (Status) ztd.a(parcel, Status.CREATOR);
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
                        Status status19 = (Status) ztd.a(parcel, Status.CREATOR);
                        d88 d88Var = (d88) ztd.a(parcel, d88.CREATOR);
                        R(status19, d88Var);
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

    public void R(Status status, d88 d88Var) {
    }

    public void S(int i, boolean z) {
    }

    public acd(byte b) {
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
