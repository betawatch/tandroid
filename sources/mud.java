// default package

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class mud extends jpd implements IInterface {
    public final /* synthetic */ byte b;
    public final /* synthetic */ pud c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mud(pud pudVar, byte b) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", (byte) 2);
        this.b = b;
        this.c = pudVar;
    }

    @Override // jpd
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        pud pudVar = this.c;
        byte b = this.b;
        switch (i) {
            case 101:
                gud.b(parcel);
                hpd.a();
                return false;
            case v18.m1 /* 102 */:
                Status status = (Status) gud.a(parcel, Status.CREATOR);
                gud.b(parcel);
                switch (b) {
                    case 0:
                        pudVar.a(status);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
            case v18.n1 /* 103 */:
                Status status2 = (Status) gud.a(parcel, Status.CREATOR);
                gud.b(parcel);
                switch (b) {
                    case 1:
                        pudVar.a(status2);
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
