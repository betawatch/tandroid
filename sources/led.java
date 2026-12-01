// default package

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class led extends m9d implements IInterface {
    public final /* synthetic */ byte b;
    public final /* synthetic */ oed c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public led(oed oedVar, byte b) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", (byte) 2);
        this.b = b;
        this.c = oedVar;
    }

    @Override // m9d
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        oed oedVar = this.c;
        byte b = this.b;
        switch (i) {
            case 101:
                fed.b(parcel);
                s5d.b();
                return false;
            case nr7.m1 /* 102 */:
                Status status = (Status) fed.a(parcel, Status.CREATOR);
                fed.b(parcel);
                switch (b) {
                    case 0:
                        oedVar.a(status);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
            case nr7.n1 /* 103 */:
                Status status2 = (Status) fed.a(parcel, Status.CREATOR);
                fed.b(parcel);
                switch (b) {
                    case 1:
                        oedVar.a(status2);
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
