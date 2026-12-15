// default package

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ljd extends ked implements IInterface {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ojd c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ljd(ojd ojdVar, byte b) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", (byte) 2);
        this.b = b;
        this.c = ojdVar;
    }

    @Override // ked
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        ojd ojdVar = this.c;
        byte b = this.b;
        switch (i) {
            case 101:
                fjd.b(parcel);
                oad.b();
                return false;
            case ov7.m1 /* 102 */:
                Status status = (Status) fjd.a(parcel, Status.CREATOR);
                fjd.b(parcel);
                switch (b) {
                    case 0:
                        ojdVar.a(status);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
            case ov7.n1 /* 103 */:
                Status status2 = (Status) fjd.a(parcel, Status.CREATOR);
                fjd.b(parcel);
                switch (b) {
                    case 1:
                        ojdVar.a(status2);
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
