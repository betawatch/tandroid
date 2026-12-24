// default package

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class ttd extends xrd implements IInterface {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ttd(byte b) {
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

    public void T(Status status, qu7 qu7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void U(wvd wvdVar);

    public void V(Status status, su7 su7Var) {
        throw new UnsupportedOperationException();
    }

    @Override // xrd
    public final boolean b(int i, Parcel parcel, Parcel parcel2) {
        switch (this.b) {
            case 0:
                if (i == 1) {
                    Status status = (Status) yud.a(parcel, Status.CREATOR);
                    qu7 qu7Var = (qu7) yud.a(parcel, qu7.CREATOR);
                    yud.d(parcel);
                    T(status, qu7Var);
                    break;
                } else if (i == 2) {
                    Status status2 = (Status) yud.a(parcel, Status.CREATOR);
                    su7 su7Var = (su7) yud.a(parcel, su7.CREATOR);
                    yud.d(parcel);
                    V(status2, su7Var);
                    break;
                } else {
                    if (i == 3) {
                        yud.d(parcel);
                        uod.b();
                    } else if (i == 4) {
                        yud.d(parcel);
                        uod.b();
                    }
                    break;
                }
            default:
                switch (i) {
                    case 3:
                        yud.d(parcel);
                        break;
                    case 4:
                        yud.d(parcel);
                        break;
                    case 6:
                        yud.d(parcel);
                        break;
                    case 7:
                        yud.d(parcel);
                        break;
                    case 8:
                        wvd wvdVar = (wvd) yud.a(parcel, wvd.CREATOR);
                        yud.d(parcel);
                        U(wvdVar);
                        break;
                    case 9:
                        yud.d(parcel);
                        break;
                }
                parcel2.writeNoException();
                break;
        }
        return true;
    }
}
