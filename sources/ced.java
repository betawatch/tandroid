// default package

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class ced extends gcd implements IInterface {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ced(byte b) {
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

    public void T(Status status, rl7 rl7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void U(fgd fgdVar);

    public void V(Status status, tl7 tl7Var) {
        throw new UnsupportedOperationException();
    }

    @Override // gcd
    public final boolean b(int i, Parcel parcel, Parcel parcel2) {
        switch (this.b) {
            case 0:
                if (i == 1) {
                    Status status = (Status) hfd.a(parcel, Status.CREATOR);
                    rl7 rl7Var = (rl7) hfd.a(parcel, rl7.CREATOR);
                    hfd.d(parcel);
                    T(status, rl7Var);
                    break;
                } else if (i == 2) {
                    Status status2 = (Status) hfd.a(parcel, Status.CREATOR);
                    tl7 tl7Var = (tl7) hfd.a(parcel, tl7.CREATOR);
                    hfd.d(parcel);
                    V(status2, tl7Var);
                    break;
                } else {
                    if (i == 3) {
                        hfd.d(parcel);
                        i8d.b();
                    } else if (i == 4) {
                        hfd.d(parcel);
                        i8d.b();
                    }
                    break;
                }
            default:
                switch (i) {
                    case 3:
                        hfd.d(parcel);
                        break;
                    case 4:
                        hfd.d(parcel);
                        break;
                    case 6:
                        hfd.d(parcel);
                        break;
                    case 7:
                        hfd.d(parcel);
                        break;
                    case 8:
                        fgd fgdVar = (fgd) hfd.a(parcel, fgd.CREATOR);
                        hfd.d(parcel);
                        U(fgdVar);
                        break;
                    case 9:
                        hfd.d(parcel);
                        break;
                }
                parcel2.writeNoException();
                break;
        }
        return true;
    }
}
