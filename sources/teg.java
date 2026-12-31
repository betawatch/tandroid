// default package

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class teg extends xcg implements IInterface {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public teg(byte b) {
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

    public void T(Status status, ik7 ik7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void U(xgg xggVar);

    public void V(Status status, kk7 kk7Var) {
        throw new UnsupportedOperationException();
    }

    @Override // xcg
    public final boolean b(int i, Parcel parcel, Parcel parcel2) {
        switch (this.b) {
            case 0:
                if (i == 1) {
                    Status status = (Status) yfg.a(parcel, Status.CREATOR);
                    ik7 ik7Var = (ik7) yfg.a(parcel, ik7.CREATOR);
                    yfg.d(parcel);
                    T(status, ik7Var);
                    break;
                } else if (i == 2) {
                    Status status2 = (Status) yfg.a(parcel, Status.CREATOR);
                    kk7 kk7Var = (kk7) yfg.a(parcel, kk7.CREATOR);
                    yfg.d(parcel);
                    V(status2, kk7Var);
                    break;
                } else {
                    if (i == 3) {
                        yfg.d(parcel);
                        scg.a();
                    } else if (i == 4) {
                        yfg.d(parcel);
                        scg.a();
                    }
                    break;
                }
            default:
                switch (i) {
                    case 3:
                        yfg.d(parcel);
                        break;
                    case 4:
                        yfg.d(parcel);
                        break;
                    case 6:
                        yfg.d(parcel);
                        break;
                    case 7:
                        yfg.d(parcel);
                        break;
                    case 8:
                        xgg xggVar = (xgg) yfg.a(parcel, xgg.CREATOR);
                        yfg.d(parcel);
                        U(xggVar);
                        break;
                    case 9:
                        yfg.d(parcel);
                        break;
                }
                parcel2.writeNoException();
                break;
        }
        return true;
    }
}
