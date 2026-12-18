// default package

import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class hvd extends jpd implements IInterface {
    public hvd() {
        super("com.google.android.gms.wearable.internal.IWearableCallbacks", (byte) 12);
    }

    public void T(f3f f3fVar) {
        throw new UnsupportedOperationException();
    }

    public void U() {
        throw new UnsupportedOperationException();
    }

    @Override // jpd
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                throw cyb.k(parcel);
            case 3:
                throw cyb.k(parcel);
            case 4:
                throw cyb.k(parcel);
            case 5:
                throw cyb.k(parcel);
            case 6:
                throw cyb.k(parcel);
            case 7:
                f3f f3fVar = (f3f) d7e.a(parcel, f3f.CREATOR);
                d7e.b(parcel);
                T(f3fVar);
                break;
            case 8:
                throw cyb.k(parcel);
            case 9:
                throw cyb.k(parcel);
            case 10:
                throw cyb.k(parcel);
            case 11:
                d7e.b(parcel);
                U();
                break;
            case 12:
                throw cyb.k(parcel);
            case 13:
                throw cyb.k(parcel);
            case 14:
                throw cyb.k(parcel);
            case 15:
                throw cyb.k(parcel);
            case 16:
                throw cyb.k(parcel);
            case 17:
                throw cyb.k(parcel);
            case 18:
                throw cyb.k(parcel);
            case 19:
                throw cyb.k(parcel);
            case 20:
                throw cyb.k(parcel);
            case 21:
            case 24:
            case 25:
            case 31:
            case 32:
            case 33:
            default:
                return false;
            case 22:
                throw cyb.k(parcel);
            case 23:
                throw cyb.k(parcel);
            case 26:
                throw cyb.k(parcel);
            case 27:
                throw cyb.k(parcel);
            case 28:
                throw cyb.k(parcel);
            case 29:
                throw cyb.k(parcel);
            case v18.S /* 30 */:
                throw cyb.k(parcel);
            case 34:
                throw cyb.k(parcel);
            case 35:
                throw cyb.k(parcel);
            case 36:
                throw cyb.k(parcel);
            case 37:
                throw cyb.k(parcel);
            case 38:
                throw cyb.k(parcel);
            case 39:
                throw cyb.k(parcel);
            case 40:
                throw cyb.k(parcel);
        }
        parcel2.writeNoException();
        return true;
    }
}
