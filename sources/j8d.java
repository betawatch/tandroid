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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class j8d extends Binder implements IInterface {
    public final /* synthetic */ byte a;

    public j8d(String str, byte b) {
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
        int i = wpd.a;
        int dataAvail = parcel.dataAvail();
        if (dataAvail <= 0) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(dataAvail).length() + 45);
        sb.append("Parcel data not fully consumed, unread size: ");
        sb.append(dataAvail);
        throw new BadParcelableException(sb.toString());
    }

    public abstract void P(Status status, tr5 tr5Var);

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

    public abstract void f(Status status, y54 y54Var);

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        boolean z;
        io createFromParcel;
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
                dad dadVar = (dad) this;
                if (i == 3) {
                    Parcelable.Creator<Status> creator = Status.CREATOR;
                    int i3 = y8d.a;
                    Status createFromParcel2 = parcel.readInt() == 0 ? null : creator.createFromParcel(parcel);
                    l9d createFromParcel3 = parcel.readInt() == 0 ? null : l9d.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? io.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail = parcel.dataAvail();
                    if (dataAvail > 0) {
                        throw new BadParcelableException(jl9.j(dataAvail, "Parcel data not fully consumed, unread size: "));
                    }
                    createFromParcel2.getClass();
                    if (!createFromParcel2.b() || createFromParcel3 == null) {
                        mh0 mh0Var = i8d.l;
                        Log.w(mh0Var.b, mh0Var.b("Failed to get verification support info. Status: " + createFromParcel2, new Object[0]));
                    } else {
                        mh0 mh0Var2 = i8d.l;
                        Log.i(mh0Var2.b, mh0Var2.b("Verification support info received.", new Object[0]));
                        mh0Var2.a("result: " + createFromParcel3, new Object[0]);
                    }
                    n4f.a(createFromParcel2, createFromParcel3, dadVar.b);
                    return true;
                }
                if (i == 4) {
                    Parcelable.Creator<Status> creator2 = Status.CREATOR;
                    int i4 = y8d.a;
                    Status createFromParcel4 = parcel.readInt() == 0 ? null : creator2.createFromParcel(parcel);
                    d9d createFromParcel5 = parcel.readInt() == 0 ? null : d9d.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? io.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail2 = parcel.dataAvail();
                    if (dataAvail2 > 0) {
                        throw new BadParcelableException(jl9.j(dataAvail2, "Parcel data not fully consumed, unread size: "));
                    }
                    createFromParcel4.getClass();
                    p4d.b();
                } else if (i == 5) {
                    Parcelable.Creator<Status> creator3 = Status.CREATOR;
                    int i5 = y8d.a;
                    Status createFromParcel6 = parcel.readInt() == 0 ? null : creator3.createFromParcel(parcel);
                    p9d createFromParcel7 = parcel.readInt() == 0 ? null : p9d.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? io.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail3 = parcel.dataAvail();
                    if (dataAvail3 > 0) {
                        throw new BadParcelableException(jl9.j(dataAvail3, "Parcel data not fully consumed, unread size: "));
                    }
                    createFromParcel6.getClass();
                    p4d.b();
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
                brd brdVar = (brd) this;
                if (i != 1) {
                    return false;
                }
                int readInt = parcel.readInt();
                int i6 = jid.a;
                int dataAvail4 = parcel.dataAvail();
                if (dataAvail4 > 0) {
                    throw new BadParcelableException(jl9.j(dataAvail4, "Parcel data not fully consumed, unread size: "));
                }
                brdVar.b.a(Integer.valueOf(readInt));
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
                are areVar = (are) this;
                switch (i) {
                    case 1:
                        areVar.b.a((Status) qpd.a(parcel, Status.CREATOR));
                        return true;
                    case 2:
                        p4d.b();
                        break;
                    case 3:
                        parcel.readLong();
                        p4d.b();
                        break;
                    case 4:
                        p4d.b();
                        break;
                    case 5:
                        parcel.readLong();
                        p4d.b();
                        break;
                    case 6:
                        p4d.b();
                        break;
                    case 7:
                        p4d.b();
                        break;
                    case 8:
                        p4d.b();
                        break;
                    case 9:
                        p4d.b();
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
                vt5 vt5Var = (vt5) this;
                TaskCompletionSource taskCompletionSource = vt5Var.c;
                byte b = vt5Var.b;
                switch (i) {
                    case 1:
                        Status status = (Status) wpd.a(parcel, Status.CREATOR);
                        u98 u98Var = (u98) wpd.a(parcel, u98.CREATOR);
                        a(parcel);
                        status.getClass();
                        switch (b) {
                            case 1:
                                n4f.a(status, u98Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 2:
                        Status status2 = (Status) wpd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status2.getClass();
                        p4d.b();
                        break;
                    case 3:
                        Status status3 = (Status) wpd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status3.getClass();
                        p4d.b();
                        break;
                    case 4:
                        Status status4 = (Status) wpd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status4.getClass();
                        p4d.b();
                        break;
                    case 5:
                        Status status5 = (Status) wpd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status5.getClass();
                        p4d.b();
                        break;
                    case 6:
                        Status status6 = (Status) wpd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status6.getClass();
                        p4d.b();
                        break;
                    case 7:
                        Status status7 = (Status) wpd.a(parcel, Status.CREATOR);
                        h13 h13Var = (h13) wpd.a(parcel, h13.CREATOR);
                        a(parcel);
                        status7.getClass();
                        switch (b) {
                            case 0:
                                n4f.a(status7, h13Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 8:
                        Status status8 = (Status) wpd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status8.getClass();
                        p4d.b();
                        break;
                    case 9:
                        Status status9 = (Status) wpd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status9.getClass();
                        throw new UnsupportedOperationException();
                    case 10:
                        Status status10 = (Status) wpd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status10.getClass();
                        throw new UnsupportedOperationException();
                    case 11:
                        Status status11 = (Status) wpd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status11.getClass();
                        p4d.b();
                        break;
                    case 12:
                        Status status12 = (Status) wpd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status12.getClass();
                        p4d.b();
                        break;
                    case 13:
                        Status status13 = (Status) wpd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status13.getClass();
                        p4d.b();
                        break;
                    case 14:
                        Status status14 = (Status) wpd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status14.getClass();
                        p4d.b();
                        break;
                    case 15:
                        Status status15 = (Status) wpd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status15.getClass();
                        p4d.b();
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
                kif kifVar = (kif) this;
                if (i == 1) {
                    kifVar.b.a(new ogf((Status) fqd.a(parcel, Status.CREATOR), (aed) fqd.a(parcel, aed.CREATOR)));
                    return true;
                }
                if (i == 2) {
                    parcel.readString();
                    p4d.b();
                } else if (i == 3) {
                    p4d.b();
                } else if (i == 4) {
                    parcel.readInt();
                    p4d.b();
                } else if (i == 6) {
                    p4d.b();
                } else if (i == 8) {
                    p4d.b();
                } else if (i == 10) {
                    parcel.readInt();
                    p4d.b();
                } else if (i == 11) {
                    p4d.b();
                } else if (i == 15) {
                    p4d.b();
                } else if (i == 16) {
                    parcel.readString();
                    parcel.readInt();
                    p4d.b();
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
                    Status status16 = (Status) eqd.a(parcel, Status.CREATOR);
                    tr5 tr5Var = (tr5) eqd.a(parcel, tr5.CREATOR);
                    int dataAvail5 = parcel.dataAvail();
                    if (dataAvail5 > 0) {
                        throw new BadParcelableException(jl9.j(dataAvail5, "Parcel data not fully consumed, unread size: "));
                    }
                    P(status16, tr5Var);
                    return true;
                }
                if (i != 2) {
                    return false;
                }
                Status status17 = (Status) eqd.a(parcel, Status.CREATOR);
                y54 y54Var = (y54) eqd.a(parcel, y54.CREATOR);
                int dataAvail6 = parcel.dataAvail();
                if (dataAvail6 > 0) {
                    throw new BadParcelableException(jl9.j(dataAvail6, "Parcel data not fully consumed, unread size: "));
                }
                f(status17, y54Var);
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
                        int i7 = gqd.a;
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
                        int i8 = gqd.a;
                        parcel.readInt();
                        return true;
                    case 7:
                        return true;
                    case 8:
                        return true;
                    case 9:
                        Status status18 = (Status) gqd.a(parcel, Status.CREATOR);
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
                        Status status19 = (Status) gqd.a(parcel, Status.CREATOR);
                        z48 z48Var = (z48) gqd.a(parcel, z48.CREATOR);
                        R(status19, z48Var);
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

    public void R(Status status, z48 z48Var) {
    }

    public void S(int i, boolean z) {
    }

    public j8d(byte b) {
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

    public /* synthetic */ j8d(byte b, boolean z) {
        this.a = b;
    }
}
