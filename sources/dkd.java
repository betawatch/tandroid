// default package

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class dkd extends hid implements IInterface {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dkd(byte b) {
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

    public void T(Status status, po7 po7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void U(gmd gmdVar);

    public void V(Status status, ro7 ro7Var) {
        throw new UnsupportedOperationException();
    }

    @Override // hid
    public final boolean b(int i, Parcel parcel, Parcel parcel2) {
        switch (this.b) {
            case 0:
                if (i == 1) {
                    Status status = (Status) ild.a(parcel, Status.CREATOR);
                    po7 po7Var = (po7) ild.a(parcel, po7.CREATOR);
                    ild.d(parcel);
                    T(status, po7Var);
                    break;
                } else if (i == 2) {
                    Status status2 = (Status) ild.a(parcel, Status.CREATOR);
                    ro7 ro7Var = (ro7) ild.a(parcel, ro7.CREATOR);
                    ild.d(parcel);
                    V(status2, ro7Var);
                    break;
                } else {
                    if (i == 3) {
                        ild.d(parcel);
                        hed.b();
                    } else if (i == 4) {
                        ild.d(parcel);
                        hed.b();
                    }
                    break;
                }
            default:
                switch (i) {
                    case 3:
                        ild.d(parcel);
                        break;
                    case 4:
                        ild.d(parcel);
                        break;
                    case 6:
                        ild.d(parcel);
                        break;
                    case 7:
                        ild.d(parcel);
                        break;
                    case 8:
                        gmd gmdVar = (gmd) ild.a(parcel, gmd.CREATOR);
                        ild.d(parcel);
                        U(gmdVar);
                        break;
                    case 9:
                        ild.d(parcel);
                        break;
                }
                parcel2.writeNoException();
                break;
        }
        return true;
    }
}
