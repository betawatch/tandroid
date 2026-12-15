// default package

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class rgd extends ved implements IInterface {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rgd(byte b) {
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

    public void T(Status status, ln7 ln7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void U(uid uidVar);

    public void V(Status status, nn7 nn7Var) {
        throw new UnsupportedOperationException();
    }

    @Override // ved
    public final boolean b(int i, Parcel parcel, Parcel parcel2) {
        switch (this.b) {
            case 0:
                if (i == 1) {
                    Status status = (Status) whd.a(parcel, Status.CREATOR);
                    ln7 ln7Var = (ln7) whd.a(parcel, ln7.CREATOR);
                    whd.d(parcel);
                    T(status, ln7Var);
                    break;
                } else if (i == 2) {
                    Status status2 = (Status) whd.a(parcel, Status.CREATOR);
                    nn7 nn7Var = (nn7) whd.a(parcel, nn7.CREATOR);
                    whd.d(parcel);
                    V(status2, nn7Var);
                    break;
                } else {
                    if (i == 3) {
                        whd.d(parcel);
                        zad.b();
                    } else if (i == 4) {
                        whd.d(parcel);
                        zad.b();
                    }
                    break;
                }
            default:
                switch (i) {
                    case 3:
                        whd.d(parcel);
                        break;
                    case 4:
                        whd.d(parcel);
                        break;
                    case 6:
                        whd.d(parcel);
                        break;
                    case 7:
                        whd.d(parcel);
                        break;
                    case 8:
                        uid uidVar = (uid) whd.a(parcel, uid.CREATOR);
                        whd.d(parcel);
                        U(uidVar);
                        break;
                    case 9:
                        whd.d(parcel);
                        break;
                }
                parcel2.writeNoException();
                break;
        }
        return true;
    }
}
