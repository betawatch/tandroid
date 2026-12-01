// default package

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class ibd extends m9d implements IInterface {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ibd(byte b) {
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

    public void T(Status status, hk7 hk7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void U(ldd lddVar);

    public void V(Status status, jk7 jk7Var) {
        throw new UnsupportedOperationException();
    }

    @Override // m9d
    public final boolean b(int i, Parcel parcel, Parcel parcel2) {
        switch (this.b) {
            case 0:
                if (i == 1) {
                    Status status = (Status) ncd.a(parcel, Status.CREATOR);
                    hk7 hk7Var = (hk7) ncd.a(parcel, hk7.CREATOR);
                    ncd.d(parcel);
                    T(status, hk7Var);
                    break;
                } else if (i == 2) {
                    Status status2 = (Status) ncd.a(parcel, Status.CREATOR);
                    jk7 jk7Var = (jk7) ncd.a(parcel, jk7.CREATOR);
                    ncd.d(parcel);
                    V(status2, jk7Var);
                    break;
                } else {
                    if (i == 3) {
                        ncd.d(parcel);
                        s5d.b();
                    } else if (i == 4) {
                        ncd.d(parcel);
                        s5d.b();
                    }
                    break;
                }
            default:
                switch (i) {
                    case 3:
                        ncd.d(parcel);
                        break;
                    case 4:
                        ncd.d(parcel);
                        break;
                    case 6:
                        ncd.d(parcel);
                        break;
                    case 7:
                        ncd.d(parcel);
                        break;
                    case 8:
                        ldd lddVar = (ldd) ncd.a(parcel, ldd.CREATOR);
                        ncd.d(parcel);
                        U(lddVar);
                        break;
                    case 9:
                        ncd.d(parcel);
                        break;
                }
                parcel2.writeNoException();
                break;
        }
        return true;
    }
}
