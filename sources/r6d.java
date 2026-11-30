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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class r6d extends Binder implements IInterface {
    public final /* synthetic */ byte a;

    public r6d(String str, byte b) {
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
        int i = eod.a;
        int dataAvail = parcel.dataAvail();
        if (dataAvail <= 0) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(dataAvail).length() + 45);
        sb.append("Parcel data not fully consumed, unread size: ");
        sb.append(dataAvail);
        throw new BadParcelableException(sb.toString());
    }

    public abstract void P(Status status, pq5 pq5Var);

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

    public abstract void f(Status status, w54 w54Var);

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        boolean z;
        ho createFromParcel;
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
                l8d l8dVar = (l8d) this;
                if (i == 3) {
                    Parcelable.Creator<Status> creator = Status.CREATOR;
                    int i3 = g7d.a;
                    Status createFromParcel2 = parcel.readInt() == 0 ? null : creator.createFromParcel(parcel);
                    t7d createFromParcel3 = parcel.readInt() == 0 ? null : t7d.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? ho.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail = parcel.dataAvail();
                    if (dataAvail > 0) {
                        throw new BadParcelableException(ck9.k(dataAvail, "Parcel data not fully consumed, unread size: "));
                    }
                    createFromParcel2.getClass();
                    if (!createFromParcel2.b() || createFromParcel3 == null) {
                        mh0 mh0Var = q6d.l;
                        Log.w(mh0Var.b, mh0Var.b("Failed to get verification support info. Status: " + createFromParcel2, new Object[0]));
                    } else {
                        mh0 mh0Var2 = q6d.l;
                        Log.i(mh0Var2.b, mh0Var2.b("Verification support info received.", new Object[0]));
                        mh0Var2.a("result: " + createFromParcel3, new Object[0]);
                    }
                    u2f.a(createFromParcel2, createFromParcel3, l8dVar.b);
                    return true;
                }
                if (i == 4) {
                    Parcelable.Creator<Status> creator2 = Status.CREATOR;
                    int i4 = g7d.a;
                    Status createFromParcel4 = parcel.readInt() == 0 ? null : creator2.createFromParcel(parcel);
                    l7d createFromParcel5 = parcel.readInt() == 0 ? null : l7d.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? ho.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail2 = parcel.dataAvail();
                    if (dataAvail2 > 0) {
                        throw new BadParcelableException(ck9.k(dataAvail2, "Parcel data not fully consumed, unread size: "));
                    }
                    createFromParcel4.getClass();
                    m6d.a();
                } else if (i == 5) {
                    Parcelable.Creator<Status> creator3 = Status.CREATOR;
                    int i5 = g7d.a;
                    Status createFromParcel6 = parcel.readInt() == 0 ? null : creator3.createFromParcel(parcel);
                    x7d createFromParcel7 = parcel.readInt() == 0 ? null : x7d.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? ho.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail3 = parcel.dataAvail();
                    if (dataAvail3 > 0) {
                        throw new BadParcelableException(ck9.k(dataAvail3, "Parcel data not fully consumed, unread size: "));
                    }
                    createFromParcel6.getClass();
                    m6d.a();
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
                jpd jpdVar = (jpd) this;
                if (i != 1) {
                    return false;
                }
                int readInt = parcel.readInt();
                int i6 = rgd.a;
                int dataAvail4 = parcel.dataAvail();
                if (dataAvail4 > 0) {
                    throw new BadParcelableException(ck9.k(dataAvail4, "Parcel data not fully consumed, unread size: "));
                }
                jpdVar.b.a(Integer.valueOf(readInt));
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
                ipe ipeVar = (ipe) this;
                switch (i) {
                    case 1:
                        ipeVar.b.a((Status) ynd.a(parcel, Status.CREATOR));
                        return true;
                    case 2:
                        m6d.a();
                        break;
                    case 3:
                        parcel.readLong();
                        m6d.a();
                        break;
                    case 4:
                        m6d.a();
                        break;
                    case 5:
                        parcel.readLong();
                        m6d.a();
                        break;
                    case 6:
                        m6d.a();
                        break;
                    case 7:
                        m6d.a();
                        break;
                    case 8:
                        m6d.a();
                        break;
                    case 9:
                        m6d.a();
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
                ss5 ss5Var = (ss5) this;
                TaskCompletionSource taskCompletionSource = ss5Var.c;
                byte b = ss5Var.b;
                switch (i) {
                    case 1:
                        Status status = (Status) eod.a(parcel, Status.CREATOR);
                        n88 n88Var = (n88) eod.a(parcel, n88.CREATOR);
                        a(parcel);
                        status.getClass();
                        switch (b) {
                            case 1:
                                u2f.a(status, n88Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 2:
                        Status status2 = (Status) eod.a(parcel, Status.CREATOR);
                        a(parcel);
                        status2.getClass();
                        m6d.a();
                        break;
                    case 3:
                        Status status3 = (Status) eod.a(parcel, Status.CREATOR);
                        a(parcel);
                        status3.getClass();
                        m6d.a();
                        break;
                    case 4:
                        Status status4 = (Status) eod.a(parcel, Status.CREATOR);
                        a(parcel);
                        status4.getClass();
                        m6d.a();
                        break;
                    case 5:
                        Status status5 = (Status) eod.a(parcel, Status.CREATOR);
                        a(parcel);
                        status5.getClass();
                        m6d.a();
                        break;
                    case 6:
                        Status status6 = (Status) eod.a(parcel, Status.CREATOR);
                        a(parcel);
                        status6.getClass();
                        m6d.a();
                        break;
                    case 7:
                        Status status7 = (Status) eod.a(parcel, Status.CREATOR);
                        g13 g13Var = (g13) eod.a(parcel, g13.CREATOR);
                        a(parcel);
                        status7.getClass();
                        switch (b) {
                            case 0:
                                u2f.a(status7, g13Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 8:
                        Status status8 = (Status) eod.a(parcel, Status.CREATOR);
                        a(parcel);
                        status8.getClass();
                        m6d.a();
                        break;
                    case 9:
                        Status status9 = (Status) eod.a(parcel, Status.CREATOR);
                        a(parcel);
                        status9.getClass();
                        throw new UnsupportedOperationException();
                    case 10:
                        Status status10 = (Status) eod.a(parcel, Status.CREATOR);
                        a(parcel);
                        status10.getClass();
                        throw new UnsupportedOperationException();
                    case 11:
                        Status status11 = (Status) eod.a(parcel, Status.CREATOR);
                        a(parcel);
                        status11.getClass();
                        m6d.a();
                        break;
                    case 12:
                        Status status12 = (Status) eod.a(parcel, Status.CREATOR);
                        a(parcel);
                        status12.getClass();
                        m6d.a();
                        break;
                    case 13:
                        Status status13 = (Status) eod.a(parcel, Status.CREATOR);
                        a(parcel);
                        status13.getClass();
                        m6d.a();
                        break;
                    case 14:
                        Status status14 = (Status) eod.a(parcel, Status.CREATOR);
                        a(parcel);
                        status14.getClass();
                        m6d.a();
                        break;
                    case 15:
                        Status status15 = (Status) eod.a(parcel, Status.CREATOR);
                        a(parcel);
                        status15.getClass();
                        m6d.a();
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
                sgf sgfVar = (sgf) this;
                if (i == 1) {
                    sgfVar.b.a(new wef((Status) nod.a(parcel, Status.CREATOR), (icd) nod.a(parcel, icd.CREATOR)));
                    return true;
                }
                if (i == 2) {
                    parcel.readString();
                    m6d.a();
                } else if (i == 3) {
                    m6d.a();
                } else if (i == 4) {
                    parcel.readInt();
                    m6d.a();
                } else if (i == 6) {
                    m6d.a();
                } else if (i == 8) {
                    m6d.a();
                } else if (i == 10) {
                    parcel.readInt();
                    m6d.a();
                } else if (i == 11) {
                    m6d.a();
                } else if (i == 15) {
                    m6d.a();
                } else if (i == 16) {
                    parcel.readString();
                    parcel.readInt();
                    m6d.a();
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
                    Status status16 = (Status) mod.a(parcel, Status.CREATOR);
                    pq5 pq5Var = (pq5) mod.a(parcel, pq5.CREATOR);
                    int dataAvail5 = parcel.dataAvail();
                    if (dataAvail5 > 0) {
                        throw new BadParcelableException(ck9.k(dataAvail5, "Parcel data not fully consumed, unread size: "));
                    }
                    P(status16, pq5Var);
                    return true;
                }
                if (i != 2) {
                    return false;
                }
                Status status17 = (Status) mod.a(parcel, Status.CREATOR);
                w54 w54Var = (w54) mod.a(parcel, w54.CREATOR);
                int dataAvail6 = parcel.dataAvail();
                if (dataAvail6 > 0) {
                    throw new BadParcelableException(ck9.k(dataAvail6, "Parcel data not fully consumed, unread size: "));
                }
                f(status17, w54Var);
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
                        int i7 = ood.a;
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
                        int i8 = ood.a;
                        parcel.readInt();
                        return true;
                    case 7:
                        return true;
                    case 8:
                        return true;
                    case 9:
                        Status status18 = (Status) ood.a(parcel, Status.CREATOR);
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
                        Status status19 = (Status) ood.a(parcel, Status.CREATOR);
                        s38 s38Var = (s38) ood.a(parcel, s38.CREATOR);
                        R(status19, s38Var);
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

    public void R(Status status, s38 s38Var) {
    }

    public void S(int i, boolean z) {
    }

    public r6d(byte b) {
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
