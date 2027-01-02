// default package

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class shg extends tcg implements IInterface {
    public final /* synthetic */ byte b;
    public final /* synthetic */ vhg c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public shg(vhg vhgVar, byte b) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", (byte) 2);
        this.b = b;
        this.c = vhgVar;
    }

    @Override // tcg
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        vhg vhgVar = this.c;
        byte b = this.b;
        switch (i) {
            case 101:
                mhg.b(parcel);
                tag.b();
                return false;
            case jq7.m1 /* 102 */:
                Status status = (Status) mhg.a(parcel, Status.CREATOR);
                mhg.b(parcel);
                switch (b) {
                    case 0:
                        vhgVar.a(status);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
            case jq7.n1 /* 103 */:
                Status status2 = (Status) mhg.a(parcel, Status.CREATOR);
                mhg.b(parcel);
                switch (b) {
                    case 1:
                        vhgVar.a(status2);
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
