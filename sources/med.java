// default package

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class med extends n9d implements IInterface {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ped c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public med(ped pedVar, byte b) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", (byte) 2);
        this.b = b;
        this.c = pedVar;
    }

    @Override // n9d
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        ped pedVar = this.c;
        byte b = this.b;
        switch (i) {
            case 101:
                ged.b(parcel);
                u5d.b();
                return false;
            case or7.m1 /* 102 */:
                Status status = (Status) ged.a(parcel, Status.CREATOR);
                ged.b(parcel);
                switch (b) {
                    case 0:
                        pedVar.a(status);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
            case or7.n1 /* 103 */:
                Status status2 = (Status) ged.a(parcel, Status.CREATOR);
                ged.b(parcel);
                switch (b) {
                    case 1:
                        pedVar.a(status2);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
