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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class gcd extends Binder implements IInterface {
    public final /* synthetic */ byte a;

    public gcd(String str, byte b) {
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
        int i = utd.a;
        int dataAvail = parcel.dataAvail();
        if (dataAvail <= 0) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(dataAvail).length() + 45);
        sb.append("Parcel data not fully consumed, unread size: ");
        sb.append(dataAvail);
        throw new BadParcelableException(sb.toString());
    }

    public abstract void P(Status status, zt5 zt5Var);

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

    public abstract void f(Status status, s74 s74Var);

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        boolean z;
        ap createFromParcel;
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
                aed aedVar = (aed) this;
                if (i == 3) {
                    Parcelable.Creator<Status> creator = Status.CREATOR;
                    int i3 = vcd.a;
                    Status createFromParcel2 = parcel.readInt() == 0 ? null : creator.createFromParcel(parcel);
                    idd createFromParcel3 = parcel.readInt() == 0 ? null : idd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? ap.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail = parcel.dataAvail();
                    if (dataAvail > 0) {
                        throw new BadParcelableException(to9.k(dataAvail, "Parcel data not fully consumed, unread size: "));
                    }
                    createFromParcel2.getClass();
                    if (!createFromParcel2.b() || createFromParcel3 == null) {
                        pi0 pi0Var = fcd.l;
                        Log.w(pi0Var.b, pi0Var.b("Failed to get verification support info. Status: " + createFromParcel2, new Object[0]));
                    } else {
                        pi0 pi0Var2 = fcd.l;
                        Log.i(pi0Var2.b, pi0Var2.b("Verification support info received.", new Object[0]));
                        pi0Var2.a("result: " + createFromParcel3, new Object[0]);
                    }
                    n8f.a(createFromParcel2, createFromParcel3, aedVar.b);
                    return true;
                }
                if (i == 4) {
                    Parcelable.Creator<Status> creator2 = Status.CREATOR;
                    int i4 = vcd.a;
                    Status createFromParcel4 = parcel.readInt() == 0 ? null : creator2.createFromParcel(parcel);
                    add createFromParcel5 = parcel.readInt() == 0 ? null : add.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? ap.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail2 = parcel.dataAvail();
                    if (dataAvail2 > 0) {
                        throw new BadParcelableException(to9.k(dataAvail2, "Parcel data not fully consumed, unread size: "));
                    }
                    createFromParcel4.getClass();
                    i8d.b();
                } else if (i == 5) {
                    Parcelable.Creator<Status> creator3 = Status.CREATOR;
                    int i5 = vcd.a;
                    Status createFromParcel6 = parcel.readInt() == 0 ? null : creator3.createFromParcel(parcel);
                    mdd createFromParcel7 = parcel.readInt() == 0 ? null : mdd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? ap.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail3 = parcel.dataAvail();
                    if (dataAvail3 > 0) {
                        throw new BadParcelableException(to9.k(dataAvail3, "Parcel data not fully consumed, unread size: "));
                    }
                    createFromParcel6.getClass();
                    i8d.b();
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
                zud zudVar = (zud) this;
                if (i != 1) {
                    return false;
                }
                int readInt = parcel.readInt();
                int i6 = hmd.a;
                int dataAvail4 = parcel.dataAvail();
                if (dataAvail4 > 0) {
                    throw new BadParcelableException(to9.k(dataAvail4, "Parcel data not fully consumed, unread size: "));
                }
                zudVar.b.a(Integer.valueOf(readInt));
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
                wue wueVar = (wue) this;
                switch (i) {
                    case 1:
                        wueVar.b.a((Status) otd.a(parcel, Status.CREATOR));
                        return true;
                    case 2:
                        i8d.b();
                        break;
                    case 3:
                        parcel.readLong();
                        i8d.b();
                        break;
                    case 4:
                        i8d.b();
                        break;
                    case 5:
                        parcel.readLong();
                        i8d.b();
                        break;
                    case 6:
                        i8d.b();
                        break;
                    case 7:
                        i8d.b();
                        break;
                    case 8:
                        i8d.b();
                        break;
                    case 9:
                        i8d.b();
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
                bw5 bw5Var = (bw5) this;
                TaskCompletionSource taskCompletionSource = bw5Var.c;
                byte b = bw5Var.b;
                switch (i) {
                    case 1:
                        Status status = (Status) utd.a(parcel, Status.CREATOR);
                        ed8 ed8Var = (ed8) utd.a(parcel, ed8.CREATOR);
                        a(parcel);
                        status.getClass();
                        switch (b) {
                            case 1:
                                n8f.a(status, ed8Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 2:
                        Status status2 = (Status) utd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status2.getClass();
                        i8d.b();
                        break;
                    case 3:
                        Status status3 = (Status) utd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status3.getClass();
                        i8d.b();
                        break;
                    case 4:
                        Status status4 = (Status) utd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status4.getClass();
                        i8d.b();
                        break;
                    case 5:
                        Status status5 = (Status) utd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status5.getClass();
                        i8d.b();
                        break;
                    case 6:
                        Status status6 = (Status) utd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status6.getClass();
                        i8d.b();
                        break;
                    case 7:
                        Status status7 = (Status) utd.a(parcel, Status.CREATOR);
                        y23 y23Var = (y23) utd.a(parcel, y23.CREATOR);
                        a(parcel);
                        status7.getClass();
                        switch (b) {
                            case 0:
                                n8f.a(status7, y23Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 8:
                        Status status8 = (Status) utd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status8.getClass();
                        i8d.b();
                        break;
                    case 9:
                        Status status9 = (Status) utd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status9.getClass();
                        throw new UnsupportedOperationException();
                    case 10:
                        Status status10 = (Status) utd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status10.getClass();
                        throw new UnsupportedOperationException();
                    case 11:
                        Status status11 = (Status) utd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status11.getClass();
                        i8d.b();
                        break;
                    case 12:
                        Status status12 = (Status) utd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status12.getClass();
                        i8d.b();
                        break;
                    case 13:
                        Status status13 = (Status) utd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status13.getClass();
                        i8d.b();
                        break;
                    case 14:
                        Status status14 = (Status) utd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status14.getClass();
                        i8d.b();
                        break;
                    case 15:
                        Status status15 = (Status) utd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status15.getClass();
                        i8d.b();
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
                hmf hmfVar = (hmf) this;
                if (i == 1) {
                    hmfVar.b.a(new lkf((Status) dud.a(parcel, Status.CREATOR), (xhd) dud.a(parcel, xhd.CREATOR)));
                    return true;
                }
                if (i == 2) {
                    parcel.readString();
                    i8d.b();
                } else if (i == 3) {
                    i8d.b();
                } else if (i == 4) {
                    parcel.readInt();
                    i8d.b();
                } else if (i == 6) {
                    i8d.b();
                } else if (i == 8) {
                    i8d.b();
                } else if (i == 10) {
                    parcel.readInt();
                    i8d.b();
                } else if (i == 11) {
                    i8d.b();
                } else if (i == 15) {
                    i8d.b();
                } else if (i == 16) {
                    parcel.readString();
                    parcel.readInt();
                    i8d.b();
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
                    Status status16 = (Status) cud.a(parcel, Status.CREATOR);
                    zt5 zt5Var = (zt5) cud.a(parcel, zt5.CREATOR);
                    int dataAvail5 = parcel.dataAvail();
                    if (dataAvail5 > 0) {
                        throw new BadParcelableException(to9.k(dataAvail5, "Parcel data not fully consumed, unread size: "));
                    }
                    P(status16, zt5Var);
                    return true;
                }
                if (i != 2) {
                    return false;
                }
                Status status17 = (Status) cud.a(parcel, Status.CREATOR);
                s74 s74Var = (s74) cud.a(parcel, s74.CREATOR);
                int dataAvail6 = parcel.dataAvail();
                if (dataAvail6 > 0) {
                    throw new BadParcelableException(to9.k(dataAvail6, "Parcel data not fully consumed, unread size: "));
                }
                f(status17, s74Var);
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
                        int i7 = eud.a;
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
                        int i8 = eud.a;
                        parcel.readInt();
                        return true;
                    case 7:
                        return true;
                    case 8:
                        return true;
                    case 9:
                        Status status18 = (Status) eud.a(parcel, Status.CREATOR);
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
                        Status status19 = (Status) eud.a(parcel, Status.CREATOR);
                        k88 k88Var = (k88) eud.a(parcel, k88.CREATOR);
                        R(status19, k88Var);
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

    public void R(Status status, k88 k88Var) {
    }

    public void S(int i, boolean z) {
    }

    public gcd(byte b) {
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
