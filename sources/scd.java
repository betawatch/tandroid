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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class scd extends Binder implements IInterface {
    public final /* synthetic */ byte a;

    public scd(String str, byte b) {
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
        int i = gud.a;
        int dataAvail = parcel.dataAvail();
        if (dataAvail <= 0) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(dataAvail).length() + 45);
        sb.append("Parcel data not fully consumed, unread size: ");
        sb.append(dataAvail);
        throw new BadParcelableException(sb.toString());
    }

    public abstract void P(Status status, cv5 cv5Var);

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

    public abstract void f(Status status, v74 v74Var);

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        boolean z;
        hp createFromParcel;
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
                med medVar = (med) this;
                if (i == 3) {
                    Parcelable.Creator<Status> creator = Status.CREATOR;
                    int i3 = hdd.a;
                    Status createFromParcel2 = parcel.readInt() == 0 ? null : creator.createFromParcel(parcel);
                    udd createFromParcel3 = parcel.readInt() == 0 ? null : udd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? hp.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail = parcel.dataAvail();
                    if (dataAvail > 0) {
                        throw new BadParcelableException(gp9.k(dataAvail, "Parcel data not fully consumed, unread size: "));
                    }
                    createFromParcel2.getClass();
                    if (!createFromParcel2.b() || createFromParcel3 == null) {
                        vi0 vi0Var = rcd.l;
                        Log.w(vi0Var.b, vi0Var.b("Failed to get verification support info. Status: " + createFromParcel2, new Object[0]));
                    } else {
                        vi0 vi0Var2 = rcd.l;
                        Log.i(vi0Var2.b, vi0Var2.b("Verification support info received.", new Object[0]));
                        vi0Var2.a("result: " + createFromParcel3, new Object[0]);
                    }
                    z8f.a(createFromParcel2, createFromParcel3, medVar.b);
                    return true;
                }
                if (i == 4) {
                    Parcelable.Creator<Status> creator2 = Status.CREATOR;
                    int i4 = hdd.a;
                    Status createFromParcel4 = parcel.readInt() == 0 ? null : creator2.createFromParcel(parcel);
                    mdd createFromParcel5 = parcel.readInt() == 0 ? null : mdd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? hp.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail2 = parcel.dataAvail();
                    if (dataAvail2 > 0) {
                        throw new BadParcelableException(gp9.k(dataAvail2, "Parcel data not fully consumed, unread size: "));
                    }
                    createFromParcel4.getClass();
                    t8d.b();
                } else if (i == 5) {
                    Parcelable.Creator<Status> creator3 = Status.CREATOR;
                    int i5 = hdd.a;
                    Status createFromParcel6 = parcel.readInt() == 0 ? null : creator3.createFromParcel(parcel);
                    ydd createFromParcel7 = parcel.readInt() == 0 ? null : ydd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? hp.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail3 = parcel.dataAvail();
                    if (dataAvail3 > 0) {
                        throw new BadParcelableException(gp9.k(dataAvail3, "Parcel data not fully consumed, unread size: "));
                    }
                    createFromParcel6.getClass();
                    t8d.b();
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
                lvd lvdVar = (lvd) this;
                if (i != 1) {
                    return false;
                }
                int readInt = parcel.readInt();
                int i6 = tmd.a;
                int dataAvail4 = parcel.dataAvail();
                if (dataAvail4 > 0) {
                    throw new BadParcelableException(gp9.k(dataAvail4, "Parcel data not fully consumed, unread size: "));
                }
                lvdVar.b.a(Integer.valueOf(readInt));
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
                hve hveVar = (hve) this;
                switch (i) {
                    case 1:
                        hveVar.b.a((Status) aud.a(parcel, Status.CREATOR));
                        return true;
                    case 2:
                        t8d.b();
                        break;
                    case 3:
                        parcel.readLong();
                        t8d.b();
                        break;
                    case 4:
                        t8d.b();
                        break;
                    case 5:
                        parcel.readLong();
                        t8d.b();
                        break;
                    case 6:
                        t8d.b();
                        break;
                    case 7:
                        t8d.b();
                        break;
                    case 8:
                        t8d.b();
                        break;
                    case 9:
                        t8d.b();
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
                dx5 dx5Var = (dx5) this;
                TaskCompletionSource taskCompletionSource = dx5Var.c;
                byte b = dx5Var.b;
                switch (i) {
                    case 1:
                        Status status = (Status) gud.a(parcel, Status.CREATOR);
                        ae8 ae8Var = (ae8) gud.a(parcel, ae8.CREATOR);
                        a(parcel);
                        status.getClass();
                        switch (b) {
                            case 1:
                                z8f.a(status, ae8Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 2:
                        Status status2 = (Status) gud.a(parcel, Status.CREATOR);
                        a(parcel);
                        status2.getClass();
                        t8d.b();
                        break;
                    case 3:
                        Status status3 = (Status) gud.a(parcel, Status.CREATOR);
                        a(parcel);
                        status3.getClass();
                        t8d.b();
                        break;
                    case 4:
                        Status status4 = (Status) gud.a(parcel, Status.CREATOR);
                        a(parcel);
                        status4.getClass();
                        t8d.b();
                        break;
                    case 5:
                        Status status5 = (Status) gud.a(parcel, Status.CREATOR);
                        a(parcel);
                        status5.getClass();
                        t8d.b();
                        break;
                    case 6:
                        Status status6 = (Status) gud.a(parcel, Status.CREATOR);
                        a(parcel);
                        status6.getClass();
                        t8d.b();
                        break;
                    case 7:
                        Status status7 = (Status) gud.a(parcel, Status.CREATOR);
                        c33 c33Var = (c33) gud.a(parcel, c33.CREATOR);
                        a(parcel);
                        status7.getClass();
                        switch (b) {
                            case 0:
                                z8f.a(status7, c33Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 8:
                        Status status8 = (Status) gud.a(parcel, Status.CREATOR);
                        a(parcel);
                        status8.getClass();
                        t8d.b();
                        break;
                    case 9:
                        Status status9 = (Status) gud.a(parcel, Status.CREATOR);
                        a(parcel);
                        status9.getClass();
                        throw new UnsupportedOperationException();
                    case 10:
                        Status status10 = (Status) gud.a(parcel, Status.CREATOR);
                        a(parcel);
                        status10.getClass();
                        throw new UnsupportedOperationException();
                    case 11:
                        Status status11 = (Status) gud.a(parcel, Status.CREATOR);
                        a(parcel);
                        status11.getClass();
                        t8d.b();
                        break;
                    case 12:
                        Status status12 = (Status) gud.a(parcel, Status.CREATOR);
                        a(parcel);
                        status12.getClass();
                        t8d.b();
                        break;
                    case 13:
                        Status status13 = (Status) gud.a(parcel, Status.CREATOR);
                        a(parcel);
                        status13.getClass();
                        t8d.b();
                        break;
                    case 14:
                        Status status14 = (Status) gud.a(parcel, Status.CREATOR);
                        a(parcel);
                        status14.getClass();
                        t8d.b();
                        break;
                    case 15:
                        Status status15 = (Status) gud.a(parcel, Status.CREATOR);
                        a(parcel);
                        status15.getClass();
                        t8d.b();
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
                smf smfVar = (smf) this;
                if (i == 1) {
                    smfVar.b.a(new wkf((Status) pud.a(parcel, Status.CREATOR), (iid) pud.a(parcel, iid.CREATOR)));
                    return true;
                }
                if (i == 2) {
                    parcel.readString();
                    t8d.b();
                } else if (i == 3) {
                    t8d.b();
                } else if (i == 4) {
                    parcel.readInt();
                    t8d.b();
                } else if (i == 6) {
                    t8d.b();
                } else if (i == 8) {
                    t8d.b();
                } else if (i == 10) {
                    parcel.readInt();
                    t8d.b();
                } else if (i == 11) {
                    t8d.b();
                } else if (i == 15) {
                    t8d.b();
                } else if (i == 16) {
                    parcel.readString();
                    parcel.readInt();
                    t8d.b();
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
                    Status status16 = (Status) oud.a(parcel, Status.CREATOR);
                    cv5 cv5Var = (cv5) oud.a(parcel, cv5.CREATOR);
                    int dataAvail5 = parcel.dataAvail();
                    if (dataAvail5 > 0) {
                        throw new BadParcelableException(gp9.k(dataAvail5, "Parcel data not fully consumed, unread size: "));
                    }
                    P(status16, cv5Var);
                    return true;
                }
                if (i != 2) {
                    return false;
                }
                Status status17 = (Status) oud.a(parcel, Status.CREATOR);
                v74 v74Var = (v74) oud.a(parcel, v74.CREATOR);
                int dataAvail6 = parcel.dataAvail();
                if (dataAvail6 > 0) {
                    throw new BadParcelableException(gp9.k(dataAvail6, "Parcel data not fully consumed, unread size: "));
                }
                f(status17, v74Var);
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
                        int i7 = qud.a;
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
                        int i8 = qud.a;
                        parcel.readInt();
                        return true;
                    case 7:
                        return true;
                    case 8:
                        return true;
                    case 9:
                        Status status18 = (Status) qud.a(parcel, Status.CREATOR);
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
                        Status status19 = (Status) qud.a(parcel, Status.CREATOR);
                        f98 f98Var = (f98) qud.a(parcel, f98.CREATOR);
                        R(status19, f98Var);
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

    public void R(Status status, f98 f98Var) {
    }

    public void S(int i, boolean z) {
    }

    public scd(byte b) {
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
