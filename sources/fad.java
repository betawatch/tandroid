// default package

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class fad extends j8d implements IInterface {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fad(byte b) {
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

    public void T(Status status, gj7 gj7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void U(icd icdVar);

    public void V(Status status, ij7 ij7Var) {
        throw new UnsupportedOperationException();
    }

    @Override // j8d
    public final boolean b(int i, Parcel parcel, Parcel parcel2) {
        switch (this.b) {
            case 0:
                if (i == 1) {
                    Status status = (Status) kbd.a(parcel, Status.CREATOR);
                    gj7 gj7Var = (gj7) kbd.a(parcel, gj7.CREATOR);
                    kbd.d(parcel);
                    T(status, gj7Var);
                    break;
                } else if (i == 2) {
                    Status status2 = (Status) kbd.a(parcel, Status.CREATOR);
                    ij7 ij7Var = (ij7) kbd.a(parcel, ij7.CREATOR);
                    kbd.d(parcel);
                    V(status2, ij7Var);
                    break;
                } else {
                    if (i == 3) {
                        kbd.d(parcel);
                        p4d.b();
                    } else if (i == 4) {
                        kbd.d(parcel);
                        p4d.b();
                    }
                    break;
                }
            default:
                switch (i) {
                    case 3:
                        kbd.d(parcel);
                        break;
                    case 4:
                        kbd.d(parcel);
                        break;
                    case 6:
                        kbd.d(parcel);
                        break;
                    case 7:
                        kbd.d(parcel);
                        break;
                    case 8:
                        icd icdVar = (icd) kbd.a(parcel, icd.CREATOR);
                        kbd.d(parcel);
                        U(icdVar);
                        break;
                    case 9:
                        kbd.d(parcel);
                        break;
                }
                parcel2.writeNoException();
                break;
        }
        return true;
    }
}
