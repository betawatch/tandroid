// default package

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class jdd extends j8d implements IInterface {
    public final /* synthetic */ byte b;
    public final /* synthetic */ mdd c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jdd(mdd mddVar, byte b) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", (byte) 2);
        this.b = b;
        this.c = mddVar;
    }

    @Override // j8d
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        mdd mddVar = this.c;
        byte b = this.b;
        switch (i) {
            case 101:
                ddd.b(parcel);
                p4d.b();
                return false;
            case lq7.m1 /* 102 */:
                Status status = (Status) ddd.a(parcel, Status.CREATOR);
                ddd.b(parcel);
                switch (b) {
                    case 0:
                        mddVar.a(status);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
            case lq7.n1 /* 103 */:
                Status status2 = (Status) ddd.a(parcel, Status.CREATOR);
                ddd.b(parcel);
                switch (b) {
                    case 1:
                        mddVar.a(status2);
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
