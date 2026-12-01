// default package

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class jbd extends n9d implements IInterface {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jbd(byte b) {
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

    public void T(Status status, hk7 hk7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void U(mdd mddVar);

    public void V(Status status, jk7 jk7Var) {
        throw new UnsupportedOperationException();
    }

    @Override // n9d
    public final boolean b(int i, Parcel parcel, Parcel parcel2) {
        switch (this.b) {
            case 0:
                if (i == 1) {
                    Status status = (Status) ocd.a(parcel, Status.CREATOR);
                    hk7 hk7Var = (hk7) ocd.a(parcel, hk7.CREATOR);
                    ocd.d(parcel);
                    T(status, hk7Var);
                    break;
                } else if (i == 2) {
                    Status status2 = (Status) ocd.a(parcel, Status.CREATOR);
                    jk7 jk7Var = (jk7) ocd.a(parcel, jk7.CREATOR);
                    ocd.d(parcel);
                    V(status2, jk7Var);
                    break;
                } else {
                    if (i == 3) {
                        ocd.d(parcel);
                        u5d.b();
                    } else if (i == 4) {
                        ocd.d(parcel);
                        u5d.b();
                    }
                    break;
                }
            default:
                switch (i) {
                    case 3:
                        ocd.d(parcel);
                        break;
                    case 4:
                        ocd.d(parcel);
                        break;
                    case 6:
                        ocd.d(parcel);
                        break;
                    case 7:
                        ocd.d(parcel);
                        break;
                    case 8:
                        mdd mddVar = (mdd) ocd.a(parcel, mdd.CREATOR);
                        ocd.d(parcel);
                        U(mddVar);
                        break;
                    case 9:
                        ocd.d(parcel);
                        break;
                }
                parcel2.writeNoException();
                break;
        }
        return true;
    }
}
