// default package

import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class hfd extends m9d implements IInterface {
    public hfd() {
        super("com.google.android.gms.wearable.internal.IWearableCallbacks", (byte) 12);
    }

    public void T(mne mneVar) {
        throw new UnsupportedOperationException();
    }

    public void U() {
        throw new UnsupportedOperationException();
    }

    @Override // m9d
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                throw nsb.n(parcel);
            case 3:
                throw nsb.n(parcel);
            case 4:
                throw nsb.n(parcel);
            case 5:
                throw nsb.n(parcel);
            case 6:
                throw nsb.n(parcel);
            case 7:
                mne mneVar = (mne) krd.a(parcel, mne.CREATOR);
                krd.b(parcel);
                T(mneVar);
                break;
            case 8:
                throw nsb.n(parcel);
            case 9:
                throw nsb.n(parcel);
            case 10:
                throw nsb.n(parcel);
            case 11:
                krd.b(parcel);
                U();
                break;
            case 12:
                throw nsb.n(parcel);
            case 13:
                throw nsb.n(parcel);
            case 14:
                throw nsb.n(parcel);
            case 15:
                throw nsb.n(parcel);
            case 16:
                throw nsb.n(parcel);
            case 17:
                throw nsb.n(parcel);
            case 18:
                throw nsb.n(parcel);
            case 19:
                throw nsb.n(parcel);
            case 20:
                throw nsb.n(parcel);
            case 21:
            case 24:
            case 25:
            case 31:
            case 32:
            case 33:
            default:
                return false;
            case 22:
                throw nsb.n(parcel);
            case 23:
                throw nsb.n(parcel);
            case 26:
                throw nsb.n(parcel);
            case 27:
                throw nsb.n(parcel);
            case 28:
                throw nsb.n(parcel);
            case 29:
                throw nsb.n(parcel);
            case nr7.S /* 30 */:
                throw nsb.n(parcel);
            case 34:
                throw nsb.n(parcel);
            case 35:
                throw nsb.n(parcel);
            case 36:
                throw nsb.n(parcel);
            case 37:
                throw nsb.n(parcel);
            case 38:
                throw nsb.n(parcel);
            case 39:
                throw nsb.n(parcel);
            case 40:
                throw nsb.n(parcel);
        }
        parcel2.writeNoException();
        return true;
    }
}
