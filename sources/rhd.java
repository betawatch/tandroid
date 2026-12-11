// default package

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class rhd extends scd implements IInterface {
    public final /* synthetic */ byte b;
    public final /* synthetic */ uhd c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rhd(uhd uhdVar, byte b) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", (byte) 2);
        this.b = b;
        this.c = uhdVar;
    }

    @Override // scd
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        uhd uhdVar = this.c;
        byte b = this.b;
        switch (i) {
            case 101:
                lhd.b(parcel);
                t8d.b();
                return false;
            case ru7.m1 /* 102 */:
                Status status = (Status) lhd.a(parcel, Status.CREATOR);
                lhd.b(parcel);
                switch (b) {
                    case 0:
                        uhdVar.a(status);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
            case ru7.n1 /* 103 */:
                Status status2 = (Status) lhd.a(parcel, Status.CREATOR);
                lhd.b(parcel);
                switch (b) {
                    case 1:
                        uhdVar.a(status2);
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
