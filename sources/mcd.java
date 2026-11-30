// default package

import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class mcd extends r6d implements IInterface {
    public mcd() {
        super("com.google.android.gms.wearable.internal.IWearableCallbacks", (byte) 12);
    }

    public void T(ske skeVar) {
        throw new UnsupportedOperationException();
    }

    public void U() {
        throw new UnsupportedOperationException();
    }

    @Override // r6d
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                throw mqb.m(parcel);
            case 3:
                throw mqb.m(parcel);
            case 4:
                throw mqb.m(parcel);
            case 5:
                throw mqb.m(parcel);
            case 6:
                throw mqb.m(parcel);
            case 7:
                ske skeVar = (ske) pod.a(parcel, ske.CREATOR);
                pod.b(parcel);
                T(skeVar);
                break;
            case 8:
                throw mqb.m(parcel);
            case 9:
                throw mqb.m(parcel);
            case 10:
                throw mqb.m(parcel);
            case 11:
                pod.b(parcel);
                U();
                break;
            case 12:
                throw mqb.m(parcel);
            case 13:
                throw mqb.m(parcel);
            case 14:
                throw mqb.m(parcel);
            case 15:
                throw mqb.m(parcel);
            case 16:
                throw mqb.m(parcel);
            case 17:
                throw mqb.m(parcel);
            case 18:
                throw mqb.m(parcel);
            case 19:
                throw mqb.m(parcel);
            case 20:
                throw mqb.m(parcel);
            case 21:
            case 24:
            case 25:
            case 31:
            case 32:
            case 33:
            default:
                return false;
            case 22:
                throw mqb.m(parcel);
            case 23:
                throw mqb.m(parcel);
            case 26:
                throw mqb.m(parcel);
            case 27:
                throw mqb.m(parcel);
            case 28:
                throw mqb.m(parcel);
            case 29:
                throw mqb.m(parcel);
            case ep7.S /* 30 */:
                throw mqb.m(parcel);
            case 34:
                throw mqb.m(parcel);
            case 35:
                throw mqb.m(parcel);
            case 36:
                throw mqb.m(parcel);
            case 37:
                throw mqb.m(parcel);
            case 38:
                throw mqb.m(parcel);
            case 39:
                throw mqb.m(parcel);
            case 40:
                throw mqb.m(parcel);
        }
        parcel2.writeNoException();
        return true;
    }
}
