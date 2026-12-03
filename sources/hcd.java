// default package

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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

    public void T(Status status, zk7 zk7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void U(ked kedVar);

    public void V(Status status, bl7 bl7Var) {
        throw new UnsupportedOperationException();
    }

    @Override // lad
    public final boolean b(int i, Parcel parcel, Parcel parcel2) {
        switch (this.b) {
            case 0:
                if (i == 1) {
                    Status status = (Status) mdd.a(parcel, Status.CREATOR);
                    zk7 zk7Var = (zk7) mdd.a(parcel, zk7.CREATOR);
                    mdd.d(parcel);
                    T(status, zk7Var);
                    break;
                } else if (i == 2) {
                    Status status2 = (Status) mdd.a(parcel, Status.CREATOR);
                    bl7 bl7Var = (bl7) mdd.a(parcel, bl7.CREATOR);
                    mdd.d(parcel);
                    V(status2, bl7Var);
                    break;
                } else {
                    if (i == 3) {
                        mdd.d(parcel);
                        g7d.b();
                    } else if (i == 4) {
                        mdd.d(parcel);
                        g7d.b();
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
