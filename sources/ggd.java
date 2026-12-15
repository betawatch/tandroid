// default package

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class ggd extends ked implements IInterface {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ggd(byte b) {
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

    public void T(Status status, hn7 hn7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void U(jid jidVar);

    public void V(Status status, jn7 jn7Var) {
        throw new UnsupportedOperationException();
    }

    @Override // ked
    public final boolean b(int i, Parcel parcel, Parcel parcel2) {
        switch (this.b) {
            case 0:
                if (i == 1) {
                    Status status = (Status) lhd.a(parcel, Status.CREATOR);
                    hn7 hn7Var = (hn7) lhd.a(parcel, hn7.CREATOR);
                    lhd.d(parcel);
                    T(status, hn7Var);
                    break;
                } else if (i == 2) {
                    Status status2 = (Status) lhd.a(parcel, Status.CREATOR);
                    jn7 jn7Var = (jn7) lhd.a(parcel, jn7.CREATOR);
                    lhd.d(parcel);
                    V(status2, jn7Var);
                    break;
                } else {
                    if (i == 3) {
                        lhd.d(parcel);
                        oad.b();
                    } else if (i == 4) {
                        lhd.d(parcel);
                        oad.b();
                    }
                    break;
                }
            default:
                switch (i) {
                    case 3:
                        lhd.d(parcel);
                        break;
                    case 4:
                        lhd.d(parcel);
                        break;
                    case 6:
                        lhd.d(parcel);
                        break;
                    case 7:
                        lhd.d(parcel);
                        break;
                    case 8:
                        jid jidVar = (jid) lhd.a(parcel, jid.CREATOR);
                        lhd.d(parcel);
                        U(jidVar);
                        break;
                    case 9:
                        lhd.d(parcel);
                        break;
                }
                parcel2.writeNoException();
                break;
        }
        return true;
    }
}
