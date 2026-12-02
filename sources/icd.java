// default package

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class icd extends mad implements IInterface {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public icd(byte b) {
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

    public abstract void U(led ledVar);

    public void V(Status status, cl7 cl7Var) {
        throw new UnsupportedOperationException();
    }

    @Override // mad
    public final boolean b(int i, Parcel parcel, Parcel parcel2) {
        switch (this.b) {
            case 0:
                if (i == 1) {
                    Status status = (Status) ndd.a(parcel, Status.CREATOR);
                    al7 al7Var = (al7) ndd.a(parcel, al7.CREATOR);
                    ndd.d(parcel);
                    T(status, al7Var);
                    break;
                } else if (i == 2) {
                    Status status2 = (Status) ndd.a(parcel, Status.CREATOR);
                    cl7 cl7Var = (cl7) ndd.a(parcel, cl7.CREATOR);
                    ndd.d(parcel);
                    V(status2, cl7Var);
                    break;
                } else {
                    if (i == 3) {
                        ndd.d(parcel);
                        h7d.b();
                    } else if (i == 4) {
                        ndd.d(parcel);
                        h7d.b();
                    }
                    break;
                }
            default:
                switch (i) {
                    case 3:
                        ndd.d(parcel);
                        break;
                    case 4:
                        ndd.d(parcel);
                        break;
                    case 6:
                        ndd.d(parcel);
                        break;
                    case 7:
                        ndd.d(parcel);
                        break;
                    case 8:
                        led ledVar = (led) ndd.a(parcel, led.CREATOR);
                        ndd.d(parcel);
                        U(ledVar);
                        break;
                    case 9:
                        ndd.d(parcel);
                        break;
                }
                parcel2.writeNoException();
                break;
        }
        return true;
    }
}
