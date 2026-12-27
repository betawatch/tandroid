// default package

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ggf extends dbf implements IInterface {
    public final /* synthetic */ byte b;
    public final /* synthetic */ jgf c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ggf(jgf jgfVar, byte b) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", (byte) 2);
        this.b = b;
        this.c = jgfVar;
    }

    @Override // dbf
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        jgf jgfVar = this.c;
        byte b = this.b;
        switch (i) {
            case 101:
                agf.b(parcel);
                yaf.a();
                return false;
            case e38.m1 /* 102 */:
                Status status = (Status) agf.a(parcel, Status.CREATOR);
                agf.b(parcel);
                switch (b) {
                    case 0:
                        jgfVar.a(status);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
            case e38.n1 /* 103 */:
                Status status2 = (Status) agf.a(parcel, Status.CREATOR);
                agf.b(parcel);
                switch (b) {
                    case 1:
                        jgfVar.a(status2);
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
