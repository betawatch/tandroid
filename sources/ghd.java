// default package

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ghd extends gcd implements IInterface {
    public final /* synthetic */ byte b;
    public final /* synthetic */ jhd c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ghd(jhd jhdVar, byte b) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", (byte) 2);
        this.b = b;
        this.c = jhdVar;
    }

    @Override // gcd
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        jhd jhdVar = this.c;
        byte b = this.b;
        switch (i) {
            case 101:
                ahd.b(parcel);
                i8d.b();
                return false;
            case yt7.m1 /* 102 */:
                Status status = (Status) ahd.a(parcel, Status.CREATOR);
                ahd.b(parcel);
                switch (b) {
                    case 0:
                        jhdVar.a(status);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
            case yt7.n1 /* 103 */:
                Status status2 = (Status) ahd.a(parcel, Status.CREATOR);
                ahd.b(parcel);
                switch (b) {
                    case 1:
                        jhdVar.a(status2);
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
