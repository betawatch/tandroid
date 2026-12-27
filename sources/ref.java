// default package

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ref extends o9f implements IInterface {
    public final /* synthetic */ byte b;
    public final /* synthetic */ uef c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ref(uef uefVar, byte b) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", (byte) 2);
        this.b = b;
        this.c = uefVar;
    }

    @Override // o9f
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        uef uefVar = this.c;
        byte b = this.b;
        switch (i) {
            case 101:
                lef.b(parcel);
                j9f.a();
                return false;
            case q28.m1 /* 102 */:
                Status status = (Status) lef.a(parcel, Status.CREATOR);
                lef.b(parcel);
                switch (b) {
                    case 0:
                        uefVar.a(status);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
            case q28.n1 /* 103 */:
                Status status2 = (Status) lef.a(parcel, Status.CREATOR);
                lef.b(parcel);
                switch (b) {
                    case 1:
                        uefVar.a(status2);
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
