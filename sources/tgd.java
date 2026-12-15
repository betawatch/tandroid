// default package

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class tgd extends xed implements IInterface {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tgd(byte b) {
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

    public void T(Status status, nn7 nn7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void U(wid widVar);

    public void V(Status status, pn7 pn7Var) {
        throw new UnsupportedOperationException();
    }

    @Override // xed
    public final boolean b(int i, Parcel parcel, Parcel parcel2) {
        switch (this.b) {
            case 0:
                if (i == 1) {
                    Status status = (Status) yhd.a(parcel, Status.CREATOR);
                    nn7 nn7Var = (nn7) yhd.a(parcel, nn7.CREATOR);
                    yhd.d(parcel);
                    T(status, nn7Var);
                    break;
                } else if (i == 2) {
                    Status status2 = (Status) yhd.a(parcel, Status.CREATOR);
                    pn7 pn7Var = (pn7) yhd.a(parcel, pn7.CREATOR);
                    yhd.d(parcel);
                    V(status2, pn7Var);
                    break;
                } else {
                    if (i == 3) {
                        yhd.d(parcel);
                        bbd.b();
                    } else if (i == 4) {
                        yhd.d(parcel);
                        bbd.b();
                    }
                    break;
                }
            default:
                switch (i) {
                    case 3:
                        yhd.d(parcel);
                        break;
                    case 4:
                        yhd.d(parcel);
                        break;
                    case 6:
                        yhd.d(parcel);
                        break;
                    case 7:
                        yhd.d(parcel);
                        break;
                    case 8:
                        wid widVar = (wid) yhd.a(parcel, wid.CREATOR);
                        yhd.d(parcel);
                        U(widVar);
                        break;
                    case 9:
                        yhd.d(parcel);
                        break;
                }
                parcel2.writeNoException();
                break;
        }
        return true;
    }
}
