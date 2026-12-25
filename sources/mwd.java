// default package

import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class mwd extends oqd implements IInterface {
    public mwd() {
        super("com.google.android.gms.wearable.internal.IWearableCallbacks", (byte) 12);
    }

    public void T(j4f j4fVar) {
        throw new UnsupportedOperationException();
    }

    public void U() {
        throw new UnsupportedOperationException();
    }

    @Override // oqd
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                throw bxb.n(parcel);
            case 3:
                throw bxb.n(parcel);
            case 4:
                throw bxb.n(parcel);
            case 5:
                throw bxb.n(parcel);
            case 6:
                throw bxb.n(parcel);
            case 7:
                j4f j4fVar = (j4f) j8e.a(parcel, j4f.CREATOR);
                j8e.b(parcel);
                T(j4fVar);
                break;
            case 8:
                throw bxb.n(parcel);
            case 9:
                throw bxb.n(parcel);
            case 10:
                throw bxb.n(parcel);
            case 11:
                j8e.b(parcel);
                U();
                break;
            case 12:
                throw bxb.n(parcel);
            case 13:
                throw bxb.n(parcel);
            case 14:
                throw bxb.n(parcel);
            case 15:
                throw bxb.n(parcel);
            case 16:
                throw bxb.n(parcel);
            case 17:
                throw bxb.n(parcel);
            case 18:
                throw bxb.n(parcel);
            case 19:
                throw bxb.n(parcel);
            case 20:
                throw bxb.n(parcel);
            case 21:
            case 24:
            case 25:
            case 31:
            case 32:
            case 33:
            default:
                return false;
            case 22:
                throw bxb.n(parcel);
            case 23:
                throw bxb.n(parcel);
            case 26:
                throw bxb.n(parcel);
            case 27:
                throw bxb.n(parcel);
            case 28:
                throw bxb.n(parcel);
            case 29:
                throw bxb.n(parcel);
            case v28.S /* 30 */:
                throw bxb.n(parcel);
            case 34:
                throw bxb.n(parcel);
            case 35:
                throw bxb.n(parcel);
            case 36:
                throw bxb.n(parcel);
            case 37:
                throw bxb.n(parcel);
            case 38:
                throw bxb.n(parcel);
            case 39:
                throw bxb.n(parcel);
            case 40:
                throw bxb.n(parcel);
        }
        parcel2.writeNoException();
        return true;
    }
}
