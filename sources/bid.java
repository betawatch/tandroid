// default package

import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class bid extends gcd implements IInterface {
    public bid() {
        super("com.google.android.gms.wearable.internal.IWearableCallbacks", (byte) 12);
    }

    public void T(gqe gqeVar) {
        throw new UnsupportedOperationException();
    }

    public void U() {
        throw new UnsupportedOperationException();
    }

    @Override // gcd
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                throw pvb.m(parcel);
            case 3:
                throw pvb.m(parcel);
            case 4:
                throw pvb.m(parcel);
            case 5:
                throw pvb.m(parcel);
            case 6:
                throw pvb.m(parcel);
            case 7:
                gqe gqeVar = (gqe) fud.a(parcel, gqe.CREATOR);
                fud.b(parcel);
                T(gqeVar);
                break;
            case 8:
                throw pvb.m(parcel);
            case 9:
                throw pvb.m(parcel);
            case 10:
                throw pvb.m(parcel);
            case 11:
                fud.b(parcel);
                U();
                break;
            case 12:
                throw pvb.m(parcel);
            case 13:
                throw pvb.m(parcel);
            case 14:
                throw pvb.m(parcel);
            case 15:
                throw pvb.m(parcel);
            case 16:
                throw pvb.m(parcel);
            case 17:
                throw pvb.m(parcel);
            case 18:
                throw pvb.m(parcel);
            case 19:
                throw pvb.m(parcel);
            case 20:
                throw pvb.m(parcel);
            case 21:
            case 24:
            case 25:
            case 31:
            case 32:
            case 33:
            default:
                return false;
            case 22:
                throw pvb.m(parcel);
            case 23:
                throw pvb.m(parcel);
            case 26:
                throw pvb.m(parcel);
            case 27:
                throw pvb.m(parcel);
            case 28:
                throw pvb.m(parcel);
            case 29:
                throw pvb.m(parcel);
            case yt7.S /* 30 */:
                throw pvb.m(parcel);
            case 34:
                throw pvb.m(parcel);
            case 35:
                throw pvb.m(parcel);
            case 36:
                throw pvb.m(parcel);
            case 37:
                throw pvb.m(parcel);
            case 38:
                throw pvb.m(parcel);
            case 39:
                throw pvb.m(parcel);
            case 40:
                throw pvb.m(parcel);
        }
        parcel2.writeNoException();
        return true;
    }
}
