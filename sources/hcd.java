// default package

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class hcd extends lad implements IInterface {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hcd(byte b) {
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

    public void T(Status status, al7 al7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void U(ked kedVar);

    public void V(Status status, cl7 cl7Var) {
        throw new UnsupportedOperationException();
    }

    @Override // lad
    public final boolean b(int i, Parcel parcel, Parcel parcel2) {
        switch (this.b) {
            case 0:
                if (i == 1) {
                    Status status = (Status) mdd.a(parcel, Status.CREATOR);
                    al7 al7Var = (al7) mdd.a(parcel, al7.CREATOR);
                    mdd.d(parcel);
                    T(status, al7Var);
                    break;
                } else if (i == 2) {
                    Status status2 = (Status) mdd.a(parcel, Status.CREATOR);
                    cl7 cl7Var = (cl7) mdd.a(parcel, cl7.CREATOR);
                    mdd.d(parcel);
                    V(status2, cl7Var);
                    break;
                } else {
                    if (i == 3) {
                        mdd.d(parcel);
                        h7d.b();
                    } else if (i == 4) {
                        mdd.d(parcel);
                        h7d.b();
                    }
                    break;
                }
            default:
                switch (i) {
                    case 3:
                        mdd.d(parcel);
                        break;
                    case 4:
                        mdd.d(parcel);
                        break;
                    case 6:
                        mdd.d(parcel);
                        break;
                    case 7:
                        mdd.d(parcel);
                        break;
                    case 8:
                        ked kedVar = (ked) mdd.a(parcel, ked.CREATOR);
                        mdd.d(parcel);
                        U(kedVar);
                        break;
                    case 9:
                        mdd.d(parcel);
                        break;
                }
                parcel2.writeNoException();
                break;
        }
        return true;
    }
}
