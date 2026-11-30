// default package

import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class eed extends j8d implements IInterface {
    public eed() {
        super("com.google.android.gms.wearable.internal.IWearableCallbacks", (byte) 12);
    }

    public void T(kme kmeVar) {
        throw new UnsupportedOperationException();
    }

    public void U() {
        throw new UnsupportedOperationException();
    }

    @Override // j8d
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                throw irb.n(parcel);
            case 3:
                throw irb.n(parcel);
            case 4:
                throw irb.n(parcel);
            case 5:
                throw irb.n(parcel);
            case 6:
                throw irb.n(parcel);
            case 7:
                kme kmeVar = (kme) hqd.a(parcel, kme.CREATOR);
                hqd.b(parcel);
                T(kmeVar);
                break;
            case 8:
                throw irb.n(parcel);
            case 9:
                throw irb.n(parcel);
            case 10:
                throw irb.n(parcel);
            case 11:
                hqd.b(parcel);
                U();
                break;
            case 12:
                throw irb.n(parcel);
            case 13:
                throw irb.n(parcel);
            case 14:
                throw irb.n(parcel);
            case 15:
                throw irb.n(parcel);
            case 16:
                throw irb.n(parcel);
            case 17:
                throw irb.n(parcel);
            case 18:
                throw irb.n(parcel);
            case 19:
                throw irb.n(parcel);
            case 20:
                throw irb.n(parcel);
            case 21:
            case 24:
            case 25:
            case 31:
            case 32:
            case 33:
            default:
                return false;
            case 22:
                throw irb.n(parcel);
            case 23:
                throw irb.n(parcel);
            case 26:
                throw irb.n(parcel);
            case 27:
                throw irb.n(parcel);
            case 28:
                throw irb.n(parcel);
            case 29:
                throw irb.n(parcel);
            case lq7.S /* 30 */:
                throw irb.n(parcel);
            case 34:
                throw irb.n(parcel);
            case 35:
                throw irb.n(parcel);
            case 36:
                throw irb.n(parcel);
            case 37:
                throw irb.n(parcel);
            case 38:
                throw irb.n(parcel);
            case 39:
                throw irb.n(parcel);
            case 40:
                throw irb.n(parcel);
        }
        parcel2.writeNoException();
        return true;
    }
}
