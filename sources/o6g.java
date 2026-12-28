// default package

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class o6g extends n1g implements IInterface {
    public final /* synthetic */ byte b;
    public final /* synthetic */ r6g c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o6g(r6g r6gVar, byte b) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", (byte) 2);
        this.b = b;
        this.c = r6gVar;
    }

    @Override // n1g
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        r6g r6gVar = this.c;
        byte b = this.b;
        switch (i) {
            case 101:
                i6g.b(parcel);
                i1g.a();
                return false;
            case yv7.m1 /* 102 */:
                Status status = (Status) i6g.a(parcel, Status.CREATOR);
                i6g.b(parcel);
                switch (b) {
                    case 0:
                        r6gVar.a(status);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
            case yv7.n1 /* 103 */:
                Status status2 = (Status) i6g.a(parcel, Status.CREATOR);
                i6g.b(parcel);
                switch (b) {
                    case 1:
                        r6gVar.a(status2);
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
