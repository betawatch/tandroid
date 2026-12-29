// default package

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class iag extends h5g implements IInterface {
    public final /* synthetic */ byte b;
    public final /* synthetic */ lag c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iag(lag lagVar, byte b) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", (byte) 2);
        this.b = b;
        this.c = lagVar;
    }

    @Override // h5g
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        lag lagVar = this.c;
        byte b = this.b;
        switch (i) {
            case 101:
                cag.b(parcel);
                i3g.b();
                return false;
            case ex7.m1 /* 102 */:
                Status status = (Status) cag.a(parcel, Status.CREATOR);
                cag.b(parcel);
                switch (b) {
                    case 0:
                        lagVar.a(status);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
            case ex7.n1 /* 103 */:
                Status status2 = (Status) cag.a(parcel, Status.CREATOR);
                cag.b(parcel);
                switch (b) {
                    case 1:
                        lagVar.a(status2);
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
