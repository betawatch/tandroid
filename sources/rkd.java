// default package

import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class rkd extends ved implements IInterface {
    public rkd() {
        super("com.google.android.gms.wearable.internal.IWearableCallbacks", (byte) 12);
    }

    public void T(wse wseVar) {
        throw new UnsupportedOperationException();
    }

    public void U() {
        throw new UnsupportedOperationException();
    }

    @Override // ved
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                throw l4c.m(parcel);
            case 3:
                throw l4c.m(parcel);
            case 4:
                throw l4c.m(parcel);
            case 5:
                throw l4c.m(parcel);
            case 6:
                throw l4c.m(parcel);
            case 7:
                wse wseVar = (wse) uwd.a(parcel, wse.CREATOR);
                uwd.b(parcel);
                T(wseVar);
                break;
            case 8:
                throw l4c.m(parcel);
            case 9:
                throw l4c.m(parcel);
            case 10:
                throw l4c.m(parcel);
            case 11:
                uwd.b(parcel);
                U();
                break;
            case 12:
                throw l4c.m(parcel);
            case 13:
                throw l4c.m(parcel);
            case 14:
                throw l4c.m(parcel);
            case 15:
                throw l4c.m(parcel);
            case 16:
                throw l4c.m(parcel);
            case 17:
                throw l4c.m(parcel);
            case 18:
                throw l4c.m(parcel);
            case 19:
                throw l4c.m(parcel);
            case 20:
                throw l4c.m(parcel);
            case 21:
            case 24:
            case 25:
            case 31:
            case 32:
            case 33:
            default:
                return false;
            case 22:
                throw l4c.m(parcel);
            case 23:
                throw l4c.m(parcel);
            case 26:
                throw l4c.m(parcel);
            case 27:
                throw l4c.m(parcel);
            case 28:
                throw l4c.m(parcel);
            case 29:
                throw l4c.m(parcel);
            case sv7.S /* 30 */:
                throw l4c.m(parcel);
            case 34:
                throw l4c.m(parcel);
            case 35:
                throw l4c.m(parcel);
            case 36:
                throw l4c.m(parcel);
            case 37:
                throw l4c.m(parcel);
            case 38:
                throw l4c.m(parcel);
            case 39:
                throw l4c.m(parcel);
            case 40:
                throw l4c.m(parcel);
        }
        parcel2.writeNoException();
        return true;
    }
}
