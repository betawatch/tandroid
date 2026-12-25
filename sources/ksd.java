// default package

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class ksd extends oqd implements IInterface {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ksd(byte b) {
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

    public void T(Status status, cu7 cu7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void U(nud nudVar);

    public void V(Status status, eu7 eu7Var) {
        throw new UnsupportedOperationException();
    }

    @Override // oqd
    public final boolean b(int i, Parcel parcel, Parcel parcel2) {
        switch (this.b) {
            case 0:
                if (i == 1) {
                    Status status = (Status) ptd.a(parcel, Status.CREATOR);
                    cu7 cu7Var = (cu7) ptd.a(parcel, cu7.CREATOR);
                    ptd.d(parcel);
                    T(status, cu7Var);
                    break;
                } else if (i == 2) {
                    Status status2 = (Status) ptd.a(parcel, Status.CREATOR);
                    eu7 eu7Var = (eu7) ptd.a(parcel, eu7.CREATOR);
                    ptd.d(parcel);
                    V(status2, eu7Var);
                    break;
                } else {
                    if (i == 3) {
                        ptd.d(parcel);
                        pod.b();
                    } else if (i == 4) {
                        ptd.d(parcel);
                        pod.b();
                    }
                    break;
                }
            default:
                switch (i) {
                    case 3:
                        ptd.d(parcel);
                        break;
                    case 4:
                        ptd.d(parcel);
                        break;
                    case 6:
                        ptd.d(parcel);
                        break;
                    case 7:
                        ptd.d(parcel);
                        break;
                    case 8:
                        nud nudVar = (nud) ptd.a(parcel, nud.CREATOR);
                        ptd.d(parcel);
                        U(nudVar);
                        break;
                    case 9:
                        ptd.d(parcel);
                        break;
                }
                parcel2.writeNoException();
                break;
        }
        return true;
    }
}
