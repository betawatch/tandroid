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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class lad extends Binder implements IInterface {
    public final /* synthetic */ byte a;

    public lad(String str, byte b) {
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
        int i = zrd.a;
        int dataAvail = parcel.dataAvail();
        if (dataAvail <= 0) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(dataAvail).length() + 45);
        sb.append("Parcel data not fully consumed, unread size: ");
        sb.append(dataAvail);
        throw new BadParcelableException(sb.toString());
    }

    public abstract void P(Status status, jt5 jt5Var);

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
        uo createFromParcel;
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
                fcd fcdVar = (fcd) this;
                if (i == 3) {
                    Parcelable.Creator<Status> creator = Status.CREATOR;
                    int i3 = abd.a;
                    Status createFromParcel2 = parcel.readInt() == 0 ? null : creator.createFromParcel(parcel);
                    nbd createFromParcel3 = parcel.readInt() == 0 ? null : nbd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? uo.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail = parcel.dataAvail();
                    if (dataAvail > 0) {
                        throw new BadParcelableException(cn9.k(dataAvail, "Parcel data not fully consumed, unread size: "));
                    }
                    createFromParcel2.getClass();
                    if (!createFromParcel2.b() || createFromParcel3 == null) {
                        ji0 ji0Var = kad.l;
                        Log.w(ji0Var.b, ji0Var.b("Failed to get verification support info. Status: " + createFromParcel2, new Object[0]));
                    } else {
                        ji0 ji0Var2 = kad.l;
                        Log.i(ji0Var2.b, ji0Var2.b("Verification support info received.", new Object[0]));
                        ji0Var2.a("result: " + createFromParcel3, new Object[0]);
                    }
                    p6f.a(createFromParcel2, createFromParcel3, fcdVar.b);
                    return true;
                }
                if (i == 4) {
                    Parcelable.Creator<Status> creator2 = Status.CREATOR;
                    int i4 = abd.a;
                    Status createFromParcel4 = parcel.readInt() == 0 ? null : creator2.createFromParcel(parcel);
                    fbd createFromParcel5 = parcel.readInt() == 0 ? null : fbd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? uo.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail2 = parcel.dataAvail();
                    if (dataAvail2 > 0) {
                        throw new BadParcelableException(cn9.k(dataAvail2, "Parcel data not fully consumed, unread size: "));
                    }
                    createFromParcel4.getClass();
                    g7d.b();
                } else if (i == 5) {
                    Parcelable.Creator<Status> creator3 = Status.CREATOR;
                    int i5 = abd.a;
                    Status createFromParcel6 = parcel.readInt() == 0 ? null : creator3.createFromParcel(parcel);
                    rbd createFromParcel7 = parcel.readInt() == 0 ? null : rbd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? uo.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail3 = parcel.dataAvail();
                    if (dataAvail3 > 0) {
                        throw new BadParcelableException(cn9.k(dataAvail3, "Parcel data not fully consumed, unread size: "));
                    }
                    createFromParcel6.getClass();
                    g7d.b();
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
                etd etdVar = (etd) this;
                if (i != 1) {
                    return false;
                }
                int readInt = parcel.readInt();
                int i6 = mkd.a;
                int dataAvail4 = parcel.dataAvail();
                if (dataAvail4 > 0) {
                    throw new BadParcelableException(cn9.k(dataAvail4, "Parcel data not fully consumed, unread size: "));
                }
                etdVar.b.a(Integer.valueOf(readInt));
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
                bte bteVar = (bte) this;
                switch (i) {
                    case 1:
                        bteVar.b.a((Status) trd.a(parcel, Status.CREATOR));
                        return true;
                    case 2:
                        g7d.b();
                        break;
                    case 3:
                        parcel.readLong();
                        g7d.b();
                        break;
                    case 4:
                        g7d.b();
                        break;
                    case 5:
                        parcel.readLong();
                        g7d.b();
                        break;
                    case 6:
                        g7d.b();
                        break;
                    case 7:
                        g7d.b();
                        break;
                    case 8:
                        g7d.b();
                        break;
                    case 9:
                        g7d.b();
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
                mv5 mv5Var = (mv5) this;
                TaskCompletionSource taskCompletionSource = mv5Var.c;
                byte b = mv5Var.b;
                switch (i) {
                    case 1:
                        Status status = (Status) zrd.a(parcel, Status.CREATOR);
                        ob8 ob8Var = (ob8) zrd.a(parcel, ob8.CREATOR);
                        a(parcel);
                        status.getClass();
                        switch (b) {
                            case 1:
                                p6f.a(status, ob8Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 2:
                        Status status2 = (Status) zrd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status2.getClass();
                        g7d.b();
                        break;
                    case 3:
                        Status status3 = (Status) zrd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status3.getClass();
                        g7d.b();
                        break;
                    case 4:
                        Status status4 = (Status) zrd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status4.getClass();
                        g7d.b();
                        break;
                    case 5:
                        Status status5 = (Status) zrd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status5.getClass();
                        g7d.b();
                        break;
                    case 6:
                        Status status6 = (Status) zrd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status6.getClass();
                        g7d.b();
                        break;
                    case 7:
                        Status status7 = (Status) zrd.a(parcel, Status.CREATOR);
                        t23 t23Var = (t23) zrd.a(parcel, t23.CREATOR);
                        a(parcel);
                        status7.getClass();
                        switch (b) {
                            case 0:
                                p6f.a(status7, t23Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 8:
                        Status status8 = (Status) zrd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status8.getClass();
                        g7d.b();
                        break;
                    case 9:
                        Status status9 = (Status) zrd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status9.getClass();
                        throw new UnsupportedOperationException();
                    case 10:
                        Status status10 = (Status) zrd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status10.getClass();
                        throw new UnsupportedOperationException();
                    case 11:
                        Status status11 = (Status) zrd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status11.getClass();
                        g7d.b();
                        break;
                    case 12:
                        Status status12 = (Status) zrd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status12.getClass();
                        g7d.b();
                        break;
                    case 13:
                        Status status13 = (Status) zrd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status13.getClass();
                        g7d.b();
                        break;
                    case 14:
                        Status status14 = (Status) zrd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status14.getClass();
                        g7d.b();
                        break;
                    case 15:
                        Status status15 = (Status) zrd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status15.getClass();
                        g7d.b();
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
                mkf mkfVar = (mkf) this;
                if (i == 1) {
                    mkfVar.b.a(new qif((Status) isd.a(parcel, Status.CREATOR), (cgd) isd.a(parcel, cgd.CREATOR)));
                    return true;
                }
                if (i == 2) {
                    parcel.readString();
                    g7d.b();
                } else if (i == 3) {
                    g7d.b();
                } else if (i == 4) {
                    parcel.readInt();
                    g7d.b();
                } else if (i == 6) {
                    g7d.b();
                } else if (i == 8) {
                    g7d.b();
                } else if (i == 10) {
                    parcel.readInt();
                    g7d.b();
                } else if (i == 11) {
                    g7d.b();
                } else if (i == 15) {
                    g7d.b();
                } else if (i == 16) {
                    parcel.readString();
                    parcel.readInt();
                    g7d.b();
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
                    Status status16 = (Status) hsd.a(parcel, Status.CREATOR);
                    jt5 jt5Var = (jt5) hsd.a(parcel, jt5.CREATOR);
                    int dataAvail5 = parcel.dataAvail();
                    if (dataAvail5 > 0) {
                        throw new BadParcelableException(cn9.k(dataAvail5, "Parcel data not fully consumed, unread size: "));
                    }
                    P(status16, jt5Var);
                    return true;
                }
                if (i != 2) {
                    return false;
                }
                Status status17 = (Status) hsd.a(parcel, Status.CREATOR);
                o74 o74Var = (o74) hsd.a(parcel, o74.CREATOR);
                int dataAvail6 = parcel.dataAvail();
                if (dataAvail6 > 0) {
                    throw new BadParcelableException(cn9.k(dataAvail6, "Parcel data not fully consumed, unread size: "));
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
                        int i7 = jsd.a;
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
                        int i8 = jsd.a;
                        parcel.readInt();
                        return true;
                    case 7:
                        return true;
                    case 8:
                        return true;
                    case 9:
                        Status status18 = (Status) jsd.a(parcel, Status.CREATOR);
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
                        Status status19 = (Status) jsd.a(parcel, Status.CREATOR);
                        t68 t68Var = (t68) jsd.a(parcel, t68.CREATOR);
                        R(status19, t68Var);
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

    public void R(Status status, t68 t68Var) {
    }

    public void S(int i, boolean z) {
    }

    public lad(byte b) {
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
