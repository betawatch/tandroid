// default package

import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class hgd extends mad implements IInterface {
    public hgd() {
        super("com.google.android.gms.wearable.internal.IWearableCallbacks", (byte) 12);
    }

    public void T(moe moeVar) {
        throw new UnsupportedOperationException();
    }

    public void U() {
        throw new UnsupportedOperationException();
    }

    @Override // mad
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                throw utb.m(parcel);
            case 3:
                throw utb.m(parcel);
            case 4:
                throw utb.m(parcel);
            case 5:
                throw utb.m(parcel);
            case 6:
                throw utb.m(parcel);
            case 7:
                moe moeVar = (moe) lsd.a(parcel, moe.CREATOR);
                lsd.b(parcel);
                T(moeVar);
                break;
            case 8:
                throw utb.m(parcel);
            case 9:
                throw utb.m(parcel);
            case 10:
                throw utb.m(parcel);
            case 11:
                lsd.b(parcel);
                U();
                break;
            case 12:
                throw utb.m(parcel);
            case 13:
                throw utb.m(parcel);
            case 14:
                throw utb.m(parcel);
            case 15:
                throw utb.m(parcel);
            case 16:
                throw utb.m(parcel);
            case 17:
                throw utb.m(parcel);
            case 18:
                throw utb.m(parcel);
            case 19:
                throw utb.m(parcel);
            case 20:
                throw utb.m(parcel);
            case 21:
            case 24:
            case 25:
            case 31:
            case 32:
            case 33:
            default:
                return false;
            case 22:
                throw utb.m(parcel);
            case 23:
                throw utb.m(parcel);
            case 26:
                throw utb.m(parcel);
            case 27:
                throw utb.m(parcel);
            case 28:
                throw utb.m(parcel);
            case 29:
                throw utb.m(parcel);
            case es7.S /* 30 */:
                throw utb.m(parcel);
            case 34:
                throw utb.m(parcel);
            case 35:
                throw utb.m(parcel);
            case 36:
                throw utb.m(parcel);
            case 37:
                throw utb.m(parcel);
            case 38:
                throw utb.m(parcel);
            case 39:
                throw utb.m(parcel);
            case 40:
                throw utb.m(parcel);
        }
        parcel2.writeNoException();
        return true;
    }
}
