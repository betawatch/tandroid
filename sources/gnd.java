// default package

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class gnd extends hid implements IInterface {
    public final /* synthetic */ byte b;
    public final /* synthetic */ jnd c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gnd(jnd jndVar, byte b) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", (byte) 2);
        this.b = b;
        this.c = jndVar;
    }

    @Override // hid
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        jnd jndVar = this.c;
        byte b = this.b;
        switch (i) {
            case 101:
                and.b(parcel);
                hed.b();
                return false;
            case xw7.m1 /* 102 */:
                Status status = (Status) and.a(parcel, Status.CREATOR);
                and.b(parcel);
                switch (b) {
                    case 0:
                        jndVar.a(status);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
            case xw7.n1 /* 103 */:
                Status status2 = (Status) and.a(parcel, Status.CREATOR);
                and.b(parcel);
                switch (b) {
                    case 1:
                        jndVar.a(status2);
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
