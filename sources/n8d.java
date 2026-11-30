// default package

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class n8d extends r6d implements IInterface {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n8d(byte b) {
        super("com.google.android.gms.common.moduleinstall.internal.IModuleInstallCallbacks", (byte) 1);
        this.b = b;
        switch (b) {
            case 1:
                super("com.google.android.gms.signin.internal.ISignInCallbacks", (byte) 1);
                break;
            default:
                break;
        }
    }

    public void T(Status status, di7 di7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void U(qad qadVar);

    public void V(Status status, fi7 fi7Var) {
        throw new UnsupportedOperationException();
    }

    @Override // r6d
    public final boolean b(int i, Parcel parcel, Parcel parcel2) {
        switch (this.b) {
            case 0:
                if (i == 1) {
                    Status status = (Status) s9d.a(parcel, Status.CREATOR);
                    di7 di7Var = (di7) s9d.a(parcel, di7.CREATOR);
                    s9d.d(parcel);
                    T(status, di7Var);
                    break;
                } else if (i == 2) {
                    Status status2 = (Status) s9d.a(parcel, Status.CREATOR);
                    fi7 fi7Var = (fi7) s9d.a(parcel, fi7.CREATOR);
                    s9d.d(parcel);
                    V(status2, fi7Var);
                    break;
                } else {
                    if (i == 3) {
                        s9d.d(parcel);
                        m6d.a();
                    } else if (i == 4) {
                        s9d.d(parcel);
                        m6d.a();
                    }
                    break;
                }
            default:
                switch (i) {
                    case 3:
                        s9d.d(parcel);
                        break;
                    case 4:
                        s9d.d(parcel);
                        break;
                    case 6:
                        s9d.d(parcel);
                        break;
                    case 7:
                        s9d.d(parcel);
                        break;
                    case 8:
                        qad qadVar = (qad) s9d.a(parcel, qad.CREATOR);
                        s9d.d(parcel);
                        U(qadVar);
                        break;
                    case 9:
                        s9d.d(parcel);
                        break;
                }
                parcel2.writeNoException();
                break;
        }
        return true;
    }
}
