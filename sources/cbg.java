// default package

import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class cbg extends h5g implements IInterface {
    public cbg() {
        super("com.google.android.gms.wearable.internal.IWearableCallbacks", (byte) 12);
    }

    public void T(zih zihVar) {
        throw new UnsupportedOperationException();
    }

    public void U() {
        throw new UnsupportedOperationException();
    }

    @Override // h5g
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                throw mob.o(parcel);
            case 3:
                throw mob.o(parcel);
            case 4:
                throw mob.o(parcel);
            case 5:
                throw mob.o(parcel);
            case 6:
                throw mob.o(parcel);
            case 7:
                zih zihVar = (zih) bng.a(parcel, zih.CREATOR);
                bng.b(parcel);
                T(zihVar);
                break;
            case 8:
                throw mob.o(parcel);
            case 9:
                throw mob.o(parcel);
            case 10:
                throw mob.o(parcel);
            case 11:
                bng.b(parcel);
                U();
                break;
            case 12:
                throw mob.o(parcel);
            case 13:
                throw mob.o(parcel);
            case 14:
                throw mob.o(parcel);
            case 15:
                throw mob.o(parcel);
            case 16:
                throw mob.o(parcel);
            case 17:
                throw mob.o(parcel);
            case 18:
                throw mob.o(parcel);
            case 19:
                throw mob.o(parcel);
            case 20:
                throw mob.o(parcel);
            case 21:
            case 24:
            case 25:
            case 31:
            case 32:
            case 33:
            default:
                return false;
            case 22:
                throw mob.o(parcel);
            case 23:
                throw mob.o(parcel);
            case 26:
                throw mob.o(parcel);
            case 27:
                throw mob.o(parcel);
            case 28:
                throw mob.o(parcel);
            case 29:
                throw mob.o(parcel);
            case ex7.S /* 30 */:
                throw mob.o(parcel);
            case 34:
                throw mob.o(parcel);
            case 35:
                throw mob.o(parcel);
            case 36:
                throw mob.o(parcel);
            case 37:
                throw mob.o(parcel);
            case 38:
                throw mob.o(parcel);
            case 39:
                throw mob.o(parcel);
            case 40:
                throw mob.o(parcel);
        }
        parcel2.writeNoException();
        return true;
    }
}
