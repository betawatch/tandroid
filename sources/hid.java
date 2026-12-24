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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class hid extends Binder implements IInterface {
    public final /* synthetic */ byte a;

    public hid(String str, byte b) {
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
        int i = vzd.a;
        int dataAvail = parcel.dataAvail();
        if (dataAvail <= 0) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(dataAvail).length() + 45);
        sb.append("Parcel data not fully consumed, unread size: ");
        sb.append(dataAvail);
        throw new BadParcelableException(sb.toString());
    }

    public abstract void P(Status status, mw5 mw5Var);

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

    public abstract void f(Status status, j84 j84Var);

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        boolean z;
        ip createFromParcel;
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
                bkd bkdVar = (bkd) this;
                if (i == 3) {
                    Parcelable.Creator<Status> creator = Status.CREATOR;
                    int i3 = wid.a;
                    Status createFromParcel2 = parcel.readInt() == 0 ? null : creator.createFromParcel(parcel);
                    jjd createFromParcel3 = parcel.readInt() == 0 ? null : jjd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? ip.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail = parcel.dataAvail();
                    if (dataAvail > 0) {
                        throw new BadParcelableException(nu9.k(dataAvail, "Parcel data not fully consumed, unread size: "));
                    }
                    createFromParcel2.getClass();
                    if (!createFromParcel2.b() || createFromParcel3 == null) {
                        vi0 vi0Var = gid.l;
                        Log.w(vi0Var.b, vi0Var.b("Failed to get verification support info. Status: " + createFromParcel2, new Object[0]));
                    } else {
                        vi0 vi0Var2 = gid.l;
                        Log.i(vi0Var2.b, vi0Var2.b("Verification support info received.", new Object[0]));
                        vi0Var2.a("result: " + createFromParcel3, new Object[0]);
                    }
                    nef.a(createFromParcel2, createFromParcel3, bkdVar.b);
                    return true;
                }
                if (i == 4) {
                    Parcelable.Creator<Status> creator2 = Status.CREATOR;
                    int i4 = wid.a;
                    Status createFromParcel4 = parcel.readInt() == 0 ? null : creator2.createFromParcel(parcel);
                    bjd createFromParcel5 = parcel.readInt() == 0 ? null : bjd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? ip.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail2 = parcel.dataAvail();
                    if (dataAvail2 > 0) {
                        throw new BadParcelableException(nu9.k(dataAvail2, "Parcel data not fully consumed, unread size: "));
                    }
                    createFromParcel4.getClass();
                    hed.b();
                } else if (i == 5) {
                    Parcelable.Creator<Status> creator3 = Status.CREATOR;
                    int i5 = wid.a;
                    Status createFromParcel6 = parcel.readInt() == 0 ? null : creator3.createFromParcel(parcel);
                    njd createFromParcel7 = parcel.readInt() == 0 ? null : njd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? ip.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail3 = parcel.dataAvail();
                    if (dataAvail3 > 0) {
                        throw new BadParcelableException(nu9.k(dataAvail3, "Parcel data not fully consumed, unread size: "));
                    }
                    createFromParcel6.getClass();
                    hed.b();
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
                b1e b1eVar = (b1e) this;
                if (i != 1) {
                    return false;
                }
                int readInt = parcel.readInt();
                int i6 = hsd.a;
                int dataAvail4 = parcel.dataAvail();
                if (dataAvail4 > 0) {
                    throw new BadParcelableException(nu9.k(dataAvail4, "Parcel data not fully consumed, unread size: "));
                }
                b1eVar.b.a(Integer.valueOf(readInt));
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
                w0f w0fVar = (w0f) this;
                switch (i) {
                    case 1:
                        w0fVar.b.a((Status) pzd.a(parcel, Status.CREATOR));
                        return true;
                    case 2:
                        hed.b();
                        break;
                    case 3:
                        parcel.readLong();
                        hed.b();
                        break;
                    case 4:
                        hed.b();
                        break;
                    case 5:
                        parcel.readLong();
                        hed.b();
                        break;
                    case 6:
                        hed.b();
                        break;
                    case 7:
                        hed.b();
                        break;
                    case 8:
                        hed.b();
                        break;
                    case 9:
                        hed.b();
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
                py5 py5Var = (py5) this;
                TaskCompletionSource taskCompletionSource = py5Var.c;
                byte b = py5Var.b;
                switch (i) {
                    case 1:
                        Status status = (Status) vzd.a(parcel, Status.CREATOR);
                        wg8 wg8Var = (wg8) vzd.a(parcel, wg8.CREATOR);
                        a(parcel);
                        status.getClass();
                        switch (b) {
                            case 1:
                                nef.a(status, wg8Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 2:
                        Status status2 = (Status) vzd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status2.getClass();
                        hed.b();
                        break;
                    case 3:
                        Status status3 = (Status) vzd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status3.getClass();
                        hed.b();
                        break;
                    case 4:
                        Status status4 = (Status) vzd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status4.getClass();
                        hed.b();
                        break;
                    case 5:
                        Status status5 = (Status) vzd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status5.getClass();
                        hed.b();
                        break;
                    case 6:
                        Status status6 = (Status) vzd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status6.getClass();
                        hed.b();
                        break;
                    case 7:
                        Status status7 = (Status) vzd.a(parcel, Status.CREATOR);
                        m33 m33Var = (m33) vzd.a(parcel, m33.CREATOR);
                        a(parcel);
                        status7.getClass();
                        switch (b) {
                            case 0:
                                nef.a(status7, m33Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 8:
                        Status status8 = (Status) vzd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status8.getClass();
                        hed.b();
                        break;
                    case 9:
                        Status status9 = (Status) vzd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status9.getClass();
                        throw new UnsupportedOperationException();
                    case 10:
                        Status status10 = (Status) vzd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status10.getClass();
                        throw new UnsupportedOperationException();
                    case 11:
                        Status status11 = (Status) vzd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status11.getClass();
                        hed.b();
                        break;
                    case 12:
                        Status status12 = (Status) vzd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status12.getClass();
                        hed.b();
                        break;
                    case 13:
                        Status status13 = (Status) vzd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status13.getClass();
                        hed.b();
                        break;
                    case 14:
                        Status status14 = (Status) vzd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status14.getClass();
                        hed.b();
                        break;
                    case 15:
                        Status status15 = (Status) vzd.a(parcel, Status.CREATOR);
                        a(parcel);
                        status15.getClass();
                        hed.b();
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
                gsf gsfVar = (gsf) this;
                if (i == 1) {
                    gsfVar.b.a(new kqf((Status) f0e.a(parcel, Status.CREATOR), (xnd) f0e.a(parcel, xnd.CREATOR)));
                    return true;
                }
                if (i == 2) {
                    parcel.readString();
                    hed.b();
                } else if (i == 3) {
                    hed.b();
                } else if (i == 4) {
                    parcel.readInt();
                    hed.b();
                } else if (i == 6) {
                    hed.b();
                } else if (i == 8) {
                    hed.b();
                } else if (i == 10) {
                    parcel.readInt();
                    hed.b();
                } else if (i == 11) {
                    hed.b();
                } else if (i == 15) {
                    hed.b();
                } else if (i == 16) {
                    parcel.readString();
                    parcel.readInt();
                    hed.b();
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
                    Status status16 = (Status) e0e.a(parcel, Status.CREATOR);
                    mw5 mw5Var = (mw5) e0e.a(parcel, mw5.CREATOR);
                    int dataAvail5 = parcel.dataAvail();
                    if (dataAvail5 > 0) {
                        throw new BadParcelableException(nu9.k(dataAvail5, "Parcel data not fully consumed, unread size: "));
                    }
                    P(status16, mw5Var);
                    return true;
                }
                if (i != 2) {
                    return false;
                }
                Status status17 = (Status) e0e.a(parcel, Status.CREATOR);
                j84 j84Var = (j84) e0e.a(parcel, j84.CREATOR);
                int dataAvail6 = parcel.dataAvail();
                if (dataAvail6 > 0) {
                    throw new BadParcelableException(nu9.k(dataAvail6, "Parcel data not fully consumed, unread size: "));
                }
                f(status17, j84Var);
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
                        int i7 = g0e.a;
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
                        int i8 = g0e.a;
                        parcel.readInt();
                        return true;
                    case 7:
                        return true;
                    case 8:
                        return true;
                    case 9:
                        Status status18 = (Status) g0e.a(parcel, Status.CREATOR);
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
                        Status status19 = (Status) g0e.a(parcel, Status.CREATOR);
                        cc8 cc8Var = (cc8) g0e.a(parcel, cc8.CREATOR);
                        R(status19, cc8Var);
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

    public void R(Status status, cc8 cc8Var) {
    }

    public void S(int i, boolean z) {
    }

    public hid(byte b) {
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
