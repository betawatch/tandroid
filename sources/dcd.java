// default package

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class dcd extends d7d implements IInterface {
    public final /* synthetic */ byte b;
    public final /* synthetic */ gcd c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dcd(gcd gcdVar, byte b) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", (byte) 2);
        this.b = b;
        this.c = gcdVar;
    }

    @Override // d7d
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        gcd gcdVar = this.c;
        byte b = this.b;
        switch (i) {
            case 101:
                xbd.b(parcel);
                w3d.b();
                return false;
            case op7.m1 /* 102 */:
                Status status = (Status) xbd.a(parcel, Status.CREATOR);
                xbd.b(parcel);
                switch (b) {
                    case 0:
                        gcdVar.a(status);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
            case op7.n1 /* 103 */:
                Status status2 = (Status) xbd.a(parcel, Status.CREATOR);
                xbd.b(parcel);
                switch (b) {
                    case 1:
                        gcdVar.a(status2);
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
