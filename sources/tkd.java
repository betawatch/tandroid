// default package

import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class tkd extends xed implements IInterface {
    public tkd() {
        super("com.google.android.gms.wearable.internal.IWearableCallbacks", (byte) 12);
    }

    public void T(yse yseVar) {
        throw new UnsupportedOperationException();
    }

    public void U() {
        throw new UnsupportedOperationException();
    }

    @Override // xed
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                throw n4c.m(parcel);
            case 3:
                throw n4c.m(parcel);
            case 4:
                throw n4c.m(parcel);
            case 5:
                throw n4c.m(parcel);
            case 6:
                throw n4c.m(parcel);
            case 7:
                yse yseVar = (yse) wwd.a(parcel, yse.CREATOR);
                wwd.b(parcel);
                T(yseVar);
                break;
            case 8:
                throw n4c.m(parcel);
            case 9:
                throw n4c.m(parcel);
            case 10:
                throw n4c.m(parcel);
            case 11:
                wwd.b(parcel);
                U();
                break;
            case 12:
                throw n4c.m(parcel);
            case 13:
                throw n4c.m(parcel);
            case 14:
                throw n4c.m(parcel);
            case 15:
                throw n4c.m(parcel);
            case 16:
                throw n4c.m(parcel);
            case 17:
                throw n4c.m(parcel);
            case 18:
                throw n4c.m(parcel);
            case 19:
                throw n4c.m(parcel);
            case 20:
                throw n4c.m(parcel);
            case 21:
            case 24:
            case 25:
            case 31:
            case 32:
            case 33:
            default:
                return false;
            case 22:
                throw n4c.m(parcel);
            case 23:
                throw n4c.m(parcel);
            case 26:
                throw n4c.m(parcel);
            case 27:
                throw n4c.m(parcel);
            case 28:
                throw n4c.m(parcel);
            case 29:
                throw n4c.m(parcel);
            case uv7.S /* 30 */:
                throw n4c.m(parcel);
            case 34:
                throw n4c.m(parcel);
            case 35:
                throw n4c.m(parcel);
            case 36:
                throw n4c.m(parcel);
            case 37:
                throw n4c.m(parcel);
            case 38:
                throw n4c.m(parcel);
            case 39:
                throw n4c.m(parcel);
            case 40:
                throw n4c.m(parcel);
        }
        parcel2.writeNoException();
        return true;
    }
}
