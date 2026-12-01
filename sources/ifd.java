// default package

import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class ifd extends n9d implements IInterface {
    public ifd() {
        super("com.google.android.gms.wearable.internal.IWearableCallbacks", (byte) 12);
    }

    public void T(nne nneVar) {
        throw new UnsupportedOperationException();
    }

    public void U() {
        throw new UnsupportedOperationException();
    }

    @Override // n9d
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                throw psb.n(parcel);
            case 3:
                throw psb.n(parcel);
            case 4:
                throw psb.n(parcel);
            case 5:
                throw psb.n(parcel);
            case 6:
                throw psb.n(parcel);
            case 7:
                nne nneVar = (nne) lrd.a(parcel, nne.CREATOR);
                lrd.b(parcel);
                T(nneVar);
                break;
            case 8:
                throw psb.n(parcel);
            case 9:
                throw psb.n(parcel);
            case 10:
                throw psb.n(parcel);
            case 11:
                lrd.b(parcel);
                U();
                break;
            case 12:
                throw psb.n(parcel);
            case 13:
                throw psb.n(parcel);
            case 14:
                throw psb.n(parcel);
            case 15:
                throw psb.n(parcel);
            case 16:
                throw psb.n(parcel);
            case 17:
                throw psb.n(parcel);
            case 18:
                throw psb.n(parcel);
            case 19:
                throw psb.n(parcel);
            case 20:
                throw psb.n(parcel);
            case 21:
            case 24:
            case 25:
            case 31:
            case 32:
            case 33:
            default:
                return false;
            case 22:
                throw psb.n(parcel);
            case 23:
                throw psb.n(parcel);
            case 26:
                throw psb.n(parcel);
            case 27:
                throw psb.n(parcel);
            case 28:
                throw psb.n(parcel);
            case 29:
                throw psb.n(parcel);
            case or7.S /* 30 */:
                throw psb.n(parcel);
            case 34:
                throw psb.n(parcel);
            case 35:
                throw psb.n(parcel);
            case 36:
                throw psb.n(parcel);
            case 37:
                throw psb.n(parcel);
            case 38:
                throw psb.n(parcel);
            case 39:
                throw psb.n(parcel);
            case 40:
                throw psb.n(parcel);
        }
        parcel2.writeNoException();
        return true;
    }
}
