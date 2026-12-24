// default package

import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class bod extends hid implements IInterface {
    public bod() {
        super("com.google.android.gms.wearable.internal.IWearableCallbacks", (byte) 12);
    }

    public void T(gwe gweVar) {
        throw new UnsupportedOperationException();
    }

    public void U() {
        throw new UnsupportedOperationException();
    }

    @Override // hid
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                throw m0c.m(parcel);
            case 3:
                throw m0c.m(parcel);
            case 4:
                throw m0c.m(parcel);
            case 5:
                throw m0c.m(parcel);
            case 6:
                throw m0c.m(parcel);
            case 7:
                gwe gweVar = (gwe) h0e.a(parcel, gwe.CREATOR);
                h0e.b(parcel);
                T(gweVar);
                break;
            case 8:
                throw m0c.m(parcel);
            case 9:
                throw m0c.m(parcel);
            case 10:
                throw m0c.m(parcel);
            case 11:
                h0e.b(parcel);
                U();
                break;
            case 12:
                throw m0c.m(parcel);
            case 13:
                throw m0c.m(parcel);
            case 14:
                throw m0c.m(parcel);
            case 15:
                throw m0c.m(parcel);
            case 16:
                throw m0c.m(parcel);
            case 17:
                throw m0c.m(parcel);
            case 18:
                throw m0c.m(parcel);
            case 19:
                throw m0c.m(parcel);
            case 20:
                throw m0c.m(parcel);
            case 21:
            case 24:
            case 25:
            case 31:
            case 32:
            case 33:
            default:
                return false;
            case 22:
                throw m0c.m(parcel);
            case 23:
                throw m0c.m(parcel);
            case 26:
                throw m0c.m(parcel);
            case 27:
                throw m0c.m(parcel);
            case 28:
                throw m0c.m(parcel);
            case 29:
                throw m0c.m(parcel);
            case xw7.S /* 30 */:
                throw m0c.m(parcel);
            case 34:
                throw m0c.m(parcel);
            case 35:
                throw m0c.m(parcel);
            case 36:
                throw m0c.m(parcel);
            case 37:
                throw m0c.m(parcel);
            case 38:
                throw m0c.m(parcel);
            case 39:
                throw m0c.m(parcel);
            case 40:
                throw m0c.m(parcel);
        }
        parcel2.writeNoException();
        return true;
    }
}
