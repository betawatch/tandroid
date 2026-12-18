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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class jpd extends Binder implements IInterface {
    public final /* synthetic */ byte a;

    public jpd(String str, byte b) {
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
        int i = s6e.a;
        int dataAvail = parcel.dataAvail();
        if (dataAvail <= 0) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(dataAvail).length() + 45);
        sb.append("Parcel data not fully consumed, unread size: ");
        sb.append(dataAvail);
        throw new BadParcelableException(sb.toString());
    }

    public abstract void P(Status status, x06 x06Var);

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

    public abstract void f(Status status, jb4 jb4Var);

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        boolean z;
        jp createFromParcel;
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
                drd drdVar = (drd) this;
                if (i == 3) {
                    Parcelable.Creator<Status> creator = Status.CREATOR;
                    int i3 = ypd.a;
                    Status createFromParcel2 = parcel.readInt() == 0 ? null : creator.createFromParcel(parcel);
                    lqd createFromParcel3 = parcel.readInt() == 0 ? null : lqd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? jp.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail = parcel.dataAvail();
                    if (dataAvail > 0) {
                        throw new BadParcelableException(le9.l(dataAvail, "Parcel data not fully consumed, unread size: "));
                    }
                    createFromParcel2.getClass();
                    if (!createFromParcel2.b() || createFromParcel3 == null) {
                        hj0 hj0Var = ipd.l;
                        Log.w(hj0Var.b, hj0Var.b("Failed to get verification support info. Status: " + createFromParcel2, new Object[0]));
                    } else {
                        hj0 hj0Var2 = ipd.l;
                        Log.i(hj0Var2.b, hj0Var2.b("Verification support info received.", new Object[0]));
                        hj0Var2.a("result: " + createFromParcel3, new Object[0]);
                    }
                    amf.a(createFromParcel2, createFromParcel3, drdVar.b);
                    return true;
                }
                if (i == 4) {
                    Parcelable.Creator<Status> creator2 = Status.CREATOR;
                    int i4 = ypd.a;
                    Status createFromParcel4 = parcel.readInt() == 0 ? null : creator2.createFromParcel(parcel);
                    dqd createFromParcel5 = parcel.readInt() == 0 ? null : dqd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? jp.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail2 = parcel.dataAvail();
                    if (dataAvail2 > 0) {
                        throw new BadParcelableException(le9.l(dataAvail2, "Parcel data not fully consumed, unread size: "));
                    }
                    createFromParcel4.getClass();
                    hpd.a();
                } else if (i == 5) {
                    Parcelable.Creator<Status> creator3 = Status.CREATOR;
                    int i5 = ypd.a;
                    Status createFromParcel6 = parcel.readInt() == 0 ? null : creator3.createFromParcel(parcel);
                    pqd createFromParcel7 = parcel.readInt() == 0 ? null : pqd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? jp.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail3 = parcel.dataAvail();
                    if (dataAvail3 > 0) {
                        throw new BadParcelableException(le9.l(dataAvail3, "Parcel data not fully consumed, unread size: "));
                    }
                    createFromParcel6.getClass();
                    hpd.a();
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
                x7e x7eVar = (x7e) this;
                if (i != 1) {
                    return false;
                }
                int readInt = parcel.readInt();
                int i6 = hzd.a;
                int dataAvail4 = parcel.dataAvail();
                if (dataAvail4 > 0) {
                    throw new BadParcelableException(le9.l(dataAvail4, "Parcel data not fully consumed, unread size: "));
                }
                x7eVar.b.a(Integer.valueOf(readInt));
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
                v7f v7fVar = (v7f) this;
                switch (i) {
                    case 1:
                        v7fVar.b.a((Status) m6e.a(parcel, Status.CREATOR));
                        return true;
                    case 2:
                        hpd.a();
                        break;
                    case 3:
                        parcel.readLong();
                        hpd.a();
                        break;
                    case 4:
                        hpd.a();
                        break;
                    case 5:
                        parcel.readLong();
                        hpd.a();
                        break;
                    case 6:
                        hpd.a();
                        break;
                    case 7:
                        hpd.a();
                        break;
                    case 8:
                        hpd.a();
                        break;
                    case 9:
                        hpd.a();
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
                h36 h36Var = (h36) this;
                TaskCompletionSource taskCompletionSource = h36Var.c;
                byte b = h36Var.b;
                switch (i) {
                    case 1:
                        Status status = (Status) s6e.a(parcel, Status.CREATOR);
                        yl8 yl8Var = (yl8) s6e.a(parcel, yl8.CREATOR);
                        a(parcel);
                        status.getClass();
                        switch (b) {
                            case 1:
                                amf.a(status, yl8Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 2:
                        Status status2 = (Status) s6e.a(parcel, Status.CREATOR);
                        a(parcel);
                        status2.getClass();
                        hpd.a();
                        break;
                    case 3:
                        Status status3 = (Status) s6e.a(parcel, Status.CREATOR);
                        a(parcel);
                        status3.getClass();
                        hpd.a();
                        break;
                    case 4:
                        Status status4 = (Status) s6e.a(parcel, Status.CREATOR);
                        a(parcel);
                        status4.getClass();
                        hpd.a();
                        break;
                    case 5:
                        Status status5 = (Status) s6e.a(parcel, Status.CREATOR);
                        a(parcel);
                        status5.getClass();
                        hpd.a();
                        break;
                    case 6:
                        Status status6 = (Status) s6e.a(parcel, Status.CREATOR);
                        a(parcel);
                        status6.getClass();
                        hpd.a();
                        break;
                    case 7:
                        Status status7 = (Status) s6e.a(parcel, Status.CREATOR);
                        u43 u43Var = (u43) s6e.a(parcel, u43.CREATOR);
                        a(parcel);
                        status7.getClass();
                        switch (b) {
                            case 0:
                                amf.a(status7, u43Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 8:
                        Status status8 = (Status) s6e.a(parcel, Status.CREATOR);
                        a(parcel);
                        status8.getClass();
                        hpd.a();
                        break;
                    case 9:
                        Status status9 = (Status) s6e.a(parcel, Status.CREATOR);
                        a(parcel);
                        status9.getClass();
                        throw new UnsupportedOperationException();
                    case 10:
                        Status status10 = (Status) s6e.a(parcel, Status.CREATOR);
                        a(parcel);
                        status10.getClass();
                        throw new UnsupportedOperationException();
                    case 11:
                        Status status11 = (Status) s6e.a(parcel, Status.CREATOR);
                        a(parcel);
                        status11.getClass();
                        hpd.a();
                        break;
                    case 12:
                        Status status12 = (Status) s6e.a(parcel, Status.CREATOR);
                        a(parcel);
                        status12.getClass();
                        hpd.a();
                        break;
                    case 13:
                        Status status13 = (Status) s6e.a(parcel, Status.CREATOR);
                        a(parcel);
                        status13.getClass();
                        hpd.a();
                        break;
                    case 14:
                        Status status14 = (Status) s6e.a(parcel, Status.CREATOR);
                        a(parcel);
                        status14.getClass();
                        hpd.a();
                        break;
                    case 15:
                        Status status15 = (Status) s6e.a(parcel, Status.CREATOR);
                        a(parcel);
                        status15.getClass();
                        hpd.a();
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
                ezf ezfVar = (ezf) this;
                if (i == 1) {
                    ezfVar.b.a(new ixf((Status) b7e.a(parcel, Status.CREATOR), (dvd) b7e.a(parcel, dvd.CREATOR)));
                    return true;
                }
                if (i == 2) {
                    parcel.readString();
                    hpd.a();
                } else if (i == 3) {
                    hpd.a();
                } else if (i == 4) {
                    parcel.readInt();
                    hpd.a();
                } else if (i == 6) {
                    hpd.a();
                } else if (i == 8) {
                    hpd.a();
                } else if (i == 10) {
                    parcel.readInt();
                    hpd.a();
                } else if (i == 11) {
                    hpd.a();
                } else if (i == 15) {
                    hpd.a();
                } else if (i == 16) {
                    parcel.readString();
                    parcel.readInt();
                    hpd.a();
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
                    Status status16 = (Status) a7e.a(parcel, Status.CREATOR);
                    x06 x06Var = (x06) a7e.a(parcel, x06.CREATOR);
                    int dataAvail5 = parcel.dataAvail();
                    if (dataAvail5 > 0) {
                        throw new BadParcelableException(le9.l(dataAvail5, "Parcel data not fully consumed, unread size: "));
                    }
                    P(status16, x06Var);
                    return true;
                }
                if (i != 2) {
                    return false;
                }
                Status status17 = (Status) a7e.a(parcel, Status.CREATOR);
                jb4 jb4Var = (jb4) a7e.a(parcel, jb4.CREATOR);
                int dataAvail6 = parcel.dataAvail();
                if (dataAvail6 > 0) {
                    throw new BadParcelableException(le9.l(dataAvail6, "Parcel data not fully consumed, unread size: "));
                }
                f(status17, jb4Var);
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
                        int i7 = c7e.a;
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
                        int i8 = c7e.a;
                        parcel.readInt();
                        return true;
                    case 7:
                        return true;
                    case 8:
                        return true;
                    case 9:
                        Status status18 = (Status) c7e.a(parcel, Status.CREATOR);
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
                        Status status19 = (Status) c7e.a(parcel, Status.CREATOR);
                        eh8 eh8Var = (eh8) c7e.a(parcel, eh8.CREATOR);
                        R(status19, eh8Var);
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

    public void R(Status status, eh8 eh8Var) {
    }

    public void S(int i, boolean z) {
    }

    public jpd(byte b) {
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
