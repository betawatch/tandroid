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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class o9f extends Binder implements IInterface {
    public final /* synthetic */ byte a;

    public o9f(String str, byte b) {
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
        int i = zqf.a;
        int dataAvail = parcel.dataAvail();
        if (dataAvail <= 0) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(dataAvail).length() + 45);
        sb.append("Parcel data not fully consumed, unread size: ");
        sb.append(dataAvail);
        throw new BadParcelableException(sb.toString());
    }

    public abstract void P(Status status, u16 u16Var);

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

    public abstract void f(Status status, hc4 hc4Var);

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        boolean z;
        hq createFromParcel;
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
                ibf ibfVar = (ibf) this;
                if (i == 3) {
                    Parcelable.Creator<Status> creator = Status.CREATOR;
                    int i3 = daf.a;
                    Status createFromParcel2 = parcel.readInt() == 0 ? null : creator.createFromParcel(parcel);
                    qaf createFromParcel3 = parcel.readInt() == 0 ? null : qaf.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? hq.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail = parcel.dataAvail();
                    if (dataAvail > 0) {
                        throw new BadParcelableException(uwb.i(dataAvail, "Parcel data not fully consumed, unread size: "));
                    }
                    createFromParcel2.getClass();
                    if (!createFromParcel2.b() || createFromParcel3 == null) {
                        ek0 ek0Var = n9f.l;
                        Log.w(ek0Var.b, ek0Var.b("Failed to get verification support info. Status: " + createFromParcel2, new Object[0]));
                    } else {
                        ek0 ek0Var2 = n9f.l;
                        Log.i(ek0Var2.b, ek0Var2.b("Verification support info received.", new Object[0]));
                        ek0Var2.a("result: " + createFromParcel3, new Object[0]);
                    }
                    h7h.a(createFromParcel2, createFromParcel3, ibfVar.b);
                    return true;
                }
                if (i == 4) {
                    Parcelable.Creator<Status> creator2 = Status.CREATOR;
                    int i4 = daf.a;
                    Status createFromParcel4 = parcel.readInt() == 0 ? null : creator2.createFromParcel(parcel);
                    iaf createFromParcel5 = parcel.readInt() == 0 ? null : iaf.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? hq.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail2 = parcel.dataAvail();
                    if (dataAvail2 > 0) {
                        throw new BadParcelableException(uwb.i(dataAvail2, "Parcel data not fully consumed, unread size: "));
                    }
                    createFromParcel4.getClass();
                    j9f.a();
                } else if (i == 5) {
                    Parcelable.Creator<Status> creator3 = Status.CREATOR;
                    int i5 = daf.a;
                    Status createFromParcel6 = parcel.readInt() == 0 ? null : creator3.createFromParcel(parcel);
                    uaf createFromParcel7 = parcel.readInt() == 0 ? null : uaf.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? hq.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail3 = parcel.dataAvail();
                    if (dataAvail3 > 0) {
                        throw new BadParcelableException(uwb.i(dataAvail3, "Parcel data not fully consumed, unread size: "));
                    }
                    createFromParcel6.getClass();
                    j9f.a();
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
                esf esfVar = (esf) this;
                if (i != 1) {
                    return false;
                }
                int readInt = parcel.readInt();
                int i6 = njf.a;
                int dataAvail4 = parcel.dataAvail();
                if (dataAvail4 > 0) {
                    throw new BadParcelableException(uwb.i(dataAvail4, "Parcel data not fully consumed, unread size: "));
                }
                esfVar.b.a(Integer.valueOf(readInt));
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
                zrg zrgVar = (zrg) this;
                switch (i) {
                    case 1:
                        zrgVar.b.a((Status) tqf.a(parcel, Status.CREATOR));
                        return true;
                    case 2:
                        j9f.a();
                        break;
                    case 3:
                        parcel.readLong();
                        j9f.a();
                        break;
                    case 4:
                        j9f.a();
                        break;
                    case 5:
                        parcel.readLong();
                        j9f.a();
                        break;
                    case 6:
                        j9f.a();
                        break;
                    case 7:
                        j9f.a();
                        break;
                    case 8:
                        j9f.a();
                        break;
                    case 9:
                        j9f.a();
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
                e46 e46Var = (e46) this;
                TaskCompletionSource taskCompletionSource = e46Var.c;
                byte b = e46Var.b;
                switch (i) {
                    case 1:
                        Status status = (Status) zqf.a(parcel, Status.CREATOR);
                        gm8 gm8Var = (gm8) zqf.a(parcel, gm8.CREATOR);
                        a(parcel);
                        status.getClass();
                        switch (b) {
                            case 1:
                                h7h.a(status, gm8Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 2:
                        Status status2 = (Status) zqf.a(parcel, Status.CREATOR);
                        a(parcel);
                        status2.getClass();
                        j9f.a();
                        break;
                    case 3:
                        Status status3 = (Status) zqf.a(parcel, Status.CREATOR);
                        a(parcel);
                        status3.getClass();
                        j9f.a();
                        break;
                    case 4:
                        Status status4 = (Status) zqf.a(parcel, Status.CREATOR);
                        a(parcel);
                        status4.getClass();
                        j9f.a();
                        break;
                    case 5:
                        Status status5 = (Status) zqf.a(parcel, Status.CREATOR);
                        a(parcel);
                        status5.getClass();
                        j9f.a();
                        break;
                    case 6:
                        Status status6 = (Status) zqf.a(parcel, Status.CREATOR);
                        a(parcel);
                        status6.getClass();
                        j9f.a();
                        break;
                    case 7:
                        Status status7 = (Status) zqf.a(parcel, Status.CREATOR);
                        n53 n53Var = (n53) zqf.a(parcel, n53.CREATOR);
                        a(parcel);
                        status7.getClass();
                        switch (b) {
                            case 0:
                                h7h.a(status7, n53Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 8:
                        Status status8 = (Status) zqf.a(parcel, Status.CREATOR);
                        a(parcel);
                        status8.getClass();
                        j9f.a();
                        break;
                    case 9:
                        Status status9 = (Status) zqf.a(parcel, Status.CREATOR);
                        a(parcel);
                        status9.getClass();
                        throw new UnsupportedOperationException();
                    case 10:
                        Status status10 = (Status) zqf.a(parcel, Status.CREATOR);
                        a(parcel);
                        status10.getClass();
                        throw new UnsupportedOperationException();
                    case 11:
                        Status status11 = (Status) zqf.a(parcel, Status.CREATOR);
                        a(parcel);
                        status11.getClass();
                        j9f.a();
                        break;
                    case 12:
                        Status status12 = (Status) zqf.a(parcel, Status.CREATOR);
                        a(parcel);
                        status12.getClass();
                        j9f.a();
                        break;
                    case 13:
                        Status status13 = (Status) zqf.a(parcel, Status.CREATOR);
                        a(parcel);
                        status13.getClass();
                        j9f.a();
                        break;
                    case 14:
                        Status status14 = (Status) zqf.a(parcel, Status.CREATOR);
                        a(parcel);
                        status14.getClass();
                        j9f.a();
                        break;
                    case 15:
                        Status status15 = (Status) zqf.a(parcel, Status.CREATOR);
                        a(parcel);
                        status15.getClass();
                        j9f.a();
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
                ijh ijhVar = (ijh) this;
                if (i == 1) {
                    ijhVar.b.a(new mhh((Status) irf.a(parcel, Status.CREATOR), (jff) irf.a(parcel, jff.CREATOR)));
                    return true;
                }
                if (i == 2) {
                    parcel.readString();
                    j9f.a();
                } else if (i == 3) {
                    j9f.a();
                } else if (i == 4) {
                    parcel.readInt();
                    j9f.a();
                } else if (i == 6) {
                    j9f.a();
                } else if (i == 8) {
                    j9f.a();
                } else if (i == 10) {
                    parcel.readInt();
                    j9f.a();
                } else if (i == 11) {
                    j9f.a();
                } else if (i == 15) {
                    j9f.a();
                } else if (i == 16) {
                    parcel.readString();
                    parcel.readInt();
                    j9f.a();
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
                    Status status16 = (Status) hrf.a(parcel, Status.CREATOR);
                    u16 u16Var = (u16) hrf.a(parcel, u16.CREATOR);
                    int dataAvail5 = parcel.dataAvail();
                    if (dataAvail5 > 0) {
                        throw new BadParcelableException(uwb.i(dataAvail5, "Parcel data not fully consumed, unread size: "));
                    }
                    P(status16, u16Var);
                    return true;
                }
                if (i != 2) {
                    return false;
                }
                Status status17 = (Status) hrf.a(parcel, Status.CREATOR);
                hc4 hc4Var = (hc4) hrf.a(parcel, hc4.CREATOR);
                int dataAvail6 = parcel.dataAvail();
                if (dataAvail6 > 0) {
                    throw new BadParcelableException(uwb.i(dataAvail6, "Parcel data not fully consumed, unread size: "));
                }
                f(status17, hc4Var);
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
                        int i7 = jrf.a;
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
                        int i8 = jrf.a;
                        parcel.readInt();
                        return true;
                    case 7:
                        return true;
                    case 8:
                        return true;
                    case 9:
                        Status status18 = (Status) jrf.a(parcel, Status.CREATOR);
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
                        Status status19 = (Status) jrf.a(parcel, Status.CREATOR);
                        lh8 lh8Var = (lh8) jrf.a(parcel, lh8.CREATOR);
                        R(status19, lh8Var);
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

    public void R(Status status, lh8 lh8Var) {
    }

    public void S(int i, boolean z) {
    }

    public o9f(byte b) {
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
