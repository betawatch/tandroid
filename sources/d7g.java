// default package

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class d7g extends h5g implements IInterface {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7g(byte b) {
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

    public void T(Status status, oo7 oo7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void U(g9g g9gVar);

    public void V(Status status, qo7 qo7Var) {
        throw new UnsupportedOperationException();
    }

    @Override // h5g
    public final boolean b(int i, Parcel parcel, Parcel parcel2) {
        switch (this.b) {
            case 0:
                if (i == 1) {
                    Status status = (Status) i8g.a(parcel, Status.CREATOR);
                    oo7 oo7Var = (oo7) i8g.a(parcel, oo7.CREATOR);
                    i8g.d(parcel);
                    T(status, oo7Var);
                    break;
                } else if (i == 2) {
                    Status status2 = (Status) i8g.a(parcel, Status.CREATOR);
                    qo7 qo7Var = (qo7) i8g.a(parcel, qo7.CREATOR);
                    i8g.d(parcel);
                    V(status2, qo7Var);
                    break;
                } else {
                    if (i == 3) {
                        i8g.d(parcel);
                        i3g.b();
                    } else if (i == 4) {
                        i8g.d(parcel);
                        i3g.b();
                    }
                    break;
                }
            default:
                switch (i) {
                    case 3:
                        i8g.d(parcel);
                        break;
                    case 4:
                        i8g.d(parcel);
                        break;
                    case 6:
                        i8g.d(parcel);
                        break;
                    case 7:
                        i8g.d(parcel);
                        break;
                    case 8:
                        g9g g9gVar = (g9g) i8g.a(parcel, g9g.CREATOR);
                        i8g.d(parcel);
                        U(g9gVar);
                        break;
                    case 9:
                        i8g.d(parcel);
                        break;
                }
                parcel2.writeNoException();
                break;
        }
        return true;
    }
}
