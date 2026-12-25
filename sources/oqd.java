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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class oqd extends Binder implements IInterface {
    public final /* synthetic */ byte a;

    public oqd(String str, byte b) {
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
        int i = y7e.a;
        int dataAvail = parcel.dataAvail();
        if (dataAvail <= 0) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(dataAvail).length() + 45);
        sb.append("Parcel data not fully consumed, unread size: ");
        sb.append(dataAvail);
        throw new BadParcelableException(sb.toString());
    }

    public abstract void P(Status status, a26 a26Var);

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

    public abstract void f(Status status, nc4 nc4Var);

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        boolean z;
        jq createFromParcel;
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
                isd isdVar = (isd) this;
                if (i == 3) {
                    Parcelable.Creator<Status> creator = Status.CREATOR;
                    int i3 = drd.a;
                    Status createFromParcel2 = parcel.readInt() == 0 ? null : creator.createFromParcel(parcel);
                    qrd createFromParcel3 = parcel.readInt() == 0 ? null : qrd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? jq.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail = parcel.dataAvail();
                    if (dataAvail > 0) {
                        throw new BadParcelableException(bxb.i(dataAvail, "Parcel data not fully consumed, unread size: "));
                    }
                    createFromParcel2.getClass();
                    if (!createFromParcel2.b() || createFromParcel3 == null) {
                        hk0 hk0Var = nqd.l;
                        Log.w(hk0Var.b, hk0Var.b("Failed to get verification support info. Status: " + createFromParcel2, new Object[0]));
                    } else {
                        hk0 hk0Var2 = nqd.l;
                        Log.i(hk0Var2.b, hk0Var2.b("Verification support info received.", new Object[0]));
                        hk0Var2.a("result: " + createFromParcel3, new Object[0]);
                    }
                    fnf.a(createFromParcel2, createFromParcel3, isdVar.b);
                    return true;
                }
                if (i == 4) {
                    Parcelable.Creator<Status> creator2 = Status.CREATOR;
                    int i4 = drd.a;
                    Status createFromParcel4 = parcel.readInt() == 0 ? null : creator2.createFromParcel(parcel);
                    ird createFromParcel5 = parcel.readInt() == 0 ? null : ird.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? jq.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail2 = parcel.dataAvail();
                    if (dataAvail2 > 0) {
                        throw new BadParcelableException(bxb.i(dataAvail2, "Parcel data not fully consumed, unread size: "));
                    }
                    createFromParcel4.getClass();
                    pod.b();
                } else if (i == 5) {
                    Parcelable.Creator<Status> creator3 = Status.CREATOR;
                    int i5 = drd.a;
                    Status createFromParcel6 = parcel.readInt() == 0 ? null : creator3.createFromParcel(parcel);
                    urd createFromParcel7 = parcel.readInt() == 0 ? null : urd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? jq.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail3 = parcel.dataAvail();
                    if (dataAvail3 > 0) {
                        throw new BadParcelableException(bxb.i(dataAvail3, "Parcel data not fully consumed, unread size: "));
                    }
                    createFromParcel6.getClass();
                    pod.b();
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
                d9e d9eVar = (d9e) this;
                if (i != 1) {
                    return false;
                }
                int readInt = parcel.readInt();
                int i6 = m0e.a;
                int dataAvail4 = parcel.dataAvail();
                if (dataAvail4 > 0) {
                    throw new BadParcelableException(bxb.i(dataAvail4, "Parcel data not fully consumed, unread size: "));
                }
                d9eVar.b.a(Integer.valueOf(readInt));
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
                z8f z8fVar = (z8f) this;
                switch (i) {
                    case 1:
                        z8fVar.b.a((Status) s7e.a(parcel, Status.CREATOR));
                        return true;
                    case 2:
                        pod.b();
                        break;
                    case 3:
                        parcel.readLong();
                        pod.b();
                        break;
                    case 4:
                        pod.b();
                        break;
                    case 5:
                        parcel.readLong();
                        pod.b();
                        break;
                    case 6:
                        pod.b();
                        break;
                    case 7:
                        pod.b();
                        break;
                    case 8:
                        pod.b();
                        break;
                    case 9:
                        pod.b();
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
                l46 l46Var = (l46) this;
                TaskCompletionSource taskCompletionSource = l46Var.c;
                byte b = l46Var.b;
                switch (i) {
                    case 1:
                        Status status = (Status) y7e.a(parcel, Status.CREATOR);
                        km8 km8Var = (km8) y7e.a(parcel, km8.CREATOR);
                        a(parcel);
                        status.getClass();
                        switch (b) {
                            case 1:
                                fnf.a(status, km8Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 2:
                        Status status2 = (Status) y7e.a(parcel, Status.CREATOR);
                        a(parcel);
                        status2.getClass();
                        pod.b();
                        break;
                    case 3:
                        Status status3 = (Status) y7e.a(parcel, Status.CREATOR);
                        a(parcel);
                        status3.getClass();
                        pod.b();
                        break;
                    case 4:
                        Status status4 = (Status) y7e.a(parcel, Status.CREATOR);
                        a(parcel);
                        status4.getClass();
                        pod.b();
                        break;
                    case 5:
                        Status status5 = (Status) y7e.a(parcel, Status.CREATOR);
                        a(parcel);
                        status5.getClass();
                        pod.b();
                        break;
                    case 6:
                        Status status6 = (Status) y7e.a(parcel, Status.CREATOR);
                        a(parcel);
                        status6.getClass();
                        pod.b();
                        break;
                    case 7:
                        Status status7 = (Status) y7e.a(parcel, Status.CREATOR);
                        u53 u53Var = (u53) y7e.a(parcel, u53.CREATOR);
                        a(parcel);
                        status7.getClass();
                        switch (b) {
                            case 0:
                                fnf.a(status7, u53Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 8:
                        Status status8 = (Status) y7e.a(parcel, Status.CREATOR);
                        a(parcel);
                        status8.getClass();
                        pod.b();
                        break;
                    case 9:
                        Status status9 = (Status) y7e.a(parcel, Status.CREATOR);
                        a(parcel);
                        status9.getClass();
                        throw new UnsupportedOperationException();
                    case 10:
                        Status status10 = (Status) y7e.a(parcel, Status.CREATOR);
                        a(parcel);
                        status10.getClass();
                        throw new UnsupportedOperationException();
                    case 11:
                        Status status11 = (Status) y7e.a(parcel, Status.CREATOR);
                        a(parcel);
                        status11.getClass();
                        pod.b();
                        break;
                    case 12:
                        Status status12 = (Status) y7e.a(parcel, Status.CREATOR);
                        a(parcel);
                        status12.getClass();
                        pod.b();
                        break;
                    case 13:
                        Status status13 = (Status) y7e.a(parcel, Status.CREATOR);
                        a(parcel);
                        status13.getClass();
                        pod.b();
                        break;
                    case 14:
                        Status status14 = (Status) y7e.a(parcel, Status.CREATOR);
                        a(parcel);
                        status14.getClass();
                        pod.b();
                        break;
                    case 15:
                        Status status15 = (Status) y7e.a(parcel, Status.CREATOR);
                        a(parcel);
                        status15.getClass();
                        pod.b();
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
                i0g i0gVar = (i0g) this;
                if (i == 1) {
                    i0gVar.b.a(new myf((Status) h8e.a(parcel, Status.CREATOR), (iwd) h8e.a(parcel, iwd.CREATOR)));
                    return true;
                }
                if (i == 2) {
                    parcel.readString();
                    pod.b();
                } else if (i == 3) {
                    pod.b();
                } else if (i == 4) {
                    parcel.readInt();
                    pod.b();
                } else if (i == 6) {
                    pod.b();
                } else if (i == 8) {
                    pod.b();
                } else if (i == 10) {
                    parcel.readInt();
                    pod.b();
                } else if (i == 11) {
                    pod.b();
                } else if (i == 15) {
                    pod.b();
                } else if (i == 16) {
                    parcel.readString();
                    parcel.readInt();
                    pod.b();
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
                    Status status16 = (Status) g8e.a(parcel, Status.CREATOR);
                    a26 a26Var = (a26) g8e.a(parcel, a26.CREATOR);
                    int dataAvail5 = parcel.dataAvail();
                    if (dataAvail5 > 0) {
                        throw new BadParcelableException(bxb.i(dataAvail5, "Parcel data not fully consumed, unread size: "));
                    }
                    P(status16, a26Var);
                    return true;
                }
                if (i != 2) {
                    return false;
                }
                Status status17 = (Status) g8e.a(parcel, Status.CREATOR);
                nc4 nc4Var = (nc4) g8e.a(parcel, nc4.CREATOR);
                int dataAvail6 = parcel.dataAvail();
                if (dataAvail6 > 0) {
                    throw new BadParcelableException(bxb.i(dataAvail6, "Parcel data not fully consumed, unread size: "));
                }
                f(status17, nc4Var);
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
                        int i7 = i8e.a;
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
                        int i8 = i8e.a;
                        parcel.readInt();
                        return true;
                    case 7:
                        return true;
                    case 8:
                        return true;
                    case 9:
                        Status status18 = (Status) i8e.a(parcel, Status.CREATOR);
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
                        Status status19 = (Status) i8e.a(parcel, Status.CREATOR);
                        qh8 qh8Var = (qh8) i8e.a(parcel, qh8.CREATOR);
                        R(status19, qh8Var);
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

    public void R(Status status, qh8 qh8Var) {
    }

    public void S(int i, boolean z) {
    }

    public oqd(byte b) {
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

    public /* synthetic */ oqd(byte b, boolean z) {
        this.a = b;
    }
}
