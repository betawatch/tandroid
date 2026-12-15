// default package

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ujd extends ted implements IInterface {
    public final /* synthetic */ byte b;
    public final /* synthetic */ xjd c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ujd(xjd xjdVar, byte b) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", (byte) 2);
        this.b = b;
        this.c = xjdVar;
    }

    @Override // ted
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        xjd xjdVar = this.c;
        byte b = this.b;
        switch (i) {
            case 101:
                ojd.b(parcel);
                xad.b();
                return false;
            case rv7.m1 /* 102 */:
                Status status = (Status) ojd.a(parcel, Status.CREATOR);
                ojd.b(parcel);
                switch (b) {
                    case 0:
                        xjdVar.a(status);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
            case rv7.n1 /* 103 */:
                Status status2 = (Status) ojd.a(parcel, Status.CREATOR);
                ojd.b(parcel);
                switch (b) {
                    case 1:
                        xjdVar.a(status2);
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
