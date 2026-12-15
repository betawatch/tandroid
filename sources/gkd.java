// default package

import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class gkd extends ked implements IInterface {
    public gkd() {
        super("com.google.android.gms.wearable.internal.IWearableCallbacks", (byte) 12);
    }

    public void T(kse kseVar) {
        throw new UnsupportedOperationException();
    }

    public void U() {
        throw new UnsupportedOperationException();
    }

    @Override // ked
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                throw c4c.m(parcel);
            case 3:
                throw c4c.m(parcel);
            case 4:
                throw c4c.m(parcel);
            case 5:
                throw c4c.m(parcel);
            case 6:
                throw c4c.m(parcel);
            case 7:
                kse kseVar = (kse) iwd.a(parcel, kse.CREATOR);
                iwd.b(parcel);
                T(kseVar);
                break;
            case 8:
                throw c4c.m(parcel);
            case 9:
                throw c4c.m(parcel);
            case 10:
                throw c4c.m(parcel);
            case 11:
                iwd.b(parcel);
                U();
                break;
            case 12:
                throw c4c.m(parcel);
            case 13:
                throw c4c.m(parcel);
            case 14:
                throw c4c.m(parcel);
            case 15:
                throw c4c.m(parcel);
            case 16:
                throw c4c.m(parcel);
            case 17:
                throw c4c.m(parcel);
            case 18:
                throw c4c.m(parcel);
            case 19:
                throw c4c.m(parcel);
            case 20:
                throw c4c.m(parcel);
            case 21:
            case 24:
            case 25:
            case 31:
            case 32:
            case 33:
            default:
                return false;
            case 22:
                throw c4c.m(parcel);
            case 23:
                throw c4c.m(parcel);
            case 26:
                throw c4c.m(parcel);
            case 27:
                throw c4c.m(parcel);
            case 28:
                throw c4c.m(parcel);
            case 29:
                throw c4c.m(parcel);
            case ov7.S /* 30 */:
                throw c4c.m(parcel);
            case 34:
                throw c4c.m(parcel);
            case 35:
                throw c4c.m(parcel);
            case 36:
                throw c4c.m(parcel);
            case 37:
                throw c4c.m(parcel);
            case 38:
                throw c4c.m(parcel);
            case 39:
                throw c4c.m(parcel);
            case 40:
                throw c4c.m(parcel);
        }
        parcel2.writeNoException();
        return true;
    }
}
