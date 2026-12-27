// default package

import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class chf extends dbf implements IInterface {
    public chf() {
        super("com.google.android.gms.wearable.internal.IWearableCallbacks", (byte) 12);
    }

    public void T(yog yogVar) {
        throw new UnsupportedOperationException();
    }

    public void U() {
        throw new UnsupportedOperationException();
    }

    @Override // dbf
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                throw ayb.n(parcel);
            case 3:
                throw ayb.n(parcel);
            case 4:
                throw ayb.n(parcel);
            case 5:
                throw ayb.n(parcel);
            case 6:
                throw ayb.n(parcel);
            case 7:
                yog yogVar = (yog) zsf.a(parcel, yog.CREATOR);
                zsf.b(parcel);
                T(yogVar);
                break;
            case 8:
                throw ayb.n(parcel);
            case 9:
                throw ayb.n(parcel);
            case 10:
                throw ayb.n(parcel);
            case 11:
                zsf.b(parcel);
                U();
                break;
            case 12:
                throw ayb.n(parcel);
            case 13:
                throw ayb.n(parcel);
            case 14:
                throw ayb.n(parcel);
            case 15:
                throw ayb.n(parcel);
            case 16:
                throw ayb.n(parcel);
            case 17:
                throw ayb.n(parcel);
            case 18:
                throw ayb.n(parcel);
            case 19:
                throw ayb.n(parcel);
            case 20:
                throw ayb.n(parcel);
            case 21:
            case 24:
            case 25:
            case 31:
            case 32:
            case 33:
            default:
                return false;
            case 22:
                throw ayb.n(parcel);
            case 23:
                throw ayb.n(parcel);
            case 26:
                throw ayb.n(parcel);
            case 27:
                throw ayb.n(parcel);
            case 28:
                throw ayb.n(parcel);
            case 29:
                throw ayb.n(parcel);
            case e38.S /* 30 */:
                throw ayb.n(parcel);
            case 34:
                throw ayb.n(parcel);
            case 35:
                throw ayb.n(parcel);
            case 36:
                throw ayb.n(parcel);
            case 37:
                throw ayb.n(parcel);
            case 38:
                throw ayb.n(parcel);
            case 39:
                throw ayb.n(parcel);
            case 40:
                throw ayb.n(parcel);
        }
        parcel2.writeNoException();
        return true;
    }
}
