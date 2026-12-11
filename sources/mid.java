// default package

import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class mid extends scd implements IInterface {
    public mid() {
        super("com.google.android.gms.wearable.internal.IWearableCallbacks", (byte) 12);
    }

    public void T(rqe rqeVar) {
        throw new UnsupportedOperationException();
    }

    public void U() {
        throw new UnsupportedOperationException();
    }

    @Override // scd
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                throw gwb.m(parcel);
            case 3:
                throw gwb.m(parcel);
            case 4:
                throw gwb.m(parcel);
            case 5:
                throw gwb.m(parcel);
            case 6:
                throw gwb.m(parcel);
            case 7:
                rqe rqeVar = (rqe) rud.a(parcel, rqe.CREATOR);
                rud.b(parcel);
                T(rqeVar);
                break;
            case 8:
                throw gwb.m(parcel);
            case 9:
                throw gwb.m(parcel);
            case 10:
                throw gwb.m(parcel);
            case 11:
                rud.b(parcel);
                U();
                break;
            case 12:
                throw gwb.m(parcel);
            case 13:
                throw gwb.m(parcel);
            case 14:
                throw gwb.m(parcel);
            case 15:
                throw gwb.m(parcel);
            case 16:
                throw gwb.m(parcel);
            case 17:
                throw gwb.m(parcel);
            case 18:
                throw gwb.m(parcel);
            case 19:
                throw gwb.m(parcel);
            case 20:
                throw gwb.m(parcel);
            case 21:
            case 24:
            case 25:
            case 31:
            case 32:
            case 33:
            default:
                return false;
            case 22:
                throw gwb.m(parcel);
            case 23:
                throw gwb.m(parcel);
            case 26:
                throw gwb.m(parcel);
            case 27:
                throw gwb.m(parcel);
            case 28:
                throw gwb.m(parcel);
            case 29:
                throw gwb.m(parcel);
            case ru7.S /* 30 */:
                throw gwb.m(parcel);
            case 34:
                throw gwb.m(parcel);
            case 35:
                throw gwb.m(parcel);
            case 36:
                throw gwb.m(parcel);
            case 37:
                throw gwb.m(parcel);
            case 38:
                throw gwb.m(parcel);
            case 39:
                throw gwb.m(parcel);
            case 40:
                throw gwb.m(parcel);
        }
        parcel2.writeNoException();
        return true;
    }
}
