// default package

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class qbd extends r6d implements IInterface {
    public final /* synthetic */ byte b;
    public final /* synthetic */ tbd c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qbd(tbd tbdVar, byte b) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", (byte) 2);
        this.b = b;
        this.c = tbdVar;
    }

    @Override // r6d
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        tbd tbdVar = this.c;
        byte b = this.b;
        switch (i) {
            case 101:
                kbd.b(parcel);
                m6d.a();
                return false;
            case ep7.m1 /* 102 */:
                Status status = (Status) kbd.a(parcel, Status.CREATOR);
                kbd.b(parcel);
                switch (b) {
                    case 0:
                        tbdVar.a(status);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
            case ep7.n1 /* 103 */:
                Status status2 = (Status) kbd.a(parcel, Status.CREATOR);
                kbd.b(parcel);
                switch (b) {
                    case 1:
                        tbdVar.a(status2);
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
