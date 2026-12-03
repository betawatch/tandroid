// default package

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class lfd extends lad implements IInterface {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ofd c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lfd(ofd ofdVar, byte b) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", (byte) 2);
        this.b = b;
        this.c = ofdVar;
    }

    @Override // lad
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        ofd ofdVar = this.c;
        byte b = this.b;
        switch (i) {
            case 101:
                ffd.b(parcel);
                g7d.b();
                return false;
            case ds7.m1 /* 102 */:
                Status status = (Status) ffd.a(parcel, Status.CREATOR);
                ffd.b(parcel);
                switch (b) {
                    case 0:
                        ofdVar.a(status);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
            case ds7.n1 /* 103 */:
                Status status2 = (Status) ffd.a(parcel, Status.CREATOR);
                ffd.b(parcel);
                switch (b) {
                    case 1:
                        ofdVar.a(status2);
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
