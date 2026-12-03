// default package

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class mfd extends mad implements IInterface {
    public final /* synthetic */ byte b;
    public final /* synthetic */ pfd c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mfd(pfd pfdVar, byte b) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", (byte) 2);
        this.b = b;
        this.c = pfdVar;
    }

    @Override // mad
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        pfd pfdVar = this.c;
        byte b = this.b;
        switch (i) {
            case 101:
                gfd.b(parcel);
                h7d.b();
                return false;
            case es7.m1 /* 102 */:
                Status status = (Status) gfd.a(parcel, Status.CREATOR);
                gfd.b(parcel);
                switch (b) {
                    case 0:
                        pfdVar.a(status);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
            case es7.n1 /* 103 */:
                Status status2 = (Status) gfd.a(parcel, Status.CREATOR);
                gfd.b(parcel);
                switch (b) {
                    case 1:
                        pfdVar.a(status2);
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
