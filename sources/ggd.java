// default package

import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class ggd extends lad implements IInterface {
    public ggd() {
        super("com.google.android.gms.wearable.internal.IWearableCallbacks", (byte) 12);
    }

    public void T(loe loeVar) {
        throw new UnsupportedOperationException();
    }

    public void U() {
        throw new UnsupportedOperationException();
    }

    @Override // lad
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                throw ttb.m(parcel);
            case 3:
                throw ttb.m(parcel);
            case 4:
                throw ttb.m(parcel);
            case 5:
                throw ttb.m(parcel);
            case 6:
                throw ttb.m(parcel);
            case 7:
                loe loeVar = (loe) ksd.a(parcel, loe.CREATOR);
                ksd.b(parcel);
                T(loeVar);
                break;
            case 8:
                throw ttb.m(parcel);
            case 9:
                throw ttb.m(parcel);
            case 10:
                throw ttb.m(parcel);
            case 11:
                ksd.b(parcel);
                U();
                break;
            case 12:
                throw ttb.m(parcel);
            case 13:
                throw ttb.m(parcel);
            case 14:
                throw ttb.m(parcel);
            case 15:
                throw ttb.m(parcel);
            case 16:
                throw ttb.m(parcel);
            case 17:
                throw ttb.m(parcel);
            case 18:
                throw ttb.m(parcel);
            case 19:
                throw ttb.m(parcel);
            case 20:
                throw ttb.m(parcel);
            case 21:
            case 24:
            case 25:
            case 31:
            case 32:
            case 33:
            default:
                return false;
            case 22:
                throw ttb.m(parcel);
            case 23:
                throw ttb.m(parcel);
            case 26:
                throw ttb.m(parcel);
            case 27:
                throw ttb.m(parcel);
            case 28:
                throw ttb.m(parcel);
            case 29:
                throw ttb.m(parcel);
            case ds7.S /* 30 */:
                throw ttb.m(parcel);
            case 34:
                throw ttb.m(parcel);
            case 35:
                throw ttb.m(parcel);
            case 36:
                throw ttb.m(parcel);
            case 37:
                throw ttb.m(parcel);
            case 38:
                throw ttb.m(parcel);
            case 39:
                throw ttb.m(parcel);
            case 40:
                throw ttb.m(parcel);
        }
        parcel2.writeNoException();
        return true;
    }
}
