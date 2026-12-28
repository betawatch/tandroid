// default package

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class j3g extends n1g implements IInterface {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j3g(byte b) {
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

    public void T(Status status, jn7 jn7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void U(m5g m5gVar);

    public void V(Status status, ln7 ln7Var) {
        throw new UnsupportedOperationException();
    }

    @Override // n1g
    public final boolean b(int i, Parcel parcel, Parcel parcel2) {
        switch (this.b) {
            case 0:
                if (i == 1) {
                    Status status = (Status) o4g.a(parcel, Status.CREATOR);
                    jn7 jn7Var = (jn7) o4g.a(parcel, jn7.CREATOR);
                    o4g.d(parcel);
                    T(status, jn7Var);
                    break;
                } else if (i == 2) {
                    Status status2 = (Status) o4g.a(parcel, Status.CREATOR);
                    ln7 ln7Var = (ln7) o4g.a(parcel, ln7.CREATOR);
                    o4g.d(parcel);
                    V(status2, ln7Var);
                    break;
                } else {
                    if (i == 3) {
                        o4g.d(parcel);
                        i1g.a();
                    } else if (i == 4) {
                        o4g.d(parcel);
                        i1g.a();
                    }
                    break;
                }
            default:
                switch (i) {
                    case 3:
                        o4g.d(parcel);
                        break;
                    case 4:
                        o4g.d(parcel);
                        break;
                    case 6:
                        o4g.d(parcel);
                        break;
                    case 7:
                        o4g.d(parcel);
                        break;
                    case 8:
                        m5g m5gVar = (m5g) o4g.a(parcel, m5g.CREATOR);
                        o4g.d(parcel);
                        U(m5gVar);
                        break;
                    case 9:
                        o4g.d(parcel);
                        break;
                }
                parcel2.writeNoException();
                break;
        }
        return true;
    }
}
