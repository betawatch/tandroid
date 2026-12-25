// default package

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class qvd extends oqd implements IInterface {
    public final /* synthetic */ byte b;
    public final /* synthetic */ tvd c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qvd(tvd tvdVar, byte b) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", (byte) 2);
        this.b = b;
        this.c = tvdVar;
    }

    @Override // oqd
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        tvd tvdVar = this.c;
        byte b = this.b;
        switch (i) {
            case 101:
                kvd.b(parcel);
                pod.b();
                return false;
            case v28.m1 /* 102 */:
                Status status = (Status) kvd.a(parcel, Status.CREATOR);
                kvd.b(parcel);
                switch (b) {
                    case 0:
                        tvdVar.a(status);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
            case v28.n1 /* 103 */:
                Status status2 = (Status) kvd.a(parcel, Status.CREATOR);
                kvd.b(parcel);
                switch (b) {
                    case 1:
                        tvdVar.a(status2);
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
