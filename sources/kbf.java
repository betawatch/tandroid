// default package

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class kbf extends o9f implements IInterface {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kbf(byte b) {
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

    public void T(Status status, yt7 yt7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void U(ndf ndfVar);

    public void V(Status status, au7 au7Var) {
        throw new UnsupportedOperationException();
    }

    @Override // o9f
    public final boolean b(int i, Parcel parcel, Parcel parcel2) {
        switch (this.b) {
            case 0:
                if (i == 1) {
                    Status status = (Status) pcf.a(parcel, Status.CREATOR);
                    yt7 yt7Var = (yt7) pcf.a(parcel, yt7.CREATOR);
                    pcf.d(parcel);
                    T(status, yt7Var);
                    break;
                } else if (i == 2) {
                    Status status2 = (Status) pcf.a(parcel, Status.CREATOR);
                    au7 au7Var = (au7) pcf.a(parcel, au7.CREATOR);
                    pcf.d(parcel);
                    V(status2, au7Var);
                    break;
                } else {
                    if (i == 3) {
                        pcf.d(parcel);
                        j9f.a();
                    } else if (i == 4) {
                        pcf.d(parcel);
                        j9f.a();
                    }
                    break;
                }
            default:
                switch (i) {
                    case 3:
                        pcf.d(parcel);
                        break;
                    case 4:
                        pcf.d(parcel);
                        break;
                    case 6:
                        pcf.d(parcel);
                        break;
                    case 7:
                        pcf.d(parcel);
                        break;
                    case 8:
                        ndf ndfVar = (ndf) pcf.a(parcel, ndf.CREATOR);
                        pcf.d(parcel);
                        U(ndfVar);
                        break;
                    case 9:
                        pcf.d(parcel);
                        break;
                }
                parcel2.writeNoException();
                break;
        }
        return true;
    }
}
