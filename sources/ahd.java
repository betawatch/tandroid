// default package

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ahd extends acd implements IInterface {
    public final /* synthetic */ byte b;
    public final /* synthetic */ dhd c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ahd(dhd dhdVar, byte b) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", (byte) 2);
        this.b = b;
        this.c = dhdVar;
    }

    @Override // acd
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        dhd dhdVar = this.c;
        byte b = this.b;
        switch (i) {
            case 101:
                ugd.b(parcel);
                b8d.b();
                return false;
            case rt7.m1 /* 102 */:
                Status status = (Status) ugd.a(parcel, Status.CREATOR);
                ugd.b(parcel);
                switch (b) {
                    case 0:
                        dhdVar.a(status);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
            case rt7.n1 /* 103 */:
                Status status2 = (Status) ugd.a(parcel, Status.CREATOR);
                ugd.b(parcel);
                switch (b) {
                    case 1:
                        dhdVar.a(status2);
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
