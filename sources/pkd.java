// default package

import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class pkd extends ted implements IInterface {
    public pkd() {
        super("com.google.android.gms.wearable.internal.IWearableCallbacks", (byte) 12);
    }

    public void T(use useVar) {
        throw new UnsupportedOperationException();
    }

    public void U() {
        throw new UnsupportedOperationException();
    }

    @Override // ted
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                throw j4c.m(parcel);
            case 3:
                throw j4c.m(parcel);
            case 4:
                throw j4c.m(parcel);
            case 5:
                throw j4c.m(parcel);
            case 6:
                throw j4c.m(parcel);
            case 7:
                use useVar = (use) swd.a(parcel, use.CREATOR);
                swd.b(parcel);
                T(useVar);
                break;
            case 8:
                throw j4c.m(parcel);
            case 9:
                throw j4c.m(parcel);
            case 10:
                throw j4c.m(parcel);
            case 11:
                swd.b(parcel);
                U();
                break;
            case 12:
                throw j4c.m(parcel);
            case 13:
                throw j4c.m(parcel);
            case 14:
                throw j4c.m(parcel);
            case 15:
                throw j4c.m(parcel);
            case 16:
                throw j4c.m(parcel);
            case 17:
                throw j4c.m(parcel);
            case 18:
                throw j4c.m(parcel);
            case 19:
                throw j4c.m(parcel);
            case 20:
                throw j4c.m(parcel);
            case 21:
            case 24:
            case 25:
            case 31:
            case 32:
            case 33:
            default:
                return false;
            case 22:
                throw j4c.m(parcel);
            case 23:
                throw j4c.m(parcel);
            case 26:
                throw j4c.m(parcel);
            case 27:
                throw j4c.m(parcel);
            case 28:
                throw j4c.m(parcel);
            case 29:
                throw j4c.m(parcel);
            case rv7.S /* 30 */:
                throw j4c.m(parcel);
            case 34:
                throw j4c.m(parcel);
            case 35:
                throw j4c.m(parcel);
            case 36:
                throw j4c.m(parcel);
            case 37:
                throw j4c.m(parcel);
            case 38:
                throw j4c.m(parcel);
            case 39:
                throw j4c.m(parcel);
            case 40:
                throw j4c.m(parcel);
        }
        parcel2.writeNoException();
        return true;
    }
}
