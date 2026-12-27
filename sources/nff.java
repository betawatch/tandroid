// default package

import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class nff extends o9f implements IInterface {
    public nff() {
        super("com.google.android.gms.wearable.internal.IWearableCallbacks", (byte) 12);
    }

    public void T(jng jngVar) {
        throw new UnsupportedOperationException();
    }

    public void U() {
        throw new UnsupportedOperationException();
    }

    @Override // o9f
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                throw uwb.n(parcel);
            case 3:
                throw uwb.n(parcel);
            case 4:
                throw uwb.n(parcel);
            case 5:
                throw uwb.n(parcel);
            case 6:
                throw uwb.n(parcel);
            case 7:
                jng jngVar = (jng) krf.a(parcel, jng.CREATOR);
                krf.b(parcel);
                T(jngVar);
                break;
            case 8:
                throw uwb.n(parcel);
            case 9:
                throw uwb.n(parcel);
            case 10:
                throw uwb.n(parcel);
            case 11:
                krf.b(parcel);
                U();
                break;
            case 12:
                throw uwb.n(parcel);
            case 13:
                throw uwb.n(parcel);
            case 14:
                throw uwb.n(parcel);
            case 15:
                throw uwb.n(parcel);
            case 16:
                throw uwb.n(parcel);
            case 17:
                throw uwb.n(parcel);
            case 18:
                throw uwb.n(parcel);
            case 19:
                throw uwb.n(parcel);
            case 20:
                throw uwb.n(parcel);
            case 21:
            case 24:
            case 25:
            case 31:
            case 32:
            case 33:
            default:
                return false;
            case 22:
                throw uwb.n(parcel);
            case 23:
                throw uwb.n(parcel);
            case 26:
                throw uwb.n(parcel);
            case 27:
                throw uwb.n(parcel);
            case 28:
                throw uwb.n(parcel);
            case 29:
                throw uwb.n(parcel);
            case q28.S /* 30 */:
                throw uwb.n(parcel);
            case 34:
                throw uwb.n(parcel);
            case 35:
                throw uwb.n(parcel);
            case 36:
                throw uwb.n(parcel);
            case 37:
                throw uwb.n(parcel);
            case 38:
                throw uwb.n(parcel);
            case 39:
                throw uwb.n(parcel);
            case 40:
                throw uwb.n(parcel);
        }
        parcel2.writeNoException();
        return true;
    }
}
